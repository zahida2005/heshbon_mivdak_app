package com.heshbon.mivdak.data

import com.heshbon.mivdak.data.gemini.GeminiApiClient
import com.heshbon.mivdak.data.gemini.GeminiResult
import com.heshbon.mivdak.data.local.ExamResultEntity
import com.heshbon.mivdak.data.local.HeshbonDao
import com.heshbon.mivdak.data.local.QuestionEntity
import com.heshbon.mivdak.data.local.TopicProgressEntity
import com.heshbon.mivdak.data.security.ApiKeyAndStatsStore
import com.heshbon.mivdak.data.security.RewardOutcome
import com.heshbon.mivdak.data.seed.SeedQuestionCatalog
import com.heshbon.mivdak.model.Difficulty
import com.heshbon.mivdak.model.MathQuestion
import com.heshbon.mivdak.model.PlayerStats
import com.heshbon.mivdak.model.StationTopic
import com.heshbon.mivdak.model.TopicCatalog
import com.heshbon.mivdak.model.TopicProgressSummary
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map

/**
 * Offline-First + AI Hybrid Repository coordinating Room database seed/cache,
 * EncryptedSharedPreferences API key & gamification stats, and Gemini AI generation.
 */
class HeshbonRepository(
    private val dao: HeshbonDao,
    private val keyAndStatsStore: ApiKeyAndStatsStore,
    private val geminiClient: GeminiApiClient
) {
    val playerStatsFlow: StateFlow<PlayerStats> = keyAndStatsStore.playerStatsFlow
    val hasApiKeyFlow: StateFlow<Boolean> = keyAndStatsStore.hasValidApiKeyFlow

    suspend fun ensureSeedDataLoaded() {
        val existingSeedCount = dao.countSeedQuestions()
        if (existingSeedCount < SeedQuestionCatalog.allSeedQuestions.size) {
            val entities = SeedQuestionCatalog.allSeedQuestions.mapIndexed { idx, question ->
                QuestionEntity.fromDomain(question, timestampMs = 1_700_000_000_000L + idx)
            }
            dao.insertQuestions(entities)
        }
    }

    fun observeTopicProgressSummaries(): Flow<List<TopicProgressSummary>> {
        return dao.observeAllProgress().map { progressList ->
            val mapByTopic = progressList.associateBy { it.topicId }
            TopicCatalog.allTopics.map { topic ->
                val p = mapByTopic[topic.id]
                TopicProgressSummary(
                    topic = topic,
                    totalAnswered = p?.totalAnswered ?: 0,
                    correctCount = p?.correctCount ?: 0,
                    starsEarned = p?.starsEarned ?: 0,
                    cachedAiQuestions = 0
                )
            }
        }
    }

    suspend fun getDetailedTopicSummaries(): List<TopicProgressSummary> {
        ensureSeedDataLoaded()
        val mapByTopic = dao.getAllProgressSnapshot().associateBy { it.topicId }
        return TopicCatalog.allTopics.map { topic ->
            val p = mapByTopic[topic.id]
            val aiCount = dao.countAiQuestionsForTopic(topic.id)
            TopicProgressSummary(
                topic = topic,
                totalAnswered = p?.totalAnswered ?: 0,
                correctCount = p?.correctCount ?: 0,
                starsEarned = p?.starsEarned ?: 0,
                cachedAiQuestions = aiCount
            )
        }
    }

    fun observeRecentExams(): Flow<List<ExamResultEntity>> = dao.observeRecentExams()

    suspend fun getQuestionsForStation(
        topicId: String,
        difficultyFilter: Difficulty? = null
    ): List<MathQuestion> {
        ensureSeedDataLoaded()
        val allForTopic = dao.getQuestionsByTopic(topicId).map { it.toDomain() }
        if (difficultyFilter == null) {
            return allForTopic.shuffled()
        }
        val matching = allForTopic.filter { it.difficulty == difficultyFilter }.shuffled()
        if (matching.size >= MIN_QUESTIONS_PER_STATION) {
            return matching
        }
        val matchingIds = matching.map { it.id }.toSet()
        val topUp = allForTopic.filter { it.id !in matchingIds }.shuffled()
            .take((MIN_QUESTIONS_PER_STATION - matching.size).coerceAtLeast(0))
        return matching + topUp
    }

    suspend fun buildExamSimulationSet(questionCount: Int = 18): List<MathQuestion> {
        ensureSeedDataLoaded()
        val allByTopic = dao.getAllQuestions()
            .map { it.toDomain() }
            .groupBy { it.topicId }

        val examQuestions = mutableListOf<MathQuestion>()
        // Pick 1 question from each of the 17 topics first for comprehensive coverage!
        for (topic in TopicCatalog.allTopics.shuffled()) {
            val candidates = allByTopic[topic.id].orEmpty()
            if (candidates.isNotEmpty()) {
                examQuestions.add(candidates.random())
            }
        }
        // Fill remaining up to questionCount (15..20)
        if (examQuestions.size < questionCount) {
            val usedIds = examQuestions.map { it.id }.toSet()
            val remainingPool = allByTopic.values.flatten().filter { it.id !in usedIds }.shuffled()
            examQuestions.addAll(remainingPool.take(questionCount - examQuestions.size))
        }
        return examQuestions.take(questionCount).shuffled()
    }

    suspend fun generateAndCacheAiQuestions(
        topic: StationTopic,
        difficulty: Difficulty,
        count: Int = 4
    ): GeminiResult<List<MathQuestion>> {
        val apiKey = keyAndStatsStore.getApiKey()
        val model = keyAndStatsStore.getSelectedModel()
        val result = geminiClient.generateQuestionsForTopic(
            apiKey = apiKey,
            topic = topic,
            difficulty = difficulty,
            count = count,
            model = model
        )
        if (result is GeminiResult.Success) {
            val now = System.currentTimeMillis()
            val entities = result.data.mapIndexed { index, q ->
                QuestionEntity.fromDomain(q, timestampMs = now + index)
            }
            dao.insertQuestions(entities)
            keyAndStatsStore.markApiKeyVerified(true)
        }
        return result
    }

    suspend fun recordQuestionAttempt(
        question: MathQuestion,
        isCorrect: Boolean
    ): RewardOutcome {
        val existing = dao.getProgressForTopic(question.topicId)
        val starGain = if (isCorrect) question.difficulty.starsReward else 0
        val updatedProgress = TopicProgressEntity(
            topicId = question.topicId,
            totalAnswered = (existing?.totalAnswered ?: 0) + 1,
            correctCount = (existing?.correctCount ?: 0) + if (isCorrect) 1 else 0,
            starsEarned = (existing?.starsEarned ?: 0) + starGain,
            lastPracticedEpochMs = System.currentTimeMillis()
        )
        dao.upsertProgress(updatedProgress)
        return keyAndStatsStore.recordAnswerReward(
            isCorrect = isCorrect,
            baseStars = question.difficulty.starsReward,
            baseCoins = question.difficulty.coinsReward
        )
    }

    suspend fun recordExamSimulationFinished(
        totalQuestions: Int,
        correctAnswers: Int,
        weakTopicTitles: List<String>
    ) {
        val percent = if (totalQuestions == 0) 0 else ((correctAnswers * 100.0) / totalQuestions).toInt()
        dao.insertExamResult(
            ExamResultEntity(
                totalQuestions = totalQuestions,
                correctAnswers = correctAnswers,
                scorePercent = percent,
                weakTopicsCsv = weakTopicTitles.joinToString(", "),
                completedAtEpochMs = System.currentTimeMillis()
            )
        )
        val bonusStars = (correctAnswers / 3).coerceAtLeast(1)
        val bonusCoins = correctAnswers
        keyAndStatsStore.recordExamCompleted(bonusStars, bonusCoins)
    }

    suspend fun buildReinforcementQuestion(failed: MathQuestion): MathQuestion {
        val topicPool = dao.getQuestionsByTopic(failed.topicId).map { it.toDomain() }
        return SeedQuestionCatalog.generateSimilarReinforcement(failed, topicPool)
    }

    fun setAvatar(avatarId: String) = keyAndStatsStore.setAvatar(avatarId)
    fun addCoins(coins: Int) = keyAndStatsStore.addCoins(coins)
    fun purchaseItem(itemId: String): Boolean = keyAndStatsStore.purchaseItem(itemId)
    fun equipItem(itemId: String) = keyAndStatsStore.equipItem(itemId)
    fun consumeHint(hintId: String): Boolean = keyAndStatsStore.consumeHint(hintId)

    fun getSavedApiKey(): String = keyAndStatsStore.getApiKey()

    fun saveApiKey(apiKey: String) {
        keyAndStatsStore.saveApiKey(apiKey, markVerified = false)
    }

    fun isApiKeyVerified(): Boolean = keyAndStatsStore.isApiKeyVerified()

    fun getSelectedModel(): String = keyAndStatsStore.getSelectedModel()

    fun setSelectedModel(model: String) {
        keyAndStatsStore.setSelectedModel(model)
    }

    suspend fun testGeminiConnection(candidateKey: String, model: String): GeminiResult<String> {
        val result = geminiClient.testConnection(candidateKey, model)
        if (result is GeminiResult.Success) {
            keyAndStatsStore.saveApiKey(candidateKey, markVerified = true)
            keyAndStatsStore.setSelectedModel(model)
        }
        return result
    }

    suspend fun resetAllProgress() {
        dao.clearAllProgress()
        keyAndStatsStore.resetStats()
    }

    companion object {
        const val MIN_QUESTIONS_PER_STATION = 10
    }
}
