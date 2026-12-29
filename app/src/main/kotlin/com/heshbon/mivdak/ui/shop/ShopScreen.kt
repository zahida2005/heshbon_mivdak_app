package com.heshbon.mivdak.ui.shop

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.heshbon.mivdak.HeshbonApp
import com.heshbon.mivdak.model.PlayerStats
import com.heshbon.mivdak.model.ShopCatalog
import com.heshbon.mivdak.model.ShopCategory
import com.heshbon.mivdak.model.ShopItem
import com.heshbon.mivdak.ui.components.AvatarBadge
import com.heshbon.mivdak.ui.components.AvatarPickerDialog
import com.heshbon.mivdak.ui.theme.GoldAmber
import com.heshbon.mivdak.ui.theme.GoldAmberLight
import com.heshbon.mivdak.ui.theme.InkDark
import com.heshbon.mivdak.ui.theme.MasteryGreen
import com.heshbon.mivdak.ui.theme.RoyalBlue
import com.heshbon.mivdak.ui.theme.RoyalBlueLight

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ShopScreen(
    onBackToMap: () -> Unit
) {
    val app = LocalContext.current.applicationContext as HeshbonApp
    val repository = remember { app.repository }
    val stats by repository.playerStatsFlow.collectAsStateWithLifecycle()

    var selectedTabIndex by remember { mutableIntStateOf(0) }
    var feedbackMessage by remember { mutableStateOf<String?>(null) }
    var showAvatarPicker by remember { mutableStateOf(false) }

    val categories = ShopCategory.entries
    val activeCategory = categories[selectedTabIndex]

    val displayedItems = remember(activeCategory) {
        when (activeCategory) {
            ShopCategory.BACKGROUND -> ShopCatalog.allBackgrounds
            else -> ShopCatalog.items.filter { it.category == activeCategory }
        }
    }

    val bgGradient = remember(stats.backgroundId) {
        ShopCatalog.backgroundGradient(stats.backgroundId).map { Color(it) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        // Top App Bar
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
                    Text(
                        text = "🛍️ חנות המסע והאווטאר",
                        style = MaterialTheme.typography.titleLarge,
                        color = InkDark,
                        maxLines = 1
                    )
                }

                Surface(
                    color = Color.White,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.5.dp, GoldAmber)
                ) {
                    Text(
                        text = "🪙 ${stats.totalCoins}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = InkDark,
                        maxLines = 1,
                        softWrap = false,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
            }
        }

        // Category Tabs
        TabRow(selectedTabIndex = selectedTabIndex) {
            categories.forEachIndexed { idx, cat ->
                Tab(
                    selected = selectedTabIndex == idx,
                    onClick = {
                        selectedTabIndex = idx
                        feedbackMessage = null
                    },
                    text = {
                        Text(
                            text = cat.titleHebrew,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                )
            }
        }

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val cols = if (maxWidth >= 600.dp) 2 else 1

            LazyVerticalGrid(
                columns = GridCells.Fixed(cols),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                // Live Avatar & Background Preview Banner
                item(span = { GridItemSpan(cols) }) {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Brush.linearGradient(bgGradient))
                                .padding(16.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                                ) {
                                    AvatarBadge(
                                        avatarId = stats.avatarId,
                                        accessoryId = stats.accessoryId,
                                        sizeDp = 64.dp,
                                        onClick = { showAvatarPicker = true }
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        val avatarName = ShopCatalog.avatars
                                            .firstOrNull { it.id == stats.avatarId }?.nameHebrew ?: "חוקר/ת צעיר/ה"
                                        Text(
                                            text = "הדמות שלך: $avatarName",
                                            style = MaterialTheme.typography.titleLarge,
                                            color = Color.White
                                        )
                                        Text(
                                            text = "פתרו תרגילים והפעילו קומבו אש (×2) כדי לצבור מטבעות!",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = Color.White.copy(alpha = 0.9f)
                                        )
                                    }
                                }

                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    FilledTonalButton(
                                        onClick = { showAvatarPicker = true },
                                        shape = RoundedCornerShape(12.dp),
                                        colors = ButtonDefaults.filledTonalButtonColors(
                                            containerColor = Color.White.copy(alpha = 0.22f),
                                            contentColor = Color.White
                                        )
                                    ) {
                                        Text("🎭 החלף דמות", fontWeight = FontWeight.Bold, maxLines = 1, softWrap = false)
                                    }
                                    Surface(
                                        color = Color.White.copy(alpha = 0.20f),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Text(
                                            text = "❄️ הקפאות: ${stats.freezeHints}   •   🧹 מחיקות: ${stats.eliminateHints}",
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp,
                                            maxLines = 1,
                                            softWrap = false,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                if (feedbackMessage != null) {
                    item(span = { GridItemSpan(cols) }) {
                        Surface(
                            color = Color(0xFFECFDF5),
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.5.dp, MasteryGreen),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = feedbackMessage.orEmpty(),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = InkDark,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                }

                items(displayedItems, key = { it.id }) { item ->
                    ShopItemCard(
                        item = item,
                        stats = stats,
                        onBuy = {
                            if (repository.purchaseItem(item.id)) {
                                feedbackMessage = "🎉 תתחדשו! רכשתם את '${item.nameHebrew}'!"
                            } else {
                                feedbackMessage = "💡 חסרים לכם עוד ${item.price - stats.totalCoins} מטבעות – פתרו עוד כמה תרגילים!"
                            }
                        },
                        onEquipToggle = {
                            repository.equipItem(item.id)
                            feedbackMessage = null
                        }
                    )
                }
            }
        }
    }

    if (showAvatarPicker) {
        AvatarPickerDialog(
            currentAvatarId = stats.avatarId,
            accessoryId = stats.accessoryId,
            isFirstTime = false,
            onSelectAvatar = { id ->
                repository.setAvatar(id)
                showAvatarPicker = false
            },
            onDismiss = { showAvatarPicker = false }
        )
    }
}

@Composable
private fun ShopItemCard(
    item: ShopItem,
    stats: PlayerStats,
    onBuy: () -> Unit,
    onEquipToggle: () -> Unit
) {
    val isHint = item.category == ShopCategory.HINT
    val isOwned = !isHint && (item.id in stats.ownedItems || item.price == 0)
    val isEquipped = when (item.category) {
        ShopCategory.ACCESSORY -> stats.accessoryId == item.id
        ShopCategory.BACKGROUND -> stats.backgroundId == item.id
        ShopCategory.HINT -> false
    }
    val ownedHintCount = when (item.id) {
        ShopCatalog.HINT_FREEZE -> stats.freezeHints
        ShopCatalog.HINT_ELIMINATE -> stats.eliminateHints
        else -> 0
    }
    val canAfford = stats.totalCoins >= item.price

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isEquipped) RoyalBlueLight.copy(alpha = 0.45f) else Color.White
        ),
        border = BorderStroke(
            width = if (isEquipped) 2.5.dp else 1.5.dp,
            color = if (isEquipped) RoyalBlue else Color(0xFFCBD5E1)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (item.category == ShopCategory.BACKGROUND && item.gradient.isNotEmpty()) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(Brush.linearGradient(item.gradient.map { Color(it) })),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = item.emoji, fontSize = 24.sp)
                    }
                } else {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(GoldAmberLight.copy(alpha = 0.65f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = item.emoji, fontSize = 28.sp)
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.nameHebrew,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = InkDark
                    )
                    Text(
                        text = item.descriptionHebrew,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF475569)
                    )
                    if (isHint) {
                        Text(
                            text = "במלאי שלך: $ownedHintCount",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = RoyalBlue
                        )
                    }
                }
            }

            if (isOwned) {
                if (item.category == ShopCategory.BACKGROUND && isEquipped) {
                    OutlinedButton(
                        onClick = {},
                        enabled = false,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .defaultMinSize(minHeight = 44.dp)
                    ) {
                        Text("✓ רקע פעיל כעת", fontWeight = FontWeight.Bold, color = MasteryGreen)
                    }
                } else {
                    FilledTonalButton(
                        onClick = onEquipToggle,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = if (isEquipped) Color(0xFFDCFCE7) else RoyalBlueLight
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .defaultMinSize(minHeight = 44.dp)
                    ) {
                        Text(
                            text = if (isEquipped) "✓ מצויד על הדמות (לחץ להסרה)" else "הפעל / צייד פריט זה",
                            fontWeight = FontWeight.Bold,
                            color = InkDark
                        )
                    }
                }
            } else {
                Button(
                    onClick = onBuy,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (canAfford) Color(0xFFD97706) else Color(0xFF94A3B8)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 46.dp)
                ) {
                    Text(
                        text = if (isHint) "קנה רמז (${item.price} 🪙)" else "קנה עכשיו (${item.price} 🪙)",
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    }
}
