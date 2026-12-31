package com.siteshield.blocker.p004ui;

import android.app.Application;
import androidx.autofill.HintConstants;
import androidx.compose.runtime.ComposerKt;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.CoroutineLiveDataKt;
import androidx.lifecycle.ViewModelKt;
import com.siteshield.blocker.data.AppDatabase;
import com.siteshield.blocker.data.BlockedAppEntity;
import com.siteshield.blocker.data.BlockedKeywordEntity;
import com.siteshield.blocker.data.BlockedSiteEntity;
import com.siteshield.blocker.data.BlockerRepository;
import com.siteshield.blocker.data.DnsLogEntity;
import com.siteshield.blocker.data.EngineConfigSnapshot;
import com.siteshield.blocker.data.EnginePrefs;
import com.siteshield.blocker.data.ScheduleRuleEntity;
import com.siteshield.blocker.data.StreakPrefs;
import com.siteshield.blocker.data.StreakSnapshot;
import com.siteshield.blocker.usage.InstalledAppInfo;
import com.siteshield.blocker.usage.InstalledAppsProvider;
import com.siteshield.blocker.usage.UsageGuardService;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: MainViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m89d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b+\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u001cJ\u000e\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\nJ\u000e\u0010 \u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\nJ\u000e\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020#J\u000e\u0010&\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\nJ\u000e\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020*J\u0006\u0010+\u001a\u00020\u001cJ\u0006\u0010;\u001a\u00020\u001cJ\u0018\u0010<\u001a\u00020\u001c2\u0006\u0010=\u001a\u00020#2\b\b\u0002\u0010>\u001a\u00020#J\u000e\u0010?\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020-J\u000e\u0010A\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020-J\u0016\u0010B\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020-2\u0006\u0010)\u001a\u00020*J\u0016\u0010C\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020-2\u0006\u0010D\u001a\u00020*J\u000e\u0010E\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020-J \u0010F\u001a\u00020\u001c2\u0006\u0010G\u001a\u00020#2\u0006\u0010H\u001a\u00020#2\b\b\u0002\u0010>\u001a\u00020#J\u000e\u0010I\u001a\u00020\u001c2\u0006\u0010J\u001a\u000200J\u000e\u0010K\u001a\u00020\u001c2\u0006\u0010J\u001a\u000200J\u0016\u0010L\u001a\u00020\u001c2\u0006\u0010J\u001a\u0002002\u0006\u0010)\u001a\u00020*J\u0016\u0010M\u001a\u00020\u001c2\u0006\u0010J\u001a\u0002002\u0006\u0010D\u001a\u00020*J\u000e\u0010N\u001a\u00020\u001c2\u0006\u0010J\u001a\u000200J\u000e\u0010O\u001a\u00020\u001c2\u0006\u0010P\u001a\u00020#J\u000e\u0010Q\u001a\u00020\u001c2\u0006\u0010P\u001a\u000203J\u000e\u0010R\u001a\u00020\u001c2\u0006\u0010P\u001a\u000203J2\u0010S\u001a\u00020\u001c2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020#0\u00172\u0006\u0010>\u001a\u00020#2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020#0\u00172\u0006\u0010V\u001a\u00020\nJ2\u0010W\u001a\u00020\u001c2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020#0\u00172\u0006\u0010>\u001a\u00020#2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020#0\u00172\u0006\u0010)\u001a\u00020*J\u0016\u0010X\u001a\u00020\u001c2\u0006\u0010=\u001a\u00020#2\u0006\u0010>\u001a\u00020#J:\u0010Y\u001a\u00020\u001c2\u0006\u0010G\u001a\u00020#2\u0006\u0010Z\u001a\u00020#2\u0006\u0010[\u001a\u00020#2\u0006\u0010\\\u001a\u00020#2\b\b\u0002\u0010]\u001a\u00020#2\b\b\u0002\u0010^\u001a\u00020#J\u000e\u0010_\u001a\u00020\u001c2\u0006\u0010`\u001a\u000206J\u000e\u0010a\u001a\u00020\u001c2\u0006\u0010`\u001a\u000206J\u000e\u0010b\u001a\u00020\u001c2\u0006\u0010`\u001a\u000206J\u0006\u0010c\u001a\u00020\u001cR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\fR\u001a\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\fR\u001d\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u00170\t¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\fR\u001d\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u00170\t¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\fR\u001d\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u00170\t¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\fR\u001d\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u00170\t¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\fR\u001d\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\u00170\t¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\f¨\u0006d"}, m90d2 = {"Lcom/siteshield/blocker/ui/MainViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "repository", "Lcom/siteshield/blocker/data/BlockerRepository;", "usageGuardRunning", "Lkotlinx/coroutines/flow/StateFlow;", "", "getUsageGuardRunning", "()Lkotlinx/coroutines/flow/StateFlow;", "_streak", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/siteshield/blocker/data/StreakSnapshot;", "streak", "getStreak", "_engineConfig", "Lcom/siteshield/blocker/data/EngineConfigSnapshot;", "engineConfig", "getEngineConfig", "_installedApps", "", "Lcom/siteshield/blocker/usage/InstalledAppInfo;", "installedApps", "getInstalledApps", "refreshInstalledApps", "", "resetDailyUsageNow", "setStartOnBoot", "enabled", "setScheduleOnlyMode", "setCustomBlockMessage", "message", "", "setThemeMode", "mode", "setOnboardingCompleted", "completed", "startFocusSession", "durationMinutes", "", "endFocusSession", "sites", "Lcom/siteshield/blocker/data/BlockedSiteEntity;", "getSites", "apps", "Lcom/siteshield/blocker/data/BlockedAppEntity;", "getApps", "keywords", "Lcom/siteshield/blocker/data/BlockedKeywordEntity;", "getKeywords", "schedules", "Lcom/siteshield/blocker/data/ScheduleRuleEntity;", "getSchedules", "logs", "Lcom/siteshield/blocker/data/DnsLogEntity;", "getLogs", "checkInRecoveryStreak", "addDomain", "domain", "category", "toggleSite", "site", "toggleSiteForceLock", "activateSiteHardBlock", "setSiteDailyLimit", "dailyLimitMinutes", "deleteSite", "addApp", HintConstants.AUTOFILL_HINT_NAME, "packageName", "toggleApp", "app", "toggleAppForceLock", "activateAppHardBlock", "setAppDailyLimit", "deleteApp", "addKeyword", "keyword", "toggleKeyword", "deleteKeyword", "toggleCategoryPack", "domains", "keywordsToAdd", "enable", "activateCategoryPackHardBlock", "togglePackDomain", "addCustomSchedule", "startTime", "endTime", "daysCsv", "categoriesCsv", "customDomainsCsv", "updateCustomSchedule", "rule", "toggleSchedule", "deleteSchedule", "clearLogs", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final class MainViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<EngineConfigSnapshot> _engineConfig;
    private final MutableStateFlow<List<InstalledAppInfo>> _installedApps;
    private final MutableStateFlow<StreakSnapshot> _streak;
    private final StateFlow<List<BlockedAppEntity>> apps;
    private final StateFlow<EngineConfigSnapshot> engineConfig;
    private final StateFlow<List<InstalledAppInfo>> installedApps;
    private final StateFlow<List<BlockedKeywordEntity>> keywords;
    private final StateFlow<List<DnsLogEntity>> logs;
    private final BlockerRepository repository;
    private final StateFlow<List<ScheduleRuleEntity>> schedules;
    private final StateFlow<List<BlockedSiteEntity>> sites;
    private final StateFlow<StreakSnapshot> streak;
    private final StateFlow<Boolean> usageGuardRunning;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.repository = new BlockerRepository(AppDatabase.INSTANCE.getInstance(application));
        this.usageGuardRunning = UsageGuardService.INSTANCE.isRunning();
        this._streak = StateFlowKt.MutableStateFlow(StreakPrefs.INSTANCE.getSnapshot(application));
        this.streak = FlowKt.asStateFlow(this._streak);
        this._engineConfig = StateFlowKt.MutableStateFlow(EnginePrefs.INSTANCE.getSnapshot(application));
        this.engineConfig = FlowKt.asStateFlow(this._engineConfig);
        this._installedApps = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.installedApps = FlowKt.asStateFlow(this._installedApps);
        refreshInstalledApps();
        this.sites = FlowKt.stateIn(this.repository.getBlockedSites(), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, CoroutineLiveDataKt.DEFAULT_TIMEOUT, 0L, 2, null), CollectionsKt.emptyList());
        this.apps = FlowKt.stateIn(this.repository.getBlockedApps(), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, CoroutineLiveDataKt.DEFAULT_TIMEOUT, 0L, 2, null), CollectionsKt.emptyList());
        this.keywords = FlowKt.stateIn(this.repository.getBlockedKeywords(), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, CoroutineLiveDataKt.DEFAULT_TIMEOUT, 0L, 2, null), CollectionsKt.emptyList());
        this.schedules = FlowKt.stateIn(this.repository.getSchedules(), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, CoroutineLiveDataKt.DEFAULT_TIMEOUT, 0L, 2, null), CollectionsKt.emptyList());
        this.logs = FlowKt.stateIn(this.repository.getRecentLogs(), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, CoroutineLiveDataKt.DEFAULT_TIMEOUT, 0L, 2, null), CollectionsKt.emptyList());
    }

    public final StateFlow<Boolean> getUsageGuardRunning() {
        return this.usageGuardRunning;
    }

    public final StateFlow<StreakSnapshot> getStreak() {
        return this.streak;
    }

    public final StateFlow<EngineConfigSnapshot> getEngineConfig() {
        return this.engineConfig;
    }

    public final StateFlow<List<InstalledAppInfo>> getInstalledApps() {
        return this.installedApps;
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$refreshInstalledApps$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$refreshInstalledApps$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C23461(Continuation<? super C23461> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23461(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23461) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    MainViewModel.this._installedApps.setValue(InstalledAppsProvider.INSTANCE.loadLaunchableApps(MainViewModel.this.getApplication()));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void refreshInstalledApps() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C23461(null), 2, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$resetDailyUsageNow$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$resetDailyUsageNow$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {54}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C23471(Continuation<? super C23471> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23471(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23471) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.resetDailyUsageCounters(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void resetDailyUsageNow() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23471(null), 3, null);
    }

    public final void setStartOnBoot(boolean enabled) {
        this._engineConfig.setValue(EnginePrefs.INSTANCE.setStartOnBoot(getApplication(), enabled));
    }

    public final void setScheduleOnlyMode(boolean enabled) {
        this._engineConfig.setValue(EnginePrefs.INSTANCE.setScheduleOnlyMode(getApplication(), enabled));
    }

    public final void setCustomBlockMessage(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this._engineConfig.setValue(EnginePrefs.INSTANCE.setCustomBlockMessage(getApplication(), message));
    }

    public final void setThemeMode(String mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this._engineConfig.setValue(EnginePrefs.INSTANCE.setThemeMode(getApplication(), mode));
    }

    public final void setOnboardingCompleted(boolean completed) {
        this._engineConfig.setValue(EnginePrefs.INSTANCE.setOnboardingCompleted(getApplication(), completed));
    }

    public final void startFocusSession(int durationMinutes) {
        this._engineConfig.setValue(EnginePrefs.INSTANCE.startFocusSession(getApplication(), durationMinutes));
    }

    public final void endFocusSession() {
        this._engineConfig.setValue(EnginePrefs.INSTANCE.endFocusSession(getApplication()));
    }

    public final StateFlow<List<BlockedSiteEntity>> getSites() {
        return this.sites;
    }

    public final StateFlow<List<BlockedAppEntity>> getApps() {
        return this.apps;
    }

    public final StateFlow<List<BlockedKeywordEntity>> getKeywords() {
        return this.keywords;
    }

    public final StateFlow<List<ScheduleRuleEntity>> getSchedules() {
        return this.schedules;
    }

    public final StateFlow<List<DnsLogEntity>> getLogs() {
        return this.logs;
    }

    public final void checkInRecoveryStreak() {
        this._streak.setValue(StreakPrefs.INSTANCE.checkInToday(getApplication()));
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$addDomain$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$addDomain$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {122}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $category;
        final /* synthetic */ String $domain;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23391(String str, String str2, Continuation<? super C23391> continuation) {
            super(2, continuation);
            this.$domain = str;
            this.$category = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23391(this.$domain, this.$category, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23391) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.addSite(this.$domain, this.$category, true, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void addDomain$default(MainViewModel mainViewModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "Custom";
        }
        mainViewModel.addDomain(str, str2);
    }

    public final void addDomain(String domain, String category) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(category, "category");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23391(domain, category, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$toggleSite$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$toggleSite$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {128}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BlockedSiteEntity $site;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23561(BlockedSiteEntity blockedSiteEntity, Continuation<? super C23561> continuation) {
            super(2, continuation);
            this.$site = blockedSiteEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23561(this.$site, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23561) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.toggleSite(this.$site, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void toggleSite(BlockedSiteEntity site) {
        Intrinsics.checkNotNullParameter(site, "site");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23561(site, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$toggleSiteForceLock$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$toggleSiteForceLock$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {134}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BlockedSiteEntity $site;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23571(BlockedSiteEntity blockedSiteEntity, Continuation<? super C23571> continuation) {
            super(2, continuation);
            this.$site = blockedSiteEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23571(this.$site, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23571) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.toggleSiteForceLock(this.$site, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void toggleSiteForceLock(BlockedSiteEntity site) {
        Intrinsics.checkNotNullParameter(site, "site");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23571(site, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$activateSiteHardBlock$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$activateSiteHardBlock$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {140}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $durationMinutes;
        final /* synthetic */ BlockedSiteEntity $site;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23361(BlockedSiteEntity blockedSiteEntity, int i, Continuation<? super C23361> continuation) {
            super(2, continuation);
            this.$site = blockedSiteEntity;
            this.$durationMinutes = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23361(this.$site, this.$durationMinutes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23361) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.activateSiteHardBlock(MainViewModel.this.getApplication(), this.$site, this.$durationMinutes, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void activateSiteHardBlock(BlockedSiteEntity site, int durationMinutes) {
        Intrinsics.checkNotNullParameter(site, "site");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23361(site, durationMinutes, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$setSiteDailyLimit$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$setSiteDailyLimit$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {146}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $dailyLimitMinutes;
        final /* synthetic */ BlockedSiteEntity $site;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23491(BlockedSiteEntity blockedSiteEntity, int i, Continuation<? super C23491> continuation) {
            super(2, continuation);
            this.$site = blockedSiteEntity;
            this.$dailyLimitMinutes = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23491(this.$site, this.$dailyLimitMinutes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23491) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.updateSiteDailyLimit(this.$site, this.$dailyLimitMinutes, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void setSiteDailyLimit(BlockedSiteEntity site, int dailyLimitMinutes) {
        Intrinsics.checkNotNullParameter(site, "site");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23491(site, dailyLimitMinutes, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$deleteSite$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$deleteSite$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {152}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BlockedSiteEntity $site;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23451(BlockedSiteEntity blockedSiteEntity, Continuation<? super C23451> continuation) {
            super(2, continuation);
            this.$site = blockedSiteEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23451(this.$site, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23451) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.removeSite(this.$site, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void deleteSite(BlockedSiteEntity site) {
        Intrinsics.checkNotNullParameter(site, "site");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23451(site, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$addApp$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$addApp$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {158}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23371 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $category;
        final /* synthetic */ String $name;
        final /* synthetic */ String $packageName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23371(String str, String str2, String str3, Continuation<? super C23371> continuation) {
            super(2, continuation);
            this.$name = str;
            this.$packageName = str2;
            this.$category = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23371(this.$name, this.$packageName, this.$category, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23371) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.addApp(this.$name, this.$packageName, this.$category, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void addApp$default(MainViewModel mainViewModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "Social";
        }
        mainViewModel.addApp(str, str2, str3);
    }

    public final void addApp(String name, String packageName, String category) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(category, "category");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23371(name, packageName, category, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$toggleApp$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$toggleApp$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {164}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BlockedAppEntity $app;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23501(BlockedAppEntity blockedAppEntity, Continuation<? super C23501> continuation) {
            super(2, continuation);
            this.$app = blockedAppEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23501(this.$app, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23501) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.toggleApp(this.$app, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void toggleApp(BlockedAppEntity app) {
        Intrinsics.checkNotNullParameter(app, "app");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23501(app, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$toggleAppForceLock$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$toggleAppForceLock$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {170}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BlockedAppEntity $app;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23511(BlockedAppEntity blockedAppEntity, Continuation<? super C23511> continuation) {
            super(2, continuation);
            this.$app = blockedAppEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23511(this.$app, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23511) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.toggleAppForceLock(this.$app, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void toggleAppForceLock(BlockedAppEntity app) {
        Intrinsics.checkNotNullParameter(app, "app");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23511(app, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$activateAppHardBlock$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$activateAppHardBlock$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {176}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23341 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BlockedAppEntity $app;
        final /* synthetic */ int $durationMinutes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23341(BlockedAppEntity blockedAppEntity, int i, Continuation<? super C23341> continuation) {
            super(2, continuation);
            this.$app = blockedAppEntity;
            this.$durationMinutes = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23341(this.$app, this.$durationMinutes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23341) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.activateAppHardBlock(MainViewModel.this.getApplication(), this.$app, this.$durationMinutes, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void activateAppHardBlock(BlockedAppEntity app, int durationMinutes) {
        Intrinsics.checkNotNullParameter(app, "app");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23341(app, durationMinutes, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$setAppDailyLimit$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$setAppDailyLimit$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {182}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23481 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BlockedAppEntity $app;
        final /* synthetic */ int $dailyLimitMinutes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23481(BlockedAppEntity blockedAppEntity, int i, Continuation<? super C23481> continuation) {
            super(2, continuation);
            this.$app = blockedAppEntity;
            this.$dailyLimitMinutes = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23481(this.$app, this.$dailyLimitMinutes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23481) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.updateAppDailyLimit(this.$app, this.$dailyLimitMinutes, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void setAppDailyLimit(BlockedAppEntity app, int dailyLimitMinutes) {
        Intrinsics.checkNotNullParameter(app, "app");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23481(app, dailyLimitMinutes, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$deleteApp$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$deleteApp$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {188}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BlockedAppEntity $app;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23421(BlockedAppEntity blockedAppEntity, Continuation<? super C23421> continuation) {
            super(2, continuation);
            this.$app = blockedAppEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23421(this.$app, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23421) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.removeApp(this.$app, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void deleteApp(BlockedAppEntity app) {
        Intrinsics.checkNotNullParameter(app, "app");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23421(app, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$addKeyword$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$addKeyword$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {194}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $keyword;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23401(String str, Continuation<? super C23401> continuation) {
            super(2, continuation);
            this.$keyword = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23401(this.$keyword, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23401) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.addKeyword(this.$keyword, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void addKeyword(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23401(keyword, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$toggleKeyword$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$toggleKeyword$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {200}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23531 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BlockedKeywordEntity $keyword;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23531(BlockedKeywordEntity blockedKeywordEntity, Continuation<? super C23531> continuation) {
            super(2, continuation);
            this.$keyword = blockedKeywordEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23531(this.$keyword, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23531) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.toggleKeyword(this.$keyword, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void toggleKeyword(BlockedKeywordEntity keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23531(keyword, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$deleteKeyword$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$deleteKeyword$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {ComposerKt.referenceKey}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BlockedKeywordEntity $keyword;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23431(BlockedKeywordEntity blockedKeywordEntity, Continuation<? super C23431> continuation) {
            super(2, continuation);
            this.$keyword = blockedKeywordEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23431(this.$keyword, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23431) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.removeKeyword(this.$keyword, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void deleteKeyword(BlockedKeywordEntity keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23431(keyword, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$toggleCategoryPack$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$toggleCategoryPack$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {217}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $category;
        final /* synthetic */ List<String> $domains;
        final /* synthetic */ boolean $enable;
        final /* synthetic */ List<String> $keywordsToAdd;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23521(List<String> list, String str, List<String> list2, boolean z, Continuation<? super C23521> continuation) {
            super(2, continuation);
            this.$domains = list;
            this.$category = str;
            this.$keywordsToAdd = list2;
            this.$enable = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23521(this.$domains, this.$category, this.$keywordsToAdd, this.$enable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23521) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.toggleCategoryPack(this.$domains, this.$category, this.$keywordsToAdd, this.$enable, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void toggleCategoryPack(List<String> domains, String category, List<String> keywordsToAdd, boolean enable) {
        Intrinsics.checkNotNullParameter(domains, "domains");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(keywordsToAdd, "keywordsToAdd");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23521(domains, category, keywordsToAdd, enable, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$activateCategoryPackHardBlock$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$activateCategoryPackHardBlock$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {228}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $category;
        final /* synthetic */ List<String> $domains;
        final /* synthetic */ int $durationMinutes;
        final /* synthetic */ List<String> $keywordsToAdd;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23351(List<String> list, String str, List<String> list2, int i, Continuation<? super C23351> continuation) {
            super(2, continuation);
            this.$domains = list;
            this.$category = str;
            this.$keywordsToAdd = list2;
            this.$durationMinutes = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23351(this.$domains, this.$category, this.$keywordsToAdd, this.$durationMinutes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.activateCategoryPackHardBlock(this.$domains, this.$category, this.$keywordsToAdd, this.$durationMinutes, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void activateCategoryPackHardBlock(List<String> domains, String category, List<String> keywordsToAdd, int durationMinutes) {
        Intrinsics.checkNotNullParameter(domains, "domains");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(keywordsToAdd, "keywordsToAdd");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23351(domains, category, keywordsToAdd, durationMinutes, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$togglePackDomain$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$togglePackDomain$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {234}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23541 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $category;
        final /* synthetic */ String $domain;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23541(String str, String str2, Continuation<? super C23541> continuation) {
            super(2, continuation);
            this.$domain = str;
            this.$category = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23541(this.$domain, this.$category, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23541) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.togglePackDomain(this.$domain, this.$category, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void togglePackDomain(String domain, String category) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(category, "category");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23541(domain, category, null), 3, null);
    }

    public static /* synthetic */ void addCustomSchedule$default(MainViewModel mainViewModel, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        String str7;
        String str8;
        if ((i & 16) == 0) {
            str7 = str5;
        } else {
            str7 = "";
        }
        if ((i & 32) == 0) {
            str8 = str6;
        } else {
            str8 = "";
        }
        mainViewModel.addCustomSchedule(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$addCustomSchedule$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$addCustomSchedule$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {247}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23381 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $categoriesCsv;
        final /* synthetic */ String $customDomainsCsv;
        final /* synthetic */ String $daysCsv;
        final /* synthetic */ String $endTime;
        final /* synthetic */ String $name;
        final /* synthetic */ String $startTime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23381(String str, String str2, String str3, String str4, String str5, String str6, Continuation<? super C23381> continuation) {
            super(2, continuation);
            this.$name = str;
            this.$startTime = str2;
            this.$endTime = str3;
            this.$daysCsv = str4;
            this.$categoriesCsv = str5;
            this.$customDomainsCsv = str6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23381(this.$name, this.$startTime, this.$endTime, this.$daysCsv, this.$categoriesCsv, this.$customDomainsCsv, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23381) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.addSchedule(this.$name, this.$startTime, this.$endTime, this.$daysCsv, this.$categoriesCsv, this.$customDomainsCsv, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void addCustomSchedule(String name, String startTime, String endTime, String daysCsv, String categoriesCsv, String customDomainsCsv) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(daysCsv, "daysCsv");
        Intrinsics.checkNotNullParameter(categoriesCsv, "categoriesCsv");
        Intrinsics.checkNotNullParameter(customDomainsCsv, "customDomainsCsv");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23381(name, startTime, endTime, daysCsv, categoriesCsv, customDomainsCsv, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$updateCustomSchedule$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$updateCustomSchedule$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {253}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ScheduleRuleEntity $rule;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23581(ScheduleRuleEntity scheduleRuleEntity, Continuation<? super C23581> continuation) {
            super(2, continuation);
            this.$rule = scheduleRuleEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23581(this.$rule, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23581) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.updateSchedule(this.$rule, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void updateCustomSchedule(ScheduleRuleEntity rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23581(rule, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$toggleSchedule$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$toggleSchedule$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {259}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ScheduleRuleEntity $rule;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23551(ScheduleRuleEntity scheduleRuleEntity, Continuation<? super C23551> continuation) {
            super(2, continuation);
            this.$rule = scheduleRuleEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23551(this.$rule, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23551) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.toggleSchedule(this.$rule, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void toggleSchedule(ScheduleRuleEntity rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23551(rule, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$deleteSchedule$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$deleteSchedule$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {265}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23441 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ScheduleRuleEntity $rule;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23441(ScheduleRuleEntity scheduleRuleEntity, Continuation<? super C23441> continuation) {
            super(2, continuation);
            this.$rule = scheduleRuleEntity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23441(this.$rule, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23441) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.removeSchedule(this.$rule, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void deleteSchedule(ScheduleRuleEntity rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23441(rule, null), 3, null);
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.ui.MainViewModel$clearLogs$1 */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(m89d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m90d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.ui.MainViewModel$clearLogs$1", m100f = "MainViewModel.kt", m101i = {}, m102l = {271}, m103m = "invokeSuspend", m104n = {}, m105s = {})
    static final class C23411 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C23411(Continuation<? super C23411> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C23411(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C23411) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (MainViewModel.this.repository.clearLogs(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void clearLogs() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C23411(null), 3, null);
    }
}
