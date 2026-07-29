package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class yu {
    public static final d6e a = tvd.initMainThreadScheduler(new a());

    public static class a implements Callable<d6e> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public d6e call() throws Exception {
            return b.a;
        }
    }

    public static final class b {
        public static final d6e a = new f27(new Handler(Looper.getMainLooper()), false);

        private b() {
        }
    }

    private yu() {
        throw new AssertionError("No instances.");
    }

    public static d6e from(Looper looper) {
        return from(looper, false);
    }

    public static d6e mainThread() {
        return tvd.onMainThreadScheduler(a);
    }

    @nrf({"NewApi"})
    public static d6e from(Looper looper, boolean z) {
        if (looper != null) {
            return new f27(new Handler(looper), z);
        }
        throw new NullPointerException("looper == null");
    }
}
