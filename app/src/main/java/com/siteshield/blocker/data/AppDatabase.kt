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
    version = 3,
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
