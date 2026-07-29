package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class m05 extends d6e {
    public static final d6e e = v6e.single();
    public final boolean c;

    @hya
    public final Executor d;

    public final class a implements Runnable {
        public final b a;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = this.a;
            bVar.b.replace(m05.this.scheduleDirect(bVar));
        }
    }

    public static final class b extends AtomicReference<Runnable> implements Runnable, p84, m6e {
        private static final long serialVersionUID = -4101336210206799084L;
        public final dhe a;
        public final dhe b;

        public b(Runnable runnable) {
            super(runnable);
            this.a = new dhe();
            this.b = new dhe();
        }

        @Override // defpackage.p84
        public void dispose() {
            if (getAndSet(null) != null) {
                this.a.dispose();
                this.b.dispose();
            }
        }

        @Override // defpackage.m6e
        public Runnable getWrappedRunnable() {
            Runnable runnable = get();
            return runnable != null ? runnable : ho6.b;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return get() == null;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = get();
            if (runnable != null) {
                try {
                    runnable.run();
                    lazySet(null);
                    this.a.lazySet(d94.DISPOSED);
                    dhe dheVar = this.b;
                } finally {
                    lazySet(null);
                    this.a.lazySet(d94.DISPOSED);
                    this.b.lazySet(d94.DISPOSED);
                }
            }
        }
    }

    public m05(@hya Executor executor, boolean z) {
        this.d = executor;
        this.c = z;
    }

    @Override // defpackage.d6e
    @hya
    public d6e.c createWorker() {
        return new c(this.d, this.c);
    }

    @Override // defpackage.d6e
    @hya
    public p84 scheduleDirect(@hya Runnable runnable) {
        Runnable runnableOnSchedule = exd.onSchedule(runnable);
        try {
            if (this.d instanceof ExecutorService) {
                x5e x5eVar = new x5e(runnableOnSchedule);
                x5eVar.setFuture(((ExecutorService) this.d).submit(x5eVar));
                return x5eVar;
            }
            if (this.c) {
                c.b bVar = new c.b(runnableOnSchedule, null);
                this.d.execute(bVar);
                return bVar;
            }
            c.a aVar = new c.a(runnableOnSchedule);
            this.d.execute(aVar);
            return aVar;
        } catch (RejectedExecutionException e2) {
            exd.onError(e2);
            return vr4.INSTANCE;
        }
    }

    @Override // defpackage.d6e
    @hya
    public p84 schedulePeriodicallyDirect(@hya Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        if (!(this.d instanceof ScheduledExecutorService)) {
            return super.schedulePeriodicallyDirect(runnable, j, j2, timeUnit);
        }
        try {
            v5e v5eVar = new v5e(exd.onSchedule(runnable));
            v5eVar.setFuture(((ScheduledExecutorService) this.d).scheduleAtFixedRate(v5eVar, j, j2, timeUnit));
            return v5eVar;
        } catch (RejectedExecutionException e2) {
            exd.onError(e2);
            return vr4.INSTANCE;
        }
    }

    @Override // defpackage.d6e
    @hya
    public p84 scheduleDirect(@hya Runnable runnable, long j, TimeUnit timeUnit) {
        Runnable runnableOnSchedule = exd.onSchedule(runnable);
        if (this.d instanceof ScheduledExecutorService) {
            try {
                x5e x5eVar = new x5e(runnableOnSchedule);
                x5eVar.setFuture(((ScheduledExecutorService) this.d).schedule(x5eVar, j, timeUnit));
                return x5eVar;
            } catch (RejectedExecutionException e2) {
                exd.onError(e2);
                return vr4.INSTANCE;
            }
        }
        b bVar = new b(runnableOnSchedule);
        bVar.a.replace(e.scheduleDirect(new a(bVar), j, timeUnit));
        return bVar;
    }

    public static final class c extends d6e.c implements Runnable {
        public final boolean a;
        public final Executor b;
        public volatile boolean d;
        public final AtomicInteger e = new AtomicInteger();
        public final xm2 f = new xm2();
        public final cla<Runnable> c = new cla<>();

        public static final class a extends AtomicBoolean implements Runnable, p84 {
            private static final long serialVersionUID = -2421395018820541164L;
            public final Runnable a;

            public a(Runnable runnable) {
                this.a = runnable;
            }

            @Override // defpackage.p84
            public void dispose() {
                lazySet(true);
            }

            @Override // defpackage.p84
            public boolean isDisposed() {
                return get();
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get()) {
                    return;
                }
                try {
                    this.a.run();
                } finally {
                    lazySet(true);
                }
            }
        }

        public static final class b extends AtomicInteger implements Runnable, p84 {
            public static final int C = 4;
            public static final int d = 0;
            public static final int e = 1;
            public static final int f = 2;
            public static final int m = 3;
            private static final long serialVersionUID = -3603436687413320876L;
            public final Runnable a;
            public final w84 b;
            public volatile Thread c;

            public b(Runnable runnable, w84 w84Var) {
                this.a = runnable;
                this.b = w84Var;
            }

            public void a() {
                w84 w84Var = this.b;
                if (w84Var != null) {
                    w84Var.delete(this);
                }
            }

            @Override // defpackage.p84
            public void dispose() {
                while (true) {
                    int i = get();
                    if (i >= 2) {
                        return;
                    }
                    if (i == 0) {
                        if (compareAndSet(0, 4)) {
                            a();
                            return;
                        }
                    } else if (compareAndSet(1, 3)) {
                        Thread thread = this.c;
                        if (thread != null) {
                            thread.interrupt();
                            this.c = null;
                        }
                        set(4);
                        a();
                        return;
                    }
                }
            }

            @Override // defpackage.p84
            public boolean isDisposed() {
                return get() >= 2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get() == 0) {
                    this.c = Thread.currentThread();
                    if (!compareAndSet(0, 1)) {
                        this.c = null;
                        return;
                    }
                    try {
                        this.a.run();
                        this.c = null;
                        if (compareAndSet(1, 2)) {
                        }
                    } finally {
                        this.c = null;
                        if (compareAndSet(1, 2)) {
                            a();
                        } else {
                            while (get() == 3) {
                                Thread.yield();
                            }
                            Thread.interrupted();
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: m05$c$c, reason: collision with other inner class name */
        public final class RunnableC0523c implements Runnable {
            public final dhe a;
            public final Runnable b;

            public RunnableC0523c(dhe dheVar, Runnable runnable) {
                this.a = dheVar;
                this.b = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.replace(c.this.schedule(this.b));
            }
        }

        public c(Executor executor, boolean z) {
            this.b = executor;
            this.a = z;
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.f.dispose();
            if (this.e.getAndIncrement() == 0) {
                this.c.clear();
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.d;
        }

        @Override // java.lang.Runnable
        public void run() {
            cla<Runnable> claVar = this.c;
            int iAddAndGet = 1;
            while (!this.d) {
                while (true) {
                    Runnable runnablePoll = claVar.poll();
                    if (runnablePoll == null) {
                        break;
                    }
                    runnablePoll.run();
                    if (this.d) {
                        claVar.clear();
                        return;
                    }
                }
                if (this.d) {
                    claVar.clear();
                    return;
                } else {
                    iAddAndGet = this.e.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            claVar.clear();
        }

        @Override // d6e.c
        @hya
        public p84 schedule(@hya Runnable runnable) {
            p84 aVar;
            if (this.d) {
                return vr4.INSTANCE;
            }
            Runnable runnableOnSchedule = exd.onSchedule(runnable);
            if (this.a) {
                aVar = new b(runnableOnSchedule, this.f);
                this.f.add(aVar);
            } else {
                aVar = new a(runnableOnSchedule);
            }
            this.c.offer(aVar);
            if (this.e.getAndIncrement() == 0) {
                try {
                    this.b.execute(this);
                } catch (RejectedExecutionException e) {
                    this.d = true;
                    this.c.clear();
                    exd.onError(e);
                    return vr4.INSTANCE;
                }
            }
            return aVar;
        }

        @Override // d6e.c
        @hya
        public p84 schedule(@hya Runnable runnable, long j, @hya TimeUnit timeUnit) {
            if (j <= 0) {
                return schedule(runnable);
            }
            if (this.d) {
                return vr4.INSTANCE;
            }
            dhe dheVar = new dhe();
            dhe dheVar2 = new dhe(dheVar);
            z5e z5eVar = new z5e(new RunnableC0523c(dheVar2, exd.onSchedule(runnable)), this.f);
            this.f.add(z5eVar);
            Executor executor = this.b;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    z5eVar.setFuture(((ScheduledExecutorService) executor).schedule((Callable) z5eVar, j, timeUnit));
                } catch (RejectedExecutionException e) {
                    this.d = true;
                    exd.onError(e);
                    return vr4.INSTANCE;
                }
            } else {
                z5eVar.setFuture(new v94(m05.e.scheduleDirect(z5eVar, j, timeUnit)));
            }
            dheVar.replace(z5eVar);
            return dheVar2;
        }
    }
}
