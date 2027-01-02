package com.siteshield.blocker.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface BlockedSiteDao {
    @Query("SELECT * FROM blocked_sites ORDER BY createdAt DESC")
    fun observeAllSites(): Flow<List<BlockedSiteEntity>>

    @Query("SELECT * FROM blocked_sites")
    suspend fun getAllSitesOnce(): List<BlockedSiteEntity>

    @Query("SELECT * FROM blocked_sites WHERE enabled = 1")
    suspend fun getEnabledSites(): List<BlockedSiteEntity>

    @Query("SELECT * FROM blocked_sites WHERE enabled = 1 AND domain IN (:domains) ORDER BY id")
    suspend fun enabledCandidates(domains: List<String>): List<BlockedSiteEntity>

    @Query("SELECT * FROM blocked_sites WHERE domain IN (:domains)")
    suspend fun configuredCandidates(domains: List<String>): List<BlockedSiteEntity>

    @Query("SELECT EXISTS(SELECT 1 FROM blocked_sites WHERE enabled = 1 AND packOwner = :owner LIMIT 1)")
    suspend fun hasEnabledPackSite(owner: String): Boolean

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertSite(site: BlockedSiteEntity): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAllSites(sites: List<BlockedSiteEntity>)

    @Query("UPDATE blocked_sites SET enabled = 1, packOwner = NULL WHERE domain = :domain AND enabled = 0")
    suspend fun enableIndividualSite(domain: String)

    @Update
    suspend fun updateSite(site: BlockedSiteEntity)

    @Update
    suspend fun updateAllSites(sites: List<BlockedSiteEntity>)

    @Delete
    suspend fun deleteSite(site: BlockedSiteEntity)

    @Delete
    suspend fun deleteSites(sites: List<BlockedSiteEntity>)

    @Query("UPDATE blocked_sites SET blockedHits = blockedHits + 1 WHERE domain = :domain")
    suspend fun incrementHitCount(domain: String)

    // Native Android Apps
    @Query("SELECT * FROM blocked_apps")
    suspend fun getAllAppsOnce(): List<BlockedAppEntity>

    @Query("SELECT * FROM blocked_apps ORDER BY name ASC")
    fun observeAllApps(): Flow<List<BlockedAppEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertApp(app: BlockedAppEntity): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAllApps(apps: List<BlockedAppEntity>)

    @Update
    suspend fun updateApp(app: BlockedAppEntity)

    @Delete
    suspend fun deleteApp(app: BlockedAppEntity)

    @Query("UPDATE blocked_apps SET blockedLaunches = blockedLaunches + 1 WHERE packageName = :packageName")
    suspend fun incrementAppHitCount(packageName: String)

    @Query("UPDATE blocked_apps SET usedMinutesToday = :minutes WHERE packageName = :packageName")
    suspend fun updateAppUsageMinutes(packageName: String, minutes: Int)

    @Query("UPDATE blocked_sites SET usedMinutesToday = :minutes WHERE domain = :domain")
    suspend fun updateSiteUsageMinutes(domain: String, minutes: Int)

    @Query("UPDATE blocked_sites SET usedMinutesToday = 0")
    suspend fun resetDailySiteUsage()

    @Query("UPDATE blocked_apps SET usedMinutesToday = 0")
    suspend fun resetDailyAppUsage()

    // URL Keywords
    @Query("SELECT * FROM blocked_keywords ORDER BY id DESC")
    fun observeAllKeywords(): Flow<List<BlockedKeywordEntity>>

    @Query("SELECT * FROM blocked_keywords")
    suspend fun getAllKeywordsOnce(): List<BlockedKeywordEntity>

    @Query("SELECT * FROM blocked_keywords WHERE enabled = 1")
    suspend fun getEnabledKeywords(): List<BlockedKeywordEntity>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertKeyword(keyword: BlockedKeywordEntity): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAllKeywords(keywords: List<BlockedKeywordEntity>)

    @Query("UPDATE blocked_keywords SET enabled = 1, packOwner = NULL WHERE keyword = :keyword AND enabled = 0")
    suspend fun enableIndividualKeyword(keyword: String)

    @Update
    suspend fun updateKeyword(keyword: BlockedKeywordEntity)

    @Update
    suspend fun updateAllKeywords(keywords: List<BlockedKeywordEntity>)

    @Delete
    suspend fun deleteKeyword(keyword: BlockedKeywordEntity)

    @Query("UPDATE blocked_keywords SET matchedHits = matchedHits + 1 WHERE keyword = :keyword")
    suspend fun incrementKeywordHitCount(keyword: String)

    // Schedules
    @Query("SELECT * FROM schedule_rules ORDER BY id ASC")
    fun observeSchedules(): Flow<List<ScheduleRuleEntity>>

    @Query("SELECT * FROM schedule_rules WHERE enabled = 1")
    suspend fun getEnabledSchedules(): List<ScheduleRuleEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSchedule(rule: ScheduleRuleEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSchedules(rules: List<ScheduleRuleEntity>)

    @Update
    suspend fun updateSchedule(rule: ScheduleRuleEntity)

    @Delete
    suspend fun deleteSchedule(rule: ScheduleRuleEntity)

    @Query("SELECT COUNT(*) FROM dns_logs WHERE blocked = 1 AND timestamp >= :since")
    fun blockedSince(since: Long): Flow<Int>

    // Logs
    @Query("SELECT * FROM dns_logs WHERE blocked = 1 ORDER BY timestamp DESC, id DESC LIMIT 2")
    fun observeRecentLogs(): Flow<List<DnsLogEntity>>

    @Insert
    suspend fun insertLog(entry: DnsLogEntity)

    @Query("DELETE FROM dns_logs WHERE timestamp < :cutoff")
    suspend fun deleteLogsBefore(cutoff: Long)

    @Query("DELETE FROM dns_logs")
    suspend fun clearLogs()
}
