package com.siteshield.blocker.data

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "blocked_sites",
    indices = [Index(value = ["domain"], unique = true)]
)
data class BlockedSiteEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val domain: String,
    val category: String = "Custom",
    val enabled: Boolean = true,
    val includeSubdomains: Boolean = true,
    val forceLocked: Boolean = false,
    val hardBlockUntilMs: Long = 0L, // epoch ms; while > now, cannot pause, edit, or delete
    val dailyLimitMinutes: Int = 0, // 0 = full block; >0 = daily allowance in minutes
    val usedMinutesToday: Int = 0,
    val blockedHits: Long = 0,
    val createdAt: Long = System.currentTimeMillis(),
    val packOwner: String? = null
)

@Entity(
    tableName = "blocked_apps",
    indices = [Index(value = ["packageName"], unique = true)]
)
data class BlockedAppEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val packageName: String,
    val category: String = "Social",
    val enabled: Boolean = true,
    val forceLocked: Boolean = false,
    val hardBlockUntilMs: Long = 0L, // epoch ms; while > now, cannot pause, edit, or delete
    val dailyLimitMinutes: Int = 0,
    val usedMinutesToday: Int = 0,
    val blockedLaunches: Long = 0,
    val packOwner: String? = null
)

@Entity(
    tableName = "blocked_keywords",
    indices = [Index(value = ["keyword"], unique = true)]
)
data class BlockedKeywordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val keyword: String,
    val enabled: Boolean = true,
    val forceLocked: Boolean = false,
    val matchedHits: Long = 0,
    val packOwner: String? = null,
    @androidx.room.ColumnInfo(defaultValue = "0") val hardBlockUntilMs: Long = 0L
)

@Entity(tableName = "schedule_rules")
data class ScheduleRuleEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val enabled: Boolean = true,
    val daysCsv: String, // e.g. "1,2,3,4,5" (Sun=0..Sat=6)
    val startTime: String, // "09:00"
    val endTime: String,   // "17:30"
    val categoriesCsv: String = "", // Empty = all categories
    val customDomainsCsv: String = "" // Optional specific domains
)

@Entity(tableName = "dns_logs")
data class DnsLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val domain: String,
    val blocked: Boolean,
    val matchedRule: String?,
    val timestamp: Long = System.currentTimeMillis()
)
