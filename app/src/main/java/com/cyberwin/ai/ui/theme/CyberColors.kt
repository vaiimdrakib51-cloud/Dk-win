package com.cyberwin.ai.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

object CyberPalette {
    // Core Surfaces
    val DeepCyberBlack = Color(0xFF06090F)
    val GraphiteDark = Color(0xFF0C121C)
    val GraphiteCard = Color(0xFF121A28)
    val GraphiteElevated = Color(0xFF192336)
    val BorderSubtle = Color(0xFF23314A)
    val BorderActive = Color(0xFF2F4568)

    // Primary Cyber Accents
    val NeonGreen = Color(0xFF00FF9D)
    val NeonGreenMuted = Color(0xFF0A3327)
    val ElectricCyan = Color(0xFF00E5FF)
    val ElectricCyanMuted = Color(0xFF082E3B)
    val CyberPurple = Color(0xFF9D4EDD)
    val CyberPurpleMuted = Color(0xFF29163D)

    // Typography & Iconography (High-contrast WCAG AA+)
    val TextPrimary = Color(0xFFF0F6FC)
    val TextSecondary = Color(0xFF9FB0C7)
    val TextMuted = Color(0xFF6B7D96)

    // Evaluation & Integrity Status Colors
    val StatusWin = Color(0xFF00E676)
    val StatusWinContainer = Color(0xFF092E1E)
    val StatusLoss = Color(0xFFFF4D6D)
    val StatusLossContainer = Color(0xFF38101C)
    val StatusPending = Color(0xFFFFB300)
    val StatusPendingContainer = Color(0xFF362705)
    val StatusExcluded = Color(0xFF7B8898)
    val StatusExcludedContainer = Color(0xFF1D242E)

    // Game Number / Color Domain Indicators
    val DomainGreen = Color(0xFF00D67D)
    val DomainRed = Color(0xFFFF4D6D)
    val DomainViolet = Color(0xFFA855F7)
}

@Immutable
data class CyberSemanticColors(
    val background: Color = CyberPalette.DeepCyberBlack,
    val surfaceCard: Color = CyberPalette.GraphiteCard,
    val surfaceElevated: Color = CyberPalette.GraphiteElevated,
    val borderSubtle: Color = CyberPalette.BorderSubtle,
    val borderAccent: Color = CyberPalette.ElectricCyan.copy(alpha = 0.35f),
    val neonGreen: Color = CyberPalette.NeonGreen,
    val electricCyan: Color = CyberPalette.ElectricCyan,
    val cyberPurple: Color = CyberPalette.CyberPurple,
    val textPrimary: Color = CyberPalette.TextPrimary,
    val textSecondary: Color = CyberPalette.TextSecondary,
    val textMuted: Color = CyberPalette.TextMuted,
    val win: Color = CyberPalette.StatusWin,
    val winContainer: Color = CyberPalette.StatusWinContainer,
    val loss: Color = CyberPalette.StatusLoss,
    val lossContainer: Color = CyberPalette.StatusLossContainer,
    val pending: Color = CyberPalette.StatusPending,
    val pendingContainer: Color = CyberPalette.StatusPendingContainer,
    val excluded: Color = CyberPalette.StatusExcluded,
    val excludedContainer: Color = CyberPalette.StatusExcludedContainer,
    val circuitLine: Color = CyberPalette.ElectricCyan.copy(alpha = 0.06f),
    val circuitNode: Color = CyberPalette.NeonGreen.copy(alpha = 0.14f)
)

internal val CyberMaterialColorScheme = darkColorScheme(
    primary = CyberPalette.NeonGreen,
    onPrimary = CyberPalette.DeepCyberBlack,
    primaryContainer = CyberPalette.NeonGreenMuted,
    onPrimaryContainer = CyberPalette.NeonGreen,
    secondary = CyberPalette.ElectricCyan,
    onSecondary = CyberPalette.DeepCyberBlack,
    secondaryContainer = CyberPalette.ElectricCyanMuted,
    onSecondaryContainer = CyberPalette.ElectricCyan,
    tertiary = CyberPalette.CyberPurple,
    onTertiary = CyberPalette.TextPrimary,
    tertiaryContainer = CyberPalette.CyberPurpleMuted,
    onTertiaryContainer = CyberPalette.TextPrimary,
    background = CyberPalette.DeepCyberBlack,
    onBackground = CyberPalette.TextPrimary,
    surface = CyberPalette.GraphiteDark,
    onSurface = CyberPalette.TextPrimary,
    surfaceVariant = CyberPalette.GraphiteCard,
    onSurfaceVariant = CyberPalette.TextSecondary,
    surfaceContainerLowest = CyberPalette.DeepCyberBlack,
    surfaceContainerLow = CyberPalette.GraphiteDark,
    surfaceContainer = CyberPalette.GraphiteCard,
    surfaceContainerHigh = CyberPalette.GraphiteElevated,
    outline = CyberPalette.BorderActive,
    outlineVariant = CyberPalette.BorderSubtle,
    error = CyberPalette.StatusLoss,
    onError = CyberPalette.DeepCyberBlack,
    errorContainer = CyberPalette.StatusLossContainer,
    onErrorContainer = CyberPalette.StatusLoss
)
