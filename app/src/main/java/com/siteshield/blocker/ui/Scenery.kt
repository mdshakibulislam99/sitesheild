package com.siteshield.blocker.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.dp

internal enum class Scene(val left: Color, val right: Color, val hill: Color, val foreground: Color, val light: Color) {
    Morning(Color(0xFF126969), Color(0xFF288C88), Color(0xFF176D70), Color(0xFF0B515A), Color(0xFFFFE2A0)),
    Afternoon(Color(0xFF0E756C), Color(0xFF134E4A), Color(0xFF0C5953), Color(0xFF083F3B), Color(0xFFF3DA80)),
    Evening(Color(0xFF154E59), Color(0xFF995367), Color(0xFF33475C), Color(0xFF133C46), Color(0xFFFFB46F)),
    Night(Color(0xFF102C46), Color(0xFF293865), Color(0xFF192B4D), Color(0xFF0C1D36), Color(0xFFFFF2CB))
}

internal fun sceneAt(hour: Int) = when (hour) {
    in 6..11 -> Scene.Morning
    in 12..16 -> Scene.Afternoon
    in 17..19 -> Scene.Evening
    else -> Scene.Night
}

@Composable
internal fun ScenicHeader(modifier: Modifier, scene: Scene, content: @Composable BoxScope.() -> Unit) {
    Box(modifier.drawWithCache {
        val w = size.width
        val h = size.height
        val sky = Brush.linearGradient(listOf(scene.left, scene.right), Offset.Zero, Offset(w, h * .55f))
        val night = scene == Scene.Night
        val center = Offset(w - 53.dp.toPx(), when (scene) {
            Scene.Morning -> 37.dp
            Scene.Evening -> 41.dp
            else -> 29.dp
        }.toPx())
        val radius = 13.dp.toPx()
        val glowColor = when (scene) {
            Scene.Morning -> Color(0x99FFD48A)
            Scene.Evening -> Color(0xD9FF8C52)
            Scene.Afternoon -> Color(0x55FDE68A)
            Scene.Night -> Color(0x445B9CFF)
        }
        val glow = Brush.radialGradient(listOf(glowColor, Color.Transparent), center, 78.dp.toPx())
        fun ridge(start: Float, first: Float, second: Float, end: Float) = Path().apply {
            moveTo(0f, start * h)
            cubicTo(.45f * w, first * h, .66f * w, second * h, w, end * h)
            lineTo(w, h)
            lineTo(0f, h)
            close()
        }
        val far = ridge(.70f, .36f, .99f, .50f)
        val near = ridge(.81f, .51f, 1.07f, .71f)
        val moon = Path().apply {
            moveTo(center.x + radius * .35f, center.y - radius)
            relativeCubicTo(-2 * radius, 0f, -1.5f * radius, 3 * radius, .65f * radius, 1.45f * radius)
            relativeCubicTo(-radius, .25f * radius, -1.35f * radius, -.76f * radius, -.65f * radius, -1.45f * radius)
            close()
        }
        onDrawBehind {
            drawRect(sky)
            drawRect(glow)
            if (night) {
                for (i in 1..24) {
                    val star = Offset(w * (.56f + (i * 37 % 43) / 100f), h * (.05f + (i * 13 % 42) / 100f))
                    if ((star - center).getDistance() > 21.dp.toPx()) {
                        drawCircle(Color.White.copy(alpha = if (i % 3 == 0) .85f else .48f),
                            if (i % 3 == 0) 1.dp.toPx() else .65.dp.toPx(), star)
                    }
                }
                drawPath(moon, scene.light)
            } else {
                drawCircle(scene.light.copy(alpha = .22f), 22.dp.toPx(), center)
                drawCircle(scene.light.copy(alpha = .88f), radius, center)
            }
            drawPath(far, scene.hill.copy(alpha = .86f))
            drawPath(near, scene.foreground)
        }
    }, content = content)
}
