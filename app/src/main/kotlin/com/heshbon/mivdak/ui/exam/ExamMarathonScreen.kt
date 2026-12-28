package com.heshbon.mivdak.ui.exam

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.heshbon.mivdak.HeshbonApp
import com.heshbon.mivdak.model.MathQuestion
import com.heshbon.mivdak.model.TopicCatalog
import com.heshbon.mivdak.ui.components.LtrMathBox
import com.heshbon.mivdak.ui.components.QuestionInteractiveBody
import com.heshbon.mivdak.ui.components.isPureMathExpression
import com.heshbon.mivdak.ui.theme.GoldAmber
import com.heshbon.mivdak.ui.theme.GoldAmberLight
import com.heshbon.mivdak.ui.theme.InkDark
import com.heshbon.mivdak.ui.theme.MasteryGreen
import com.heshbon.mivdak.ui.theme.NeedsHelpRed
import com.heshbon.mivdak.ui.theme.PracticeOrange
import com.heshbon.mivdak.ui.theme.RoyalBlue
import com.heshbon.mivdak.ui.theme.RoyalBlueDark
import com.heshbon.mivdak.ui.theme.RoyalBlueLight
import com.heshbon.mivdak.ui.theme.WarmOrangeLight
import kotlinx.coroutines.launch

private data class ExamAttemptRecord(
    val question: MathQuestion,
    val userAnswer: String,
    val isCorrect: Boolean
)

@Composable
fun ExamMarathonScreen(
    questionCount: Int,
    onBackToMap: () -> Unit,
    onPracticeTopic: (String) -> Unit
) {
    val app = LocalContext.current.applicationContext as HeshbonApp
    val repository = remember { app.repository }
    val scope = rememberCoroutineScope()

    var examQuestions by remember { mutableStateOf<List<MathQuestion>>(emptyList()) }
    var currentIndex by remember { mutableIntStateOf(0) }
    val attempts = remember { mutableStateListOf<ExamAttemptRecord>() }
    var isExamFinished by remember { mutableStateOf(false) }

    LaunchedEffect(questionCount) {
        examQuestions = repository.buildExamSimulationSet(questionCount.coerceIn(15, 20))
        currentIndex = 0
        attempts.clear()
        isExamFinished = false
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        Surface(
            color = GoldAmberLight,
            shadowElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBackToMap) {
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "יציאה מהמבחן")
                    }
                    Text(
                        text = "🏆 מרתון מבחן מחצית א'",
                        style = MaterialTheme.typography.titleLarge,
                        color = InkDark
                    )
                }
                if (examQuestions.isNotEmpty() && !isExamFinished) {
                    Text(
                        text = "שאלה ${currentIndex + 1} / ${examQuestions.size}",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF92400E)
                    )
                }
            }
        }

        if (examQuestions.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = RoyalBlue)
            }
        } else if (!isExamFinished) {
            val currentQ = examQuestions[currentIndex]
            val topic = TopicCatalog.getById(currentQ.topicId)

            LinearProgressIndicator(
                progress = { (currentIndex + 1).toFloat() / examQuestions.size.toFloat() },
                color = GoldAmber,
                trackColor = Color(0xFFE2E8F0),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(2.dp, GoldAmber),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Surface(
                            color = RoyalBlueLight,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = "${topic.iconEmoji} ${topic.titleHebrew}",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = RoyalBlueDark,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }

                        Text(
                            text = currentQ.questionText,
                            style = MaterialTheme.typography.headlineSmall,
                            color = InkDark
                        )

                        QuestionInteractiveBody(
                            question = currentQ,
                            isSubmitted = false,
                            selectedAnswer = null,
                            onSubmitAnswer = { userAns ->
                                val normUser = userAns.replace(",", "").trim()
                                val normExpected = currentQ.correctAnswer.replace(",", "").trim()
                                val correct = normUser.equals(normExpected, ignoreCase = true) ||
                                    userAns.trim() == currentQ.correctAnswer.trim()

                                attempts.add(ExamAttemptRecord(currentQ, userAns, correct))
                                scope.launch {
                                    repository.recordQuestionAttempt(currentQ, correct)
                                    if (currentIndex + 1 < examQuestions.size) {
                                        currentIndex += 1
                                    } else {
                                        val missedTopicTitles = attempts
                                            .filter { !it.isCorrect }
                                            .map { TopicCatalog.getById(it.question.topicId).titleHebrew }
                                            .distinct()
                                        repository.recordExamSimulationFinished(
                                            totalQuestions = examQuestions.size,
                                            correctAnswers = attempts.count { it.isCorrect },
                                            weakTopicTitles = missedTopicTitles
                                        )
                                        isExamFinished = true
                                    }
                                }
                            }
                        )
                    }
                }
            }
        } else {
            ExamSummaryContent(
                attempts = attempts,
                onBackToMap = onBackToMap,
                onPracticeTopic = onPracticeTopic
            )
        }
    }
}

@Composable
private fun ExamSummaryContent(
    attempts: List<ExamAttemptRecord>,
    onBackToMap: () -> Unit,
    onPracticeTopic: (String) -> Unit
) {
    val total = attempts.size.coerceAtLeast(1)
    val correctCount = attempts.count { it.isCorrect }
    val scorePercent = ((correctCount * 100.0) / total).toInt()
    val missedAttempts = attempts.filter { !it.isCorrect }
    val weakTopics = missedAttempts.map { TopicCatalog.getById(it.question.topicId) }.distinctBy { it.id }

    val badgeColor = when {
        scorePercent >= 85 -> MasteryGreen
        scorePercent >= 65 -> PracticeOrange
        else -> NeedsHelpRed
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(3.dp, badgeColor),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = if (scorePercent >= 85) "🏆 אלופי כיתה ד'!" else "🌟 כל הכבוד על סיום המרתון!",
                    style = MaterialTheme.typography.headlineMedium,
                    color = InkDark
                )
                Text(
                    text = "$scorePercent%",
                    fontSize = 44.sp,
                    fontWeight = FontWeight.Bold,
                    color = badgeColor
                )
                Text(
                    text = "פתרתם נכון $correctCount מתוך $total שאלות במבחן המשולב",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color(0xFF475569)
                )
                Surface(
                    color = GoldAmberLight,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "בונוס סיום מבחן: +${(correctCount / 3).coerceAtLeast(1)} ⭐   +${correctCount * 10} 🪙",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF92400E),
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }
        }

        if (weakTopics.isNotEmpty()) {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = WarmOrangeLight.copy(alpha = 0.6f)),
                border = BorderStroke(1.5.dp, PracticeOrange),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "🎯 תחנות שמומלץ לחזק לקראת המבחן:",
                        style = MaterialTheme.typography.titleLarge,
                        color = InkDark
                    )
                    weakTopics.forEach { topic ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${topic.iconEmoji} ${topic.titleHebrew}",
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.weight(1f)
                            )
                            FilledTonalButton(onClick = { onPracticeTopic(topic.id) }) {
                                Text("תרגל תחנה זו")
                            }
                        }
                    }
                }
            }
        }

        if (missedAttempts.isNotEmpty()) {
            Text(
                text = "📘 למידה והסברים לשאלות שבהן התבלבלנו:",
                style = MaterialTheme.typography.titleLarge,
                color = InkDark
            )
            missedAttempts.forEach { rec ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, Color(0xFFCBD5E1)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = rec.question.questionText,
                            style = MaterialTheme.typography.titleMedium,
                            color = InkDark
                        )
                        if (rec.question.equationLtr.isNotBlank() && rec.question.equationLtr != "?") {
                            LtrMathBox {
                                Text(
                                    text = rec.question.equationLtr,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    color = RoyalBlueDark
                                )
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("עניתם:", fontWeight = FontWeight.SemiBold)
                            if (isPureMathExpression(rec.userAnswer)) {
                                LtrMathBox { Text(rec.userAnswer, color = PracticeOrange, fontWeight = FontWeight.Bold) }
                            } else {
                                Text(rec.userAnswer, color = PracticeOrange, fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("תשובה נכונה:", fontWeight = FontWeight.SemiBold)
                            if (isPureMathExpression(rec.question.correctAnswer)) {
                                LtrMathBox { Text(rec.question.correctAnswer, color = MasteryGreen, fontWeight = FontWeight.Bold) }
                            } else {
                                Text(rec.question.correctAnswer, color = MasteryGreen, fontWeight = FontWeight.Bold)
                            }
                        }
                        Text(
                            text = "💡 ${rec.question.explanationHebrew}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFF334155)
                        )
                    }
                }
            }
        }

        Button(
            onClick = onBackToMap,
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue),
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 56.dp)
        ) {
            Text("חזרה למפת הממלכות 🏰", style = MaterialTheme.typography.titleMedium)
        }
        Spacer(modifier = Modifier.height(20.dp))
    }
}
