package defpackage;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class b30 {
    public static final int a = 4;
    public static final int b = 8;
    public static final long c = 60;
    public static final TimeUnit d;
    public static final BlockingQueue<Runnable> e;
    public static final ThreadPoolExecutor f;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        d = timeUnit;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(100);
        e = linkedBlockingQueue;
        f = new ThreadPoolExecutor(4, 8, 60L, timeUnit, linkedBlockingQueue, new ThreadPoolExecutor.AbortPolicy());
    }

    public static ExecutorService getExecutor() {
        return f;
    }

    public static void shutdown() {
        ThreadPoolExecutor threadPoolExecutor = f;
        threadPoolExecutor.shutdown();
        try {
            if (threadPoolExecutor.awaitTermination(5L, TimeUnit.SECONDS)) {
                return;
            }
            threadPoolExecutor.shutdownNow();
        } catch (InterruptedException unused) {
            f.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
