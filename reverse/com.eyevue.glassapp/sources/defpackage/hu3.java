package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class hu3 extends qyf {
    public final Object a = new Object();
    public final ExecutorService b = Executors.newFixedThreadPool(4, new a());

    @l1b
    public volatile Handler c;

    public class a implements ThreadFactory {
        public static final String c = "arch_disk_io_";
        public final AtomicInteger a = new AtomicInteger(0);

        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(c + this.a.getAndIncrement());
            return thread;
        }
    }

    @smd(28)
    public static class b {
        private b() {
        }

        @kya
        public static Handler createAsync(@kya Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    @kya
    private static Handler createAsync(@kya Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return b.createAsync(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }

    @Override // defpackage.qyf
    public void executeOnDiskIO(@kya Runnable runnable) {
        this.b.execute(runnable);
    }

    @Override // defpackage.qyf
    public boolean isMainThread() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @Override // defpackage.qyf
    public void postToMainThread(@kya Runnable runnable) {
        if (this.c == null) {
            synchronized (this.a) {
                try {
                    if (this.c == null) {
                        this.c = createAsync(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.c.post(runnable);
    }
}
