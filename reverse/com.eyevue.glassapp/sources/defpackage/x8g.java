package defpackage;

import android.util.Log;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class x8g {
    public static final String a = "ThreadPollFactory";
    public static final int b = 2;

    public class a extends ThreadPoolExecutor {
        public a(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue) {
            super(i, i2, j, timeUnit, blockingQueue);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void afterExecute(Runnable runnable, Throwable th) {
            super.afterExecute(runnable, th);
            if (th == null && (runnable instanceof Future)) {
                try {
                    ((Future) runnable).get();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                } catch (CancellationException e) {
                    th = e;
                } catch (ExecutionException e2) {
                    th = e2.getCause();
                }
            }
            if (th != null) {
                Log.e(x8g.a, "afterExecute:" + th);
            }
        }
    }

    public static final class b {
        public static final x8g a = new x8g();

        private b() {
        }
    }

    public static x8g getInstance() {
        return b.a;
    }

    public ExecutorService buildAppStoreExecutor() {
        return Executors.newCachedThreadPool();
    }

    public ExecutorService buildDownloadExecutor() {
        a aVar = new a(2, 2, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        aVar.allowCoreThreadTimeOut(true);
        return aVar;
    }

    public int getMaxDownloadNumber() {
        return 2;
    }
}
