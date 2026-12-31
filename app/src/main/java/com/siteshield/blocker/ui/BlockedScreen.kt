package com.siteshield.blocker.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.*
import com.siteshield.blocker.R
import com.siteshield.blocker.data.ForceModePrefs

@Composable
internal fun BlockedScreen(
    kind: BlockedItemKind,
    subject: String,
    permanent: Boolean,
    itemUntil: Long,
    customMessage: String,
    isPreview: Boolean,
    isDark: Boolean,
    returnToHome: Boolean,
    onReturn: () -> Unit
) {
    val context = LocalContext.current
    val deadline = remember(kind, subject, permanent, itemUntil, isPreview) {
        val now = System.currentTimeMillis()
        val protectionUntil = if (kind == BlockedItemKind.FORCE_MODE)
            now + ForceModePrefs.getEffectiveLockRemainingMillis(context) else 0L
        blockDeadline(kind, permanent, itemUntil, protectionUntil, now)
    }
    val sample = isPreview && deadline == 0L && !permanent
    val end = remember(sample, deadline) { if (sample) System.currentTimeMillis() + 2_453_000L else deadline }
    val now by clockUntil(end)
    val remaining = (end - now).coerceAtLeast(0L)
    val timed = remaining > 0
    val copy = blockedScreenCopy(kind, permanent, timed)
    val ink = if (isDark) Color(0xFFFFF1F5) else Color(0xFF0C0B25)
    val muted = if (isDark) Color(0xFFE0CBD6) else Color(0xFF49495F)
    val accent = if (isDark) Color(0xFFFF668A) else Color(0xFFE30034)
    val pink = if (isDark) Color(0xFF361B29) else Color(0xFFFFDFEC)
    val bg = if (isDark) Color(0xFF160E17) else Color(0xFFFCFAFD)
    BoxWithConstraints(Modifier.fillMaxSize().background(bg)) {
        BlockBackdrop(isDark)
        val width = minOf(maxWidth, 460.dp)
        val unit = width.value / 400f
        Column(Modifier.fillMaxSize().safeDrawingPadding().verticalScroll(rememberScrollState())
            .padding(top = 12.dp, bottom = 44.dp),
            horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Column(Modifier.width(width * .865f), horizontalAlignment = Alignment.CenterHorizontally) {
                Image(painterResource(R.drawable.blocked_hero), null,
                    Modifier.width(width * .65f).height(minOf(width * .49f, this@BoxWithConstraints.maxHeight * .25f)))
                Spacer(Modifier.height(20.dp))
                Text(buildAnnotatedString {
                    append("Blocked by ")
                    withStyle(SpanStyle(color = accent)) { append("SiteShield") }
                }, color = ink, fontSize = (33 * unit).sp, lineHeight = (39 * unit).sp,
                    fontWeight = FontWeight.Bold, letterSpacing = (-1.2).sp, textAlign = TextAlign.Center)
                Spacer(Modifier.height(12.dp))
                if (kind != BlockedItemKind.FORCE_MODE && subject.isNotBlank()) {
                    Text(subject, color = accent, fontWeight = FontWeight.SemiBold,
                        fontSize = 17.sp, textAlign = TextAlign.Center,
                        maxLines = 2, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)
                    Spacer(Modifier.height(6.dp))
                }
                Text(copy.description, Modifier.padding(horizontal = 14.dp), color = muted,
                    fontSize = (18 * unit).sp, lineHeight = (23 * unit).sp, textAlign = TextAlign.Center)
                Spacer(Modifier.height(25.dp))
                val shape = RoundedCornerShape(23.dp)
                Row(Modifier.fillMaxWidth().border(1.5.dp, accent.copy(alpha = .09f), shape)
                    .padding(4.dp).background(Brush.linearGradient(listOf(pink.copy(alpha = .28f), pink)), shape)
                    .padding(horizontal = 17.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(width * .15f).background(Color.White.copy(alpha = .23f), CircleShape),
                        contentAlignment = Alignment.Center) {
                        Canvas(Modifier.fillMaxSize(.76f)) {
                            val r = size.width / 2
                            drawCircle(accent, radius = r * .9f, style = Stroke(r * .19f))
                            drawLine(ink, center, center - Offset(0f, r * .47f), r * .17f, StrokeCap.Round)
                            drawLine(ink, center, center + Offset(r * .39f, 0f), r * .17f, StrokeCap.Round)
                        }
                    }
                    VerticalDivider(Modifier.padding(horizontal = width * .048f).height(60.dp),
                        color = accent.copy(alpha = .32f))
                    Column(Modifier.weight(1f)) {
                        Text(if (!timed) "Protection status" else if (sample) "Sample countdown" else "Protection Remaining",
                            color = muted, fontSize = (15 * unit).sp)
                        Text(if (timed) focusCountdown(remaining) else copy.status,
                            color = accent, fontSize = ((if (!timed || remaining > 86_399_000L) 20 else 34) * unit).sp,
                            letterSpacing = if (timed) 1.sp else 0.sp, fontWeight = FontWeight.Bold)
                    }
                }
                if (customMessage.isNotBlank()) {
                    Spacer(Modifier.height(19.dp))
                    Row(Modifier.fillMaxWidth().background(pink, shape).padding(horizontal = 26.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Canvas(Modifier.size(32.dp)) {
                            val r = size.width / 2
                            for (radius in listOf(.82f, .48f, .14f)) {
                                drawArc(accent, -20f, 310f, false, center - Offset(r * radius, r * radius),
                                    androidx.compose.ui.geometry.Size(2*r*radius, 2*r*radius), style = Stroke(.18f*r))
                            }
                            drawLine(accent, center, Offset(size.width, 0f), .18f*r, StrokeCap.Round)
                            drawLine(accent, Offset(1.65f*r, .35f*r), Offset(1.68f*r, 0f), .18f*r)
                            drawLine(accent, Offset(1.65f*r, .35f*r), Offset(2*r, .32f*r), .18f*r)
                        }
                        VerticalDivider(Modifier.padding(horizontal = 18.dp).height(36.dp), color = accent.copy(alpha = .32f))
                        Text("“$customMessage”", color = ink, fontSize = 15.sp, lineHeight = 19.sp)
                    }
                }
                Spacer(Modifier.height(36.dp))
                Button(onClick = onReturn,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 60.dp)
                        .shadow(12.dp, CircleShape, ambientColor = accent, spotColor = accent)
                        .background(Brush.linearGradient(listOf(Color(0xFFFF1845), Color(0xFFCB0028))), CircleShape),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color.White),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp)) {
                    Icon(
                        if (returnToHome) Icons.Filled.Home else Icons.AutoMirrored.Filled.ArrowBack,
                        null,
                        Modifier.size(29.dp)
                    )
                    VerticalDivider(Modifier.padding(horizontal = 12.dp).height(29.dp), color = Color.White.copy(alpha = .7f))
                    Text(
                        when {
                            isPreview -> "Close Preview"
                            returnToHome -> "Return to Home Screen"
                            else -> "Return to Previous Screen"
                        },
                        fontSize = (16 * unit).sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f, false))
                    Spacer(Modifier.width(14.dp))
                    Icon(LucideIcons.ChevronRight, null, Modifier.size(21.dp))
                }
            }
        }
    }
}

@Composable
private fun BlockBackdrop(dark: Boolean) {
    Canvas(Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val rose = Color(0xFFFF4777).copy(alpha = if (dark) .12f else .09f)
        drawCircle(rose, .2f*w, Offset(-.075f*w, .12f*w))
        drawCircle(rose, .06f*w, Offset(w, h*.36f))
        drawPath(Path().apply {
            moveTo(0f, 0f)
            lineTo(.56f*w, 0f)
            cubicTo(.45f*w, .25f*w, .2f*w, .12f*w, 0f, .4f*w)
            close()
        }, rose)
        fun wave(start: Float, end: Float, peak: Float, color: Brush) {
            drawPath(Path().apply {
                moveTo(0f, h*start)
                cubicTo(.24f*w, h*(start-.01f), .37f*w, h*peak, .63f*w, h*(peak-.035f))
                cubicTo(.78f*w, h*(peak-.05f), .89f*w, h*end, w, h*end)
                lineTo(w,h)
                lineTo(0f,h)
                close()
            }, color)
        }
        wave(.896f,.9f,.96f, SolidColor(rose))
        wave(.98f,.89f,.985f, SolidColor(rose.copy(alpha = .18f)))
        wave(1.06f,.875f,1f, Brush.horizontalGradient(listOf(Color(0xFFFF345E), Color(0xFFD30032), Color(0xFFFF1748))))
    }
}
