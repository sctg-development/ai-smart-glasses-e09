package defpackage;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class xxh {
    public static final String f = u59.tagWithPrefix("WorkTimer");
    public final ThreadFactory a;
    public final ScheduledExecutorService b;
    public final Map<String, c> c;
    public final Map<String, b> d;
    public final Object e;

    public class a implements ThreadFactory {
        public int a = 0;

        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@kya Runnable r) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(r);
            threadNewThread.setName("WorkManager-WorkTimer-thread-" + this.a);
            this.a = this.a + 1;
            return threadNewThread;
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public interface b {
        void onTimeLimitExceeded(@kya String workSpecId);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public static class c implements Runnable {
        public static final String c = "WrkTimerRunnable";
        public final xxh a;
        public final String b;

        public c(@kya xxh workTimer, @kya String workSpecId) {
            this.a = workTimer;
            this.b = workSpecId;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.e) {
                try {
                    if (this.a.c.remove(this.b) != null) {
                        b bVarRemove = this.a.d.remove(this.b);
                        if (bVarRemove != null) {
                            bVarRemove.onTimeLimitExceeded(this.b);
                        }
                    } else {
                        u59.get().debug(c, String.format("Timer with %s is already marked as complete.", this.b), new Throwable[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public xxh() {
        a aVar = new a();
        this.a = aVar;
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new Object();
        this.b = Executors.newSingleThreadScheduledExecutor(aVar);
    }

    @kya
    @mkh
    public ScheduledExecutorService getExecutorService() {
        return this.b;
    }

    @kya
    @mkh
    public synchronized Map<String, b> getListeners() {
        return this.d;
    }

    @kya
    @mkh
    public synchronized Map<String, c> getTimerMap() {
        return this.c;
    }

    public void onDestroy() {
        if (this.b.isShutdown()) {
            return;
        }
        this.b.shutdownNow();
    }

    public void startTimer(@kya final String workSpecId, long processingTimeMillis, @kya b listener) {
        synchronized (this.e) {
            u59.get().debug(f, String.format("Starting timer for %s", workSpecId), new Throwable[0]);
            stopTimer(workSpecId);
            c cVar = new c(this, workSpecId);
            this.c.put(workSpecId, cVar);
            this.d.put(workSpecId, listener);
            this.b.schedule(cVar, processingTimeMillis, TimeUnit.MILLISECONDS);
        }
    }

    public void stopTimer(@kya final String workSpecId) {
        synchronized (this.e) {
            try {
                if (this.c.remove(workSpecId) != null) {
                    u59.get().debug(f, String.format("Stopping timer for %s", workSpecId), new Throwable[0]);
                    this.d.remove(workSpecId);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
