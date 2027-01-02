package com.siteshield.blocker.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.PowerSettingsNew
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.siteshield.blocker.data.*
import com.siteshield.blocker.usage.InstalledAppInfo

// Match package IDs, never labels or loose substrings. Multi-purpose apps belong
// only to their main category. Shorts and Reels must not select YouTube or Instagram.
internal val categoryPackages = mapOf(
    "Social" to setOf("com.instagram.android", "com.instagram.lite", "com.facebook.katana",
        "com.facebook.lite", "com.twitter.android", "com.snapchat.android", "com.reddit.frontpage",
        "com.pinterest", "com.instagram.barcelona", "xyz.blueskyweb.app", "com.tumblr", "com.linkedin.android"),
    "Short Video" to setOf("com.zhiliaoapp.musically", "com.ss.android.ugc.trill", "com.zhiliaoapp.musically.go",
        "com.kwai.video", "video.like", "in.mohalla.video", "com.ss.android.ugc.aweme"),
    "Video" to setOf("com.google.android.youtube", "com.netflix.mediaclient", "com.amazon.avod.thirdpartyclient",
        "com.hulu.plus", "com.disney.disneyplus", "com.crunchyroll.crunchyroid", "com.wbd.stream"),
    "Gaming" to setOf("tv.twitch.android.app", "com.roblox.client", "com.valvesoftware.android.steam.community",
        "com.chess", "com.epicgames.portal", "com.mojang.minecraftpe"),
    "Shopping" to setOf("com.amazon.mshop.android.shopping", "com.ebay.mobile", "com.einnovation.temu",
        "com.alibaba.aliexpresshd", "com.etsy.android", "com.walmart.android", "com.flipkart.android",
        "com.zzkko", "com.target.ui"),
    "Gambling" to setOf("com.draftkings.sportsbook", "com.fanduel.sportsbook", "com.bet365.sports")
)

internal fun categoryLocked(
    group: String, sites: List<BlockedSiteEntity>, apps: List<BlockedAppEntity>,
    keywords: List<BlockedKeywordEntity>, now: Long, force: Boolean
): Boolean {
    fun locked(owner: String?, until: Long, flag: Boolean) =
        owner == group && (until > now || (force && flag))
    return sites.any { locked(it.packOwner, it.hardBlockUntilMs, it.forceLocked) } ||
        apps.any { locked(it.packOwner, it.hardBlockUntilMs, it.forceLocked) } ||
        keywords.any { locked(it.packOwner, it.hardBlockUntilMs, it.forceLocked) }
}

private enum class CategoryInfoTopic {
    Overview, Keywords, SmartProtection
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun CategoryEditor(
    pack: BuiltInCategoryPack,
    original: CategorySelection,
    installed: List<InstalledAppInfo>?,
    sites: List<BlockedSiteEntity>,
    apps: List<BlockedAppEntity>,
    filters: List<BlockedKeywordEntity>,
    locked: Boolean,
    browserReady: Boolean,
    overlayGranted: Boolean,
    usageReady: Boolean,
    busy: Boolean,
    back: () -> Unit,
    onEnableBrowserGuard: () -> Unit,
    onEnableOverlay: () -> Unit,
    onEnableUsageAccess: () -> Unit,
    save: (CategorySelection) -> Unit,
    hard: (CategorySelection) -> Unit
) {
    val group = pack.category
    var extra by rememberSaveable(group) { mutableStateOf(emptyList<String>()) }
    var adding by rememberSaveable { mutableStateOf(false) }
    val domains = (pack.domains + extra + sites.filter { it.category == group }.map { it.domain } + original.domains).distinct()
    val reservedSites = sites.filter { it.enabled && it.packOwner != group }.map { it.domain }.toSet()
    val reservedApps = apps.filter { it.enabled && it.packOwner != group }.map { it.packageName }.toSet()
    val reservedWords = filters.filter { it.enabled && it.packOwner != group }.map { it.keyword }.toSet()
    val available = domains.toSet() - reservedSites
    val matching = installed.orEmpty().filter {
        it.packageName.lowercase() in categoryPackages[group].orEmpty() ||
            apps.any { rule -> rule.packageName.equals(it.packageName, ignoreCase = true) && rule.category == group }
    }.associate { it.packageName.lowercase() to it.name } + original.apps
    val suggested = matching.filterKeys { it !in reservedApps }

    var draft by remember(group, original) { mutableStateOf(original) }
    var web by rememberSaveable(group) { mutableStateOf(original.web) }
    var mobile by rememberSaveable(group) { mutableStateOf(original.apps.isNotEmpty()) }
    var showPicker by rememberSaveable(group) { mutableStateOf(false) }
    var confirmDiscard by remember { mutableStateOf(false) }
    var infoTopic by remember { mutableStateOf<CategoryInfoTopic?>(null) }

    val enabled = !locked && !busy
    val selection = draft.copy(
        domains = if (web) draft.domains else emptySet(),
        keywords = if (web) draft.keywords else emptySet(),
        apps = if (mobile) draft.apps else emptyMap(),
        ai = web && draft.ai
    )
    val complete = selection.matchesScope(web, mobile)
    val hasUnsavedChanges = selection != original
    val colors = MaterialTheme.colorScheme
    val attemptClose = {
        if (!busy) {
            if (hasUnsavedChanges) confirmDiscard = true else back()
        }
    }

    val reservedPackKeywords = remember(pack.keywords, reservedWords) {
        pack.keywords.filter { it in reservedWords }
    }
    val separateCustomKeywords = remember(filters, group, pack.keywords) {
        filters.filter { it.enabled && it.packOwner != group && it.keyword !in pack.keywords }
            .map { it.keyword }
    }

    Dialog(onDismissRequest = attemptClose, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(colors.background)
                .safeDrawingPadding()
                .imePadding()
        ) {
            // Top bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = attemptClose) {
                    Icon(LucideIcons.ArrowLeft, contentDescription = "Back")
                }
                Text(
                    text = pack.name,
                    modifier = Modifier.weight(1f).padding(horizontal = 4.dp),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = colors.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                IconButton(onClick = { infoTopic = CategoryInfoTopic.Overview }) {
                    Icon(LucideIcons.Info, contentDescription = "Category details", tint = colors.onSurfaceVariant)
                }
            }
            HorizontalDivider(color = colors.outlineVariant)

            // Scrollable body
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Protection permission warnings with direct Enable buttons
                AnimatedVisibility(visible = (web || !mobile) && !browserReady) {
                    PermissionWarningBanner(
                        title = "Browser Guard is off",
                        detail = "Enable Accessibility protection to block websites and AI pages.",
                        onEnable = onEnableBrowserGuard
                    )
                }
                AnimatedVisibility(visible = mobile && !usageReady) {
                    PermissionWarningBanner(
                        title = "App monitoring is off",
                        detail = "Enable Usage access to detect and block apps.",
                        onEnable = onEnableUsageAccess
                    )
                }
                AnimatedVisibility(visible = mobile && usageReady && !overlayGranted) {
                    PermissionWarningBanner(
                        title = "Display over apps is off",
                        detail = "Enable overlay permission to block opened apps.",
                        onEnable = onEnableOverlay
                    )
                }

                // 1. Blocking scope
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SectionLabel("1. Blocking scope")
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = colors.surfaceVariant,
                        border = BorderStroke(1.dp, colors.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(4.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            listOf("Websites", "Apps", "Both").forEachIndexed { i, title ->
                                val selected = web == (i != 1) && mobile == (i != 0)
                                Surface(
                                    onClick = {
                                        web = i != 1
                                        mobile = i != 0
                                        if (web && draft.domains.isEmpty()) draft = draft.copy(domains = available)
                                        if (mobile && draft.apps.isEmpty()) draft = draft.copy(apps = suggested)
                                    },
                                    enabled = enabled && installed != null,
                                    modifier = Modifier.weight(1f),
                                    color = if (selected) colors.primaryContainer else colors.surface,
                                    contentColor = if (selected) colors.onPrimaryContainer else colors.onSurfaceVariant,
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Box(
                                        modifier = Modifier.heightIn(min = 46.dp).padding(horizontal = 6.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = title,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                    }
                    Text(
                        text = when {
                            locked -> "Locked until protection ends"
                            selection.empty -> "Off · Select rules below"
                            else -> selection.statusBadge(available.size)
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = if (locked) colors.error else colors.onSurfaceVariant
                    )
                }

                // 2. Manage rules
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionLabel("2. Manage rules")

                    if (web || !mobile) {
                        ChoiceList(
                            title = "Websites",
                            options = domains.associateWith { it },
                            selected = draft.domains,
                            reserved = reservedSites,
                            enabled = enabled,
                            searchPlaceholder = "Search websites",
                            extraActionLabel = "Add website",
                            onExtraAction = { adding = true },
                            update = {
                                web = true
                                draft = draft.copy(domains = it)
                            }
                        )
                    }

                    if (mobile) {
                        val options = matching + draft.apps
                        if (installed == null) {
                            LinearProgressIndicator(Modifier.fillMaxWidth())
                        } else {
                            ChoiceList(
                                title = "Apps",
                                options = options,
                                selected = draft.apps.keys,
                                reserved = reservedApps,
                                enabled = enabled,
                                apps = true,
                                searchPlaceholder = "Search apps",
                                emptyOptionsMessage = "No matching apps found. Choose installed apps to include.",
                                extraActionLabel = "Choose apps",
                                onExtraAction = { showPicker = true },
                                update = { chosen ->
                                    draft = draft.copy(apps = options.filterKeys { it in chosen })
                                }
                            )
                        }
                    }

                    if ((web || !mobile) && pack.keywords.isNotEmpty()) {
                        ChoiceList(
                            title = "Keywords",
                            options = pack.keywords.associateWith { it },
                            selected = draft.keywords,
                            reserved = reservedWords,
                            enabled = enabled,
                            onInfoClick = { infoTopic = CategoryInfoTopic.Keywords },
                            separateNotice = buildKeywordNotice(reservedPackKeywords, separateCustomKeywords),
                            update = {
                                web = true
                                draft = draft.copy(keywords = it)
                            }
                        )
                    }
                }

                // 3. Smart protection
                if (web || !mobile) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        SectionLabel("3. Smart protection")
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = colors.surface,
                            border = BorderStroke(1.dp, colors.outlineVariant)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(Modifier.weight(1f).padding(end = 8.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = "Optional offline AI",
                                            fontWeight = FontWeight.SemiBold,
                                            color = colors.onSurface,
                                            modifier = Modifier.weight(1f, fill = false)
                                        )
                                        IconButton(
                                            onClick = { infoTopic = CategoryInfoTopic.SmartProtection },
                                            modifier = Modifier.size(32.dp)
                                        ) {
                                            Icon(
                                                LucideIcons.Info,
                                                contentDescription = "About offline AI",
                                                modifier = Modifier.size(16.dp),
                                                tint = colors.onSurfaceVariant
                                            )
                                        }
                                    }
                                    Text(
                                        text = "Blocks unlisted ${pack.category.lowercase()} pages on-device.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = colors.onSurfaceVariant
                                    )
                                }
                                Switch(
                                    checked = draft.ai,
                                    onCheckedChange = { web = true; draft = draft.copy(ai = it) },
                                    enabled = enabled
                                )
                            }
                        }
                    }
                }

                // 4. Actions
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SectionLabel("4. Actions")
                    if (mobile && selection.apps.isEmpty()) {
                        Text(
                            "Choose at least one app or switch to Websites.",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.error
                        )
                    }
                    if (web && !selection.web) {
                        Text(
                            "Choose websites, keywords or AI, or switch to Apps.",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.error
                        )
                    }
                    if (selection.reduces(original)) {
                        Text(
                            "Save exclusions before starting a Hard Block.",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.onSurfaceVariant
                        )
                    }
                    CategoryActions(
                        canTurnOff = enabled && !original.empty,
                        canLock = enabled && complete && !selection.reduces(original) &&
                            (selection.domains.isNotEmpty() || selection.apps.isNotEmpty()),
                        turnOff = { save(CategorySelection(group)) },
                        lock = { hard(selection) }
                    )
                }

                Spacer(Modifier.height(8.dp))
            }

            // Sticky Save changes footer
            Surface(
                color = colors.surface,
                tonalElevation = 3.dp,
                shadowElevation = 8.dp
            ) {
                Column {
                    HorizontalDivider(color = colors.outlineVariant)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                    ) {
                        Button(
                            onClick = { save(selection) },
                            enabled = enabled && complete && hasUnsavedChanges,
                            modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            AnimatedContent(targetState = busy, label = "save_state") { isSaving ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    if (isSaving) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(18.dp),
                                            strokeWidth = 2.dp,
                                            color = colors.onPrimary
                                        )
                                        Text("Saving…", fontWeight = FontWeight.SemiBold)
                                    } else {
                                        Text(
                                            if (hasUnsavedChanges) "Save changes" else "Saved",
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Unsaved changes confirmation dialog
    if (confirmDiscard) {
        AlertDialog(
            onDismissRequest = { confirmDiscard = false },
            title = { Text("Discard unsaved changes?") },
            text = { Text("You have unsaved changes to ${pack.name}.") },
            dismissButton = {
                TextButton(onClick = { confirmDiscard = false }) {
                    Text("Keep editing")
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    confirmDiscard = false
                    back()
                }) {
                    Text("Discard", color = colors.error)
                }
            }
        )
    }

    // ⓘ Info dialogs
    infoTopic?.let { topic ->
        val (title, body) = when (topic) {
            CategoryInfoTopic.Overview -> pack.name to buildString {
                append(pack.description)
                append("\n\n")
                append(pack.scopeNote)
                append("\n\nSeparate rules: Websites, apps, and keywords added outside this category stay active even if you turn ${pack.name} off.")
            }
            CategoryInfoTopic.Keywords -> "URL keywords" to buildString {
                append("A single keyword blocks any URL containing it across all websites.\n\n")
                append("Only keywords owned by ${pack.name} turn off with this category.")
                if (reservedPackKeywords.isNotEmpty()) {
                    append("\n\nActive separately (stay on): ${reservedPackKeywords.joinToString(", ")}")
                }
                if (separateCustomKeywords.isNotEmpty()) {
                    val preview = separateCustomKeywords.take(8).joinToString(", ")
                    val more = if (separateCustomKeywords.size > 8) " (+${separateCustomKeywords.size - 8} more)" else ""
                    append("\n\nCustom keywords in Keywords tab also stay active: $preview$more")
                }
            }
            CategoryInfoTopic.SmartProtection -> "Optional offline AI" to
                "Checks visible English titles, labels, and buttons on this device using an offline model. Page text stays in memory and never leaves your phone. Uncertain pages stay open."
        }
        AlertDialog(
            onDismissRequest = { infoTopic = null },
            title = { Text(title) },
            text = { Text(body) },
            confirmButton = {
                TextButton(onClick = { infoTopic = null }) { Text("Got it") }
            }
        )
    }

    if (adding) {
        var input by rememberSaveable { mutableStateOf("") }
        val host = input.trim().lowercase().removePrefix("https://").removePrefix("http://")
            .substringBefore('/').trimEnd('.')
        val valid = host.length <= 253 && '.' in host && host.split('.').all {
            it.matches(Regex("[a-z0-9]([a-z0-9-]{0,61}[a-z0-9])?"))
        }
        AlertDialog(
            onDismissRequest = { adding = false },
            title = { Text("Add a website") },
            text = {
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    label = { Text("example.com") },
                    singleLine = true,
                    supportingText = { if (host in reservedSites) Text("Already blocked separately") }
                )
            },
            dismissButton = { TextButton(onClick = { adding = false }) { Text("Cancel") } },
            confirmButton = {
                TextButton(enabled = valid && host !in reservedSites && enabled, onClick = {
                    extra = extra + host
                    draft = draft.copy(domains = draft.domains + host)
                    web = true
                    adding = false
                }) { Text("Include") }
            }
        )
    }

    if (showPicker) {
        var query by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showPicker = false },
            title = { Text("Choose apps") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = query,
                        onValueChange = { query = it },
                        singleLine = true,
                        label = { Text("Search apps") },
                        trailingIcon = {
                            if (query.isNotEmpty()) {
                                IconButton(onClick = { query = "" }) {
                                    Icon(LucideIcons.X, "Clear search", Modifier.size(18.dp))
                                }
                            }
                        }
                    )
                    LazyColumn(Modifier.weight(1f, fill = false)) {
                        val results = installed.orEmpty().filter {
                            it.packageName !in com.siteshield.blocker.accessibility.systemManagementPackages &&
                                it.name.contains(query, true)
                        }
                        items(results.size) { index ->
                            val app = results[index]
                            val pkg = app.packageName.lowercase()
                            Choice(app.name, pkg, pkg in draft.apps, pkg in reservedApps, enabled) {
                                draft = draft.copy(apps = if (pkg in draft.apps) draft.apps - pkg else draft.apps + (pkg to app.name))
                            }
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { showPicker = false }) { Text("Done") } }
        )
    }
}

private fun buildKeywordNotice(reservedInPack: List<String>, separateCustom: List<String>): String? {
    if (reservedInPack.isEmpty() && separateCustom.isEmpty()) return null
    val parts = mutableListOf<String>()
    if (reservedInPack.isNotEmpty()) {
        val shown = reservedInPack.take(4).joinToString(", ")
        val extra = if (reservedInPack.size > 4) " +${reservedInPack.size - 4} more" else ""
        parts += "Stays on if turned off: $shown$extra"
    }
    if (separateCustom.isNotEmpty()) {
        val shown = separateCustom.take(3).joinToString(", ")
        val extra = if (separateCustom.size > 3) " +${separateCustom.size - 3} more" else ""
        parts += "Custom keywords also active: $shown$extra"
    }
    return parts.joinToString("\n")
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.onSurface
    )
}

@Composable
internal fun PermissionWarningBanner(
    title: String,
    detail: String,
    onEnable: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = colors.errorContainer.copy(alpha = 0.72f),
        border = BorderStroke(1.dp, colors.error.copy(alpha = 0.4f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                LucideIcons.AlertTriangle,
                contentDescription = null,
                tint = colors.error,
                modifier = Modifier.size(20.dp)
            )
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.onErrorContainer
                )
                Text(
                    text = detail,
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.onErrorContainer.copy(alpha = 0.88f)
                )
            }
            Button(
                onClick = onEnable,
                shape = RoundedCornerShape(10.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.error,
                    contentColor = colors.onError
                ),
                modifier = Modifier.heightIn(min = 36.dp)
            ) {
                Text("Enable", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ChoiceList(
    title: String,
    options: Map<String, String>,
    selected: Set<String>,
    reserved: Set<String>,
    enabled: Boolean,
    apps: Boolean = false,
    searchPlaceholder: String? = null,
    emptyOptionsMessage: String? = null,
    extraActionLabel: String? = null,
    onExtraAction: (() -> Unit)? = null,
    onInfoClick: (() -> Unit)? = null,
    separateNotice: String? = null,
    update: (Set<String>) -> Unit
) {
    var expanded by rememberSaveable(title) { mutableStateOf(apps) }
    var search by rememberSaveable(title) { mutableStateOf("") }
    val colors = MaterialTheme.colorScheme
    val available = options.keys - reserved
    val separate = options.size - available.size
    val filteredOptions = remember(options, search) {
        if (search.isBlank()) options
        else options.filterValues { it.contains(search.trim(), ignoreCase = true) }
    }

    Surface(
        modifier = Modifier.animateContentSize(),
        shape = RoundedCornerShape(16.dp),
        color = colors.surface,
        border = BorderStroke(1.dp, colors.outlineVariant)
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded }
                    .padding(horizontal = 14.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = if (apps) LucideIcons.Smartphone else if (title == "Websites") LucideIcons.Globe else LucideIcons.Hash,
                    contentDescription = null,
                    tint = colors.primary,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = title,
                    modifier = Modifier.weight(1f),
                    fontWeight = FontWeight.SemiBold,
                    color = colors.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (onInfoClick != null) {
                    IconButton(onClick = onInfoClick, modifier = Modifier.size(30.dp)) {
                        Icon(
                            LucideIcons.Info,
                            contentDescription = "$title info",
                            modifier = Modifier.size(16.dp),
                            tint = colors.onSurfaceVariant
                        )
                    }
                }
                Text(
                    text = if (available.isEmpty()) "$separate separate" else "${selected.size}/${available.size}",
                    style = MaterialTheme.typography.labelLarge,
                    color = if (selected.isNotEmpty()) colors.primary else colors.onSurfaceVariant,
                    maxLines = 1
                )
                Icon(
                    imageVector = if (expanded) LucideIcons.ChevronUp else LucideIcons.ChevronDown,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = colors.onSurfaceVariant
                )
            }

            if (separateNotice != null) {
                Text(
                    text = separateNotice,
                    modifier = Modifier.padding(start = 14.dp, end = 14.dp, bottom = 10.dp),
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.onSurfaceVariant
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column {
                    HorizontalDivider(color = colors.outlineVariant)
                    if (searchPlaceholder != null && options.isNotEmpty()) {
                        BasicTextField(
                            value = search,
                            onValueChange = { search = it },
                            singleLine = true,
                            textStyle = MaterialTheme.typography.bodyMedium.copy(color = colors.onSurface),
                            cursorBrush = SolidColor(colors.primary),
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp),
                            decorationBox = { input ->
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = colors.surfaceVariant.copy(alpha = 0.6f),
                                    border = BorderStroke(1.dp, colors.outlineVariant)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth().heightIn(min = 40.dp).padding(start = 12.dp, end = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(LucideIcons.Search, null, Modifier.size(16.dp), tint = colors.onSurfaceVariant)
                                        Spacer(Modifier.width(8.dp))
                                        Box(Modifier.weight(1f)) {
                                            if (search.isEmpty()) {
                                                Text(searchPlaceholder, style = MaterialTheme.typography.bodySmall, color = colors.onSurfaceVariant)
                                            }
                                            input()
                                        }
                                        if (search.isNotEmpty()) {
                                            IconButton(onClick = { search = "" }, modifier = Modifier.size(34.dp)) {
                                                Icon(LucideIcons.X, "Clear search", Modifier.size(16.dp))
                                            }
                                        }
                                    }
                                }
                            }
                        )
                    }

                    FlowRow(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalArrangement = Arrangement.Center
                    ) {
                        if (available.isNotEmpty()) {
                            TextButton(enabled = enabled, onClick = {
                                update(if (selected == available) emptySet() else available)
                            }) {
                                Text(if (selected == available) "Clear selection" else "Select all")
                            }
                        }
                        if (extraActionLabel != null && onExtraAction != null) {
                            TextButton(enabled = enabled, onClick = onExtraAction) {
                                Text(extraActionLabel)
                            }
                        }
                    }

                    if (options.isEmpty() && emptyOptionsMessage != null) {
                        Text(
                            text = emptyOptionsMessage,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.onSurfaceVariant
                        )
                    } else if (filteredOptions.isEmpty()) {
                        Text(
                            text = "No matches for \"$search\"",
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.onSurfaceVariant
                        )
                    } else {
                        filteredOptions.forEach { (key, name) ->
                            key(key) {
                                Choice(name, if (apps) key else null, key in selected, key in reserved, enabled) {
                                    update(if (key in selected) selected - key else selected + key)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun Choice(name: String, pkg: String?, selected: Boolean, reserved: Boolean, enabled: Boolean, toggle: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = enabled && !reserved, onClick = toggle)
            .padding(horizontal = 14.dp, vertical = 4.dp)
            .heightIn(min = 48.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (pkg != null) RuleIcon(name, pkg)
        Text(
            text = name,
            modifier = Modifier.weight(1f).padding(horizontal = 8.dp),
            color = if (reserved) colors.onSurfaceVariant else colors.onSurface
        )
        if (reserved) {
            Surface(
                shape = CircleShape,
                color = colors.surfaceVariant
            ) {
                Text(
                    text = "Active separately",
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.onSurfaceVariant
                )
            }
        } else {
            Checkbox(selected, onCheckedChange = { toggle() }, enabled = enabled)
        }
    }
}

@Composable
private fun CategoryActions(
    canTurnOff: Boolean,
    canLock: Boolean,
    turnOff: () -> Unit,
    lock: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(14.dp)
    val padding = PaddingValues(horizontal = 12.dp, vertical = 12.dp)
    val offButton: @Composable (Modifier) -> Unit = { modifier ->
        OutlinedButton(
            onClick = turnOff,
            enabled = canTurnOff,
            modifier = modifier.heightIn(min = 50.dp),
            shape = shape,
            contentPadding = padding,
            border = BorderStroke(1.dp, if (canTurnOff) colors.error.copy(alpha = .45f) else colors.outlineVariant),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = colors.error.copy(alpha = .06f),
                contentColor = colors.error
            )
        ) {
            Icon(Icons.Outlined.PowerSettingsNew, null, Modifier.size(20.dp))
            Spacer(Modifier.width(8.dp))
            Text("Turn off", fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
    val lockButton: @Composable (Modifier) -> Unit = { modifier ->
        Button(
            onClick = lock,
            enabled = canLock,
            modifier = modifier.heightIn(min = 50.dp),
            shape = shape,
            contentPadding = padding,
            colors = ButtonDefaults.buttonColors(containerColor = colors.onSurface, contentColor = colors.surface)
        ) {
            Icon(LucideIcons.Lock, null, Modifier.size(19.dp))
            Spacer(Modifier.width(8.dp))
            Text("Hard Block", fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val density = LocalDensity.current
        val labelWidth = with(density) { (84.sp * density.fontScale).toDp() }
        if (maxWidth < (labelWidth + 52.dp) * 2 + 12.dp) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                offButton(Modifier.fillMaxWidth())
                lockButton(Modifier.fillMaxWidth())
            }
        } else {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                offButton(Modifier.weight(1f))
                lockButton(Modifier.weight(1f))
            }
        }
    }
}
