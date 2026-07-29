package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.dza;
import defpackage.em1;
import defpackage.js8;
import defpackage.k1b;
import defpackage.qz3;
import defpackage.t08;

/* JADX INFO: loaded from: classes3.dex */
public class LifecycleService extends Service implements js8 {

    @dza
    public final c0 a = new c0(this);

    @Override // defpackage.js8
    @dza
    public j getLifecycle() {
        return this.a.getLifecycle();
    }

    @Override // android.app.Service
    @em1
    @k1b
    public IBinder onBind(@dza Intent intent) {
        t08.checkNotNullParameter(intent, "intent");
        this.a.onServicePreSuperOnBind();
        return null;
    }

    @Override // android.app.Service
    @em1
    public void onCreate() {
        this.a.onServicePreSuperOnCreate();
        super.onCreate();
    }

    @Override // android.app.Service
    @em1
    public void onDestroy() {
        this.a.onServicePreSuperOnDestroy();
        super.onDestroy();
    }

    @Override // android.app.Service
    @em1
    @qz3(message = "Deprecated in Java")
    public void onStart(@k1b Intent intent, int i) {
        this.a.onServicePreSuperOnStart();
        super.onStart(intent, i);
    }

    @Override // android.app.Service
    @em1
    public int onStartCommand(@k1b Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }
}
