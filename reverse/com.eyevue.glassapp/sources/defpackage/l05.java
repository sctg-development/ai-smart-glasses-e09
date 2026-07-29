package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public final class l05 extends k05 implements pw3 {

    @dza
    public final Executor d;

    public l05(@dza Executor executor) {
        this.d = executor;
        if (getExecutor() instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) getExecutor()).setRemoveOnCancelPolicy(true);
        }
    }

    private final void cancelJobOnRejection(y03 y03Var, RejectedExecutionException rejectedExecutionException) {
        x68.cancel(y03Var, pz4.CancellationException("The task was rejected", rejectedExecutionException));
    }

    private final ScheduledFuture<?> scheduleBlock(ScheduledExecutorService scheduledExecutorService, Runnable runnable, y03 y03Var, long j) {
        try {
            return scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            cancelJobOnRejection(y03Var, e);
            return null;
        }
    }

    @Override // defpackage.k05, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executor = getExecutor();
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // defpackage.pw3
    @qz3(level = uz3.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    @k1b
    public Object delay(long j, @dza uy2<? super u1h> uy2Var) {
        return pw3.a.delay(this, j, uy2Var);
    }

    @Override // defpackage.g13
    /* JADX INFO: renamed from: dispatch */
    public void mo4859dispatch(@dza y03 y03Var, @dza Runnable runnable) {
        Runnable runnableWrapTask;
        try {
            Executor executor = getExecutor();
            l5 l5Var = m5.a;
            if (l5Var == null || (runnableWrapTask = l5Var.wrapTask(runnable)) == null) {
                runnableWrapTask = runnable;
            }
            executor.execute(runnableWrapTask);
        } catch (RejectedExecutionException e) {
            l5 l5Var2 = m5.a;
            if (l5Var2 != null) {
                l5Var2.unTrackTask();
            }
            cancelJobOnRejection(y03Var, e);
            g84.getIO().mo4859dispatch(y03Var, runnable);
        }
    }

    public boolean equals(@k1b Object obj) {
        return (obj instanceof l05) && ((l05) obj).getExecutor() == getExecutor();
    }

    @Override // defpackage.k05
    @dza
    public Executor getExecutor() {
        return this.d;
    }

    public int hashCode() {
        return System.identityHashCode(getExecutor());
    }

    @Override // defpackage.pw3
    @dza
    public b94 invokeOnTimeout(long j, @dza Runnable runnable, @dza y03 y03Var) {
        Executor executor = getExecutor();
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        ScheduledFuture<?> scheduledFutureScheduleBlock = scheduledExecutorService != null ? scheduleBlock(scheduledExecutorService, runnable, y03Var, j) : null;
        return scheduledFutureScheduleBlock != null ? new a94(scheduledFutureScheduleBlock) : kp3.F.invokeOnTimeout(j, runnable, y03Var);
    }

    @Override // defpackage.pw3
    /* JADX INFO: renamed from: scheduleResumeAfterDelay */
    public void mo4860scheduleResumeAfterDelay(long j, @dza ko1<? super u1h> ko1Var) {
        Executor executor = getExecutor();
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        ScheduledFuture<?> scheduledFutureScheduleBlock = scheduledExecutorService != null ? scheduleBlock(scheduledExecutorService, new xpd(this, ko1Var), ko1Var.getContext(), j) : null;
        if (scheduledFutureScheduleBlock != null) {
            oo1.invokeOnCancellation(ko1Var, new yn1(scheduledFutureScheduleBlock));
        } else {
            kp3.F.mo4860scheduleResumeAfterDelay(j, ko1Var);
        }
    }

    @Override // defpackage.g13
    @dza
    public String toString() {
        return getExecutor().toString();
    }
}
