package com.siteshield.blocker.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.autofill.HintConstants;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.p003db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes8.dex */
public final class BlockedSiteDao_Impl implements BlockedSiteDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<BlockedAppEntity> __deletionAdapterOfBlockedAppEntity;
    private final EntityDeletionOrUpdateAdapter<BlockedKeywordEntity> __deletionAdapterOfBlockedKeywordEntity;
    private final EntityDeletionOrUpdateAdapter<BlockedSiteEntity> __deletionAdapterOfBlockedSiteEntity;
    private final EntityDeletionOrUpdateAdapter<ScheduleRuleEntity> __deletionAdapterOfScheduleRuleEntity;
    private final EntityInsertionAdapter<BlockedAppEntity> __insertionAdapterOfBlockedAppEntity;
    private final EntityInsertionAdapter<BlockedKeywordEntity> __insertionAdapterOfBlockedKeywordEntity;
    private final EntityInsertionAdapter<BlockedSiteEntity> __insertionAdapterOfBlockedSiteEntity;
    private final EntityInsertionAdapter<DnsLogEntity> __insertionAdapterOfDnsLogEntity;
    private final EntityInsertionAdapter<ScheduleRuleEntity> __insertionAdapterOfScheduleRuleEntity;
    private final SharedSQLiteStatement __preparedStmtOfClearLogs;
    private final SharedSQLiteStatement __preparedStmtOfIncrementAppHitCount;
    private final SharedSQLiteStatement __preparedStmtOfIncrementHitCount;
    private final SharedSQLiteStatement __preparedStmtOfIncrementKeywordHitCount;
    private final SharedSQLiteStatement __preparedStmtOfResetDailyAppUsage;
    private final SharedSQLiteStatement __preparedStmtOfResetDailySiteUsage;
    private final SharedSQLiteStatement __preparedStmtOfUpdateAppUsageMinutes;
    private final EntityDeletionOrUpdateAdapter<BlockedAppEntity> __updateAdapterOfBlockedAppEntity;
    private final EntityDeletionOrUpdateAdapter<BlockedKeywordEntity> __updateAdapterOfBlockedKeywordEntity;
    private final EntityDeletionOrUpdateAdapter<BlockedSiteEntity> __updateAdapterOfBlockedSiteEntity;
    private final EntityDeletionOrUpdateAdapter<ScheduleRuleEntity> __updateAdapterOfScheduleRuleEntity;

    public BlockedSiteDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfBlockedSiteEntity = new EntityInsertionAdapter<BlockedSiteEntity>(__db) { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR IGNORE INTO `blocked_sites` (`id`,`domain`,`category`,`enabled`,`includeSubdomains`,`forceLocked`,`hardBlockUntilMs`,`dailyLimitMinutes`,`usedMinutesToday`,`blockedHits`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, BlockedSiteEntity blockedSiteEntity) {
                supportSQLiteStatement.bindLong(1, blockedSiteEntity.getId());
                supportSQLiteStatement.bindString(2, blockedSiteEntity.getDomain());
                supportSQLiteStatement.bindString(3, blockedSiteEntity.getCategory());
                supportSQLiteStatement.bindLong(4, blockedSiteEntity.getEnabled() ? 1L : 0L);
                supportSQLiteStatement.bindLong(5, blockedSiteEntity.getIncludeSubdomains() ? 1L : 0L);
                supportSQLiteStatement.bindLong(6, blockedSiteEntity.getForceLocked() ? 1L : 0L);
                supportSQLiteStatement.bindLong(7, blockedSiteEntity.getHardBlockUntilMs());
                supportSQLiteStatement.bindLong(8, blockedSiteEntity.getDailyLimitMinutes());
                supportSQLiteStatement.bindLong(9, blockedSiteEntity.getUsedMinutesToday());
                supportSQLiteStatement.bindLong(10, blockedSiteEntity.getBlockedHits());
                supportSQLiteStatement.bindLong(11, blockedSiteEntity.getCreatedAt());
            }
        };
        this.__insertionAdapterOfBlockedAppEntity = new EntityInsertionAdapter<BlockedAppEntity>(__db) { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR IGNORE INTO `blocked_apps` (`id`,`name`,`packageName`,`category`,`enabled`,`forceLocked`,`hardBlockUntilMs`,`dailyLimitMinutes`,`usedMinutesToday`,`blockedLaunches`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, BlockedAppEntity blockedAppEntity) {
                supportSQLiteStatement.bindLong(1, blockedAppEntity.getId());
                supportSQLiteStatement.bindString(2, blockedAppEntity.getName());
                supportSQLiteStatement.bindString(3, blockedAppEntity.getPackageName());
                supportSQLiteStatement.bindString(4, blockedAppEntity.getCategory());
                supportSQLiteStatement.bindLong(5, blockedAppEntity.getEnabled() ? 1L : 0L);
                supportSQLiteStatement.bindLong(6, blockedAppEntity.getForceLocked() ? 1L : 0L);
                supportSQLiteStatement.bindLong(7, blockedAppEntity.getHardBlockUntilMs());
                supportSQLiteStatement.bindLong(8, blockedAppEntity.getDailyLimitMinutes());
                supportSQLiteStatement.bindLong(9, blockedAppEntity.getUsedMinutesToday());
                supportSQLiteStatement.bindLong(10, blockedAppEntity.getBlockedLaunches());
            }
        };
        this.__insertionAdapterOfBlockedKeywordEntity = new EntityInsertionAdapter<BlockedKeywordEntity>(__db) { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR IGNORE INTO `blocked_keywords` (`id`,`keyword`,`enabled`,`forceLocked`,`matchedHits`) VALUES (nullif(?, 0),?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, BlockedKeywordEntity blockedKeywordEntity) {
                supportSQLiteStatement.bindLong(1, blockedKeywordEntity.getId());
                supportSQLiteStatement.bindString(2, blockedKeywordEntity.getKeyword());
                supportSQLiteStatement.bindLong(3, blockedKeywordEntity.getEnabled() ? 1L : 0L);
                supportSQLiteStatement.bindLong(4, blockedKeywordEntity.getForceLocked() ? 1L : 0L);
                supportSQLiteStatement.bindLong(5, blockedKeywordEntity.getMatchedHits());
            }
        };
        this.__insertionAdapterOfScheduleRuleEntity = new EntityInsertionAdapter<ScheduleRuleEntity>(__db) { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `schedule_rules` (`id`,`name`,`enabled`,`daysCsv`,`startTime`,`endTime`,`categoriesCsv`,`customDomainsCsv`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, ScheduleRuleEntity scheduleRuleEntity) {
                supportSQLiteStatement.bindLong(1, scheduleRuleEntity.getId());
                supportSQLiteStatement.bindString(2, scheduleRuleEntity.getName());
                supportSQLiteStatement.bindLong(3, scheduleRuleEntity.getEnabled() ? 1L : 0L);
                supportSQLiteStatement.bindString(4, scheduleRuleEntity.getDaysCsv());
                supportSQLiteStatement.bindString(5, scheduleRuleEntity.getStartTime());
                supportSQLiteStatement.bindString(6, scheduleRuleEntity.getEndTime());
                supportSQLiteStatement.bindString(7, scheduleRuleEntity.getCategoriesCsv());
                supportSQLiteStatement.bindString(8, scheduleRuleEntity.getCustomDomainsCsv());
            }
        };
        this.__insertionAdapterOfDnsLogEntity = new EntityInsertionAdapter<DnsLogEntity>(__db) { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR ABORT INTO `dns_logs` (`id`,`domain`,`blocked`,`matchedRule`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, DnsLogEntity dnsLogEntity) {
                supportSQLiteStatement.bindLong(1, dnsLogEntity.getId());
                supportSQLiteStatement.bindString(2, dnsLogEntity.getDomain());
                supportSQLiteStatement.bindLong(3, dnsLogEntity.getBlocked() ? 1L : 0L);
                if (dnsLogEntity.getMatchedRule() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, dnsLogEntity.getMatchedRule());
                }
                supportSQLiteStatement.bindLong(5, dnsLogEntity.getTimestamp());
            }
        };
        this.__deletionAdapterOfBlockedSiteEntity = new EntityDeletionOrUpdateAdapter<BlockedSiteEntity>(__db) { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.6
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `blocked_sites` WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final BlockedSiteEntity entity) {
                statement.bindLong(1, entity.getId());
            }
        };
        this.__deletionAdapterOfBlockedAppEntity = new EntityDeletionOrUpdateAdapter<BlockedAppEntity>(__db) { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.7
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `blocked_apps` WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final BlockedAppEntity entity) {
                statement.bindLong(1, entity.getId());
            }
        };
        this.__deletionAdapterOfBlockedKeywordEntity = new EntityDeletionOrUpdateAdapter<BlockedKeywordEntity>(__db) { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.8
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `blocked_keywords` WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final BlockedKeywordEntity entity) {
                statement.bindLong(1, entity.getId());
            }
        };
        this.__deletionAdapterOfScheduleRuleEntity = new EntityDeletionOrUpdateAdapter<ScheduleRuleEntity>(__db) { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.9
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "DELETE FROM `schedule_rules` WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final ScheduleRuleEntity entity) {
                statement.bindLong(1, entity.getId());
            }
        };
        this.__updateAdapterOfBlockedSiteEntity = new EntityDeletionOrUpdateAdapter<BlockedSiteEntity>(__db) { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.10
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `blocked_sites` SET `id` = ?,`domain` = ?,`category` = ?,`enabled` = ?,`includeSubdomains` = ?,`forceLocked` = ?,`hardBlockUntilMs` = ?,`dailyLimitMinutes` = ?,`usedMinutesToday` = ?,`blockedHits` = ?,`createdAt` = ? WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, BlockedSiteEntity blockedSiteEntity) {
                supportSQLiteStatement.bindLong(1, blockedSiteEntity.getId());
                supportSQLiteStatement.bindString(2, blockedSiteEntity.getDomain());
                supportSQLiteStatement.bindString(3, blockedSiteEntity.getCategory());
                supportSQLiteStatement.bindLong(4, blockedSiteEntity.getEnabled() ? 1L : 0L);
                supportSQLiteStatement.bindLong(5, blockedSiteEntity.getIncludeSubdomains() ? 1L : 0L);
                supportSQLiteStatement.bindLong(6, blockedSiteEntity.getForceLocked() ? 1L : 0L);
                supportSQLiteStatement.bindLong(7, blockedSiteEntity.getHardBlockUntilMs());
                supportSQLiteStatement.bindLong(8, blockedSiteEntity.getDailyLimitMinutes());
                supportSQLiteStatement.bindLong(9, blockedSiteEntity.getUsedMinutesToday());
                supportSQLiteStatement.bindLong(10, blockedSiteEntity.getBlockedHits());
                supportSQLiteStatement.bindLong(11, blockedSiteEntity.getCreatedAt());
                supportSQLiteStatement.bindLong(12, blockedSiteEntity.getId());
            }
        };
        this.__updateAdapterOfBlockedAppEntity = new EntityDeletionOrUpdateAdapter<BlockedAppEntity>(__db) { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.11
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `blocked_apps` SET `id` = ?,`name` = ?,`packageName` = ?,`category` = ?,`enabled` = ?,`forceLocked` = ?,`hardBlockUntilMs` = ?,`dailyLimitMinutes` = ?,`usedMinutesToday` = ?,`blockedLaunches` = ? WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, BlockedAppEntity blockedAppEntity) {
                supportSQLiteStatement.bindLong(1, blockedAppEntity.getId());
                supportSQLiteStatement.bindString(2, blockedAppEntity.getName());
                supportSQLiteStatement.bindString(3, blockedAppEntity.getPackageName());
                supportSQLiteStatement.bindString(4, blockedAppEntity.getCategory());
                supportSQLiteStatement.bindLong(5, blockedAppEntity.getEnabled() ? 1L : 0L);
                supportSQLiteStatement.bindLong(6, blockedAppEntity.getForceLocked() ? 1L : 0L);
                supportSQLiteStatement.bindLong(7, blockedAppEntity.getHardBlockUntilMs());
                supportSQLiteStatement.bindLong(8, blockedAppEntity.getDailyLimitMinutes());
                supportSQLiteStatement.bindLong(9, blockedAppEntity.getUsedMinutesToday());
                supportSQLiteStatement.bindLong(10, blockedAppEntity.getBlockedLaunches());
                supportSQLiteStatement.bindLong(11, blockedAppEntity.getId());
            }
        };
        this.__updateAdapterOfBlockedKeywordEntity = new EntityDeletionOrUpdateAdapter<BlockedKeywordEntity>(__db) { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.12
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `blocked_keywords` SET `id` = ?,`keyword` = ?,`enabled` = ?,`forceLocked` = ?,`matchedHits` = ? WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, BlockedKeywordEntity blockedKeywordEntity) {
                supportSQLiteStatement.bindLong(1, blockedKeywordEntity.getId());
                supportSQLiteStatement.bindString(2, blockedKeywordEntity.getKeyword());
                supportSQLiteStatement.bindLong(3, blockedKeywordEntity.getEnabled() ? 1L : 0L);
                supportSQLiteStatement.bindLong(4, blockedKeywordEntity.getForceLocked() ? 1L : 0L);
                supportSQLiteStatement.bindLong(5, blockedKeywordEntity.getMatchedHits());
                supportSQLiteStatement.bindLong(6, blockedKeywordEntity.getId());
            }
        };
        this.__updateAdapterOfScheduleRuleEntity = new EntityDeletionOrUpdateAdapter<ScheduleRuleEntity>(__db) { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.13
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE OR ABORT `schedule_rules` SET `id` = ?,`name` = ?,`enabled` = ?,`daysCsv` = ?,`startTime` = ?,`endTime` = ?,`categoriesCsv` = ?,`customDomainsCsv` = ? WHERE `id` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, ScheduleRuleEntity scheduleRuleEntity) {
                supportSQLiteStatement.bindLong(1, scheduleRuleEntity.getId());
                supportSQLiteStatement.bindString(2, scheduleRuleEntity.getName());
                supportSQLiteStatement.bindLong(3, scheduleRuleEntity.getEnabled() ? 1L : 0L);
                supportSQLiteStatement.bindString(4, scheduleRuleEntity.getDaysCsv());
                supportSQLiteStatement.bindString(5, scheduleRuleEntity.getStartTime());
                supportSQLiteStatement.bindString(6, scheduleRuleEntity.getEndTime());
                supportSQLiteStatement.bindString(7, scheduleRuleEntity.getCategoriesCsv());
                supportSQLiteStatement.bindString(8, scheduleRuleEntity.getCustomDomainsCsv());
                supportSQLiteStatement.bindLong(9, scheduleRuleEntity.getId());
            }
        };
        this.__preparedStmtOfIncrementHitCount = new SharedSQLiteStatement(__db) { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.14
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE blocked_sites SET blockedHits = blockedHits + 1 WHERE domain = ?";
            }
        };
        this.__preparedStmtOfIncrementAppHitCount = new SharedSQLiteStatement(__db) { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.15
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE blocked_apps SET blockedLaunches = blockedLaunches + 1 WHERE packageName = ?";
            }
        };
        this.__preparedStmtOfUpdateAppUsageMinutes = new SharedSQLiteStatement(__db) { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.16
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE blocked_apps SET usedMinutesToday = ? WHERE packageName = ?";
            }
        };
        this.__preparedStmtOfResetDailySiteUsage = new SharedSQLiteStatement(__db) { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.17
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE blocked_sites SET usedMinutesToday = 0";
            }
        };
        this.__preparedStmtOfResetDailyAppUsage = new SharedSQLiteStatement(__db) { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.18
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE blocked_apps SET usedMinutesToday = 0";
            }
        };
        this.__preparedStmtOfIncrementKeywordHitCount = new SharedSQLiteStatement(__db) { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.19
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE blocked_keywords SET matchedHits = matchedHits + 1 WHERE keyword = ?";
            }
        };
        this.__preparedStmtOfClearLogs = new SharedSQLiteStatement(__db) { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.20
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM dns_logs";
            }
        };
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object insertSite(final BlockedSiteEntity site, final Continuation<? super Long> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Long>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.21
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Long call() throws Exception {
                BlockedSiteDao_Impl.this.__db.beginTransaction();
                try {
                    Long _result = Long.valueOf(BlockedSiteDao_Impl.this.__insertionAdapterOfBlockedSiteEntity.insertAndReturnId(site));
                    BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                    return _result;
                } finally {
                    BlockedSiteDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object insertAllSites(final List<BlockedSiteEntity> sites, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.22
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                BlockedSiteDao_Impl.this.__db.beginTransaction();
                try {
                    BlockedSiteDao_Impl.this.__insertionAdapterOfBlockedSiteEntity.insert((Iterable) sites);
                    BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    BlockedSiteDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object insertApp(final BlockedAppEntity app, final Continuation<? super Long> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Long>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.23
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Long call() throws Exception {
                BlockedSiteDao_Impl.this.__db.beginTransaction();
                try {
                    Long _result = Long.valueOf(BlockedSiteDao_Impl.this.__insertionAdapterOfBlockedAppEntity.insertAndReturnId(app));
                    BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                    return _result;
                } finally {
                    BlockedSiteDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object insertAllApps(final List<BlockedAppEntity> apps, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.24
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                BlockedSiteDao_Impl.this.__db.beginTransaction();
                try {
                    BlockedSiteDao_Impl.this.__insertionAdapterOfBlockedAppEntity.insert((Iterable) apps);
                    BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    BlockedSiteDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object insertKeyword(final BlockedKeywordEntity keyword, final Continuation<? super Long> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Long>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.25
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Long call() throws Exception {
                BlockedSiteDao_Impl.this.__db.beginTransaction();
                try {
                    Long _result = Long.valueOf(BlockedSiteDao_Impl.this.__insertionAdapterOfBlockedKeywordEntity.insertAndReturnId(keyword));
                    BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                    return _result;
                } finally {
                    BlockedSiteDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object insertAllKeywords(final List<BlockedKeywordEntity> keywords, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.26
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                BlockedSiteDao_Impl.this.__db.beginTransaction();
                try {
                    BlockedSiteDao_Impl.this.__insertionAdapterOfBlockedKeywordEntity.insert((Iterable) keywords);
                    BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    BlockedSiteDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object insertSchedule(final ScheduleRuleEntity rule, final Continuation<? super Long> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Long>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.27
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Long call() throws Exception {
                BlockedSiteDao_Impl.this.__db.beginTransaction();
                try {
                    Long _result = Long.valueOf(BlockedSiteDao_Impl.this.__insertionAdapterOfScheduleRuleEntity.insertAndReturnId(rule));
                    BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                    return _result;
                } finally {
                    BlockedSiteDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object insertSchedules(final List<ScheduleRuleEntity> rules, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.28
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                BlockedSiteDao_Impl.this.__db.beginTransaction();
                try {
                    BlockedSiteDao_Impl.this.__insertionAdapterOfScheduleRuleEntity.insert((Iterable) rules);
                    BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    BlockedSiteDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object insertLog(final DnsLogEntity entry, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.29
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                BlockedSiteDao_Impl.this.__db.beginTransaction();
                try {
                    BlockedSiteDao_Impl.this.__insertionAdapterOfDnsLogEntity.insert(entry);
                    BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    BlockedSiteDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object deleteSite(final BlockedSiteEntity site, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.30
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                BlockedSiteDao_Impl.this.__db.beginTransaction();
                try {
                    BlockedSiteDao_Impl.this.__deletionAdapterOfBlockedSiteEntity.handle(site);
                    BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    BlockedSiteDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object deleteApp(final BlockedAppEntity app, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.31
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                BlockedSiteDao_Impl.this.__db.beginTransaction();
                try {
                    BlockedSiteDao_Impl.this.__deletionAdapterOfBlockedAppEntity.handle(app);
                    BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    BlockedSiteDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object deleteKeyword(final BlockedKeywordEntity keyword, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.32
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                BlockedSiteDao_Impl.this.__db.beginTransaction();
                try {
                    BlockedSiteDao_Impl.this.__deletionAdapterOfBlockedKeywordEntity.handle(keyword);
                    BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    BlockedSiteDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object deleteSchedule(final ScheduleRuleEntity rule, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.33
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                BlockedSiteDao_Impl.this.__db.beginTransaction();
                try {
                    BlockedSiteDao_Impl.this.__deletionAdapterOfScheduleRuleEntity.handle(rule);
                    BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    BlockedSiteDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object updateSite(final BlockedSiteEntity site, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.34
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                BlockedSiteDao_Impl.this.__db.beginTransaction();
                try {
                    BlockedSiteDao_Impl.this.__updateAdapterOfBlockedSiteEntity.handle(site);
                    BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    BlockedSiteDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object updateAllSites(final List<BlockedSiteEntity> sites, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.35
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                BlockedSiteDao_Impl.this.__db.beginTransaction();
                try {
                    BlockedSiteDao_Impl.this.__updateAdapterOfBlockedSiteEntity.handleMultiple(sites);
                    BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    BlockedSiteDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object updateApp(final BlockedAppEntity app, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.36
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                BlockedSiteDao_Impl.this.__db.beginTransaction();
                try {
                    BlockedSiteDao_Impl.this.__updateAdapterOfBlockedAppEntity.handle(app);
                    BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    BlockedSiteDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object updateKeyword(final BlockedKeywordEntity keyword, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.37
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                BlockedSiteDao_Impl.this.__db.beginTransaction();
                try {
                    BlockedSiteDao_Impl.this.__updateAdapterOfBlockedKeywordEntity.handle(keyword);
                    BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    BlockedSiteDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object updateAllKeywords(final List<BlockedKeywordEntity> keywords, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.38
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                BlockedSiteDao_Impl.this.__db.beginTransaction();
                try {
                    BlockedSiteDao_Impl.this.__updateAdapterOfBlockedKeywordEntity.handleMultiple(keywords);
                    BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    BlockedSiteDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object updateSchedule(final ScheduleRuleEntity rule, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.39
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                BlockedSiteDao_Impl.this.__db.beginTransaction();
                try {
                    BlockedSiteDao_Impl.this.__updateAdapterOfScheduleRuleEntity.handle(rule);
                    BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    BlockedSiteDao_Impl.this.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object incrementHitCount(final String domain, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.40
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = BlockedSiteDao_Impl.this.__preparedStmtOfIncrementHitCount.acquire();
                _stmt.bindString(1, domain);
                try {
                    BlockedSiteDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        BlockedSiteDao_Impl.this.__db.endTransaction();
                        BlockedSiteDao_Impl.this.__preparedStmtOfIncrementHitCount.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        BlockedSiteDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    BlockedSiteDao_Impl.this.__preparedStmtOfIncrementHitCount.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object incrementAppHitCount(final String packageName, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.41
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = BlockedSiteDao_Impl.this.__preparedStmtOfIncrementAppHitCount.acquire();
                _stmt.bindString(1, packageName);
                try {
                    BlockedSiteDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        BlockedSiteDao_Impl.this.__db.endTransaction();
                        BlockedSiteDao_Impl.this.__preparedStmtOfIncrementAppHitCount.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        BlockedSiteDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    BlockedSiteDao_Impl.this.__preparedStmtOfIncrementAppHitCount.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object updateAppUsageMinutes(final String packageName, final int minutes, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.42
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = BlockedSiteDao_Impl.this.__preparedStmtOfUpdateAppUsageMinutes.acquire();
                _stmt.bindLong(1, minutes);
                _stmt.bindString(2, packageName);
                try {
                    BlockedSiteDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        BlockedSiteDao_Impl.this.__db.endTransaction();
                        BlockedSiteDao_Impl.this.__preparedStmtOfUpdateAppUsageMinutes.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        BlockedSiteDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    BlockedSiteDao_Impl.this.__preparedStmtOfUpdateAppUsageMinutes.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object resetDailySiteUsage(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.43
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = BlockedSiteDao_Impl.this.__preparedStmtOfResetDailySiteUsage.acquire();
                try {
                    BlockedSiteDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        BlockedSiteDao_Impl.this.__db.endTransaction();
                        BlockedSiteDao_Impl.this.__preparedStmtOfResetDailySiteUsage.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        BlockedSiteDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    BlockedSiteDao_Impl.this.__preparedStmtOfResetDailySiteUsage.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object resetDailyAppUsage(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.44
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = BlockedSiteDao_Impl.this.__preparedStmtOfResetDailyAppUsage.acquire();
                try {
                    BlockedSiteDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        BlockedSiteDao_Impl.this.__db.endTransaction();
                        BlockedSiteDao_Impl.this.__preparedStmtOfResetDailyAppUsage.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        BlockedSiteDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    BlockedSiteDao_Impl.this.__preparedStmtOfResetDailyAppUsage.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object incrementKeywordHitCount(final String keyword, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.45
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = BlockedSiteDao_Impl.this.__preparedStmtOfIncrementKeywordHitCount.acquire();
                _stmt.bindString(1, keyword);
                try {
                    BlockedSiteDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        BlockedSiteDao_Impl.this.__db.endTransaction();
                        BlockedSiteDao_Impl.this.__preparedStmtOfIncrementKeywordHitCount.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        BlockedSiteDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    BlockedSiteDao_Impl.this.__preparedStmtOfIncrementKeywordHitCount.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object clearLogs(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.46
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = BlockedSiteDao_Impl.this.__preparedStmtOfClearLogs.acquire();
                try {
                    BlockedSiteDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        BlockedSiteDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        BlockedSiteDao_Impl.this.__db.endTransaction();
                        BlockedSiteDao_Impl.this.__preparedStmtOfClearLogs.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        BlockedSiteDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    BlockedSiteDao_Impl.this.__preparedStmtOfClearLogs.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Flow<List<BlockedSiteEntity>> observeAllSites() {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM blocked_sites ORDER BY createdAt DESC", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"blocked_sites"}, new Callable<List<BlockedSiteEntity>>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.47
            @Override // java.util.concurrent.Callable
            public List<BlockedSiteEntity> call() throws Exception {
                boolean z = false;
                Cursor _cursor = DBUtil.query(BlockedSiteDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfDomain = CursorUtil.getColumnIndexOrThrow(_cursor, "domain");
                    int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
                    int _cursorIndexOfEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "enabled");
                    int _cursorIndexOfIncludeSubdomains = CursorUtil.getColumnIndexOrThrow(_cursor, "includeSubdomains");
                    int _cursorIndexOfForceLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "forceLocked");
                    int _cursorIndexOfHardBlockUntilMs = CursorUtil.getColumnIndexOrThrow(_cursor, "hardBlockUntilMs");
                    int _cursorIndexOfDailyLimitMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "dailyLimitMinutes");
                    int _cursorIndexOfUsedMinutesToday = CursorUtil.getColumnIndexOrThrow(_cursor, "usedMinutesToday");
                    int _cursorIndexOfBlockedHits = CursorUtil.getColumnIndexOrThrow(_cursor, "blockedHits");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
                    List<BlockedSiteEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        long _tmpId = _cursor.getLong(_cursorIndexOfId);
                        String _tmpDomain = _cursor.getString(_cursorIndexOfDomain);
                        String _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
                        int _tmp = _cursor.getInt(_cursorIndexOfEnabled);
                        boolean _tmpEnabled = _tmp != 0 ? true : z;
                        int _tmp_1 = _cursor.getInt(_cursorIndexOfIncludeSubdomains);
                        boolean _tmpIncludeSubdomains = _tmp_1 != 0 ? true : z;
                        int _tmp_2 = _cursor.getInt(_cursorIndexOfForceLocked);
                        boolean _tmpForceLocked = _tmp_2 != 0 ? true : z;
                        long _tmpHardBlockUntilMs = _cursor.getLong(_cursorIndexOfHardBlockUntilMs);
                        int _tmpDailyLimitMinutes = _cursor.getInt(_cursorIndexOfDailyLimitMinutes);
                        int _tmpUsedMinutesToday = _cursor.getInt(_cursorIndexOfUsedMinutesToday);
                        long _tmpBlockedHits = _cursor.getLong(_cursorIndexOfBlockedHits);
                        long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                        BlockedSiteEntity _item = new BlockedSiteEntity(_tmpId, _tmpDomain, _tmpCategory, _tmpEnabled, _tmpIncludeSubdomains, _tmpForceLocked, _tmpHardBlockUntilMs, _tmpDailyLimitMinutes, _tmpUsedMinutesToday, _tmpBlockedHits, _tmpCreatedAt);
                        _result.add(_item);
                        z = false;
                    }
                    _cursor.close();
                    return _result;
                } catch (Throwable th) {
                    _cursor.close();
                    throw th;
                }
            }

            protected void finalize() {
                _statement.release();
            }
        });
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object getAllSitesOnce(final Continuation<? super List<BlockedSiteEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM blocked_sites", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<BlockedSiteEntity>>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.48
            @Override // java.util.concurrent.Callable
            public List<BlockedSiteEntity> call() throws Exception {
                boolean z = false;
                Cursor _cursor = DBUtil.query(BlockedSiteDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfDomain = CursorUtil.getColumnIndexOrThrow(_cursor, "domain");
                    int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
                    int _cursorIndexOfEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "enabled");
                    int _cursorIndexOfIncludeSubdomains = CursorUtil.getColumnIndexOrThrow(_cursor, "includeSubdomains");
                    int _cursorIndexOfForceLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "forceLocked");
                    int _cursorIndexOfHardBlockUntilMs = CursorUtil.getColumnIndexOrThrow(_cursor, "hardBlockUntilMs");
                    int _cursorIndexOfDailyLimitMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "dailyLimitMinutes");
                    int _cursorIndexOfUsedMinutesToday = CursorUtil.getColumnIndexOrThrow(_cursor, "usedMinutesToday");
                    int _cursorIndexOfBlockedHits = CursorUtil.getColumnIndexOrThrow(_cursor, "blockedHits");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
                    List<BlockedSiteEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        long _tmpId = _cursor.getLong(_cursorIndexOfId);
                        String _tmpDomain = _cursor.getString(_cursorIndexOfDomain);
                        String _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
                        int _tmp = _cursor.getInt(_cursorIndexOfEnabled);
                        boolean _tmpEnabled = _tmp != 0 ? true : z;
                        int _tmp_1 = _cursor.getInt(_cursorIndexOfIncludeSubdomains);
                        boolean _tmpIncludeSubdomains = _tmp_1 != 0 ? true : z;
                        int _tmp_2 = _cursor.getInt(_cursorIndexOfForceLocked);
                        boolean _tmpForceLocked = _tmp_2 != 0 ? true : z;
                        long _tmpHardBlockUntilMs = _cursor.getLong(_cursorIndexOfHardBlockUntilMs);
                        int _tmpDailyLimitMinutes = _cursor.getInt(_cursorIndexOfDailyLimitMinutes);
                        int _tmpUsedMinutesToday = _cursor.getInt(_cursorIndexOfUsedMinutesToday);
                        long _tmpBlockedHits = _cursor.getLong(_cursorIndexOfBlockedHits);
                        long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                        BlockedSiteEntity _item = new BlockedSiteEntity(_tmpId, _tmpDomain, _tmpCategory, _tmpEnabled, _tmpIncludeSubdomains, _tmpForceLocked, _tmpHardBlockUntilMs, _tmpDailyLimitMinutes, _tmpUsedMinutesToday, _tmpBlockedHits, _tmpCreatedAt);
                        _result.add(_item);
                        z = false;
                    }
                    _cursor.close();
                    _statement.release();
                    return _result;
                } catch (Throwable th) {
                    _cursor.close();
                    _statement.release();
                    throw th;
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object getEnabledSites(final Continuation<? super List<BlockedSiteEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM blocked_sites WHERE enabled = 1", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<BlockedSiteEntity>>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.49
            @Override // java.util.concurrent.Callable
            public List<BlockedSiteEntity> call() throws Exception {
                boolean z = false;
                Cursor _cursor = DBUtil.query(BlockedSiteDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfDomain = CursorUtil.getColumnIndexOrThrow(_cursor, "domain");
                    int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
                    int _cursorIndexOfEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "enabled");
                    int _cursorIndexOfIncludeSubdomains = CursorUtil.getColumnIndexOrThrow(_cursor, "includeSubdomains");
                    int _cursorIndexOfForceLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "forceLocked");
                    int _cursorIndexOfHardBlockUntilMs = CursorUtil.getColumnIndexOrThrow(_cursor, "hardBlockUntilMs");
                    int _cursorIndexOfDailyLimitMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "dailyLimitMinutes");
                    int _cursorIndexOfUsedMinutesToday = CursorUtil.getColumnIndexOrThrow(_cursor, "usedMinutesToday");
                    int _cursorIndexOfBlockedHits = CursorUtil.getColumnIndexOrThrow(_cursor, "blockedHits");
                    int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
                    List<BlockedSiteEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        long _tmpId = _cursor.getLong(_cursorIndexOfId);
                        String _tmpDomain = _cursor.getString(_cursorIndexOfDomain);
                        String _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
                        int _tmp = _cursor.getInt(_cursorIndexOfEnabled);
                        boolean _tmpEnabled = _tmp != 0 ? true : z;
                        int _tmp_1 = _cursor.getInt(_cursorIndexOfIncludeSubdomains);
                        boolean _tmpIncludeSubdomains = _tmp_1 != 0 ? true : z;
                        int _tmp_2 = _cursor.getInt(_cursorIndexOfForceLocked);
                        boolean _tmpForceLocked = _tmp_2 != 0 ? true : z;
                        long _tmpHardBlockUntilMs = _cursor.getLong(_cursorIndexOfHardBlockUntilMs);
                        int _tmpDailyLimitMinutes = _cursor.getInt(_cursorIndexOfDailyLimitMinutes);
                        int _tmpUsedMinutesToday = _cursor.getInt(_cursorIndexOfUsedMinutesToday);
                        long _tmpBlockedHits = _cursor.getLong(_cursorIndexOfBlockedHits);
                        long _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
                        BlockedSiteEntity _item = new BlockedSiteEntity(_tmpId, _tmpDomain, _tmpCategory, _tmpEnabled, _tmpIncludeSubdomains, _tmpForceLocked, _tmpHardBlockUntilMs, _tmpDailyLimitMinutes, _tmpUsedMinutesToday, _tmpBlockedHits, _tmpCreatedAt);
                        _result.add(_item);
                        z = false;
                    }
                    _cursor.close();
                    _statement.release();
                    return _result;
                } catch (Throwable th) {
                    _cursor.close();
                    _statement.release();
                    throw th;
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Flow<List<BlockedAppEntity>> observeAllApps() {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM blocked_apps ORDER BY name ASC", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"blocked_apps"}, new Callable<List<BlockedAppEntity>>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.50
            @Override // java.util.concurrent.Callable
            public List<BlockedAppEntity> call() throws Exception {
                Cursor _cursor = DBUtil.query(BlockedSiteDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, HintConstants.AUTOFILL_HINT_NAME);
                    int _cursorIndexOfPackageName = CursorUtil.getColumnIndexOrThrow(_cursor, "packageName");
                    int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
                    int _cursorIndexOfEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "enabled");
                    int _cursorIndexOfForceLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "forceLocked");
                    int _cursorIndexOfHardBlockUntilMs = CursorUtil.getColumnIndexOrThrow(_cursor, "hardBlockUntilMs");
                    int _cursorIndexOfDailyLimitMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "dailyLimitMinutes");
                    int _cursorIndexOfUsedMinutesToday = CursorUtil.getColumnIndexOrThrow(_cursor, "usedMinutesToday");
                    int _cursorIndexOfBlockedLaunches = CursorUtil.getColumnIndexOrThrow(_cursor, "blockedLaunches");
                    List<BlockedAppEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        long _tmpId = _cursor.getLong(_cursorIndexOfId);
                        String _tmpName = _cursor.getString(_cursorIndexOfName);
                        String _tmpPackageName = _cursor.getString(_cursorIndexOfPackageName);
                        String _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
                        int _tmp = _cursor.getInt(_cursorIndexOfEnabled);
                        boolean _tmpEnabled = _tmp != 0;
                        int _tmp_1 = _cursor.getInt(_cursorIndexOfForceLocked);
                        boolean _tmpForceLocked = _tmp_1 != 0;
                        long _tmpHardBlockUntilMs = _cursor.getLong(_cursorIndexOfHardBlockUntilMs);
                        int _tmpDailyLimitMinutes = _cursor.getInt(_cursorIndexOfDailyLimitMinutes);
                        int _tmpUsedMinutesToday = _cursor.getInt(_cursorIndexOfUsedMinutesToday);
                        long _tmpBlockedLaunches = _cursor.getLong(_cursorIndexOfBlockedLaunches);
                        BlockedAppEntity _item = new BlockedAppEntity(_tmpId, _tmpName, _tmpPackageName, _tmpCategory, _tmpEnabled, _tmpForceLocked, _tmpHardBlockUntilMs, _tmpDailyLimitMinutes, _tmpUsedMinutesToday, _tmpBlockedLaunches);
                        _result.add(_item);
                    }
                    _cursor.close();
                    return _result;
                } catch (Throwable th) {
                    _cursor.close();
                    throw th;
                }
            }

            protected void finalize() {
                _statement.release();
            }
        });
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object getEnabledAppByPackage(final String packageName, final Continuation<? super BlockedAppEntity> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM blocked_apps WHERE enabled = 1 AND packageName = ? LIMIT 1", 1);
        _statement.bindString(1, packageName);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<BlockedAppEntity>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.51
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public BlockedAppEntity call() throws Exception {
                BlockedAppEntity _result;
                Cursor _cursor = DBUtil.query(BlockedSiteDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, HintConstants.AUTOFILL_HINT_NAME);
                    int _cursorIndexOfPackageName = CursorUtil.getColumnIndexOrThrow(_cursor, "packageName");
                    int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
                    int _cursorIndexOfEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "enabled");
                    int _cursorIndexOfForceLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "forceLocked");
                    int _cursorIndexOfHardBlockUntilMs = CursorUtil.getColumnIndexOrThrow(_cursor, "hardBlockUntilMs");
                    int _cursorIndexOfDailyLimitMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "dailyLimitMinutes");
                    int _cursorIndexOfUsedMinutesToday = CursorUtil.getColumnIndexOrThrow(_cursor, "usedMinutesToday");
                    int _cursorIndexOfBlockedLaunches = CursorUtil.getColumnIndexOrThrow(_cursor, "blockedLaunches");
                    if (_cursor.moveToFirst()) {
                        long _tmpId = _cursor.getLong(_cursorIndexOfId);
                        String _tmpName = _cursor.getString(_cursorIndexOfName);
                        String _tmpPackageName = _cursor.getString(_cursorIndexOfPackageName);
                        String _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
                        int _tmp = _cursor.getInt(_cursorIndexOfEnabled);
                        boolean _tmpEnabled = _tmp != 0;
                        int _tmp_1 = _cursor.getInt(_cursorIndexOfForceLocked);
                        boolean _tmpForceLocked = _tmp_1 != 0;
                        long _tmpHardBlockUntilMs = _cursor.getLong(_cursorIndexOfHardBlockUntilMs);
                        int _tmpDailyLimitMinutes = _cursor.getInt(_cursorIndexOfDailyLimitMinutes);
                        int _tmpUsedMinutesToday = _cursor.getInt(_cursorIndexOfUsedMinutesToday);
                        long _tmpBlockedLaunches = _cursor.getLong(_cursorIndexOfBlockedLaunches);
                        _result = new BlockedAppEntity(_tmpId, _tmpName, _tmpPackageName, _tmpCategory, _tmpEnabled, _tmpForceLocked, _tmpHardBlockUntilMs, _tmpDailyLimitMinutes, _tmpUsedMinutesToday, _tmpBlockedLaunches);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _cursor.close();
                    _statement.release();
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Flow<List<BlockedKeywordEntity>> observeAllKeywords() {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM blocked_keywords ORDER BY id DESC", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"blocked_keywords"}, new Callable<List<BlockedKeywordEntity>>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.52
            @Override // java.util.concurrent.Callable
            public List<BlockedKeywordEntity> call() throws Exception {
                Cursor _cursor = DBUtil.query(BlockedSiteDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfKeyword = CursorUtil.getColumnIndexOrThrow(_cursor, "keyword");
                    int _cursorIndexOfEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "enabled");
                    int _cursorIndexOfForceLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "forceLocked");
                    int _cursorIndexOfMatchedHits = CursorUtil.getColumnIndexOrThrow(_cursor, "matchedHits");
                    List<BlockedKeywordEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        long _tmpId = _cursor.getLong(_cursorIndexOfId);
                        String _tmpKeyword = _cursor.getString(_cursorIndexOfKeyword);
                        int _tmp = _cursor.getInt(_cursorIndexOfEnabled);
                        boolean _tmpEnabled = _tmp != 0;
                        int _tmp_1 = _cursor.getInt(_cursorIndexOfForceLocked);
                        boolean _tmpForceLocked = _tmp_1 != 0;
                        long _tmpMatchedHits = _cursor.getLong(_cursorIndexOfMatchedHits);
                        BlockedKeywordEntity _item = new BlockedKeywordEntity(_tmpId, _tmpKeyword, _tmpEnabled, _tmpForceLocked, _tmpMatchedHits);
                        _result.add(_item);
                    }
                    _cursor.close();
                    return _result;
                } catch (Throwable th) {
                    _cursor.close();
                    throw th;
                }
            }

            protected void finalize() {
                _statement.release();
            }
        });
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object getEnabledKeywords(final Continuation<? super List<BlockedKeywordEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM blocked_keywords WHERE enabled = 1", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<BlockedKeywordEntity>>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.53
            @Override // java.util.concurrent.Callable
            public List<BlockedKeywordEntity> call() throws Exception {
                Cursor _cursor = DBUtil.query(BlockedSiteDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfKeyword = CursorUtil.getColumnIndexOrThrow(_cursor, "keyword");
                    int _cursorIndexOfEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "enabled");
                    int _cursorIndexOfForceLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "forceLocked");
                    int _cursorIndexOfMatchedHits = CursorUtil.getColumnIndexOrThrow(_cursor, "matchedHits");
                    List<BlockedKeywordEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        long _tmpId = _cursor.getLong(_cursorIndexOfId);
                        String _tmpKeyword = _cursor.getString(_cursorIndexOfKeyword);
                        int _tmp = _cursor.getInt(_cursorIndexOfEnabled);
                        boolean _tmpEnabled = _tmp != 0;
                        int _tmp_1 = _cursor.getInt(_cursorIndexOfForceLocked);
                        boolean _tmpForceLocked = _tmp_1 != 0;
                        long _tmpMatchedHits = _cursor.getLong(_cursorIndexOfMatchedHits);
                        BlockedKeywordEntity _item = new BlockedKeywordEntity(_tmpId, _tmpKeyword, _tmpEnabled, _tmpForceLocked, _tmpMatchedHits);
                        _result.add(_item);
                    }
                    _cursor.close();
                    _statement.release();
                    return _result;
                } catch (Throwable th) {
                    _cursor.close();
                    _statement.release();
                    throw th;
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Flow<List<ScheduleRuleEntity>> observeSchedules() {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM schedule_rules ORDER BY id ASC", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"schedule_rules"}, new Callable<List<ScheduleRuleEntity>>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.54
            @Override // java.util.concurrent.Callable
            public List<ScheduleRuleEntity> call() throws Exception {
                Cursor _cursor = DBUtil.query(BlockedSiteDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, HintConstants.AUTOFILL_HINT_NAME);
                    int _cursorIndexOfEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "enabled");
                    int _cursorIndexOfDaysCsv = CursorUtil.getColumnIndexOrThrow(_cursor, "daysCsv");
                    int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
                    int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
                    int _cursorIndexOfCategoriesCsv = CursorUtil.getColumnIndexOrThrow(_cursor, "categoriesCsv");
                    int _cursorIndexOfCustomDomainsCsv = CursorUtil.getColumnIndexOrThrow(_cursor, "customDomainsCsv");
                    List<ScheduleRuleEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        long _tmpId = _cursor.getLong(_cursorIndexOfId);
                        String _tmpName = _cursor.getString(_cursorIndexOfName);
                        int _tmp = _cursor.getInt(_cursorIndexOfEnabled);
                        boolean _tmpEnabled = _tmp != 0;
                        String _tmpDaysCsv = _cursor.getString(_cursorIndexOfDaysCsv);
                        String _tmpStartTime = _cursor.getString(_cursorIndexOfStartTime);
                        String _tmpEndTime = _cursor.getString(_cursorIndexOfEndTime);
                        String _tmpCategoriesCsv = _cursor.getString(_cursorIndexOfCategoriesCsv);
                        String _tmpCustomDomainsCsv = _cursor.getString(_cursorIndexOfCustomDomainsCsv);
                        ScheduleRuleEntity _item = new ScheduleRuleEntity(_tmpId, _tmpName, _tmpEnabled, _tmpDaysCsv, _tmpStartTime, _tmpEndTime, _tmpCategoriesCsv, _tmpCustomDomainsCsv);
                        _result.add(_item);
                    }
                    _cursor.close();
                    return _result;
                } catch (Throwable th) {
                    _cursor.close();
                    throw th;
                }
            }

            protected void finalize() {
                _statement.release();
            }
        });
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Object getEnabledSchedules(final Continuation<? super List<ScheduleRuleEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM schedule_rules WHERE enabled = 1", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<ScheduleRuleEntity>>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.55
            @Override // java.util.concurrent.Callable
            public List<ScheduleRuleEntity> call() throws Exception {
                Cursor _cursor = DBUtil.query(BlockedSiteDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, HintConstants.AUTOFILL_HINT_NAME);
                    int _cursorIndexOfEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "enabled");
                    int _cursorIndexOfDaysCsv = CursorUtil.getColumnIndexOrThrow(_cursor, "daysCsv");
                    int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
                    int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
                    int _cursorIndexOfCategoriesCsv = CursorUtil.getColumnIndexOrThrow(_cursor, "categoriesCsv");
                    int _cursorIndexOfCustomDomainsCsv = CursorUtil.getColumnIndexOrThrow(_cursor, "customDomainsCsv");
                    List<ScheduleRuleEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        long _tmpId = _cursor.getLong(_cursorIndexOfId);
                        String _tmpName = _cursor.getString(_cursorIndexOfName);
                        int _tmp = _cursor.getInt(_cursorIndexOfEnabled);
                        boolean _tmpEnabled = _tmp != 0;
                        String _tmpDaysCsv = _cursor.getString(_cursorIndexOfDaysCsv);
                        String _tmpStartTime = _cursor.getString(_cursorIndexOfStartTime);
                        String _tmpEndTime = _cursor.getString(_cursorIndexOfEndTime);
                        String _tmpCategoriesCsv = _cursor.getString(_cursorIndexOfCategoriesCsv);
                        String _tmpCustomDomainsCsv = _cursor.getString(_cursorIndexOfCustomDomainsCsv);
                        ScheduleRuleEntity _item = new ScheduleRuleEntity(_tmpId, _tmpName, _tmpEnabled, _tmpDaysCsv, _tmpStartTime, _tmpEndTime, _tmpCategoriesCsv, _tmpCustomDomainsCsv);
                        _result.add(_item);
                    }
                    _cursor.close();
                    _statement.release();
                    return _result;
                } catch (Throwable th) {
                    _cursor.close();
                    _statement.release();
                    throw th;
                }
            }
        }, $completion);
    }

    @Override // com.siteshield.blocker.data.BlockedSiteDao
    public Flow<List<DnsLogEntity>> observeRecentLogs() {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM dns_logs ORDER BY timestamp DESC LIMIT 120", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"dns_logs"}, new Callable<List<DnsLogEntity>>() { // from class: com.siteshield.blocker.data.BlockedSiteDao_Impl.56
            @Override // java.util.concurrent.Callable
            public List<DnsLogEntity> call() throws Exception {
                String _tmpMatchedRule;
                Cursor _cursor = DBUtil.query(BlockedSiteDao_Impl.this.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfDomain = CursorUtil.getColumnIndexOrThrow(_cursor, "domain");
                    int _cursorIndexOfBlocked = CursorUtil.getColumnIndexOrThrow(_cursor, "blocked");
                    int _cursorIndexOfMatchedRule = CursorUtil.getColumnIndexOrThrow(_cursor, "matchedRule");
                    int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
                    List<DnsLogEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        long _tmpId = _cursor.getLong(_cursorIndexOfId);
                        String _tmpDomain = _cursor.getString(_cursorIndexOfDomain);
                        int _tmp = _cursor.getInt(_cursorIndexOfBlocked);
                        boolean _tmpBlocked = _tmp != 0;
                        if (_cursor.isNull(_cursorIndexOfMatchedRule)) {
                            _tmpMatchedRule = null;
                        } else {
                            String _tmpMatchedRule2 = _cursor.getString(_cursorIndexOfMatchedRule);
                            _tmpMatchedRule = _tmpMatchedRule2;
                        }
                        long _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
                        DnsLogEntity _item = new DnsLogEntity(_tmpId, _tmpDomain, _tmpBlocked, _tmpMatchedRule, _tmpTimestamp);
                        _result.add(_item);
                    }
                    return _result;
                } finally {
                    _cursor.close();
                }
            }

            protected void finalize() {
                _statement.release();
            }
        });
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }
}
