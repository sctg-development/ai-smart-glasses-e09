package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class fz8 {
    public static final AtomicLong h = new AtomicLong();
    public final long a;
    public final qg3 b;
    public final Uri c;
    public final Map<String, List<String>> d;
    public final long e;
    public final long f;
    public final long g;

    public fz8(long j, qg3 qg3Var, long j2) {
        this(j, qg3Var, qg3Var.a, Collections.emptyMap(), j2, 0L, 0L);
    }

    public static long getNewId() {
        return h.getAndIncrement();
    }

    public fz8(long j, qg3 qg3Var, Uri uri, Map<String, List<String>> map, long j2, long j3, long j4) {
        this.a = j;
        this.b = qg3Var;
        this.c = uri;
        this.d = map;
        this.e = j2;
        this.f = j3;
        this.g = j4;
    }
}
