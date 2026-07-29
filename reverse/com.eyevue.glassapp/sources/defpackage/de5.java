package defpackage;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes7.dex */
public class de5 extends yff {
    public final yff a;
    public final TimeUnit b;
    public final long c;
    public final boolean d;
    public volatile ThreadGroup e;

    public static class b {
        public boolean a;
        public long b;
        public TimeUnit c;

        public de5 build(yff yffVar) {
            if (yffVar != null) {
                return new de5(this, yffVar);
            }
            throw new NullPointerException("statement cannot be null");
        }

        public b withLookingForStuckThread(boolean z) {
            this.a = z;
            return this;
        }

        public b withTimeout(long j, TimeUnit timeUnit) {
            if (j < 0) {
                throw new IllegalArgumentException("timeout must be non-negative");
            }
            if (timeUnit == null) {
                throw new NullPointerException("TimeUnit cannot be null");
            }
            this.b = j;
            this.c = timeUnit;
            return this;
        }

        private b() {
            this.a = false;
            this.b = 0L;
            this.c = TimeUnit.SECONDS;
        }
    }

    public class c implements Callable<Throwable> {
        public final CountDownLatch a;

        private c() {
            this.a = new CountDownLatch(1);
        }

        public void awaitStarted() throws InterruptedException {
            this.a.await();
        }

        @Override // java.util.concurrent.Callable
        public Throwable call() throws Exception {
            try {
                this.a.countDown();
                de5.this.a.evaluate();
                return null;
            } catch (Exception e) {
                throw e;
            } catch (Throwable th) {
                return th;
            }
        }
    }

    public static b builder() {
        return new b();
    }

    private Thread[] copyThreads(Thread[] threadArr, int i) {
        int iMin = Math.min(i, threadArr.length);
        Thread[] threadArr2 = new Thread[iMin];
        for (int i2 = 0; i2 < iMin; i2++) {
            threadArr2[i2] = threadArr[i2];
        }
        return threadArr2;
    }

    private long cpuTime(Thread thread) {
        ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();
        if (!threadMXBean.isThreadCpuTimeSupported()) {
            return 0L;
        }
        try {
            return threadMXBean.getThreadCpuTime(thread.getId());
        } catch (UnsupportedOperationException unused) {
            return 0L;
        }
    }

    private Exception createTimeoutException(Thread thread) {
        StackTraceElement[] stackTrace = thread.getStackTrace();
        Thread stuckThread = this.d ? getStuckThread(thread) : null;
        p0g p0gVar = new p0g(this.c, this.b);
        if (stackTrace != null) {
            p0gVar.setStackTrace(stackTrace);
            thread.interrupt();
        }
        if (stuckThread == null) {
            return p0gVar;
        }
        Exception exc = new Exception("Appears to be stuck in thread " + stuckThread.getName());
        exc.setStackTrace(getStackTrace(stuckThread));
        return new lna(Arrays.asList(p0gVar, exc));
    }

    private Throwable getResult(FutureTask<Throwable> futureTask, Thread thread) {
        try {
            long j = this.c;
            return j > 0 ? futureTask.get(j, this.b) : futureTask.get();
        } catch (InterruptedException e) {
            return e;
        } catch (ExecutionException e2) {
            return e2.getCause();
        } catch (TimeoutException unused) {
            return createTimeoutException(thread);
        }
    }

    private StackTraceElement[] getStackTrace(Thread thread) {
        try {
            return thread.getStackTrace();
        } catch (SecurityException unused) {
            return new StackTraceElement[0];
        }
    }

    private Thread getStuckThread(Thread thread) {
        Thread[] threadArray;
        if (this.e == null || (threadArray = getThreadArray(this.e)) == null) {
            return null;
        }
        long j = 0;
        Thread thread2 = null;
        for (Thread thread3 : threadArray) {
            if (thread3.getState() == Thread.State.RUNNABLE) {
                long jCpuTime = cpuTime(thread3);
                if (thread2 == null || jCpuTime > j) {
                    thread2 = thread3;
                    j = jCpuTime;
                }
            }
        }
        if (thread2 == thread) {
            return null;
        }
        return thread2;
    }

    private Thread[] getThreadArray(ThreadGroup threadGroup) {
        int iMax = Math.max(threadGroup.activeCount() * 2, 100);
        int i = 0;
        do {
            Thread[] threadArr = new Thread[iMax];
            int iEnumerate = threadGroup.enumerate(threadArr);
            if (iEnumerate < iMax) {
                return copyThreads(threadArr, iEnumerate);
            }
            iMax += 100;
            i++;
        } while (i < 5);
        return null;
    }

    @Override // defpackage.yff
    public void evaluate() throws Throwable {
        c cVar = new c();
        FutureTask<Throwable> futureTask = new FutureTask<>(cVar);
        this.e = new ThreadGroup("FailOnTimeoutGroup");
        Thread thread = new Thread(this.e, futureTask, "Time-limited test");
        thread.setDaemon(true);
        thread.start();
        cVar.awaitStarted();
        Throwable result = getResult(futureTask, thread);
        if (result != null) {
            throw result;
        }
    }

    @Deprecated
    public de5(yff yffVar, long j) {
        this(builder().withTimeout(j, TimeUnit.MILLISECONDS), yffVar);
    }

    private de5(b bVar, yff yffVar) {
        this.e = null;
        this.a = yffVar;
        this.c = bVar.b;
        this.b = bVar.c;
        this.d = bVar.a;
    }
}
