package com.siteshield.blocker.usage

/** A slow overlay may need a retry, but it is still the same blocked visit. */
internal class ForegroundVisit {
    var packageName: String? = null
        private set
    private var lastEventMs = Long.MIN_VALUE
    private var recorded = false

    fun resumed(pkg: String, timestampMs: Long) {
        // Consecutive UsageStats queries deliberately overlap by 500 ms.
        if (timestampMs <= lastEventMs) return
        lastEventMs = timestampMs
        if (packageName != pkg) {
            packageName = pkg
            recorded = false
        }
    }

    suspend fun recordOnce(record: suspend () -> Unit) {
        if (recorded) return
        record()
        recorded = true
    }
}
