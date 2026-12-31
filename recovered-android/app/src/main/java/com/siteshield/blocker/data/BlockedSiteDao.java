package com.siteshield.blocker.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: BlockedSiteDao.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m89d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\u0007J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\u0007J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\fJ\u001c\u0010\u0012\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\fJ\u0016\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H§@¢\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00040\u0003H'J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u0016H§@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0019H§@¢\u0006\u0002\u0010\u001eJ\u001c\u0010\u001f\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u0004H§@¢\u0006\u0002\u0010\u0010J\u0016\u0010!\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u0019H§@¢\u0006\u0002\u0010\u001eJ\u0016\u0010\"\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u0019H§@¢\u0006\u0002\u0010\u001eJ\u0016\u0010#\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0016H§@¢\u0006\u0002\u0010\u0017J\u001e\u0010$\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010%\u001a\u00020&H§@¢\u0006\u0002\u0010'J\u000e\u0010(\u001a\u00020\u000eH§@¢\u0006\u0002\u0010\u0007J\u000e\u0010)\u001a\u00020\u000eH§@¢\u0006\u0002\u0010\u0007J\u0014\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u00040\u0003H'J\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u0004H§@¢\u0006\u0002\u0010\u0007J\u0016\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020+H§@¢\u0006\u0002\u0010/J\u001c\u00100\u001a\u00020\u000e2\f\u00101\u001a\b\u0012\u0004\u0012\u00020+0\u0004H§@¢\u0006\u0002\u0010\u0010J\u0016\u00102\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020+H§@¢\u0006\u0002\u0010/J\u001c\u00103\u001a\u00020\u000e2\f\u00101\u001a\b\u0012\u0004\u0012\u00020+0\u0004H§@¢\u0006\u0002\u0010\u0010J\u0016\u00104\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020+H§@¢\u0006\u0002\u0010/J\u0016\u00105\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u0016H§@¢\u0006\u0002\u0010\u0017J\u0014\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\u00040\u0003H'J\u0014\u00108\u001a\b\u0012\u0004\u0012\u0002070\u0004H§@¢\u0006\u0002\u0010\u0007J\u0016\u00109\u001a\u00020\n2\u0006\u0010:\u001a\u000207H§@¢\u0006\u0002\u0010;J\u001c\u0010<\u001a\u00020\u000e2\f\u0010=\u001a\b\u0012\u0004\u0012\u0002070\u0004H§@¢\u0006\u0002\u0010\u0010J\u0016\u0010>\u001a\u00020\u000e2\u0006\u0010:\u001a\u000207H§@¢\u0006\u0002\u0010;J\u0016\u0010?\u001a\u00020\u000e2\u0006\u0010:\u001a\u000207H§@¢\u0006\u0002\u0010;J\u0014\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0\u00040\u0003H'J\u0016\u0010B\u001a\u00020\u000e2\u0006\u0010C\u001a\u00020AH§@¢\u0006\u0002\u0010DJ\u000e\u0010E\u001a\u00020\u000eH§@¢\u0006\u0002\u0010\u0007¨\u0006F"}, m90d2 = {"Lcom/siteshield/blocker/data/BlockedSiteDao;", "", "observeAllSites", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/siteshield/blocker/data/BlockedSiteEntity;", "getAllSitesOnce", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEnabledSites", "insertSite", "", "site", "(Lcom/siteshield/blocker/data/BlockedSiteEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAllSites", "", "sites", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSite", "updateAllSites", "deleteSite", "incrementHitCount", "domain", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeAllApps", "Lcom/siteshield/blocker/data/BlockedAppEntity;", "getEnabledAppByPackage", "packageName", "insertApp", "app", "(Lcom/siteshield/blocker/data/BlockedAppEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAllApps", "apps", "updateApp", "deleteApp", "incrementAppHitCount", "updateAppUsageMinutes", "minutes", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetDailySiteUsage", "resetDailyAppUsage", "observeAllKeywords", "Lcom/siteshield/blocker/data/BlockedKeywordEntity;", "getEnabledKeywords", "insertKeyword", "keyword", "(Lcom/siteshield/blocker/data/BlockedKeywordEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAllKeywords", "keywords", "updateKeyword", "updateAllKeywords", "deleteKeyword", "incrementKeywordHitCount", "observeSchedules", "Lcom/siteshield/blocker/data/ScheduleRuleEntity;", "getEnabledSchedules", "insertSchedule", "rule", "(Lcom/siteshield/blocker/data/ScheduleRuleEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertSchedules", "rules", "updateSchedule", "deleteSchedule", "observeRecentLogs", "Lcom/siteshield/blocker/data/DnsLogEntity;", "insertLog", "entry", "(Lcom/siteshield/blocker/data/DnsLogEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearLogs", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public interface BlockedSiteDao {
    Object clearLogs(Continuation<? super Unit> continuation);

    Object deleteApp(BlockedAppEntity blockedAppEntity, Continuation<? super Unit> continuation);

    Object deleteKeyword(BlockedKeywordEntity blockedKeywordEntity, Continuation<? super Unit> continuation);

    Object deleteSchedule(ScheduleRuleEntity scheduleRuleEntity, Continuation<? super Unit> continuation);

    Object deleteSite(BlockedSiteEntity blockedSiteEntity, Continuation<? super Unit> continuation);

    Object getAllSitesOnce(Continuation<? super List<BlockedSiteEntity>> continuation);

    Object getEnabledAppByPackage(String str, Continuation<? super BlockedAppEntity> continuation);

    Object getEnabledKeywords(Continuation<? super List<BlockedKeywordEntity>> continuation);

    Object getEnabledSchedules(Continuation<? super List<ScheduleRuleEntity>> continuation);

    Object getEnabledSites(Continuation<? super List<BlockedSiteEntity>> continuation);

    Object incrementAppHitCount(String str, Continuation<? super Unit> continuation);

    Object incrementHitCount(String str, Continuation<? super Unit> continuation);

    Object incrementKeywordHitCount(String str, Continuation<? super Unit> continuation);

    Object insertAllApps(List<BlockedAppEntity> list, Continuation<? super Unit> continuation);

    Object insertAllKeywords(List<BlockedKeywordEntity> list, Continuation<? super Unit> continuation);

    Object insertAllSites(List<BlockedSiteEntity> list, Continuation<? super Unit> continuation);

    Object insertApp(BlockedAppEntity blockedAppEntity, Continuation<? super Long> continuation);

    Object insertKeyword(BlockedKeywordEntity blockedKeywordEntity, Continuation<? super Long> continuation);

    Object insertLog(DnsLogEntity dnsLogEntity, Continuation<? super Unit> continuation);

    Object insertSchedule(ScheduleRuleEntity scheduleRuleEntity, Continuation<? super Long> continuation);

    Object insertSchedules(List<ScheduleRuleEntity> list, Continuation<? super Unit> continuation);

    Object insertSite(BlockedSiteEntity blockedSiteEntity, Continuation<? super Long> continuation);

    Flow<List<BlockedAppEntity>> observeAllApps();

    Flow<List<BlockedKeywordEntity>> observeAllKeywords();

    Flow<List<BlockedSiteEntity>> observeAllSites();

    Flow<List<DnsLogEntity>> observeRecentLogs();

    Flow<List<ScheduleRuleEntity>> observeSchedules();

    Object resetDailyAppUsage(Continuation<? super Unit> continuation);

    Object resetDailySiteUsage(Continuation<? super Unit> continuation);

    Object updateAllKeywords(List<BlockedKeywordEntity> list, Continuation<? super Unit> continuation);

    Object updateAllSites(List<BlockedSiteEntity> list, Continuation<? super Unit> continuation);

    Object updateApp(BlockedAppEntity blockedAppEntity, Continuation<? super Unit> continuation);

    Object updateAppUsageMinutes(String str, int i, Continuation<? super Unit> continuation);

    Object updateKeyword(BlockedKeywordEntity blockedKeywordEntity, Continuation<? super Unit> continuation);

    Object updateSchedule(ScheduleRuleEntity scheduleRuleEntity, Continuation<? super Unit> continuation);

    Object updateSite(BlockedSiteEntity blockedSiteEntity, Continuation<? super Unit> continuation);
}
