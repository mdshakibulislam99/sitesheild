package com.siteshield.blocker.admin

/** A pending activation belongs to one Activity. Never replay a grant after recreation. */
internal class ProtectionConsent {
    private var pending: (() -> Unit)? = null

    fun request(active: Boolean, launch: () -> Unit, activate: () -> Unit) {
        if (pending != null) return
        if (active) activate() else {
            pending = activate
            launch()
        }
    }

    fun complete(approved: Boolean, active: Boolean): Boolean {
        val action = pending ?: return false
        pending = null
        if (!approved || !active) return false
        action()
        return true
    }
}
