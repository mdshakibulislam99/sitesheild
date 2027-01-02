package com.siteshield.blocker.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.siteshield.blocker.accessibility.PageClassifier
import com.siteshield.blocker.data.EnginePrefs

@Composable
internal fun PageDetectionSettings(protectChange: (() -> Unit) -> Unit) {
    val context = LocalContext.current
    var selected by remember { mutableStateOf(EnginePrefs.pageCategories(context)) }
    var editing by remember { mutableStateOf(false) }
    ListItem(
        headlineContent = { Text("Offline page detection") },
        supportingContent = { Text(if (selected.isEmpty()) "Off · Check unlisted sites" else selected.joinToString()) },
        trailingContent = { Text("Edit", color = MaterialTheme.colorScheme.primary) },
        modifier = Modifier.clickable { editing = true }
    )
    if (!editing) return
    var draft by remember { mutableStateOf(selected) }
    AlertDialog(
        onDismissRequest = { editing = false },
        title = { Text("Offline page detection") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                Text("On unlisted sites, an offline AI model uses visible English titles, labels and buttons provided by Accessibility. Page text stays in memory on this device. Blocked domains appear in history.")
                Spacer(Modifier.height(12.dp))
                Text("Choose what to block. The model needs several matching signals. Uncertain pages stay open. Domain and URL keyword rules apply first, even for single words.")
                PageClassifier.categories.forEach { category ->
                    Row(Modifier.fillMaxWidth().heightIn(min = 48.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(category, Modifier.weight(1f))
                        Switch(category in draft, { draft = if (it) draft + category else draft - category })
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val updated = draft
                val save = {
                    EnginePrefs.setPageCategories(context, updated)
                    selected = updated
                    editing = false
                }
                if (updated.containsAll(selected)) save() else protectChange(save)
            }) { Text("Save") }
        },
        dismissButton = { TextButton(onClick = { editing = false }) { Text("Cancel") } }
    )
}
