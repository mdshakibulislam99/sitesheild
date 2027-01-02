package com.siteshield.blocker.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.siteshield.blocker.data.BlockedKeywordEntity

internal const val ADULT_ASSET_DOMAIN_COUNT = 46_158

private val AdultRose = Color(0xFFE8174B)

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun AdultPackDialog(
    keywords: List<String>,
    filtersByName: Map<String, BlockedKeywordEntity>,
    adultEnabled: Boolean,
    hardUntilMs: Long,
    nowMs: Long,
    forceModeActive: Boolean,
    forceLocked: Boolean,
    accessibilityGuardActive: Boolean,
    busy: Boolean,
    onDismiss: () -> Unit,
    onEnableBrowserGuard: () -> Unit,
    onHardBlock: () -> Unit,
    onTogglePack: (Boolean) -> Unit,
    onAddDomain: (String) -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val dark = colors.background.red < 0.2f && isSystemInDarkTheme() || colors.background.red < 0.2f
    val softRose = if (dark) Color(0xFF451627) else Color(0xFFFFE7EE)
    val cardBg = if (dark) colors.surfaceVariant.copy(alpha = 0.65f) else colors.surface.copy(alpha = 0.92f)
    val isHardLocked = hardUntilMs > nowMs
    val isForceLocked = forceModeActive && forceLocked && adultEnabled
    val isLocked = isHardLocked || isForceLocked

    var domainInput by rememberSaveable { mutableStateOf("") }
    var addedNotice by remember { mutableStateOf<String?>(null) }

    val cleanHost = domainInput.trim().lowercase()
        .removePrefix("https://").removePrefix("http://")
        .substringBefore('/').trimEnd('.')
    val validHost = cleanHost.length <= 253 && '.' in cleanHost && cleanHost.split('.').all {
        it.matches(Regex("[a-z0-9]([a-z0-9-]{0,61}[a-z0-9])?"))
    }

    val statusText = when {
        isHardLocked -> "Hard Locked"
        isForceLocked -> "Hard Mode"
        adultEnabled -> "Active"
        else -> "Off"
    }
    val offLabel = when {
        isLocked -> if (isForceLocked) "Hard Mode" else "Locked"
        else -> "Turn Off"
    }

    Dialog(
        onDismissRequest = { if (!busy) onDismiss() },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .safeDrawingPadding()
                .imePadding()
                .fillMaxWidth(0.92f)
                .widthIn(max = 420.dp)
                .heightIn(max = 660.dp),
            shape = RoundedCornerShape(28.dp),
            color = colors.surface,
            border = BorderStroke(1.dp, colors.outlineVariant),
            shadowElevation = 20.dp
        ) {
            Box {
                AdultPackBackdrop(Modifier.matchParentSize(), softRose)
                Column(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f, fill = false)
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 20.dp, vertical = 18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        AdultPackHeader(
                            isLocked = isLocked,
                            statusText = statusText,
                            onDismiss = { if (!busy) onDismiss() }
                        )

                    if (!accessibilityGuardActive) {
                        PermissionWarningBanner(
                            title = "Browser Guard is off",
                            detail = "Enable Accessibility protection to block adult websites.",
                            onEnable = onEnableBrowserGuard
                        )
                    }

                    // Protection summary card (no giant domain list)
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        color = cardBg,
                        border = BorderStroke(1.dp, if (adultEnabled) AdultRose.copy(alpha = 0.28f) else colors.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = softRose,
                                modifier = Modifier.size(44.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        LucideIcons.Shield,
                                        contentDescription = null,
                                        tint = AdultRose,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = if (adultEnabled) "46,158+ Websites Blocked" else "46,158+ Websites Ready",
                                    color = colors.onSurface,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Verified adult domains & subdomains blocked instantly.",
                                    color = colors.onSurfaceVariant,
                                    fontSize = 12.sp,
                                    lineHeight = 16.sp
                                )
                            }
                            Spacer(Modifier.width(8.dp))
                            Surface(
                                shape = CircleShape,
                                color = if (adultEnabled) Color(0xFF119C5A).copy(alpha = 0.14f) else colors.surfaceVariant
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    Box(
                                        Modifier
                                            .size(7.dp)
                                            .clip(CircleShape)
                                            .background(if (adultEnabled) Color(0xFF119C5A) else colors.onSurfaceVariant)
                                    )
                                    Text(
                                        text = statusText,
                                        color = if (adultEnabled) Color(0xFF119C5A) else colors.onSurfaceVariant,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }

                    // URL keyword filters
                    if (keywords.isNotEmpty()) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "URL KEYWORD FILTERS",
                                color = colors.onSurfaceVariant,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.9.sp
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                keywords.forEach { keyword ->
                                    val active = filtersByName[keyword.lowercase()]?.enabled == true
                                    Surface(
                                        shape = CircleShape,
                                        color = if (active) softRose else cardBg,
                                        border = BorderStroke(
                                            1.dp,
                                            if (active) AdultRose.copy(alpha = 0.3f) else colors.outlineVariant
                                        )
                                    ) {
                                        Text(
                                            text = "$keyword · ${if (active) "On" else "Off"}",
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = if (active) AdultRose else colors.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Add extra custom website
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "ADD EXTRA WEBSITE",
                            color = colors.onSurfaceVariant,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.9.sp
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(13.dp),
                                color = cardBg,
                                border = BorderStroke(1.dp, colors.outlineVariant)
                            ) {
                                BasicTextField(
                                    value = domainInput,
                                    onValueChange = { domainInput = it; addedNotice = null },
                                    singleLine = true,
                                    textStyle = MaterialTheme.typography.bodyMedium.copy(color = colors.onSurface),
                                    cursorBrush = SolidColor(colors.primary),
                                    decorationBox = { innerTextField ->
                                        Box(Modifier.padding(horizontal = 12.dp, vertical = 12.dp)) {
                                            if (domainInput.isEmpty()) {
                                                Text("example.com", color = colors.onSurfaceVariant, fontSize = 13.sp)
                                            }
                                            innerTextField()
                                        }
                                    }
                                )
                            }
                            Button(
                                enabled = validHost && !busy,
                                onClick = {
                                    onAddDomain(cleanHost)
                                    addedNotice = "Added $cleanHost"
                                    domainInput = ""
                                },
                                shape = RoundedCornerShape(13.dp),
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)
                            ) {
                                Text("Add", fontWeight = FontWeight.SemiBold)
                            }
                        }
                        if (addedNotice != null) {
                            Text(
                                text = addedNotice!!,
                                fontSize = 12.sp,
                                color = colors.primary,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                    }

                    HorizontalDivider(color = colors.outlineVariant.copy(alpha = 0.6f))
                    // Sticky bottom actions
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = onDismiss,
                            enabled = !busy,
                            modifier = Modifier.weight(1f).heightIn(min = 48.dp),
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, colors.outlineVariant),
                            contentPadding = PaddingValues(horizontal = 6.dp)
                        ) {
                            Text("Close", fontWeight = FontWeight.SemiBold, fontSize = 13.sp, maxLines = 1)
                        }
                        OutlinedButton(
                            onClick = onHardBlock,
                            enabled = !isHardLocked && !busy,
                            modifier = Modifier.weight(0.95f).heightIn(min = 48.dp),
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.5.dp, AdultRose.copy(alpha = 0.55f)),
                            contentPadding = PaddingValues(horizontal = 6.dp)
                        ) {
                            Icon(LucideIcons.Lock, contentDescription = null, tint = AdultRose, modifier = Modifier.size(15.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Hard", color = AdultRose, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, maxLines = 1)
                        }
                        Button(
                            onClick = { onTogglePack(!adultEnabled) },
                            enabled = (!adultEnabled || !isLocked) && !busy,
                            modifier = Modifier.weight(1.25f).heightIn(min = 48.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (adultEnabled) AdultRose else colors.primary,
                                contentColor = if (adultEnabled) Color.White else colors.onPrimary,
                                disabledContainerColor = AdultRose.copy(alpha = 0.48f),
                                disabledContentColor = Color.White
                            ),
                            contentPadding = PaddingValues(horizontal = 6.dp)
                        ) {
                            Text(
                                text = if (adultEnabled) offLabel else "Block All",
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 13.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AdultPackHeader(
    isLocked: Boolean,
    statusText: String,
    onDismiss: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier.size(54.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(Modifier.fillMaxSize()) {
                val shield = Path().apply {
                    moveTo(size.width * 0.5f, size.height * 0.04f)
                    lineTo(size.width * 0.9f, size.height * 0.22f)
                    lineTo(size.width * 0.86f, size.height * 0.62f)
                    cubicTo(
                        size.width * 0.82f, size.height * 0.82f,
                        size.width * 0.62f, size.height * 0.94f,
                        size.width * 0.5f, size.height
                    )
                    cubicTo(
                        size.width * 0.38f, size.height * 0.94f,
                        size.width * 0.18f, size.height * 0.82f,
                        size.width * 0.14f, size.height * 0.62f
                    )
                    lineTo(size.width * 0.1f, size.height * 0.22f)
                    close()
                }
                drawPath(shield, Brush.verticalGradient(listOf(Color(0xFFFF526D), AdultRose)))
            }
            Icon(
                imageVector = if (isLocked) LucideIcons.Lock else LucideIcons.Shield,
                contentDescription = null,
                modifier = Modifier.size(22.dp),
                tint = Color.White
            )
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = "Adult Content",
                color = colors.onSurface,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = if (isLocked) "Protected · $statusText" else "Social media and everyday sites stay open",
                color = if (isLocked) AdultRose else colors.onSurfaceVariant,
                fontSize = 12.sp,
                lineHeight = 16.sp
            )
        }
        IconButton(
            onClick = onDismiss,
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(colors.surfaceVariant.copy(alpha = 0.7f))
        ) {
            Icon(LucideIcons.X, contentDescription = "Close", tint = colors.onSurfaceVariant, modifier = Modifier.size(18.dp))
        }
    }
}

@Composable
private fun AdultPackBackdrop(modifier: Modifier = Modifier, softRose: Color) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        drawCircle(
            brush = Brush.radialGradient(
                listOf(softRose.copy(alpha = 0.55f), Color.Transparent),
                center = Offset(w * 0.9f, h * 0.05f),
                radius = w * 0.55f
            ),
            radius = w * 0.55f,
            center = Offset(w * 0.9f, h * 0.05f)
        )
    }
}
