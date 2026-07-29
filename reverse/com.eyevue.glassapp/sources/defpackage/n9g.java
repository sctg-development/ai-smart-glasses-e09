package defpackage;

import android.os.Looper;

/* JADX INFO: loaded from: classes5.dex */
public final class n9g {
    public static boolean isMainThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }
}
