package com.heshbon.mivdak.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.heshbon.mivdak.model.ShopCatalog
import com.heshbon.mivdak.ui.theme.GoldAmber
import com.heshbon.mivdak.ui.theme.GoldAmberLight
import com.heshbon.mivdak.ui.theme.InkDark
import com.heshbon.mivdak.ui.theme.RoyalBlue
import com.heshbon.mivdak.ui.theme.RoyalBlueLight

/**
 * Displays the child's chosen character avatar along with any equipped accessory badge.
 */
@Composable
fun AvatarBadge(
    avatarId: String,
    accessoryId: String,
    sizeDp: Dp = 56.dp,
    onClick: (() -> Unit)? = null
) {
    val avatarEmoji = ShopCatalog.avatarEmoji(avatarId)
    val accessoryEmoji = ShopCatalog.accessoryEmoji(accessoryId)
    val baseMod = Modifier.size(sizeDp + 8.dp)
    val clickableMod = if (onClick != null) {
        baseMod.clickable(onClick = onClick)
    } else {
        baseMod
    }

    Box(modifier = clickableMod, contentAlignment = Alignment.Center) {
        Box(
            modifier = Modifier
                .size(sizeDp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.25f))
                .border(2.dp, Color.White.copy(alpha = 0.8f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = avatarEmoji,
                fontSize = (sizeDp.value * 0.54f).sp
            )
        }
        if (accessoryEmoji != null) {
            Surface(
                shape = CircleShape,
                color = GoldAmberLight,
                border = BorderStroke(1.5.dp, GoldAmber),
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(x = (-2).dp, y = (-2).dp)
            ) {
                Text(
                    text = accessoryEmoji,
                    fontSize = (sizeDp.value * 0.30f).coerceAtLeast(14f).sp,
                    modifier = Modifier.padding(2.dp)
                )
            }
        }
    }
}

/**
 * Friendly modal letting the child choose or change their adventure avatar character.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AvatarPickerDialog(
    currentAvatarId: String,
    accessoryId: String,
    isFirstTime: Boolean,
    onSelectAvatar: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var chosenId by remember(currentAvatarId) {
        mutableStateOf(currentAvatarId.ifBlank { ShopCatalog.avatars.first().id })
    }

    AlertDialog(
        onDismissRequest = {
            if (!isFirstTime) onDismiss()
        },
        title = {
            Text(
                text = if (isFirstTime) "🌟 בחרו את הדמות שלכם למסע!" else "🎭 החלפת דמות למסע",
                style = MaterialTheme.typography.titleLarge,
                color = InkDark
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "יחד תעברו בין שתי היבשות – עיר המספרים (חשבון) ועמק הצורות (הנדסה) – ותאספו כוכבים ומטבעות!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF475569)
                )

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    maxItemsInEachRow = 4
                ) {
                    ShopCatalog.avatars.forEach { avatar ->
                        val isSelected = chosenId == avatar.id
                        Card(
                            modifier = Modifier
                                .size(width = 68.dp, height = 78.dp)
                                .clickable { chosenId = avatar.id },
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) RoyalBlueLight else Color(0xFFF8FAFC)
                            ),
                            border = BorderStroke(
                                width = if (isSelected) 2.5.dp else 1.dp,
                                color = if (isSelected) RoyalBlue else Color(0xFFCBD5E1)
                            )
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp, horizontal = 4.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(text = avatar.emoji, fontSize = 28.sp)
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = avatar.nameHebrew,
                                    fontSize = 11.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    color = InkDark,
                                    maxLines = 1,
                                    softWrap = false,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }

                if (accessoryId.isNotBlank()) {
                    val accName = ShopCatalog.findItem(accessoryId)?.nameHebrew.orEmpty()
                    Text(
                        text = "מצויד עם: ${ShopCatalog.accessoryEmoji(accessoryId).orEmpty()} $accName",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = RoyalBlue
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onSelectAvatar(chosenId) },
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(if (isFirstTime) "יוצאים למסע! 🚀" else "בחר דמות זו")
            }
        },
        dismissButton = {
            if (!isFirstTime) {
                TextButton(onClick = onDismiss) {
                    Text("ביטול")
                }
            }
        }
    )
}

/**
 * Speed-bonus timer & consumable hints bar shown above active questions in Station Practice and Exam Marathon.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun QuestionTimerAndHintsBar(
    secondsLeft: Int,
    isFrozen: Boolean,
    freezeHintsCount: Int,
    eliminateHintsCount: Int,
    canEliminateOption: Boolean,
    onUseFreeze: () -> Unit,
    onUseEliminate: () -> Unit,
    hintNotice: String? = null
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Speed bonus timer pill
            val timerBg = when {
                isFrozen -> Color(0xFFE0F2FE)
                secondsLeft > 0 -> GoldAmberLight
                else -> Color(0xFFF1F5F9)
            }
            val timerBorder = when {
                isFrozen -> Color(0xFF0284C7)
                secondsLeft > 0 -> GoldAmber
                else -> Color(0xFFCBD5E1)
            }
            val timerTextColor = when {
                isFrozen -> Color(0xFF0369A1)
                secondsLeft > 0 -> Color(0xFF92400E)
                else -> Color(0xFF64748B)
            }
            Surface(
                color = timerBg,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.5.dp, timerBorder)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    val label = when {
                        isFrozen -> "❄️ שעון קפוא! (+1 🪙 בונוס)"
                        secondsLeft > 0 -> "⏱️ ${secondsLeft}שנ' לבונוס +1 🪙"
                        else -> "⏱️ ללא לחץ זמן"
                    }
                    Text(
                        text = label,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = timerTextColor,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }

            // Freeze Timer Hint Button
            OutlinedButton(
                onClick = onUseFreeze,
                enabled = !isFrozen && secondsLeft > 0,
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                border = BorderStroke(1.dp, if (freezeHintsCount > 0 && !isFrozen) Color(0xFF0284C7) else Color(0xFFCBD5E1)),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = if (freezeHintsCount > 0 && !isFrozen) Color(0xFFF0F9FF) else Color.White
                )
            ) {
                Text(
                    text = "❄️ הקפא שעון ($freezeHintsCount)",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = InkDark,
                    maxLines = 1,
                    softWrap = false
                )
            }

            // Eliminate Wrong Option Hint Button
            if (canEliminateOption) {
                OutlinedButton(
                    onClick = onUseEliminate,
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                    border = BorderStroke(1.dp, if (eliminateHintsCount > 0) RoyalBlue else Color(0xFFCBD5E1)),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = if (eliminateHintsCount > 0) RoyalBlueLight.copy(alpha = 0.5f) else Color.White
                    )
                ) {
                    Text(
                        text = "🧹 מחק שגוי ($eliminateHintsCount)",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = InkDark,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
        }

        if (hintNotice != null) {
            Text(
                text = hintNotice,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFB45309)
            )
        }
    }
}
