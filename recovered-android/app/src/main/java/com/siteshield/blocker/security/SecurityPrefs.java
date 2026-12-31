package com.siteshield.blocker.security;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecurityPrefs.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m89d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0012J\u0016\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u0012J\u0016\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u0012J\u0016\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0012J\u0016\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, m90d2 = {"Lcom/siteshield/blocker/security/SecurityPrefs;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_APP_LOCK", "KEY_FORCE_MODE_GUARD", "KEY_SETTINGS_GUARD", "KEY_DEVICE_FALLBACK", "KEY_LOCK_ON_BG", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "isAppLockEnabled", "", "isForceModeFingerprintRequired", "isSettingsFingerprintRequired", "isDeviceCredentialFallbackAllowed", "isLockOnBackground", "setAppLockEnabled", "", "enabled", "setForceModeFingerprintRequired", "required", "setSettingsFingerprintRequired", "setLockOnBackground", "setDeviceCredentialFallbackAllowed", "allowed", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final class SecurityPrefs {
    public static final int $stable = 0;
    public static final SecurityPrefs INSTANCE = new SecurityPrefs();
    private static final String KEY_APP_LOCK = "fingerprint_app_lock_enabled";
    private static final String KEY_DEVICE_FALLBACK = "allow_device_credential_fallback";
    private static final String KEY_FORCE_MODE_GUARD = "require_fingerprint_for_force_mode";
    private static final String KEY_LOCK_ON_BG = "lock_on_background";
    private static final String KEY_SETTINGS_GUARD = "require_fingerprint_for_settings";
    private static final String PREFS_NAME = "siteshield_security_prefs";

    private SecurityPrefs() {
    }

    private final SharedPreferences prefs(Context context) {
        return context.getApplicationContext().getSharedPreferences(PREFS_NAME, 0);
    }

    public final boolean isAppLockEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_APP_LOCK, true);
    }

    public final boolean isForceModeFingerprintRequired(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_FORCE_MODE_GUARD, true);
    }

    public final boolean isSettingsFingerprintRequired(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_SETTINGS_GUARD, true);
    }

    public final boolean isDeviceCredentialFallbackAllowed(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_DEVICE_FALLBACK, true);
    }

    public final boolean isLockOnBackground(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_LOCK_ON_BG, true);
    }

    public final void setAppLockEnabled(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_APP_LOCK, enabled).apply();
    }

    public final void setForceModeFingerprintRequired(Context context, boolean required) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_FORCE_MODE_GUARD, required).apply();
    }

    public final void setSettingsFingerprintRequired(Context context, boolean required) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_SETTINGS_GUARD, required).apply();
    }

    public final void setLockOnBackground(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_LOCK_ON_BG, enabled).apply();
    }

    public final void setDeviceCredentialFallbackAllowed(Context context, boolean allowed) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_DEVICE_FALLBACK, allowed).apply();
    }
}
