package defpackage;

import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class wv {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isMainThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }
}
