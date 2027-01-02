package com.siteshield.blocker.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        BlockedSiteEntity::class,
        BlockedAppEntity::class,
        BlockedKeywordEntity::class,
        ScheduleRuleEntity::class,
        DnsLogEntity::class
    ],
    version = 4,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun blockedSiteDao(): BlockedSiteDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE?.let { return@synchronized it }
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "siteshield_blocker.db"
                )
                    .openHelperFactory(EncryptedDatabase)
                    .addMigrations(object : androidx.room.migration.Migration(3, 4) {
                        override fun migrate(db: SupportSQLiteDatabase) {
                            for (table in listOf("blocked_sites", "blocked_apps", "blocked_keywords")) {
                                db.execSQL("ALTER TABLE $table ADD COLUMN packOwner TEXT")
                            }
                            db.execSQL("ALTER TABLE blocked_keywords ADD COLUMN hardBlockUntilMs INTEGER NOT NULL DEFAULT 0")
                            // Before v4, packs created categorized domains. Apps and custom
                            // rules had no reliable ownership metadata, so preserve them.
                            db.execSQL("UPDATE blocked_sites SET packOwner = category WHERE enabled = 1 AND category IN ('Adult','Gambling','Social','Short Video','Video','Gaming','Shopping')")
                        }
                    })
                    .addCallback(object : Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            CoroutineScope(Dispatchers.IO).launch {
                                val dao = getInstance(context).blockedSiteDao()
                                dao.insertAllSites(DefaultSeedData.initialBlockedSites)
                                dao.insertAllApps(DefaultSeedData.initialBlockedApps)
                                dao.insertAllKeywords(DefaultSeedData.initialKeywords)
                                dao.insertSchedules(DefaultSeedData.initialSchedules)
                            }
                        }
                    })
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
