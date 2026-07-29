package com.google.firebase.crashlytics;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import defpackage.a30;
import defpackage.a53;
import defpackage.aw3;
import defpackage.b14;
import defpackage.df3;
import defpackage.go5;
import defpackage.goe;
import defpackage.hgd;
import defpackage.j33;
import defpackage.jl5;
import defpackage.kya;
import defpackage.l1b;
import defpackage.l33;
import defpackage.le7;
import defpackage.mi5;
import defpackage.mkh;
import defpackage.o33;
import defpackage.oc3;
import defpackage.pc2;
import defpackage.qn;
import defpackage.rb7;
import defpackage.sn5;
import defpackage.t23;
import defpackage.vn;
import defpackage.w59;
import defpackage.ye1;
import defpackage.zn5;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public class FirebaseCrashlytics {
    public static final String b = "clx";
    public static final String c = "crash";
    public static final int d = 500;

    @mkh
    public final j33 a;

    private FirebaseCrashlytics(@kya j33 j33Var) {
        this.a = j33Var;
    }

    @l1b
    public static FirebaseCrashlytics b(@kya jl5 jl5Var, @kya sn5 sn5Var, @kya aw3<l33> aw3Var, @kya aw3<qn> aw3Var2, @kya aw3<zn5> aw3Var3, ExecutorService executorService, ExecutorService executorService2, ExecutorService executorService3) {
        Context applicationContext = jl5Var.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        w59.getLogger().i("Initializing Firebase Crashlytics " + j33.getVersion() + " for " + packageName);
        a53 a53Var = new a53(executorService, executorService2);
        mi5 mi5Var = new mi5(applicationContext);
        df3 df3Var = new df3(jl5Var);
        le7 le7Var = new le7(applicationContext, packageName, sn5Var, df3Var);
        o33 o33Var = new o33(aw3Var);
        vn vnVar = new vn(aw3Var2);
        t23 t23Var = new t23(df3Var, mi5Var);
        go5.register(t23Var);
        j33 j33Var = new j33(jl5Var, le7Var, o33Var, df3Var, vnVar.getDeferredBreadcrumbSource(), vnVar.getAnalyticsEventLogger(), mi5Var, t23Var, new hgd(aw3Var3), a53Var);
        String applicationId = jl5Var.getOptions().getApplicationId();
        String mappingFileId = pc2.getMappingFileId(applicationContext);
        List<ye1> buildIdInfo = pc2.getBuildIdInfo(applicationContext);
        w59.getLogger().d("Mapping file ID is: " + mappingFileId);
        for (ye1 ye1Var : buildIdInfo) {
            w59.getLogger().d(String.format("Build id for %s on %s: %s", ye1Var.getLibraryName(), ye1Var.getArch(), ye1Var.getBuildId()));
        }
        try {
            a30 a30VarCreate = a30.create(applicationContext, le7Var, applicationId, mappingFileId, buildIdInfo, new b14(applicationContext));
            w59.getLogger().v("Installer package name is: " + a30VarCreate.d);
            goe goeVarCreate = goe.create(applicationContext, applicationId, le7Var, new rb7(), a30VarCreate.f, a30VarCreate.g, mi5Var, df3Var);
            goeVarCreate.loadSettingsData(a53Var).addOnFailureListener(executorService3, new OnFailureListener() { // from class: lm5
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    FirebaseCrashlytics.lambda$init$0(exc);
                }
            });
            if (j33Var.onPreExecute(a30VarCreate, goeVarCreate)) {
                j33Var.doBackgroundInitializationAsync(goeVarCreate);
            }
            return new FirebaseCrashlytics(j33Var);
        } catch (PackageManager.NameNotFoundException e) {
            w59.getLogger().e("Error retrieving app package info.", e);
            return null;
        }
    }

    @kya
    public static FirebaseCrashlytics getInstance() {
        FirebaseCrashlytics firebaseCrashlytics = (FirebaseCrashlytics) jl5.getInstance().get(FirebaseCrashlytics.class);
        if (firebaseCrashlytics != null) {
            return firebaseCrashlytics;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$init$0(Exception exc) {
        w59.getLogger().e("Error fetching settings.", exc);
    }

    @kya
    public Task<Boolean> checkForUnsentReports() {
        return this.a.checkForUnsentReports();
    }

    public void deleteUnsentReports() {
        this.a.deleteUnsentReports();
    }

    public boolean didCrashOnPreviousExecution() {
        return this.a.didCrashOnPreviousExecution();
    }

    public boolean isCrashlyticsCollectionEnabled() {
        return this.a.isCrashlyticsCollectionEnabled();
    }

    public void log(@kya String str) {
        this.a.log(str);
    }

    public void recordException(@kya Throwable th) {
        if (th == null) {
            w59.getLogger().w("A null value was passed to recordException. Ignoring.");
        } else {
            this.a.logException(th, Collections.emptyMap());
        }
    }

    public void sendUnsentReports() {
        this.a.sendUnsentReports();
    }

    public void setCrashlyticsCollectionEnabled(boolean z) {
        this.a.setCrashlyticsCollectionEnabled(Boolean.valueOf(z));
    }

    public void setCustomKey(@kya String str, boolean z) {
        this.a.setCustomKey(str, Boolean.toString(z));
    }

    public void setCustomKeys(@kya oc3 oc3Var) {
        this.a.setCustomKeys(oc3Var.a);
    }

    public void setUserId(@kya String str) {
        this.a.setUserId(str);
    }

    public void setCrashlyticsCollectionEnabled(@l1b Boolean bool) {
        this.a.setCrashlyticsCollectionEnabled(bool);
    }

    public void setCustomKey(@kya String str, double d2) {
        this.a.setCustomKey(str, Double.toString(d2));
    }

    public void setCustomKey(@kya String str, float f) {
        this.a.setCustomKey(str, Float.toString(f));
    }

    public void setCustomKey(@kya String str, int i) {
        this.a.setCustomKey(str, Integer.toString(i));
    }

    public void recordException(@kya Throwable th, @kya oc3 oc3Var) {
        if (th == null) {
            w59.getLogger().w("A null value was passed to recordException. Ignoring.");
        } else {
            this.a.logException(th, oc3Var.a);
        }
    }

    public void setCustomKey(@kya String str, long j) {
        this.a.setCustomKey(str, Long.toString(j));
    }

    public void setCustomKey(@kya String str, @kya String str2) {
        this.a.setCustomKey(str, str2);
    }
}
