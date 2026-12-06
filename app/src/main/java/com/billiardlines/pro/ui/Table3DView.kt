package com.billiardlines.pro.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun Table3DView(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.fillMaxWidth().height(280.dp)) {
        val width = size.width
        val height = size.height

        // Mesa en perspectiva simple
        val tablePath = Path().apply {
            moveTo(width * 0.12f, height * 0.28f)
            lineTo(width * 0.88f, height * 0.18f)
            lineTo(width * 0.92f, height * 0.78f)
            lineTo(width * 0.08f, height * 0.88f)
            close()
        }
        drawPath(tablePath, Color(0xFF1A4A8C))
        drawPath(tablePath, Color.White, style = Stroke(width = 6f))

        // Líneas de trayectoria de ejemplo
        drawLine(
            color = Color.White,
            start = Offset(width * 0.35f, height * 0.55f),
            end = Offset(width * 0.68f, height * 0.42f),
            strokeWidth = 5f
        )
        drawLine(
            color = Color.Cyan,
            start = Offset(width * 0.68f, height * 0.42f),
            end = Offset(width * 0.82f, height * 0.32f),
            strokeWidth = 4f
        )
        drawLine(
            color = Color.Yellow,
            start = Offset(width * 0.82f, height * 0.32f),
            end = Offset(width * 0.75f, height * 0.22f),
            strokeWidth = 3f
        )

        // Bolas
        drawCircle(Color.White, 14f, Offset(width * 0.35f, height * 0.55f))
        drawCircle(Color.Red, 14f, Offset(width * 0.62f, height * 0.48f))
        drawCircle(Color.Yellow, 12f, Offset(width * 0.5f, height * 0.6f))
        drawCircle(Color.Black, 12f, Offset(width * 0.45f, height * 0.7f))
    }
}
