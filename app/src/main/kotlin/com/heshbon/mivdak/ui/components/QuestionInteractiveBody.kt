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
    onSubmitAnswer: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Helpful visual unit conversion ladder for Geometry Station 5 (יחידות מידה)
        if (question.topicId == TopicCatalog.GEOM_5_UNITS) {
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

        when (question.interactionType) {
            InteractionType.DIGIT_HIGHLIGHT_VALUE -> {
                val highlight = question.payload?.highlightDigitChar ?: ""
                HighlightedDigitNumberCard(
                    numberLtr = question.equationLtr,
                    highlightDigit = highlight
                )
                question.options.forEach { opt ->
                    MathOptionButton(
                        optionText = opt,
                        isSelected = selectedAnswer == opt,
                        isSubmitted = isSubmitted,
                        isCorrectOption = opt == question.correctAnswer,
                        enabled = !isSubmitted,
                        onClick = { onSubmitAnswer(opt) }
                    )
                }
            }

            InteractionType.INEQUALITY_BUILDER -> {
                InequalityBuilderWidget(
                    question = question,
                    isSubmitted = isSubmitted,
                    selectedAnswer = selectedAnswer,
                    onSubmitAnswer = onSubmitAnswer
                )
            }

            InteractionType.DECIMAL_BLOCKS_BUILDER -> {
                DecimalBlocksBuilderWidget(
                    question = question,
                    isSubmitted = isSubmitted,
                    onSubmitAnswer = onSubmitAnswer
                )
            }

            InteractionType.VERTICAL_MATH_GRID -> {
                VerticalMathGridWidget(
                    question = question,
                    isSubmitted = isSubmitted,
                    onSubmitAnswer = onSubmitAnswer
                )
            }

            InteractionType.ORDER_OF_OPERATIONS_STEPPER -> {
                OrderOfOperationsStepperWidget(
                    question = question,
                    isSubmitted = isSubmitted,
                    selectedAnswer = selectedAnswer,
                    onSubmitAnswer = onSubmitAnswer
                )
            }

            InteractionType.TWO_STEP_WORD_PROBLEM -> {
                TwoStepWordProblemWidget(
                    question = question,
                    isSubmitted = isSubmitted,
                    selectedAnswer = selectedAnswer,
                    onSubmitAnswer = onSubmitAnswer
                )
            }

            InteractionType.NUMBER_LINE -> {
                InteractiveNumberLineWidget(
                    question = question,
                    isSubmitted = isSubmitted,
                    selectedAnswer = selectedAnswer,
                    onSubmitAnswer = onSubmitAnswer
                )
            }

            InteractionType.FRACTION_VISUAL -> {
                FractionVisualizerWidget(
                    question = question,
                    isSubmitted = isSubmitted,
                    selectedAnswer = selectedAnswer,
                    onSubmitAnswer = onSubmitAnswer
                )
            }

            InteractionType.POLYGON_DIAGONALS -> {
                PolygonDiagonalsWidget(
                    question = question,
                    isSubmitted = isSubmitted,
                    selectedAnswer = selectedAnswer,
                    onSubmitAnswer = onSubmitAnswer
                )
            }

            InteractionType.GEOMETRY_SHAPE_VISUAL -> {
                GeometryShapeVisualWidget(
                    question = question,
                    isSubmitted = isSubmitted,
                    selectedAnswer = selectedAnswer,
                    onSubmitAnswer = onSubmitAnswer
                )
            }

            InteractionType.MULTIPLE_CHOICE -> {
                if (question.equationLtr.isNotBlank() && question.equationLtr != "?") {
                    val subtitle = if (question.topicId == TopicCatalog.ARITH_8_SOLVED_EXPR_WORD) {
                        "התרגיל הפתור הנתון:"
                    } else {
                        null
                    }
                    LtrEquationBanner(
                        equationLtr = question.equationLtr,
                        subtitleHebrew = subtitle
                    )
                }
                question.options.forEach { opt ->
                    MathOptionButton(
                        optionText = opt,
                        isSelected = selectedAnswer == opt,
                        isSubmitted = isSubmitted,
                        isCorrectOption = opt == question.correctAnswer,
                        enabled = !isSubmitted,
                        onClick = { onSubmitAnswer(opt) }
                    )
                }
            }
        }
    }
}
