package com.heshbon.mivdak.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Rich interactive metadata payload stored as JSON inside QuestionEntity so each of the 17
 * educational engines can render specialized interactive boards (vertical grid with carry boxes,
 * decimal blocks, interactive number line, pizza/bar fractions, interactive polygon diagonals,
 * triangles/quadrilaterals/rectangles Canvas drawings, and two-step word/order-of-ops flows).
 */
@Serializable
data class InteractivePayload(
    // Topic 1: Highlighted digit index inside equationLtr
    val highlightDigitChar: String? = null,
    val targetNumber: Int? = null,

    // Topic 3: Inequality mode ("SIGN" for <,=,> or "DIGIT" for missing digit 0..9)
    val inequalityLeft: String? = null,
    val inequalityRight: String? = null,
    val inequalityMode: String? = null, // "SIGN" or "DIGIT"

    // Topic 4: Decimal structure target value
    val decimalTarget: Int? = null,
    val extraHintGroups: String? = null,

    // Topic 5 & 10: Vertical arithmetic grid
    val verticalTop: Int? = null,
    val verticalBottom: Int? = null,
    val verticalOp: String? = null, // "+", "-", "×"

    // Topic 6: Order of operations two-step reduction
    val step1Prompt: String? = null,
    val step1Options: List<String> = emptyList(),
    val step1Correct: String? = null,
    val reducedExpressionLtr: String? = null,

    // Topic 9: Two-step word problems
    val expressionOptionsLtr: List<String> = emptyList(),
    val correctExpressionLtr: String? = null,

    // Topic 11: Number line
    val lineMin: Int? = null,
    val lineMax: Int? = null,
    val lineStep: Int? = null,
    val lineTarget: Int? = null,
    val lineMode: String? = null, // "DRAG_PIN" or "READ_PIN"

    // Topic 12: Fractions visual
    val fractionMode: String? = null, // "COLOR_PIZZA", "IDENTIFY_BAR", "COMPARE_BARS", "HALF_SORT"
    val numerator1: Int? = null,
    val denominator1: Int? = null,
    val numerator2: Int? = null,
    val denominator2: Int? = null,

    // Geometry 1: Interactive polygon diagonals
    val polygonSides: Int? = null,
    val polygonNameHebrew: String? = null,
    val diagonalMode: String? = null, // "DRAW_ALL", "FROM_ONE_VERTEX", "QUIZ"

    // Geometry 2, 3, 4: Visual shape canvas
    val shapeKind: String? = null,
    // e.g. "TRI_RIGHT_ISO", "TRI_OBTUSE_SCALENE", "TRI_ACUTE_EQUILATERAL", "TRI_RIGHT_SCALENE",
    // "QUAD_SQUARE", "QUAD_RECTANGLE", "QUAD_RHOMBUS", "QUAD_PARALLELOGRAM", "QUAD_TRAPEZOID", "QUAD_KITE",
    // "RECT_PERIMETER", "RECT_AREA"
    val rectWidth: Int? = null,
    val rectHeight: Int? = null,
    val unitLabel: String? = null
)

/**
 * Domain model for a single practice or exam question.
 */
@Serializable
data class MathQuestion(
    val id: String,
    @SerialName("topic_id")
    val topicId: String,
    @SerialName("question_text")
    val questionText: String,
    @SerialName("equation_ltr")
    val equationLtr: String = "",
    val options: List<String> = emptyList(),
    @SerialName("correct_answer")
    val correctAnswer: String,
    @SerialName("explanation_hebrew")
    val explanationHebrew: String,
    val difficulty: Difficulty = Difficulty.MEDIUM,
    val interactionType: InteractionType = InteractionType.MULTIPLE_CHOICE,
    val payload: InteractivePayload? = null,
    val isAiGenerated: Boolean = false,
    val isReinforcementTwin: Boolean = false
)

/**
 * Strict JSON schema DTO returned by Gemini API structured output.
 */
@Serializable
data class GeminiGeneratedBatchDto(
    val questions: List<GeminiQuestionDto>
)

@Serializable
data class GeminiQuestionDto(
    @SerialName("topic_id")
    val topicId: String,
    @SerialName("question_text")
    val questionText: String,
    @SerialName("equation_ltr")
    val equationLtr: String = "",
    val options: List<String>,
    @SerialName("correct_answer")
    val correctAnswer: String,
    @SerialName("explanation_hebrew")
    val explanationHebrew: String
)

data class TopicProgressSummary(
    val topic: StationTopic,
    val totalAnswered: Int,
    val correctCount: Int,
    val starsEarned: Int,
    val cachedAiQuestions: Int
) {
    val accuracyPercent: Int
        get() = if (totalAnswered == 0) 0 else ((correctCount * 100.0) / totalAnswered).toInt()

    val masteryStatus: MasteryStatus
        get() = when {
            totalAnswered == 0 -> MasteryStatus.NOT_STARTED
            accuracyPercent >= 80 && totalAnswered >= 3 -> MasteryStatus.MASTERED
            accuracyPercent >= 55 || totalAnswered < 3 -> MasteryStatus.PRACTICE_MORE
            else -> MasteryStatus.NEEDS_REINFORCEMENT
        }
}

data class PlayerStats(
    val totalStars: Int = 0,
    val totalCoins: Int = 0,
    val currentStreak: Int = 0,
    val bestStreak: Int = 0,
    val examsCompleted: Int = 0,
    val avatarId: String = "",
    val accessoryId: String = "",
    val backgroundId: String = ShopCatalog.DEFAULT_BACKGROUND_ID,
    val ownedItems: Set<String> = emptySet(),
    val freezeHints: Int = 0,
    val eliminateHints: Int = 0
)
