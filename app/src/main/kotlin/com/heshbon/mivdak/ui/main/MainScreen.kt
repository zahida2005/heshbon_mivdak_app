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
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.ui.text.style.TextAlign
import com.heshbon.mivdak.model.Kingdom
import com.heshbon.mivdak.model.MasteryStatus
import com.heshbon.mivdak.model.PlayerStats
import com.heshbon.mivdak.model.ShopCatalog
import com.heshbon.mivdak.model.TopicProgressSummary
import com.heshbon.mivdak.ui.components.AvatarBadge
import com.heshbon.mivdak.ui.components.AvatarPickerDialog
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
    onOpenShop: () -> Unit = {},
    viewModel: MainScreenViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    var showParentGate by remember { mutableStateOf(false) }
    var showExamDialog by remember { mutableStateOf(false) }
    var showAvatarDialog by remember { mutableStateOf(false) }

    val filteredStations = remember(state.selectedKingdom, state.topicSummaries) {
        state.topicSummaries.filter { it.topic.kingdom == state.selectedKingdom }
    }

    val numbersMastered = remember(state.topicSummaries) {
        state.topicSummaries.count {
            it.topic.kingdom == Kingdom.CITY_OF_NUMBERS && it.masteryStatus == MasteryStatus.MASTERED
        }
    }
    val shapesMastered = remember(state.topicSummaries) {
        state.topicSummaries.count {
            it.topic.kingdom == Kingdom.VALLEY_OF_SHAPES && it.masteryStatus == MasteryStatus.MASTERED
        }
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
                    playerStats = state.playerStats,
                    hasApiKey = state.hasApiKey,
                    onAvatarClick = { showAvatarDialog = true },
                    onShopClick = onOpenShop,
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

            // Two Continents Tabs (1. עיר המספרים - 12 תחנות | 2. עמק הצורות - 5 תחנות)
            item(span = { GridItemSpan(columns) }) {
                KingdomSelectorRow(
                    selected = state.selectedKingdom,
                    numbersMastered = numbersMastered,
                    shapesMastered = shapesMastered,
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

    // First-time character selection or manual avatar change
    if (state.playerStats.avatarId.isBlank() || showAvatarDialog) {
        AvatarPickerDialog(
            currentAvatarId = state.playerStats.avatarId,
            accessoryId = state.playerStats.accessoryId,
            isFirstTime = state.playerStats.avatarId.isBlank(),
            onSelectAvatar = { chosenId ->
                viewModel.selectAvatar(chosenId)
                showAvatarDialog = false
            },
            onDismiss = { showAvatarDialog = false }
        )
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AdventureHeaderCard(
    playerStats: PlayerStats,
    hasApiKey: Boolean,
    onAvatarClick: () -> Unit,
    onShopClick: () -> Unit,
    onParentsClick: () -> Unit
) {
    val bgGradient = remember(playerStats.backgroundId) {
        ShopCatalog.backgroundGradient(playerStats.backgroundId).map { Color(it) }
    }
    val avatarName = remember(playerStats.avatarId) {
        ShopCatalog.avatars.firstOrNull { it.id == playerStats.avatarId }?.nameHebrew
    }

    Card(
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(bgGradient))
                .padding(18.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                // Top Row: Avatar + Title
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AvatarBadge(
                        avatarId = playerStats.avatarId,
                        accessoryId = playerStats.accessoryId,
                        sizeDp = 58.dp,
                        onClick = onAvatarClick
                    )

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "👑 המסע לאלוף כיתה ד'",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = if (avatarName != null) {
                                "המסע של $avatarName בשתי היבשות • חשבון והנדסה"
                            } else {
                                "הכנה חווייתית למבחן מחצית א' בחשבון והנדסה"
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.92f)
                        )
                    }
                }

                // Wrapping Reward Badges (prevents narrow vertical letter-stacking!)
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    RewardBadgePill(emoji = "⭐", label = "${playerStats.totalStars} כוכבים")
                    RewardBadgePill(
                        emoji = "🪙",
                        label = "${playerStats.totalCoins} מטבעות",
                        onClick = onShopClick
                    )
                    if (playerStats.currentStreak >= 3) {
                        RewardBadgePill(
                            emoji = "🔥",
                            label = "קומבו אש ${playerStats.currentStreak} (×2)",
                            highlightBg = Color(0xFFEA580C).copy(alpha = 0.85f)
                        )
                    } else if (playerStats.currentStreak > 0) {
                        RewardBadgePill(emoji = "🔥", label = "רצף ${playerStats.currentStreak}")
                    }
                    if (hasApiKey) {
                        Surface(
                            color = PurpleMagicLight,
                            shape = RoundedCornerShape(50)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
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
                                    text = "AI פעיל",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PurpleMagic,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        }
                    }
                }

                // Action Buttons Row: Shop + Avatar + Parents/AI
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = onShopClick,
                        shape = RoundedCornerShape(14.dp),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = GoldAmber,
                            contentColor = InkDark
                        )
                    ) {
                        Text(
                            text = "🛍️ חנות המסע והרמזים",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            maxLines = 1,
                            softWrap = false
                        )
                    }

                    FilledTonalButton(
                        onClick = onParentsClick,
                        shape = RoundedCornerShape(14.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = Color.White.copy(alpha = 0.20f),
                            contentColor = Color.White
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "אזור הורים",
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = "הורים ו-AI",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun RewardBadgePill(
    emoji: String,
    label: String,
    highlightBg: Color? = null,
    onClick: (() -> Unit)? = null
) {
    Surface(
        color = highlightBg ?: Color.White.copy(alpha = 0.22f),
        shape = RoundedCornerShape(50),
        modifier = if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(text = emoji, fontSize = 15.sp, maxLines = 1, softWrap = false)
            Text(
                text = label,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                maxLines = 1,
                softWrap = false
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
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(GoldAmber),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.EmojiEvents,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(26.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "מרתון מבחן – סימולציה מלאה!",
                        style = MaterialTheme.typography.titleLarge,
                        color = InkDark
                    )
                    Text(
                        text = if (examsCompleted > 0) {
                            "15–20 שאלות מעורבות משתי היבשות • הושלמו $examsCompleted מבחנים"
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
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 48.dp)
            ) {
                Text(
                    text = "🚀 התחל מרתון מבחן",
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    softWrap = false
                )
            }
        }
    }
}

@Composable
private fun KingdomSelectorRow(
    selected: Kingdom,
    numbersMastered: Int,
    shapesMastered: Int,
    onSelect: (Kingdom) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        KingdomTabCard(
            kingdom = Kingdom.CITY_OF_NUMBERS,
            continentLabel = "יבשת החשבון",
            stationCountLabel = "12 תחנות • $numbersMastered/12 הושלמו",
            isSelected = selected == Kingdom.CITY_OF_NUMBERS,
            activeColor = RoyalBlue,
            lightColor = RoyalBlueLight,
            onClick = { onSelect(Kingdom.CITY_OF_NUMBERS) },
            modifier = Modifier.weight(1f)
        )
        KingdomTabCard(
            kingdom = Kingdom.VALLEY_OF_SHAPES,
            continentLabel = "יבשת ההנדסה",
            stationCountLabel = "5 תחנות • $shapesMastered/5 הושלמו",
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
    continentLabel: String,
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
                .padding(horizontal = 10.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = kingdom.badgeEmoji, fontSize = 26.sp)
            Text(
                text = kingdom.titleHebrew,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) activeColor else InkDark,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
            Text(
                text = continentLabel,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = activeColor,
                maxLines = 1
            )
            Text(
                text = stationCountLabel,
                fontSize = 11.sp,
                color = Color(0xFF475569),
                textAlign = TextAlign.Center,
                maxLines = 1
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
                            shape = RoundedCornerShape(14.dp),
                            contentPadding = PaddingValues(horizontal = 6.dp, vertical = 10.dp),
                            border = BorderStroke(
                                if (isSel) 2.5.dp else 1.dp,
                                if (isSel) RoyalBlue else Color(0xFF94A3B8)
                            ),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = if (isSel) RoyalBlueLight else Color.White
                            ),
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "$count",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSel) RoyalBlueDark else InkDark,
                                    maxLines = 1,
                                    softWrap = false
                                )
                                Text(
                                    text = "שאלות",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = InkDark,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = { onStart(selectedCount) }) {
                Text("צאו לדרך! 🚀", maxLines = 1, softWrap = false)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("חזרה למפה", maxLines = 1, softWrap = false)
            }
        }
    )
}
