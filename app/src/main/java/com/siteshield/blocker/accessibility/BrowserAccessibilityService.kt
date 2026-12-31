package com.siteshield.blocker.accessibility

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.os.SystemClock
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import com.siteshield.blocker.data.AppDatabase
import com.siteshield.blocker.data.BlockedAppEntity
import com.siteshield.blocker.data.BlockerRepository
import com.siteshield.blocker.data.ForceModePrefs
import com.siteshield.blocker.ui.BlockedOverlayActivity
import com.siteshield.blocker.usage.UsageGuardService
import com.siteshield.blocker.usage.VpnCoexistenceHelper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

internal val systemManagementPackages = setOf(
        "com.android.settings",
        "com.google.android.packageinstaller",
        "com.android.packageinstaller",
        "com.miui.packageinstaller",
        "com.oplus.appdetail",
        "com.samsung.android.packageinstaller"
    )

class BrowserAccessibilityService : AccessibilityService() {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private lateinit var repository: BlockerRepository
    private lateinit var enabledApps: StateFlow<Map<String, BlockedAppEntity>>
    private var lastRedirectTimestamp = 0L
    private var checkJob: Job? = null
    private var lastPackage: String? = null
    private var lastUrl: String? = null
    private var lastCheckAt = 0L

    private val browserUrlBarIds = mapOf(
        "com.android.chrome" to listOf("com.android.chrome:id/url_bar"),
        "com.chrome.beta" to listOf("com.chrome.beta:id/url_bar"),
        "com.chrome.dev" to listOf("com.chrome.dev:id/url_bar"),
        "org.mozilla.firefox" to listOf(
            "org.mozilla.firefox:id/mozac_browser_toolbar_url_view",
            "org.mozilla.firefox:id/url_bar_title"
        ),
        "com.sec.android.app.sbrowser" to listOf(
            "com.sec.android.app.sbrowser:id/location_bar_edit_text"
        ),
        "com.brave.browser" to listOf("com.brave.browser:id/url_bar"),
        "com.microsoft.emmx" to listOf("com.microsoft.emmx:id/url_bar"),
        "com.opera.browser" to listOf("com.opera.browser:id/url_field"),
        "com.opera.mini.native" to listOf("com.opera.mini.native:id/url_field"),
        "com.duckduckgo.mobile.android" to listOf("com.duckduckgo.mobile.android:id/omnibarTextInput"),
        "com.vivaldi.browser" to listOf("com.vivaldi.browser:id/url_bar"),
        "com.kiwibrowser.browser" to listOf("com.kiwibrowser.browser:id/url_bar"),
        "com.android.browser" to listOf("com.android.browser:id/url", "com.android.browser:id/url_bar"),
        "com.mi.globalbrowser" to listOf("com.mi.globalbrowser:id/url", "com.mi.globalbrowser:id/url_bar"),
        "com.heytap.browser" to listOf("com.heytap.browser:id/url_bar", "com.heytap.browser:id/search_src_text"),
        "com.coloros.browser" to listOf("com.coloros.browser:id/url_bar"),
        "com.vivo.browser" to listOf("com.vivo.browser:id/url_bar"),
        "com.UCMobile.intl" to listOf("com.UCMobile.intl:id/url_bar")
    )

    override fun onServiceConnected() {
        super.onServiceConnected()
        if (::repository.isInitialized) return
        repository = BlockerRepository(AppDatabase.getInstance(applicationContext))
        enabledApps = repository.enabledApps(scope)
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        val pkg = event?.packageName?.toString() ?: return
        if (pkg != lastPackage) {
            checkJob?.cancel()
            lastPackage = pkg
            lastUrl = null
            lastCheckAt = 0L
        }
        if (pkg == packageName || !::enabledApps.isInitialized) return

        if (pkg in systemManagementPackages) {
            if (ForceModePrefs.isAnyLockActive(applicationContext)) {
                val root = rootInActiveWindow ?: return
                if (root.packageName?.toString() == pkg && isSiteShieldTamperScreen(root)) {
                    val now = SystemClock.elapsedRealtime()
                    if (now - lastRedirectTimestamp >= 1200L) {
                        lastRedirectTimestamp = now
                        performGlobalAction(GLOBAL_ACTION_HOME)
                        val blockIntent = Intent(applicationContext, BlockedOverlayActivity::class.java).apply {
                            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
                            putExtra(BlockedOverlayActivity.EXTRA_BLOCKED_HOST, "SiteShield Protection")
                            putExtra(BlockedOverlayActivity.EXTRA_MATCHED_RULE, "Force Mode")
                            putExtra(BlockedOverlayActivity.EXTRA_IS_FORCE_TAMPER, true)
                        }
                        startActivity(blockIntent)
                    }
                }
            }
            return
        }

        // 2. Native Android App Blocker (Instagram, TikTok, YouTube, etc.)
        val isKnownBrowser = pkg in browserUrlBarIds.keys
        val isLikelyBrowser = isKnownBrowser || isLikelyBrowserPackage(pkg)
        val elapsed = SystemClock.elapsedRealtime()
        if (!isLikelyBrowser) {
            // Ordinary apps never need an accessibility tree. Let the usage guard own
            // native interception, keeping this fallback when it cannot show the overlay.
            val blockedApp = enabledApps.value[pkg.lowercase()] ?: return
            if (elapsed - lastCheckAt < 1_000L || checkJob?.isActive == true) return
            lastCheckAt = elapsed
            if (UsageGuardService.isRunning.value && VpnCoexistenceHelper.hasOverlayPermission(this)) return
            checkJob = scope.launch {
                if (!withContext(Dispatchers.IO) { repository.shouldBlockApp(applicationContext, blockedApp) }) return@launch
                val now = SystemClock.elapsedRealtime()
                if (now - lastRedirectTimestamp < 1200L) return@launch
                lastRedirectTimestamp = now

                repository.recordAppIntercept(blockedApp)
                performGlobalAction(GLOBAL_ACTION_HOME)

                val blockIntent = Intent(applicationContext, BlockedOverlayActivity::class.java).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
                    putExtra(BlockedOverlayActivity.EXTRA_BLOCKED_HOST, blockedApp.name)
                    putExtra(BlockedOverlayActivity.EXTRA_MATCHED_RULE, blockedApp.packageName)
                    putExtra(BlockedOverlayActivity.EXTRA_IS_FORCE_TAMPER, false)
                    putExtra(BlockedOverlayActivity.EXTRA_ITEM_HARD_BLOCK_UNTIL, blockedApp.hardBlockUntilMs)
                }
                startActivity(blockIntent)
            }
            return
        }

        // 3. Browser Address Bar Website & URL Keyword Guard (known browsers + fallback heuristic for obscure browsers)
        val root = rootInActiveWindow ?: return
        if (root.packageName?.toString() != pkg) return
        val urlBarIds = browserUrlBarIds[pkg]
        val rawUrl = (if (urlBarIds != null) extractUrlFromBrowser(root, urlBarIds) else null)
            ?: extractFallbackBrowserUrl(root)
            ?: return
        if (rawUrl == lastUrl && elapsed - lastCheckAt < 1_000L) return
        checkJob?.cancel()
        lastUrl = rawUrl
        lastCheckAt = elapsed
        val host = repository.normalizeDomain(rawUrl)
        if (host.isBlank() || !host.contains(".")) return

        checkJob = scope.launch {
            val matched = withContext(Dispatchers.IO) {
                repository.findBlockingRule(applicationContext, rawUrl)
            } ?: return@launch
            val now = SystemClock.elapsedRealtime()
            if (now - lastRedirectTimestamp < 1200L) return@launch
            lastRedirectTimestamp = now

            repository.recordQuery(
                domain = host,
                blocked = true,
                matchedRule = matched.domain
            )

            performGlobalAction(GLOBAL_ACTION_BACK)

            val blockIntent = Intent(applicationContext, BlockedOverlayActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
                putExtra(BlockedOverlayActivity.EXTRA_BLOCKED_HOST, host)
                putExtra(BlockedOverlayActivity.EXTRA_MATCHED_RULE, matched.domain)
                putExtra(BlockedOverlayActivity.EXTRA_IS_FORCE_TAMPER, false)
                putExtra(BlockedOverlayActivity.EXTRA_ITEM_HARD_BLOCK_UNTIL, matched.hardBlockUntilMs)
            }
            startActivity(blockIntent)
        }
    }

    private fun isSiteShieldTamperScreen(root: AccessibilityNodeInfo): Boolean {
        val queue = ArrayDeque<AccessibilityNodeInfo>()
        queue.add(root)
        var visited = 0
        val collected = ArrayList<String>(48)
        while (queue.isNotEmpty() && visited < 120) {
            val node = queue.removeFirst()
            visited++
            node.text?.toString()?.let { if (it.isNotBlank()) collected.add(it) }
            node.contentDescription?.toString()?.let { if (it.isNotBlank()) collected.add(it) }
            for (i in 0 until node.childCount) {
                node.getChild(i)?.let { queue.add(it) }
            }
        }
        return isSiteShieldTamperText(collected)
    }

    companion object {
        private val TAMPER_TERMS = listOf(
            "deactivate", "uninstall", "device admin", "admin app", "remove active", "force stop",
            "desactivar", "desinstalar", "administrador", "désactiver", "désinstaller",
            "deaktivieren", "deinstallieren", "stoppen", "停用", "卸载", "解除安装"
        )

        internal fun isSiteShieldTamperText(texts: List<String>): Boolean {
            var hasSiteShield = false
            var hasTamperAction = false
            for (entry in texts) {
                val lower = entry.lowercase()
                if (lower.contains("siteshield")) hasSiteShield = true
                if (TAMPER_TERMS.any { lower.contains(it) }) hasTamperAction = true
                if (hasSiteShield && hasTamperAction) return true
            }
            return false
        }
    }

    private fun isLikelyBrowserPackage(pkg: String): Boolean {
        val lower = pkg.lowercase()
        return lower.contains("browser") ||
            lower.contains("chrome") ||
            lower.contains("firefox") ||
            lower.contains("opera") ||
            lower.contains("duckduckgo") ||
            lower.contains("vivaldi") ||
            lower.contains("brave") ||
            lower.contains("kiwi") ||
            lower.contains("webview")
    }

    private fun extractUrlFromBrowser(
        root: AccessibilityNodeInfo,
        candidateViewIds: List<String>
    ): String? {
        for (viewId in candidateViewIds) {
            val nodes = root.findAccessibilityNodeInfosByViewId(viewId)
            val text = nodes?.firstOrNull()?.text?.toString()?.trim()
            if (!text.isNullOrBlank()) {
                return text
            }
        }
        return null
    }

    private fun extractFallbackBrowserUrl(node: AccessibilityNodeInfo?, depth: Int = 0): String? {
        if (node == null || depth > 7) return null
        val viewId = node.viewIdResourceName?.lowercase().orEmpty()
        val className = node.className?.toString()?.lowercase().orEmpty()
        val looksLikeAddressBar = viewId.contains("url") ||
            viewId.contains("address") ||
            viewId.contains("omnibox") ||
            viewId.contains("location_bar") ||
            className.contains("edittext")
        if (looksLikeAddressBar) {
            val candidate = node.text?.toString()?.trim().orEmpty()
            if (candidate.length in 4..260 &&
                !candidate.contains(" ") &&
                candidate.contains(".")
            ) {
                return candidate
            }
        }
        for (i in 0 until node.childCount) {
            val found = extractFallbackBrowserUrl(node.getChild(i), depth + 1)
            if (found != null) return found
        }
        return null
    }

    override fun onInterrupt() {}

    override fun onDestroy() {
        scope.cancel()
        super.onDestroy()
    }
}
