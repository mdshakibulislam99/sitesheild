package com.siteshield.blocker.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.siteshield.blocker.data.BlockedKeywordEntity
import com.siteshield.blocker.data.BlockedSiteEntity
import com.siteshield.blocker.data.PackState

private val AdultRose = Color(0xFFE8174B)
private val AdultPink = Color(0xFFFFE4EC)
private val AdultBorder = Color(0xFFE7E7F0)
private val AdultInk = Color(0xFF151827)
private val AdultMuted = Color(0xFF687084)
private val AdultSurface = Color(0xFFFFFCFE)

@Composable
internal fun AdultPackDialog(
    domains: List<String>,
    keywords: List<String>,
    sitesByDomain: Map<String, BlockedSiteEntity>,
    filtersByName: Map<String, BlockedKeywordEntity>,
    state: PackState,
    nowMs: Long,
    forceModeActive: Boolean,
    aiCategoryEnabled: Boolean,
    accessibilityGuardActive: Boolean,
    forceRemainingText: String,
    onDismiss: () -> Unit,
    onHardBlock: () -> Unit,
    onTogglePack: (Boolean) -> Unit,
    onToggleAiCategory: (Boolean) -> Unit,
    onToggleDomain: (String) -> Unit,
    onAddDomain: (String) -> Unit
) {
    var search by rememberSaveable { mutableStateOf("") }
    var domainInput by rememberSaveable { mutableStateOf("") }
    val filteredDomains = remember(domains, search) {
        domains.filter { search.isBlank() || it.contains(search.trim(), ignoreCase = true) }
    }
    val hasEnabledRules = !state.isOff
    val offLabel = when {
        !state.canTurnOff && forceModeActive -> "Hard Mode"
        !state.canTurnOff -> "Locked"
        state.lockedCount > 0 -> "Turn off unlocked"
        else -> "Turn Off"
    }
    val status = when {
        state.hardUntil > 0 -> "Hard"
        state.enabledDomains == domains.size -> "Active"
        state.enabledDomains > 0 -> "Partial"
        aiCategoryEnabled -> "AI on"
        else -> "Off"
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .widthIn(max = 440.dp)
                .fillMaxHeight(0.9f)
                .heightIn(min = 440.dp, max = 780.dp),
            shape = RoundedCornerShape(30.dp),
            color = AdultSurface,
            shadowElevation = 20.dp
        ) {
            Box {
                AdultPackBackdrop(Modifier.fillMaxSize())
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp, vertical = 16.dp)
                ) {
                    AdultPackHeader(
                        forceModeActive = forceModeActive,
                        forceRemainingText = forceRemainingText,
                        onDismiss = onDismiss
                    )

                    Spacer(Modifier.height(16.dp))
                    AdultPackStatus(state, domains.size, status, aiCategoryEnabled)
                    Spacer(Modifier.height(10.dp))
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(17.dp),
                        color = if (aiCategoryEnabled) AdultPink.copy(alpha = 0.6f) else Color.White.copy(alpha = 0.78f),
                        border = BorderStroke(1.dp, AdultBorder)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 13.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                LucideIcons.Shield,
                                contentDescription = null,
                                tint = AdultRose,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    "Block unlisted Adult pages with AI",
                                    color = AdultInk,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    if (!accessibilityGuardActive) {
                                        "Enable Browser Guard in Accessibility settings for this to work."
                                    } else {
                                        "On-device English page analysis; uncertain pages stay open."
                                    },
                                    color = AdultMuted,
                                    fontSize = 10.sp,
                                    lineHeight = 14.sp
                                )
                            }
                            Switch(
                                checked = aiCategoryEnabled,
                                onCheckedChange = onToggleAiCategory
                            )
                        }
                    }
                    Spacer(Modifier.height(14.dp))
                    AdultDomainSearch(search, onSearchChange = { search = it })
                    Spacer(Modifier.height(12.dp))

                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                        contentPadding = PaddingValues(bottom = 8.dp)
                    ) {
                        if (filteredDomains.isEmpty()) {
                            item {
                                Text(
                                    "No domains match \"$search\"",
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(18.dp),
                                    color = AdultMuted,
                                    fontSize = 13.sp
                                )
                            }
                        } else {
                            items(filteredDomains, key = { it.lowercase() }) { domain ->
                                AdultDomainRow(
                                    domain = domain,
                                    site = sitesByDomain[domain.lowercase()],
                                    nowMs = nowMs,
                                    forceModeActive = forceModeActive,
                                    onClick = { onToggleDomain(domain) }
                                )
                            }
                        }

                        if (keywords.isNotEmpty()) {
                            item {
                                Column(
                                    modifier = Modifier.padding(top = 8.dp, bottom = 4.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        "URL FILTERS",
                                        color = AdultMuted,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        letterSpacing = 1.sp
                                    )
                                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        items(keywords, key = { it.lowercase() }) { keyword ->
                                            val active = filtersByName[keyword.lowercase()]?.enabled == true
                                            Surface(
                                                shape = CircleShape,
                                                color = if (active) AdultPink else Color.White.copy(alpha = 0.78f),
                                                border = BorderStroke(1.dp, AdultBorder)
                                            ) {
                                                Text(
                                                    "$keyword · ${if (active) "On" else "Off"}",
                                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                                    fontSize = 11.sp,
                                                    color = if (active) AdultRose else AdultMuted
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        item {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 6.dp, bottom = 4.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(13.dp),
                                    color = Color.White.copy(alpha = 0.84f),
                                    border = BorderStroke(1.dp, AdultBorder)
                                ) {
                                    BasicTextField(
                                        value = domainInput,
                                        onValueChange = { domainInput = it },
                                        singleLine = true,
                                        textStyle = MaterialTheme.typography.bodyMedium.copy(color = AdultInk),
                                        decorationBox = { innerTextField ->
                                            Box(Modifier.padding(horizontal = 12.dp, vertical = 12.dp)) {
                                                if (domainInput.isEmpty()) {
                                                    Text("Add a website", color = AdultMuted, fontSize = 12.sp)
                                                }
                                                innerTextField()
                                            }
                                        }
                                    )
                                }
                                Button(
                                    enabled = domainInput.trim().contains('.'),
                                    onClick = {
                                        onAddDomain(domainInput)
                                        domainInput = ""
                                    },
                                    shape = RoundedCornerShape(13.dp),
                                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp)
                                ) {
                                    Text("Add")
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(10.dp))
                    AdultPackActions(
                        hasEnabledRules = hasEnabledRules,
                        state = state,
                        offLabel = offLabel,
                        onDismiss = onDismiss,
                        onHardBlock = onHardBlock,
                        onTogglePack = onTogglePack
                    )
                }
            }
        }
    }
}

@Composable
private fun AdultPackHeader(
    forceModeActive: Boolean,
    forceRemainingText: String,
    onDismiss: () -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier.size(62.dp),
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
                drawPath(
                    shield,
                    Brush.verticalGradient(listOf(Color(0xFFFF526D), AdultRose))
                )
            }
            Icon(
                LucideIcons.Lock,
                contentDescription = null,
                modifier = Modifier.size(25.dp),
                tint = Color.White
            )
        }
        Spacer(Modifier.width(14.dp))
        Box(
            Modifier
                .width(1.dp)
                .height(58.dp)
                .background(AdultBorder)
        )
        Spacer(Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(
                "Adult Content",
                color = AdultInk,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Independent · Social media and everyday browsing stay open",
                color = AdultMuted,
                fontSize = 12.sp,
                lineHeight = 17.sp
            )
            if (forceModeActive) {
                Text(
                    "Hard Mode · $forceRemainingText",
                    color = AdultRose,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
        IconButton(
            onClick = onDismiss,
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.78f))
        ) {
            Icon(LucideIcons.X, contentDescription = "Close", tint = AdultMuted)
        }
    }
}

@Composable
private fun AdultPackStatus(state: PackState, domainCount: Int, status: String, aiCategoryEnabled: Boolean) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(21.dp),
        color = Color.White.copy(alpha = 0.76f),
        border = BorderStroke(1.dp, AdultBorder)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(13.dp),
                color = AdultPink,
                modifier = Modifier.size(38.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(LucideIcons.Shield, contentDescription = null, tint = AdultRose, modifier = Modifier.size(22.dp))
                }
            }
            Spacer(Modifier.width(12.dp))
            Box(
                Modifier
                    .width(1.dp)
                    .height(34.dp)
                    .background(AdultBorder)
            )
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("Blocked Domains", color = AdultMuted, fontSize = 12.sp)
                Text(
                    "${state.enabledDomains} / $domainCount",
                    color = AdultRose,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            val active = state.enabledDomains > 0 || aiCategoryEnabled
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Box(
                    Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(if (active) Color(0xFF119C5A) else AdultMuted.copy(alpha = 0.55f))
                )
                Text(
                    status,
                    color = if (active) Color(0xFF119C5A) else AdultMuted,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
private fun AdultDomainSearch(value: String, onSearchChange: (String) -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(17.dp),
        color = Color(0xFFF2F1F7),
        border = BorderStroke(1.dp, AdultBorder)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(LucideIcons.Search, contentDescription = null, tint = AdultMuted, modifier = Modifier.size(21.dp))
            Spacer(Modifier.width(12.dp))
            BasicTextField(
                value = value,
                onValueChange = onSearchChange,
                singleLine = true,
                textStyle = MaterialTheme.typography.bodyMedium.copy(color = AdultInk),
                decorationBox = { innerTextField ->
                    Box {
                        if (value.isEmpty()) {
                            Text("Search domains...", color = AdultMuted, fontSize = 14.sp)
                        }
                        innerTextField()
                    }
                },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun AdultDomainRow(
    domain: String,
    site: BlockedSiteEntity?,
    nowMs: Long,
    forceModeActive: Boolean,
    onClick: () -> Unit
) {
    val hardLocked = site != null && site.hardBlockUntilMs > nowMs
    val isBlocked = site?.enabled == true || hardLocked
    val lockedByForce = forceModeActive && site?.forceLocked == true && isBlocked
    val locked = hardLocked || lockedByForce
    val stateText = when {
        hardLocked -> "Hard"
        lockedByForce -> "Locked"
        isBlocked -> "Blocked"
        else -> "Off"
    }
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clickable(enabled = !locked, onClick = onClick),
        shape = RoundedCornerShape(17.dp),
        color = Color.White.copy(alpha = 0.82f),
        border = BorderStroke(1.dp, AdultBorder)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 13.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(LucideIcons.Globe, contentDescription = null, tint = AdultRose, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(12.dp))
            Text(
                domain,
                modifier = Modifier.weight(1f),
                color = AdultInk,
                fontSize = 13.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Surface(
                shape = CircleShape,
                color = if (isBlocked) AdultPink else Color(0xFFF0EFF5)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    if (locked) {
                        Icon(LucideIcons.Lock, contentDescription = null, tint = AdultRose, modifier = Modifier.size(13.dp))
                    }
                    Text(
                        stateText,
                        color = if (isBlocked) AdultRose else AdultMuted,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@Composable
private fun AdultPackActions(
    hasEnabledRules: Boolean,
    state: PackState,
    offLabel: String,
    onDismiss: () -> Unit,
    onHardBlock: () -> Unit,
    onTogglePack: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(9.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = onDismiss,
            modifier = Modifier.weight(1f).height(52.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFECEBF2),
                contentColor = AdultInk
            ),
            contentPadding = PaddingValues(horizontal = 5.dp)
        ) {
            Text("Close", fontWeight = FontWeight.SemiBold, fontSize = 13.sp, maxLines = 1)
        }
        OutlinedButton(
            onClick = onHardBlock,
            enabled = state.hardUntil == 0L,
            modifier = Modifier.weight(0.92f).height(52.dp),
            shape = RoundedCornerShape(18.dp),
            border = BorderStroke(1.5.dp, AdultRose.copy(alpha = 0.55f)),
            contentPadding = PaddingValues(horizontal = 5.dp)
        ) {
            Icon(LucideIcons.Lock, contentDescription = null, tint = AdultRose, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(5.dp))
            Text("Hard", color = AdultRose, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, maxLines = 1)
        }
        Button(
            onClick = { onTogglePack(!hasEnabledRules) },
            enabled = !hasEnabledRules || state.canTurnOff,
            modifier = Modifier.weight(1.2f).height(52.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (hasEnabledRules) AdultRose else Color(0xFF087A67),
                contentColor = Color.White,
                disabledContainerColor = AdultRose.copy(alpha = 0.55f),
                disabledContentColor = Color.White
            ),
            contentPadding = PaddingValues(horizontal = 5.dp)
        ) {
            Text(
                if (hasEnabledRules) offLabel else "Block All",
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun AdultPackBackdrop(modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        drawCircle(
            brush = Brush.radialGradient(
                listOf(Color(0x40FFB9CE), Color(0x00FFB9CE)),
                center = Offset(w * 0.91f, h * 0.04f),
                radius = w * 0.52f
            ),
            radius = w * 0.52f,
            center = Offset(w * 0.91f, h * 0.04f)
        )
        fun wave(start: Float, peak: Float, tint: Color) {
            val path = Path().apply {
                moveTo(0f, h * start)
                cubicTo(w * 0.24f, h * (start - 0.035f), w * 0.43f, h * (peak + 0.03f), w * 0.64f, h * peak)
                cubicTo(w * 0.8f, h * (peak - 0.025f), w * 0.88f, h * (start - 0.08f), w, h * (start - 0.12f))
                lineTo(w, h)
                lineTo(0f, h)
                close()
            }
            drawPath(
                path,
                Brush.horizontalGradient(
                    listOf(tint.copy(alpha = 0.02f), tint.copy(alpha = 0.32f))
                )
            )
        }
        wave(0.97f, 0.92f, Color(0xFFFF8DA9))
        wave(0.99f, 0.95f, Color(0xFFFF5A82))
    }
}
