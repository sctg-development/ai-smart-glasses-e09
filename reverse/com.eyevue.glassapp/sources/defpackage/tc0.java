package defpackage;

import android.content.Context;
import androidx.lifecycle.q;
import androidx.work.b;
import com.watchfun.trans.translation.ConvertWorker;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class tc0 {
    public static final String b = "audio_conversion_work";
    public final bxh a;

    public tc0(Context context) {
        this.a = bxh.getInstance(context.getApplicationContext());
    }

    public void cancelAllConversions() {
        this.a.cancelUniqueWork(b);
    }

    public UUID enqueueConversion(long time, String pcmPath, String mp3Path) throws Throwable {
        gob gobVarBuild = new gob.a(ConvertWorker.class).setInputData(new b.a().putLong("key_time", time).putString("key_pcm_path", pcmPath).putString(ConvertWorker.H, mp3Path).build()).build();
        this.a.enqueueUniqueWork(b, j15.APPEND, gobVarBuild);
        return gobVarBuild.getId();
    }

    public q<List<wwh>> getAllWorkInfos() {
        return this.a.getWorkInfosForUniqueWorkLiveData(b);
    }

    public q<wwh> getWorkInfo(UUID workId) {
        return this.a.getWorkInfoByIdLiveData(workId);
    }
}
