package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public class j33 {
    public static final String A = "crash_marker";
    public static final String r = "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin";
    public static final int s = 1024;
    public static final int t = 10;
    public static final String u = "com.crashlytics.RequireBuildId";
    public static final boolean v = true;
    public static final int w = 3;
    public static final String x = "com.crashlytics.on-demand.recorded-exceptions";
    public static final String y = "com.crashlytics.on-demand.dropped-exceptions";
    public static final String z = "initialization_marker";
    public final Context a;
    public final jl5 b;
    public final df3 c;
    public k33 f;
    public k33 g;
    public boolean h;
    public w23 i;
    public final le7 j;
    public final mi5 k;

    @mkh
    public final jb1 l;
    public final wn m;
    public final t23 n;
    public final l33 o;
    public final hgd p;
    public final a53 q;
    public final long e = System.currentTimeMillis();
    public final plb d = new plb();

    public j33(jl5 jl5Var, le7 le7Var, l33 l33Var, df3 df3Var, jb1 jb1Var, wn wnVar, mi5 mi5Var, t23 t23Var, hgd hgdVar, a53 a53Var) {
        this.b = jl5Var;
        this.c = df3Var;
        this.a = jl5Var.getApplicationContext();
        this.j = le7Var;
        this.o = l33Var;
        this.l = jb1Var;
        this.m = wnVar;
        this.k = mi5Var;
        this.n = t23Var;
        this.p = hgdVar;
        this.q = a53Var;
    }

    private void checkForPreviousCrash() {
        try {
            this.h = Boolean.TRUE.equals((Boolean) this.q.a.getExecutor().submit(new Callable() { // from class: h33
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.lambda$checkForPreviousCrash$10();
                }
            }).get(3L, TimeUnit.SECONDS));
        } catch (Exception unused) {
            this.h = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: doBackgroundInitialization, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$finishInitSynchronously$9(poe poeVar) {
        a53.checkBackgroundThread();
        p();
        try {
            try {
                this.l.registerBreadcrumbHandler(new ib1() { // from class: a33
                    @Override // defpackage.ib1
                    public final void handleBreadcrumb(String str) {
                        this.a.log(str);
                    }
                });
                this.i.C();
                if (!poeVar.getSettingsSync().b.a) {
                    w59.getLogger().d("Collection of crash reports disabled in Crashlytics settings.");
                    throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                }
                if (!this.i.s(poeVar)) {
                    w59.getLogger().w("Previous sessions could not be finalized.");
                }
                this.i.I(poeVar.getSettingsAsync());
                o();
            } catch (Exception e) {
                w59.getLogger().e("Crashlytics encountered a problem during asynchronous initialization.", e);
            }
        } catch (Throwable th) {
            o();
            throw th;
        }
    }

    private void finishInitSynchronously(final poe poeVar) {
        Future<?> futureSubmit = this.q.a.getExecutor().submit(new Runnable() { // from class: z23
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$finishInitSynchronously$9(poeVar);
            }
        });
        w59.getLogger().d("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            futureSubmit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            w59.getLogger().e("Crashlytics was interrupted during initialization.", e);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e2) {
            w59.getLogger().e("Crashlytics encountered a problem during initialization.", e2);
        } catch (TimeoutException e3) {
            w59.getLogger().e("Crashlytics timed out during initialization.", e3);
        }
    }

    public static String getVersion() {
        return "20.0.3";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$checkForPreviousCrash$10() throws Exception {
        return Boolean.valueOf(this.i.p());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$log$2(long j, String str) {
        this.i.K(j, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$log$3(final long j, final String str) {
        this.q.b.submit(new Runnable() { // from class: g33
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$log$2(j, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$logException$1(Throwable th, Map map) {
        this.i.J(Thread.currentThread(), th, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$logFatalException$8(Throwable th) {
        this.i.G(x, Integer.toString(this.d.getRecordedOnDemandExceptions()));
        this.i.G(y, Integer.toString(this.d.getDroppedOnDemandExceptions()));
        this.i.A(Thread.currentThread(), th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setCustomKey$5(String str, String str2) {
        this.i.E(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setCustomKeys$6(Map map) {
        this.i.F(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setInternalKey$7(String str, String str2) {
        this.i.G(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUserId$4(String str) {
        this.i.H(str);
    }

    public static boolean n(String str, boolean z2) {
        if (!z2) {
            w59.getLogger().v("Configured not to require a build ID.");
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        Log.e(w59.c, ".");
        Log.e(w59.c, ".     |  | ");
        Log.e(w59.c, ".     |  |");
        Log.e(w59.c, ".     |  |");
        Log.e(w59.c, ".   \\ |  | /");
        Log.e(w59.c, ".    \\    /");
        Log.e(w59.c, ".     \\  /");
        Log.e(w59.c, ".      \\/");
        Log.e(w59.c, ".");
        Log.e(w59.c, r);
        Log.e(w59.c, ".");
        Log.e(w59.c, ".      /\\");
        Log.e(w59.c, ".     /  \\");
        Log.e(w59.c, ".    /    \\");
        Log.e(w59.c, ".   / |  | \\");
        Log.e(w59.c, ".     |  |");
        Log.e(w59.c, ".     |  |");
        Log.e(w59.c, ".     |  |");
        Log.e(w59.c, ".");
        return false;
    }

    @kya
    public Task<Boolean> checkForUnsentReports() {
        return this.i.n();
    }

    public Task<Void> deleteUnsentReports() {
        return this.i.o();
    }

    public boolean didCrashOnPreviousExecution() {
        return this.h;
    }

    @vn1
    public Task<Void> doBackgroundInitializationAsync(final poe poeVar) {
        return this.q.a.submit(new Runnable() { // from class: x23
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$doBackgroundInitializationAsync$0(poeVar);
            }
        });
    }

    public boolean isCrashlyticsCollectionEnabled() {
        return this.c.isAutomaticDataCollectionEnabled();
    }

    public boolean l() {
        return this.f.isPresent();
    }

    public void log(final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis() - this.e;
        this.q.a.submit(new Runnable() { // from class: i33
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$log$3(jCurrentTimeMillis, str);
            }
        });
    }

    public void logException(@kya final Throwable th, @kya final Map<String, String> map) {
        this.q.a.submit(new Runnable() { // from class: f33
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$logException$1(th, map);
            }
        });
    }

    public void logFatalException(final Throwable th) {
        w59.getLogger().d("Recorded on-demand fatal events: " + this.d.getRecordedOnDemandExceptions());
        w59.getLogger().d("Dropped on-demand fatal events: " + this.d.getDroppedOnDemandExceptions());
        this.q.a.submit(new Runnable() { // from class: b33
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$logFatalException$8(th);
            }
        });
    }

    public w23 m() {
        return this.i;
    }

    public void o() {
        a53.checkBackgroundThread();
        try {
            if (this.f.remove()) {
                return;
            }
            w59.getLogger().w("Initialization marker file was not properly removed.");
        } catch (Exception e) {
            w59.getLogger().e("Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }

    public boolean onPreExecute(a30 a30Var, poe poeVar) {
        if (!n(a30Var.b, pc2.getBooleanResourceValue(this.a, u, true))) {
            throw new IllegalStateException(r);
        }
        String sessionId = new vj1().getSessionId();
        try {
            this.g = new k33(A, this.k);
            this.f = new k33(z, this.k);
            p7h p7hVar = new p7h(sessionId, this.k, this.q);
            y49 y49Var = new y49(this.k);
            bfa bfaVar = new bfa(1024, new ehd(10));
            this.p.setupListener(p7hVar);
            this.i = new w23(this.a, this.j, this.c, this.k, this.g, a30Var, p7hVar, y49Var, ane.create(this.a, this.j, this.k, a30Var, y49Var, p7hVar, bfaVar, poeVar, this.d, this.n, this.q), this.o, this.m, this.n, this.q);
            boolean zL = l();
            checkForPreviousCrash();
            this.i.r(sessionId, Thread.getDefaultUncaughtExceptionHandler(), poeVar);
            if (!zL || !pc2.canTryConnection(this.a)) {
                w59.getLogger().d("Successfully configured exception handler.");
                return true;
            }
            w59.getLogger().d("Crashlytics did not finish previous background initialization. Initializing synchronously.");
            finishInitSynchronously(poeVar);
            return false;
        } catch (Exception e) {
            w59.getLogger().e("Crashlytics was not started due to an exception during initialization", e);
            this.i = null;
            return false;
        }
    }

    public void p() {
        a53.checkBackgroundThread();
        this.f.create();
        w59.getLogger().v("Initialization marker file was created.");
    }

    public Task<Void> sendUnsentReports() {
        return this.i.D();
    }

    public void setCrashlyticsCollectionEnabled(@l1b Boolean bool) {
        this.c.setCrashlyticsDataCollectionEnabled(bool);
    }

    public void setCustomKey(final String str, final String str2) {
        this.q.a.submit(new Runnable() { // from class: d33
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$setCustomKey$5(str, str2);
            }
        });
    }

    public void setCustomKeys(final Map<String, String> map) {
        if (map.isEmpty()) {
            return;
        }
        this.q.a.submit(new Runnable() { // from class: y23
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$setCustomKeys$6(map);
            }
        });
    }

    public void setInternalKey(final String str, final String str2) {
        this.q.a.submit(new Runnable() { // from class: e33
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$setInternalKey$7(str, str2);
            }
        });
    }

    public void setUserId(final String str) {
        this.q.a.submit(new Runnable() { // from class: c33
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$setUserId$4(str);
            }
        });
    }
}
