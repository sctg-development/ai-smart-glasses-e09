package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nDefaultExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultExecutor.kt\nkotlinx/coroutines/DefaultExecutor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"})
public final class kp3 extends yx4 implements Runnable {

    @dza
    public static final kp3 F;

    @dza
    public static final String H = "kotlinx.coroutines.DefaultExecutor";
    public static final long L = 1000;
    public static final long M;
    public static final int N = 0;
    public static final int Q = 1;
    public static final int X = 2;
    public static final int Y = 3;
    public static final int Z = 4;

    @k1b
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    static {
        Long l;
        kp3 kp3Var = new kp3();
        F = kp3Var;
        xx4.incrementUseCount$default(kp3Var, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        M = timeUnit.toNanos(l.longValue());
    }

    private kp3() {
    }

    private final synchronized void acknowledgeShutdownIfNeeded() {
        if (isShutdownRequested()) {
            debugStatus = 3;
            f();
            t08.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    private final synchronized Thread createThreadSync() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, H);
            _thread = thread;
            thread.setContextClassLoader(F.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private static /* synthetic */ void get_thread$annotations() {
    }

    private final boolean isShutDown() {
        return debugStatus == 4;
    }

    private final boolean isShutdownRequested() {
        int i = debugStatus;
        return i == 2 || i == 3;
    }

    private final synchronized boolean notifyStartup() {
        if (isShutdownRequested()) {
            return false;
        }
        debugStatus = 1;
        t08.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    private final void shutdownError() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // defpackage.zx4
    @dza
    public Thread c() {
        Thread thread = _thread;
        return thread == null ? createThreadSync() : thread;
    }

    @Override // defpackage.zx4
    public void d(long j, @dza yx4.c cVar) {
        shutdownError();
    }

    @Override // defpackage.yx4
    public void enqueue(@dza Runnable runnable) {
        if (isShutDown()) {
            shutdownError();
        }
        super.enqueue(runnable);
    }

    public final synchronized void ensureStarted$kotlinx_coroutines_core() {
        debugStatus = 0;
        createThreadSync();
        while (debugStatus == 0) {
            t08.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            wait();
        }
    }

    @Override // defpackage.yx4, defpackage.pw3
    @dza
    public b94 invokeOnTimeout(long j, @dza Runnable runnable, @dza y03 y03Var) {
        return g(j, runnable);
    }

    public final boolean isThreadPresent$kotlinx_coroutines_core() {
        return _thread != null;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zB;
        r8g.a.setEventLoop$kotlinx_coroutines_core(this);
        l5 l5Var = m5.a;
        if (l5Var != null) {
            l5Var.registerTimeLoopThread();
        }
        try {
            if (!notifyStartup()) {
                if (zB) {
                    return;
                } else {
                    return;
                }
            }
            long j = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jProcessNextEvent = processNextEvent();
                if (jProcessNextEvent == Long.MAX_VALUE) {
                    l5 l5Var2 = m5.a;
                    long jNanoTime = l5Var2 != null ? l5Var2.nanoTime() : System.nanoTime();
                    if (j == Long.MAX_VALUE) {
                        j = M + jNanoTime;
                    }
                    long j2 = j - jNanoTime;
                    if (j2 <= 0) {
                        if (zB) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jProcessNextEvent = y6d.coerceAtMost(jProcessNextEvent, j2);
                } else {
                    j = Long.MAX_VALUE;
                }
                if (jProcessNextEvent > 0) {
                    if (isShutdownRequested()) {
                        if (zB) {
                            return;
                        } else {
                            return;
                        }
                    }
                    l5 l5Var3 = m5.a;
                    if (l5Var3 != null) {
                        l5Var3.parkNanos(this, jProcessNextEvent);
                    } else {
                        LockSupport.parkNanos(this, jProcessNextEvent);
                    }
                }
            }
        } finally {
            _thread = null;
            acknowledgeShutdownIfNeeded();
            l5 l5Var4 = m5.a;
            if (l5Var4 != null) {
                l5Var4.unregisterTimeLoopThread();
            }
            if (!b()) {
                c();
            }
        }
    }

    @Override // defpackage.yx4, defpackage.xx4
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    public final synchronized void shutdownForTests(long j) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() + j;
            if (!isShutdownRequested()) {
                debugStatus = 2;
            }
            while (debugStatus != 3 && _thread != null) {
                Thread thread = _thread;
                if (thread != null) {
                    l5 l5Var = m5.a;
                    if (l5Var != null) {
                        l5Var.unpark(thread);
                    } else {
                        LockSupport.unpark(thread);
                    }
                }
                if (jCurrentTimeMillis - System.currentTimeMillis() <= 0) {
                    break;
                }
                t08.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                wait(j);
            }
            debugStatus = 0;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.g13
    @dza
    public String toString() {
        return "DefaultExecutor";
    }
}
