package com.siteshield.blocker.data;

import androidx.autofill.HintConstants;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.p003db.SupportSQLiteDatabase;
import androidx.sqlite.p003db.SupportSQLiteOpenHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public final class AppDatabase_Impl extends AppDatabase {
    private volatile BlockedSiteDao _blockedSiteDao;

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(final DatabaseConfiguration config) {
        SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(3) { // from class: com.siteshield.blocker.data.AppDatabase_Impl.1
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void createAllTables(final SupportSQLiteDatabase db) {
                db.execSQL("CREATE TABLE IF NOT EXISTS `blocked_sites` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `domain` TEXT NOT NULL, `category` TEXT NOT NULL, `enabled` INTEGER NOT NULL, `includeSubdomains` INTEGER NOT NULL, `forceLocked` INTEGER NOT NULL, `hardBlockUntilMs` INTEGER NOT NULL, `dailyLimitMinutes` INTEGER NOT NULL, `usedMinutesToday` INTEGER NOT NULL, `blockedHits` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)");
                db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_blocked_sites_domain` ON `blocked_sites` (`domain`)");
                db.execSQL("CREATE TABLE IF NOT EXISTS `blocked_apps` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `packageName` TEXT NOT NULL, `category` TEXT NOT NULL, `enabled` INTEGER NOT NULL, `forceLocked` INTEGER NOT NULL, `hardBlockUntilMs` INTEGER NOT NULL, `dailyLimitMinutes` INTEGER NOT NULL, `usedMinutesToday` INTEGER NOT NULL, `blockedLaunches` INTEGER NOT NULL)");
                db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_blocked_apps_packageName` ON `blocked_apps` (`packageName`)");
                db.execSQL("CREATE TABLE IF NOT EXISTS `blocked_keywords` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `keyword` TEXT NOT NULL, `enabled` INTEGER NOT NULL, `forceLocked` INTEGER NOT NULL, `matchedHits` INTEGER NOT NULL)");
                db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_blocked_keywords_keyword` ON `blocked_keywords` (`keyword`)");
                db.execSQL("CREATE TABLE IF NOT EXISTS `schedule_rules` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `enabled` INTEGER NOT NULL, `daysCsv` TEXT NOT NULL, `startTime` TEXT NOT NULL, `endTime` TEXT NOT NULL, `categoriesCsv` TEXT NOT NULL, `customDomainsCsv` TEXT NOT NULL)");
                db.execSQL("CREATE TABLE IF NOT EXISTS `dns_logs` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `domain` TEXT NOT NULL, `blocked` INTEGER NOT NULL, `matchedRule` TEXT, `timestamp` INTEGER NOT NULL)");
                db.execSQL(RoomMasterTable.CREATE_QUERY);
                db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '3fdb9a8e4a41e885dbbe563e06908a31')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void dropAllTables(final SupportSQLiteDatabase db) {
                db.execSQL("DROP TABLE IF EXISTS `blocked_sites`");
                db.execSQL("DROP TABLE IF EXISTS `blocked_apps`");
                db.execSQL("DROP TABLE IF EXISTS `blocked_keywords`");
                db.execSQL("DROP TABLE IF EXISTS `schedule_rules`");
                db.execSQL("DROP TABLE IF EXISTS `dns_logs`");
                List<? extends RoomDatabase.Callback> _callbacks = AppDatabase_Impl.this.mCallbacks;
                if (_callbacks != null) {
                    for (RoomDatabase.Callback _callback : _callbacks) {
                        _callback.onDestructiveMigration(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onCreate(final SupportSQLiteDatabase db) {
                List<? extends RoomDatabase.Callback> _callbacks = AppDatabase_Impl.this.mCallbacks;
                if (_callbacks != null) {
                    for (RoomDatabase.Callback _callback : _callbacks) {
                        _callback.onCreate(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onOpen(final SupportSQLiteDatabase db) {
                AppDatabase_Impl.this.mDatabase = db;
                AppDatabase_Impl.this.internalInitInvalidationTracker(db);
                List<? extends RoomDatabase.Callback> _callbacks = AppDatabase_Impl.this.mCallbacks;
                if (_callbacks != null) {
                    for (RoomDatabase.Callback _callback : _callbacks) {
                        _callback.onOpen(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPreMigrate(final SupportSQLiteDatabase db) {
                DBUtil.dropFtsSyncTriggers(db);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPostMigrate(final SupportSQLiteDatabase db) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public RoomOpenHelper.ValidationResult onValidateSchema(final SupportSQLiteDatabase db) {
                HashMap<String, TableInfo.Column> _columnsBlockedSites = new HashMap<>(11);
                _columnsBlockedSites.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                _columnsBlockedSites.put("domain", new TableInfo.Column("domain", "TEXT", true, 0, null, 1));
                _columnsBlockedSites.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, 1));
                _columnsBlockedSites.put("enabled", new TableInfo.Column("enabled", "INTEGER", true, 0, null, 1));
                _columnsBlockedSites.put("includeSubdomains", new TableInfo.Column("includeSubdomains", "INTEGER", true, 0, null, 1));
                _columnsBlockedSites.put("forceLocked", new TableInfo.Column("forceLocked", "INTEGER", true, 0, null, 1));
                _columnsBlockedSites.put("hardBlockUntilMs", new TableInfo.Column("hardBlockUntilMs", "INTEGER", true, 0, null, 1));
                _columnsBlockedSites.put("dailyLimitMinutes", new TableInfo.Column("dailyLimitMinutes", "INTEGER", true, 0, null, 1));
                _columnsBlockedSites.put("usedMinutesToday", new TableInfo.Column("usedMinutesToday", "INTEGER", true, 0, null, 1));
                _columnsBlockedSites.put("blockedHits", new TableInfo.Column("blockedHits", "INTEGER", true, 0, null, 1));
                _columnsBlockedSites.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysBlockedSites = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesBlockedSites = new HashSet<>(1);
                _indicesBlockedSites.add(new TableInfo.Index("index_blocked_sites_domain", true, Arrays.asList("domain"), Arrays.asList("ASC")));
                TableInfo _infoBlockedSites = new TableInfo("blocked_sites", _columnsBlockedSites, _foreignKeysBlockedSites, _indicesBlockedSites);
                TableInfo _existingBlockedSites = TableInfo.read(db, "blocked_sites");
                if (!_infoBlockedSites.equals(_existingBlockedSites)) {
                    return new RoomOpenHelper.ValidationResult(false, "blocked_sites(com.siteshield.blocker.data.BlockedSiteEntity).\n Expected:\n" + _infoBlockedSites + "\n Found:\n" + _existingBlockedSites);
                }
                HashMap<String, TableInfo.Column> _columnsBlockedApps = new HashMap<>(10);
                _columnsBlockedApps.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                _columnsBlockedApps.put(HintConstants.AUTOFILL_HINT_NAME, new TableInfo.Column(HintConstants.AUTOFILL_HINT_NAME, "TEXT", true, 0, null, 1));
                _columnsBlockedApps.put("packageName", new TableInfo.Column("packageName", "TEXT", true, 0, null, 1));
                _columnsBlockedApps.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, 1));
                _columnsBlockedApps.put("enabled", new TableInfo.Column("enabled", "INTEGER", true, 0, null, 1));
                _columnsBlockedApps.put("forceLocked", new TableInfo.Column("forceLocked", "INTEGER", true, 0, null, 1));
                _columnsBlockedApps.put("hardBlockUntilMs", new TableInfo.Column("hardBlockUntilMs", "INTEGER", true, 0, null, 1));
                _columnsBlockedApps.put("dailyLimitMinutes", new TableInfo.Column("dailyLimitMinutes", "INTEGER", true, 0, null, 1));
                _columnsBlockedApps.put("usedMinutesToday", new TableInfo.Column("usedMinutesToday", "INTEGER", true, 0, null, 1));
                _columnsBlockedApps.put("blockedLaunches", new TableInfo.Column("blockedLaunches", "INTEGER", true, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysBlockedApps = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesBlockedApps = new HashSet<>(1);
                _indicesBlockedApps.add(new TableInfo.Index("index_blocked_apps_packageName", true, Arrays.asList("packageName"), Arrays.asList("ASC")));
                TableInfo _infoBlockedApps = new TableInfo("blocked_apps", _columnsBlockedApps, _foreignKeysBlockedApps, _indicesBlockedApps);
                TableInfo _existingBlockedApps = TableInfo.read(db, "blocked_apps");
                if (!_infoBlockedApps.equals(_existingBlockedApps)) {
                    return new RoomOpenHelper.ValidationResult(false, "blocked_apps(com.siteshield.blocker.data.BlockedAppEntity).\n Expected:\n" + _infoBlockedApps + "\n Found:\n" + _existingBlockedApps);
                }
                HashMap<String, TableInfo.Column> _columnsBlockedKeywords = new HashMap<>(5);
                _columnsBlockedKeywords.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                _columnsBlockedKeywords.put("keyword", new TableInfo.Column("keyword", "TEXT", true, 0, null, 1));
                _columnsBlockedKeywords.put("enabled", new TableInfo.Column("enabled", "INTEGER", true, 0, null, 1));
                _columnsBlockedKeywords.put("forceLocked", new TableInfo.Column("forceLocked", "INTEGER", true, 0, null, 1));
                _columnsBlockedKeywords.put("matchedHits", new TableInfo.Column("matchedHits", "INTEGER", true, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysBlockedKeywords = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesBlockedKeywords = new HashSet<>(1);
                _indicesBlockedKeywords.add(new TableInfo.Index("index_blocked_keywords_keyword", true, Arrays.asList("keyword"), Arrays.asList("ASC")));
                TableInfo _infoBlockedKeywords = new TableInfo("blocked_keywords", _columnsBlockedKeywords, _foreignKeysBlockedKeywords, _indicesBlockedKeywords);
                TableInfo _existingBlockedKeywords = TableInfo.read(db, "blocked_keywords");
                if (!_infoBlockedKeywords.equals(_existingBlockedKeywords)) {
                    return new RoomOpenHelper.ValidationResult(false, "blocked_keywords(com.siteshield.blocker.data.BlockedKeywordEntity).\n Expected:\n" + _infoBlockedKeywords + "\n Found:\n" + _existingBlockedKeywords);
                }
                HashMap<String, TableInfo.Column> _columnsScheduleRules = new HashMap<>(8);
                _columnsScheduleRules.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                _columnsScheduleRules.put(HintConstants.AUTOFILL_HINT_NAME, new TableInfo.Column(HintConstants.AUTOFILL_HINT_NAME, "TEXT", true, 0, null, 1));
                _columnsScheduleRules.put("enabled", new TableInfo.Column("enabled", "INTEGER", true, 0, null, 1));
                _columnsScheduleRules.put("daysCsv", new TableInfo.Column("daysCsv", "TEXT", true, 0, null, 1));
                _columnsScheduleRules.put("startTime", new TableInfo.Column("startTime", "TEXT", true, 0, null, 1));
                _columnsScheduleRules.put("endTime", new TableInfo.Column("endTime", "TEXT", true, 0, null, 1));
                _columnsScheduleRules.put("categoriesCsv", new TableInfo.Column("categoriesCsv", "TEXT", true, 0, null, 1));
                _columnsScheduleRules.put("customDomainsCsv", new TableInfo.Column("customDomainsCsv", "TEXT", true, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysScheduleRules = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesScheduleRules = new HashSet<>(0);
                TableInfo _infoScheduleRules = new TableInfo("schedule_rules", _columnsScheduleRules, _foreignKeysScheduleRules, _indicesScheduleRules);
                TableInfo _existingScheduleRules = TableInfo.read(db, "schedule_rules");
                if (!_infoScheduleRules.equals(_existingScheduleRules)) {
                    return new RoomOpenHelper.ValidationResult(false, "schedule_rules(com.siteshield.blocker.data.ScheduleRuleEntity).\n Expected:\n" + _infoScheduleRules + "\n Found:\n" + _existingScheduleRules);
                }
                HashMap<String, TableInfo.Column> _columnsDnsLogs = new HashMap<>(5);
                _columnsDnsLogs.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                _columnsDnsLogs.put("domain", new TableInfo.Column("domain", "TEXT", true, 0, null, 1));
                _columnsDnsLogs.put("blocked", new TableInfo.Column("blocked", "INTEGER", true, 0, null, 1));
                _columnsDnsLogs.put("matchedRule", new TableInfo.Column("matchedRule", "TEXT", false, 0, null, 1));
                _columnsDnsLogs.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysDnsLogs = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesDnsLogs = new HashSet<>(0);
                TableInfo _infoDnsLogs = new TableInfo("dns_logs", _columnsDnsLogs, _foreignKeysDnsLogs, _indicesDnsLogs);
                TableInfo _existingDnsLogs = TableInfo.read(db, "dns_logs");
                return !_infoDnsLogs.equals(_existingDnsLogs) ? new RoomOpenHelper.ValidationResult(false, "dns_logs(com.siteshield.blocker.data.DnsLogEntity).\n Expected:\n" + _infoDnsLogs + "\n Found:\n" + _existingDnsLogs) : new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "3fdb9a8e4a41e885dbbe563e06908a31", "a3f6b681438bcd23e3a14b848b1d7d80");
        SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
        SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
        return _helper;
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        HashMap<String, String> _shadowTablesMap = new HashMap<>(0);
        HashMap<String, Set<String>> _viewTables = new HashMap<>(0);
        return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "blocked_sites", "blocked_apps", "blocked_keywords", "schedule_rules", "dns_logs");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            _db.execSQL("DELETE FROM `blocked_sites`");
            _db.execSQL("DELETE FROM `blocked_apps`");
            _db.execSQL("DELETE FROM `blocked_keywords`");
            _db.execSQL("DELETE FROM `schedule_rules`");
            _db.execSQL("DELETE FROM `dns_logs`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            _db.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!_db.inTransaction()) {
                _db.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<>();
        _typeConvertersMap.put(BlockedSiteDao.class, BlockedSiteDao_Impl.getRequiredConverters());
        return _typeConvertersMap;
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<>();
        return _autoMigrationSpecsSet;
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> getAutoMigrations(final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
        List<Migration> _autoMigrations = new ArrayList<>();
        return _autoMigrations;
    }

    @Override // com.siteshield.blocker.data.AppDatabase
    public BlockedSiteDao blockedSiteDao() {
        BlockedSiteDao blockedSiteDao;
        if (this._blockedSiteDao != null) {
            return this._blockedSiteDao;
        }
        synchronized (this) {
            if (this._blockedSiteDao == null) {
                this._blockedSiteDao = new BlockedSiteDao_Impl(this);
            }
            blockedSiteDao = this._blockedSiteDao;
        }
        return blockedSiteDao;
    }
}
