package com.heshbon.mivdak.ui.main

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.heshbon.mivdak.model.Kingdom
import com.heshbon.mivdak.model.MasteryStatus
import com.heshbon.mivdak.model.TopicProgressSummary
import com.heshbon.mivdak.ui.components.LtrMathBox
import com.heshbon.mivdak.ui.theme.EmeraldGreen
import com.heshbon.mivdak.ui.theme.EmeraldGreenDark
import com.heshbon.mivdak.ui.theme.EmeraldGreenLight
import com.heshbon.mivdak.ui.theme.GoldAmber
import com.heshbon.mivdak.ui.theme.GoldAmberLight
import com.heshbon.mivdak.ui.theme.InkDark
import com.heshbon.mivdak.ui.theme.MasteryGreen
import com.heshbon.mivdak.ui.theme.NeedsHelpRed
import com.heshbon.mivdak.ui.theme.PracticeOrange
import com.heshbon.mivdak.ui.theme.PurpleMagic
import com.heshbon.mivdak.ui.theme.PurpleMagicLight
import com.heshbon.mivdak.ui.theme.RoyalBlue
import com.heshbon.mivdak.ui.theme.RoyalBlueDark
import com.heshbon.mivdak.ui.theme.RoyalBlueLight
import kotlin.random.Random

@Composable
fun MainScreen(
    onOpenStation: (String) -> Unit,
    onStartExamMarathon: (Int) -> Unit,
    onOpenParentsArea: () -> Unit,
    viewModel: MainScreenViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    var showParentGate by remember { mutableStateOf(false) }
    var showExamDialog by remember { mutableStateOf(false) }

    val filteredStations = remember(state.selectedKingdom, state.topicSummaries) {
        state.topicSummaries.filter { it.topic.kingdom == state.selectedKingdom }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        val columns = if (maxWidth >= 650.dp) 2 else 1

        LazyVerticalGrid(
            columns = GridCells.Fixed(columns),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            // Hero Header Card
            item(span = { GridItemSpan(columns) }) {
                AdventureHeaderCard(
                    stars = state.playerStats.totalStars,
                    coins = state.playerStats.totalCoins,
                    streak = state.playerStats.currentStreak,
                    hasApiKey = state.hasApiKey,
                    onParentsClick = { showParentGate = true }
                )
            }

            // Exam Simulation Banner
            item(span = { GridItemSpan(columns) }) {
                ExamMarathonLauncherCard(
                    examsCompleted = state.playerStats.examsCompleted,
                    onLaunchClick = { showExamDialog = true }
                )
            }

            // Kingdom Tabs (1. עיר המספרים - 12 תחנות | 2. עמק הצורות - 5 תחנות)
            item(span = { GridItemSpan(columns) }) {
                KingdomSelectorRow(
                    selected = state.selectedKingdom,
                    onSelect = viewModel::selectKingdom
                )
            }

            // Station Cards
            items(filteredStations, key = { it.topic.id }) { summary ->
                StationAdventureCard(
                    summary = summary,
                    onClick = { onOpenStation(summary.topic.id) }
                )
            }
        }
    }

    if (showParentGate) {
        ParentGateDialog(
            onDismiss = { showParentGate = false },
            onUnlocked = {
                showParentGate = false
                onOpenParentsArea()
            }
        )
    }

    if (showExamDialog) {
        ExamLengthDialog(
            onDismiss = { showExamDialog = false },
            onStart = { count ->
                showExamDialog = false
                onStartExamMarathon(count)
            }
        )
    }
}

@Composable
private fun AdventureHeaderCard(
    stars: Int,
    coins: Int,
    streak: Int,
    hasApiKey: Boolean,
    onParentsClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        listOf(RoyalBlueDark, RoyalBlue, Color(0xFF3B82F6))
                    )
                )
                .padding(18.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "👑 המסע לאלוף כיתה ד'",
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White
                        )
                        Text(
                            text = "הכנה חווייתית למבחן מחצית א' בחשבון והנדסה",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }

                    FilledTonalButton(
                        onClick = onParentsClick,
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = Color.White.copy(alpha = 0.18f),
                            contentColor = Color.White
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "אזור הורים",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("הורים ו-AI", fontWeight = FontWeight.Bold)
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RewardBadgePill(emoji = "⭐", label = "$stars כוכבים")
                    RewardBadgePill(emoji = "🪙", label = "$coins מטבעות")
                    if (streak > 0) {
                        RewardBadgePill(emoji = "🔥", label = "רצף $streak")
                    }
                    if (hasApiKey) {
                        Surface(
                            color = PurpleMagicLight,
                            shape = RoundedCornerShape(50)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.Default.AutoAwesome,
                                    contentDescription = null,
                                    tint = PurpleMagic,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    "AI פעיל",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PurpleMagic
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RewardBadgePill(emoji: String, label: String) {
    Surface(
        color = Color.White.copy(alpha = 0.22f),
        shape = RoundedCornerShape(50)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(text = emoji, fontSize = 16.sp)
            Text(
                text = label,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
private fun ExamMarathonLauncherCard(
    examsCompleted: Int,
    onLaunchClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = GoldAmberLight),
        border = BorderStroke(2.dp, GoldAmber),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onLaunchClick)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(GoldAmber),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.EmojiEvents,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }
                Column {
                    Text(
                        text = "מרתון מבחן – סימולציה מלאה!",
                        style = MaterialTheme.typography.titleLarge,
                        color = InkDark
                    )
                    Text(
                        text = if (examsCompleted > 0) {
                            "15–20 שאלות מעורבות מכל 17 התחנות • הושלמו $examsCompleted מבחנים"
                        } else {
                            "15–20 שאלות מעורבות מכל 17 התחנות עם סיכום ביצועים בסיום"
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF78350F)
                    )
                }
            }
            Button(
                onClick = onLaunchClick,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD97706)),
                modifier = Modifier.defaultMinSize(minHeight = 48.dp)
            ) {
                Text("התחל מבחן", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun KingdomSelectorRow(
    selected: Kingdom,
    onSelect: (Kingdom) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        KingdomTabCard(
            kingdom = Kingdom.CITY_OF_NUMBERS,
            stationCountLabel = "12 תחנות חשבון",
            isSelected = selected == Kingdom.CITY_OF_NUMBERS,
            activeColor = RoyalBlue,
            lightColor = RoyalBlueLight,
            onClick = { onSelect(Kingdom.CITY_OF_NUMBERS) },
            modifier = Modifier.weight(1f)
        )
        KingdomTabCard(
            kingdom = Kingdom.VALLEY_OF_SHAPES,
            stationCountLabel = "5 תחנות הנדסה",
            isSelected = selected == Kingdom.VALLEY_OF_SHAPES,
            activeColor = EmeraldGreen,
            lightColor = EmeraldGreenLight,
            onClick = { onSelect(Kingdom.VALLEY_OF_SHAPES) },
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun KingdomTabCard(
    kingdom: Kingdom,
    stationCountLabel: String,
    isSelected: Boolean,
    activeColor: Color,
    lightColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) lightColor else Color.White
        ),
        border = BorderStroke(
            width = if (isSelected) 3.dp else 1.5.dp,
            color = if (isSelected) activeColor else Color(0xFFCBD5E1)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = kingdom.badgeEmoji, fontSize = 28.sp)
            Text(
                text = kingdom.titleHebrew,
                style = MaterialTheme.typography.titleLarge,
                color = if (isSelected) activeColor else InkDark
            )
            Text(
                text = stationCountLabel,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF475569)
            )
        }
    }
}

@Composable
private fun StationAdventureCard(
    summary: TopicProgressSummary,
    onClick: () -> Unit
) {
    val topic = summary.topic
    val isGeometry = topic.kingdom == Kingdom.VALLEY_OF_SHAPES
    val accent = if (isGeometry) EmeraldGreen else RoyalBlue
    val accentLight = if (isGeometry) EmeraldGreenLight else RoyalBlueLight
    val accentDark = if (isGeometry) EmeraldGreenDark else RoyalBlueDark

    val statusColor = when (summary.masteryStatus) {
        MasteryStatus.MASTERED -> MasteryGreen
        MasteryStatus.PRACTICE_MORE -> PracticeOrange
        MasteryStatus.NEEDS_REINFORCEMENT -> NeedsHelpRed
        MasteryStatus.NOT_STARTED -> Color(0xFF94A3B8)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.3f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Station Number + Emoji Emblem
            Box(
                modifier = Modifier
                    .size(58.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(accentLight),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = topic.iconEmoji, fontSize = 22.sp)
                    Text(
                        text = "תחנה ${topic.stationNumber}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = accentDark
                    )
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = topic.titleHebrew,
                    style = MaterialTheme.typography.titleLarge,
                    color = InkDark
                )
                Text(
                    text = topic.shortDescription,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF475569)
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        color = statusColor.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = summary.masteryStatus.labelHebrew,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = statusColor,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    if (summary.starsEarned > 0) {
                        Text(
                            text = "⭐ ${summary.starsEarned}",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFB45309)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ParentGateDialog(
    onDismiss: () -> Unit,
    onUnlocked: () -> Unit
) {
    val factorA = remember { Random.nextInt(12, 19) }
    val factorB = remember { Random.nextInt(3, 6) }
    val expected = factorA * factorB
    var answerInput by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text("🔒 כניסה לאזור הורים והגדרות", style = MaterialTheme.typography.titleLarge)
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "כדי להיכנס למעקב ההתקדמות ולהגדרת מפתח Gemini API, פתרו את התרגיל הקצר:",
                    style = MaterialTheme.typography.bodyMedium
                )
                LtrMathBox(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "$factorA × $factorB = ?",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = RoyalBlueDark
                    )
                }
                OutlinedTextField(
                    value = answerInput,
                    onValueChange = {
                        answerInput = it.filter { ch -> ch.isDigit() }
                        showError = false
                    },
                    label = { Text("הקלידו את התוצאה") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                if (showError) {
                    Text(
                        text = "התשובה אינה מדויקת, נסו שוב 😊",
                        color = NeedsHelpRed,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        },
        confirmButton = {
            Button(onClick = {
                if (answerInput.trim().toIntOrNull() == expected) {
                    onUnlocked()
                } else {
                    showError = true
                }
            }) {
                Text("כניסה")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("ביטול")
            }
        }
    )
}

@Composable
private fun ExamLengthDialog(
    onDismiss: () -> Unit,
    onStart: (Int) -> Unit
) {
    var selectedCount by remember { mutableIntStateOf(18) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text("🏆 מרתון מבחן מחצית א'", style = MaterialTheme.typography.titleLarge)
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "המבחן משלב שאלות מכל 17 התחנות (חשבון והנדסה) ומציג סיכום ביצועים מפורט בסיום. בחרו את אורך הסימולציה:",
                    style = MaterialTheme.typography.bodyMedium
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf(15, 18, 20).forEach { count ->
                        val isSel = selectedCount == count
                        OutlinedButton(
                            onClick = { selectedCount = count },
                            border = BorderStroke(if (isSel) 2.5.dp else 1.dp, if (isSel) RoyalBlue else Color.Gray),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = if (isSel) RoyalBlueLight else Color.White
                            ),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("$count שאלות", fontWeight = FontWeight.Bold, color = InkDark)
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = { onStart(selectedCount) }) {
                Text("צאו לדרך! 🚀")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("חזרה למפה")
            }
        }
    )
}
