package com.watchfun.voicenotes.manager.voicenotes;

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
import com.watchfun.transcommon.R;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.utils.AppUtils;
import com.watchfun.transcommon.utils.HeaderUtils;
import com.watchfun.translatemodule.AsrActionMode;
import com.watchfun.translatemodule.VoiceWebSocketManager;
import defpackage.b10;
import defpackage.kxd;
import defpackage.l1b;
import defpackage.mh8;
import defpackage.oy8;
import defpackage.rc4;
import defpackage.smd;
import defpackage.v85;
import defpackage.xgb;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class RecordingService extends Service implements xgb<String> {
    public static final int f = 12582912;
    public static final String m = "foreground_channel_id";
    public NotificationManager a;
    public final String b = "Mp3Recorder";
    public String c;
    public String d;
    public boolean e;

    private Notification buildNotification() {
        return new NotificationCompat.Builder(this, "foreground_channel_id").setContentTitle(getString(R.string.trans_voice_notes_tip)).setContentText(getString(R.string.string_recording)).setSmallIcon(R.mipmap.ic_splash_logo).build();
    }

    @smd(26)
    private void createNotificationChannel() {
        this.a.createNotificationChannel(new NotificationChannel("foreground_channel_id", "Recording Service", 3));
    }

    private void initAsr() {
        File file = new File(getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "/audio/");
        if (!file.exists()) {
            file.mkdirs();
        }
        String str = file.getAbsolutePath() + rc4.b + System.currentTimeMillis() + "";
        this.c = str + "_phone.pcm";
        this.d = str + "_phone.wav";
        oy8.get("recorder_file").post(this.c);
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
            this.a.notify(f, notificationBuildNotification);
            startForeground(f, notificationBuildNotification);
            f.d("Mp3Recorder", "startForeground called");
        } catch (Exception e) {
            f.e("Mp3Recorder", "Error notifying: " + e.getMessage());
        }
    }

    private void startRecord() {
        TransLanguageData transLanguageData = AppUtils.getTransLanguageData(kxd.getInstance().getString("language_voice_notes"));
        VoiceWebSocketManager.getInstance().setVadTime(10800000L, 10800000L);
        VoiceWebSocketManager.getInstance().startAsr(transLanguageData == null ? "zh-CN" : transLanguageData.getIatLanguage(), true, this.c);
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
        VoiceWebSocketManager.getInstance().startSocket(this, b10.k, b10.e, b10.f, b10.b, HeaderUtils.buildWebsocketHeader(AsrActionMode.VOICE_NOTES_TYPE.getCode()));
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        NotificationManager notificationManager = this.a;
        if (notificationManager != null) {
            notificationManager.cancel(f);
        }
        this.e = false;
        oy8.get("record_action", String.class).removeObserver(this);
        VoiceWebSocketManager.getInstance().release();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        f.d("Mp3Recorder", "onStartCommand called");
        if (!this.e) {
            showNotification();
            this.e = true;
        }
        return 1;
    }

    public void stopRecord() {
        VoiceWebSocketManager.getInstance().stopAsr();
    }

    @Override // defpackage.xgb
    public void onChanged(String str) {
        if (TextUtils.equals(str, "start")) {
            initAsr();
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
