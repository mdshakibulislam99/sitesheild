package com.siteshield.blocker.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.siteshield.blocker.R

private val introCopy = listOf(
    Triple("Focus on what", "matters.", "Block distracting apps and websites."),
    Triple("Stay", "committed.", "Start a hard block to lock a rule until its timer ends."),
    Triple("Your privacy", "comes first.", "Your blocking data stays on your device."),
    Triple("You’re almost", "ready.", "Choose the permissions SiteShield needs to protect your focus."),
    Triple("Enable", "protection.", "Choose what SiteShield can access.")
)

@Composable
internal fun OnboardingPages(step: Int, onNext: () -> Unit, onSkip: () -> Unit, permissions: @Composable () -> Unit) {
    val colors = MaterialTheme.colorScheme
    val access = step == introCopy.lastIndex
    val (lead, end, detail) = introCopy[step]
    Surface(Modifier.fillMaxSize(), color = colors.background) {
        Column(Modifier.safeDrawingPadding(), horizontalAlignment = Alignment.CenterHorizontally) {
            BoxWithConstraints(Modifier.weight(1f).fillMaxWidth()) {
                val heroHeight = if (access) minOf(maxWidth / 3f, 160.dp) else minOf(maxWidth * 1.12f, maxHeight * .72f)
                val titleSize = if (access) 29.sp else (maxWidth.value * .097f).coerceIn(30f, 44f).sp
                key(step) {
                    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
                        Box {
                            IntroPhoto(step, Modifier.fillMaxWidth().padding(top = if (access) 52.dp else 0.dp).height(heroHeight))
                            Row(Modifier.fillMaxWidth().heightIn(min = 54.dp).padding(horizontal = 18.dp),
                                verticalAlignment = Alignment.CenterVertically) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(Icons.Filled.Shield, null, Modifier.size(32.dp), tint = colors.primary)
                                    Icon(LucideIcons.Check, null, Modifier.size(17.dp), tint = colors.background)
                                }
                                Text("Site", fontWeight = FontWeight.Black, fontSize = 23.sp)
                                Text("Shield", fontWeight = FontWeight.Black, fontSize = 23.sp, color = colors.primary)
                                Spacer(Modifier.weight(1f))
                                if (step != 3) TextButton(onClick = onSkip) {
                                    Text("Skip", color = colors.onSurfaceVariant, fontSize = 16.sp)
                                }
                            }
                        }
                        Column(Modifier.fillMaxWidth().padding(horizontal = if (access) 16.dp else 26.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Column(Modifier.width(IntrinsicSize.Max)) {
                                Text(if (access) "$lead $end" else "$lead\n$end",
                                    fontSize = titleSize, lineHeight = titleSize * 1.09f,
                                    fontWeight = FontWeight.Black, letterSpacing = (-1).sp)
                                Canvas(Modifier.fillMaxWidth().height(6.dp)) {
                                    val start = if (access || step == 2) .42f else .08f
                                    val finish = if (step == 0 || step == 3) .53f else .92f
                                    val arc = Path().apply {
                                        moveTo(size.width * start, size.height * .8f)
                                        quadraticTo(size.width * (start + finish) / 2, 0f,
                                            size.width * finish, size.height * .8f)
                                    }
                                    drawPath(arc, colors.primary, style = Stroke(3.dp.toPx(), cap = StrokeCap.Round))
                                }
                            }
                            Text(detail, fontSize = if (access) 15.sp else 18.sp,
                                lineHeight = if (access) 19.sp else 25.sp, color = colors.onSurfaceVariant)
                            if (access) permissions()
                        }
                    }
                }
            }
            Row(Modifier.padding(vertical = if (access) 12.dp else 24.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                repeat(introCopy.size) {
                    Box(Modifier.size(9.dp).background(if (step == it) colors.primary else colors.outlineVariant, CircleShape))
                }
            }
            Button(onClick = onNext, shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 16.dp).heightIn(min = 56.dp)) {
                Text(when (step) {
                    3 -> "Set up protection"
                    4 -> "Get started"
                    else -> "Next"
                }, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Spacer(Modifier.width(10.dp))
                Icon(LucideIcons.ArrowRight, null, Modifier.size(20.dp))
            }
        }
    }
}

@Composable
private fun IntroPhoto(step: Int, modifier: Modifier) {
    val access = step == 4
    val photo = ImageBitmap.imageResource(when (step) {
        0 -> R.drawable.onboarding_0
        1 -> R.drawable.onboarding_1
        2 -> R.drawable.onboarding_2
        3 -> R.drawable.onboarding_3
        else -> R.drawable.onboarding_access
    })
    val bg = MaterialTheme.colorScheme.background
    Canvas(modifier) {
        val source = IntSize(photo.width, photo.height)
        val scale = minOf(size.width / source.width, size.height / source.height)
        val w = (source.width * scale).toInt()
        val h = (source.height * scale).toInt()
        val offset = IntOffset((size.width.toInt() - w) / 2, size.height.toInt() - h)
        drawImage(photo, IntOffset.Zero, source, offset, IntSize(w, h))

        // Anchor the fades to the drawn pixels, including when the image is inset.
        val corner = Offset(offset.x.toFloat(), offset.y.toFloat())
        val bounds = Size(w.toFloat(), h.toFloat())
        val clear = bg.copy(alpha = 0f)
        val vertical = if (access) {
            arrayOf(0f to bg, .09f to bg.copy(alpha = .45f), .23f to clear,
                .73f to clear, .93f to bg.copy(alpha = .24f), 1f to bg)
        } else {
            arrayOf(0f to bg, .05f to bg.copy(alpha = .88f), .17f to clear,
                .76f to clear, .9f to bg.copy(alpha = .65f), 1f to bg)
        }
        drawRect(Brush.verticalGradient(*vertical, startY = corner.y, endY = corner.y + h), corner, bounds)
        if (access || offset.x > 0) {
            drawRect(Brush.horizontalGradient(
                0f to bg, .05f to bg.copy(alpha = .45f), .16f to clear,
                .84f to clear, .95f to bg.copy(alpha = .45f), 1f to bg,
                startX = corner.x, endX = corner.x + w
            ), corner, bounds)
        }
    }
}
