package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public final class wef {
    public static final String a = "StartupLogger";
    public static final boolean b = false;

    private wef() {
    }

    public static void e(@kya String str, @l1b Throwable th) {
        Log.e(a, str, th);
    }

    public static void i(@kya String str) {
        Log.i(a, str);
    }

    public static void w(@kya String str) {
        Log.w(a, str);
    }
}
