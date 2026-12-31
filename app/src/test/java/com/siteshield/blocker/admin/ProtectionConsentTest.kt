package com.siteshield.blocker.admin

import org.junit.Assert.assertEquals
import org.junit.Test

class ProtectionConsentTest {
    @Test fun onlyConfirmedActivePermissionStartsTimer() {
        for (approved in listOf(false, true)) for (active in listOf(false, true)) {
            val gate = ProtectionConsent()
            var started = 0
            gate.request(false, {}) { started++ }
            assertEquals(0, started)
            gate.complete(approved, active)
            gate.complete(true, true)
            assertEquals(if (approved && active) 1 else 0, started)
        }
    }

    @Test fun existingGrantDoesNotPromptAgain() {
        var started = 0
        ProtectionConsent().request(true, { error("Unexpected prompt") }) { started++ }
        assertEquals(1, started)
    }

    @Test fun interruptedRequestCannotStartAnotherTimer() {
        val gate = ProtectionConsent()
        gate.request(false, {}) { error("Declined") }
        gate.request(false, { error("Duplicate") }) { error("Duplicate") }
        gate.complete(false, false)
        assertEquals(false, ProtectionConsent().complete(true, true))
    }
}
