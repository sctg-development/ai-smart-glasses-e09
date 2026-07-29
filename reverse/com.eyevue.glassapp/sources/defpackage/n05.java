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
public final class n05 extends e6e {
    public final boolean c;
    public final boolean d;

    @iya
    public final Executor e;

    public final class a implements Runnable {
        public final b a;

        public a(b dr) {
            this.a = dr;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = this.a;
            bVar.b.replace(n05.this.scheduleDirect(bVar));
        }
    }

    public static final class b extends AtomicReference<Runnable> implements Runnable, o84, n6e {
        private static final long serialVersionUID = -4101336210206799084L;
        public final che a;
        public final che b;

        public b(Runnable run) {
            super(run);
            this.a = new che();
            this.b = new che();
        }

        @Override // defpackage.o84
        public void dispose() {
            if (getAndSet(null) != null) {
                this.a.dispose();
                this.b.dispose();
            }
        }

        @Override // defpackage.n6e
        public Runnable getWrappedRunnable() {
            Runnable runnable = get();
            return runnable != null ? runnable : io6.b;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get() == null;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = get();
            if (runnable != null) {
                try {
                    try {
                        runnable.run();
                        lazySet(null);
                        this.a.lazySet(c94.DISPOSED);
                        che cheVar = this.b;
                    } finally {
                        lazySet(null);
                        this.a.lazySet(c94.DISPOSED);
                        this.b.lazySet(c94.DISPOSED);
                    }
                } catch (Throwable th) {
                    dxd.onError(th);
                    throw th;
                }
            }
        }
    }

    public static final class d {
        public static final e6e a = u6e.single();
    }

    public n05(@iya Executor executor, boolean interruptibleWorker, boolean fair) {
        this.e = executor;
        this.c = interruptibleWorker;
        this.d = fair;
    }

    @Override // defpackage.e6e
    @iya
    public e6e.c createWorker() {
        return new c(this.e, this.c, this.d);
    }

    @Override // defpackage.e6e
    @iya
    public o84 scheduleDirect(@iya Runnable run) {
        Runnable runnableOnSchedule = dxd.onSchedule(run);
        try {
            if (this.e instanceof ExecutorService) {
                w5e w5eVar = new w5e(runnableOnSchedule, this.c);
                w5eVar.setFuture(((ExecutorService) this.e).submit(w5eVar));
                return w5eVar;
            }
            if (this.c) {
                c.b bVar = new c.b(runnableOnSchedule, null);
                this.e.execute(bVar);
                return bVar;
            }
            c.a aVar = new c.a(runnableOnSchedule);
            this.e.execute(aVar);
            return aVar;
        } catch (RejectedExecutionException e) {
            dxd.onError(e);
            return ur4.INSTANCE;
        }
    }

    @Override // defpackage.e6e
    @iya
    public o84 schedulePeriodicallyDirect(@iya Runnable run, long initialDelay, long period, TimeUnit unit) {
        if (!(this.e instanceof ScheduledExecutorService)) {
            return super.schedulePeriodicallyDirect(run, initialDelay, period, unit);
        }
        try {
            u5e u5eVar = new u5e(dxd.onSchedule(run), this.c);
            u5eVar.setFuture(((ScheduledExecutorService) this.e).scheduleAtFixedRate(u5eVar, initialDelay, period, unit));
            return u5eVar;
        } catch (RejectedExecutionException e) {
            dxd.onError(e);
            return ur4.INSTANCE;
        }
    }

    @Override // defpackage.e6e
    @iya
    public o84 scheduleDirect(@iya Runnable run, final long delay, final TimeUnit unit) {
        Runnable runnableOnSchedule = dxd.onSchedule(run);
        if (this.e instanceof ScheduledExecutorService) {
            try {
                w5e w5eVar = new w5e(runnableOnSchedule, this.c);
                w5eVar.setFuture(((ScheduledExecutorService) this.e).schedule(w5eVar, delay, unit));
                return w5eVar;
            } catch (RejectedExecutionException e) {
                dxd.onError(e);
                return ur4.INSTANCE;
            }
        }
        b bVar = new b(runnableOnSchedule);
        bVar.a.replace(d.a.scheduleDirect(new a(bVar), delay, unit));
        return bVar;
    }

    public static final class c extends e6e.c implements Runnable {
        public final boolean a;
        public final boolean b;
        public final Executor c;
        public volatile boolean e;
        public final AtomicInteger f = new AtomicInteger();
        public final wm2 m = new wm2();
        public final dla<Runnable> d = new dla<>();

        public static final class a extends AtomicBoolean implements Runnable, o84 {
            private static final long serialVersionUID = -2421395018820541164L;
            public final Runnable a;

            public a(Runnable actual) {
                this.a = actual;
            }

            @Override // defpackage.o84
            public void dispose() {
                lazySet(true);
            }

            @Override // defpackage.o84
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
                    lazySet(true);
                } catch (Throwable th) {
                    try {
                        dxd.onError(th);
                        throw th;
                    } catch (Throwable th2) {
                        lazySet(true);
                        throw th2;
                    }
                }
            }
        }

        public static final class b extends AtomicInteger implements Runnable, o84 {
            public static final int C = 4;
            public static final int d = 0;
            public static final int e = 1;
            public static final int f = 2;
            public static final int m = 3;
            private static final long serialVersionUID = -3603436687413320876L;
            public final Runnable a;
            public final v84 b;
            public volatile Thread c;

            public b(Runnable run, v84 tasks) {
                this.a = run;
                this.b = tasks;
            }

            public void a() {
                v84 v84Var = this.b;
                if (v84Var != null) {
                    v84Var.delete(this);
                }
            }

            @Override // defpackage.o84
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

            @Override // defpackage.o84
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
                            a();
                            return;
                        }
                        while (get() == 3) {
                            Thread.yield();
                        }
                        Thread.interrupted();
                    } catch (Throwable th) {
                        try {
                            dxd.onError(th);
                            throw th;
                        } catch (Throwable th2) {
                            this.c = null;
                            if (compareAndSet(1, 2)) {
                                a();
                            } else {
                                while (get() == 3) {
                                    Thread.yield();
                                }
                                Thread.interrupted();
                            }
                            throw th2;
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: n05$c$c, reason: collision with other inner class name */
        public final class RunnableC0547c implements Runnable {
            public final che a;
            public final Runnable b;

            public RunnableC0547c(che mar, Runnable decoratedRun) {
                this.a = mar;
                this.b = decoratedRun;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.replace(c.this.schedule(this.b));
            }
        }

        public c(Executor executor, boolean interruptibleWorker, boolean fair) {
            this.c = executor;
            this.a = interruptibleWorker;
            this.b = fair;
        }

        public void a() {
            dla<Runnable> dlaVar = this.d;
            int iAddAndGet = 1;
            while (!this.e) {
                while (true) {
                    Runnable runnablePoll = dlaVar.poll();
                    if (runnablePoll == null) {
                        break;
                    }
                    runnablePoll.run();
                    if (this.e) {
                        dlaVar.clear();
                        return;
                    }
                }
                if (this.e) {
                    dlaVar.clear();
                    return;
                } else {
                    iAddAndGet = this.f.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            dlaVar.clear();
        }

        public void b() {
            dla<Runnable> dlaVar = this.d;
            if (this.e) {
                dlaVar.clear();
                return;
            }
            dlaVar.poll().run();
            if (this.e) {
                dlaVar.clear();
            } else if (this.f.decrementAndGet() != 0) {
                this.c.execute(this);
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.m.dispose();
            if (this.f.getAndIncrement() == 0) {
                this.d.clear();
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.e;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.b) {
                b();
            } else {
                a();
            }
        }

        @Override // e6e.c
        @iya
        public o84 schedule(@iya Runnable run) {
            o84 aVar;
            if (this.e) {
                return ur4.INSTANCE;
            }
            Runnable runnableOnSchedule = dxd.onSchedule(run);
            if (this.a) {
                aVar = new b(runnableOnSchedule, this.m);
                this.m.add(aVar);
            } else {
                aVar = new a(runnableOnSchedule);
            }
            this.d.offer(aVar);
            if (this.f.getAndIncrement() == 0) {
                try {
                    this.c.execute(this);
                } catch (RejectedExecutionException e) {
                    this.e = true;
                    this.d.clear();
                    dxd.onError(e);
                    return ur4.INSTANCE;
                }
            }
            return aVar;
        }

        @Override // e6e.c
        @iya
        public o84 schedule(@iya Runnable run, long delay, @iya TimeUnit unit) {
            if (delay <= 0) {
                return schedule(run);
            }
            if (this.e) {
                return ur4.INSTANCE;
            }
            che cheVar = new che();
            che cheVar2 = new che(cheVar);
            y5e y5eVar = new y5e(new RunnableC0547c(cheVar2, dxd.onSchedule(run)), this.m);
            this.m.add(y5eVar);
            Executor executor = this.c;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    y5eVar.setFuture(((ScheduledExecutorService) executor).schedule((Callable) y5eVar, delay, unit));
                } catch (RejectedExecutionException e) {
                    this.e = true;
                    dxd.onError(e);
                    return ur4.INSTANCE;
                }
            } else {
                y5eVar.setFuture(new t94(d.a.scheduleDirect(y5eVar, delay, unit)));
            }
            cheVar.replace(y5eVar);
            return cheVar2;
        }
    }
}
