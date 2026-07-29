package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface xwc {

    public interface a {
        xwc createProgressiveMediaExtractor(uic uicVar);
    }

    void disableSeekingOnMp3Streams();

    long getCurrentInputPosition();

    void init(eg3 eg3Var, Uri uri, Map<String, List<String>> map, long j, long j2, r85 r85Var) throws IOException;

    int read(jnc jncVar) throws IOException;

    void release();

    void seek(long j, long j2);
}
