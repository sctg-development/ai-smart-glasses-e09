package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class zu {
    public static final e6e a = svd.initMainThreadScheduler(new Callable() { // from class: xu
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return zu.a.a;
        }
    });

    public static final class a {
        public static final e6e a = zu.internalFrom(Looper.getMainLooper(), true);

        private a() {
        }
    }

    private zu() {
        throw new AssertionError("No instances.");
    }

    public static e6e from(Looper looper) {
        return from(looper, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @nrf({"NewApi"})
    public static e6e internalFrom(Looper looper, boolean async) {
        return new g27(new Handler(looper), async);
    }

    public static e6e mainThread() {
        return svd.onMainThreadScheduler(a);
    }

    public static e6e from(Looper looper, boolean async) {
        if (looper != null) {
            return internalFrom(looper, async);
        }
        throw new NullPointerException("looper == null");
    }
}
