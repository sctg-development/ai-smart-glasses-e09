package defpackage;

import android.os.Trace;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class agg {

    @dza
    public static final agg a = new agg();
    public static final int b = 0;

    private agg() {
    }

    @k1b
    public final Object beginSection(@dza String str) {
        Trace.beginSection(str);
        return null;
    }

    public final void endSection(@k1b Object obj) {
        Trace.endSection();
    }
}
