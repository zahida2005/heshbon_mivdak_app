package com.heshbon.mivdak.ui.parents

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.heshbon.mivdak.HeshbonApp
import com.heshbon.mivdak.data.gemini.GeminiApiClient
import com.heshbon.mivdak.data.gemini.GeminiResult
import com.heshbon.mivdak.model.MasteryStatus
import com.heshbon.mivdak.model.TopicProgressSummary
import com.heshbon.mivdak.ui.components.LtrMathBox
import com.heshbon.mivdak.ui.theme.InkDark
import com.heshbon.mivdak.ui.theme.MasteryGreen
import com.heshbon.mivdak.ui.theme.NeedsHelpRed
import com.heshbon.mivdak.ui.theme.PracticeOrange
import com.heshbon.mivdak.ui.theme.PurpleMagic
import com.heshbon.mivdak.ui.theme.PurpleMagicLight
import com.heshbon.mivdak.ui.theme.RoyalBlue
import com.heshbon.mivdak.ui.theme.RoyalBlueDark
import com.heshbon.mivdak.ui.theme.RoyalBlueLight
import kotlinx.coroutines.launch

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun ParentsScreen(
    onBackToMap: () -> Unit,
    onOpenStation: (String) -> Unit
) {
    val context = LocalContext.current
    val app = context.applicationContext as HeshbonApp
    val appVersion = remember(context) {
        runCatching {
            context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: "1.2.1"
        }.getOrDefault("1.2.1")
    }
    val repository = remember { app.repository }
    val playerStats by repository.playerStatsFlow.collectAsStateWithLifecycle()
    val recentExams by repository.observeRecentExams().collectAsStateWithLifecycle(initialValue = emptyList())
    val scope = rememberCoroutineScope()

    var selectedTab by remember { mutableIntStateOf(0) }
    var summaries by remember { mutableStateOf<List<TopicProgressSummary>>(emptyList()) }

    var apiKeyInput by remember { mutableStateOf(repository.getSavedApiKey()) }
    var selectedModel by remember { mutableStateOf(repository.getSelectedModel()) }
    var showKeyPlaintext by remember { mutableStateOf(false) }
    var isTestingConnection by remember { mutableStateOf(false) }
    var connectionFeedback by remember { mutableStateOf<Pair<Boolean, String>?>(null) }
    var showResetDialog by remember { mutableStateOf(false) }

    LaunchedEffect(selectedTab) {
        summaries = repository.getDetailedTopicSummaries()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        Surface(
            color = RoyalBlueLight,
            shadowElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBackToMap) {
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "חזרה למפה")
                }
                Column {
                    Text(
                        text = "👨‍👩‍👧 אזור הורים והגדרות AI",
                        style = MaterialTheme.typography.titleLarge,
                        color = InkDark
                    )
                    Text(
                        text = "מעקב שליטה ב-17 הנושאים וחיבור מאובטח ל-Google Gemini API",
                        fontSize = 13.sp,
                        color = Color(0xFF475569)
                    )
                }
            }
        }

        TabRow(selectedTabIndex = selectedTab) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("📊 מעקב התקדמות", fontWeight = FontWeight.Bold) }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("🔑 הגדרות Gemini API", fontWeight = FontWeight.Bold) }
            )
        }

        if (selectedTab == 0) {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                // Summary Stats Card
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(1.5.dp, RoyalBlue.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text("סיכום כללי של התלמיד/ה", style = MaterialTheme.typography.titleLarge)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                StatColumn("⭐ כוכבים", "${playerStats.totalStars}")
                                StatColumn("🪙 מטבעות", "${playerStats.totalCoins}")
                                StatColumn("🔥 שיא רצף", "${playerStats.bestStreak}")
                                StatColumn("🏆 מבחנים", "${playerStats.examsCompleted}")
                            }
                        }
                    }
                }

                // Color Legend
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        LegendDot(color = MasteryGreen, label = "ירוק = שולט (80%+)")
                        LegendDot(color = PracticeOrange, label = "כתום = לתרגל עוד")
                        LegendDot(color = NeedsHelpRed, label = "אדום = דורש חיזוק")
                    }
                }

                // Recent Exam Simulations
                if (recentExams.isNotEmpty()) {
                    item {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFBEB)),
                            border = BorderStroke(1.dp, Color(0xFFF59E0B)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "סימולציות מבחן אחרונות:",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                recentExams.take(3).forEach { exam ->
                                    Text(
                                        text = "• ציון ${exam.scorePercent}% (${exam.correctAnswers}/${exam.totalQuestions})" +
                                            if (exam.weakTopicsCsv.isNotBlank()) " – לחיזוק: ${exam.weakTopicsCsv}" else " – שליטה מעולה!",
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                        }
                    }
                }

                // All 17 Topics Status List
                items(summaries, key = { it.topic.id }) { item ->
                    ParentTopicStatusCard(
                        summary = item,
                        onJumpToStation = { onOpenStation(item.topic.id) }
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = { showResetDialog = true },
                        border = BorderStroke(1.dp, NeedsHelpRed),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = NeedsHelpRed),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("איפוס נתוני התקדמות וכוכבים")
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                }
            }
        } else {
            // Gemini API Settings Tab
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(2.dp, PurpleMagic.copy(alpha = 0.4f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Default.Key, contentDescription = null, tint = PurpleMagic)
                                Text(
                                    text = "חיבור ל-Google Gemini API",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = InkDark
                                )
                            }

                            Text(
                                text = "הזינו מפתח Google AI Studio כדי לאפשר יצירה דינמית של שאלות וסיפורים מילוליים חדשים בכל תחנה. המפתח נשמר באופן מוצפן במכשיר בלבד (EncryptedSharedPreferences + Android Keystore).",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF475569)
                            )

                            LtrMathBox(modifier = Modifier.fillMaxWidth()) {
                                OutlinedTextField(
                                    value = apiKeyInput,
                                    onValueChange = {
                                        apiKeyInput = GeminiApiClient.sanitizeApiKey(it)
                                        connectionFeedback = null
                                    },
                                    label = { Text("Google Gemini API Key") },
                                    placeholder = { Text("AIzaSy... / AQ....") },
                                    singleLine = true,
                                    visualTransformation = if (showKeyPlaintext) {
                                        VisualTransformation.None
                                    } else {
                                        PasswordVisualTransformation()
                                    },
                                    trailingIcon = {
                                        IconButton(onClick = { showKeyPlaintext = !showKeyPlaintext }) {
                                            Icon(
                                                imageVector = if (showKeyPlaintext) {
                                                    Icons.Default.VisibilityOff
                                                } else {
                                                    Icons.Default.Visibility
                                                },
                                                contentDescription = "הצג/הסתר מפתח"
                                            )
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }

                            Text(
                                text = "מודל Gemini פעיל (כולל גיבוי אוטומטי בין המודלים בזמן עומס):",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold
                            )

                            androidx.compose.foundation.layout.FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                listOf(
                                    GeminiApiClient.FAST_LITE_MODEL to "gemini-3.5-flash-lite (מהיר ומומלץ)",
                                    GeminiApiClient.HELIUM_MODEL to "gemini-helium"
                                ).forEach { (modelId, label) ->
                                    FilterChip(
                                        selected = selectedModel == modelId,
                                        onClick = {
                                            selectedModel = modelId
                                            repository.setSelectedModel(modelId)
                                        },
                                        label = { Text(label) }
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Button(
                                    onClick = {
                                        isTestingConnection = true
                                        connectionFeedback = null
                                        scope.launch {
                                            when (val res = repository.testGeminiConnection(apiKeyInput, selectedModel)) {
                                                is GeminiResult.Success -> {
                                                    connectionFeedback = true to "✅ החיבור תקין והמפתח נשמר בהצפנה! (${res.data})"
                                                }
                                                is GeminiResult.Error -> {
                                                    connectionFeedback = false to res.userMessageHebrew
                                                }
                                            }
                                            isTestingConnection = false
                                        }
                                    },
                                    enabled = !isTestingConnection && apiKeyInput.isNotBlank(),
                                    colors = ButtonDefaults.buttonColors(containerColor = PurpleMagic),
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .weight(1.5f)
                                        .defaultMinSize(minHeight = 52.dp)
                                ) {
                                    if (isTestingConnection) {
                                        CircularProgressIndicator(
                                            color = Color.White,
                                            strokeWidth = 2.dp,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text("בודק...")
                                    } else {
                                        Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("בדוק חיבור ושמור", fontWeight = FontWeight.Bold)
                                    }
                                }

                                FilledTonalButton(
                                    onClick = {
                                        repository.saveApiKey(apiKeyInput)
                                        repository.setSelectedModel(selectedModel)
                                        connectionFeedback = true to if (apiKeyInput.isBlank()) {
                                            "המפתח הוסר – האפליקציה פועלת במצב Offline מבנק השאלות המובנה."
                                        } else {
                                            "המפתח נשמר באופן מוצפן במכשיר."
                                        }
                                    },
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .defaultMinSize(minHeight = 52.dp)
                                ) {
                                    Text("שמור בלבד")
                                }
                            }

                            if (apiKeyInput.isNotBlank()) {
                                TextButton(
                                    onClick = {
                                        apiKeyInput = ""
                                        repository.saveApiKey("")
                                        connectionFeedback = true to "המפתח נמחק מהמכשיר. האפליקציה עובדת כעת Offline."
                                    }
                                ) {
                                    Text("מחק מפתח API מהמכשיר", color = NeedsHelpRed)
                                }
                            }

                            connectionFeedback?.let { (ok, msg) ->
                                Surface(
                                    color = if (ok) Color(0xFFDCFCE7) else Color(0xFFFEE2E2),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = msg,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (ok) MasteryGreen else NeedsHelpRed,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = PurpleMagicLight.copy(alpha = 0.4f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text("איך עובד המנגנון ההיברידי (Offline-First + AI)?", fontWeight = FontWeight.Bold)
                            Text("• האפליקציה כוללת בנק שאלות מובנה ומלא לכל 17 הנושאים ופועלת מיד גם ללא אינטרנט.", style = MaterialTheme.typography.bodyMedium)
                            Text("• לאחר שמירת מפתח תקין, מופיע בכל תחנה כפתור 'צור תרגילים חדשים עם AI' לבחירת קושי (קל/בינוני/מאתגר).", style = MaterialTheme.typography.bodyMedium)
                            Text("• כל סט שאלות שנוצר נשמר אוטומטית במסד הנתונים המקומי (Room Caching) לתרגול חוזר ללא בזבוז קריאות API.", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }

        // Version & Creator Credit Footer (Always visible in Parents Screen)
        Surface(
            color = Color(0xFFF1F5F9),
            tonalElevation = 1.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "גרסה $appVersion  •  נוצר ע\"י צחי דוד",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF475569)
                )
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("איפוס נתוני התקדמות") },
            text = { Text("האם לאפס את כל הכוכבים, המטבעות וסטטיסטיקות השליטה של התלמיד/ה? (שאלות AI שנשמרו במטמון לא יימחקו).") },
            confirmButton = {
                Button(
                    onClick = {
                        showResetDialog = false
                        scope.launch {
                            repository.resetAllProgress()
                            summaries = repository.getDetailedTopicSummaries()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = NeedsHelpRed)
                ) {
                    Text("כן, אפס התקדמות")
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("ביטול")
                }
            }
        )
    }
}

@Composable
private fun StatColumn(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = RoyalBlueDark)
        Text(label, fontSize = 13.sp, color = Color(0xFF64748B))
    }
}

@Composable
private fun LegendDot(color: Color, label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .clip(CircleShape)
                .background(color)
        )
        Text(text = label, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = InkDark)
    }
}

@Composable
private fun ParentTopicStatusCard(
    summary: TopicProgressSummary,
    onJumpToStation: () -> Unit
) {
    val statusColor = when (summary.masteryStatus) {
        MasteryStatus.MASTERED -> MasteryGreen
        MasteryStatus.PRACTICE_MORE -> PracticeOrange
        MasteryStatus.NEEDS_REINFORCEMENT -> NeedsHelpRed
        MasteryStatus.NOT_STARTED -> Color(0xFF94A3B8)
    }

    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.5.dp, statusColor.copy(alpha = 0.45f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(14.dp)
                            .clip(CircleShape)
                            .background(statusColor)
                    )
                    Text(
                        text = "${summary.topic.iconEmoji} ${summary.topic.titleHebrew}",
                        style = MaterialTheme.typography.titleMedium,
                        color = InkDark
                    )
                }

                Surface(
                    color = statusColor.copy(alpha = 0.14f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = summary.masteryStatus.labelHebrew,
                        color = statusColor,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            if (summary.totalAnswered > 0) {
                LinearProgressIndicator(
                    progress = { (summary.accuracyPercent / 100f).coerceIn(0f, 1f) },
                    color = statusColor,
                    trackColor = Color(0xFFE2E8F0),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(RoundedCornerShape(4.dp))
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                val statsLine = if (summary.totalAnswered == 0) {
                    "טרם נענו שאלות בתחנה זו"
                } else {
                    "דיוק: ${summary.accuracyPercent}% (${summary.correctCount}/${summary.totalAnswered} נכונות)"
                } + if (summary.cachedAiQuestions > 0) {
                    " • ${summary.cachedAiQuestions} שאלות AI במטמון"
                } else {
                    ""
                }

                Text(
                    text = statsLine,
                    fontSize = 13.sp,
                    color = Color(0xFF475569),
                    modifier = Modifier.weight(1f)
                )

                TextButton(onClick = onJumpToStation) {
                    Text("פתח תחנה")
                }
            }
        }
    }
}
