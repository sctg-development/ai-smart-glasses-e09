package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class unf {
    public static final boolean a;

    static {
        a = Build.VERSION.SDK_INT >= 34;
    }

    public static final boolean isStylusHandwritingSupported() {
        return a;
    }
}
