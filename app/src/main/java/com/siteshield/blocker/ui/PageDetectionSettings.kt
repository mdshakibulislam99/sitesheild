package com.siteshield.blocker.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.siteshield.blocker.accessibility.PageClassifier

@Composable
internal fun PageDetectionSettings(
    selected: Set<String>,
    onSave: (Set<String>) -> Unit,
    protectChange: (() -> Unit) -> Unit,
    locked: Set<String>
) {
    var editing by remember { mutableStateOf(false) }
    var draft by remember(selected) { mutableStateOf(selected) }
    ListItem(
        headlineContent = { Text("Offline AI blocking") },
        supportingContent = {
            Text(if (selected.isEmpty()) "Off · Unlisted pages are not category-checked" else selected.joinToString())
        },
        trailingContent = { Text("Edit", color = MaterialTheme.colorScheme.primary) },
        modifier = Modifier.clickable {
            draft = selected
            editing = true
        }
    )
    if (!editing) return
    AlertDialog(
        onDismissRequest = { editing = false },
        title = { Text("Offline AI blocking") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                Text("On unlisted sites, an offline AI model uses visible English titles, labels and buttons provided by Accessibility. Page text stays in memory on this device. Blocked domains appear in history.")
                Spacer(Modifier.height(12.dp))
                Text("Choose what to block. The model needs several matching signals. Uncertain pages stay open. Domain and URL keyword rules apply first, even for single words.")
                PageClassifier.categories.forEach { category ->
                    Row(Modifier.fillMaxWidth().heightIn(min = 48.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(category, Modifier.weight(1f))
                        Switch(category in draft, { draft = if (it) draft + category else draft - category }, enabled = category !in locked)
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val updated = draft
                val save = {
                    onSave(updated)
                    editing = false
                }
                if (updated.containsAll(selected)) save() else protectChange(save)
            }) { Text("Save") }
        },
        dismissButton = { TextButton(onClick = { editing = false }) { Text("Cancel") } }
    )
}
