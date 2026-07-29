package defpackage;

import android.os.SystemClock;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class bld {
    public static final int l = 1000;
    public static final int m = 60000;
    public static final int n = 3600000;
    public static final int o = 2000;
    public final double a;
    public final double b;
    public final long c;
    public final long d;
    public final int e;
    public final BlockingQueue<Runnable> f;
    public final ThreadPoolExecutor g;
    public final jqg<t33> h;
    public final plb i;
    public int j;
    public long k;

    public final class b implements Runnable {
        public final k43 a;
        public final TaskCompletionSource<k43> b;

        @Override // java.lang.Runnable
        public void run() {
            bld.this.sendReport(this.a, this.b);
            bld.this.i.resetDroppedOnDemandExceptions();
            double dCalcDelay = bld.this.calcDelay();
            w59.getLogger().d("Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dCalcDelay / 1000.0d)) + " s for report: " + this.a.getSessionId());
            bld.sleep(dCalcDelay);
        }

        private b(k43 k43Var, TaskCompletionSource<k43> taskCompletionSource) {
            this.a = k43Var;
            this.b = taskCompletionSource;
        }
    }

    public bld(jqg<t33> jqgVar, zne zneVar, plb plbVar) {
        this(zneVar.f, zneVar.g, ((long) zneVar.h) * 1000, jqgVar, plbVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double calcDelay() {
        return Math.min(3600000.0d, (60000.0d / this.a) * Math.pow(this.b, calcStep()));
    }

    private int calcStep() {
        if (this.k == 0) {
            this.k = now();
        }
        int iNow = (int) ((now() - this.k) / this.c);
        int iMin = isQueueFull() ? Math.min(100, this.j + iNow) : Math.max(0, this.j - iNow);
        if (this.j != iMin) {
            this.j = iMin;
            this.k = now();
        }
        return iMin;
    }

    private boolean isQueueAvailable() {
        return this.f.size() < this.e;
    }

    private boolean isQueueFull() {
        return this.f.size() == this.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$flushScheduledReportsIfAble$0(CountDownLatch countDownLatch) {
        try {
            je6.sendBlocking(this.h, guc.HIGHEST);
        } catch (Exception unused) {
        }
        countDownLatch.countDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendReport$1(TaskCompletionSource taskCompletionSource, boolean z, k43 k43Var, Exception exc) {
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (z) {
            flushScheduledReportsIfAble();
        }
        taskCompletionSource.trySetResult(k43Var);
    }

    private long now() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendReport(final k43 k43Var, final TaskCompletionSource<k43> taskCompletionSource) {
        w59.getLogger().d("Sending report through Google DataTransport: " + k43Var.getSessionId());
        final boolean z = SystemClock.elapsedRealtime() - this.d < 2000;
        this.h.schedule(jx4.ofUrgent(k43Var.getReport()), new arg() { // from class: ald
            @Override // defpackage.arg
            public final void onSchedule(Exception exc) {
                this.a.lambda$sendReport$1(taskCompletionSource, z, k43Var, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sleep(double d) {
        try {
            Thread.sleep((long) d);
        } catch (InterruptedException unused) {
        }
    }

    @nrf({"DiscouragedApi", "ThreadPoolCreation"})
    public void flushScheduledReportsIfAble() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new Thread(new Runnable() { // from class: zkd
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$flushScheduledReportsIfAble$0(countDownLatch);
            }
        }).start();
        i9h.awaitUninterruptibly(countDownLatch, 2L, TimeUnit.SECONDS);
    }

    public TaskCompletionSource<k43> g(k43 k43Var, boolean z) {
        synchronized (this.f) {
            try {
                TaskCompletionSource<k43> taskCompletionSource = new TaskCompletionSource<>();
                if (!z) {
                    sendReport(k43Var, taskCompletionSource);
                    return taskCompletionSource;
                }
                this.i.incrementRecordedOnDemandExceptions();
                if (!isQueueAvailable()) {
                    calcStep();
                    w59.getLogger().d("Dropping report due to queue being full: " + k43Var.getSessionId());
                    this.i.incrementDroppedOnDemandExceptions();
                    taskCompletionSource.trySetResult(k43Var);
                    return taskCompletionSource;
                }
                w59.getLogger().d("Enqueueing report: " + k43Var.getSessionId());
                w59.getLogger().d("Queue size: " + this.f.size());
                this.g.execute(new b(k43Var, taskCompletionSource));
                w59.getLogger().d("Closing task for report: " + k43Var.getSessionId());
                taskCompletionSource.trySetResult(k43Var);
                return taskCompletionSource;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @nrf({"ThreadPoolCreation"})
    public bld(double d, double d2, long j, jqg<t33> jqgVar, plb plbVar) {
        this.a = d;
        this.b = d2;
        this.c = j;
        this.h = jqgVar;
        this.i = plbVar;
        this.d = SystemClock.elapsedRealtime();
        int i = (int) d;
        this.e = i;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i);
        this.f = arrayBlockingQueue;
        this.g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.j = 0;
        this.k = 0L;
    }
}
