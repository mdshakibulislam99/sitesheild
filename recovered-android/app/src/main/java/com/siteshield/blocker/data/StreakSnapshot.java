package com.siteshield.blocker.data;

import kotlin.Metadata;

/* JADX INFO: compiled from: StreakPrefs.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m89d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m90d2 = {"Lcom/siteshield/blocker/data/StreakSnapshot;", "", "currentDays", "", "bestDays", "goalDays", "checkedInToday", "", "<init>", "(IIIZ)V", "getCurrentDays", "()I", "getBestDays", "getGoalDays", "getCheckedInToday", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final /* data */ class StreakSnapshot {
    public static final int $stable = 0;
    private final int bestDays;
    private final boolean checkedInToday;
    private final int currentDays;
    private final int goalDays;

    public static /* synthetic */ StreakSnapshot copy$default(StreakSnapshot streakSnapshot, int i, int i2, int i3, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = streakSnapshot.currentDays;
        }
        if ((i4 & 2) != 0) {
            i2 = streakSnapshot.bestDays;
        }
        if ((i4 & 4) != 0) {
            i3 = streakSnapshot.goalDays;
        }
        if ((i4 & 8) != 0) {
            z = streakSnapshot.checkedInToday;
        }
        return streakSnapshot.copy(i, i2, i3, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCurrentDays() {
        return this.currentDays;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBestDays() {
        return this.bestDays;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getGoalDays() {
        return this.goalDays;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getCheckedInToday() {
        return this.checkedInToday;
    }

    public final StreakSnapshot copy(int currentDays, int bestDays, int goalDays, boolean checkedInToday) {
        return new StreakSnapshot(currentDays, bestDays, goalDays, checkedInToday);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StreakSnapshot)) {
            return false;
        }
        StreakSnapshot streakSnapshot = (StreakSnapshot) other;
        return this.currentDays == streakSnapshot.currentDays && this.bestDays == streakSnapshot.bestDays && this.goalDays == streakSnapshot.goalDays && this.checkedInToday == streakSnapshot.checkedInToday;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.currentDays) * 31) + Integer.hashCode(this.bestDays)) * 31) + Integer.hashCode(this.goalDays)) * 31) + Boolean.hashCode(this.checkedInToday);
    }

    public String toString() {
        return "StreakSnapshot(currentDays=" + this.currentDays + ", bestDays=" + this.bestDays + ", goalDays=" + this.goalDays + ", checkedInToday=" + this.checkedInToday + ")";
    }

    public StreakSnapshot(int currentDays, int bestDays, int goalDays, boolean checkedInToday) {
        this.currentDays = currentDays;
        this.bestDays = bestDays;
        this.goalDays = goalDays;
        this.checkedInToday = checkedInToday;
    }

    public final int getCurrentDays() {
        return this.currentDays;
    }

    public final int getBestDays() {
        return this.bestDays;
    }

    public final int getGoalDays() {
        return this.goalDays;
    }

    public final boolean getCheckedInToday() {
        return this.checkedInToday;
    }
}
