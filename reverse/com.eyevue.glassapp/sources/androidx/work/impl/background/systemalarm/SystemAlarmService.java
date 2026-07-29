package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.lifecycle.LifecycleService;
import defpackage.be9;
import defpackage.fpd;
import defpackage.ioh;
import defpackage.u59;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class SystemAlarmService extends LifecycleService implements d.c {
    public static final String d = u59.tagWithPrefix("SystemAlarmService");
    public d b;
    public boolean c;

    @be9
    private void initializeDispatcher() {
        d dVar = new d(this);
        this.b = dVar;
        dVar.h(this);
    }

    @Override // androidx.work.impl.background.systemalarm.d.c
    @be9
    public void onAllCommandsCompleted() {
        this.c = true;
        u59.get().debug(d, "All commands completed in dispatcher", new Throwable[0]);
        ioh.checkWakeLocks();
        stopSelf();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        initializeDispatcher();
        this.c = false;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.c = true;
        this.b.f();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        super.onStartCommand(intent, flags, startId);
        if (this.c) {
            u59.get().info(d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.", new Throwable[0]);
            this.b.f();
            initializeDispatcher();
            this.c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.b.add(intent, startId);
        return 3;
    }
}
