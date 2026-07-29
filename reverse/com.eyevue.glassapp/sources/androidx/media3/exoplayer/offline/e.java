package androidx.media3.exoplayer.offline;

import defpackage.f4h;
import defpackage.l1b;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface e {

    public interface a {
        void onProgress(long j, long j2, float f);
    }

    void cancel();

    void download(@l1b a aVar) throws InterruptedException, IOException;

    void remove();
}
