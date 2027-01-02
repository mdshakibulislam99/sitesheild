package com.siteshield.blocker.accessibility

import android.os.Build
import android.view.accessibility.AccessibilityNodeInfo
import java.net.URI
import java.security.MessageDigest

internal fun eligibleAddress(address: String, host: String): Boolean {
    val uri = runCatching { URI(if ("://" in address) address else "https://$address") }.getOrNull()
        ?: return false
    if (uri.scheme !in setOf("http", "https") || uri.userInfo != null ||
        !host.equals(uri.host, ignoreCase = true)) return false
    val privateServices = listOf("whatsapp.com", "telegram.org", "messenger.com", "discord.com",
        "slack.com", "outlook.com", "outlook.live.com", "gmail.com", "proton.me", "teams.microsoft.com")
    if (privateServices.any { host == it || host.endsWith(".$it") }) return false
    val sensitive = setOf("mail", "webmail", "chat", "messages", "inbox", "login", "signin",
        "direct", "dm", "chats", "account", "accounts", "banking", "patient", "search", "messenger", "docs", "drive", "calendar")
    return host.split('.').none { it in sensitive } &&
        uri.path.lowercase().split('/').none { it in sensitive } &&
        host.split('.').none { it in setOf("gov", "edu", "ac", "nhs") }
}

// Only accept an unfocused, known address bar and one visible web document.
// Never fall back to a generic EditText or use browser chrome as page text.
internal fun readBrowserPage(
    root: AccessibilityNodeInfo, pkg: String, ids: List<String>, address: String
): PageSample? {
    if (root.packageName?.toString() != pkg || ids.none { id ->
        root.findAccessibilityNodeInfosByViewId(id).any {
            it.isVisibleToUser && !it.isFocused && !it.isPassword && it.text?.toString()?.trim() == address
        }
    }) return null

    var remaining = 140
    var document = false
    var title: String? = null
    val labels = linkedSetOf<String>()
    val clickable = mutableSetOf<String>()
    fun visit(node: AccessibilityNodeInfo, depth: Int, inside: Boolean): Boolean {
        if (--remaining < 0 || depth > 24) return false
        if (!node.isVisibleToUser) return true
        if (node.isPassword || node.isEditable || node.className == "android.widget.EditText") {
            return !inside || (!node.isPassword && !node.isFocused)
        }
        val web = node.className == "android.webkit.WebView"
        if (web && !inside) {
            if (document) return false
            document = true
        }
        if (inside || web) {
            val text = (node.text?.takeUnless { it.isBlank() } ?: node.contentDescription)
                ?.toString()?.trim().orEmpty()
            if (text.isNotEmpty()) {
                val heading = Build.VERSION.SDK_INT >= 28 && node.isHeading
                if (title == null && (web || heading) && text.length <= 140) title = text
                else if (text.length <= 320) {
                    labels.add(text)
                    if (node.isClickable && node.isEnabled) clickable.add(text)
                } else return false
            }
        }
        if (node.childCount > remaining) return false
        for (i in 0 until node.childCount) {
            val child = node.getChild(i) ?: return false
            if (!visit(child, depth + 1, inside || web)) return false
        }
        return true
    }
    if (!visit(root, 0, false) || labels.size < 2) return null
    return PageSample(title ?: return null, labels.toList(), clickable)
}

// Only the last document fingerprint and classification survive the check.
internal class PageCache(private val classifier: PageClassifier) {
    private var key: ByteArray? = null
    private var checked = 0L
    private var result: String? = null

    @Synchronized
    fun classify(page: PageSample, now: Long): String? {
        val digest = MessageDigest.getInstance("SHA-256")
        for (part in listOf(page.title) + page.labels) {
            digest.update(if (part in page.clickable) 1.toByte() else 0.toByte())
            val bytes = part.toByteArray()
            digest.update((bytes.size shr 8).toByte())
            digest.update(bytes.size.toByte())
            digest.update(bytes)
        }
        val fingerprint = digest.digest()
        if (now - checked !in 0..30_000 || !fingerprint.contentEquals(key)) {
            result = classifier.classify(page)
            key = fingerprint
            checked = now
        }
        return result
    }
}
