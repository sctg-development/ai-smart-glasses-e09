package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes6.dex */
public class m9g {
    public static volatile Thread a;
    public static volatile Handler b;
    public static volatile ExecutorService c;

    public static void ensureMainThread() {
        if (!isMainThread()) {
            throw new RuntimeException("Must be called on the UI thread");
        }
    }

    private static synchronized ExecutorService getThreadExecutor() {
        try {
            if (c == null) {
                c = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static Handler getUiThreadHandler() {
        if (b == null) {
            b = new Handler(Looper.getMainLooper());
        }
        return b;
    }

    public static boolean isMainThread() {
        if (a == null) {
            a = Looper.getMainLooper().getThread();
        }
        return Thread.currentThread() == a;
    }

    public static Future<?> postOnBackgroundThread(@kya Runnable runnable) {
        return getThreadExecutor().submit(runnable);
    }

    public static void postOnMainThread(@kya Runnable runnable) {
        getUiThreadHandler().post(runnable);
    }

    public static void postOnMainThreadDelayed(Runnable runnable, long j) {
        getUiThreadHandler().postDelayed(runnable, j);
    }

    public static Future<?> postOnBackgroundThread(@kya Callable<?> callable) {
        return getThreadExecutor().submit(callable);
    }
}
