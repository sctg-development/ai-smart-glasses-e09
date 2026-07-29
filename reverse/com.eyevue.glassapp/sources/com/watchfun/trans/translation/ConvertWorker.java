package com.watchfun.trans.translation;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.b;
import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.ReturnCode;
import com.watchfun.trans.database.transmachine.TransMachineDatabase;
import defpackage.e5c;
import defpackage.ekg;
import defpackage.kya;
import defpackage.ti5;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class ConvertWorker extends Worker {
    public static final String F = "key_pcm_path";
    public static final String H = "key_mp3_path";
    public static final String L = "progress";
    public static final String M = "key_time";
    public static final int N = 44100;
    public ekg C;
    public TransMachineDatabase m;

    public interface a {
        void onProgress(int progress);
    }

    public ConvertWorker(@kya Context context, @kya WorkerParameters workerParams) {
        super(context.getApplicationContext(), workerParams);
        this.m = TransMachineDatabase.getDatabase(context.getApplicationContext());
    }

    private void convertPcmToMp3(long time, String pcmPath, String mp3Path) throws Exception {
        File file = new File(pcmPath);
        File file2 = new File(mp3Path);
        if (file.exists() && file2.exists()) {
            if (!ReturnCode.isSuccess(FFmpegKit.execute(String.format("-y -f s16le -ar %d -ac 1 -i %s %s", 44100, pcmPath, mp3Path)).getReturnCode())) {
                throw new Exception("PCM 转换为 MP3 失败");
            }
            this.C.updateSourceVoicePathByTime(time, mp3Path);
        }
    }

    @Override // androidx.work.Worker
    @kya
    public ListenableWorker.a doWork() {
        this.C = this.m.messageDao();
        String string = getInputData().getString("key_pcm_path");
        String strReplace = string.replace(ti5.c, e5c.w);
        long j = getInputData().getLong("key_time", -1L);
        if (strReplace == null || j == -1) {
            return ListenableWorker.a.failure();
        }
        try {
            convertPcmToMp3(j, string, strReplace);
            return ListenableWorker.a.success(new b.a().putString(H, strReplace).build());
        } catch (Exception unused) {
            return ListenableWorker.a.failure();
        }
    }
}
