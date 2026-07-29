package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: loaded from: classes5.dex */
@p3f
public final class cne implements Application.ActivityLifecycleCallbacks {

    @dza
    public final gre a;
    public boolean b;

    @ip7
    public cne(@dza gre greVar) {
        t08.checkNotNullParameter(greVar, "sharedSessionRepository");
        this.a = greVar;
        this.b = true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@dza Activity activity, @k1b Bundle bundle) {
        t08.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@dza Activity activity) {
        t08.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@dza Activity activity) {
        t08.checkNotNullParameter(activity, "activity");
        if (this.b) {
            this.a.appBackground();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@dza Activity activity) {
        t08.checkNotNullParameter(activity, "activity");
        if (this.b) {
            this.a.appForeground();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@dza Activity activity, @dza Bundle bundle) {
        t08.checkNotNullParameter(activity, "activity");
        t08.checkNotNullParameter(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@dza Activity activity) {
        t08.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@dza Activity activity) {
        t08.checkNotNullParameter(activity, "activity");
    }

    public final void onAppDelete() {
        this.b = false;
    }
}
