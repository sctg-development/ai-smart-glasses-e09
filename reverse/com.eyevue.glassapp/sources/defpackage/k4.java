package defpackage;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@kp4
public abstract class k4 implements fle {
    public static final uo8 b = new uo8(k4.class);
    public final q4 a = new g(this, null);

    public class a extends fle.a {
        public final /* synthetic */ ScheduledExecutorService a;
        public final /* synthetic */ k4 b;

        public a(final k4 this$0, final ScheduledExecutorService val$executor) {
            this.a = val$executor;
            this.b = this$0;
        }

        @Override // fle.a
        public void failed(fle.b from, Throwable failure) {
            this.a.shutdown();
        }

        @Override // fle.a
        public void terminated(fle.b from) {
            this.a.shutdown();
        }
    }

    public class b implements ThreadFactory {
        public b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return sia.c(k4.this.f(), runnable);
        }
    }

    public interface c {
        void cancel(boolean mayInterruptIfRunning);

        boolean isCancelled();
    }

    public static abstract class d extends f {

        public final class a implements Callable<Void> {
            public final Runnable a;
            public final ScheduledExecutorService b;
            public final q4 c;
            public final ReentrantLock d = new ReentrantLock();

            @tv1
            @h07("lock")
            public c e;

            public a(q4 service, ScheduledExecutorService executor, Runnable runnable) {
                this.a = runnable;
                this.b = executor;
                this.c = service;
            }

            @h07("lock")
            private c initializeOrUpdateCancellationDelegate(b schedule) {
                c cVar = this.e;
                if (cVar == null) {
                    c cVar2 = new c(this.d, submitToExecutor(schedule));
                    this.e = cVar2;
                    return cVar2;
                }
                if (!cVar.b.isCancelled()) {
                    this.e.b = submitToExecutor(schedule);
                }
                return this.e;
            }

            private ScheduledFuture<Void> submitToExecutor(b schedule) {
                return this.b.schedule(this, schedule.a, schedule.b);
            }

            @vn1
            public c reschedule() throws Exception {
                c eVar;
                try {
                    b bVarA = d.this.a();
                    this.d.lock();
                    try {
                        eVar = initializeOrUpdateCancellationDelegate(bVarA);
                        this.d.unlock();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            eVar = new e(np6.immediateCancelledFuture());
                            this.d.unlock();
                        } catch (Throwable th2) {
                            this.d.unlock();
                            throw th2;
                        }
                    }
                    if (th != null) {
                        this.c.e(th);
                    }
                    return eVar;
                } catch (Throwable th3) {
                    sfc.b(th3);
                    this.c.e(th3);
                    return new e(np6.immediateCancelledFuture());
                }
            }

            @Override // java.util.concurrent.Callable
            @tv1
            public Void call() throws Exception {
                this.a.run();
                reschedule();
                return null;
            }
        }

        public static final class b {
            public final long a;
            public final TimeUnit b;

            public b(long delay, TimeUnit unit) {
                this.a = delay;
                this.b = (TimeUnit) bqc.checkNotNull(unit);
            }
        }

        public static final class c implements c {
            public final ReentrantLock a;

            @h07("lock")
            public Future<Void> b;

            public c(ReentrantLock lock, Future<Void> currentFuture) {
                this.a = lock;
                this.b = currentFuture;
            }

            @Override // k4.c
            public void cancel(boolean mayInterruptIfRunning) {
                this.a.lock();
                try {
                    this.b.cancel(mayInterruptIfRunning);
                } finally {
                    this.a.unlock();
                }
            }

            @Override // k4.c
            public boolean isCancelled() {
                this.a.lock();
                try {
                    return this.b.isCancelled();
                } finally {
                    this.a.unlock();
                }
            }
        }

        public d() {
            super(null);
        }

        public abstract b a() throws Exception;

        @Override // k4.f
        public final c schedule(q4 service, ScheduledExecutorService executor, Runnable runnable) {
            return new a(service, executor, runnable).reschedule();
        }
    }

    public static final class e implements c {
        public final Future<?> a;

        public e(Future<?> delegate) {
            this.a = delegate;
        }

        @Override // k4.c
        public void cancel(boolean mayInterruptIfRunning) {
            this.a.cancel(mayInterruptIfRunning);
        }

        @Override // k4.c
        public boolean isCancelled() {
            return this.a.isCancelled();
        }
    }

    public static abstract class f {

        public class a extends f {
            public final /* synthetic */ long a;
            public final /* synthetic */ long b;
            public final /* synthetic */ TimeUnit c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(final long val$initialDelay, final long val$delay, final TimeUnit val$unit) {
                super(null);
                this.a = val$initialDelay;
                this.b = val$delay;
                this.c = val$unit;
            }

            @Override // k4.f
            public c schedule(q4 service, ScheduledExecutorService executor, Runnable task) {
                return new e(executor.scheduleWithFixedDelay(task, this.a, this.b, this.c));
            }
        }

        public class b extends f {
            public final /* synthetic */ long a;
            public final /* synthetic */ long b;
            public final /* synthetic */ TimeUnit c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(final long val$initialDelay, final long val$period, final TimeUnit val$unit) {
                super(null);
                this.a = val$initialDelay;
                this.b = val$period;
                this.c = val$unit;
            }

            @Override // k4.f
            public c schedule(q4 service, ScheduledExecutorService executor, Runnable task) {
                return new e(executor.scheduleAtFixedRate(task, this.a, this.b, this.c));
            }
        }

        public /* synthetic */ f(a aVar) {
            this();
        }

        public static f newFixedDelaySchedule(final long initialDelay, final long delay, final TimeUnit unit) {
            bqc.checkNotNull(unit);
            bqc.checkArgument(delay > 0, "delay must be > 0, found %s", delay);
            return new a(initialDelay, delay, unit);
        }

        public static f newFixedRateSchedule(final long initialDelay, final long period, final TimeUnit unit) {
            bqc.checkNotNull(unit);
            bqc.checkArgument(period > 0, "period must be > 0, found %s", period);
            return new b(initialDelay, period, unit);
        }

        public abstract c schedule(q4 service, ScheduledExecutorService executor, Runnable runnable);

        private f() {
        }
    }

    @Override // defpackage.fle
    public final void addListener(fle.a listener, Executor executor) {
        this.a.addListener(listener, executor);
    }

    @Override // defpackage.fle
    public final void awaitRunning() {
        this.a.awaitRunning();
    }

    @Override // defpackage.fle
    public final void awaitTerminated() {
        this.a.awaitTerminated();
    }

    public ScheduledExecutorService c() {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new b());
        addListener(new a(this, scheduledExecutorServiceNewSingleThreadScheduledExecutor), sia.directExecutor());
        return scheduledExecutorServiceNewSingleThreadScheduledExecutor;
    }

    public abstract void d() throws Exception;

    public abstract f e();

    public String f() {
        return getClass().getSimpleName();
    }

    @Override // defpackage.fle
    public final Throwable failureCause() {
        return this.a.failureCause();
    }

    public void g() throws Exception {
    }

    public void h() throws Exception {
    }

    @Override // defpackage.fle
    public final boolean isRunning() {
        return this.a.isRunning();
    }

    @Override // defpackage.fle
    @vn1
    public final fle startAsync() throws Exception {
        this.a.startAsync();
        return this;
    }

    @Override // defpackage.fle
    public final fle.b state() {
        return this.a.state();
    }

    @Override // defpackage.fle
    @vn1
    public final fle stopAsync() throws Exception {
        this.a.stopAsync();
        return this;
    }

    public String toString() {
        return f() + " [" + state() + "]";
    }

    @Override // defpackage.fle
    public final void awaitRunning(long timeout, TimeUnit unit) throws TimeoutException {
        this.a.awaitRunning(timeout, unit);
    }

    @Override // defpackage.fle
    public final void awaitTerminated(long timeout, TimeUnit unit) throws TimeoutException {
        this.a.awaitTerminated(timeout, unit);
    }

    public final class g extends q4 {

        @tv1
        public volatile c p;

        @tv1
        public volatile ScheduledExecutorService q;
        public final ReentrantLock r;
        public final Runnable s;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                g.this.r.lock();
                try {
                    c cVar = g.this.p;
                    Objects.requireNonNull(cVar);
                    if (cVar.isCancelled()) {
                        g.this.r.unlock();
                        return;
                    }
                    k4.this.d();
                } catch (Throwable th) {
                    try {
                        sfc.b(th);
                        try {
                            k4.this.g();
                        } catch (Exception e) {
                            sfc.b(e);
                            k4.b.a().log(Level.WARNING, "Error while attempting to shut down the service after failure.", (Throwable) e);
                        }
                        g.this.e(th);
                        c cVar2 = g.this.p;
                        Objects.requireNonNull(cVar2);
                        cVar2.cancel(false);
                    } catch (Throwable th2) {
                        g.this.r.unlock();
                        throw th2;
                    }
                }
                g.this.r.unlock();
            }
        }

        private g() {
            this.r = new ReentrantLock();
            this.s = new a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ String lambda$doStart$0() {
            return k4.this.f() + com.blankj.utilcode.util.f.z + state();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$doStart$1() {
            this.r.lock();
            try {
                k4.this.h();
                Objects.requireNonNull(this.q);
                this.p = k4.this.e().schedule(k4.this.a, this.q, this.s);
                f();
            } catch (Throwable th) {
                try {
                    sfc.b(th);
                    e(th);
                    if (this.p != null) {
                        this.p.cancel(false);
                    }
                } finally {
                    this.r.unlock();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$doStop$2() throws Exception {
            try {
                this.r.lock();
                try {
                    if (state() != fle.b.STOPPING) {
                        this.r.unlock();
                        return;
                    }
                    k4.this.g();
                    this.r.unlock();
                    g();
                } catch (Throwable th) {
                    this.r.unlock();
                    throw th;
                }
            } catch (Throwable th2) {
                sfc.b(th2);
                e(th2);
            }
        }

        @Override // defpackage.q4
        public final void c() {
            this.q = sia.g(k4.this.c(), new qqf() { // from class: l4
                @Override // defpackage.qqf
                public final Object get() {
                    return this.a.lambda$doStart$0();
                }
            });
            this.q.execute(new Runnable() { // from class: m4
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$doStart$1();
                }
            });
        }

        @Override // defpackage.q4
        public final void d() {
            Objects.requireNonNull(this.p);
            Objects.requireNonNull(this.q);
            this.p.cancel(false);
            this.q.execute(new Runnable() { // from class: n4
                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    this.a.lambda$doStop$2();
                }
            });
        }

        @Override // defpackage.q4
        public String toString() {
            return k4.this.toString();
        }

        public /* synthetic */ g(k4 k4Var, a aVar) {
            this();
        }
    }
}
