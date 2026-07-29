package com.zlw.main.recorderlib.recorder;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.f;
import com.watchfun.voicenotes.R;
import defpackage.a69;
import defpackage.fbd;
import defpackage.gbd;
import defpackage.obd;
import defpackage.smd;
import defpackage.wbd;
import defpackage.xbd;
import defpackage.zi5;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class RecordService extends Service {
    public static final int C = 0;
    public static final int F = 1;
    public static final int H = 2;
    public static final int L = 3;
    public static final int M = 4;
    public static final String N = "path";
    public static final String c = "RecordService";
    public static final int d = 49153;
    public static final String e = "foreground_channel_id";
    public static a f = new a();
    public static final String m = "action_type";
    public NotificationManager a;
    public boolean b;

    private Notification buildNotification() {
        return new NotificationCompat.Builder(this, "foreground_channel_id").setContentTitle(getString(R.string.trans_voice_notes_tip)).setContentText(getString(R.string.string_recording)).setSmallIcon(R.drawable.ic_record_mic_status_doing).build();
    }

    public static boolean changeFormat(a.EnumC0292a enumC0292a) {
        if (getState() != b.h.IDLE) {
            return false;
        }
        f.setFormat(enumC0292a);
        return true;
    }

    public static boolean changeRecordConfig(a aVar) {
        if (getState() != b.h.IDLE) {
            return false;
        }
        f = aVar;
        return true;
    }

    public static void changeRecordDir(String str) {
        f.setRecordDir(str);
    }

    @smd(26)
    private void createNotificationChannel() {
        this.a.createNotificationChannel(new NotificationChannel("foreground_channel_id", "Recording Service", 3));
    }

    private void doPauseRecording() {
        a69.v(c, "doResumeRecording", new Object[0]);
        b.x().z();
    }

    private void doResumeRecording() {
        a69.v(c, "doResumeRecording", new Object[0]);
        b.x().A();
    }

    private void doStartRecording(String str) {
        a69.v(c, "doStartRecording path: %s", str);
        b.x().start(str, f);
    }

    private void doStopRecording() throws Throwable {
        a69.v(c, "doStopRecording", new Object[0]);
        b.x().stop();
        stopSelf();
    }

    public static a getCurrentConfig() {
        return f;
    }

    private static String getFilePath() {
        String recordDir = f.getRecordDir();
        if (zi5.createOrExistsDir(recordDir)) {
            return String.format(Locale.getDefault(), "%s/%s%s", recordDir, String.format(Locale.getDefault(), "record_%s", zi5.getNowString(new SimpleDateFormat("yyyyMMdd_HH_mm_ss", Locale.SIMPLIFIED_CHINESE))), f.getFormat().getExtension());
        }
        a69.w(c, "文件夹创建失败：%s", recordDir);
        return null;
    }

    public static a getRecordConfig() {
        return f;
    }

    public static b.h getState() {
        return b.x().y();
    }

    public static void pauseRecording(Context context) {
        Intent intent = new Intent(context, (Class<?>) RecordService.class);
        intent.putExtra(m, 4);
        context.startService(intent);
    }

    public static void resumeRecording(Context context) {
        Intent intent = new Intent(context, (Class<?>) RecordService.class);
        intent.putExtra(m, 3);
        context.startService(intent);
    }

    public static void setCurrentConfig(a aVar) {
        f = aVar;
    }

    public static void setRecordDataListener(fbd fbdVar) {
        b.x().B(fbdVar);
    }

    public static void setRecordFftDataListener(gbd gbdVar) {
        b.x().setRecordFftDataListener(gbdVar);
    }

    public static void setRecordResultListener(obd obdVar) {
        b.x().C(obdVar);
    }

    public static void setRecordSoundSizeListener(wbd wbdVar) {
        b.x().D(wbdVar);
    }

    public static void setRecordStateListener(xbd xbdVar) {
        b.x().E(xbdVar);
    }

    private void showNotification() {
        String str = c;
        f.d(str, "showNotification called");
        if (this.a == null) {
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            this.a = notificationManager;
            if (notificationManager == null) {
                f.e(str, "mNotificationManager is null. Cannot send notification.");
                return;
            }
        }
        Notification notificationBuildNotification = buildNotification();
        if (notificationBuildNotification == null) {
            f.e(str, "Failed to build notification.");
            return;
        }
        createNotificationChannel();
        try {
            this.a.notify(d, notificationBuildNotification);
            startForeground(d, notificationBuildNotification);
            f.d(str, "startForeground called");
        } catch (Exception e2) {
            f.e(c, "Error notifying: " + e2.getMessage());
        }
    }

    public static void startRecording(Context context) {
        Intent intent = new Intent(context, (Class<?>) RecordService.class);
        intent.putExtra(m, 1);
        intent.putExtra("path", getFilePath());
        context.startService(intent);
    }

    public static void startService(Context context) {
        context.startService(new Intent(context, (Class<?>) RecordService.class));
    }

    public static void stopRecording(Context context) {
        Intent intent = new Intent(context, (Class<?>) RecordService.class);
        intent.putExtra(m, 2);
        context.startService(intent);
    }

    @Override // android.app.Service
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
        this.b = false;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) throws Throwable {
        if (intent == null) {
            return super.onStartCommand(intent, i, i2);
        }
        if (!this.b) {
            showNotification();
            this.b = true;
        }
        Bundle extras = intent.getExtras();
        if (extras == null || !extras.containsKey(m)) {
            return super.onStartCommand(intent, i, i2);
        }
        int i3 = extras.getInt(m, 0);
        if (i3 == 1) {
            doStartRecording(extras.getString("path"));
        } else if (i3 == 2) {
            doStopRecording();
        } else if (i3 == 3) {
            doResumeRecording();
        } else if (i3 == 4) {
            doPauseRecording();
        }
        return 1;
    }
}
