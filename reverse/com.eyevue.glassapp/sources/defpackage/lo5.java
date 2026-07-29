package defpackage;

import android.os.Trace;

/* JADX INFO: loaded from: classes5.dex */
public final class lo5 {
    private lo5() {
    }

    public static void popTrace() {
        Trace.endSection();
    }

    public static void pushTrace(String str) {
        Trace.beginSection(str);
    }
}
