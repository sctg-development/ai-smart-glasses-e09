package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.t;
import defpackage.dza;
import defpackage.js8;
import defpackage.k1b;
import defpackage.la4;
import defpackage.lb8;
import defpackage.lr4;
import defpackage.mkh;
import defpackage.oo3;
import defpackage.smd;
import defpackage.t08;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements js8 {
    public static final long H = 700;
    public int a;
    public int b;

    @k1b
    public Handler e;

    @dza
    public static final b F = new b(null);

    @dza
    public static final t L = new t();
    public boolean c = true;
    public boolean d = true;

    @dza
    public final p f = new p(this);

    @dza
    public final Runnable m = new Runnable() { // from class: hvc
        @Override // java.lang.Runnable
        public final void run() {
            t.delayedPauseRunnable$lambda$0(this.a);
        }
    };

    @dza
    public final w.a C = new d();

    @smd(29)
    public static final class a {

        @dza
        public static final a a = new a();

        private a() {
        }

        @lb8
        @la4
        public static final void registerActivityLifecycleCallbacks(@dza Activity activity, @dza Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            t08.checkNotNullParameter(activity, "activity");
            t08.checkNotNullParameter(activityLifecycleCallbacks, "callback");
            activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @mkh
        public static /* synthetic */ void getTIMEOUT_MS$lifecycle_process_release$annotations() {
        }

        @lb8
        @dza
        public final js8 get() {
            return t.L;
        }

        @lb8
        public final void init$lifecycle_process_release(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            t.L.attach$lifecycle_process_release(context);
        }

        private b() {
        }
    }

    public static final class c extends lr4 {

        public static final class a extends lr4 {
            final /* synthetic */ t this$0;

            public a(t tVar) {
                this.this$0 = tVar;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(@dza Activity activity) {
                t08.checkNotNullParameter(activity, "activity");
                this.this$0.activityResumed$lifecycle_process_release();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(@dza Activity activity) {
                t08.checkNotNullParameter(activity, "activity");
                this.this$0.activityStarted$lifecycle_process_release();
            }
        }

        public c() {
        }

        @Override // defpackage.lr4, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@dza Activity activity, @k1b Bundle bundle) {
            t08.checkNotNullParameter(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                w.b.get(activity).setProcessListener(t.this.C);
            }
        }

        @Override // defpackage.lr4, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@dza Activity activity) {
            t08.checkNotNullParameter(activity, "activity");
            t.this.activityPaused$lifecycle_process_release();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        @smd(29)
        public void onActivityPreCreated(@dza Activity activity, @k1b Bundle bundle) {
            t08.checkNotNullParameter(activity, "activity");
            a.registerActivityLifecycleCallbacks(activity, new a(t.this));
        }

        @Override // defpackage.lr4, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@dza Activity activity) {
            t08.checkNotNullParameter(activity, "activity");
            t.this.activityStopped$lifecycle_process_release();
        }
    }

    public static final class d implements w.a {
        public d() {
        }

        @Override // androidx.lifecycle.w.a
        public void onCreate() {
        }

        @Override // androidx.lifecycle.w.a
        public void onResume() {
            t.this.activityResumed$lifecycle_process_release();
        }

        @Override // androidx.lifecycle.w.a
        public void onStart() {
            t.this.activityStarted$lifecycle_process_release();
        }
    }

    private t() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void delayedPauseRunnable$lambda$0(t tVar) {
        t08.checkNotNullParameter(tVar, "this$0");
        tVar.dispatchPauseIfNeeded$lifecycle_process_release();
        tVar.dispatchStopIfNeeded$lifecycle_process_release();
    }

    @lb8
    @dza
    public static final js8 get() {
        return F.get();
    }

    public final void activityPaused$lifecycle_process_release() {
        int i = this.b - 1;
        this.b = i;
        if (i == 0) {
            Handler handler = this.e;
            t08.checkNotNull(handler);
            handler.postDelayed(this.m, 700L);
        }
    }

    public final void activityResumed$lifecycle_process_release() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.handleLifecycleEvent(j.a.ON_RESUME);
                this.c = false;
            } else {
                Handler handler = this.e;
                t08.checkNotNull(handler);
                handler.removeCallbacks(this.m);
            }
        }
    }

    public final void activityStarted$lifecycle_process_release() {
        int i = this.a + 1;
        this.a = i;
        if (i == 1 && this.d) {
            this.f.handleLifecycleEvent(j.a.ON_START);
            this.d = false;
        }
    }

    public final void activityStopped$lifecycle_process_release() {
        this.a--;
        dispatchStopIfNeeded$lifecycle_process_release();
    }

    public final void attach$lifecycle_process_release(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        this.e = new Handler();
        this.f.handleLifecycleEvent(j.a.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        t08.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c());
    }

    public final void dispatchPauseIfNeeded$lifecycle_process_release() {
        if (this.b == 0) {
            this.c = true;
            this.f.handleLifecycleEvent(j.a.ON_PAUSE);
        }
    }

    public final void dispatchStopIfNeeded$lifecycle_process_release() {
        if (this.a == 0 && this.c) {
            this.f.handleLifecycleEvent(j.a.ON_STOP);
            this.d = true;
        }
    }

    @Override // defpackage.js8
    @dza
    public j getLifecycle() {
        return this.f;
    }
}
