package com.siteshield.blocker.accessibility

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.os.SystemClock
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import com.siteshield.blocker.data.AppDatabase
import com.siteshield.blocker.usage.SiteUsageClock
import com.siteshield.blocker.admin.ShieldDeviceAdminReceiver
import com.siteshield.blocker.data.BlockedAppEntity
import com.siteshield.blocker.data.BlockerRepository
import com.siteshield.blocker.data.ForceModePrefs
import com.siteshield.blocker.ui.BlockScreenDismissal
import com.siteshield.blocker.ui.BlockedItemKind
import com.siteshield.blocker.ui.BlockedOverlayActivity
import com.siteshield.blocker.ui.BlockedScreenRequest
import com.siteshield.blocker.ui.OverlayBlockerWindow
import com.siteshield.blocker.ui.isPermanentlyForceBlocked
import com.siteshield.blocker.usage.UsageGuardService
import com.siteshield.blocker.usage.VpnCoexistenceHelper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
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

    companion object {
        @Volatile
        private var connectedService: BrowserAccessibilityService? = null

        internal fun returnToPreviousScreen(): Boolean =
            connectedService?.performReturnToPreviousScreen() == true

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

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private lateinit var repository: BlockerRepository
    private lateinit var enabledApps: StateFlow<Map<String, BlockedAppEntity>>
    private var lastRedirectTimestamp = 0L
    private val classifier = PageClassifier { assets.open("page_ai/$it") }
    private val pageCache = PageCache(classifier)
    private var checkJob: Job? = null
    private var lastPackage: String? = null
    private var lastUrl: String? = null
    private var lastCheckAt = 0L
    private val siteClock = SiteUsageClock()
    private var limitTick: Job? = null
    private var pendingRefresh: Job? = null
    private var lastAdminSyncElapsedMs: Long = 0L

    private val browserUrlBarIds = mapOf(
        "com.android.chrome" to listOf("com.android.chrome:id/url_bar"),
        "com.chrome.beta" to listOf("com.chrome.beta:id/url_bar"),
        "com.chrome.dev" to listOf("com.chrome.dev:id/url_bar"),
        "com.chrome.canary" to listOf("com.chrome.canary:id/url_bar"),
        "org.mozilla.firefox" to listOf(
            "org.mozilla.firefox:id/mozac_browser_toolbar_url_view",
            "org.mozilla.firefox:id/url_bar_title"
        ),
        "org.mozilla.fenix" to listOf(
            "org.mozilla.fenix:id/mozac_browser_toolbar_url_view",
            "org.mozilla.fenix:id/url_bar_title"
        ),
        "org.mozilla.focus" to listOf(
            "org.mozilla.focus:id/mozac_browser_toolbar_url_view",
            "org.mozilla.focus:id/display_url"
        ),
        "com.sec.android.app.sbrowser" to listOf(
            "com.sec.android.app.sbrowser:id/location_bar_edit_text"
        ),
        "com.brave.browser" to listOf("com.brave.browser:id/url_bar"),
        "com.microsoft.emmx" to listOf("com.microsoft.emmx:id/url_bar"),
        "com.opera.browser" to listOf("com.opera.browser:id/url_field"),
        "com.opera.mini.native" to listOf("com.opera.mini.native:id/url_field"),
        "com.opera.gx" to listOf("com.opera.gx:id/url_field"),
        "com.duckduckgo.mobile.android" to listOf("com.duckduckgo.mobile.android:id/omnibarTextInput"),
        "com.vivaldi.browser" to listOf("com.vivaldi.browser:id/url_bar"),
        "com.kiwibrowser.browser" to listOf("com.kiwibrowser.browser:id/url_bar"),
        "com.ecosia.android" to listOf("com.ecosia.android:id/url_bar"),
        "com.yandex.browser" to listOf("com.yandex.browser:id/bro_omnibar_address_title_text", "com.yandex.browser:id/url_bar"),
        "com.android.browser" to listOf("com.android.browser:id/url", "com.android.browser:id/url_bar"),
        "com.mi.globalbrowser" to listOf(
            "com.mi.globalbrowser:id/url",
            "com.mi.globalbrowser:id/url_bar",
            "com.mi.globalbrowser:id/search_hint"
        ),
        "com.miui.browser" to listOf("com.miui.browser:id/url", "com.miui.browser:id/url_bar"),
        "com.heytap.browser" to listOf("com.heytap.browser:id/url_bar", "com.heytap.browser:id/search_src_text"),
        "com.coloros.browser" to listOf("com.coloros.browser:id/url_bar"),
        "com.vivo.browser" to listOf("com.vivo.browser:id/url_bar"),
        "com.UCMobile.intl" to listOf("com.UCMobile.intl:id/url_bar")
    )

    override fun onServiceConnected() {
        super.onServiceConnected()
        connectedService = this
        if (UsageGuardService.isRunning.value) {
            startService(Intent(this, UsageGuardService::class.java).setAction(UsageGuardService.ACTION_STOP))
        }
        if (!::repository.isInitialized) {
            repository = BlockerRepository(AppDatabase.getInstance(applicationContext))
            enabledApps = repository.enabledApps(scope)
        }
        // Android can bind the service after the foreground app has finished loading.
        scope.launch {
            delay(1_200)
            onAccessibilityEvent(null)
        }
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        val elapsedNow = SystemClock.elapsedRealtime()
        if (elapsedNow - lastAdminSyncElapsedMs >= 30_000L) {
            lastAdminSyncElapsedMs = elapsedNow
            ShieldDeviceAdminReceiver.syncAutoReleaseIfUnlocked(applicationContext)
        }
        if (BlockedOverlayActivity.isForeground || OverlayBlockerWindow.isShowing) return
        val eventPkg = event?.packageName?.toString()
        val root = rootInActiveWindow
        val pkg = root?.packageName?.toString() ?: eventPkg ?: return
        if (pkg != lastPackage) {
            checkJob?.cancel()
            lastPackage = pkg
            lastUrl = null
            lastCheckAt = 0L
            siteClock.pause()
            limitTick?.cancel()
            pendingRefresh?.cancel()
        }
        if (BlockScreenDismissal.shouldSuppress(pkg, packageName)) return
        if (pkg == packageName || !::enabledApps.isInitialized) return

        if (pkg in systemManagementPackages) {
            if (ForceModePrefs.isAnyLockActive(applicationContext) && root != null && isSiteShieldTamperScreen(root)) {
                val now = SystemClock.elapsedRealtime()
                if (now - lastRedirectTimestamp >= 1200L) {
                    lastRedirectTimestamp = now
                    performGlobalAction(GLOBAL_ACTION_HOME)
                    launchBlockScreen(
                        host = "SiteShield Protection",
                        rule = "Force Mode",
                        isForceTamper = true,
                        hardBlockUntilMs = 0L,
                        sourcePackage = pkg
                    )
                }
            }
            return
        }

        // 2. Native Android App Blocker (Instagram, TikTok, YouTube, etc.)
        val isKnownBrowser = pkg in browserUrlBarIds.keys
        val isLikelyBrowser = isKnownBrowser || isLikelyBrowserPackage(pkg)
        val elapsed = SystemClock.elapsedRealtime()
        val blockedApp = enabledApps.value[pkg.lowercase()]
        if (!isLikelyBrowser && blockedApp == null) return
        val urlBarIds = browserUrlBarIds[pkg]
        val rawUrl = if (isLikelyBrowser && root != null) {
            urlBarIds?.let { extractUrlFromBrowser(root, it) } ?: extractFallbackBrowserUrl(root)
        } else null
        if (rawUrl == lastUrl && (elapsed - lastCheckAt < 1_000L || checkJob?.isActive == true)) {
            // Keep one trailing check for changes that arrived during classification.
            if (event != null && rawUrl != null && pendingRefresh?.isActive != true) {
                val current = checkJob
                pendingRefresh = scope.launch {
                    current?.join()
                    delay((lastCheckAt + 1_050L - SystemClock.elapsedRealtime()).coerceAtLeast(100L))
                    pendingRefresh = null
                    if (lastPackage == pkg && lastUrl == rawUrl) onAccessibilityEvent(null)
                }
            }
            return
        }
        pendingRefresh?.cancel()
        checkJob?.cancel()
        lastUrl = rawUrl
        lastCheckAt = elapsed
        checkJob = scope.launch {
            if (blockedApp != null && withContext(Dispatchers.IO) {
                    repository.shouldBlockApp(applicationContext, blockedApp)
                }) {
                if (rootInActiveWindow?.packageName?.toString() != pkg) return@launch
                val now = SystemClock.elapsedRealtime()
                if (now - lastRedirectTimestamp < 1200L) return@launch
                lastRedirectTimestamp = now

                scope.launch(Dispatchers.IO) { repository.recordAppIntercept(blockedApp) }
                launchBlockScreen(
                    host = blockedApp.name,
                    rule = blockedApp.packageName,
                    isForceTamper = false,
                    hardBlockUntilMs = blockedApp.hardBlockUntilMs,
                    isApp = true,
                    isPermanentlyBlocked = isPermanentlyForceBlocked(
                        blockedApp.forceLocked, blockedApp.hardBlockUntilMs, System.currentTimeMillis()
                    ),
                    sourcePackage = pkg
                )
                return@launch
            }
            if (blockedApp != null) scheduleLimitTick(pkg)
            val host = rawUrl?.let(repository::normalizeDomain)
            if (rawUrl == null || host == null || !host.contains(".")) {
                siteClock.pause()
                return@launch
            }
            trackSiteDailyLimitIfNeeded(pkg, host)
            val matched = withContext(Dispatchers.IO) {
                repository.findBlockingRule(applicationContext, rawUrl)
            }
            if (matched == null) {
                if (urlBarIds != null) checkUnlistedPage(pkg, urlBarIds, rawUrl, host)
                return@launch
            }
            val now = SystemClock.elapsedRealtime()
            if (now - lastRedirectTimestamp < 1200L) return@launch
            lastRedirectTimestamp = now

            scope.launch(Dispatchers.IO) {
                repository.recordQuery(domain = host, blocked = true, matchedRule = matched.domain)
            }

            launchBlockScreen(
                host = host,
                rule = matched.domain,
                isForceTamper = false,
                hardBlockUntilMs = matched.hardBlockUntilMs,
                sourcePackage = pkg,
                isPermanentlyBlocked = isPermanentlyForceBlocked(
                    matched.forceLocked,
                    matched.hardBlockUntilMs,
                    System.currentTimeMillis()
                )
            )
        }
    }

    private fun scheduleLimitTick(pkg: String) {
        if (limitTick?.isActive == true) return
        limitTick = scope.launch {
            delay(10_000)
            limitTick = null
            if (lastPackage != pkg || rootInActiveWindow?.packageName?.toString() != pkg ||
                !getSystemService(android.os.PowerManager::class.java).isInteractive ||
                getSystemService(android.app.KeyguardManager::class.java).isKeyguardLocked) {
                siteClock.pause()
                return@launch
            }
            if (checkJob?.isActive == true) scheduleLimitTick(pkg)
            else onAccessibilityEvent(null)
        }
    }

    private suspend fun checkUnlistedPage(pkg: String, ids: List<String>, address: String, host: String) {
        val categories = withContext(Dispatchers.IO) {
            repository.pageCategoriesForHost(applicationContext, host)
        }
        if (categories.isEmpty() || !eligibleAddress(address, host)) return

        suspend fun sample() = withContext(Dispatchers.IO) {
            rootInActiveWindow?.let { readBrowserPage(it, pkg, ids, address) }
        }

        // Let the document settle. Require identical evidence again after checking policy.
        delay(550)
        val page = sample() ?: run {
            delay(600)
            sample() ?: run {
                delay(1_200)
                sample() ?: return
            }
        }
        val category = withContext(Dispatchers.Default) {
            pageCache.classify(page, SystemClock.elapsedRealtime())
        } ?: return
        if (category !in categories) return
        delay(400)
        if (!withContext(Dispatchers.IO) {
                category in repository.pageCategoriesForHost(applicationContext, host)
            }) return
        if (sample() != page || lastPackage != pkg || lastUrl != address ||
            BlockedOverlayActivity.isForeground || OverlayBlockerWindow.isShowing ||
            BlockScreenDismissal.shouldSuppress(pkg, packageName)) return
        val now = SystemClock.elapsedRealtime()
        if (now - lastRedirectTimestamp < 1200L) return
        lastRedirectTimestamp = now
        val rule = "Page category · $category"
        scope.launch(Dispatchers.IO) { repository.recordQuery(host, true, rule) }
        launchBlockScreen(host, rule, false, 0L, pkg)
    }

    private fun launchBlockScreen(
        host: String,
        rule: String,
        isForceTamper: Boolean,
        hardBlockUntilMs: Long,
        sourcePackage: String,
        isApp: Boolean = false,
        isPermanentlyBlocked: Boolean = false
    ) {
        val requestId = BlockedScreenRequest.begin()
        val blockKind = when {
            isForceTamper -> BlockedItemKind.FORCE_MODE.wireValue
            isApp -> BlockedItemKind.APP.wireValue
            rule.startsWith("keyword:") -> BlockedItemKind.KEYWORD.wireValue
            else -> BlockedItemKind.WEBSITE.wireValue
        }
        val blockIntent = Intent(applicationContext, BlockedOverlayActivity::class.java).apply {
            addFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TOP or
                    Intent.FLAG_ACTIVITY_SINGLE_TOP
            )
            putExtra(BlockedOverlayActivity.EXTRA_BLOCKED_HOST, host)
            putExtra(BlockedOverlayActivity.EXTRA_MATCHED_RULE, rule)
            putExtra(BlockedOverlayActivity.EXTRA_IS_FORCE_TAMPER, isForceTamper)
            putExtra(BlockedOverlayActivity.EXTRA_ITEM_HARD_BLOCK_UNTIL, hardBlockUntilMs)
            putExtra(BlockedOverlayActivity.EXTRA_BLOCK_KIND, blockKind)
            putExtra(BlockedOverlayActivity.EXTRA_IS_PERMANENTLY_BLOCKED, isPermanentlyBlocked)
            putExtra(BlockedOverlayActivity.EXTRA_SOURCE_PACKAGE, sourcePackage)
            putExtra(BlockedOverlayActivity.EXTRA_PRESENTATION_ID, requestId)
        }
        try {
            startActivity(blockIntent)
        } catch (_: RuntimeException) {
        }
        scope.launch {
            delay(250L)
            if (!BlockedOverlayActivity.isForeground &&
                VpnCoexistenceHelper.hasOverlayPermission(applicationContext) &&
                BlockedScreenRequest.shouldShowFallback(requestId)
            ) {
                OverlayBlockerWindow.show(
                    context = applicationContext,
                    blockedHost = host,
                    isForceTamper = isForceTamper,
                    itemHardBlockUntilMs = hardBlockUntilMs,
                    blockKind = blockKind,
                    permanentlyBlocked = isPermanentlyBlocked,
                    sourcePackage = sourcePackage,
                    presentationId = requestId
                )
            }
        }
    }

    private fun performReturnToPreviousScreen(): Boolean =
        performGlobalAction(GLOBAL_ACTION_BACK)

    private suspend fun trackSiteDailyLimitIfNeeded(pkg: String, host: String) {
        val rule = repository.findSiteRuleForHost(host.removePrefix("www."))
        if (rule == null || rule.dailyLimitMinutes <= 0) {
            siteClock.pause()
            return
        }
        val today = repository.ensureUsageDay(applicationContext)
        val minutes = siteClock.tick(rule.id, today, SystemClock.elapsedRealtime())
        if (minutes > 0) repository.incrementSiteUsageMinutes(rule, minutes)
        scheduleLimitTick(pkg)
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

    private fun isLikelyBrowserPackage(pkg: String): Boolean {
        val lower = pkg.lowercase()
        return lower.contains("browser") ||
            lower.contains("chrome") ||
            lower.contains("firefox") ||
            lower.contains("fenix") ||
            lower.contains("opera") ||
            lower.contains("duckduckgo") ||
            lower.contains("vivaldi") ||
            lower.contains("brave") ||
            lower.contains("kiwi") ||
            lower.contains("ecosia") ||
            lower.contains("yandex") ||
            lower.contains("googlequicksearchbox") ||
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

    private fun extractFallbackBrowserUrl(
        node: AccessibilityNodeInfo?,
        depth: Int = 0,
        visited: IntArray = intArrayOf(0)
    ): String? {
        if (node == null || depth > 18 || visited[0] >= 150) return null
        visited[0]++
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
            val found = extractFallbackBrowserUrl(node.getChild(i), depth + 1, visited)
            if (found != null) return found
        }
        return null
    }

    override fun onInterrupt() {}

    override fun onDestroy() {
        if (connectedService === this) connectedService = null
        scope.cancel()
        // Closing the native session may wait for an in-flight inference.
        java.util.concurrent.ForkJoinPool.commonPool().execute { classifier.close() }
        super.onDestroy()
    }
}
