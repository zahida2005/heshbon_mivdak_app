package com.heshbon.mivdak.ui.main

import com.heshbon.mivdak.data.HeshbonRepository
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
import com.heshbon.mivdak.model.Kingdom
import com.heshbon.mivdak.model.MasteryStatus
import com.heshbon.mivdak.model.PlayerStats
import com.heshbon.mivdak.model.TopicCatalog
import com.heshbon.mivdak.ui.components.isPureMathExpression
import com.heshbon.mivdak.ui.components.parseSimpleFraction
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MainScreenViewModelTest {

    @Test
    fun `topic catalog has 12 arithmetic stations and 5 geometry stations`() {
        assertEquals(17, TopicCatalog.allTopics.size)
        assertEquals(12, TopicCatalog.arithmeticTopics.size)
        assertEquals(5, TopicCatalog.geometryTopics.size)
        assertTrue(TopicCatalog.arithmeticTopics.all { it.kingdom == Kingdom.CITY_OF_NUMBERS })
        assertTrue(TopicCatalog.geometryTopics.all { it.kingdom == Kingdom.VALLEY_OF_SHAPES })
    }

    @Test
    fun `seed question bank covers every single topic with at least 10 valid questions`() {
        val allSeed = SeedQuestionCatalog.allSeedQuestions
        assertTrue("Expected at least 170 seed questions, got ${allSeed.size}", allSeed.size >= 170)
        assertEquals("All seed question IDs must be unique", allSeed.size, allSeed.map { it.id }.distinct().size)
        assertTrue("Per-exercise coin rewards must be 2-3 coins", Difficulty.entries.all { it.coinsReward in 2..3 })

        for (topic in TopicCatalog.allTopics) {
            val forTopic = allSeed.filter { it.topicId == topic.id }
            assertTrue("Topic ${topic.id} must have >= 10 seed questions, got ${forTopic.size}", forTopic.size >= 10)
            forTopic.forEach { q ->
                assertTrue(q.questionText.isNotBlank())
                assertTrue(q.correctAnswer.isNotBlank())
                assertTrue(q.explanationHebrew.isNotBlank())
                assertTrue(
                    "Question ${q.id} options ${q.options} must include correctAnswer '${q.correctAnswer}'",
                    q.options.contains(q.correctAnswer)
                )
            }
        }
    }

    @Test
    fun `twin reinforcement generator creates valid recovery questions across all 17 topics`() {
        val byTopic = SeedQuestionCatalog.allSeedQuestions.groupBy { it.topicId }
        for (topic in TopicCatalog.allTopics) {
            val sample = byTopic[topic.id]!!.first()
            val twin = SeedQuestionCatalog.generateSimilarReinforcement(sample, byTopic[topic.id]!!)
            assertTrue(twin.isReinforcementTwin)
            assertEquals(topic.id, twin.topicId)
            assertTrue(twin.options.contains(twin.correctAnswer))
            assertTrue(twin.explanationHebrew.isNotBlank())
        }
    }

    @Test
    fun `ltr math helpers classify pure math expressions and simple fractions accurately`() {
        assertTrue(isPureMathExpression("4,582"))
        assertTrue(isPureMathExpression("20 - 3 × 4"))
        assertTrue(isPureMathExpression("<"))
        assertFalse(isPureMathExpression("כן, שווה ל-1/2"))
        assertFalse(isPureMathExpression("20 מ'"))

        assertEquals("3" to "8", parseSimpleFraction("3/8"))
        assertEquals("4" to "7", parseSimpleFraction(" 4 / 7 "))
        assertEquals(null, parseSimpleFraction("20 - 4"))
    }

    @Test
    fun `gemini api client sends structured json request and parses interactions response`() = runTest {
        val server = MockWebServer()
        server.start()
        try {
            val mockJson = """
                {
                  "id": "v1_test_interaction",
                  "status": "completed",
                  "steps": [
                    {
                      "type": "model_output",
                      "content": [
                        {
                          "type": "text",
                          "text": "{\"questions\":[{\"topic_id\":\"arith_01_digit_value\",\"question_text\":\"מהו ערכה של הספרה 6 במספר?\",\"equation_ltr\":\"16,420\",\"options\":[\"6,000\",\"600\",\"60\",\"6\"],\"correct_answer\":\"6,000\",\"explanation_hebrew\":\"הספרה 6 נמצאת במקום האלפים ולכן ערכה 6,000.\"}]}"
                        }
                      ]
                    }
                  ]
                }
            """.trimIndent()
            server.enqueue(MockResponse().setResponseCode(200).setBody(mockJson))

            val client = GeminiApiClient(endpointUrl = server.url("/v1beta/interactions").toString())
            val topic = TopicCatalog.getById(TopicCatalog.ARITH_1_DIGIT_VALUE)
            val result = client.generateQuestionsForTopic(
                apiKey = "test-api-key-123",
                topic = topic,
                difficulty = Difficulty.MEDIUM,
                count = 1
            )

            assertTrue(result is GeminiResult.Success)
            val generated = (result as GeminiResult.Success).data
            assertEquals(1, generated.size)
            assertEquals("6,000", generated.first().correctAnswer)
            assertTrue(generated.first().isAiGenerated)

            val recorded = server.takeRequest()
            assertEquals("test-api-key-123", recorded.getHeader("x-goog-api-key"))
            assertEquals("2026-05-20", recorded.getHeader("Api-Revision"))
            val bodyStr = recorded.body.readUtf8()
            assertTrue(bodyStr.contains("\"model\":\"gemini-helium\""))
            assertTrue(bodyStr.contains("\"thinking_level\":\"minimal\""))
            assertTrue(bodyStr.contains("\"mime_type\":\"application/json\""))
        } finally {
            server.shutdown()
        }
    }

    @Test
    fun `gemini api client sanitizes invisible rtl marks and fails over on 503 high demand`() = runTest {
        // Verify WhatsApp/RTL bidi marks and spaces are stripped cleanly
        val dirtyKey = "\u200F\u200EAQ.Ab8TestKey-123_xyz \n\u200B"
        assertEquals("AQ.Ab8TestKey-123_xyz", GeminiApiClient.sanitizeApiKey(dirtyKey))

        val server = MockWebServer()
        server.start()
        try {
            // Primary model returns 503 high demand; fallback model (gemini-3.5-flash-lite) succeeds!
            server.enqueue(
                MockResponse().setResponseCode(503)
                    .setBody("""{"error":{"message":"currently experiencing high demand","code":"service_unavailable"}}""")
            )
            server.enqueue(
                MockResponse().setResponseCode(200)
                    .setBody("""{"status":"completed","steps":[{"type":"model_output","content":[{"type":"text","text":"{\"status\":\"ok\",\"greeting_hebrew\":\"החיבור תקין!\"}"}]}]}""")
            )

            val client = GeminiApiClient(endpointUrl = server.url("/v1/interactions").toString())
            val res = client.testConnection(dirtyKey)
            assertTrue(res is GeminiResult.Success)
            assertEquals("החיבור תקין!", (res as GeminiResult.Success).data)

            val req1 = server.takeRequest()
            val req2 = server.takeRequest()
            assertEquals("AQ.Ab8TestKey-123_xyz", req1.getHeader("x-goog-api-key"))
            assertTrue(req1.body.readUtf8().contains("\"model\":\"gemini-helium\""))
            assertTrue(req2.body.readUtf8().contains("\"model\":\"gemini-3.5-flash-lite\""))
        } finally {
            server.shutdown()
        }
    }

    @Test
    fun `gemini api client handles quota 429 and auth 401 gracefully without crashing`() = runTest {
        val server = MockWebServer()
        server.start()
        try {
            // Both primary and fallback return 429 -> reports 429 gracefully
            server.enqueue(MockResponse().setResponseCode(429).setBody("{}"))
            server.enqueue(MockResponse().setResponseCode(429).setBody("{}"))
            // 401 does not retry fallback -> immediately reports invalid key
            server.enqueue(MockResponse().setResponseCode(401).setBody("{}"))

            val client = GeminiApiClient(endpointUrl = server.url("/v1/interactions").toString())
            val quotaRes = client.testConnection("some-key")
            assertTrue(quotaRes is GeminiResult.Error)
            assertEquals(429, (quotaRes as GeminiResult.Error).httpCode)

            val authRes = client.testConnection("bad-key")
            assertTrue(authRes is GeminiResult.Error)
            assertEquals(401, (authRes as GeminiResult.Error).httpCode)
        } finally {
            server.shutdown()
        }
    }

    @Test
    fun `live gemini integration check when LIVE_GEMINI_TEST_KEY env var is provided`() = runTest {
        val liveKey = System.getenv("LIVE_GEMINI_TEST_KEY")?.trim().orEmpty()
        if (liveKey.isBlank()) return@runTest

        val client = GeminiApiClient()
        // Test with deliberate RTL invisible marks around the key to simulate mobile paste
        val pastedKey = "\u200F  $liveKey \u200E\n"
        val pingRes = client.testConnection(pastedKey)
        assertTrue("Expected live testConnection Success but got $pingRes", pingRes is GeminiResult.Success)

        val topic = TopicCatalog.getById(TopicCatalog.ARITH_9_WORD_PROBLEMS)
        val genRes = client.generateQuestionsForTopic(
            apiKey = pastedKey,
            topic = topic,
            difficulty = Difficulty.MEDIUM,
            count = 2
        )
        assertTrue("Expected live generateQuestionsForTopic Success but got $genRes", genRes is GeminiResult.Success)
        val questions = (genRes as GeminiResult.Success).data
        assertEquals(2, questions.size)
        questions.forEach { q ->
            assertTrue(q.options.contains(q.correctAnswer))
            assertTrue(q.explanationHebrew.isNotBlank())
        }
    }

    @Test
    fun `repository caches ai questions, samples 18 exam questions, and tracks mastery and combo`() = runTest {
        val server = MockWebServer()
        server.start()
        try {
            val mockJson = """
                {
                  "id": "v1_ai_batch",
                  "status": "completed",
                  "steps": [
                    {
                      "type": "model_output",
                      "content": [
                        {
                          "type": "text",
                          "text": "{\"questions\":[{\"topic_id\":\"geom_03_quadrilaterals\",\"question_text\":\"מי אני? כל זוויותיי ישרות וצלעותיי הנגדיות שוות.\",\"equation_ltr\":\"\",\"options\":[\"מלבן\",\"טרפז\",\"דלתון\",\"משולש\"],\"correct_answer\":\"מלבן\",\"explanation_hebrew\":\"למלבן 4 זוויות ישרות.\"}]}"
                        }
                      ]
                    }
                  ]
                }
            """.trimIndent()
            server.enqueue(MockResponse().setResponseCode(200).setBody(mockJson))

            val fakeDao = FakeInMemoryDao()
            val fakeStore = FakeKeyAndStatsStore()
            fakeStore.saveApiKey("valid-key", markVerified = true)
            val client = GeminiApiClient(endpointUrl = server.url("/v1beta/interactions").toString())
            val repo = HeshbonRepository(fakeDao, fakeStore, client)

            // 1. Exam simulation samples 18 questions covering all 17 topics
            val examSet = repo.buildExamSimulationSet(18)
            assertEquals(18, examSet.size)
            assertEquals(17, examSet.map { it.topicId }.distinct().size)

            // 2. AI generation caches into local DAO
            val quadTopic = TopicCatalog.getById(TopicCatalog.GEOM_3_QUADRILATERALS)
            val aiRes = repo.generateAndCacheAiQuestions(quadTopic, Difficulty.EASY, count = 1)
            assertTrue(aiRes is GeminiResult.Success)
            assertEquals(1, fakeDao.countAiQuestionsForTopic(TopicCatalog.GEOM_3_QUADRILATERALS))

            // 3. Three consecutive correct answers trigger combo bonus & MASTERED green status
            val sampleQ = examSet.first { it.topicId == TopicCatalog.ARITH_1_DIGIT_VALUE }
            val r1 = repo.recordQuestionAttempt(sampleQ, true)
            val r2 = repo.recordQuestionAttempt(sampleQ, true)
            val r3 = repo.recordQuestionAttempt(sampleQ, true)
            assertFalse(r1.comboActivated)
            assertFalse(r2.comboActivated)
            assertTrue(r3.comboActivated)
            assertEquals(sampleQ.difficulty.coinsReward * 2, r3.coinsAdded)

            val summaries = repo.getDetailedTopicSummaries()
            val arith1Summary = summaries.first { it.topic.id == TopicCatalog.ARITH_1_DIGIT_VALUE }
            assertNotNull(arith1Summary)
            assertEquals(MasteryStatus.MASTERED, arith1Summary.masteryStatus)
        } finally {
            server.shutdown()
        }
    }

    @Test
    fun avatarShopFireComboAndHintsWorkEndToEnd() = runTest {
        val dao = FakeInMemoryDao()
        val store = FakeKeyAndStatsStore()
        val repo = HeshbonRepository(dao, store, GeminiApiClient())
        repo.ensureSeedDataLoaded()

        // Choose avatar
        repo.setAvatar("fox")
        assertEquals("fox", repo.playerStatsFlow.value.avatarId)

        // Solve 3 questions in a row -> activates Fire Combo (2x stars and 2x coins)
        val q = repo.getQuestionsForStation(TopicCatalog.ARITH_1_DIGIT_VALUE).first()
        val r1 = repo.recordQuestionAttempt(q, true)
        val r2 = repo.recordQuestionAttempt(q, true)
        val r3 = repo.recordQuestionAttempt(q, true)
        assertEquals(false, r1.comboActivated)
        assertEquals(false, r2.comboActivated)
        assertEquals(true, r3.comboActivated)
        assertEquals(q.difficulty.starsReward * 2, r3.starsAdded)
        assertEquals(q.difficulty.coinsReward * 2, r3.coinsAdded)

        // Add coins and purchase accessory, background, and hints
        repo.addCoins(250)
        assertEquals(true, repo.purchaseItem("acc_crown"))
        assertEquals("acc_crown", repo.playerStatsFlow.value.accessoryId)

        assertEquals(true, repo.purchaseItem("bg_space"))
        assertEquals("bg_space", repo.playerStatsFlow.value.backgroundId)

        assertEquals(true, repo.purchaseItem(com.heshbon.mivdak.model.ShopCatalog.HINT_FREEZE))
        assertEquals(true, repo.purchaseItem(com.heshbon.mivdak.model.ShopCatalog.HINT_ELIMINATE))
        assertEquals(1, repo.playerStatsFlow.value.freezeHints)
        assertEquals(1, repo.playerStatsFlow.value.eliminateHints)

        assertEquals(true, repo.consumeHint(com.heshbon.mivdak.model.ShopCatalog.HINT_FREEZE))
        assertEquals(0, repo.playerStatsFlow.value.freezeHints)
        assertEquals(false, repo.consumeHint(com.heshbon.mivdak.model.ShopCatalog.HINT_FREEZE))

        // Every station workout returns >= 10 questions even with a difficulty filter
        for (topic in TopicCatalog.allTopics) {
            assertTrue(repo.getQuestionsForStation(topic.id, null).size >= 10)
            assertTrue(repo.getQuestionsForStation(topic.id, Difficulty.EASY).size >= 10)
        }
    }
}

private class FakeInMemoryDao : HeshbonDao {
    private val questions = linkedMapOf<String, QuestionEntity>()
    private val progress = linkedMapOf<String, TopicProgressEntity>()
    private val exams = mutableListOf<ExamResultEntity>()
    private val progressFlow = MutableStateFlow<List<TopicProgressEntity>>(emptyList())
    private val examsFlow = MutableStateFlow<List<ExamResultEntity>>(emptyList())

    override suspend fun countAllQuestions(): Int = questions.size
    override suspend fun countSeedQuestions(): Int =
        questions.values.count { !it.isAiGenerated }
    override suspend fun countAiQuestionsForTopic(topicId: String): Int =
        questions.values.count { it.topicId == topicId && it.isAiGenerated }

    override suspend fun getQuestionsByTopic(topicId: String): List<QuestionEntity> =
        questions.values.filter { it.topicId == topicId }

    override suspend fun getQuestionsByTopicAndDifficulty(topicId: String, difficulty: String): List<QuestionEntity> =
        questions.values.filter { it.topicId == topicId && it.difficultyName == difficulty }

    override suspend fun getAllQuestions(): List<QuestionEntity> = questions.values.toList()

    override suspend fun insertQuestions(questions: List<QuestionEntity>) {
        questions.forEach { this.questions[it.id] = it }
    }

    override fun observeAllProgress(): Flow<List<TopicProgressEntity>> = progressFlow
    override suspend fun getAllProgressSnapshot(): List<TopicProgressEntity> = progress.values.toList()
    override suspend fun getProgressForTopic(topicId: String): TopicProgressEntity? = progress[topicId]

    override suspend fun upsertProgress(progress: TopicProgressEntity) {
        this.progress[progress.topicId] = progress
        progressFlow.value = this.progress.values.toList()
    }

    override suspend fun clearAllProgress() {
        progress.clear()
        progressFlow.value = emptyList()
    }

    override suspend fun insertExamResult(result: ExamResultEntity) {
        exams.add(0, result.copy(id = (exams.size + 1).toLong()))
        examsFlow.value = exams.toList()
    }

    override fun observeRecentExams(): Flow<List<ExamResultEntity>> = examsFlow
}

private class FakeKeyAndStatsStore : ApiKeyAndStatsStore {
    private var apiKey = ""
    private var verified = false
    private var model = GeminiApiClient.DEFAULT_MODEL
    private val _stats = MutableStateFlow(PlayerStats())
    private val _hasKey = MutableStateFlow(false)

    override val playerStatsFlow: StateFlow<PlayerStats> = _stats
    override val hasValidApiKeyFlow: StateFlow<Boolean> = _hasKey

    override fun getApiKey(): String = apiKey
    override fun saveApiKey(apiKey: String, markVerified: Boolean) {
        this.apiKey = apiKey.trim()
        this.verified = markVerified && this.apiKey.isNotBlank()
        _hasKey.value = this.apiKey.isNotBlank()
    }

    override fun markApiKeyVerified(verified: Boolean) {
        this.verified = verified
    }

    override fun isApiKeyVerified(): Boolean = verified
    override fun getSelectedModel(): String = model
    override fun setSelectedModel(model: String) {
        this.model = model
    }

    override fun recordAnswerReward(isCorrect: Boolean, baseStars: Int, baseCoins: Int): RewardOutcome {
        val cur = _stats.value
        if (!isCorrect) {
            _stats.value = cur.copy(currentStreak = 0)
            return RewardOutcome(0, 0, 0, false)
        }
        val streak = cur.currentStreak + 1
        val combo = streak >= 3
        val mult = if (combo) 2 else 1
        val stars = (baseStars + if (streak % 5 == 0) 1 else 0) * mult
        val coins = baseCoins * mult
        _stats.value = cur.copy(
            totalStars = cur.totalStars + stars,
            totalCoins = cur.totalCoins + coins,
            currentStreak = streak,
            bestStreak = maxOf(cur.bestStreak, streak)
        )
        return RewardOutcome(stars, coins, streak, combo)
    }

    override fun recordExamCompleted(bonusStars: Int, bonusCoins: Int) {
        val cur = _stats.value
        _stats.value = cur.copy(
            totalStars = cur.totalStars + bonusStars,
            totalCoins = cur.totalCoins + bonusCoins,
            examsCompleted = cur.examsCompleted + 1
        )
    }

    override fun resetStats() {
        _stats.value = PlayerStats(avatarId = _stats.value.avatarId)
    }

    override fun setAvatar(avatarId: String) {
        _stats.value = _stats.value.copy(avatarId = avatarId)
    }

    override fun addCoins(coins: Int) {
        _stats.value = _stats.value.copy(totalCoins = _stats.value.totalCoins + coins)
    }

    override fun purchaseItem(itemId: String): Boolean {
        val item = com.heshbon.mivdak.model.ShopCatalog.findItem(itemId) ?: return false
        val cur = _stats.value
        if (cur.totalCoins < item.price) return false
        val isHint = item.category == com.heshbon.mivdak.model.ShopCategory.HINT
        if (!isHint && itemId in cur.ownedItems) return false
        var next = cur.copy(totalCoins = cur.totalCoins - item.price)
        next = when (itemId) {
            com.heshbon.mivdak.model.ShopCatalog.HINT_FREEZE -> next.copy(freezeHints = next.freezeHints + 1)
            com.heshbon.mivdak.model.ShopCatalog.HINT_ELIMINATE -> next.copy(eliminateHints = next.eliminateHints + 1)
            else -> next.copy(ownedItems = next.ownedItems + itemId)
        }
        _stats.value = next
        if (!isHint) equipItem(itemId)
        return true
    }

    override fun equipItem(itemId: String) {
        val item = com.heshbon.mivdak.model.ShopCatalog.findItem(itemId) ?: return
        val cur = _stats.value
        when (item.category) {
            com.heshbon.mivdak.model.ShopCategory.ACCESSORY ->
                _stats.value = cur.copy(accessoryId = if (cur.accessoryId == itemId) "" else itemId)
            com.heshbon.mivdak.model.ShopCategory.BACKGROUND ->
                _stats.value = cur.copy(backgroundId = itemId)
            com.heshbon.mivdak.model.ShopCategory.HINT -> Unit
        }
    }

    override fun consumeHint(hintId: String): Boolean {
        val cur = _stats.value
        return when (hintId) {
            com.heshbon.mivdak.model.ShopCatalog.HINT_FREEZE -> if (cur.freezeHints > 0) {
                _stats.value = cur.copy(freezeHints = cur.freezeHints - 1); true
            } else false
            com.heshbon.mivdak.model.ShopCatalog.HINT_ELIMINATE -> if (cur.eliminateHints > 0) {
                _stats.value = cur.copy(eliminateHints = cur.eliminateHints - 1); true
            } else false
            else -> false
        }
    }
}
