package com.watchfun.voicenotes;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Environment;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.f;
import com.watchfun.translatemodule.AudioRecorder;
import com.watchfun.voicenotes.RecordingService2;
import defpackage.l1b;
import defpackage.mh8;
import defpackage.oy8;
import defpackage.rc4;
import defpackage.smd;
import defpackage.v85;
import defpackage.xgb;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class RecordingService2 extends Service implements xgb<String> {
    public static final int f = 49152;
    public static final String m = "foreground_channel_id";
    public NotificationManager a;
    public final String b = "Mp3Recorder";
    public String c;
    public boolean d;
    public AudioRecorder e;

    private Notification buildNotification() {
        return new NotificationCompat.Builder(this, "foreground_channel_id").setContentTitle(getString(R.string.trans_voice_notes_tip)).setContentText(getString(R.string.string_recording)).setSmallIcon(R.drawable.ic_record_mic_status_doing).build();
    }

    @smd(26)
    private void createNotificationChannel() {
        this.a.createNotificationChannel(new NotificationChannel("foreground_channel_id", "Recording Service", 3));
    }

    private void initRecordConfig() {
        File file = new File(getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "/audio/");
        if (!file.exists()) {
            file.mkdirs();
        }
        this.c = (file.getAbsolutePath() + rc4.b + System.currentTimeMillis() + "") + "_phone.pcm";
        oy8.get("recorder_file").post(this.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startRecord$0(byte[] bArr, int i, int i2) {
    }

    private void showNotification() {
        mh8.setLanguage(this);
        f.d("Mp3Recorder", "showNotification called");
        if (this.a == null) {
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            this.a = notificationManager;
            if (notificationManager == null) {
                f.e("Mp3Recorder", "mNotificationManager is null. Cannot send notification.");
                return;
            }
        }
        Notification notificationBuildNotification = buildNotification();
        if (notificationBuildNotification == null) {
            f.e("Mp3Recorder", "Failed to build notification.");
            return;
        }
        createNotificationChannel();
        try {
            this.a.notify(49152, notificationBuildNotification);
            startForeground(49152, notificationBuildNotification);
            f.d("Mp3Recorder", "startForeground called");
        } catch (Exception e) {
            f.e("Mp3Recorder", "Error notifying: " + e.getMessage());
        }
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
        oy8.get("record_action", String.class).observeForever(this);
        this.e = AudioRecorder.getInstance();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        NotificationManager notificationManager = this.a;
        if (notificationManager != null) {
            notificationManager.cancel(49152);
        }
        this.d = false;
        oy8.get("record_action", String.class).removeObserver(this);
        this.e.release();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        f.d("Mp3Recorder", "onStartCommand called");
        if (!this.d) {
            showNotification();
            this.d = true;
        }
        return 1;
    }

    public void startRecord() {
        this.e.startRecord(this.c, new AudioRecorder.RecordStreamListener() { // from class: kcd
            @Override // com.watchfun.translatemodule.AudioRecorder.RecordStreamListener
            public final void recordOfByte(byte[] bArr, int i, int i2) {
                RecordingService2.lambda$startRecord$0(bArr, i, i2);
            }
        });
    }

    public void stopRecord() {
        this.e.stopRecord();
    }

    @Override // defpackage.xgb
    public void onChanged(String str) {
        if (TextUtils.equals(str, "start")) {
            initRecordConfig();
            startRecord();
        } else {
            if (TextUtils.equals(str, "pause")) {
                return;
            }
            if (TextUtils.equals(str, "resume")) {
                startRecord();
            } else if (TextUtils.equals(str, v85.j)) {
                stopRecord();
            }
        }
    }
}
