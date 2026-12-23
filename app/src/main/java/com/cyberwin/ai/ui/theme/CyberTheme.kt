package com.cyberwin.ai.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.dp

val LocalCyberColors = staticCompositionLocalOf { CyberSemanticColors() }
val LocalCyberTelemetry = staticCompositionLocalOf { CyberTelemetryTextStyles() }

private val CyberShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(6.dp),
    medium = RoundedCornerShape(10.dp),
    large = RoundedCornerShape(14.dp),
    extraLarge = RoundedCornerShape(18.dp)
)

object CyberWinTheme {
    val colors: CyberSemanticColors
        @Composable
        @ReadOnlyComposable
        get() = LocalCyberColors.current

    val telemetry: CyberTelemetryTextStyles
        @Composable
        @ReadOnlyComposable
        get() = LocalCyberTelemetry.current
}

@Composable
fun CyberWinTheme(
    content: @Composable () -> Unit
) {
    val cyberColors = CyberSemanticColors()
    val telemetryStyles = CyberTelemetryTextStyles()

    CompositionLocalProvider(
        LocalCyberColors provides cyberColors,
        LocalCyberTelemetry provides telemetryStyles
    ) {
        MaterialTheme(
            colorScheme = CyberMaterialColorScheme,
            typography = CyberMaterialTypography,
            shapes = CyberShapes,
            content = content
        )
    }
}
