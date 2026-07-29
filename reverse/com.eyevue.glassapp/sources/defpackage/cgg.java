package defpackage;

import android.os.Trace;

/* JADX INFO: loaded from: classes3.dex */
@smd(29)
public final class cgg {
    private cgg() {
    }

    public static void beginAsyncSection(@kya String str, int i) {
        Trace.beginAsyncSection(str, i);
    }

    public static void endAsyncSection(@kya String str, int i) {
        Trace.endAsyncSection(str, i);
    }

    public static void setCounter(@kya String str, int i) {
        Trace.setCounter(str, i);
    }
}
