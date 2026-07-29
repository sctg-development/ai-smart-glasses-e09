package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class gm0 {

    @l1b
    public static Executor a;

    private gm0() {
    }

    public static synchronized Executor get() {
        try {
            if (a == null) {
                a = x8h.newSingleThreadExecutor("ExoPlayer:BackgroundExecutor");
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static synchronized void set(Executor executor) {
        a = executor;
    }
}
