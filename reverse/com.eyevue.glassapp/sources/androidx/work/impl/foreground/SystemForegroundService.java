package androidx.work.impl.foreground;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LifecycleService;
import defpackage.be9;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.u59;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class SystemForegroundService extends LifecycleService implements androidx.work.impl.foreground.a.b {
    public static final String f = u59.tagWithPrefix("SystemFgService");

    @l1b
    public static SystemForegroundService m = null;
    public Handler b;
    public boolean c;
    public androidx.work.impl.foreground.a d;
    public NotificationManager e;

    public class a implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ Notification b;
        public final /* synthetic */ int c;

        public a(final int val$notificationId, final Notification val$notification, final int val$notificationType) {
            this.a = val$notificationId;
            this.b = val$notification;
            this.c = val$notificationType;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Build.VERSION.SDK_INT >= 29) {
                SystemForegroundService.this.startForeground(this.a, this.b, this.c);
            } else {
                SystemForegroundService.this.startForeground(this.a, this.b);
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ Notification b;

        public b(final int val$notificationId, final Notification val$notification) {
            this.a = val$notificationId;
            this.b = val$notification;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.e.notify(this.a, this.b);
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ int a;

        public c(final int val$notificationId) {
            this.a = val$notificationId;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.e.cancel(this.a);
        }
    }

    @l1b
    public static SystemForegroundService getInstance() {
        return m;
    }

    @be9
    private void initializeDispatcher() {
        this.b = new Handler(Looper.getMainLooper());
        this.e = (NotificationManager) getApplicationContext().getSystemService("notification");
        androidx.work.impl.foreground.a aVar = new androidx.work.impl.foreground.a(getApplicationContext());
        this.d = aVar;
        aVar.e(this);
    }

    @Override // androidx.work.impl.foreground.a.b
    public void cancelNotification(final int notificationId) {
        this.b.post(new c(notificationId));
    }

    @Override // androidx.work.impl.foreground.a.b
    public void notify(final int notificationId, @kya final Notification notification) {
        this.b.post(new b(notificationId, notification));
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        m = this;
        initializeDispatcher();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.d.c();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(@l1b Intent intent, int flags, int startId) {
        super.onStartCommand(intent, flags, startId);
        if (this.c) {
            u59.get().info(f, "Re-initializing SystemForegroundService after a request to shut-down.", new Throwable[0]);
            this.d.c();
            initializeDispatcher();
            this.c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.d.d(intent);
        return 3;
    }

    @Override // androidx.work.impl.foreground.a.b
    public void startForeground(final int notificationId, final int notificationType, @kya final Notification notification) {
        this.b.post(new a(notificationId, notification, notificationType));
    }

    @Override // androidx.work.impl.foreground.a.b
    @be9
    public void stop() {
        this.c = true;
        u59.get().debug(f, "All commands completed.", new Throwable[0]);
        stopForeground(true);
        m = null;
        stopSelf();
    }
}
