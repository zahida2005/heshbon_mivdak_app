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
import com.heshbon.mivdak.model.ShopCatalog
import com.heshbon.mivdak.model.TopicCatalog
import com.heshbon.mivdak.ui.components.AvatarBadge
import com.heshbon.mivdak.ui.components.LtrMathBox
import com.heshbon.mivdak.ui.components.QuestionInteractiveBody
import com.heshbon.mivdak.ui.components.QuestionTimerAndHintsBar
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
import kotlinx.coroutines.delay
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
    var roundNumber by remember(topicId) { mutableIntStateOf(0) }
    var isStationCompleted by remember(topicId) { mutableStateOf(false) }
    var sessionAnswered by remember(topicId) { mutableIntStateOf(0) }
    var sessionCorrect by remember(topicId) { mutableIntStateOf(0) }
    var sessionStarsEarned by remember(topicId) { mutableIntStateOf(0) }
    var sessionCoinsEarned by remember(topicId) { mutableIntStateOf(0) }

    var selectedDifficulty by remember(topicId) { mutableStateOf<Difficulty?>(null) }
    var aiGenDifficulty by remember(topicId) { mutableStateOf(Difficulty.MEDIUM) }

    var selectedAnswer by remember { mutableStateOf<String?>(null) }
    var isSubmitted by remember { mutableStateOf(false) }
    var isAnswerCorrect by remember { mutableStateOf(false) }
    var lastReward by remember { mutableStateOf<RewardOutcome?>(null) }
    var speedBonusAwarded by remember { mutableIntStateOf(0) }

    // Timer & Hints per question
    var secondsLeft by remember { mutableIntStateOf(30) }
    var isTimerFrozen by remember { mutableStateOf(false) }
    var eliminatedOptions by remember { mutableStateOf<Set<String>>(emptySet()) }
    var hintNotice by remember { mutableStateOf<String?>(null) }

    var isGeneratingAi by remember { mutableStateOf(false) }
    var aiStatusMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(topicId, selectedDifficulty, roundNumber) {
        val loaded = repository.getQuestionsForStation(topicId, selectedDifficulty)
        questionsQueue.clear()
        questionsQueue.addAll(loaded)
        currentIndex = 0
        isStationCompleted = false
        sessionAnswered = 0
        sessionCorrect = 0
        sessionStarsEarned = 0
        sessionCoinsEarned = 0
        selectedAnswer = null
        isSubmitted = false
        lastReward = null
        speedBonusAwarded = 0
        secondsLeft = 30
        isTimerFrozen = false
        eliminatedOptions = emptySet()
        hintNotice = null
    }

    val currentQuestion = questionsQueue.getOrNull(currentIndex)

    // Reset per-question timer & hints when question index changes
    LaunchedEffect(currentIndex, currentQuestion?.id) {
        secondsLeft = 30
        isTimerFrozen = false
        eliminatedOptions = emptySet()
        hintNotice = null
        speedBonusAwarded = 0
    }

    LaunchedEffect(currentIndex, currentQuestion?.id, isSubmitted, isTimerFrozen) {
        while (!isSubmitted && !isTimerFrozen && secondsLeft > 0) {
            delay(1_000L)
            if (!isSubmitted && !isTimerFrozen && secondsLeft > 0) {
                secondsLeft -= 1
            }
        }
    }

    val isGeometry = topic.kingdom == Kingdom.VALLEY_OF_SHAPES
    val themeColor = if (isGeometry) EmeraldGreen else RoyalBlue
    val themeLight = if (isGeometry) EmeraldGreenLight else RoyalBlueLight

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        // Top Bar with Station Title, Avatar & Live Rewards
        Surface(
            color = themeLight,
            shadowElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 8.dp),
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
                    AvatarBadge(
                        avatarId = playerStats.avatarId,
                        accessoryId = playerStats.accessoryId,
                        sizeDp = 36.dp
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${topic.iconEmoji} תחנה ${topic.stationNumber}: ${topic.titleHebrew}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = InkDark,
                            maxLines = 1
                        )
                        Text(
                            text = topic.kingdom.titleHebrew,
                            fontSize = 11.sp,
                            color = Color(0xFF475569),
                            maxLines = 1
                        )
                    }
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("⭐${playerStats.totalStars}", fontWeight = FontWeight.Bold, fontSize = 13.sp, maxLines = 1, softWrap = false)
                    Text("🪙${playerStats.totalCoins}", fontWeight = FontWeight.Bold, fontSize = 13.sp, maxLines = 1, softWrap = false)
                    if (playerStats.currentStreak >= 2) {
                        Text("🔥${playerStats.currentStreak}", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = WarmOrange, maxLines = 1, softWrap = false)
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
            // Fire Combo Bonus Banner!
            if (playerStats.currentStreak >= 3) {
                Surface(
                    color = GoldAmberLight,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.5.dp, GoldAmber),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "🔥 קומבו אש פעיל! רצף של ${playerStats.currentStreak} תשובות נכונות מעניק כפול נקודות (×2 כוכבים ומטבעות)!",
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
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Difficulty.entries.forEach { diff ->
                                FilterChip(
                                    selected = aiGenDifficulty == diff,
                                    onClick = { aiGenDifficulty = diff },
                                    label = { Text(diff.labelHebrew, fontSize = 13.sp, maxLines = 1, softWrap = false) }
                                )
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

            // Difficulty Filter FlowRow (prevents squeezing on narrow phones)
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                FilterChip(
                    selected = selectedDifficulty == null,
                    onClick = { selectedDifficulty = null },
                    label = { Text("כל הרמות", maxLines = 1, softWrap = false) }
                )
                Difficulty.entries.forEach { diff ->
                    FilterChip(
                        selected = selectedDifficulty == diff,
                        onClick = { selectedDifficulty = diff },
                        label = { Text(diff.labelHebrew, maxLines = 1, softWrap = false) }
                    )
                }
            }

            if (isStationCompleted) {
                StationCompletedSummaryCard(
                    topicTitle = "תחנה ${topic.stationNumber}: ${topic.titleHebrew}",
                    topicEmoji = topic.iconEmoji,
                    totalAnswered = sessionAnswered,
                    correctCount = sessionCorrect,
                    starsEarned = sessionStarsEarned,
                    coinsEarned = sessionCoinsEarned,
                    accentColor = themeColor,
                    onBackToMap = onBackToMap,
                    onStartNewRound = { roundNumber += 1 }
                )
            } else if (currentQuestion == null) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = themeColor)
                }
            } else {
                // Question Card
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
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Surface(
                                color = themeLight,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = "שאלה ${currentIndex + 1} מתוך ${questionsQueue.size}",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isGeometry) EmeraldGreenDark else RoyalBlueDark,
                                    maxLines = 1,
                                    softWrap = false,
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
                                        maxLines = 1,
                                        softWrap = false,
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
                                        maxLines = 1,
                                        softWrap = false,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            Surface(
                                color = Color(0xFFF1F5F9),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = "רמה: ${currentQuestion.difficulty.labelHebrew}",
                                    fontSize = 13.sp,
                                    color = Color(0xFF475569),
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1,
                                    softWrap = false,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }

                        // Speed-Bonus Timer & Consumable Hints Bar
                        if (!isSubmitted) {
                            val wrongCandidates = currentQuestion.options.filter { opt ->
                                opt.trim() != currentQuestion.correctAnswer.trim() && opt !in eliminatedOptions
                            }
                            val canEliminate = currentQuestion.options.size >= 3 && wrongCandidates.isNotEmpty()

                            QuestionTimerAndHintsBar(
                                secondsLeft = secondsLeft,
                                isFrozen = isTimerFrozen,
                                freezeHintsCount = playerStats.freezeHints,
                                eliminateHintsCount = playerStats.eliminateHints,
                                canEliminateOption = canEliminate,
                                onUseFreeze = {
                                    if (repository.consumeHint(ShopCatalog.HINT_FREEZE)) {
                                        isTimerFrozen = true
                                        hintNotice = "❄️ שעון העצר הוקפא! בונוס המהירות (+1 🪙) שמור לכם!"
                                    } else {
                                        hintNotice = "אין רמזי 'שעון עצר קפוא' במלאי – קנו בחנות המסע תמורת מטבעות 🪙!"
                                    }
                                },
                                onUseEliminate = {
                                    if (wrongCandidates.isEmpty()) {
                                        hintNotice = "לא נותרו תשובות שגויות למחיקה בשאלה זו."
                                    } else if (repository.consumeHint(ShopCatalog.HINT_ELIMINATE)) {
                                        val picked = wrongCandidates.random()
                                        eliminatedOptions = eliminatedOptions + picked
                                        hintNotice = null
                                    } else {
                                        hintNotice = "אין רמזי 'מחיקת תשובה שגויה' במלאי – קנו בחנות המסע תמורת מטבעות 🪙!"
                                    }
                                },
                                hintNotice = hintNotice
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
                            eliminatedOptions = eliminatedOptions,
                            onSubmitAnswer = { userAns ->
                                if (!isSubmitted) {
                                    selectedAnswer = userAns
                                    val normalizedUser = userAns.replace(",", "").trim()
                                    val normalizedExpected = currentQuestion.correctAnswer.replace(",", "").trim()
                                    val correct = normalizedUser.equals(normalizedExpected, ignoreCase = true) ||
                                        userAns.trim() == currentQuestion.correctAnswer.trim()
                                    isAnswerCorrect = correct
                                    isSubmitted = true

                                    val speedCoins = if (correct && (isTimerFrozen || secondsLeft > 0)) 1 else 0
                                    speedBonusAwarded = speedCoins
                                    sessionAnswered += 1
                                    if (correct) sessionCorrect += 1

                                    scope.launch {
                                        val reward = repository.recordQuestionAttempt(currentQuestion, correct)
                                        if (speedCoins > 0) {
                                            repository.addCoins(speedCoins)
                                        }
                                        sessionStarsEarned += reward.starsAdded
                                        sessionCoinsEarned += reward.coinsAdded + speedCoins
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
                    val isFinalQuestionOfSession = isAnswerCorrect && (currentIndex + 1 >= questionsQueue.size)
                    FeedbackAndExplanationCard(
                        question = currentQuestion,
                        userAnswer = selectedAnswer.orEmpty(),
                        isCorrect = isAnswerCorrect,
                        reward = lastReward,
                        speedBonusCoins = speedBonusAwarded,
                        isFinalQuestion = isFinalQuestionOfSession,
                        onNextQuestion = {
                            if (currentIndex + 1 < questionsQueue.size) {
                                currentIndex += 1
                                selectedAnswer = null
                                isSubmitted = false
                                lastReward = null
                                speedBonusAwarded = 0
                            } else {
                                // All questions in this station workout are done — finish cleanly without looping!
                                isStationCompleted = true
                            }
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun StationCompletedSummaryCard(
    topicTitle: String,
    topicEmoji: String,
    totalAnswered: Int,
    correctCount: Int,
    starsEarned: Int,
    coinsEarned: Int,
    accentColor: Color,
    onBackToMap: () -> Unit,
    onStartNewRound: () -> Unit
) {
    val accuracy = if (totalAnswered == 0) 0 else ((correctCount * 100.0) / totalAnswered).toInt()
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(3.dp, MasteryGreen),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = "🏆 $topicEmoji", fontSize = 42.sp)
            Text(
                text = "סיימתם את התרגיל בתחנה!",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = InkDark
            )
            Text(
                text = topicTitle,
                style = MaterialTheme.typography.titleMedium,
                color = accentColor,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "עניתם נכון על $correctCount מתוך $totalAnswered שאלות ($accuracy%)",
                style = MaterialTheme.typography.bodyLarge,
                color = Color(0xFF475569)
            )

            Surface(
                color = GoldAmberLight,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.5.dp, GoldAmber)
            ) {
                Text(
                    text = "שלל התרגיל: +$starsEarned ⭐   •   +$coinsEarned 🪙",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color(0xFF92400E),
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }

            Button(
                onClick = onBackToMap,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MasteryGreen),
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 54.dp)
            ) {
                Text("🏰 חזרה למפת המסע", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }

            FilledTonalButton(
                onClick = onStartNewRound,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 48.dp)
            ) {
                Text("🔄 תרגל סבב חדש בתחנה זו", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun FeedbackAndExplanationCard(
    question: MathQuestion,
    userAnswer: String,
    isCorrect: Boolean,
    reward: RewardOutcome?,
    speedBonusCoins: Int,
    isFinalQuestion: Boolean,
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
                val totalCoins = (reward?.coinsAdded ?: 2) + speedBonusCoins
                val speedSuffix = if (speedBonusCoins > 0) " כולל בונוס מהירות!" else ""
                Text(
                    text = if (reward?.comboActivated == true) {
                        "🔥 קומבו אש! כפול נקודות! (+${reward.starsAdded} ⭐  +$totalCoins 🪙$speedSuffix)"
                    } else {
                        "🎉 כל הכבוד! תשובה מדויקת! (+${reward?.starsAdded ?: 1} ⭐  +$totalCoins 🪙$speedSuffix)"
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
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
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
                    text = when {
                        isFinalQuestion -> "🏁 סיום התרגיל וסיכום!"
                        isCorrect -> "המשך לשאלה הבאה ⬅️"
                        else -> "💪 הבנתי! תנו לי שאלה דומה לתיקון וחיזוק הביטחון!"
                    },
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}
