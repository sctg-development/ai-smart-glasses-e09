package defpackage;

import android.media.MediaExtractor;
import com.zlw.main.recorderlib.recorder.a;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class nka {
    public static final String a = "nka";

    public static long getDuration(String str) throws Throwable {
        if (!zi5.isFileExists(str) || !str.endsWith(a.EnumC0292a.MP3.getExtension())) {
            return 0L;
        }
        MediaExtractor mediaExtractor = null;
        try {
            try {
                MediaExtractor mediaExtractor2 = new MediaExtractor();
                try {
                    mediaExtractor2.setDataSource(str);
                    long j = mediaExtractor2.getTrackFormat(0).getLong("durationUs") / 1000;
                    mediaExtractor2.release();
                    return j;
                } catch (IOException e) {
                    e = e;
                    mediaExtractor = mediaExtractor2;
                    a69.e(e, a, e.getMessage(), new Object[0]);
                    if (mediaExtractor != null) {
                        mediaExtractor.release();
                    }
                    return 0L;
                } catch (Throwable th) {
                    th = th;
                    mediaExtractor = mediaExtractor2;
                    if (mediaExtractor != null) {
                        mediaExtractor.release();
                    }
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
