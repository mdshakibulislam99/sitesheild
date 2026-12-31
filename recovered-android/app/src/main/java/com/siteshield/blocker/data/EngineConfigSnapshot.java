package com.siteshield.blocker.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnginePrefs.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m89d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, m90d2 = {"Lcom/siteshield/blocker/data/EngineConfigSnapshot;", "", "startOnBoot", "", "scheduleOnlyMode", "customBlockMessage", "", "themeMode", "onboardingCompleted", "focusSessionUntilMs", "", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;ZJ)V", "getStartOnBoot", "()Z", "getScheduleOnlyMode", "getCustomBlockMessage", "()Ljava/lang/String;", "getThemeMode", "getOnboardingCompleted", "getFocusSessionUntilMs", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final /* data */ class EngineConfigSnapshot {
    public static final int $stable = 0;
    private final String customBlockMessage;
    private final long focusSessionUntilMs;
    private final boolean onboardingCompleted;
    private final boolean scheduleOnlyMode;
    private final boolean startOnBoot;
    private final String themeMode;

    public static /* synthetic */ EngineConfigSnapshot copy$default(EngineConfigSnapshot engineConfigSnapshot, boolean z, boolean z2, String str, String str2, boolean z3, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            z = engineConfigSnapshot.startOnBoot;
        }
        if ((i & 2) != 0) {
            z2 = engineConfigSnapshot.scheduleOnlyMode;
        }
        boolean z4 = z2;
        if ((i & 4) != 0) {
            str = engineConfigSnapshot.customBlockMessage;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            str2 = engineConfigSnapshot.themeMode;
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            z3 = engineConfigSnapshot.onboardingCompleted;
        }
        boolean z5 = z3;
        if ((i & 32) != 0) {
            j = engineConfigSnapshot.focusSessionUntilMs;
        }
        return engineConfigSnapshot.copy(z, z4, str3, str4, z5, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getStartOnBoot() {
        return this.startOnBoot;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getScheduleOnlyMode() {
        return this.scheduleOnlyMode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCustomBlockMessage() {
        return this.customBlockMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getThemeMode() {
        return this.themeMode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getOnboardingCompleted() {
        return this.onboardingCompleted;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getFocusSessionUntilMs() {
        return this.focusSessionUntilMs;
    }

    public final EngineConfigSnapshot copy(boolean startOnBoot, boolean scheduleOnlyMode, String customBlockMessage, String themeMode, boolean onboardingCompleted, long focusSessionUntilMs) {
        Intrinsics.checkNotNullParameter(customBlockMessage, "customBlockMessage");
        Intrinsics.checkNotNullParameter(themeMode, "themeMode");
        return new EngineConfigSnapshot(startOnBoot, scheduleOnlyMode, customBlockMessage, themeMode, onboardingCompleted, focusSessionUntilMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EngineConfigSnapshot)) {
            return false;
        }
        EngineConfigSnapshot engineConfigSnapshot = (EngineConfigSnapshot) other;
        return this.startOnBoot == engineConfigSnapshot.startOnBoot && this.scheduleOnlyMode == engineConfigSnapshot.scheduleOnlyMode && Intrinsics.areEqual(this.customBlockMessage, engineConfigSnapshot.customBlockMessage) && Intrinsics.areEqual(this.themeMode, engineConfigSnapshot.themeMode) && this.onboardingCompleted == engineConfigSnapshot.onboardingCompleted && this.focusSessionUntilMs == engineConfigSnapshot.focusSessionUntilMs;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.startOnBoot) * 31) + Boolean.hashCode(this.scheduleOnlyMode)) * 31) + this.customBlockMessage.hashCode()) * 31) + this.themeMode.hashCode()) * 31) + Boolean.hashCode(this.onboardingCompleted)) * 31) + Long.hashCode(this.focusSessionUntilMs);
    }

    public String toString() {
        return "EngineConfigSnapshot(startOnBoot=" + this.startOnBoot + ", scheduleOnlyMode=" + this.scheduleOnlyMode + ", customBlockMessage=" + this.customBlockMessage + ", themeMode=" + this.themeMode + ", onboardingCompleted=" + this.onboardingCompleted + ", focusSessionUntilMs=" + this.focusSessionUntilMs + ")";
    }

    public EngineConfigSnapshot(boolean startOnBoot, boolean scheduleOnlyMode, String customBlockMessage, String themeMode, boolean onboardingCompleted, long focusSessionUntilMs) {
        Intrinsics.checkNotNullParameter(customBlockMessage, "customBlockMessage");
        Intrinsics.checkNotNullParameter(themeMode, "themeMode");
        this.startOnBoot = startOnBoot;
        this.scheduleOnlyMode = scheduleOnlyMode;
        this.customBlockMessage = customBlockMessage;
        this.themeMode = themeMode;
        this.onboardingCompleted = onboardingCompleted;
        this.focusSessionUntilMs = focusSessionUntilMs;
    }

    public final boolean getStartOnBoot() {
        return this.startOnBoot;
    }

    public final boolean getScheduleOnlyMode() {
        return this.scheduleOnlyMode;
    }

    public final String getCustomBlockMessage() {
        return this.customBlockMessage;
    }

    public final String getThemeMode() {
        return this.themeMode;
    }

    public final boolean getOnboardingCompleted() {
        return this.onboardingCompleted;
    }

    public final long getFocusSessionUntilMs() {
        return this.focusSessionUntilMs;
    }
}
