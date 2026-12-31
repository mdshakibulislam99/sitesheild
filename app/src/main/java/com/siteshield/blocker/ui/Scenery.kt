package com.siteshield.blocker.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.dp

/** Scales with the card, keeping the landscape on the trailing side of the text. */
@Composable
internal fun ScenicHeader(modifier: Modifier, content: @Composable BoxScope.() -> Unit) {
    Box(
        modifier.clip(RoundedCornerShape(24.dp)).drawWithCache {
            val w = size.width
            val h = size.height
            val u = minOf(w / 360f, h / 144f)
            val sky = Brush.linearGradient(
                listOf(Color(0xFF113846), Color(0xFF116964), Color(0xFF64BFB0)),
                Offset(w * .34f, h), Offset(w, 0f)
            )
            val sun = Offset(w - 61 * u, 46 * u)
            val glow = Brush.radialGradient(
                listOf(Color(0x66FFF5B3), Color.Transparent), sun, 68 * u
            )
            fun hill(left: Float, middle: Float, right: Float) = Path().apply {
                moveTo(0f, h)
                lineTo(0f, left * h)
                cubicTo(w * .45f, h * left, w * .52f, h * middle, .67f * w, h * middle)
                cubicTo(w * .8f, h * middle, .86f * w, h * right, w, h * right)
                lineTo(w, h)
                close()
            }
            val far = hill(1f, .70f, .34f)
            val near = hill(.88f, .78f, .54f)
            val forest = hill(.90f, .91f, .69f)
            fun pine(x: Int, bottom: Float, height: Int) {
                val cx = w - x * u
                val y = h * bottom
                val ht = height * u
                for (level in 0..3) {
                    val half = ht * (.084f + .038f * level)
                    val tip = y - ht * (1f - level * .18f)
                    forest.moveTo(cx, tip)
                    forest.lineTo(cx + half, tip + ht * .46f)
                    forest.lineTo(cx - half, tip + ht * .46f)
                    forest.close()
                }
            }
            pine(6, .84f, 68)
            pine(24, .84f, 49)
            pine(39, .87f, 33)
            pine(56, .91f, 43)
            pine(68, .91f, 26)
            pine(88, .96f, 31)
            pine(98, .96f, 22)
            val shade = Brush.horizontalGradient(
                listOf(Color(0xFF103845), Color(0xF511434A), Color.Transparent),
                startX = 0f, endX = w - 48 * u
            )
            onDrawBehind {
                drawRect(sky)
                drawCircle(glow, 68 * u, sun)
                drawCircle(Color(0xFFFFE5A5), 19 * u, sun)
                drawPath(far, Color(0xFF439C86))
                drawPath(near, Color(0xFF216D66))
                drawPath(forest, Color(0xFF0D4146))
                drawRect(shade)
            }
        },
        content = content
    )
}
