package defpackage;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
@e9g
public final class xsf implements Executor {
    public final Thread.UncaughtExceptionHandler a;
    public final Queue<Runnable> b = new ConcurrentLinkedQueue();
    public final AtomicReference<Thread> c = new AtomicReference<>();

    public class a implements Runnable {
        public final /* synthetic */ c a;
        public final /* synthetic */ Runnable b;

        public a(c cVar, Runnable runnable) {
            this.a = cVar;
            this.b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            xsf.this.execute(this.a);
        }

        public String toString() {
            return this.b.toString() + "(scheduled in SynchronizationContext)";
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ c a;
        public final /* synthetic */ Runnable b;
        public final /* synthetic */ long c;

        public b(c cVar, Runnable runnable, long j) {
            this.a = cVar;
            this.b = runnable;
            this.c = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            xsf.this.execute(this.a);
        }

        public String toString() {
            return this.b.toString() + "(scheduled in SynchronizationContext with delay of " + this.c + wja.d;
        }
    }

    public static class c implements Runnable {
        public final Runnable a;
        public boolean b;
        public boolean c;

        public c(Runnable runnable) {
            this.a = (Runnable) bqc.checkNotNull(runnable, "task");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.b) {
                return;
            }
            this.c = true;
            this.a.run();
        }
    }

    public static final class d {
        public final c a;
        public final ScheduledFuture<?> b;

        public /* synthetic */ d(c cVar, ScheduledFuture scheduledFuture, a aVar) {
            this(cVar, scheduledFuture);
        }

        public void cancel() {
            this.a.b = true;
            this.b.cancel(false);
        }

        public boolean isPending() {
            c cVar = this.a;
            return (cVar.c || cVar.b) ? false : true;
        }

        private d(c cVar, ScheduledFuture<?> scheduledFuture) {
            this.a = (c) bqc.checkNotNull(cVar, "runnable");
            this.b = (ScheduledFuture) bqc.checkNotNull(scheduledFuture, "future");
        }
    }

    public xsf(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.a = (Thread.UncaughtExceptionHandler) bqc.checkNotNull(uncaughtExceptionHandler, "uncaughtExceptionHandler");
    }

    public final void drain() {
        while (fra.a(this.c, null, Thread.currentThread())) {
            while (true) {
                try {
                    Runnable runnablePoll = this.b.poll();
                    if (runnablePoll == null) {
                        break;
                    }
                    try {
                        runnablePoll.run();
                    } catch (Throwable th) {
                        this.a.uncaughtException(Thread.currentThread(), th);
                    }
                } catch (Throwable th2) {
                    this.c.set(null);
                    throw th2;
                }
            }
            this.c.set(null);
            if (this.b.isEmpty()) {
                return;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        executeLater(runnable);
        drain();
    }

    public final void executeLater(Runnable runnable) {
        this.b.add((Runnable) bqc.checkNotNull(runnable, "runnable is null"));
    }

    public final d schedule(Runnable runnable, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        c cVar = new c(runnable);
        return new d(cVar, scheduledExecutorService.schedule(new a(cVar, runnable), j, timeUnit), null);
    }

    public final d scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        c cVar = new c(runnable);
        return new d(cVar, scheduledExecutorService.scheduleWithFixedDelay(new b(cVar, runnable, j2), j, j2, timeUnit), null);
    }

    public void throwIfNotInThisSynchronizationContext() {
        bqc.checkState(Thread.currentThread() == this.c.get(), "Not called from the SynchronizationContext");
    }
}
