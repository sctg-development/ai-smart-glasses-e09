package com.eyevue.glassapp.floatwindow.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.f;
import com.eyevue.common.R;
import com.eyevue.glassapp.services.EyevueAiService;
import defpackage.l1b;
import defpackage.mh8;
import defpackage.smd;
import defpackage.wle;

/* JADX INFO: loaded from: classes4.dex */
public class DaemonService extends Service {
    public static final String e = "DaemonService";
    public static final int f = 100;
    public static final String m = "DaemonServiceChannel";
    public NotificationManager a;
    public boolean b;
    public boolean c;
    public final ServiceConnection d = new a();

    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            DaemonService.this.c = true;
            f.e(DaemonService.e, "NewAiService onServiceConnected");
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            f.e(DaemonService.e, "NewAiService onServiceDisconnected");
            DaemonService.this.startAiService();
            DaemonService.this.c = false;
        }
    }

    private Notification buildNotification() {
        return new NotificationCompat.Builder(this, m).setContentTitle(getString(R.string.app_name)).setContentText(getString(R.string.string_app_running)).setSmallIcon(R.mipmap.ic_eyevue_launcher).build();
    }

    @smd(26)
    private void createNotificationChannel() {
        this.a.createNotificationChannel(new NotificationChannel(m, "Recording Service", 3));
    }

    private void showNotification() {
        mh8.setLanguage(this);
        f.d(e, "showNotification called");
        if (this.a == null) {
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            this.a = notificationManager;
            if (notificationManager == null) {
                f.e(e, "mNotificationManager is null. Cannot send notification.");
                return;
            }
        }
        Notification notificationBuildNotification = buildNotification();
        if (notificationBuildNotification == null) {
            f.e(e, "Failed to build notification.");
            return;
        }
        createNotificationChannel();
        try {
            this.a.notify(100, notificationBuildNotification);
            startForeground(100, notificationBuildNotification);
            f.d(e, "startForeground called");
        } catch (Exception e2) {
            f.e(e, "Error notifying: " + e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startAiService() {
        if (wle.isServiceRunning((Class<?>) EyevueAiService.class)) {
            return;
        }
        f.e(e, "startService : NewAiService");
        bindService(new Intent(this, (Class<?>) EyevueAiService.class), this.d, 1);
    }

    @Override // android.app.Service
    @l1b
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.a = (NotificationManager) getSystemService("notification");
        showNotification();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        NotificationManager notificationManager = this.a;
        if (notificationManager != null) {
            notificationManager.cancel(100);
        }
        this.b = false;
        if (this.c) {
            unbindService(this.d);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (!this.b) {
            showNotification();
            this.b = true;
        }
        startAiService();
        return 1;
    }
}
