package com.heshbon.mivdak.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.heshbon.mivdak.model.InteractionType
import com.heshbon.mivdak.model.MathQuestion
import com.heshbon.mivdak.model.TopicCatalog
import com.heshbon.mivdak.ui.theme.EmeraldGreenDark
import com.heshbon.mivdak.ui.theme.EmeraldGreenLight

/**
 * Unified dispatcher rendering the appropriate specialized interactive engine
 * for each of the 17 topics, used across both Station Practice and Exam Marathon.
 */
@Composable
fun QuestionInteractiveBody(
    question: MathQuestion,
    isSubmitted: Boolean,
    selectedAnswer: String?,
    onSubmitAnswer: (String) -> Unit,
    eliminatedOptions: Set<String> = emptySet()
) {
    val effectiveQuestion = if (eliminatedOptions.isEmpty() || question.options.isEmpty()) {
        question
    } else {
        question.copy(options = question.options.filter { it !in eliminatedOptions })
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (eliminatedOptions.isNotEmpty()) {
            Surface(
                color = androidx.compose.ui.graphics.Color(0xFFFEF3C7),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "🧹 רמז הופעל: נמחקה תשובה שגויה (${eliminatedOptions.joinToString(", ")})",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = androidx.compose.ui.graphics.Color(0xFFB45309),
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }

        // Helpful visual unit conversion ladder for Geometry Station 5 (יחידות מידה)
        if (effectiveQuestion.topicId == TopicCatalog.GEOM_5_UNITS) {
            Surface(
                color = EmeraldGreenLight.copy(alpha = 0.6f),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                LtrMathBox(modifier = Modifier.padding(10.dp)) {
                    Text(
                        text = "1 km = 1,000 m   •   1 m = 100 cm   •   1 cm = 10 mm",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = EmeraldGreenDark
                    )
                }
            }
        }

        when (effectiveQuestion.interactionType) {
            InteractionType.DIGIT_HIGHLIGHT_VALUE -> {
                val highlight = effectiveQuestion.payload?.highlightDigitChar ?: ""
                HighlightedDigitNumberCard(
                    numberLtr = effectiveQuestion.equationLtr,
                    highlightDigit = highlight
                )
                effectiveQuestion.options.forEach { opt ->
                    MathOptionButton(
                        optionText = opt,
                        isSelected = selectedAnswer == opt,
                        isSubmitted = isSubmitted,
                        isCorrectOption = opt == effectiveQuestion.correctAnswer,
                        enabled = !isSubmitted,
                        onClick = { onSubmitAnswer(opt) }
                    )
                }
            }

            InteractionType.INEQUALITY_BUILDER -> {
                InequalityBuilderWidget(
                    question = effectiveQuestion,
                    isSubmitted = isSubmitted,
                    selectedAnswer = selectedAnswer,
                    onSubmitAnswer = onSubmitAnswer
                )
            }

            InteractionType.DECIMAL_BLOCKS_BUILDER -> {
                DecimalBlocksBuilderWidget(
                    question = effectiveQuestion,
                    isSubmitted = isSubmitted,
                    onSubmitAnswer = onSubmitAnswer
                )
            }

            InteractionType.VERTICAL_MATH_GRID -> {
                VerticalMathGridWidget(
                    question = effectiveQuestion,
                    isSubmitted = isSubmitted,
                    onSubmitAnswer = onSubmitAnswer
                )
            }

            InteractionType.ORDER_OF_OPERATIONS_STEPPER -> {
                OrderOfOperationsStepperWidget(
                    question = effectiveQuestion,
                    isSubmitted = isSubmitted,
                    selectedAnswer = selectedAnswer,
                    onSubmitAnswer = onSubmitAnswer
                )
            }

            InteractionType.TWO_STEP_WORD_PROBLEM -> {
                TwoStepWordProblemWidget(
                    question = effectiveQuestion,
                    isSubmitted = isSubmitted,
                    selectedAnswer = selectedAnswer,
                    onSubmitAnswer = onSubmitAnswer
                )
            }

            InteractionType.NUMBER_LINE -> {
                InteractiveNumberLineWidget(
                    question = effectiveQuestion,
                    isSubmitted = isSubmitted,
                    selectedAnswer = selectedAnswer,
                    onSubmitAnswer = onSubmitAnswer
                )
            }

            InteractionType.FRACTION_VISUAL -> {
                FractionVisualizerWidget(
                    question = effectiveQuestion,
                    isSubmitted = isSubmitted,
                    selectedAnswer = selectedAnswer,
                    onSubmitAnswer = onSubmitAnswer
                )
            }

            InteractionType.POLYGON_DIAGONALS -> {
                PolygonDiagonalsWidget(
                    question = effectiveQuestion,
                    isSubmitted = isSubmitted,
                    selectedAnswer = selectedAnswer,
                    onSubmitAnswer = onSubmitAnswer
                )
            }

            InteractionType.GEOMETRY_SHAPE_VISUAL -> {
                GeometryShapeVisualWidget(
                    question = effectiveQuestion,
                    isSubmitted = isSubmitted,
                    selectedAnswer = selectedAnswer,
                    onSubmitAnswer = onSubmitAnswer
                )
            }

            InteractionType.MULTIPLE_CHOICE -> {
                if (effectiveQuestion.equationLtr.isNotBlank() && effectiveQuestion.equationLtr != "?") {
                    val subtitle = if (effectiveQuestion.topicId == TopicCatalog.ARITH_8_SOLVED_EXPR_WORD) {
                        "התרגיל הפתור הנתון:"
                    } else {
                        null
                    }
                    LtrEquationBanner(
                        equationLtr = effectiveQuestion.equationLtr,
                        subtitleHebrew = subtitle
                    )
                }
                effectiveQuestion.options.forEach { opt ->
                    MathOptionButton(
                        optionText = opt,
                        isSelected = selectedAnswer == opt,
                        isSubmitted = isSubmitted,
                        isCorrectOption = opt == effectiveQuestion.correctAnswer,
                        enabled = !isSubmitted,
                        onClick = { onSubmitAnswer(opt) }
                    )
                }
            }
        }
    }
}
