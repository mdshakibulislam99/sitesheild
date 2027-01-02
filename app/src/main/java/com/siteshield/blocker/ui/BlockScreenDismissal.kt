package com.siteshield.blocker.ui

internal object BlockScreenDismissal {
    private const val SUPPRESSION_TIMEOUT_MS = 5_000L

    @Volatile
    private var sourcePackage: String? = null
    @Volatile
    private var suppressedHost: String? = null
    private var expiresAtMs = 0L

    @Synchronized
    fun returningToSource(sourcePackage: String?, appPackage: String, host: String? = null) {
        this.sourcePackage = sourcePackage?.takeIf { it.isNotBlank() && it != appPackage }
        this.suppressedHost = host?.trim()?.lowercase()?.removePrefix("www.")?.takeIf { it.isNotBlank() }
        expiresAtMs = if (this.sourcePackage == null) {
            0L
        } else {
            System.nanoTime() / 1_000_000L + SUPPRESSION_TIMEOUT_MS
        }
    }

    @Synchronized
    fun shouldSuppress(packageName: String, appPackage: String, currentHost: String? = null): Boolean {
        val source = sourcePackage ?: return false
        if (System.nanoTime() / 1_000_000L >= expiresAtMs) {
            clear()
            return false
        }
        if (packageName == source) {
            val expectedHost = suppressedHost ?: return true
            val actual = currentHost?.trim()?.lowercase()?.removePrefix("www.") ?: return false
            if (actual == expectedHost || actual.endsWith(".$expectedHost")) return true
            clear()
            return false
        }
        if (packageName != appPackage) {
            clear()
        }
        return false
    }

    private fun clear() {
        sourcePackage = null
        suppressedHost = null
        expiresAtMs = 0L
    }
}
