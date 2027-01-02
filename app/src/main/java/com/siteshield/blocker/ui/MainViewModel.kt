package com.siteshield.blocker.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.siteshield.blocker.data.CategorySelection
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
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val repository by lazy { BlockerRepository(AppDatabase.getInstance(application)) }

    val usageGuardRunning: StateFlow<Boolean> = UsageGuardService.isRunning

    private val _streak = MutableStateFlow(StreakPrefs.getSnapshot(application))
    val streak: StateFlow<StreakSnapshot> = _streak.asStateFlow()

    private val _engineConfig = MutableStateFlow(EnginePrefs.getSnapshot(application))
    val engineConfig: StateFlow<EngineConfigSnapshot> = _engineConfig.asStateFlow()

    // The app picker and category editor subscribe on demand. No package scan on launch or during setup.
    val installedApps: StateFlow<List<InstalledAppInfo>?> = flow {
        emit(InstalledAppsProvider.loadLaunchableApps(getApplication()))
    }.flowOn(Dispatchers.IO).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun refreshUsageDay() {
        viewModelScope.launch(Dispatchers.IO) {
            repository.ensureUsageDay(getApplication())
            repository.syncLegacyAdultPackIfNeeded(getApplication())
        }
    }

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

    // Keep Room initialization off the launch path, including first-run onboarding.
    private fun <T> rows(source: BlockerRepository.() -> Flow<List<T>>) = flow {
        emitAll(repository.source())
    }.flowOn(Dispatchers.IO).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val sites by lazy { rows { blockedSites } }
    val apps by lazy { rows { blockedApps } }
    val keywords by lazy { rows { blockedKeywords } }
    val schedules by lazy { rows { this.schedules } }
    val logs by lazy { rows { recentLogs } }

    fun blockedSince(since: Long) = flow { emitAll(repository.blockedSince(since)) }.flowOn(Dispatchers.IO)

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

    internal fun applyCategory(selection: CategorySelection, minutes: Int?, done: (Boolean) -> Unit) {
        viewModelScope.launch {
            try {
                repository.applyCategory(getApplication(), selection, minutes)
            } catch (cancelled: kotlinx.coroutines.CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                done(false)
                return@launch
            }
            done(true)
        }
    }

    internal fun setAdultPack(keywords: List<String>, enable: Boolean, hardMinutes: Int?, done: (Boolean) -> Unit) {
        viewModelScope.launch {
            try {
                repository.setAdultPack(getApplication(), keywords, enable, hardMinutes)
            } catch (cancelled: kotlinx.coroutines.CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                done(false)
                return@launch
            }
            done(true)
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
