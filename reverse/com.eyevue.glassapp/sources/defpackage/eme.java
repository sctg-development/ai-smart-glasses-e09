package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.firebase.sessions.BuildConfig;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class eme {

    @dza
    public static final eme a = new eme();

    @dza
    public static final jf3 b;

    static {
        jf3 jf3VarBuild = new u78().configureWith(oh0.b).ignoreNullValues(true).build();
        t08.checkNotNullExpressionValue(jf3VarBuild, "build(...)");
        b = jf3VarBuild;
    }

    private eme() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ dme buildSession$default(eme emeVar, jl5 jl5Var, cme cmeVar, ene eneVar, Map map, String str, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            map = pg9.emptyMap();
        }
        return emeVar.buildSession(jl5Var, cmeVar, eneVar, map, (i & 16) != 0 ? "" : str, (i & 32) != 0 ? "" : str2);
    }

    private final gf3 toDataCollectionState(bne bneVar) {
        if (bneVar == null) {
            return gf3.COLLECTION_SDK_NOT_INSTALLED;
        }
        return bneVar.isDataCollectionEnabled() ? gf3.COLLECTION_ENABLED : gf3.COLLECTION_DISABLED;
    }

    @dza
    public final dme buildSession(@dza jl5 jl5Var, @dza cme cmeVar, @dza ene eneVar, @dza Map<bne.a, ? extends bne> map, @dza String str, @dza String str2) {
        t08.checkNotNullParameter(jl5Var, "firebaseApp");
        t08.checkNotNullParameter(cmeVar, "sessionDetails");
        t08.checkNotNullParameter(eneVar, "sessionsSettings");
        t08.checkNotNullParameter(map, "subscribers");
        t08.checkNotNullParameter(str, "firebaseInstallationId");
        t08.checkNotNullParameter(str2, "firebaseAuthenticationToken");
        return new dme(sy4.SESSION_START, new mme(cmeVar.getSessionId(), cmeVar.getFirstSessionId(), cmeVar.getSessionIndex(), cmeVar.getSessionStartTimestampUs(), new hf3(toDataCollectionState(map.get(bne.a.PERFORMANCE)), toDataCollectionState(map.get(bne.a.CRASHLYTICS)), eneVar.getSamplingRate()), str, str2), getApplicationInfo(jl5Var));
    }

    @dza
    public final g40 getApplicationInfo(@dza jl5 jl5Var) throws PackageManager.NameNotFoundException {
        t08.checkNotNullParameter(jl5Var, "firebaseApp");
        Context applicationContext = jl5Var.getApplicationContext();
        t08.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String packageName = applicationContext.getPackageName();
        PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(packageName, 0);
        String strValueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        String applicationId = jl5Var.getOptions().getApplicationId();
        t08.checkNotNullExpressionValue(applicationId, "getApplicationId(...)");
        String str = Build.MODEL;
        t08.checkNotNullExpressionValue(str, "MODEL");
        String str2 = Build.VERSION.RELEASE;
        t08.checkNotNullExpressionValue(str2, "RELEASE");
        u49 u49Var = u49.LOG_ENVIRONMENT_PROD;
        t08.checkNotNull(packageName);
        String str3 = packageInfo.versionName;
        String str4 = str3 == null ? strValueOf : str3;
        String str5 = Build.MANUFACTURER;
        t08.checkNotNullExpressionValue(str5, "MANUFACTURER");
        dvc dvcVar = dvc.a;
        Context applicationContext2 = jl5Var.getApplicationContext();
        t08.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        bvc myProcessDetails = dvcVar.getMyProcessDetails(applicationContext2);
        Context applicationContext3 = jl5Var.getApplicationContext();
        t08.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
        return new g40(applicationId, str, BuildConfig.VERSION_NAME, str2, u49Var, new no(packageName, str4, strValueOf, str5, myProcessDetails, dvcVar.getAppProcessDetails(applicationContext3)));
    }

    @dza
    public final jf3 getSESSION_EVENT_ENCODER$com_google_firebase_firebase_sessions() {
        return b;
    }
}
