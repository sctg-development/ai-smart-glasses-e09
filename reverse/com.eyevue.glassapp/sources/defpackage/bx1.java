package defpackage;

import android.net.Uri;
import androidx.media3.common.a;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class bx1 implements pz8.e {
    public final long a = fz8.getNewId();
    public final qg3 b;
    public final int c;
    public final a d;
    public final int e;

    @l1b
    public final Object f;
    public final long g;
    public final long h;
    public final bhf i;

    public bx1(hg3 hg3Var, qg3 qg3Var, int i, a aVar, int i2, @l1b Object obj, long j, long j2) {
        this.i = new bhf(hg3Var);
        this.b = (qg3) r80.checkNotNull(qg3Var);
        this.c = i;
        this.d = aVar;
        this.e = i2;
        this.f = obj;
        this.g = j;
        this.h = j2;
    }

    public final long bytesLoaded() {
        return this.i.getBytesRead();
    }

    public final long getDurationUs() {
        return this.h - this.g;
    }

    public final Map<String, List<String>> getResponseHeaders() {
        return this.i.getLastResponseHeaders();
    }

    public final Uri getUri() {
        return this.i.getLastOpenedUri();
    }
}
