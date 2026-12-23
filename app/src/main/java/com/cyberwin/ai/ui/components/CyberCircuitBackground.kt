package com.cyberwin.ai.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.dp
import com.cyberwin.ai.ui.theme.CyberWinTheme

@Composable
fun CyberCircuitBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val colors = CyberWinTheme.colors

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(colors.background)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val gridStep = 48.dp.toPx()
            val stroke = 1.dp.toPx()
            val nodeRadius = 2.dp.toPx()

            var x = gridStep
            while (x < size.width) {
                drawLine(
                    color = colors.circuitLine,
                    start = Offset(x, 0f),
                    end = Offset(x, size.height),
                    strokeWidth = stroke
                )
                x += gridStep
            }

            var y = gridStep
            while (y < size.height) {
                drawLine(
                    color = colors.circuitLine,
                    start = Offset(0f, y),
                    end = Offset(size.width, y),
                    strokeWidth = stroke
                )
                y += gridStep
            }

            // Sparse circuit junction nodes (low opacity, no visual clutter)
            var nx = gridStep * 2
            var rowIndex = 0
            while (nx < size.width) {
                var ny = gridStep * 2
                var colIndex = 0
                while (ny < size.height) {
                    if ((rowIndex + colIndex) % 3 == 0) {
                        drawCircle(
                            color = colors.circuitNode,
                            radius = nodeRadius,
                            center = Offset(nx, ny)
                        )
                    }
                    ny += gridStep * 2
                    colIndex++
                }
                nx += gridStep * 2
                rowIndex++
            }
        }

        content()
    }
}
