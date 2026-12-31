package com.siteshield.blocker.ui

internal object BlockedScreenRequest {
    const val NO_ID = 0L
    private const val REQUEST_TTL_MS = 30_000L

    private enum class State {
        PENDING,
        ACTIVITY_SHOWN,
        FALLBACK_SHOWN,
        DISMISSED
    }

    private data class Request(
        var state: State,
        val expiresAtMs: Long
    )

    private var nextId = NO_ID
    private val requests = LinkedHashMap<Long, Request>()

    @Synchronized
    fun begin(): Long {
        pruneExpired()
        val id = ++nextId
        requests[id] = Request(State.PENDING, nowMs() + REQUEST_TTL_MS)
        return id
    }

    @Synchronized
    fun activityStarted(id: Long): Boolean {
        if (id == NO_ID) return true
        pruneExpired()
        val request = requests[id] ?: return false
        if (request.state == State.DISMISSED) return false
        request.state = State.ACTIVITY_SHOWN
        return true
    }

    @Synchronized
    fun shouldShowFallback(id: Long): Boolean {
        pruneExpired()
        val request = requests[id] ?: return false
        if (request.state != State.PENDING) return false
        request.state = State.FALLBACK_SHOWN
        return true
    }

    @Synchronized
    fun dismiss(id: Long) {
        if (id == NO_ID) return
        pruneExpired()
        requests[id]?.state = State.DISMISSED
    }

    private fun pruneExpired() {
        val now = nowMs()
        requests.entries.removeAll { it.value.expiresAtMs <= now }
    }

    private fun nowMs(): Long = System.nanoTime() / 1_000_000L
}
