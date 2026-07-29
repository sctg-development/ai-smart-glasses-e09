package com.watchfun.trans.translation;

import android.app.IntentService;
import android.content.Intent;
import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.ReturnCode;
import com.watchfun.trans.database.transmachine.TransMachineDatabase;
import defpackage.ekg;
import defpackage.l1b;
import java.io.File;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class ConvertIntentService extends IntentService {
    public static final String c = "key_pcm_path";
    public static final String d = "key_mp_path";
    public static final String e = "key_time";
    public static final int f = 44100;
    public TransMachineDatabase a;
    public ekg b;

    public ConvertIntentService() {
        super("ConvertIntentService");
    }

    private void convertPcmToMp3(long time, String pcmPath, String mp3Path) throws Exception {
        File file = new File(pcmPath);
        new File(mp3Path);
        if (file.exists()) {
            if (!ReturnCode.isSuccess(FFmpegKit.execute(String.format(Locale.US, "-y -f s16le -ar %d -ac 1 -i \"%s\" \"%s\"", 44100, pcmPath.replace("\" ", "\\\" "), mp3Path.replace("\" ", "\\\" "))).getReturnCode())) {
                throw new Exception("PCM 转换为 MP3 失败");
            }
            this.b.updateSourceVoicePathByTime(time, mp3Path);
        }
    }

    @Override // android.app.IntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.IntentService
    public void onHandleIntent(@l1b Intent intent) {
        if (intent != null) {
            if (this.a == null) {
                this.a = TransMachineDatabase.getDatabase(getApplicationContext());
            }
            this.b = this.a.messageDao();
            String stringExtra = intent.getStringExtra("key_pcm_path");
            String stringExtra2 = intent.getStringExtra(d);
            long longExtra = intent.getLongExtra("key_time", -1L);
            if (stringExtra == null || stringExtra2 == null || longExtra == -1) {
                return;
            }
            try {
                convertPcmToMp3(longExtra, stringExtra, stringExtra2);
            } catch (Exception unused) {
            }
        }
    }
}
