package com.heshbon.mivdak.data.local

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.heshbon.mivdak.model.Difficulty
import com.heshbon.mivdak.model.InteractionType
import com.heshbon.mivdak.model.InteractivePayload
import com.heshbon.mivdak.model.MathQuestion
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val dbJson = Json {
    ignoreUnknownKeys = true
    encodeDefaults = true
}

@Entity(
    tableName = "questions",
    indices = [Index(value = ["topicId"]), Index(value = ["isAiGenerated"])]
)
data class QuestionEntity(
    @PrimaryKey
    val id: String,
    val topicId: String,
    val questionText: String,
    val equationLtr: String,
    val optionsJson: String,
    val correctAnswer: String,
    val explanationHebrew: String,
    val difficultyName: String,
    val interactionTypeName: String,
    val payloadJson: String?,
    val isAiGenerated: Boolean,
    val createdAtEpochMs: Long
) {
    fun toDomain(): MathQuestion {
        val parsedOptions = runCatching {
            dbJson.decodeFromString<List<String>>(optionsJson)
        }.getOrDefault(emptyList())
        val parsedPayload = payloadJson?.let {
            runCatching { dbJson.decodeFromString<InteractivePayload>(it) }.getOrNull()
        }
        val diff = runCatching { Difficulty.valueOf(difficultyName) }.getOrDefault(Difficulty.MEDIUM)
        val interaction = runCatching {
            InteractionType.valueOf(interactionTypeName)
        }.getOrDefault(InteractionType.MULTIPLE_CHOICE)

        return MathQuestion(
            id = id,
            topicId = topicId,
            questionText = questionText,
            equationLtr = equationLtr,
            options = parsedOptions,
            correctAnswer = correctAnswer,
            explanationHebrew = explanationHebrew,
            difficulty = diff,
            interactionType = interaction,
            payload = parsedPayload,
            isAiGenerated = isAiGenerated
        )
    }

    companion object {
        fun fromDomain(question: MathQuestion, timestampMs: Long = System.currentTimeMillis()): QuestionEntity {
            return QuestionEntity(
                id = question.id,
                topicId = question.topicId,
                questionText = question.questionText,
                equationLtr = question.equationLtr,
                optionsJson = dbJson.encodeToString(question.options),
                correctAnswer = question.correctAnswer,
                explanationHebrew = question.explanationHebrew,
                difficultyName = question.difficulty.name,
                interactionTypeName = question.interactionType.name,
                payloadJson = question.payload?.let { dbJson.encodeToString(it) },
                isAiGenerated = question.isAiGenerated,
                createdAtEpochMs = timestampMs
            )
        }
    }
}

@Entity(tableName = "topic_progress")
data class TopicProgressEntity(
    @PrimaryKey
    val topicId: String,
    val totalAnswered: Int = 0,
    val correctCount: Int = 0,
    val starsEarned: Int = 0,
    val lastPracticedEpochMs: Long = 0L
)

@Entity(tableName = "exam_results")
data class ExamResultEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val totalQuestions: Int,
    val correctAnswers: Int,
    val scorePercent: Int,
    val weakTopicsCsv: String,
    val completedAtEpochMs: Long
)
