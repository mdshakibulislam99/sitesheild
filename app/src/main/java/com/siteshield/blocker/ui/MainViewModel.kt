package com.siteshield.blocker.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.siteshield.blocker.data.AppDatabase
import com.siteshield.blocker.data.BlockedAppEntity
import com.siteshield.blocker.data.BlockedKeywordEntity
import com.siteshield.blocker.data.BlockedSiteEntity
import com.siteshield.blocker.data.BlockerRepository
import com.siteshield.blocker.data.DnsLogEntity
import com.siteshield.blocker.data.EngineConfigSnapshot
import com.siteshield.blocker.data.EnginePrefs
import com.siteshield.blocker.data.ScheduleRuleEntity
import com.siteshield.blocker.data.StreakPrefs
import com.siteshield.blocker.data.StreakSnapshot
import com.siteshield.blocker.usage.InstalledAppInfo
import com.siteshield.blocker.usage.InstalledAppsProvider
import com.siteshield.blocker.usage.UsageGuardService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = BlockerRepository(AppDatabase.getInstance(application))

    val usageGuardRunning: StateFlow<Boolean> = UsageGuardService.isRunning

    private val _streak = MutableStateFlow(StreakPrefs.getSnapshot(application))
    val streak: StateFlow<StreakSnapshot> = _streak.asStateFlow()

    private val _engineConfig = MutableStateFlow(EnginePrefs.getSnapshot(application))
    val engineConfig: StateFlow<EngineConfigSnapshot> = _engineConfig.asStateFlow()

    // The app picker is the only subscriber. No package scan on launch or during setup.
    val installedApps: StateFlow<List<InstalledAppInfo>?> = flow {
        emit(InstalledAppsProvider.loadLaunchableApps(getApplication()))
    }.flowOn(Dispatchers.IO).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun resetDailyUsageNow() {
        viewModelScope.launch {
            repository.resetDailyUsageCounters()
        }
    }

    fun setStartOnBoot(enabled: Boolean) {
        _engineConfig.value = EnginePrefs.setStartOnBoot(getApplication(), enabled)
    }

    fun setScheduleOnlyMode(enabled: Boolean) {
        _engineConfig.value = EnginePrefs.setScheduleOnlyMode(getApplication(), enabled)
    }

    fun setCustomBlockMessage(message: String) {
        _engineConfig.value = EnginePrefs.setCustomBlockMessage(getApplication(), message)
    }

    fun setThemeMode(mode: String) {
        _engineConfig.value = EnginePrefs.setThemeMode(getApplication(), mode)
    }

    fun setOnboardingCompleted(completed: Boolean) {
        _engineConfig.value = EnginePrefs.setOnboardingCompleted(getApplication(), completed)
    }

    fun startFocusSession(durationMinutes: Int) {
        _engineConfig.value = EnginePrefs.startFocusSession(getApplication(), durationMinutes)
    }

    fun endFocusSession() {
        _engineConfig.value = EnginePrefs.endFocusSession(getApplication())
    }

    val sites: StateFlow<List<BlockedSiteEntity>> = repository.blockedSites.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val apps: StateFlow<List<BlockedAppEntity>> = repository.blockedApps.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val keywords: StateFlow<List<BlockedKeywordEntity>> = repository.blockedKeywords.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val schedules: StateFlow<List<ScheduleRuleEntity>> = repository.schedules.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val logs: StateFlow<List<DnsLogEntity>> = repository.recentLogs.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun blockedSince(since: Long) = repository.blockedSince(since)

    fun refreshStreak() {
        _streak.value = StreakPrefs.getSnapshot(getApplication())
    }

    fun checkInRecoveryStreak() {
        _streak.value = StreakPrefs.checkInToday(getApplication())
    }

    fun addDomain(domain: String, category: String = "Custom") {
        viewModelScope.launch {
            repository.addSite(domain, category, includeSubdomains = true)
        }
    }

    fun toggleSite(site: BlockedSiteEntity) {
        viewModelScope.launch {
            repository.toggleSite(site)
        }
    }

    fun toggleSiteForceLock(site: BlockedSiteEntity) {
        viewModelScope.launch {
            repository.toggleSiteForceLock(site)
        }
    }

    fun activateSiteHardBlock(site: BlockedSiteEntity, durationMinutes: Int) {
        viewModelScope.launch {
            repository.activateSiteHardBlock(getApplication(), site, durationMinutes)
        }
    }

    fun setSiteDailyLimit(site: BlockedSiteEntity, dailyLimitMinutes: Int) {
        viewModelScope.launch {
            repository.updateSiteDailyLimit(site, dailyLimitMinutes)
        }
    }

    fun deleteSite(site: BlockedSiteEntity) {
        viewModelScope.launch {
            repository.removeSite(site)
        }
    }

    fun addApp(name: String, packageName: String, category: String = "Social") {
        viewModelScope.launch {
            repository.addApp(name, packageName, category)
        }
    }

    fun toggleApp(app: BlockedAppEntity) {
        viewModelScope.launch {
            repository.toggleApp(app)
        }
    }

    fun toggleAppForceLock(app: BlockedAppEntity) {
        viewModelScope.launch {
            repository.toggleAppForceLock(app)
        }
    }

    fun activateAppHardBlock(app: BlockedAppEntity, durationMinutes: Int) {
        viewModelScope.launch {
            repository.activateAppHardBlock(getApplication(), app, durationMinutes)
        }
    }

    fun setAppDailyLimit(app: BlockedAppEntity, dailyLimitMinutes: Int) {
        viewModelScope.launch {
            repository.updateAppDailyLimit(app, dailyLimitMinutes)
        }
    }

    fun deleteApp(app: BlockedAppEntity) {
        viewModelScope.launch {
            repository.removeApp(app)
        }
    }

    fun addKeyword(keyword: String) {
        viewModelScope.launch {
            repository.addKeyword(keyword)
        }
    }

    fun toggleKeyword(keyword: BlockedKeywordEntity) {
        viewModelScope.launch {
            repository.toggleKeyword(keyword)
        }
    }

    fun deleteKeyword(keyword: BlockedKeywordEntity) {
        viewModelScope.launch {
            repository.removeKeyword(keyword)
        }
    }

    fun toggleCategoryPack(
        domains: List<String>,
        category: String,
        keywordsToAdd: List<String>,
        enable: Boolean
    ) {
        viewModelScope.launch {
            repository.toggleCategoryPack(domains, category, keywordsToAdd, enable)
        }
    }

    fun activateCategoryPackHardBlock(
        domains: List<String>,
        category: String,
        keywordsToAdd: List<String>,
        durationMinutes: Int
    ) {
        viewModelScope.launch {
            repository.activateCategoryPackHardBlock(domains, category, keywordsToAdd, durationMinutes)
        }
    }

    fun togglePackDomain(domain: String, category: String) {
        viewModelScope.launch {
            repository.togglePackDomain(domain, category)
        }
    }

    fun addCustomSchedule(
        name: String,
        startTime: String,
        endTime: String,
        daysCsv: String,
        categoriesCsv: String = "",
        customDomainsCsv: String = ""
    ) {
        viewModelScope.launch {
            repository.addSchedule(name, startTime, endTime, daysCsv, categoriesCsv, customDomainsCsv)
        }
    }

    fun updateCustomSchedule(rule: ScheduleRuleEntity) {
        viewModelScope.launch {
            repository.updateSchedule(rule)
        }
    }

    fun toggleSchedule(rule: ScheduleRuleEntity) {
        viewModelScope.launch {
            repository.toggleSchedule(rule)
        }
    }

    fun deleteSchedule(rule: ScheduleRuleEntity) {
        viewModelScope.launch {
            repository.removeSchedule(rule)
        }
    }

    fun clearLogs() {
        viewModelScope.launch {
            repository.clearLogs()
        }
    }
}
