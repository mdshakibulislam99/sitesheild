package com.siteshield.blocker.data;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.p003db.SupportSQLiteDatabase;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AppDatabase.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m89d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, m90d2 = {"Lcom/siteshield/blocker/data/AppDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "blockedSiteDao", "Lcom/siteshield/blocker/data/BlockedSiteDao;", "Companion", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
public abstract class AppDatabase extends RoomDatabase {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile AppDatabase INSTANCE;

    public abstract BlockedSiteDao blockedSiteDao();

    /* JADX INFO: compiled from: AppDatabase.kt */
    @Metadata(m89d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, m90d2 = {"Lcom/siteshield/blocker/data/AppDatabase$Companion;", "", "<init>", "()V", "INSTANCE", "Lcom/siteshield/blocker/data/AppDatabase;", "getInstance", "context", "Landroid/content/Context;", "app_debug"}, m91k = 1, m92mv = {2, 0, 0}, m94xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AppDatabase getInstance(final Context context) {
            AppDatabase instance;
            Intrinsics.checkNotNullParameter(context, "context");
            AppDatabase appDatabase = AppDatabase.INSTANCE;
            if (appDatabase != null) {
                return appDatabase;
            }
            synchronized (this) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                instance = (AppDatabase) Room.databaseBuilder(applicationContext, AppDatabase.class, "siteshield_blocker.db").fallbackToDestructiveMigration().addCallback(new RoomDatabase.Callback() { // from class: com.siteshield.blocker.data.AppDatabase$Companion$getInstance$1$instance$1
                    @Override // androidx.room.RoomDatabase.Callback
                    public void onCreate(SupportSQLiteDatabase db) {
                        Intrinsics.checkNotNullParameter(db, "db");
                        super.onCreate(db);
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AppDatabase$Companion$getInstance$1$instance$1$onCreate$1(context, null), 3, null);
                    }
                }).build();
                Companion companion = AppDatabase.INSTANCE;
                AppDatabase.INSTANCE = instance;
            }
            return instance;
        }
    }
}
