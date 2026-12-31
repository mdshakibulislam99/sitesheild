package com.siteshield.blocker.data;

import android.content.Context;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.autofill.HintConstants;
import com.siteshield.blocker.usage.UsageTracker;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: BlockerRepository.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m89d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b?\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bJ*\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001b2\b\b\u0002\u0010 \u001a\u00020\u001b2\b\b\u0002\u0010!\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010&J\u0016\u0010'\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010&J&\u0010(\u001a\u00020$2\u0006\u0010)\u001a\u00020*2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020,H\u0086@¢\u0006\u0002\u0010-J\u001e\u0010.\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020,H\u0086@¢\u0006\u0002\u00100J\u0016\u00101\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010&J(\u00102\u001a\u00020$2\u0006\u00103\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u001b2\b\b\u0002\u0010 \u001a\u00020\u001bH\u0086@¢\u0006\u0002\u00105J\u0016\u00106\u001a\u00020$2\u0006\u00107\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u00108J\u0016\u00109\u001a\u00020$2\u0006\u00107\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u00108J&\u0010:\u001a\u00020$2\u0006\u0010)\u001a\u00020*2\u0006\u00107\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020,H\u0086@¢\u0006\u0002\u0010;J\u001e\u0010<\u001a\u00020$2\u0006\u00107\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020,H\u0086@¢\u0006\u0002\u0010=J\u0016\u0010>\u001a\u00020$2\u0006\u00107\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u00108J\u0016\u0010?\u001a\u00020$2\u0006\u0010@\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010AJ\u0016\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010DJ\u0016\u0010E\u001a\u00020$2\u0006\u0010C\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010DJ:\u0010F\u001a\u00020$2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001b0\n2\u0006\u0010 \u001a\u00020\u001b2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u001b0\n2\u0006\u0010I\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010JJ:\u0010K\u001a\u00020$2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001b0\n2\u0006\u0010 \u001a\u00020\u001b2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u001b0\n2\u0006\u0010+\u001a\u00020,H\u0086@¢\u0006\u0002\u0010LJ\u001e\u0010M\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010NJB\u0010O\u001a\u00020$2\u0006\u00103\u001a\u00020\u001b2\u0006\u0010P\u001a\u00020\u001b2\u0006\u0010Q\u001a\u00020\u001b2\u0006\u0010R\u001a\u00020\u001b2\b\b\u0002\u0010S\u001a\u00020\u001b2\b\b\u0002\u0010T\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010UJ\u0016\u0010V\u001a\u00020$2\u0006\u0010W\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010XJ\u0016\u0010Y\u001a\u00020$2\u0006\u0010W\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010XJ\u0016\u0010Z\u001a\u00020$2\u0006\u0010W\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010XJ\u000e\u0010[\u001a\u00020$H\u0086@¢\u0006\u0002\u0010\\J\u000e\u0010]\u001a\u00020$H\u0086@¢\u0006\u0002\u0010\\J \u0010^\u001a\u0004\u0018\u00010\u000f2\u0006\u0010)\u001a\u00020*2\u0006\u00104\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010_J\u0016\u0010`\u001a\u00020$2\u0006\u00107\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u00108J \u0010a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010)\u001a\u00020*2\u0006\u0010b\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010_J(\u0010c\u001a\u00020$2\u0006\u0010d\u001a\u00020\u001b2\u0006\u0010e\u001a\u00020\u001e2\b\u0010f\u001a\u0004\u0018\u00010\u001bH\u0086@¢\u0006\u0002\u0010gJ\u0010\u0010h\u001a\u00020\u001e2\u0006\u0010W\u001a\u00020\u0015H\u0002J\u0010\u0010i\u001a\u00020,2\u0006\u0010j\u001a\u00020\u001bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\rR\u001d\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\r¨\u0006k"}, m90d2 = {"Lcom/siteshield/blocker/data/BlockerRepository;", "", "database", "Lcom/siteshield/blocker/data/AppDatabase;", "<init>", "(Lcom/siteshield/blocker/data/AppDatabase;)V", "dao", "Lcom/siteshield/blocker/data/BlockedSiteDao;", "blockedSites", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/siteshield/blocker/data/BlockedSiteEntity;", "getBlockedSites", "()Lkotlinx/coroutines/flow/Flow;", "blockedApps", "Lcom/siteshield/blocker/data/BlockedAppEntity;", "getBlockedApps", "blockedKeywords", "Lcom/siteshield/blocker/data/BlockedKeywordEntity;", "getBlockedKeywords", "schedules", "Lcom/siteshield/blocker/data/ScheduleRuleEntity;", "getSchedules", "recentLogs", "Lcom/siteshield/blocker/data/DnsLogEntity;", "getRecentLogs", "normalizeDomain", "", "raw", "addSite", "", "rawDomain", "category", "includeSubdomains", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toggleSite", "", "site", "(Lcom/siteshield/blocker/data/BlockedSiteEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toggleSiteForceLock", "activateSiteHardBlock", "context", "Landroid/content/Context;", "durationMinutes", "", "(Landroid/content/Context;Lcom/siteshield/blocker/data/BlockedSiteEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSiteDailyLimit", "dailyLimitMinutes", "(Lcom/siteshield/blocker/data/BlockedSiteEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeSite", "addApp", HintConstants.AUTOFILL_HINT_NAME, "packageName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toggleApp", "app", "(Lcom/siteshield/blocker/data/BlockedAppEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toggleAppForceLock", "activateAppHardBlock", "(Landroid/content/Context;Lcom/siteshield/blocker/data/BlockedAppEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAppDailyLimit", "(Lcom/siteshield/blocker/data/BlockedAppEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeApp", "addKeyword", "rawKeyword", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toggleKeyword", "keyword", "(Lcom/siteshield/blocker/data/BlockedKeywordEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeKeyword", "toggleCategoryPack", "domains", "keywordsToAdd", "enable", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activateCategoryPackHardBlock", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "togglePackDomain", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addSchedule", "startTime", "endTime", "daysCsv", "categoriesCsv", "customDomainsCsv", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSchedule", "rule", "(Lcom/siteshield/blocker/data/ScheduleRuleEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toggleSchedule", "removeSchedule", "clearLogs", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetDailyUsageCounters", "findBlockingApp", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordAppIntercept", "findBlockingRule", "queriedUrlOrHost", "recordQuery", "domain", "blocked", "matchedRule", "(Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isScheduleActiveNow", "parseMinutes", "hhmm", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public final class BlockerRepository {
    public static final int $stable = 8;
    private final Flow<List<BlockedAppEntity>> blockedApps;
    private final Flow<List<BlockedKeywordEntity>> blockedKeywords;
    private final Flow<List<BlockedSiteEntity>> blockedSites;
    private final BlockedSiteDao dao;
    private final AppDatabase database;
    private final Flow<List<DnsLogEntity>> recentLogs;
    private final Flow<List<ScheduleRuleEntity>> schedules;

    /* JADX INFO: renamed from: com.siteshield.blocker.data.BlockerRepository$activateAppHardBlock$1 */
    /* JADX INFO: compiled from: BlockerRepository.kt */
    @Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.data.BlockerRepository", m100f = "BlockerRepository.kt", m101i = {0, 0}, m102l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR}, m103m = "activateAppHardBlock", m104n = {"context", "until"}, m105s = {"L$0", "J$0"})
    static final class C23211 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C23211(Continuation<? super C23211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BlockerRepository.this.activateAppHardBlock(null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.data.BlockerRepository$activateCategoryPackHardBlock$1 */
    /* JADX INFO: compiled from: BlockerRepository.kt */
    @Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.data.BlockerRepository", m100f = "BlockerRepository.kt", m101i = {0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 3, 3, 4, 4}, m102l = {208, 241, 242, 245, 258, 259}, m103m = "activateCategoryPackHardBlock", m104n = {"this", "domains", "category", "keywordsToAdd", "until", "this", "keywordsToAdd", "toUpdate", "this", "keywordsToAdd", "this", "keywordsToAdd", "this", "kwToUpdate"}, m105s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    static final class C23221 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C23221(Continuation<? super C23221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BlockerRepository.this.activateCategoryPackHardBlock(null, null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.data.BlockerRepository$activateSiteHardBlock$1 */
    /* JADX INFO: compiled from: BlockerRepository.kt */
    @Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.data.BlockerRepository", m100f = "BlockerRepository.kt", m101i = {0, 0}, m102l = {58}, m103m = "activateSiteHardBlock", m104n = {"context", "until"}, m105s = {"L$0", "J$0"})
    static final class C23231 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C23231(Continuation<? super C23231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BlockerRepository.this.activateSiteHardBlock(null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.data.BlockerRepository$addSite$1 */
    /* JADX INFO: compiled from: BlockerRepository.kt */
    @Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.data.BlockerRepository", m100f = "BlockerRepository.kt", m101i = {}, m102l = {32}, m103m = "addSite", m104n = {}, m105s = {})
    static final class C23241 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C23241(Continuation<? super C23241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BlockerRepository.this.addSite(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.data.BlockerRepository$findBlockingApp$1 */
    /* JADX INFO: compiled from: BlockerRepository.kt */
    @Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.data.BlockerRepository", m100f = "BlockerRepository.kt", m101i = {0, 0, 1}, m102l = {332, 340}, m103m = "findBlockingApp", m104n = {"this", "context", "app"}, m105s = {"L$0", "L$1", "L$0"})
    static final class C23251 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C23251(Continuation<? super C23251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BlockerRepository.this.findBlockingApp(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.data.BlockerRepository$findBlockingRule$1 */
    /* JADX INFO: compiled from: BlockerRepository.kt */
    @Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.data.BlockerRepository", m100f = "BlockerRepository.kt", m101i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3}, m102l = {372, 376, 383, 387}, m103m = "findBlockingRule", m104n = {"this", "context", "rawLower", "host", "hostNoWww", "nowMs", "this", "rawLower", "host", "hostNoWww", "enabledSites", "nowMs", "scheduleOnlyMode", "focusSessionActive", "this", "rawLower", "host", "hostNoWww", "enabledSites", "activeSchedules", "nowMs", "scheduleOnlyMode", "focusSessionActive", "kw"}, m105s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "Z$0", "Z$1", "L$0"})
    static final class C23261 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C23261(Continuation<? super C23261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BlockerRepository.this.findBlockingRule(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.data.BlockerRepository$recordAppIntercept$1 */
    /* JADX INFO: compiled from: BlockerRepository.kt */
    @Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.data.BlockerRepository", m100f = "BlockerRepository.kt", m101i = {0, 0}, m102l = {353, 354}, m103m = "recordAppIntercept", m104n = {"this", "app"}, m105s = {"L$0", "L$1"})
    static final class C23271 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C23271(Continuation<? super C23271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BlockerRepository.this.recordAppIntercept(null, this);
        }
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.data.BlockerRepository$recordQuery$1 */
    /* JADX INFO: compiled from: BlockerRepository.kt */
    @Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.data.BlockerRepository", m100f = "BlockerRepository.kt", m101i = {0, 0, 0, 0}, m102l = {427, 429}, m103m = "recordQuery", m104n = {"this", "domain", "matchedRule", "blocked"}, m105s = {"L$0", "L$1", "L$2", "Z$0"})
    static final class C23281 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C23281(Continuation<? super C23281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BlockerRepository.this.recordQuery(null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.data.BlockerRepository$resetDailyUsageCounters$1 */
    /* JADX INFO: compiled from: BlockerRepository.kt */
    @Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.data.BlockerRepository", m100f = "BlockerRepository.kt", m101i = {0}, m102l = {323, 324}, m103m = "resetDailyUsageCounters", m104n = {"this"}, m105s = {"L$0"})
    static final class C23291 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C23291(Continuation<? super C23291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BlockerRepository.this.resetDailyUsageCounters(this);
        }
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.data.BlockerRepository$toggleCategoryPack$1 */
    /* JADX INFO: compiled from: BlockerRepository.kt */
    @Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.data.BlockerRepository", m100f = "BlockerRepository.kt", m101i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 4, 4}, m102l = {150, 177, 178, 186, 188, 195}, m103m = "toggleCategoryPack", m104n = {"this", "domains", "category", "keywordsToAdd", "enable", "this", "keywordsToAdd", "toUpdate", "enable", "this", "keywordsToAdd", "enable", "this", "keywordsToAdd"}, m105s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1"})
    static final class C23301 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C23301(Continuation<? super C23301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BlockerRepository.this.toggleCategoryPack(null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.siteshield.blocker.data.BlockerRepository$togglePackDomain$1 */
    /* JADX INFO: compiled from: BlockerRepository.kt */
    @Metadata(m91k = 3, m92mv = {2, 0, 0}, m94xi = 48)
    @DebugMetadata(m99c = "com.siteshield.blocker.data.BlockerRepository", m100f = "BlockerRepository.kt", m101i = {0, 0, 0}, m102l = {266, 271, 273}, m103m = "togglePackDomain", m104n = {"this", "category", "clean"}, m105s = {"L$0", "L$1", "L$2"})
    static final class C23311 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C23311(Continuation<? super C23311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BlockerRepository.this.togglePackDomain(null, null, this);
        }
    }

    public BlockerRepository(AppDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        this.database = database;
        this.dao = this.database.blockedSiteDao();
        this.blockedSites = this.dao.observeAllSites();
        this.blockedApps = this.dao.observeAllApps();
        this.blockedKeywords = this.dao.observeAllKeywords();
        this.schedules = this.dao.observeSchedules();
        this.recentLogs = this.dao.observeRecentLogs();
    }

    public final Flow<List<BlockedSiteEntity>> getBlockedSites() {
        return this.blockedSites;
    }

    public final Flow<List<BlockedAppEntity>> getBlockedApps() {
        return this.blockedApps;
    }

    public final Flow<List<BlockedKeywordEntity>> getBlockedKeywords() {
        return this.blockedKeywords;
    }

    public final Flow<List<ScheduleRuleEntity>> getSchedules() {
        return this.schedules;
    }

    public final Flow<List<DnsLogEntity>> getRecentLogs() {
        return this.recentLogs;
    }

    public final String normalizeDomain(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String lowerCase = StringsKt.trim((CharSequence) raw).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.trimEnd(StringsKt.removePrefix(StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.removePrefix(StringsKt.removePrefix(lowerCase, (CharSequence) "https://"), (CharSequence) "http://"), "/", (String) null, 2, (Object) null), "?", (String) null, 2, (Object) null), ":", (String) null, 2, (Object) null), (CharSequence) "*."), '.');
    }

    public static /* synthetic */ Object addSite$default(BlockerRepository blockerRepository, String str, String str2, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "Custom";
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return blockerRepository.addSite(str, str2, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object addSite(String rawDomain, String str, boolean includeSubdomains, Continuation<? super Boolean> continuation) {
        C23241 c23241;
        if (continuation instanceof C23241) {
            c23241 = (C23241) continuation;
            if ((c23241.label & Integer.MIN_VALUE) != 0) {
                c23241.label -= Integer.MIN_VALUE;
            } else {
                c23241 = new C23241(continuation);
            }
        } else {
            c23241 = new C23241(continuation);
        }
        Object $result = c23241.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c23241.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String clean = normalizeDomain(rawDomain);
                if (StringsKt.isBlank(clean) || !StringsKt.contains$default((CharSequence) clean, (CharSequence) ".", false, 2, (Object) null)) {
                    return Boxing.boxBoolean(false);
                }
                BlockedSiteDao blockedSiteDao = this.dao;
                BlockedSiteEntity blockedSiteEntity = new BlockedSiteEntity(0L, clean, str, true, includeSubdomains, false, 0L, 0, 0, 0L, 0L, 2017, null);
                c23241.label = 1;
                if (blockedSiteDao.insertSite(blockedSiteEntity, c23241) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Boxing.boxBoolean(true);
    }

    public final Object toggleSite(BlockedSiteEntity site, Continuation<? super Unit> continuation) {
        Object objUpdateSite;
        return (site.getHardBlockUntilMs() <= System.currentTimeMillis() && (objUpdateSite = this.dao.updateSite(site.copy((1559 & 1) != 0 ? site.id : 0L, (1559 & 2) != 0 ? site.domain : null, (1559 & 4) != 0 ? site.category : null, (1559 & 8) != 0 ? site.enabled : site.getEnabled() ^ true, (1559 & 16) != 0 ? site.includeSubdomains : false, (1559 & 32) != 0 ? site.forceLocked : false, (1559 & 64) != 0 ? site.hardBlockUntilMs : 0L, (1559 & 128) != 0 ? site.dailyLimitMinutes : 0, (1559 & 256) != 0 ? site.usedMinutesToday : 0, (1559 & 512) != 0 ? site.blockedHits : 0L, (1559 & 1024) != 0 ? site.createdAt : 0L), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objUpdateSite : Unit.INSTANCE;
    }

    public final Object toggleSiteForceLock(BlockedSiteEntity site, Continuation<? super Unit> continuation) {
        Object objUpdateSite;
        return (site.getHardBlockUntilMs() <= System.currentTimeMillis() && (objUpdateSite = this.dao.updateSite(site.copy((1559 & 1) != 0 ? site.id : 0L, (1559 & 2) != 0 ? site.domain : null, (1559 & 4) != 0 ? site.category : null, (1559 & 8) != 0 ? site.enabled : false, (1559 & 16) != 0 ? site.includeSubdomains : false, (1559 & 32) != 0 ? site.forceLocked : site.getForceLocked() ^ true, (1559 & 64) != 0 ? site.hardBlockUntilMs : 0L, (1559 & 128) != 0 ? site.dailyLimitMinutes : 0, (1559 & 256) != 0 ? site.usedMinutesToday : 0, (1559 & 512) != 0 ? site.blockedHits : 0L, (1559 & 1024) != 0 ? site.createdAt : 0L), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objUpdateSite : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object activateSiteHardBlock(Context context, BlockedSiteEntity site, int durationMinutes, Continuation<? super Unit> continuation) {
        C23231 c23231;
        Context context2;
        long until;
        if (continuation instanceof C23231) {
            c23231 = (C23231) continuation;
            if ((c23231.label & Integer.MIN_VALUE) != 0) {
                c23231.label -= Integer.MIN_VALUE;
            } else {
                c23231 = new C23231(continuation);
            }
        } else {
            c23231 = new C23231(continuation);
        }
        Object $result = c23231.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c23231.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                long now = System.currentTimeMillis();
                if (site.getHardBlockUntilMs() > now) {
                    return Unit.INSTANCE;
                }
                long until2 = (((long) RangesKt.coerceAtLeast(durationMinutes, 1)) * 60000) + now;
                BlockedSiteDao blockedSiteDao = this.dao;
                BlockedSiteEntity blockedSiteEntityCopy = site.copy((1559 & 1) != 0 ? site.id : 0L, (1559 & 2) != 0 ? site.domain : null, (1559 & 4) != 0 ? site.category : null, (1559 & 8) != 0 ? site.enabled : true, (1559 & 16) != 0 ? site.includeSubdomains : false, (1559 & 32) != 0 ? site.forceLocked : true, (1559 & 64) != 0 ? site.hardBlockUntilMs : until2, (1559 & 128) != 0 ? site.dailyLimitMinutes : 0, (1559 & 256) != 0 ? site.usedMinutesToday : 0, (1559 & 512) != 0 ? site.blockedHits : 0L, (1559 & 1024) != 0 ? site.createdAt : 0L);
                c23231.L$0 = context;
                c23231.J$0 = until2;
                c23231.label = 1;
                if (blockedSiteDao.updateSite(blockedSiteEntityCopy, c23231) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                context2 = context;
                until = until2;
                break;
            case 1:
                until = c23231.J$0;
                context2 = (Context) c23231.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ForceModePrefs.INSTANCE.registerHardBlockLockUntil(context2, until);
        return Unit.INSTANCE;
    }

    public final Object updateSiteDailyLimit(BlockedSiteEntity site, int dailyLimitMinutes, Continuation<? super Unit> continuation) {
        Object objUpdateSite;
        return (site.getHardBlockUntilMs() <= System.currentTimeMillis() && (objUpdateSite = this.dao.updateSite(site.copy((1559 & 1) != 0 ? site.id : 0L, (1559 & 2) != 0 ? site.domain : null, (1559 & 4) != 0 ? site.category : null, (1559 & 8) != 0 ? site.enabled : false, (1559 & 16) != 0 ? site.includeSubdomains : false, (1559 & 32) != 0 ? site.forceLocked : false, (1559 & 64) != 0 ? site.hardBlockUntilMs : 0L, (1559 & 128) != 0 ? site.dailyLimitMinutes : RangesKt.coerceAtLeast(dailyLimitMinutes, 0), (1559 & 256) != 0 ? site.usedMinutesToday : 0, (1559 & 512) != 0 ? site.blockedHits : 0L, (1559 & 1024) != 0 ? site.createdAt : 0L), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objUpdateSite : Unit.INSTANCE;
    }

    public final Object removeSite(BlockedSiteEntity site, Continuation<? super Unit> continuation) {
        Object objDeleteSite;
        return (site.getHardBlockUntilMs() <= System.currentTimeMillis() && (objDeleteSite = this.dao.deleteSite(site, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objDeleteSite : Unit.INSTANCE;
    }

    public static /* synthetic */ Object addApp$default(BlockerRepository blockerRepository, String str, String str2, String str3, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "Social";
        }
        return blockerRepository.addApp(str, str2, str3, continuation);
    }

    public final Object addApp(String name, String packageName, String category, Continuation<? super Unit> continuation) {
        String cleanPkg = StringsKt.trim((CharSequence) packageName).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(cleanPkg, "toLowerCase(...)");
        if (StringsKt.isBlank(name) || !StringsKt.contains$default((CharSequence) cleanPkg, (CharSequence) ".", false, 2, (Object) null)) {
            return Unit.INSTANCE;
        }
        Object objInsertApp = this.dao.insertApp(new BlockedAppEntity(0L, StringsKt.trim((CharSequence) name).toString(), cleanPkg, category, true, false, 0L, 0, 0, 0L, 993, null), continuation);
        return objInsertApp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertApp : Unit.INSTANCE;
    }

    public final Object toggleApp(BlockedAppEntity app, Continuation<? super Unit> continuation) {
        Object objUpdateApp;
        return (app.getHardBlockUntilMs() <= System.currentTimeMillis() && (objUpdateApp = this.dao.updateApp(app.copy((527 & 1) != 0 ? app.id : 0L, (527 & 2) != 0 ? app.name : null, (527 & 4) != 0 ? app.packageName : null, (527 & 8) != 0 ? app.category : null, (527 & 16) != 0 ? app.enabled : app.getEnabled() ^ true, (527 & 32) != 0 ? app.forceLocked : false, (527 & 64) != 0 ? app.hardBlockUntilMs : 0L, (527 & 128) != 0 ? app.dailyLimitMinutes : 0, (527 & 256) != 0 ? app.usedMinutesToday : 0, (527 & 512) != 0 ? app.blockedLaunches : 0L), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objUpdateApp : Unit.INSTANCE;
    }

    public final Object toggleAppForceLock(BlockedAppEntity app, Continuation<? super Unit> continuation) {
        Object objUpdateApp;
        return (app.getHardBlockUntilMs() <= System.currentTimeMillis() && (objUpdateApp = this.dao.updateApp(app.copy((527 & 1) != 0 ? app.id : 0L, (527 & 2) != 0 ? app.name : null, (527 & 4) != 0 ? app.packageName : null, (527 & 8) != 0 ? app.category : null, (527 & 16) != 0 ? app.enabled : false, (527 & 32) != 0 ? app.forceLocked : app.getForceLocked() ^ true, (527 & 64) != 0 ? app.hardBlockUntilMs : 0L, (527 & 128) != 0 ? app.dailyLimitMinutes : 0, (527 & 256) != 0 ? app.usedMinutesToday : 0, (527 & 512) != 0 ? app.blockedLaunches : 0L), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objUpdateApp : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object activateAppHardBlock(Context context, BlockedAppEntity app, int durationMinutes, Continuation<? super Unit> continuation) {
        C23211 c23211;
        Context context2;
        long until;
        if (continuation instanceof C23211) {
            c23211 = (C23211) continuation;
            if ((c23211.label & Integer.MIN_VALUE) != 0) {
                c23211.label -= Integer.MIN_VALUE;
            } else {
                c23211 = new C23211(continuation);
            }
        } else {
            c23211 = new C23211(continuation);
        }
        Object $result = c23211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c23211.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                long now = System.currentTimeMillis();
                if (app.getHardBlockUntilMs() > now) {
                    return Unit.INSTANCE;
                }
                long until2 = now + (((long) RangesKt.coerceAtLeast(durationMinutes, 1)) * 60000);
                BlockedSiteDao blockedSiteDao = this.dao;
                BlockedAppEntity blockedAppEntityCopy = app.copy((527 & 1) != 0 ? app.id : 0L, (527 & 2) != 0 ? app.name : null, (527 & 4) != 0 ? app.packageName : null, (527 & 8) != 0 ? app.category : null, (527 & 16) != 0 ? app.enabled : true, (527 & 32) != 0 ? app.forceLocked : true, (527 & 64) != 0 ? app.hardBlockUntilMs : until2, (527 & 128) != 0 ? app.dailyLimitMinutes : 0, (527 & 256) != 0 ? app.usedMinutesToday : 0, (527 & 512) != 0 ? app.blockedLaunches : 0L);
                c23211.L$0 = context;
                c23211.J$0 = until2;
                c23211.label = 1;
                if (blockedSiteDao.updateApp(blockedAppEntityCopy, c23211) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                context2 = context;
                until = until2;
                break;
            case 1:
                until = c23211.J$0;
                context2 = (Context) c23211.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ForceModePrefs.INSTANCE.registerHardBlockLockUntil(context2, until);
        return Unit.INSTANCE;
    }

    public final Object updateAppDailyLimit(BlockedAppEntity app, int dailyLimitMinutes, Continuation<? super Unit> continuation) {
        Object objUpdateApp;
        return (app.getHardBlockUntilMs() <= System.currentTimeMillis() && (objUpdateApp = this.dao.updateApp(app.copy((527 & 1) != 0 ? app.id : 0L, (527 & 2) != 0 ? app.name : null, (527 & 4) != 0 ? app.packageName : null, (527 & 8) != 0 ? app.category : null, (527 & 16) != 0 ? app.enabled : false, (527 & 32) != 0 ? app.forceLocked : false, (527 & 64) != 0 ? app.hardBlockUntilMs : 0L, (527 & 128) != 0 ? app.dailyLimitMinutes : RangesKt.coerceAtLeast(dailyLimitMinutes, 0), (527 & 256) != 0 ? app.usedMinutesToday : 0, (527 & 512) != 0 ? app.blockedLaunches : 0L), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objUpdateApp : Unit.INSTANCE;
    }

    public final Object removeApp(BlockedAppEntity app, Continuation<? super Unit> continuation) {
        Object objDeleteApp;
        return (app.getHardBlockUntilMs() <= System.currentTimeMillis() && (objDeleteApp = this.dao.deleteApp(app, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objDeleteApp : Unit.INSTANCE;
    }

    public final Object addKeyword(String rawKeyword, Continuation<? super Unit> continuation) {
        Object objInsertKeyword;
        String clean = StringsKt.trim((CharSequence) rawKeyword).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(clean, "toLowerCase(...)");
        return (clean.length() >= 2 && (objInsertKeyword = this.dao.insertKeyword(new BlockedKeywordEntity(0L, clean, true, false, 0L, 25, null), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objInsertKeyword : Unit.INSTANCE;
    }

    public final Object toggleKeyword(BlockedKeywordEntity keyword, Continuation<? super Unit> continuation) {
        Object objUpdateKeyword = this.dao.updateKeyword(keyword.copy((19 & 1) != 0 ? keyword.id : 0L, (19 & 2) != 0 ? keyword.keyword : null, (19 & 4) != 0 ? keyword.enabled : !keyword.getEnabled(), (19 & 8) != 0 ? keyword.forceLocked : false, (19 & 16) != 0 ? keyword.matchedHits : 0L), continuation);
        return objUpdateKeyword == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateKeyword : Unit.INSTANCE;
    }

    public final Object removeKeyword(BlockedKeywordEntity keyword, Continuation<? super Unit> continuation) {
        Object objDeleteKeyword = this.dao.deleteKeyword(keyword, continuation);
        return objDeleteKeyword == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteKeyword : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x037c  */
    /* JADX WARN: Code duplicated, block: B:102:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:105:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:111:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:113:0x03e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x03bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0376 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0299 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x027f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x01d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x018b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x011f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x00cf A[LOOP:5: B:22:0x00c9->B:24:0x00cf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x010b  */
    /* JADX WARN: Code duplicated, block: B:50:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:52:0x01f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:55:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:58:0x0205  */
    /* JADX WARN: Code duplicated, block: B:60:0x021b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x0220  */
    /* JADX WARN: Code duplicated, block: B:65:0x022d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x022f  */
    /* JADX WARN: Code duplicated, block: B:69:0x024b A[LOOP:2: B:67:0x0245->B:69:0x024b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x0285  */
    /* JADX WARN: Code duplicated, block: B:75:0x0294  */
    /* JADX WARN: Code duplicated, block: B:76:0x0296  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x02bd A[LOOP:4: B:80:0x02b7->B:82:0x02bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:87:0x030a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:90:0x030e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0322 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:96:0x0349 A[LOOP:0: B:94:0x0343->B:96:0x0349, LOOP_END] */
    public final Object toggleCategoryPack(List<String> list, String str, List<String> list2, boolean enable, Continuation<? super Unit> continuation) {
        C23301 c23301;
        String category;
        List<String> list3;
        Object allSitesOnce;
        BlockerRepository blockerRepository;
        boolean enable2;
        List keywordsToAdd;
        Map destination$iv$iv;
        List toInsert;
        ArrayList arrayList;
        Iterator<String> it;
        BlockerRepository blockerRepository2;
        BlockedSiteDao blockedSiteDao;
        List list4;
        BlockerRepository blockerRepository3;
        List<BlockedSiteEntity> list5;
        String domain;
        BlockedSiteEntity existing;
        boolean enable3;
        List keywordsToAdd2;
        BlockerRepository blockerRepository4;
        BlockedSiteDao blockedSiteDao2;
        Object enabledKeywords;
        Collection destination$iv$iv2;
        Collection destination$iv$iv3;
        Collection destination$iv$iv4;
        List kwToInsert;
        BlockedSiteDao blockedSiteDao3;
        String it2;
        boolean z;
        Map destination$iv$iv5;
        Collection destination$iv$iv6;
        List kwToDisable;
        BlockedSiteDao blockedSiteDao4;
        BlockedKeywordEntity existingKw;
        BlockedKeywordEntity blockedKeywordEntityCopy;
        if (continuation instanceof C23301) {
            c23301 = (C23301) continuation;
            if ((c23301.label & Integer.MIN_VALUE) != 0) {
                c23301.label -= Integer.MIN_VALUE;
            } else {
                c23301 = new C23301(continuation);
            }
        } else {
            c23301 = new C23301(continuation);
        }
        Object $result = c23301.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c23301.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                category = str;
                list3 = list;
                BlockedSiteDao blockedSiteDao5 = this.dao;
                c23301.L$0 = this;
                c23301.L$1 = list3;
                c23301.L$2 = category;
                c23301.L$3 = list2;
                c23301.Z$0 = enable;
                c23301.label = 1;
                allSitesOnce = blockedSiteDao5.getAllSitesOnce(c23301);
                if (allSitesOnce == coroutine_suspended) {
                    return coroutine_suspended;
                }
                blockerRepository = this;
                enable2 = enable;
                keywordsToAdd = list2;
                Iterable $this$associateBy$iv = (Iterable) allSitesOnce;
                int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
                destination$iv$iv = new LinkedHashMap(capacity$iv);
                for (Object element$iv$iv : $this$associateBy$iv) {
                    BlockedSiteEntity it3 = (BlockedSiteEntity) element$iv$iv;
                    String lowerCase = it3.getDomain().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    destination$iv$iv.put(lowerCase, element$iv$iv);
                }
                long now = System.currentTimeMillis();
                toInsert = new ArrayList();
                arrayList = new ArrayList();
                it = list3.iterator();
                while (it.hasNext()) {
                    domain = blockerRepository.normalizeDomain(it.next());
                    if (!StringsKt.isBlank(domain)) {
                        Object lowerCase2 = domain.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        existing = (BlockedSiteEntity) destination$iv$iv.get(lowerCase2);
                        if (enable2) {
                            if (existing == null) {
                                toInsert.add(new BlockedSiteEntity(0L, domain, category, true, true, false, 0L, 0, 0, 0L, 0L, 2017, null));
                            } else if (!existing.getEnabled()) {
                                arrayList.add(existing.copy((1559 & 1) != 0 ? existing.id : 0L, (1559 & 2) != 0 ? existing.domain : null, (1559 & 4) != 0 ? existing.category : null, (1559 & 8) != 0 ? existing.enabled : true, (1559 & 16) != 0 ? existing.includeSubdomains : false, (1559 & 32) != 0 ? existing.forceLocked : false, (1559 & 64) != 0 ? existing.hardBlockUntilMs : 0L, (1559 & 128) != 0 ? existing.dailyLimitMinutes : 0, (1559 & 256) != 0 ? existing.usedMinutesToday : 0, (1559 & 512) != 0 ? existing.blockedHits : 0L, (1559 & 1024) != 0 ? existing.createdAt : 0L));
                            }
                        } else if (existing == null && existing.getEnabled() && !existing.getForceLocked() && existing.getHardBlockUntilMs() <= now) {
                            arrayList.add(existing.copy((1559 & 1) != 0 ? existing.id : 0L, (1559 & 2) != 0 ? existing.domain : null, (1559 & 4) != 0 ? existing.category : null, (1559 & 8) != 0 ? existing.enabled : false, (1559 & 16) != 0 ? existing.includeSubdomains : false, (1559 & 32) != 0 ? existing.forceLocked : false, (1559 & 64) != 0 ? existing.hardBlockUntilMs : 0L, (1559 & 128) != 0 ? existing.dailyLimitMinutes : 0, (1559 & 256) != 0 ? existing.usedMinutesToday : 0, (1559 & 512) != 0 ? existing.blockedHits : 0L, (1559 & 1024) != 0 ? existing.createdAt : 0L));
                        }
                    }
                }
                if (toInsert.isEmpty()) {
                    blockerRepository2 = blockerRepository;
                } else {
                    blockedSiteDao = blockerRepository.dao;
                    c23301.L$0 = blockerRepository;
                    c23301.L$1 = keywordsToAdd;
                    c23301.L$2 = arrayList;
                    c23301.L$3 = null;
                    c23301.Z$0 = enable2;
                    c23301.label = 2;
                    if (blockedSiteDao.insertAllSites(toInsert, c23301) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list4 = keywordsToAdd;
                    blockerRepository3 = blockerRepository;
                    list5 = arrayList;
                    arrayList = list5;
                    keywordsToAdd = list4;
                    blockerRepository2 = blockerRepository3;
                }
                if (arrayList.isEmpty()) {
                    enable3 = enable2;
                    keywordsToAdd2 = keywordsToAdd;
                    blockerRepository4 = blockerRepository2;
                } else {
                    blockedSiteDao2 = blockerRepository2.dao;
                    c23301.L$0 = blockerRepository2;
                    c23301.L$1 = keywordsToAdd;
                    c23301.L$2 = null;
                    c23301.L$3 = null;
                    c23301.Z$0 = enable2;
                    c23301.label = 3;
                    if (blockedSiteDao2.updateAllSites(arrayList, c23301) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    enable3 = enable2;
                    keywordsToAdd2 = keywordsToAdd;
                    blockerRepository4 = blockerRepository2;
                }
                if (!keywordsToAdd2.isEmpty()) {
                    if (enable3) {
                        List $this$map$iv = keywordsToAdd2;
                        destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            String it4 = (String) item$iv$iv;
                            String lowerCase3 = StringsKt.trim((CharSequence) it4).toString().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                            destination$iv$iv2.add(lowerCase3);
                        }
                        Iterable $this$filterTo$iv$iv = (List) destination$iv$iv2;
                        destination$iv$iv3 = new ArrayList();
                        for (Object element$iv$iv2 : $this$filterTo$iv$iv) {
                            it2 = (String) element$iv$iv2;
                            if (it2.length() >= 2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                destination$iv$iv3.add(element$iv$iv2);
                            }
                        }
                        Iterable $this$map$iv2 = (List) destination$iv$iv3;
                        destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                        for (Object item$iv$iv2 : $this$map$iv2) {
                            String it5 = (String) item$iv$iv2;
                            destination$iv$iv4.add(new BlockedKeywordEntity(0L, it5, true, false, 0L, 25, null));
                        }
                        kwToInsert = (List) destination$iv$iv4;
                        if (!kwToInsert.isEmpty()) {
                            blockedSiteDao3 = blockerRepository4.dao;
                            c23301.L$0 = null;
                            c23301.L$1 = null;
                            c23301.L$2 = null;
                            c23301.L$3 = null;
                            c23301.label = 4;
                            if (blockedSiteDao3.insertAllKeywords(kwToInsert, c23301) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        BlockedSiteDao blockedSiteDao6 = blockerRepository4.dao;
                        c23301.L$0 = blockerRepository4;
                        c23301.L$1 = keywordsToAdd2;
                        c23301.L$2 = null;
                        c23301.L$3 = null;
                        c23301.label = 5;
                        enabledKeywords = blockedSiteDao6.getEnabledKeywords(c23301);
                        if (enabledKeywords == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Iterable $this$associateBy$iv2 = (Iterable) enabledKeywords;
                        int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv2, 10)), 16);
                        destination$iv$iv5 = new LinkedHashMap(capacity$iv2);
                        for (Object element$iv$iv3 : $this$associateBy$iv2) {
                            BlockedKeywordEntity it6 = (BlockedKeywordEntity) element$iv$iv3;
                            String lowerCase4 = it6.getKeyword().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                            destination$iv$iv5.put(lowerCase4, element$iv$iv3);
                        }
                        List<String> $this$forEach$iv$iv$iv = keywordsToAdd2;
                        destination$iv$iv6 = new ArrayList();
                        for (String raw : $this$forEach$iv$iv$iv) {
                            Object lowerCase5 = StringsKt.trim((CharSequence) raw).toString().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                            existingKw = (BlockedKeywordEntity) destination$iv$iv5.get(lowerCase5);
                            if (existingKw != null || existingKw.getForceLocked()) {
                                blockedKeywordEntityCopy = null;
                            } else {
                                blockedKeywordEntityCopy = existingKw.copy((19 & 1) != 0 ? existingKw.id : 0L, (19 & 2) != 0 ? existingKw.keyword : null, (19 & 4) != 0 ? existingKw.enabled : false, (19 & 8) != 0 ? existingKw.forceLocked : false, (19 & 16) != 0 ? existingKw.matchedHits : 0L);
                            }
                            if (blockedKeywordEntityCopy != null) {
                                destination$iv$iv6.add(blockedKeywordEntityCopy);
                            }
                        }
                        kwToDisable = (List) destination$iv$iv6;
                        if (!kwToDisable.isEmpty()) {
                            blockedSiteDao4 = blockerRepository4.dao;
                            c23301.L$0 = null;
                            c23301.L$1 = null;
                            c23301.label = 6;
                            if (blockedSiteDao4.updateAllKeywords(kwToDisable, c23301) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            case 1:
                enable2 = c23301.Z$0;
                keywordsToAdd = (List) c23301.L$3;
                category = (String) c23301.L$2;
                list3 = (List) c23301.L$1;
                blockerRepository = (BlockerRepository) c23301.L$0;
                ResultKt.throwOnFailure($result);
                allSitesOnce = $result;
                Iterable $this$associateBy$iv3 = (Iterable) allSitesOnce;
                int capacity$iv3 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv3, 10)), 16);
                destination$iv$iv = new LinkedHashMap(capacity$iv3);
                while (r18.hasNext()) {
                    BlockedSiteEntity it7 = (BlockedSiteEntity) element$iv$iv;
                    String lowerCase6 = it7.getDomain().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
                    destination$iv$iv.put(lowerCase6, element$iv$iv);
                }
                long now2 = System.currentTimeMillis();
                toInsert = new ArrayList();
                arrayList = new ArrayList();
                it = list3.iterator();
                while (it.hasNext()) {
                    domain = blockerRepository.normalizeDomain(it.next());
                    if (!StringsKt.isBlank(domain)) {
                        Object lowerCase7 = domain.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase7, "toLowerCase(...)");
                        existing = (BlockedSiteEntity) destination$iv$iv.get(lowerCase7);
                        if (enable2) {
                            if (existing == null) {
                                toInsert.add(new BlockedSiteEntity(0L, domain, category, true, true, false, 0L, 0, 0, 0L, 0L, 2017, null));
                            } else if (!existing.getEnabled()) {
                                arrayList.add(existing.copy((1559 & 1) != 0 ? existing.id : 0L, (1559 & 2) != 0 ? existing.domain : null, (1559 & 4) != 0 ? existing.category : null, (1559 & 8) != 0 ? existing.enabled : true, (1559 & 16) != 0 ? existing.includeSubdomains : false, (1559 & 32) != 0 ? existing.forceLocked : false, (1559 & 64) != 0 ? existing.hardBlockUntilMs : 0L, (1559 & 128) != 0 ? existing.dailyLimitMinutes : 0, (1559 & 256) != 0 ? existing.usedMinutesToday : 0, (1559 & 512) != 0 ? existing.blockedHits : 0L, (1559 & 1024) != 0 ? existing.createdAt : 0L));
                            }
                        } else if (existing == null) {
                        }
                    }
                }
                if (toInsert.isEmpty()) {
                    blockedSiteDao = blockerRepository.dao;
                    c23301.L$0 = blockerRepository;
                    c23301.L$1 = keywordsToAdd;
                    c23301.L$2 = arrayList;
                    c23301.L$3 = null;
                    c23301.Z$0 = enable2;
                    c23301.label = 2;
                    if (blockedSiteDao.insertAllSites(toInsert, c23301) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list4 = keywordsToAdd;
                    blockerRepository3 = blockerRepository;
                    list5 = arrayList;
                    arrayList = list5;
                    keywordsToAdd = list4;
                    blockerRepository2 = blockerRepository3;
                } else {
                    blockerRepository2 = blockerRepository;
                }
                if (arrayList.isEmpty()) {
                    blockedSiteDao2 = blockerRepository2.dao;
                    c23301.L$0 = blockerRepository2;
                    c23301.L$1 = keywordsToAdd;
                    c23301.L$2 = null;
                    c23301.L$3 = null;
                    c23301.Z$0 = enable2;
                    c23301.label = 3;
                    if (blockedSiteDao2.updateAllSites(arrayList, c23301) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    enable3 = enable2;
                    keywordsToAdd2 = keywordsToAdd;
                    blockerRepository4 = blockerRepository2;
                } else {
                    enable3 = enable2;
                    keywordsToAdd2 = keywordsToAdd;
                    blockerRepository4 = blockerRepository2;
                }
                if (!keywordsToAdd2.isEmpty()) {
                    if (enable3) {
                        List $this$map$iv3 = keywordsToAdd2;
                        destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                        while (r9.hasNext()) {
                            String it8 = (String) item$iv$iv;
                            String lowerCase8 = StringsKt.trim((CharSequence) it8).toString().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase8, "toLowerCase(...)");
                            destination$iv$iv2.add(lowerCase8);
                        }
                        Iterable $this$filterTo$iv$iv2 = (List) destination$iv$iv2;
                        destination$iv$iv3 = new ArrayList();
                        while (r9.hasNext()) {
                            it2 = (String) element$iv$iv2;
                            if (it2.length() >= 2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                destination$iv$iv3.add(element$iv$iv2);
                            }
                        }
                        Iterable $this$map$iv4 = (List) destination$iv$iv3;
                        destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                        while (r9.hasNext()) {
                            String it9 = (String) item$iv$iv2;
                            destination$iv$iv4.add(new BlockedKeywordEntity(0L, it9, true, false, 0L, 25, null));
                        }
                        kwToInsert = (List) destination$iv$iv4;
                        if (!kwToInsert.isEmpty()) {
                            blockedSiteDao3 = blockerRepository4.dao;
                            c23301.L$0 = null;
                            c23301.L$1 = null;
                            c23301.L$2 = null;
                            c23301.L$3 = null;
                            c23301.label = 4;
                            if (blockedSiteDao3.insertAllKeywords(kwToInsert, c23301) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        BlockedSiteDao blockedSiteDao7 = blockerRepository4.dao;
                        c23301.L$0 = blockerRepository4;
                        c23301.L$1 = keywordsToAdd2;
                        c23301.L$2 = null;
                        c23301.L$3 = null;
                        c23301.label = 5;
                        enabledKeywords = blockedSiteDao7.getEnabledKeywords(c23301);
                        if (enabledKeywords == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Iterable $this$associateBy$iv4 = (Iterable) enabledKeywords;
                        int capacity$iv4 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv4, 10)), 16);
                        destination$iv$iv5 = new LinkedHashMap(capacity$iv4);
                        while (r11.hasNext()) {
                            BlockedKeywordEntity it10 = (BlockedKeywordEntity) element$iv$iv3;
                            String lowerCase9 = it10.getKeyword().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase9, "toLowerCase(...)");
                            destination$iv$iv5.put(lowerCase9, element$iv$iv3);
                        }
                        List<String> $this$forEach$iv$iv$iv2 = keywordsToAdd2;
                        destination$iv$iv6 = new ArrayList();
                        while (r12.hasNext()) {
                            Object lowerCase10 = StringsKt.trim((CharSequence) raw).toString().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase10, "toLowerCase(...)");
                            existingKw = (BlockedKeywordEntity) destination$iv$iv5.get(lowerCase10);
                            if (existingKw != null) {
                                blockedKeywordEntityCopy = null;
                            } else {
                                blockedKeywordEntityCopy = null;
                            }
                            if (blockedKeywordEntityCopy != null) {
                                destination$iv$iv6.add(blockedKeywordEntityCopy);
                            }
                        }
                        kwToDisable = (List) destination$iv$iv6;
                        if (!kwToDisable.isEmpty()) {
                            blockedSiteDao4 = blockerRepository4.dao;
                            c23301.L$0 = null;
                            c23301.L$1 = null;
                            c23301.label = 6;
                            if (blockedSiteDao4.updateAllKeywords(kwToDisable, c23301) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            case 2:
                enable2 = c23301.Z$0;
                list5 = (List) c23301.L$2;
                list4 = (List) c23301.L$1;
                blockerRepository3 = (BlockerRepository) c23301.L$0;
                ResultKt.throwOnFailure($result);
                arrayList = list5;
                keywordsToAdd = list4;
                blockerRepository2 = blockerRepository3;
                if (arrayList.isEmpty()) {
                    blockedSiteDao2 = blockerRepository2.dao;
                    c23301.L$0 = blockerRepository2;
                    c23301.L$1 = keywordsToAdd;
                    c23301.L$2 = null;
                    c23301.L$3 = null;
                    c23301.Z$0 = enable2;
                    c23301.label = 3;
                    if (blockedSiteDao2.updateAllSites(arrayList, c23301) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    enable3 = enable2;
                    keywordsToAdd2 = keywordsToAdd;
                    blockerRepository4 = blockerRepository2;
                } else {
                    enable3 = enable2;
                    keywordsToAdd2 = keywordsToAdd;
                    blockerRepository4 = blockerRepository2;
                }
                if (!keywordsToAdd2.isEmpty()) {
                    if (enable3) {
                        List $this$map$iv5 = keywordsToAdd2;
                        destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
                        while (r9.hasNext()) {
                            String it11 = (String) item$iv$iv;
                            String lowerCase11 = StringsKt.trim((CharSequence) it11).toString().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase11, "toLowerCase(...)");
                            destination$iv$iv2.add(lowerCase11);
                        }
                        Iterable $this$filterTo$iv$iv3 = (List) destination$iv$iv2;
                        destination$iv$iv3 = new ArrayList();
                        while (r9.hasNext()) {
                            it2 = (String) element$iv$iv2;
                            if (it2.length() >= 2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                destination$iv$iv3.add(element$iv$iv2);
                            }
                        }
                        Iterable $this$map$iv6 = (List) destination$iv$iv3;
                        destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv6, 10));
                        while (r9.hasNext()) {
                            String it12 = (String) item$iv$iv2;
                            destination$iv$iv4.add(new BlockedKeywordEntity(0L, it12, true, false, 0L, 25, null));
                        }
                        kwToInsert = (List) destination$iv$iv4;
                        if (!kwToInsert.isEmpty()) {
                            blockedSiteDao3 = blockerRepository4.dao;
                            c23301.L$0 = null;
                            c23301.L$1 = null;
                            c23301.L$2 = null;
                            c23301.L$3 = null;
                            c23301.label = 4;
                            if (blockedSiteDao3.insertAllKeywords(kwToInsert, c23301) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        BlockedSiteDao blockedSiteDao8 = blockerRepository4.dao;
                        c23301.L$0 = blockerRepository4;
                        c23301.L$1 = keywordsToAdd2;
                        c23301.L$2 = null;
                        c23301.L$3 = null;
                        c23301.label = 5;
                        enabledKeywords = blockedSiteDao8.getEnabledKeywords(c23301);
                        if (enabledKeywords == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Iterable $this$associateBy$iv5 = (Iterable) enabledKeywords;
                        int capacity$iv5 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv5, 10)), 16);
                        destination$iv$iv5 = new LinkedHashMap(capacity$iv5);
                        while (r11.hasNext()) {
                            BlockedKeywordEntity it13 = (BlockedKeywordEntity) element$iv$iv3;
                            String lowerCase12 = it13.getKeyword().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase12, "toLowerCase(...)");
                            destination$iv$iv5.put(lowerCase12, element$iv$iv3);
                        }
                        List<String> $this$forEach$iv$iv$iv3 = keywordsToAdd2;
                        destination$iv$iv6 = new ArrayList();
                        while (r12.hasNext()) {
                            Object lowerCase13 = StringsKt.trim((CharSequence) raw).toString().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase13, "toLowerCase(...)");
                            existingKw = (BlockedKeywordEntity) destination$iv$iv5.get(lowerCase13);
                            if (existingKw != null) {
                                blockedKeywordEntityCopy = null;
                            } else {
                                blockedKeywordEntityCopy = null;
                            }
                            if (blockedKeywordEntityCopy != null) {
                                destination$iv$iv6.add(blockedKeywordEntityCopy);
                            }
                        }
                        kwToDisable = (List) destination$iv$iv6;
                        if (!kwToDisable.isEmpty()) {
                            blockedSiteDao4 = blockerRepository4.dao;
                            c23301.L$0 = null;
                            c23301.L$1 = null;
                            c23301.label = 6;
                            if (blockedSiteDao4.updateAllKeywords(kwToDisable, c23301) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            case 3:
                enable2 = c23301.Z$0;
                keywordsToAdd = (List) c23301.L$1;
                blockerRepository2 = (BlockerRepository) c23301.L$0;
                ResultKt.throwOnFailure($result);
                enable3 = enable2;
                keywordsToAdd2 = keywordsToAdd;
                blockerRepository4 = blockerRepository2;
                if (!keywordsToAdd2.isEmpty()) {
                    if (enable3) {
                        List $this$map$iv7 = keywordsToAdd2;
                        destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv7, 10));
                        while (r9.hasNext()) {
                            String it14 = (String) item$iv$iv;
                            String lowerCase14 = StringsKt.trim((CharSequence) it14).toString().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase14, "toLowerCase(...)");
                            destination$iv$iv2.add(lowerCase14);
                        }
                        Iterable $this$filterTo$iv$iv4 = (List) destination$iv$iv2;
                        destination$iv$iv3 = new ArrayList();
                        while (r9.hasNext()) {
                            it2 = (String) element$iv$iv2;
                            if (it2.length() >= 2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                destination$iv$iv3.add(element$iv$iv2);
                            }
                        }
                        Iterable $this$map$iv8 = (List) destination$iv$iv3;
                        destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv8, 10));
                        while (r9.hasNext()) {
                            String it15 = (String) item$iv$iv2;
                            destination$iv$iv4.add(new BlockedKeywordEntity(0L, it15, true, false, 0L, 25, null));
                        }
                        kwToInsert = (List) destination$iv$iv4;
                        if (!kwToInsert.isEmpty()) {
                            blockedSiteDao3 = blockerRepository4.dao;
                            c23301.L$0 = null;
                            c23301.L$1 = null;
                            c23301.L$2 = null;
                            c23301.L$3 = null;
                            c23301.label = 4;
                            if (blockedSiteDao3.insertAllKeywords(kwToInsert, c23301) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        BlockedSiteDao blockedSiteDao9 = blockerRepository4.dao;
                        c23301.L$0 = blockerRepository4;
                        c23301.L$1 = keywordsToAdd2;
                        c23301.L$2 = null;
                        c23301.L$3 = null;
                        c23301.label = 5;
                        enabledKeywords = blockedSiteDao9.getEnabledKeywords(c23301);
                        if (enabledKeywords == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Iterable $this$associateBy$iv6 = (Iterable) enabledKeywords;
                        int capacity$iv6 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv6, 10)), 16);
                        destination$iv$iv5 = new LinkedHashMap(capacity$iv6);
                        while (r11.hasNext()) {
                            BlockedKeywordEntity it16 = (BlockedKeywordEntity) element$iv$iv3;
                            String lowerCase15 = it16.getKeyword().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase15, "toLowerCase(...)");
                            destination$iv$iv5.put(lowerCase15, element$iv$iv3);
                        }
                        List<String> $this$forEach$iv$iv$iv4 = keywordsToAdd2;
                        destination$iv$iv6 = new ArrayList();
                        while (r12.hasNext()) {
                            Object lowerCase16 = StringsKt.trim((CharSequence) raw).toString().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase16, "toLowerCase(...)");
                            existingKw = (BlockedKeywordEntity) destination$iv$iv5.get(lowerCase16);
                            if (existingKw != null) {
                                blockedKeywordEntityCopy = null;
                            } else {
                                blockedKeywordEntityCopy = null;
                            }
                            if (blockedKeywordEntityCopy != null) {
                                destination$iv$iv6.add(blockedKeywordEntityCopy);
                            }
                        }
                        kwToDisable = (List) destination$iv$iv6;
                        if (!kwToDisable.isEmpty()) {
                            blockedSiteDao4 = blockerRepository4.dao;
                            c23301.L$0 = null;
                            c23301.L$1 = null;
                            c23301.label = 6;
                            if (blockedSiteDao4.updateAllKeywords(kwToDisable, c23301) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            case 4:
            case 6:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            case 5:
                keywordsToAdd2 = (List) c23301.L$1;
                blockerRepository4 = (BlockerRepository) c23301.L$0;
                ResultKt.throwOnFailure($result);
                enabledKeywords = $result;
                Iterable $this$associateBy$iv7 = (Iterable) enabledKeywords;
                int capacity$iv7 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv7, 10)), 16);
                destination$iv$iv5 = new LinkedHashMap(capacity$iv7);
                while (r11.hasNext()) {
                    BlockedKeywordEntity it17 = (BlockedKeywordEntity) element$iv$iv3;
                    String lowerCase17 = it17.getKeyword().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase17, "toLowerCase(...)");
                    destination$iv$iv5.put(lowerCase17, element$iv$iv3);
                }
                List<String> $this$forEach$iv$iv$iv5 = keywordsToAdd2;
                destination$iv$iv6 = new ArrayList();
                while (r12.hasNext()) {
                    Object lowerCase18 = StringsKt.trim((CharSequence) raw).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase18, "toLowerCase(...)");
                    existingKw = (BlockedKeywordEntity) destination$iv$iv5.get(lowerCase18);
                    if (existingKw != null) {
                        blockedKeywordEntityCopy = null;
                    } else {
                        blockedKeywordEntityCopy = null;
                    }
                    if (blockedKeywordEntityCopy != null) {
                        destination$iv$iv6.add(blockedKeywordEntityCopy);
                    }
                }
                kwToDisable = (List) destination$iv$iv6;
                if (!kwToDisable.isEmpty()) {
                    blockedSiteDao4 = blockerRepository4.dao;
                    c23301.L$0 = null;
                    c23301.L$1 = null;
                    c23301.label = 6;
                    if (blockedSiteDao4.updateAllKeywords(kwToDisable, c23301) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00e8 A[LOOP:2: B:23:0x00e2->B:25:0x00e8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0122  */
    /* JADX WARN: Code duplicated, block: B:38:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:40:0x01c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:46:0x01e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:49:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:52:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:54:0x0206 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0207  */
    /* JADX WARN: Code duplicated, block: B:59:0x022e A[LOOP:0: B:57:0x0228->B:59:0x022e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x0262  */
    /* JADX WARN: Code duplicated, block: B:72:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:74:0x02d4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:77:0x02d7 A[PHI: r6 r7
      0x02d7: PHI (r6v11 com.siteshield.blocker.data.BlockerRepository) = (r6v9 com.siteshield.blocker.data.BlockerRepository), (r6v12 com.siteshield.blocker.data.BlockerRepository) binds: [B:71:0x02c3, B:76:0x02d6] A[DONT_GENERATE, DONT_INLINE]
      0x02d7: PHI (r7v13 java.util.List<com.siteshield.blocker.data.BlockedKeywordEntity>) = (r7v12 java.util.ArrayList), (r7v14 java.util.List<com.siteshield.blocker.data.BlockedKeywordEntity>) binds: [B:71:0x02c3, B:76:0x02d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x02f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x02a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x028b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x025c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x017a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x011c A[SYNTHETIC] */
    public final Object activateCategoryPackHardBlock(List<String> list, String str, List<String> list2, int durationMinutes, Continuation<? super Unit> continuation) {
        C23221 c23221;
        String category;
        List<String> list3;
        long until;
        Object allSitesOnce;
        List<String> list4;
        BlockerRepository blockerRepository;
        Map destination$iv$iv;
        List toInsert;
        ArrayList arrayList;
        Iterator<String> it;
        BlockedSiteDao blockedSiteDao;
        String domain;
        BlockedSiteEntity existing;
        List<String> list5;
        BlockedSiteDao blockedSiteDao2;
        BlockerRepository blockerRepository2;
        Object enabledKeywords;
        BlockerRepository blockerRepository3;
        Map destination$iv$iv2;
        List kwToInsert;
        ArrayList arrayList2;
        BlockedSiteDao blockedSiteDao3;
        List<BlockedKeywordEntity> list6;
        String cleanKw;
        BlockedKeywordEntity existingKw;
        BlockedSiteDao blockedSiteDao4;
        if (continuation instanceof C23221) {
            c23221 = (C23221) continuation;
            if ((c23221.label & Integer.MIN_VALUE) != 0) {
                c23221.label -= Integer.MIN_VALUE;
            } else {
                c23221 = new C23221(continuation);
            }
        } else {
            c23221 = new C23221(continuation);
        }
        Object $result = c23221.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c23221.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                category = str;
                list3 = list;
                long now = System.currentTimeMillis();
                until = (((long) RangesKt.coerceAtLeast(durationMinutes, 1)) * 60000) + now;
                BlockedSiteDao blockedSiteDao5 = this.dao;
                c23221.L$0 = this;
                c23221.L$1 = list3;
                c23221.L$2 = category;
                c23221.L$3 = list2;
                c23221.J$0 = until;
                c23221.label = 1;
                allSitesOnce = blockedSiteDao5.getAllSitesOnce(c23221);
                if (allSitesOnce == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list4 = list2;
                blockerRepository = this;
                Iterable $this$associateBy$iv = (Iterable) allSitesOnce;
                int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
                destination$iv$iv = new LinkedHashMap(capacity$iv);
                for (Object element$iv$iv : $this$associateBy$iv) {
                    BlockedSiteEntity it2 = (BlockedSiteEntity) element$iv$iv;
                    String lowerCase = it2.getDomain().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    destination$iv$iv.put(lowerCase, element$iv$iv);
                }
                toInsert = new ArrayList();
                arrayList = new ArrayList();
                it = list3.iterator();
                while (it.hasNext()) {
                    domain = blockerRepository.normalizeDomain(it.next());
                    if (!StringsKt.isBlank(domain)) {
                        Object lowerCase2 = domain.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        existing = (BlockedSiteEntity) destination$iv$iv.get(lowerCase2);
                        if (existing != null) {
                            long effectiveUntil = Math.max(existing.getHardBlockUntilMs(), until);
                            arrayList.add(existing.copy((1559 & 1) != 0 ? existing.id : 0L, (1559 & 2) != 0 ? existing.domain : null, (1559 & 4) != 0 ? existing.category : null, (1559 & 8) != 0 ? existing.enabled : true, (1559 & 16) != 0 ? existing.includeSubdomains : false, (1559 & 32) != 0 ? existing.forceLocked : true, (1559 & 64) != 0 ? existing.hardBlockUntilMs : effectiveUntil, (1559 & 128) != 0 ? existing.dailyLimitMinutes : 0, (1559 & 256) != 0 ? existing.usedMinutesToday : 0, (1559 & 512) != 0 ? existing.blockedHits : 0L, (1559 & 1024) != 0 ? existing.createdAt : 0L));
                        } else {
                            toInsert.add(new BlockedSiteEntity(0L, domain, category, true, true, true, until, 0, 0, 0L, 0L, 1921, null));
                        }
                    }
                }
                if (!toInsert.isEmpty()) {
                    blockedSiteDao = blockerRepository.dao;
                    c23221.L$0 = blockerRepository;
                    c23221.L$1 = list4;
                    c23221.L$2 = arrayList;
                    c23221.L$3 = null;
                    c23221.label = 2;
                    if (blockedSiteDao.insertAllSites(toInsert, c23221) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (arrayList.isEmpty()) {
                    list5 = list4;
                } else {
                    blockedSiteDao2 = blockerRepository.dao;
                    c23221.L$0 = blockerRepository;
                    c23221.L$1 = list4;
                    c23221.L$2 = null;
                    c23221.L$3 = null;
                    c23221.label = 3;
                    if (blockedSiteDao2.updateAllSites(arrayList, c23221) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list5 = list4;
                    blockerRepository2 = blockerRepository;
                    blockerRepository = blockerRepository2;
                }
                if (!list5.isEmpty()) {
                    BlockedSiteDao blockedSiteDao6 = blockerRepository.dao;
                    c23221.L$0 = blockerRepository;
                    c23221.L$1 = list5;
                    c23221.L$2 = null;
                    c23221.L$3 = null;
                    c23221.label = 4;
                    enabledKeywords = blockedSiteDao6.getEnabledKeywords(c23221);
                    if (enabledKeywords == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    blockerRepository3 = blockerRepository;
                    Iterable $this$associateBy$iv2 = (Iterable) enabledKeywords;
                    int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv2, 10)), 16);
                    destination$iv$iv2 = new LinkedHashMap(capacity$iv2);
                    for (Object element$iv$iv2 : $this$associateBy$iv2) {
                        BlockedKeywordEntity it3 = (BlockedKeywordEntity) element$iv$iv2;
                        String lowerCase3 = it3.getKeyword().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                        destination$iv$iv2.put(lowerCase3, element$iv$iv2);
                    }
                    kwToInsert = new ArrayList();
                    arrayList2 = new ArrayList();
                    for (String kw : list5) {
                        cleanKw = StringsKt.trim((CharSequence) kw).toString().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(cleanKw, "toLowerCase(...)");
                        if (cleanKw.length() >= 2) {
                            existingKw = (BlockedKeywordEntity) destination$iv$iv2.get(cleanKw);
                            if (existingKw != null) {
                                arrayList2.add(existingKw.copy((19 & 1) != 0 ? existingKw.id : 0L, (19 & 2) != 0 ? existingKw.keyword : null, (19 & 4) != 0 ? existingKw.enabled : true, (19 & 8) != 0 ? existingKw.forceLocked : true, (19 & 16) != 0 ? existingKw.matchedHits : 0L));
                            } else {
                                kwToInsert.add(new BlockedKeywordEntity(0L, cleanKw, true, true, 0L, 17, null));
                            }
                        }
                    }
                    if (!kwToInsert.isEmpty()) {
                        blockedSiteDao3 = blockerRepository3.dao;
                        c23221.L$0 = blockerRepository3;
                        c23221.L$1 = arrayList2;
                        c23221.label = 5;
                        if (blockedSiteDao3.insertAllKeywords(kwToInsert, c23221) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        list6 = arrayList2;
                        arrayList2 = list6;
                        if (!arrayList2.isEmpty()) {
                            blockedSiteDao4 = blockerRepository3.dao;
                            c23221.L$0 = null;
                            c23221.L$1 = null;
                            c23221.label = 6;
                            if (blockedSiteDao4.updateAllKeywords(arrayList2, c23221) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else if (!arrayList2.isEmpty()) {
                        blockedSiteDao4 = blockerRepository3.dao;
                        c23221.L$0 = null;
                        c23221.L$1 = null;
                        c23221.label = 6;
                        if (blockedSiteDao4.updateAllKeywords(arrayList2, c23221) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 1:
                long until2 = c23221.J$0;
                List<String> list7 = (List) c23221.L$3;
                category = (String) c23221.L$2;
                list3 = (List) c23221.L$1;
                BlockerRepository blockerRepository4 = (BlockerRepository) c23221.L$0;
                ResultKt.throwOnFailure($result);
                allSitesOnce = $result;
                until = until2;
                blockerRepository = blockerRepository4;
                list4 = list7;
                Iterable $this$associateBy$iv3 = (Iterable) allSitesOnce;
                int capacity$iv3 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv3, 10)), 16);
                destination$iv$iv = new LinkedHashMap(capacity$iv3);
                while (r16.hasNext()) {
                    BlockedSiteEntity it4 = (BlockedSiteEntity) element$iv$iv;
                    String lowerCase4 = it4.getDomain().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                    destination$iv$iv.put(lowerCase4, element$iv$iv);
                }
                toInsert = new ArrayList();
                arrayList = new ArrayList();
                it = list3.iterator();
                while (it.hasNext()) {
                    domain = blockerRepository.normalizeDomain(it.next());
                    if (!StringsKt.isBlank(domain)) {
                        Object lowerCase5 = domain.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                        existing = (BlockedSiteEntity) destination$iv$iv.get(lowerCase5);
                        if (existing != null) {
                            long effectiveUntil2 = Math.max(existing.getHardBlockUntilMs(), until);
                            arrayList.add(existing.copy((1559 & 1) != 0 ? existing.id : 0L, (1559 & 2) != 0 ? existing.domain : null, (1559 & 4) != 0 ? existing.category : null, (1559 & 8) != 0 ? existing.enabled : true, (1559 & 16) != 0 ? existing.includeSubdomains : false, (1559 & 32) != 0 ? existing.forceLocked : true, (1559 & 64) != 0 ? existing.hardBlockUntilMs : effectiveUntil2, (1559 & 128) != 0 ? existing.dailyLimitMinutes : 0, (1559 & 256) != 0 ? existing.usedMinutesToday : 0, (1559 & 512) != 0 ? existing.blockedHits : 0L, (1559 & 1024) != 0 ? existing.createdAt : 0L));
                        } else {
                            toInsert.add(new BlockedSiteEntity(0L, domain, category, true, true, true, until, 0, 0, 0L, 0L, 1921, null));
                        }
                    }
                }
                if (!toInsert.isEmpty()) {
                    blockedSiteDao = blockerRepository.dao;
                    c23221.L$0 = blockerRepository;
                    c23221.L$1 = list4;
                    c23221.L$2 = arrayList;
                    c23221.L$3 = null;
                    c23221.label = 2;
                    if (blockedSiteDao.insertAllSites(toInsert, c23221) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (arrayList.isEmpty()) {
                    blockedSiteDao2 = blockerRepository.dao;
                    c23221.L$0 = blockerRepository;
                    c23221.L$1 = list4;
                    c23221.L$2 = null;
                    c23221.L$3 = null;
                    c23221.label = 3;
                    if (blockedSiteDao2.updateAllSites(arrayList, c23221) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list5 = list4;
                    blockerRepository2 = blockerRepository;
                    blockerRepository = blockerRepository2;
                } else {
                    list5 = list4;
                }
                if (!list5.isEmpty()) {
                    BlockedSiteDao blockedSiteDao7 = blockerRepository.dao;
                    c23221.L$0 = blockerRepository;
                    c23221.L$1 = list5;
                    c23221.L$2 = null;
                    c23221.L$3 = null;
                    c23221.label = 4;
                    enabledKeywords = blockedSiteDao7.getEnabledKeywords(c23221);
                    if (enabledKeywords == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    blockerRepository3 = blockerRepository;
                    Iterable $this$associateBy$iv4 = (Iterable) enabledKeywords;
                    int capacity$iv4 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv4, 10)), 16);
                    destination$iv$iv2 = new LinkedHashMap(capacity$iv4);
                    while (r10.hasNext()) {
                        BlockedKeywordEntity it5 = (BlockedKeywordEntity) element$iv$iv2;
                        String lowerCase6 = it5.getKeyword().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
                        destination$iv$iv2.put(lowerCase6, element$iv$iv2);
                    }
                    kwToInsert = new ArrayList();
                    arrayList2 = new ArrayList();
                    while (r8.hasNext()) {
                        cleanKw = StringsKt.trim((CharSequence) kw).toString().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(cleanKw, "toLowerCase(...)");
                        if (cleanKw.length() >= 2) {
                            existingKw = (BlockedKeywordEntity) destination$iv$iv2.get(cleanKw);
                            if (existingKw != null) {
                                arrayList2.add(existingKw.copy((19 & 1) != 0 ? existingKw.id : 0L, (19 & 2) != 0 ? existingKw.keyword : null, (19 & 4) != 0 ? existingKw.enabled : true, (19 & 8) != 0 ? existingKw.forceLocked : true, (19 & 16) != 0 ? existingKw.matchedHits : 0L));
                            } else {
                                kwToInsert.add(new BlockedKeywordEntity(0L, cleanKw, true, true, 0L, 17, null));
                            }
                        }
                    }
                    if (!kwToInsert.isEmpty()) {
                        blockedSiteDao3 = blockerRepository3.dao;
                        c23221.L$0 = blockerRepository3;
                        c23221.L$1 = arrayList2;
                        c23221.label = 5;
                        if (blockedSiteDao3.insertAllKeywords(kwToInsert, c23221) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        list6 = arrayList2;
                        arrayList2 = list6;
                        if (!arrayList2.isEmpty()) {
                            blockedSiteDao4 = blockerRepository3.dao;
                            c23221.L$0 = null;
                            c23221.L$1 = null;
                            c23221.label = 6;
                            if (blockedSiteDao4.updateAllKeywords(arrayList2, c23221) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else if (!arrayList2.isEmpty()) {
                        blockedSiteDao4 = blockerRepository3.dao;
                        c23221.L$0 = null;
                        c23221.L$1 = null;
                        c23221.label = 6;
                        if (blockedSiteDao4.updateAllKeywords(arrayList2, c23221) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 2:
                arrayList = (List) c23221.L$2;
                list4 = (List) c23221.L$1;
                blockerRepository = (BlockerRepository) c23221.L$0;
                ResultKt.throwOnFailure($result);
                if (arrayList.isEmpty()) {
                    blockedSiteDao2 = blockerRepository.dao;
                    c23221.L$0 = blockerRepository;
                    c23221.L$1 = list4;
                    c23221.L$2 = null;
                    c23221.L$3 = null;
                    c23221.label = 3;
                    if (blockedSiteDao2.updateAllSites(arrayList, c23221) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list5 = list4;
                    blockerRepository2 = blockerRepository;
                    blockerRepository = blockerRepository2;
                } else {
                    list5 = list4;
                }
                if (!list5.isEmpty()) {
                    BlockedSiteDao blockedSiteDao8 = blockerRepository.dao;
                    c23221.L$0 = blockerRepository;
                    c23221.L$1 = list5;
                    c23221.L$2 = null;
                    c23221.L$3 = null;
                    c23221.label = 4;
                    enabledKeywords = blockedSiteDao8.getEnabledKeywords(c23221);
                    if (enabledKeywords == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    blockerRepository3 = blockerRepository;
                    Iterable $this$associateBy$iv5 = (Iterable) enabledKeywords;
                    int capacity$iv5 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv5, 10)), 16);
                    destination$iv$iv2 = new LinkedHashMap(capacity$iv5);
                    while (r10.hasNext()) {
                        BlockedKeywordEntity it6 = (BlockedKeywordEntity) element$iv$iv2;
                        String lowerCase7 = it6.getKeyword().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase7, "toLowerCase(...)");
                        destination$iv$iv2.put(lowerCase7, element$iv$iv2);
                    }
                    kwToInsert = new ArrayList();
                    arrayList2 = new ArrayList();
                    while (r8.hasNext()) {
                        cleanKw = StringsKt.trim((CharSequence) kw).toString().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(cleanKw, "toLowerCase(...)");
                        if (cleanKw.length() >= 2) {
                            existingKw = (BlockedKeywordEntity) destination$iv$iv2.get(cleanKw);
                            if (existingKw != null) {
                                arrayList2.add(existingKw.copy((19 & 1) != 0 ? existingKw.id : 0L, (19 & 2) != 0 ? existingKw.keyword : null, (19 & 4) != 0 ? existingKw.enabled : true, (19 & 8) != 0 ? existingKw.forceLocked : true, (19 & 16) != 0 ? existingKw.matchedHits : 0L));
                            } else {
                                kwToInsert.add(new BlockedKeywordEntity(0L, cleanKw, true, true, 0L, 17, null));
                            }
                        }
                    }
                    if (!kwToInsert.isEmpty()) {
                        blockedSiteDao3 = blockerRepository3.dao;
                        c23221.L$0 = blockerRepository3;
                        c23221.L$1 = arrayList2;
                        c23221.label = 5;
                        if (blockedSiteDao3.insertAllKeywords(kwToInsert, c23221) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        list6 = arrayList2;
                        arrayList2 = list6;
                        if (!arrayList2.isEmpty()) {
                            blockedSiteDao4 = blockerRepository3.dao;
                            c23221.L$0 = null;
                            c23221.L$1 = null;
                            c23221.label = 6;
                            if (blockedSiteDao4.updateAllKeywords(arrayList2, c23221) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else if (!arrayList2.isEmpty()) {
                        blockedSiteDao4 = blockerRepository3.dao;
                        c23221.L$0 = null;
                        c23221.L$1 = null;
                        c23221.label = 6;
                        if (blockedSiteDao4.updateAllKeywords(arrayList2, c23221) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 3:
                list5 = (List) c23221.L$1;
                blockerRepository2 = (BlockerRepository) c23221.L$0;
                ResultKt.throwOnFailure($result);
                blockerRepository = blockerRepository2;
                if (!list5.isEmpty()) {
                    BlockedSiteDao blockedSiteDao9 = blockerRepository.dao;
                    c23221.L$0 = blockerRepository;
                    c23221.L$1 = list5;
                    c23221.L$2 = null;
                    c23221.L$3 = null;
                    c23221.label = 4;
                    enabledKeywords = blockedSiteDao9.getEnabledKeywords(c23221);
                    if (enabledKeywords == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    blockerRepository3 = blockerRepository;
                    Iterable $this$associateBy$iv6 = (Iterable) enabledKeywords;
                    int capacity$iv6 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv6, 10)), 16);
                    destination$iv$iv2 = new LinkedHashMap(capacity$iv6);
                    while (r10.hasNext()) {
                        BlockedKeywordEntity it7 = (BlockedKeywordEntity) element$iv$iv2;
                        String lowerCase8 = it7.getKeyword().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase8, "toLowerCase(...)");
                        destination$iv$iv2.put(lowerCase8, element$iv$iv2);
                    }
                    kwToInsert = new ArrayList();
                    arrayList2 = new ArrayList();
                    while (r8.hasNext()) {
                        cleanKw = StringsKt.trim((CharSequence) kw).toString().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(cleanKw, "toLowerCase(...)");
                        if (cleanKw.length() >= 2) {
                            existingKw = (BlockedKeywordEntity) destination$iv$iv2.get(cleanKw);
                            if (existingKw != null) {
                                arrayList2.add(existingKw.copy((19 & 1) != 0 ? existingKw.id : 0L, (19 & 2) != 0 ? existingKw.keyword : null, (19 & 4) != 0 ? existingKw.enabled : true, (19 & 8) != 0 ? existingKw.forceLocked : true, (19 & 16) != 0 ? existingKw.matchedHits : 0L));
                            } else {
                                kwToInsert.add(new BlockedKeywordEntity(0L, cleanKw, true, true, 0L, 17, null));
                            }
                        }
                    }
                    if (!kwToInsert.isEmpty()) {
                        blockedSiteDao3 = blockerRepository3.dao;
                        c23221.L$0 = blockerRepository3;
                        c23221.L$1 = arrayList2;
                        c23221.label = 5;
                        if (blockedSiteDao3.insertAllKeywords(kwToInsert, c23221) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        list6 = arrayList2;
                        arrayList2 = list6;
                        if (!arrayList2.isEmpty()) {
                            blockedSiteDao4 = blockerRepository3.dao;
                            c23221.L$0 = null;
                            c23221.L$1 = null;
                            c23221.label = 6;
                            if (blockedSiteDao4.updateAllKeywords(arrayList2, c23221) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else if (!arrayList2.isEmpty()) {
                        blockedSiteDao4 = blockerRepository3.dao;
                        c23221.L$0 = null;
                        c23221.L$1 = null;
                        c23221.label = 6;
                        if (blockedSiteDao4.updateAllKeywords(arrayList2, c23221) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                return Unit.INSTANCE;
            case 4:
                list5 = (List) c23221.L$1;
                BlockerRepository blockerRepository5 = (BlockerRepository) c23221.L$0;
                ResultKt.throwOnFailure($result);
                enabledKeywords = $result;
                blockerRepository3 = blockerRepository5;
                Iterable $this$associateBy$iv7 = (Iterable) enabledKeywords;
                int capacity$iv7 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv7, 10)), 16);
                destination$iv$iv2 = new LinkedHashMap(capacity$iv7);
                while (r10.hasNext()) {
                    BlockedKeywordEntity it8 = (BlockedKeywordEntity) element$iv$iv2;
                    String lowerCase9 = it8.getKeyword().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase9, "toLowerCase(...)");
                    destination$iv$iv2.put(lowerCase9, element$iv$iv2);
                }
                kwToInsert = new ArrayList();
                arrayList2 = new ArrayList();
                while (r8.hasNext()) {
                    cleanKw = StringsKt.trim((CharSequence) kw).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(cleanKw, "toLowerCase(...)");
                    if (cleanKw.length() >= 2) {
                        existingKw = (BlockedKeywordEntity) destination$iv$iv2.get(cleanKw);
                        if (existingKw != null) {
                            arrayList2.add(existingKw.copy((19 & 1) != 0 ? existingKw.id : 0L, (19 & 2) != 0 ? existingKw.keyword : null, (19 & 4) != 0 ? existingKw.enabled : true, (19 & 8) != 0 ? existingKw.forceLocked : true, (19 & 16) != 0 ? existingKw.matchedHits : 0L));
                        } else {
                            kwToInsert.add(new BlockedKeywordEntity(0L, cleanKw, true, true, 0L, 17, null));
                        }
                    }
                }
                if (!kwToInsert.isEmpty()) {
                    blockedSiteDao3 = blockerRepository3.dao;
                    c23221.L$0 = blockerRepository3;
                    c23221.L$1 = arrayList2;
                    c23221.label = 5;
                    if (blockedSiteDao3.insertAllKeywords(kwToInsert, c23221) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list6 = arrayList2;
                    arrayList2 = list6;
                    if (!arrayList2.isEmpty()) {
                        blockedSiteDao4 = blockerRepository3.dao;
                        c23221.L$0 = null;
                        c23221.L$1 = null;
                        c23221.label = 6;
                        if (blockedSiteDao4.updateAllKeywords(arrayList2, c23221) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else if (!arrayList2.isEmpty()) {
                    blockedSiteDao4 = blockerRepository3.dao;
                    c23221.L$0 = null;
                    c23221.L$1 = null;
                    c23221.label = 6;
                    if (blockedSiteDao4.updateAllKeywords(arrayList2, c23221) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 5:
                list6 = (List) c23221.L$1;
                blockerRepository3 = (BlockerRepository) c23221.L$0;
                ResultKt.throwOnFailure($result);
                arrayList2 = list6;
                if (!arrayList2.isEmpty()) {
                    blockedSiteDao4 = blockerRepository3.dao;
                    c23221.L$0 = null;
                    c23221.L$1 = null;
                    c23221.label = 6;
                    if (blockedSiteDao4.updateAllKeywords(arrayList2, c23221) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 6:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0084  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:52:0x0128 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object togglePackDomain(String rawDomain, String category, Continuation<? super Unit> continuation) {
        C23311 c23311;
        BlockerRepository blockerRepository;
        Object allSitesOnce;
        String clean;
        String category2;
        Iterator it;
        Object next;
        BlockedSiteEntity existing;
        long now;
        BlockedSiteDao blockedSiteDao;
        BlockedSiteEntity blockedSiteEntity;
        BlockedSiteDao blockedSiteDao2;
        boolean z;
        BlockedSiteEntity blockedSiteEntityCopy;
        BlockedSiteEntity it2;
        if (continuation instanceof C23311) {
            c23311 = (C23311) continuation;
            if ((c23311.label & Integer.MIN_VALUE) != 0) {
                c23311.label -= Integer.MIN_VALUE;
            } else {
                c23311 = new C23311(continuation);
            }
        } else {
            c23311 = new C23311(continuation);
        }
        Object $result = c23311.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c23311.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                blockerRepository = this;
                String rawDomain2 = blockerRepository.normalizeDomain(rawDomain);
                if (StringsKt.isBlank(rawDomain2)) {
                    return Unit.INSTANCE;
                }
                BlockedSiteDao blockedSiteDao3 = blockerRepository.dao;
                c23311.L$0 = blockerRepository;
                c23311.L$1 = category;
                c23311.L$2 = rawDomain2;
                c23311.label = 1;
                allSitesOnce = blockedSiteDao3.getAllSitesOnce(c23311);
                if (allSitesOnce == coroutine_suspended) {
                    return coroutine_suspended;
                }
                clean = rawDomain2;
                category2 = category;
                it = ((Iterable) allSitesOnce).iterator();
                do {
                    if (it.hasNext()) {
                        next = it.next();
                        it2 = (BlockedSiteEntity) next;
                    } else {
                        next = null;
                    }
                    existing = (BlockedSiteEntity) next;
                    now = System.currentTimeMillis();
                    if (existing != null) {
                        blockedSiteDao = blockerRepository.dao;
                        blockedSiteEntity = new BlockedSiteEntity(0L, clean, category2, true, true, false, 0L, 0, 0, 0L, 0L, 2017, null);
                        c23311.L$0 = null;
                        c23311.L$1 = null;
                        c23311.L$2 = null;
                        c23311.label = 3;
                        if (blockedSiteDao.insertSite(blockedSiteEntity, c23311) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (existing.getHardBlockUntilMs() > now) {
                            return Unit.INSTANCE;
                        }
                        if (!existing.getForceLocked() && existing.getEnabled()) {
                            return Unit.INSTANCE;
                        }
                        blockedSiteDao2 = blockerRepository.dao;
                        if (existing.getEnabled()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        blockedSiteEntityCopy = existing.copy((1559 & 1) != 0 ? existing.id : 0L, (1559 & 2) != 0 ? existing.domain : null, (1559 & 4) != 0 ? existing.category : null, (1559 & 8) != 0 ? existing.enabled : z, (1559 & 16) != 0 ? existing.includeSubdomains : false, (1559 & 32) != 0 ? existing.forceLocked : false, (1559 & 64) != 0 ? existing.hardBlockUntilMs : 0L, (1559 & 128) != 0 ? existing.dailyLimitMinutes : 0, (1559 & 256) != 0 ? existing.usedMinutesToday : 0, (1559 & 512) != 0 ? existing.blockedHits : 0L, (1559 & 1024) != 0 ? existing.createdAt : 0L);
                        c23311.L$0 = null;
                        c23311.L$1 = null;
                        c23311.L$2 = null;
                        c23311.label = 2;
                        if (blockedSiteDao2.updateSite(blockedSiteEntityCopy, c23311) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                } while (!StringsKt.equals(it2.getDomain(), clean, true));
                existing = (BlockedSiteEntity) next;
                now = System.currentTimeMillis();
                if (existing != null) {
                    blockedSiteDao = blockerRepository.dao;
                    blockedSiteEntity = new BlockedSiteEntity(0L, clean, category2, true, true, false, 0L, 0, 0, 0L, 0L, 2017, null);
                    c23311.L$0 = null;
                    c23311.L$1 = null;
                    c23311.L$2 = null;
                    c23311.label = 3;
                    if (blockedSiteDao.insertSite(blockedSiteEntity, c23311) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (existing.getHardBlockUntilMs() > now) {
                        return Unit.INSTANCE;
                    }
                    if (!existing.getForceLocked()) {
                    }
                    blockedSiteDao2 = blockerRepository.dao;
                    if (existing.getEnabled()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    blockedSiteEntityCopy = existing.copy((1559 & 1) != 0 ? existing.id : 0L, (1559 & 2) != 0 ? existing.domain : null, (1559 & 4) != 0 ? existing.category : null, (1559 & 8) != 0 ? existing.enabled : z, (1559 & 16) != 0 ? existing.includeSubdomains : false, (1559 & 32) != 0 ? existing.forceLocked : false, (1559 & 64) != 0 ? existing.hardBlockUntilMs : 0L, (1559 & 128) != 0 ? existing.dailyLimitMinutes : 0, (1559 & 256) != 0 ? existing.usedMinutesToday : 0, (1559 & 512) != 0 ? existing.blockedHits : 0L, (1559 & 1024) != 0 ? existing.createdAt : 0L);
                    c23311.L$0 = null;
                    c23311.L$1 = null;
                    c23311.L$2 = null;
                    c23311.label = 2;
                    if (blockedSiteDao2.updateSite(blockedSiteEntityCopy, c23311) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 1:
                String clean2 = (String) c23311.L$2;
                String category3 = (String) c23311.L$1;
                blockerRepository = (BlockerRepository) c23311.L$0;
                ResultKt.throwOnFailure($result);
                allSitesOnce = $result;
                clean = clean2;
                category2 = category3;
                it = ((Iterable) allSitesOnce).iterator();
                do {
                    if (it.hasNext()) {
                        next = it.next();
                        it2 = (BlockedSiteEntity) next;
                    } else {
                        next = null;
                    }
                    existing = (BlockedSiteEntity) next;
                    now = System.currentTimeMillis();
                    if (existing != null) {
                        if (existing.getHardBlockUntilMs() > now) {
                            return Unit.INSTANCE;
                        }
                        if (!existing.getForceLocked()) {
                        }
                        blockedSiteDao2 = blockerRepository.dao;
                        if (existing.getEnabled()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        blockedSiteEntityCopy = existing.copy((1559 & 1) != 0 ? existing.id : 0L, (1559 & 2) != 0 ? existing.domain : null, (1559 & 4) != 0 ? existing.category : null, (1559 & 8) != 0 ? existing.enabled : z, (1559 & 16) != 0 ? existing.includeSubdomains : false, (1559 & 32) != 0 ? existing.forceLocked : false, (1559 & 64) != 0 ? existing.hardBlockUntilMs : 0L, (1559 & 128) != 0 ? existing.dailyLimitMinutes : 0, (1559 & 256) != 0 ? existing.usedMinutesToday : 0, (1559 & 512) != 0 ? existing.blockedHits : 0L, (1559 & 1024) != 0 ? existing.createdAt : 0L);
                        c23311.L$0 = null;
                        c23311.L$1 = null;
                        c23311.L$2 = null;
                        c23311.label = 2;
                        if (blockedSiteDao2.updateSite(blockedSiteEntityCopy, c23311) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    } else {
                        blockedSiteDao = blockerRepository.dao;
                        blockedSiteEntity = new BlockedSiteEntity(0L, clean, category2, true, true, false, 0L, 0, 0, 0L, 0L, 2017, null);
                        c23311.L$0 = null;
                        c23311.L$1 = null;
                        c23311.L$2 = null;
                        c23311.label = 3;
                        if (blockedSiteDao.insertSite(blockedSiteEntity, c23311) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                } while (!StringsKt.equals(it2.getDomain(), clean, true));
                existing = (BlockedSiteEntity) next;
                now = System.currentTimeMillis();
                if (existing != null) {
                    if (existing.getHardBlockUntilMs() > now) {
                        return Unit.INSTANCE;
                    }
                    if (!existing.getForceLocked()) {
                    }
                    blockedSiteDao2 = blockerRepository.dao;
                    if (existing.getEnabled()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    blockedSiteEntityCopy = existing.copy((1559 & 1) != 0 ? existing.id : 0L, (1559 & 2) != 0 ? existing.domain : null, (1559 & 4) != 0 ? existing.category : null, (1559 & 8) != 0 ? existing.enabled : z, (1559 & 16) != 0 ? existing.includeSubdomains : false, (1559 & 32) != 0 ? existing.forceLocked : false, (1559 & 64) != 0 ? existing.hardBlockUntilMs : 0L, (1559 & 128) != 0 ? existing.dailyLimitMinutes : 0, (1559 & 256) != 0 ? existing.usedMinutesToday : 0, (1559 & 512) != 0 ? existing.blockedHits : 0L, (1559 & 1024) != 0 ? existing.createdAt : 0L);
                    c23311.L$0 = null;
                    c23311.L$1 = null;
                    c23311.L$2 = null;
                    c23311.label = 2;
                    if (blockedSiteDao2.updateSite(blockedSiteEntityCopy, c23311) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                } else {
                    blockedSiteDao = blockerRepository.dao;
                    blockedSiteEntity = new BlockedSiteEntity(0L, clean, category2, true, true, false, 0L, 0, 0, 0L, 0L, 2017, null);
                    c23311.L$0 = null;
                    c23311.L$1 = null;
                    c23311.L$2 = null;
                    c23311.label = 3;
                    if (blockedSiteDao.insertSite(blockedSiteEntity, c23311) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 2:
            case 3:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ Object addSchedule$default(BlockerRepository blockerRepository, String str, String str2, String str3, String str4, String str5, String str6, Continuation continuation, int i, Object obj) {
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
        return blockerRepository.addSchedule(str, str2, str3, str4, str7, str8, continuation);
    }

    public final Object addSchedule(String name, String startTime, String endTime, String daysCsv, String categoriesCsv, String customDomainsCsv, Continuation<? super Unit> continuation) {
        if (StringsKt.isBlank(name) || StringsKt.isBlank(daysCsv)) {
            return Unit.INSTANCE;
        }
        Object objInsertSchedule = this.dao.insertSchedule(new ScheduleRuleEntity(0L, StringsKt.trim((CharSequence) name).toString(), true, daysCsv, StringsKt.trim((CharSequence) startTime).toString(), StringsKt.trim((CharSequence) endTime).toString(), categoriesCsv, customDomainsCsv, 1, null), continuation);
        return objInsertSchedule == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertSchedule : Unit.INSTANCE;
    }

    public final Object updateSchedule(ScheduleRuleEntity rule, Continuation<? super Unit> continuation) {
        Object objUpdateSchedule = this.dao.updateSchedule(rule, continuation);
        return objUpdateSchedule == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateSchedule : Unit.INSTANCE;
    }

    public final Object toggleSchedule(ScheduleRuleEntity rule, Continuation<? super Unit> continuation) {
        Object objUpdateSchedule = this.dao.updateSchedule(rule.copy((251 & 1) != 0 ? rule.id : 0L, (251 & 2) != 0 ? rule.name : null, (251 & 4) != 0 ? rule.enabled : !rule.getEnabled(), (251 & 8) != 0 ? rule.daysCsv : null, (251 & 16) != 0 ? rule.startTime : null, (251 & 32) != 0 ? rule.endTime : null, (251 & 64) != 0 ? rule.categoriesCsv : null, (251 & 128) != 0 ? rule.customDomainsCsv : null), continuation);
        return objUpdateSchedule == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateSchedule : Unit.INSTANCE;
    }

    public final Object removeSchedule(ScheduleRuleEntity rule, Continuation<? super Unit> continuation) {
        Object objDeleteSchedule = this.dao.deleteSchedule(rule, continuation);
        return objDeleteSchedule == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteSchedule : Unit.INSTANCE;
    }

    public final Object clearLogs(Continuation<? super Unit> continuation) {
        Object objClearLogs = this.dao.clearLogs(continuation);
        return objClearLogs == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objClearLogs : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object resetDailyUsageCounters(Continuation<? super Unit> continuation) {
        C23291 c23291;
        BlockerRepository blockerRepository;
        BlockedSiteDao blockedSiteDao;
        if (continuation instanceof C23291) {
            c23291 = (C23291) continuation;
            if ((c23291.label & Integer.MIN_VALUE) != 0) {
                c23291.label -= Integer.MIN_VALUE;
            } else {
                c23291 = new C23291(continuation);
            }
        } else {
            c23291 = new C23291(continuation);
        }
        Object $result = c23291.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c23291.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                blockerRepository = this;
                BlockedSiteDao blockedSiteDao2 = blockerRepository.dao;
                c23291.L$0 = blockerRepository;
                c23291.label = 1;
                if (blockedSiteDao2.resetDailySiteUsage(c23291) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                blockedSiteDao = blockerRepository.dao;
                c23291.L$0 = null;
                c23291.label = 2;
                if (blockedSiteDao.resetDailyAppUsage(c23291) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                blockerRepository = (BlockerRepository) c23291.L$0;
                ResultKt.throwOnFailure($result);
                blockedSiteDao = blockerRepository.dao;
                c23291.L$0 = null;
                c23291.label = 2;
                if (blockedSiteDao.resetDailyAppUsage(c23291) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object findBlockingApp(Context context, String packageName, Continuation<? super BlockedAppEntity> continuation) {
        C23251 c23251;
        BlockerRepository blockerRepository;
        Object enabledAppByPackage;
        BlockedAppEntity app;
        long nowMs;
        int liveMinutes;
        BlockedAppEntity app2;
        Integer num;
        if (continuation instanceof C23251) {
            c23251 = (C23251) continuation;
            if ((c23251.label & Integer.MIN_VALUE) != 0) {
                c23251.label -= Integer.MIN_VALUE;
            } else {
                c23251 = new C23251(continuation);
            }
        } else {
            c23251 = new C23251(continuation);
        }
        Object $result = c23251.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c23251.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                blockerRepository = this;
                BlockedSiteDao blockedSiteDao = blockerRepository.dao;
                String lowerCase = packageName.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                c23251.L$0 = blockerRepository;
                c23251.L$1 = context;
                c23251.label = 1;
                enabledAppByPackage = blockedSiteDao.getEnabledAppByPackage(lowerCase, c23251);
                if (enabledAppByPackage == coroutine_suspended) {
                    return coroutine_suspended;
                }
                app = (BlockedAppEntity) enabledAppByPackage;
                if (app == null) {
                    return null;
                }
                nowMs = System.currentTimeMillis();
                if (app.getHardBlockUntilMs() <= nowMs || EnginePrefs.INSTANCE.isFocusSessionActive(context, nowMs)) {
                    return app;
                }
                if (app.getDailyLimitMinutes() > 0) {
                    if (UsageTracker.INSTANCE.hasUsageAccessPermission(context)) {
                        Integer numBoxInt = Boxing.boxInt(UsageTracker.INSTANCE.getMinutesUsedToday(context, app.getPackageName()));
                        int it = numBoxInt.intValue();
                        BlockedSiteDao blockedSiteDao2 = blockerRepository.dao;
                        String packageName2 = app.getPackageName();
                        c23251.L$0 = app;
                        c23251.L$1 = numBoxInt;
                        c23251.label = 2;
                        if (blockedSiteDao2.updateAppUsageMinutes(packageName2, it, c23251) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        app2 = app;
                        num = numBoxInt;
                        liveMinutes = num.intValue();
                        app = app2;
                    } else {
                        liveMinutes = app.getUsedMinutesToday();
                    }
                    if (liveMinutes < app.getDailyLimitMinutes()) {
                        return null;
                    }
                }
                return app;
            case 1:
                context = (Context) c23251.L$1;
                BlockerRepository blockerRepository2 = (BlockerRepository) c23251.L$0;
                ResultKt.throwOnFailure($result);
                blockerRepository = blockerRepository2;
                enabledAppByPackage = $result;
                app = (BlockedAppEntity) enabledAppByPackage;
                if (app == null) {
                    return null;
                }
                nowMs = System.currentTimeMillis();
                if (app.getHardBlockUntilMs() <= nowMs) {
                    break;
                }
                return app;
            case 2:
                num = (Integer) c23251.L$1;
                app2 = (BlockedAppEntity) c23251.L$0;
                ResultKt.throwOnFailure($result);
                liveMinutes = num.intValue();
                app = app2;
                if (liveMinutes < app.getDailyLimitMinutes()) {
                    return null;
                }
                return app;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object recordAppIntercept(BlockedAppEntity blockedAppEntity, Continuation<? super Unit> continuation) {
        C23271 c23271;
        BlockerRepository blockerRepository;
        BlockedAppEntity app;
        BlockedSiteDao blockedSiteDao;
        DnsLogEntity dnsLogEntity;
        if (continuation instanceof C23271) {
            c23271 = (C23271) continuation;
            if ((c23271.label & Integer.MIN_VALUE) != 0) {
                c23271.label -= Integer.MIN_VALUE;
            } else {
                c23271 = new C23271(continuation);
            }
        } else {
            c23271 = new C23271(continuation);
        }
        Object $result = c23271.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c23271.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                blockerRepository = this;
                app = blockedAppEntity;
                BlockedSiteDao blockedSiteDao2 = blockerRepository.dao;
                String packageName = app.getPackageName();
                c23271.L$0 = blockerRepository;
                c23271.L$1 = app;
                c23271.label = 1;
                if (blockedSiteDao2.incrementAppHitCount(packageName, c23271) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                blockedSiteDao = blockerRepository.dao;
                dnsLogEntity = new DnsLogEntity(0L, app.getPackageName(), true, app.getName(), 0L, 17, null);
                c23271.L$0 = null;
                c23271.L$1 = null;
                c23271.label = 2;
                if (blockedSiteDao.insertLog(dnsLogEntity, c23271) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                app = (BlockedAppEntity) c23271.L$1;
                blockerRepository = (BlockerRepository) c23271.L$0;
                ResultKt.throwOnFailure($result);
                blockedSiteDao = blockerRepository.dao;
                dnsLogEntity = new DnsLogEntity(0L, app.getPackageName(), true, app.getName(), 0L, 17, null);
                c23271.L$0 = null;
                c23271.L$1 = null;
                c23271.label = 2;
                if (blockedSiteDao.insertLog(dnsLogEntity, c23271) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:137:0x046a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0473  */
    /* JADX WARN: Code duplicated, block: B:141:0x0475  */
    /* JADX WARN: Code duplicated, block: B:145:0x047e  */
    /* JADX WARN: Code duplicated, block: B:147:0x049a  */
    /* JADX WARN: Code duplicated, block: B:148:0x049c  */
    /* JADX WARN: Code duplicated, block: B:151:0x04a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:155:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:166:0x0288 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0238 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x04b0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x01a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:? A[LOOP:7: B:37:0x0186->B:203:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0124 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0125  */
    /* JADX WARN: Code duplicated, block: B:26:0x0148  */
    /* JADX WARN: Code duplicated, block: B:28:0x0159  */
    /* JADX WARN: Code duplicated, block: B:29:0x015f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0177  */
    /* JADX WARN: Code duplicated, block: B:36:0x0182  */
    /* JADX WARN: Code duplicated, block: B:39:0x018c  */
    /* JADX WARN: Code duplicated, block: B:41:0x019c  */
    /* JADX WARN: Code duplicated, block: B:42:0x019e  */
    /* JADX WARN: Code duplicated, block: B:48:0x01a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:56:0x01d0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x021e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0254 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0255  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object findBlockingRule(Context context, String queriedUrlOrHost, Continuation<? super BlockedSiteEntity> continuation) {
        C23261 c23261;
        BlockerRepository blockerRepository;
        Context context2;
        String rawLower;
        String host;
        String hostNoWww;
        long nowMs;
        Object enabledSites;
        List enabledSites2;
        boolean scheduleOnlyMode;
        boolean focusSessionActive;
        String hostNoWww2;
        Object enabledSchedules;
        String hostNoWww3;
        String rawLower2;
        String host2;
        boolean focusSessionActive2;
        List enabledSites3;
        Object $result;
        long nowMs2;
        Collection destination$iv$iv;
        List activeSchedules;
        Iterable $this$any$iv;
        Iterator it;
        boolean hasHardBlockedSite;
        BlockedSiteEntity it2;
        boolean z;
        Object enabledKeywords;
        ScheduleRuleEntity it3;
        Iterator it4;
        Iterator it5;
        C23261 c23262;
        long nowMs3;
        String str;
        boolean z2;
        String rule;
        String hostNoWww4;
        boolean isExact;
        boolean z3;
        boolean isSubdomain;
        boolean covered;
        boolean zContains;
        BlockedKeywordEntity kw;
        String needle;
        BlockedSiteDao blockedSiteDao;
        String keyword;
        BlockedKeywordEntity kw2;
        if (continuation instanceof C23261) {
            c23261 = (C23261) continuation;
            if ((c23261.label & Integer.MIN_VALUE) != 0) {
                c23261.label -= Integer.MIN_VALUE;
            } else {
                c23261 = new C23261(continuation);
            }
        } else {
            c23261 = new C23261(continuation);
        }
        Object $result2 = c23261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str2 = "www.";
        String str3 = "toLowerCase(...)";
        switch (c23261.label) {
            case 0:
                ResultKt.throwOnFailure($result2);
                blockerRepository = this;
                context2 = context;
                String lowerCase = StringsKt.trim((CharSequence) queriedUrlOrHost).toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                rawLower = lowerCase;
                host = blockerRepository.normalizeDomain(rawLower);
                hostNoWww = StringsKt.removePrefix(host, (CharSequence) "www.");
                nowMs = System.currentTimeMillis();
                BlockedSiteDao blockedSiteDao2 = blockerRepository.dao;
                c23261.L$0 = blockerRepository;
                c23261.L$1 = context2;
                c23261.L$2 = rawLower;
                c23261.L$3 = host;
                c23261.L$4 = hostNoWww;
                c23261.J$0 = nowMs;
                c23261.label = 1;
                enabledSites = blockedSiteDao2.getEnabledSites(c23261);
                if (enabledSites == coroutine_suspended) {
                    return coroutine_suspended;
                }
                enabledSites2 = (List) enabledSites;
                scheduleOnlyMode = EnginePrefs.INSTANCE.isScheduleOnlyMode(context2);
                focusSessionActive = EnginePrefs.INSTANCE.isFocusSessionActive(context2, nowMs);
                BlockedSiteDao blockedSiteDao3 = blockerRepository.dao;
                c23261.L$0 = blockerRepository;
                c23261.L$1 = rawLower;
                c23261.L$2 = host;
                c23261.L$3 = hostNoWww;
                c23261.L$4 = enabledSites2;
                c23261.J$0 = nowMs;
                c23261.Z$0 = scheduleOnlyMode;
                c23261.Z$1 = focusSessionActive;
                hostNoWww2 = hostNoWww;
                c23261.label = 2;
                enabledSchedules = blockedSiteDao3.getEnabledSchedules(c23261);
                if (enabledSchedules == coroutine_suspended) {
                    return coroutine_suspended;
                }
                long j = nowMs;
                hostNoWww3 = hostNoWww2;
                rawLower2 = rawLower;
                host2 = host;
                focusSessionActive2 = focusSessionActive;
                enabledSites3 = enabledSites2;
                $result = $result2;
                nowMs2 = j;
                Iterable $this$filterTo$iv$iv = (Iterable) enabledSchedules;
                destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    Object $result3 = $result;
                    it3 = (ScheduleRuleEntity) element$iv$iv;
                    if (blockerRepository.isScheduleActiveNow(it3)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $result = $result3;
                }
                activeSchedules = (List) destination$iv$iv;
                $this$any$iv = enabledSites3;
                if (($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv = it.next();
                            it2 = (BlockedSiteEntity) element$iv;
                            if (it2.getHardBlockUntilMs() > nowMs2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                hasHardBlockedSite = true;
                            }
                        } else {
                            hasHardBlockedSite = false;
                        }
                    }
                } else {
                    hasHardBlockedSite = false;
                }
                if (!scheduleOnlyMode && !focusSessionActive2 && activeSchedules.isEmpty() && !hasHardBlockedSite) {
                    return null;
                }
                BlockedSiteDao blockedSiteDao4 = blockerRepository.dao;
                c23261.L$0 = blockerRepository;
                c23261.L$1 = rawLower2;
                c23261.L$2 = host2;
                c23261.L$3 = hostNoWww3;
                c23261.L$4 = enabledSites3;
                c23261.L$5 = activeSchedules;
                c23261.J$0 = nowMs2;
                c23261.Z$0 = scheduleOnlyMode;
                c23261.Z$1 = focusSessionActive2;
                c23261.label = 3;
                enabledKeywords = blockedSiteDao4.getEnabledKeywords(c23261);
                if (enabledKeywords == coroutine_suspended) {
                    return coroutine_suspended;
                }
                List enabledKeywords2 = (List) enabledKeywords;
                it4 = enabledKeywords2.iterator();
                while (it4.hasNext()) {
                    kw = (BlockedKeywordEntity) it4.next();
                    it4 = it4;
                    hostNoWww3 = hostNoWww3;
                    needle = StringsKt.trim((CharSequence) kw.getKeyword()).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(needle, str3);
                    if (!StringsKt.isBlank(needle)) {
                        String rawLower3 = rawLower2;
                        String str4 = str2;
                        String str5 = str3;
                        List activeSchedules2 = activeSchedules;
                        if (!StringsKt.contains$default((CharSequence) rawLower2, (CharSequence) needle, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) host2, (CharSequence) needle, false, 2, (Object) null)) {
                            blockedSiteDao = blockerRepository.dao;
                            keyword = kw.getKeyword();
                            c23261.L$0 = kw;
                            c23261.L$1 = null;
                            c23261.L$2 = null;
                            c23261.L$3 = null;
                            c23261.L$4 = null;
                            c23261.L$5 = null;
                            c23261.label = 4;
                            if (blockedSiteDao.incrementKeywordHitCount(keyword, c23261) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            kw2 = kw;
                            return new BlockedSiteEntity(0L, "keyword:" + kw2.getKeyword(), "Keyword", false, false, false, 0L, 0, 0, 0L, 0L, 2041, null);
                        }
                        rawLower2 = rawLower3;
                        str2 = str4;
                        str3 = str5;
                        activeSchedules = activeSchedules2;
                    }
                }
                String str6 = str2;
                String str7 = str3;
                String hostNoWww5 = hostNoWww3;
                Iterable activeSchedules3 = activeSchedules;
                Iterator it6 = enabledSites3.iterator();
                while (it6.hasNext()) {
                    BlockedSiteEntity site = (BlockedSiteEntity) it6.next();
                    boolean isHardBlocked = site.getHardBlockUntilMs() > nowMs2;
                    if (!scheduleOnlyMode || isHardBlocked || focusSessionActive2) {
                        it5 = it6;
                        c23262 = c23261;
                        nowMs3 = nowMs2;
                        str = str7;
                        z2 = true;
                        String lowerCase2 = site.getDomain().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, str);
                        rule = StringsKt.removePrefix(lowerCase2, (CharSequence) str6);
                        if (!Intrinsics.areEqual(host2, rule)) {
                            hostNoWww4 = hostNoWww5;
                            if (Intrinsics.areEqual(hostNoWww4, rule)) {
                                isExact = false;
                            }
                            if (site.getIncludeSubdomains()) {
                                z3 = false;
                                if (StringsKt.endsWith$default(host2, "." + rule, false, 2, (Object) null)) {
                                    isSubdomain = z2;
                                }
                                if (!isExact || isSubdomain) {
                                    if (!isHardBlocked || site.getDailyLimitMinutes() <= 0 || site.getUsedMinutesToday() >= site.getDailyLimitMinutes()) {
                                        return site;
                                    }
                                    return null;
                                }
                                it6 = it5;
                                str7 = str;
                                hostNoWww5 = hostNoWww4;
                                c23261 = c23262;
                                nowMs2 = nowMs3;
                            } else {
                                z3 = false;
                            }
                            isSubdomain = z3;
                            if (isExact) {
                            }
                            if (isHardBlocked) {
                            }
                            return site;
                        }
                        hostNoWww4 = hostNoWww5;
                        isExact = z2;
                        if (site.getIncludeSubdomains()) {
                            z3 = false;
                            if (StringsKt.endsWith$default(host2, "." + rule, false, 2, (Object) null)) {
                                isSubdomain = z2;
                            }
                            if (isExact) {
                            }
                            if (isHardBlocked) {
                            }
                            return site;
                        }
                        z3 = false;
                        isSubdomain = z3;
                        if (isExact) {
                        }
                        if (isHardBlocked) {
                        }
                        return site;
                    }
                    Iterable $this$any$iv2 = activeSchedules3;
                    if (($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
                        it5 = it6;
                        c23262 = c23261;
                        nowMs3 = nowMs2;
                        str = str7;
                        z2 = true;
                        covered = false;
                    } else {
                        Iterator it7 = $this$any$iv2.iterator();
                        while (true) {
                            if (it7.hasNext()) {
                                Object element$iv2 = it7.next();
                                ScheduleRuleEntity sched = (ScheduleRuleEntity) element$iv2;
                                Iterable $this$map$iv = StringsKt.split$default((CharSequence) sched.getCustomDomainsCsv(), new String[]{","}, false, 0, 6, (Object) null);
                                it5 = it6;
                                c23262 = c23261;
                                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                for (Object item$iv$iv : $this$map$iv) {
                                    String it8 = (String) item$iv$iv;
                                    String lowerCase3 = StringsKt.trim((CharSequence) it8).toString().toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase3, str7);
                                    destination$iv$iv2.add(lowerCase3);
                                    nowMs2 = nowMs2;
                                }
                                nowMs3 = nowMs2;
                                str = str7;
                                Iterable $this$filterTo$iv$iv2 = (List) destination$iv$iv2;
                                Collection destination$iv$iv3 = new ArrayList();
                                for (Object element$iv$iv2 : $this$filterTo$iv$iv2) {
                                    String it9 = (String) element$iv$iv2;
                                    if (!StringsKt.isBlank(it9)) {
                                        destination$iv$iv3.add(element$iv$iv2);
                                    }
                                }
                                List customDomains = (List) destination$iv$iv3;
                                if (customDomains.isEmpty()) {
                                    z2 = true;
                                    Iterable $this$filterTo$iv$iv3 = StringsKt.split$default((CharSequence) sched.getCategoriesCsv(), new String[]{","}, false, 0, 6, (Object) null);
                                    Collection destination$iv$iv4 = new ArrayList();
                                    for (Object element$iv$iv3 : $this$filterTo$iv$iv3) {
                                        String it10 = (String) element$iv$iv3;
                                        if (!StringsKt.isBlank(it10)) {
                                            destination$iv$iv4.add(element$iv$iv3);
                                        }
                                    }
                                    List cats = (List) destination$iv$iv4;
                                    zContains = cats.isEmpty() || cats.contains(site.getCategory());
                                } else {
                                    Object lowerCase4 = site.getDomain().toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase4, str);
                                    zContains = customDomains.contains(lowerCase4);
                                    z2 = true;
                                }
                                if (zContains) {
                                    covered = z2;
                                } else {
                                    it6 = it5;
                                    str7 = str;
                                    c23261 = c23262;
                                    nowMs2 = nowMs3;
                                }
                            } else {
                                it5 = it6;
                                c23262 = c23261;
                                nowMs3 = nowMs2;
                                str = str7;
                                z2 = true;
                                covered = false;
                            }
                        }
                    }
                    if (covered) {
                        String lowerCase5 = site.getDomain().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase5, str);
                        rule = StringsKt.removePrefix(lowerCase5, (CharSequence) str6);
                        if (!Intrinsics.areEqual(host2, rule)) {
                            hostNoWww4 = hostNoWww5;
                            if (Intrinsics.areEqual(hostNoWww4, rule)) {
                                isExact = false;
                            }
                            if (site.getIncludeSubdomains()) {
                                z3 = false;
                                if (StringsKt.endsWith$default(host2, "." + rule, false, 2, (Object) null)) {
                                    isSubdomain = z2;
                                }
                                if (isExact) {
                                }
                                if (isHardBlocked) {
                                }
                                return site;
                            }
                            z3 = false;
                            isSubdomain = z3;
                            if (isExact) {
                            }
                            if (isHardBlocked) {
                            }
                            return site;
                        }
                        hostNoWww4 = hostNoWww5;
                        isExact = z2;
                        if (site.getIncludeSubdomains()) {
                            z3 = false;
                            if (StringsKt.endsWith$default(host2, "." + rule, false, 2, (Object) null)) {
                                isSubdomain = z2;
                            }
                            if (isExact) {
                            }
                            if (isHardBlocked) {
                            }
                            return site;
                        }
                        z3 = false;
                        isSubdomain = z3;
                        if (isExact) {
                        }
                        if (isHardBlocked) {
                        }
                        return site;
                    }
                    it6 = it5;
                    str7 = str;
                    c23261 = c23262;
                    nowMs2 = nowMs3;
                }
                return null;
            case 1:
                nowMs = c23261.J$0;
                hostNoWww = (String) c23261.L$4;
                host = (String) c23261.L$3;
                rawLower = (String) c23261.L$2;
                context2 = (Context) c23261.L$1;
                blockerRepository = (BlockerRepository) c23261.L$0;
                ResultKt.throwOnFailure($result2);
                enabledSites = $result2;
                enabledSites2 = (List) enabledSites;
                scheduleOnlyMode = EnginePrefs.INSTANCE.isScheduleOnlyMode(context2);
                focusSessionActive = EnginePrefs.INSTANCE.isFocusSessionActive(context2, nowMs);
                BlockedSiteDao blockedSiteDao5 = blockerRepository.dao;
                c23261.L$0 = blockerRepository;
                c23261.L$1 = rawLower;
                c23261.L$2 = host;
                c23261.L$3 = hostNoWww;
                c23261.L$4 = enabledSites2;
                c23261.J$0 = nowMs;
                c23261.Z$0 = scheduleOnlyMode;
                c23261.Z$1 = focusSessionActive;
                hostNoWww2 = hostNoWww;
                c23261.label = 2;
                enabledSchedules = blockedSiteDao5.getEnabledSchedules(c23261);
                if (enabledSchedules == coroutine_suspended) {
                    return coroutine_suspended;
                }
                long j2 = nowMs;
                hostNoWww3 = hostNoWww2;
                rawLower2 = rawLower;
                host2 = host;
                focusSessionActive2 = focusSessionActive;
                enabledSites3 = enabledSites2;
                $result = $result2;
                nowMs2 = j2;
                Iterable $this$filterTo$iv$iv4 = (Iterable) enabledSchedules;
                destination$iv$iv = new ArrayList();
                while (r21.hasNext()) {
                    Object $result4 = $result;
                    it3 = (ScheduleRuleEntity) element$iv$iv;
                    if (blockerRepository.isScheduleActiveNow(it3)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $result = $result4;
                }
                activeSchedules = (List) destination$iv$iv;
                $this$any$iv = enabledSites3;
                if ($this$any$iv instanceof Collection) {
                    it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv3 = it.next();
                            it2 = (BlockedSiteEntity) element$iv3;
                            if (it2.getHardBlockUntilMs() > nowMs2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                hasHardBlockedSite = true;
                            }
                        } else {
                            hasHardBlockedSite = false;
                        }
                    }
                } else {
                    it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv4 = it.next();
                            it2 = (BlockedSiteEntity) element$iv4;
                            if (it2.getHardBlockUntilMs() > nowMs2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                hasHardBlockedSite = true;
                            }
                        } else {
                            hasHardBlockedSite = false;
                        }
                    }
                }
                if (!scheduleOnlyMode) {
                }
                BlockedSiteDao blockedSiteDao6 = blockerRepository.dao;
                c23261.L$0 = blockerRepository;
                c23261.L$1 = rawLower2;
                c23261.L$2 = host2;
                c23261.L$3 = hostNoWww3;
                c23261.L$4 = enabledSites3;
                c23261.L$5 = activeSchedules;
                c23261.J$0 = nowMs2;
                c23261.Z$0 = scheduleOnlyMode;
                c23261.Z$1 = focusSessionActive2;
                c23261.label = 3;
                enabledKeywords = blockedSiteDao6.getEnabledKeywords(c23261);
                if (enabledKeywords == coroutine_suspended) {
                    return coroutine_suspended;
                }
                List enabledKeywords3 = (List) enabledKeywords;
                it4 = enabledKeywords3.iterator();
                while (true) {
                    kw = (BlockedKeywordEntity) it4.next();
                    it4 = it4;
                    hostNoWww3 = hostNoWww3;
                    needle = StringsKt.trim((CharSequence) kw.getKeyword()).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(needle, str3);
                    if (!StringsKt.isBlank(needle)) {
                        String rawLower4 = rawLower2;
                        String str8 = str2;
                        String str9 = str3;
                        List activeSchedules4 = activeSchedules;
                        if (StringsKt.contains$default((CharSequence) rawLower2, (CharSequence) needle, false, 2, (Object) null)) {
                        }
                    }
                }
                blockedSiteDao = blockerRepository.dao;
                keyword = kw.getKeyword();
                c23261.L$0 = kw;
                c23261.L$1 = null;
                c23261.L$2 = null;
                c23261.L$3 = null;
                c23261.L$4 = null;
                c23261.L$5 = null;
                c23261.label = 4;
                if (blockedSiteDao.incrementKeywordHitCount(keyword, c23261) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                kw2 = kw;
                return new BlockedSiteEntity(0L, "keyword:" + kw2.getKeyword(), "Keyword", false, false, false, 0L, 0, 0, 0L, 0L, 2041, null);
            case 2:
                boolean focusSessionActive3 = c23261.Z$1;
                boolean scheduleOnlyMode2 = c23261.Z$0;
                long nowMs4 = c23261.J$0;
                List enabledSites4 = (List) c23261.L$4;
                String hostNoWww6 = (String) c23261.L$3;
                String host3 = (String) c23261.L$2;
                String rawLower5 = (String) c23261.L$1;
                BlockerRepository blockerRepository2 = (BlockerRepository) c23261.L$0;
                ResultKt.throwOnFailure($result2);
                focusSessionActive2 = focusSessionActive3;
                enabledSchedules = $result2;
                nowMs2 = nowMs4;
                hostNoWww3 = hostNoWww6;
                rawLower2 = rawLower5;
                $result = enabledSchedules;
                enabledSites3 = enabledSites4;
                host2 = host3;
                blockerRepository = blockerRepository2;
                scheduleOnlyMode = scheduleOnlyMode2;
                Iterable $this$filterTo$iv$iv5 = (Iterable) enabledSchedules;
                destination$iv$iv = new ArrayList();
                while (r21.hasNext()) {
                    Object $result5 = $result;
                    it3 = (ScheduleRuleEntity) element$iv$iv;
                    if (blockerRepository.isScheduleActiveNow(it3)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $result = $result5;
                }
                activeSchedules = (List) destination$iv$iv;
                $this$any$iv = enabledSites3;
                if ($this$any$iv instanceof Collection) {
                    it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv5 = it.next();
                            it2 = (BlockedSiteEntity) element$iv5;
                            if (it2.getHardBlockUntilMs() > nowMs2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                hasHardBlockedSite = true;
                            }
                        } else {
                            hasHardBlockedSite = false;
                        }
                    }
                } else {
                    it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv6 = it.next();
                            it2 = (BlockedSiteEntity) element$iv6;
                            if (it2.getHardBlockUntilMs() > nowMs2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                hasHardBlockedSite = true;
                            }
                        } else {
                            hasHardBlockedSite = false;
                        }
                    }
                }
                if (!scheduleOnlyMode) {
                }
                BlockedSiteDao blockedSiteDao7 = blockerRepository.dao;
                c23261.L$0 = blockerRepository;
                c23261.L$1 = rawLower2;
                c23261.L$2 = host2;
                c23261.L$3 = hostNoWww3;
                c23261.L$4 = enabledSites3;
                c23261.L$5 = activeSchedules;
                c23261.J$0 = nowMs2;
                c23261.Z$0 = scheduleOnlyMode;
                c23261.Z$1 = focusSessionActive2;
                c23261.label = 3;
                enabledKeywords = blockedSiteDao7.getEnabledKeywords(c23261);
                if (enabledKeywords == coroutine_suspended) {
                    return coroutine_suspended;
                }
                List enabledKeywords4 = (List) enabledKeywords;
                it4 = enabledKeywords4.iterator();
                while (true) {
                    kw = (BlockedKeywordEntity) it4.next();
                    it4 = it4;
                    hostNoWww3 = hostNoWww3;
                    needle = StringsKt.trim((CharSequence) kw.getKeyword()).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(needle, str3);
                    if (!StringsKt.isBlank(needle)) {
                        String rawLower6 = rawLower2;
                        String str10 = str2;
                        String str11 = str3;
                        List activeSchedules5 = activeSchedules;
                        if (StringsKt.contains$default((CharSequence) rawLower2, (CharSequence) needle, false, 2, (Object) null)) {
                        }
                    }
                }
                blockedSiteDao = blockerRepository.dao;
                keyword = kw.getKeyword();
                c23261.L$0 = kw;
                c23261.L$1 = null;
                c23261.L$2 = null;
                c23261.L$3 = null;
                c23261.L$4 = null;
                c23261.L$5 = null;
                c23261.label = 4;
                if (blockedSiteDao.incrementKeywordHitCount(keyword, c23261) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                kw2 = kw;
                return new BlockedSiteEntity(0L, "keyword:" + kw2.getKeyword(), "Keyword", false, false, false, 0L, 0, 0, 0L, 0L, 2041, null);
            case 3:
                focusSessionActive2 = c23261.Z$1;
                boolean scheduleOnlyMode3 = c23261.Z$0;
                long nowMs5 = c23261.J$0;
                activeSchedules = (List) c23261.L$5;
                enabledSites3 = (List) c23261.L$4;
                hostNoWww3 = (String) c23261.L$3;
                host2 = (String) c23261.L$2;
                rawLower2 = (String) c23261.L$1;
                BlockerRepository blockerRepository3 = (BlockerRepository) c23261.L$0;
                ResultKt.throwOnFailure($result2);
                nowMs2 = nowMs5;
                scheduleOnlyMode = scheduleOnlyMode3;
                blockerRepository = blockerRepository3;
                enabledKeywords = $result2;
                List enabledKeywords5 = (List) enabledKeywords;
                it4 = enabledKeywords5.iterator();
                while (true) {
                    kw = (BlockedKeywordEntity) it4.next();
                    it4 = it4;
                    hostNoWww3 = hostNoWww3;
                    needle = StringsKt.trim((CharSequence) kw.getKeyword()).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(needle, str3);
                    if (!StringsKt.isBlank(needle)) {
                        String rawLower7 = rawLower2;
                        String str12 = str2;
                        String str13 = str3;
                        List activeSchedules6 = activeSchedules;
                        if (StringsKt.contains$default((CharSequence) rawLower2, (CharSequence) needle, false, 2, (Object) null)) {
                        }
                    }
                }
                blockedSiteDao = blockerRepository.dao;
                keyword = kw.getKeyword();
                c23261.L$0 = kw;
                c23261.L$1 = null;
                c23261.L$2 = null;
                c23261.L$3 = null;
                c23261.L$4 = null;
                c23261.L$5 = null;
                c23261.label = 4;
                if (blockedSiteDao.incrementKeywordHitCount(keyword, c23261) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                kw2 = kw;
                return new BlockedSiteEntity(0L, "keyword:" + kw2.getKeyword(), "Keyword", false, false, false, 0L, 0, 0, 0L, 0L, 2041, null);
            case 4:
                kw2 = (BlockedKeywordEntity) c23261.L$0;
                ResultKt.throwOnFailure($result2);
                return new BlockedSiteEntity(0L, "keyword:" + kw2.getKeyword(), "Keyword", false, false, false, 0L, 0, 0, 0L, 0L, 2041, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object recordQuery(String str, boolean z, String str2, Continuation<? super Unit> continuation) {
        C23281 c23281;
        BlockerRepository blockerRepository;
        boolean blocked;
        String domain;
        String matchedRule;
        BlockedSiteDao blockedSiteDao;
        DnsLogEntity dnsLogEntity;
        if (continuation instanceof C23281) {
            c23281 = (C23281) continuation;
            if ((c23281.label & Integer.MIN_VALUE) != 0) {
                c23281.label -= Integer.MIN_VALUE;
            } else {
                c23281 = new C23281(continuation);
            }
        } else {
            c23281 = new C23281(continuation);
        }
        Object $result = c23281.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c23281.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                blockerRepository = this;
                blocked = z;
                domain = str;
                matchedRule = str2;
                if (blocked && matchedRule != null && !StringsKt.startsWith$default(matchedRule, "keyword:", false, 2, (Object) null)) {
                    BlockedSiteDao blockedSiteDao2 = blockerRepository.dao;
                    c23281.L$0 = blockerRepository;
                    c23281.L$1 = domain;
                    c23281.L$2 = matchedRule;
                    c23281.Z$0 = blocked;
                    c23281.label = 1;
                    if (blockedSiteDao2.incrementHitCount(matchedRule, c23281) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                String str3 = matchedRule;
                String str4 = domain;
                blockedSiteDao = blockerRepository.dao;
                dnsLogEntity = new DnsLogEntity(0L, str4, blocked, str3, 0L, 17, null);
                c23281.L$0 = null;
                c23281.L$1 = null;
                c23281.L$2 = null;
                c23281.label = 2;
                if (blockedSiteDao.insertLog(dnsLogEntity, c23281) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                blocked = c23281.Z$0;
                matchedRule = (String) c23281.L$2;
                domain = (String) c23281.L$1;
                blockerRepository = (BlockerRepository) c23281.L$0;
                ResultKt.throwOnFailure($result);
                String str5 = matchedRule;
                String str6 = domain;
                blockedSiteDao = blockerRepository.dao;
                dnsLogEntity = new DnsLogEntity(0L, str6, blocked, str5, 0L, 17, null);
                c23281.L$0 = null;
                c23281.L$1 = null;
                c23281.L$2 = null;
                c23281.label = 2;
                if (blockedSiteDao.insertLog(dnsLogEntity, c23281) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final boolean isScheduleActiveNow(ScheduleRuleEntity rule) {
        Calendar cal = Calendar.getInstance();
        int dayOfWeek = cal.get(7) - 1;
        Iterable $this$mapNotNull$iv = StringsKt.split$default((CharSequence) rule.getDaysCsv(), new String[]{","}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String it = (String) element$iv$iv$iv;
            Integer intOrNull = StringsKt.toIntOrNull(it);
            if (intOrNull != null) {
                destination$iv$iv.add(intOrNull);
            }
        }
        List activeDays = (List) destination$iv$iv;
        if (!activeDays.contains(Integer.valueOf(dayOfWeek))) {
            return false;
        }
        int nowMinutes = (cal.get(11) * 60) + cal.get(12);
        int startMinutes = parseMinutes(rule.getStartTime());
        int endMinutes = parseMinutes(rule.getEndTime());
        if (startMinutes <= endMinutes) {
            return startMinutes <= nowMinutes && nowMinutes <= endMinutes;
        }
        return nowMinutes >= startMinutes || nowMinutes <= endMinutes;
    }

    private final int parseMinutes(String hhmm) {
        Integer intOrNull;
        Integer intOrNull2;
        int iIntValue = 0;
        List parts = StringsKt.split$default((CharSequence) hhmm, new String[]{":"}, false, 0, 6, (Object) null);
        String str = (String) CollectionsKt.getOrNull(parts, 0);
        int h = (str == null || (intOrNull2 = StringsKt.toIntOrNull(str)) == null) ? 0 : intOrNull2.intValue();
        String str2 = (String) CollectionsKt.getOrNull(parts, 1);
        if (str2 != null && (intOrNull = StringsKt.toIntOrNull(str2)) != null) {
            iIntValue = intOrNull.intValue();
        }
        int m = iIntValue;
        return (h * 60) + m;
    }
}
