package defpackage;

import android.os.Trace;

/* JADX INFO: loaded from: classes3.dex */
@smd(18)
public final class bgg {
    private bgg() {
    }

    public static void beginSection(@kya String str) {
        Trace.beginSection(str);
    }

    public static void endSection() {
        Trace.endSection();
    }
}
