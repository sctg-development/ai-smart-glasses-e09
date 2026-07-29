package com.eyevue.glassapp.services;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.media.RingtoneManager;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.f;
import com.eyevue.common.R;
import defpackage.jpe;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public class AlarmService extends Service {
    public static final int F = 10;
    public static final String H = "alarm_channel";
    public static final String L = "ACTION_STOP";
    public static final String M = "ACTION_CANCEL";
    public MediaPlayer a;
    public PowerManager.WakeLock b;
    public String c;
    public boolean d;
    public NotificationManager f;
    public long m;
    public Handler e = new Handler(Looper.getMainLooper());
    public final Runnable C = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AlarmService.this.a == null || !AlarmService.this.a.isPlaying()) {
                return;
            }
            AlarmService.this.a.stop();
        }
    }

    private void createNotificationChannel() {
        NotificationChannel notificationChannel = new NotificationChannel(H, "Alarm Reminder", 4);
        notificationChannel.setDescription("Channel for alarm notifications");
        notificationChannel.enableVibration(true);
        notificationChannel.setLockscreenVisibility(1);
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        this.f = notificationManager;
        notificationManager.createNotificationChannel(notificationChannel);
    }

    private void playAlarmSound() {
        MediaPlayer mediaPlayerCreate = MediaPlayer.create(this, RingtoneManager.getDefaultUri(4));
        this.a = mediaPlayerCreate;
        mediaPlayerCreate.setLooping(true);
        this.a.start();
    }

    private void showNotification() {
        Intent intent = new Intent(this, (Class<?>) AlarmService.class);
        intent.setAction(L);
        PendingIntent service = PendingIntent.getService(this, 0, intent, 201326592);
        f.e("showNotification: remakrs = " + this.c);
        Intent intent2 = new Intent(this, (Class<?>) AlarmReceiver.class);
        intent2.setAction(M);
        Notification notificationBuild = new NotificationCompat.Builder(this, H).setContentTitle(getString(R.string.string_alarm_service_start_tip)).setContentText(TextUtils.isEmpty(this.c) ? "" : this.c).setSmallIcon(R.mipmap.ic_eyevue_launcher).setPriority(1).setAutoCancel(false).setOngoing(true).setDeleteIntent(PendingIntent.getBroadcast(this, 1, intent2, jpe.a.i)).setContentIntent(service).addAction(0, getString(R.string.stop_record_voice), service).build();
        NotificationManager notificationManager = this.f;
        if (notificationManager != null) {
            notificationManager.notify(10, notificationBuild);
        }
    }

    private void stopMusicAndSelf() {
        MediaPlayer mediaPlayer = this.a;
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                this.a.stop();
            }
            this.a.release();
            this.a = null;
        }
        PowerManager.WakeLock wakeLock = this.b;
        if (wakeLock != null && wakeLock.isHeld()) {
            this.b.release();
        }
        stopSelf();
    }

    @Override // android.app.Service
    @l1b
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) getSystemService("power")).newWakeLock(805306394, "MyApp::MyAlarmWakeLock");
        this.b = wakeLockNewWakeLock;
        wakeLockNewWakeLock.acquire(600000L);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        MediaPlayer mediaPlayer = this.a;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.a.release();
        }
        NotificationManager notificationManager = this.f;
        if (notificationManager != null) {
            notificationManager.cancel(10);
        }
        this.e.removeCallbacksAndMessages(null);
        this.d = false;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null) {
            this.c = intent.getStringExtra(AlarmReceiver.c);
            this.m = intent.getLongExtra("timestamp", 0L);
            if (L.equals(intent.getAction()) || M.equals(intent.getAction())) {
                stopMusicAndSelf();
            }
        }
        if (!this.d) {
            createNotificationChannel();
            showNotification();
            this.e.removeCallbacks(this.C);
            this.e.postDelayed(this.C, 300000L);
            this.d = true;
        }
        return 1;
    }

    @Override // android.app.Service
    public void onTimeout(int startId) {
        super.onTimeout(startId);
        stopSelf();
    }
}
