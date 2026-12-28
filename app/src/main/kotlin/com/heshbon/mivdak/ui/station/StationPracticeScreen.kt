package com.heshbon.mivdak.ui.station

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.heshbon.mivdak.HeshbonApp
import com.heshbon.mivdak.data.gemini.GeminiResult
import com.heshbon.mivdak.data.security.RewardOutcome
import com.heshbon.mivdak.model.Difficulty
import com.heshbon.mivdak.model.Kingdom
import com.heshbon.mivdak.model.MathQuestion
import com.heshbon.mivdak.model.TopicCatalog
import com.heshbon.mivdak.ui.components.LtrMathBox
import com.heshbon.mivdak.ui.components.QuestionInteractiveBody
import com.heshbon.mivdak.ui.components.isPureMathExpression
import com.heshbon.mivdak.ui.theme.EmeraldGreen
import com.heshbon.mivdak.ui.theme.EmeraldGreenDark
import com.heshbon.mivdak.ui.theme.EmeraldGreenLight
import com.heshbon.mivdak.ui.theme.GoldAmber
import com.heshbon.mivdak.ui.theme.GoldAmberLight
import com.heshbon.mivdak.ui.theme.InkDark
import com.heshbon.mivdak.ui.theme.MasteryGreen
import com.heshbon.mivdak.ui.theme.PurpleMagic
import com.heshbon.mivdak.ui.theme.PurpleMagicLight
import com.heshbon.mivdak.ui.theme.RoyalBlue
import com.heshbon.mivdak.ui.theme.RoyalBlueDark
import com.heshbon.mivdak.ui.theme.RoyalBlueLight
import com.heshbon.mivdak.ui.theme.WarmOrange
import com.heshbon.mivdak.ui.theme.WarmOrangeLight
import kotlinx.coroutines.launch

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StationPracticeScreen(
    topicId: String,
    onBackToMap: () -> Unit
) {
    val app = LocalContext.current.applicationContext as HeshbonApp
    val repository = remember { app.repository }
    val topic = remember(topicId) { TopicCatalog.getById(topicId) }
    val playerStats by repository.playerStatsFlow.collectAsStateWithLifecycle()
    val hasApiKey by repository.hasApiKeyFlow.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()

    val questionsQueue = remember(topicId) { mutableStateListOf<MathQuestion>() }
    var currentIndex by remember(topicId) { mutableIntStateOf(0) }
    var selectedDifficulty by remember(topicId) { mutableStateOf<Difficulty?>(null) }
    var aiGenDifficulty by remember(topicId) { mutableStateOf(Difficulty.MEDIUM) }

    var selectedAnswer by remember { mutableStateOf<String?>(null) }
    var isSubmitted by remember { mutableStateOf(false) }
    var isAnswerCorrect by remember { mutableStateOf(false) }
    var lastReward by remember { mutableStateOf<RewardOutcome?>(null) }

    var isGeneratingAi by remember { mutableStateOf(false) }
    var aiStatusMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(topicId, selectedDifficulty) {
        val loaded = repository.getQuestionsForStation(topicId, selectedDifficulty)
        questionsQueue.clear()
        questionsQueue.addAll(loaded)
        currentIndex = 0
        selectedAnswer = null
        isSubmitted = false
        lastReward = null
    }

    val currentQuestion = questionsQueue.getOrNull(currentIndex)
    val isGeometry = topic.kingdom == Kingdom.VALLEY_OF_SHAPES
    val themeColor = if (isGeometry) EmeraldGreen else RoyalBlue
    val themeLight = if (isGeometry) EmeraldGreenLight else RoyalBlueLight

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        // Top Bar with Station Title & Live Rewards
        Surface(
            color = themeLight,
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
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    IconButton(onClick = onBackToMap) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "חזרה למפה",
                            tint = InkDark
                        )
                    }
                    Text(text = topic.iconEmoji, fontSize = 24.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "תחנה ${topic.stationNumber}: ${topic.titleHebrew}",
                            style = MaterialTheme.typography.titleMedium,
                            color = InkDark
                        )
                        Text(
                            text = topic.kingdom.titleHebrew,
                            fontSize = 12.sp,
                            color = Color(0xFF475569)
                        )
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("⭐ ${playerStats.totalStars}", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Text("🪙 ${playerStats.totalCoins}", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    if (playerStats.currentStreak >= 2) {
                        Text("🔥 ${playerStats.currentStreak}", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = WarmOrange)
                    }
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Streak Combo Bonus Banner!
            if (playerStats.currentStreak >= 3) {
                Surface(
                    color = GoldAmberLight,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.5.dp, GoldAmber),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "🔥 קומבו בונוס פעיל! רצף של ${playerStats.currentStreak} תשובות נכונות מעניק ×2 מטבעות!",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFB45309),
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    )
                }
            }

            // AI Question Generation Card (Shown whenever API Key is configured!)
            if (hasApiKey) {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = PurpleMagicLight.copy(alpha = 0.55f)),
                    border = BorderStroke(1.5.dp, PurpleMagic.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = PurpleMagic)
                                Text(
                                    text = "מחולל תרגילים חכם (Gemini AI)",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = PurpleMagic
                                )
                            }
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Difficulty.entries.forEach { diff ->
                                    FilterChip(
                                        selected = aiGenDifficulty == diff,
                                        onClick = { aiGenDifficulty = diff },
                                        label = { Text(diff.labelHebrew, fontSize = 13.sp) }
                                    )
                                }
                            }
                        }

                        Button(
                            onClick = {
                                isGeneratingAi = true
                                aiStatusMessage = null
                                scope.launch {
                                    when (val res = repository.generateAndCacheAiQuestions(topic, aiGenDifficulty, count = 4)) {
                                        is GeminiResult.Success -> {
                                            val insertPos = (currentIndex + 1).coerceAtMost(questionsQueue.size)
                                            questionsQueue.addAll(insertPos, res.data)
                                            currentIndex = insertPos
                                            selectedAnswer = null
                                            isSubmitted = false
                                            aiStatusMessage = "✨ נוצרו ונשמרו במכשיר ${res.data.size} תרגילים חדשים ברמת '${aiGenDifficulty.labelHebrew}'!"
                                        }
                                        is GeminiResult.Error -> {
                                            aiStatusMessage = res.userMessageHebrew
                                        }
                                    }
                                    isGeneratingAi = false
                                }
                            },
                            enabled = !isGeneratingAi,
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = PurpleMagic),
                            modifier = Modifier
                                .fillMaxWidth()
                                .defaultMinSize(minHeight = 48.dp)
                        ) {
                            if (isGeneratingAi) {
                                CircularProgressIndicator(
                                    color = Color.White,
                                    strokeWidth = 2.5.dp,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text("יוצר תרגילים חדשים עם AI...")
                            } else {
                                Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("צור תרגילים חדשים עם AI (${aiGenDifficulty.labelHebrew})", fontWeight = FontWeight.Bold)
                            }
                        }

                        aiStatusMessage?.let { msg ->
                            Text(
                                text = msg,
                                style = MaterialTheme.typography.bodyMedium,
                                color = InkDark,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }

            // Difficulty Filter Row
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("סינון קושי:", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                FilterChip(
                    selected = selectedDifficulty == null,
                    onClick = { selectedDifficulty = null },
                    label = { Text("הכל") }
                )
                Difficulty.entries.forEach { diff ->
                    FilterChip(
                        selected = selectedDifficulty == diff,
                        onClick = { selectedDifficulty = diff },
                        label = { Text(diff.labelHebrew) }
                    )
                }
            }

            if (currentQuestion == null) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = themeColor)
                }
            } else {
                // Question Header Card
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(2.dp, themeColor.copy(alpha = 0.3f)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Surface(
                                    color = themeLight,
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = "שאלה ${currentIndex + 1} מתוך ${questionsQueue.size}",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isGeometry) EmeraldGreenDark else RoyalBlueDark,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                if (currentQuestion.isReinforcementTwin) {
                                    Surface(
                                        color = WarmOrangeLight,
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text(
                                            text = "💪 שאלת חיזוק לביטחון!",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = WarmOrange,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                } else if (currentQuestion.isAiGenerated) {
                                    Surface(
                                        color = PurpleMagicLight,
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text(
                                            text = "✨ נוצר עם AI",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = PurpleMagic,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }

                            Text(
                                text = "רמה: ${currentQuestion.difficulty.labelHebrew}",
                                fontSize = 13.sp,
                                color = Color(0xFF64748B),
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        Text(
                            text = currentQuestion.questionText,
                            style = MaterialTheme.typography.headlineSmall,
                            color = InkDark
                        )

                        QuestionInteractiveBody(
                            question = currentQuestion,
                            isSubmitted = isSubmitted,
                            selectedAnswer = selectedAnswer,
                            onSubmitAnswer = { userAns ->
                                if (!isSubmitted) {
                                    selectedAnswer = userAns
                                    val normalizedUser = userAns.replace(",", "").trim()
                                    val normalizedExpected = currentQuestion.correctAnswer.replace(",", "").trim()
                                    val correct = normalizedUser.equals(normalizedExpected, ignoreCase = true) ||
                                        userAns.trim() == currentQuestion.correctAnswer.trim()
                                    isAnswerCorrect = correct
                                    isSubmitted = true

                                    scope.launch {
                                        val reward = repository.recordQuestionAttempt(currentQuestion, correct)
                                        lastReward = reward
                                        if (!correct) {
                                            // Immediately queue a similar twin question right after this one!
                                            val twin = repository.buildReinforcementQuestion(currentQuestion)
                                            val nextPos = (currentIndex + 1).coerceAtMost(questionsQueue.size)
                                            questionsQueue.add(nextPos, twin)
                                        }
                                    }
                                }
                            }
                        )
                    }
                }

                // Friendly Feedback & Mistake-Learning Panel
                if (isSubmitted) {
                    FeedbackAndExplanationCard(
                        question = currentQuestion,
                        userAnswer = selectedAnswer.orEmpty(),
                        isCorrect = isAnswerCorrect,
                        reward = lastReward,
                        onNextQuestion = {
                            if (currentIndex + 1 < questionsQueue.size) {
                                currentIndex += 1
                            } else {
                                currentIndex = 0
                            }
                            selectedAnswer = null
                            isSubmitted = false
                            lastReward = null
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun FeedbackAndExplanationCard(
    question: MathQuestion,
    userAnswer: String,
    isCorrect: Boolean,
    reward: RewardOutcome?,
    onNextQuestion: () -> Unit
) {
    val bgColor = if (isCorrect) Color(0xFFECFDF5) else WarmOrangeLight.copy(alpha = 0.7f)
    val borderColor = if (isCorrect) MasteryGreen else WarmOrange

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        border = BorderStroke(2.dp, borderColor),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (isCorrect) {
                Text(
                    text = if (reward?.comboActivated == true) {
                        "🌟 פנטסטי! קומבו בונוס! (+${reward.starsAdded} ⭐  +${reward.coinsAdded} 🪙)"
                    } else {
                        "🎉 כל הכבוד! תשובה מדויקת! (+${reward?.starsAdded ?: 1} ⭐  +${reward?.coinsAdded ?: 10} 🪙)"
                    },
                    style = MaterialTheme.typography.titleLarge,
                    color = MasteryGreen
                )
            } else {
                // Warm, non-threatening learning-from-mistakes explanation
                Text(
                    text = "💡 כמעט! בואו נבדוק יחד איך פותרים:",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color(0xFFB45309)
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("סימנתם:", fontWeight = FontWeight.SemiBold)
                    if (isPureMathExpression(userAnswer)) {
                        LtrMathBox { Text(userAnswer, fontWeight = FontWeight.Bold, color = WarmOrange) }
                    } else {
                        Text(userAnswer, fontWeight = FontWeight.Bold, color = WarmOrange)
                    }
                    Text("•  הפתרון הנכון:", fontWeight = FontWeight.SemiBold)
                    if (isPureMathExpression(question.correctAnswer)) {
                        LtrMathBox { Text(question.correctAnswer, fontWeight = FontWeight.Bold, color = MasteryGreen) }
                    } else {
                        Text(question.correctAnswer, fontWeight = FontWeight.Bold, color = MasteryGreen)
                    }
                }
            }

            // Step-by-step Hebrew explanation
            Surface(
                color = Color.White,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "📘 הסבר: ${question.explanationHebrew}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = InkDark,
                    modifier = Modifier.padding(14.dp)
                )
            }

            Button(
                onClick = onNextQuestion,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isCorrect) MasteryGreen else RoyalBlue
                ),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 56.dp)
            ) {
                Text(
                    text = if (isCorrect) {
                        "המשך לשאלה הבאה ⬅️"
                    } else {
                        "💪 הבנתי! תנו לי שאלה דומה לתיקון וחיזוק הביטחון!"
                    },
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}
