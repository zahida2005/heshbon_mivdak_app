package com.heshbon.mivdak.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

private val ColorSurfaceVariant = androidx.compose.ui.graphics.Color(0xFFF1F5F9)

private val AdventureLightColorScheme = lightColorScheme(
    primary = RoyalBlue,
    onPrimary = CardSurface,
    primaryContainer = RoyalBlueLight,
    onPrimaryContainer = RoyalBlueDark,
    secondary = EmeraldGreen,
    onSecondary = CardSurface,
    secondaryContainer = EmeraldGreenLight,
    onSecondaryContainer = EmeraldGreenDark,
    tertiary = PurpleMagic,
    onTertiary = CardSurface,
    tertiaryContainer = PurpleMagicLight,
    background = SkyBackground,
    onBackground = InkDark,
    surface = CardSurface,
    onSurface = InkDark,
    surfaceVariant = ColorSurfaceVariant,
    onSurfaceVariant = InkMuted,
    error = CoralRed,
    errorContainer = CoralRedLight
)

@Composable
fun Theme(
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(
            colorScheme = AdventureLightColorScheme,
            typography = Typography,
            content = content
        )
    }
}
