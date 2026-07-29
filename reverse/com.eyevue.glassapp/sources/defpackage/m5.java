package defpackage;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes7.dex */
public final class m5 {

    @k1b
    public static l5 a;

    @bq7
    private static final long currentTimeMillis() {
        l5 l5Var = a;
        return l5Var != null ? l5Var.currentTimeMillis() : System.currentTimeMillis();
    }

    public static final void mockTimeSource(@k1b l5 l5Var) {
        a = l5Var;
    }

    @bq7
    private static final long nanoTime() {
        l5 l5Var = a;
        return l5Var != null ? l5Var.nanoTime() : System.nanoTime();
    }

    @bq7
    private static final void parkNanos(Object obj, long j) {
        l5 l5Var = a;
        if (l5Var != null) {
            l5Var.parkNanos(obj, j);
        } else {
            LockSupport.parkNanos(obj, j);
        }
    }

    @bq7
    private static final void registerTimeLoopThread() {
        l5 l5Var = a;
        if (l5Var != null) {
            l5Var.registerTimeLoopThread();
        }
    }

    @bq7
    private static final void trackTask() {
        l5 l5Var = a;
        if (l5Var != null) {
            l5Var.trackTask();
        }
    }

    @bq7
    private static final void unTrackTask() {
        l5 l5Var = a;
        if (l5Var != null) {
            l5Var.unTrackTask();
        }
    }

    @bq7
    private static final void unpark(Thread thread) {
        l5 l5Var = a;
        if (l5Var != null) {
            l5Var.unpark(thread);
        } else {
            LockSupport.unpark(thread);
        }
    }

    @bq7
    private static final void unregisterTimeLoopThread() {
        l5 l5Var = a;
        if (l5Var != null) {
            l5Var.unregisterTimeLoopThread();
        }
    }

    @bq7
    private static final Runnable wrapTask(Runnable runnable) {
        Runnable runnableWrapTask;
        l5 l5Var = a;
        return (l5Var == null || (runnableWrapTask = l5Var.wrapTask(runnable)) == null) ? runnable : runnableWrapTask;
    }
}
