package com.nuur.muslim.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = GoldPrimary,
    onPrimary = EmeraldDeepest,
    primaryContainer = GoldContainerDark,
    onPrimaryContainer = GoldLight,
    secondary = EmeraldSurfaceVariant,
    onSecondary = IvoryText,
    secondaryContainer = EmeraldSurface,
    onSecondaryContainer = GoldLight,
    tertiary = GoldLight,
    onTertiary = EmeraldDeepest,
    background = EmeraldBackground,
    onBackground = IvoryText,
    surface = EmeraldSurface,
    onSurface = IvoryText,
    surfaceVariant = EmeraldSurfaceVariant,
    onSurfaceVariant = SageMuted,
    outline = EmeraldBorder,
    outlineVariant = EmeraldBorder.copy(alpha = 0.55f),
    error = ErrorCoralDark,
    onError = EmeraldDeepest
)

private val LightColorScheme = lightColorScheme(
    primary = EmeraldInk,
    onPrimary = ParchmentSurface,
    primaryContainer = TileMintLight,
    onPrimaryContainer = EmeraldInk,
    secondary = AntiqueGold,
    onSecondary = ParchmentSurface,
    secondaryContainer = AntiqueGoldContainer,
    onSecondaryContainer = EmeraldForest,
    tertiary = AntiqueGold,
    onTertiary = ParchmentSurface,
    background = ParchmentBackground,
    onBackground = EmeraldForest,
    surface = ParchmentSurface,
    onSurface = EmeraldForest,
    surfaceVariant = ParchmentVariant,
    onSurfaceVariant = EmeraldInkMuted,
    outline = ParchmentBorder,
    outlineVariant = ParchmentBorder.copy(alpha = 0.65f),
    error = ErrorCoralLight,
    onError = ParchmentSurface
)

data class MuslimExtendedColors(
    val isDark: Boolean,
    val goldAccent: Color,
    val goldSoft: Color,
    val goldBadgeBg: Color,
    val goldBadgeText: Color,
    val heroTop: Color,
    val heroMid: Color,
    val heroBottom: Color,
    val promoStart: Color,
    val promoEnd: Color,
    val promoText: Color,
    val promoSubtext: Color,
    val featureTints: List<Color>,
    val featureIconTints: List<Color>,
    val navActivePill: Color,
    val emeraldActionBg: Color,
    val emeraldActionContent: Color,
    val emeraldBannerBg: Color
)

private val LightExtendedColors = MuslimExtendedColors(
    isDark = false,
    goldAccent = AntiqueGold,
    goldSoft = GoldLight,
    goldBadgeBg = GoldBadgeBg,
    goldBadgeText = GoldBadgeText,
    heroTop = HeroArchTop,
    heroMid = HeroArchMid,
    heroBottom = HeroArchBottom,
    promoStart = PromoCreamStart,
    promoEnd = PromoCreamEnd,
    promoText = EmeraldForest,
    promoSubtext = EmeraldInkMuted,
    featureTints = listOf(
        TileMintLight,
        TileLavenderLight,
        TileSageLight,
        TileSkyLight,
        TileSandLight,
        TilePeachLight
    ),
    featureIconTints = listOf(
        Color(0xFF0A4D36),
        Color(0xFF154D5F),
        Color(0xFF1E5629),
        Color(0xFF0D4E4B),
        Color(0xFFB57C1E),
        Color(0xFF11613B)
    ),
    navActivePill = Color(0xFFE1EFE8),
    emeraldActionBg = EmeraldInk,
    emeraldActionContent = ParchmentSurface,
    emeraldBannerBg = TileMintLight
)

private val DarkExtendedColors = MuslimExtendedColors(
    isDark = true,
    goldAccent = GoldPrimary,
    goldSoft = GoldLight,
    goldBadgeBg = GoldPrimary,
    goldBadgeText = EmeraldDeepest,
    heroTop = EmeraldBackground,
    heroMid = EmeraldSurface,
    heroBottom = EmeraldDeepest,
    promoStart = Color(0xFF13392A),
    promoEnd = Color(0xFF0C261C),
    promoText = IvoryText,
    promoSubtext = SageMuted,
    featureTints = listOf(
        TileMintDark,
        TileLavenderDark,
        TileSageDark,
        TileSkyDark,
        TileSandDark,
        TilePeachDark
    ),
    featureIconTints = listOf(
        GoldLight,
        Color(0xFF9CD3E6),
        Color(0xFFA7DFA9),
        Color(0xFF8FD9D2),
        GoldPrimary,
        Color(0xFF8BE0B0)
    ),
    navActivePill = EmeraldSurfaceVariant,
    emeraldActionBg = GoldPrimary,
    emeraldActionContent = EmeraldDeepest,
    emeraldBannerBg = TileMintDark
)

val LocalMuslimColors = staticCompositionLocalOf { LightExtendedColors }

val NuurShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

enum class AppThemeMode(val id: String) {
    DARK("dark"),
    LIGHT("light"),
    SYSTEM("system");

    companion object {
        fun fromId(id: String): AppThemeMode = entries.firstOrNull { it.id == id } ?: LIGHT
    }
}

@Composable
fun NuurQuranTheme(
    themeMode: AppThemeMode = AppThemeMode.LIGHT,
    content: @Composable () -> Unit
) {
    val useDark = when (themeMode) {
        AppThemeMode.DARK -> true
        AppThemeMode.LIGHT -> false
        AppThemeMode.SYSTEM -> isSystemInDarkTheme()
    }
    val colorScheme = if (useDark) DarkColorScheme else LightColorScheme
    val extendedColors = if (useDark) DarkExtendedColors else LightExtendedColors

    CompositionLocalProvider(LocalMuslimColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = NuurTypography,
            shapes = NuurShapes,
            content = content
        )
    }
}
