package com.siteshield.blocker.ui

internal object BlockScreenDismissal {
    private const val SUPPRESSION_TIMEOUT_MS = 5_000L

    @Volatile
    private var sourcePackage: String? = null
    private var expiresAtMs = 0L

    @Synchronized
    fun returningToSource(sourcePackage: String?, appPackage: String) {
        this.sourcePackage = sourcePackage?.takeIf { it.isNotBlank() && it != appPackage }
        expiresAtMs = if (this.sourcePackage == null) {
            0L
        } else {
            System.nanoTime() / 1_000_000L + SUPPRESSION_TIMEOUT_MS
        }
    }

    @Synchronized
    fun shouldSuppress(packageName: String, appPackage: String): Boolean {
        val source = sourcePackage ?: return false
        if (System.nanoTime() / 1_000_000L >= expiresAtMs) {
            clear()
            return false
        }
        if (packageName == source) return true
        if (packageName != appPackage) {
            clear()
        }
        return false
    }

    private fun clear() {
        sourcePackage = null
        expiresAtMs = 0L
    }
}
