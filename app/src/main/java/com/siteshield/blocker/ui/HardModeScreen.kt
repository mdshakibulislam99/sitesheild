package com.siteshield.blocker.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.siteshield.blocker.data.BlockedAppEntity
import com.siteshield.blocker.data.BlockedKeywordEntity
import com.siteshield.blocker.data.BlockedSiteEntity

@Composable
internal fun HardModeScreen(
    timedLocks: List<ActiveLock>,
    forceModeActive: Boolean,
    forceRemainingText: State<String>,
    sites: List<BlockedSiteEntity>,
    apps: List<BlockedAppEntity>,
    keywords: List<BlockedKeywordEntity>,
    onBack: () -> Unit
) {
    val now by expiryClock(timedLocks)
    val active = timedLocks.activeAt(now)
    val colors = MaterialTheme.colorScheme
    // Older installations can still have a running global timer.
    val globalRules = remember(forceModeActive, sites, apps, keywords) {
        buildList {
            if (forceModeActive) {
                sites.filter { it.enabled && it.forceLocked }.forEach { add(it.domain) }
                apps.filter { it.enabled && it.forceLocked }.forEach { add(it.name) }
                keywords.filter { it.enabled && it.forceLocked }.forEach { add(it.keyword) }
            }
        }
    }
    Column(Modifier.fillMaxSize()) {
        Row(Modifier.heightIn(min = 64.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(LucideIcons.ArrowLeft, "Back") }
            Text("Hard Mode", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }
        if (active.isEmpty() && !forceModeActive) {
            Column(
                Modifier.fillMaxWidth().padding(vertical = 48.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(LucideIcons.Lock, null, Modifier.size(32.dp), tint = colors.onSurfaceVariant)
                Text("No active hard blocks", style = MaterialTheme.typography.titleMedium)
                Text("Hard blocks from your Blocklist appear here automatically.",
                    style = MaterialTheme.typography.bodyMedium, color = colors.onSurfaceVariant,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                if (forceModeActive) {
                    item { LockRow("All protected rules", "Global timer", forceRemainingText.value) }
                    items(globalRules) { Text(it, Modifier.padding(horizontal = 16.dp)) }
                }
                items(active) { lock ->
                    val tick by clockUntil(lock.untilMs)
                    LockRow(lock.label, lock.kind, focusCountdown(lock.untilMs - tick))
                }
            }
        }
    }
}

@Composable
private fun LockRow(label: String, kind: String, remaining: String) {
    Surface(shape = MaterialTheme.shapes.large) {
        Row(
            Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(label, style = MaterialTheme.typography.titleMedium)
                Text(kind, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Text(remaining, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
        }
    }
}
