package defpackage;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class ea6<T> extends m1<T, vw5<T>> {
    public final int C;
    public final boolean F;
    public final long c;
    public final long d;
    public final TimeUnit e;
    public final e6e f;
    public final long m;

    public static abstract class a<T> extends AtomicInteger implements u76<T>, vof {
        private static final long serialVersionUID = 5724293814035355511L;
        public volatile boolean C;
        public Throwable F;
        public vof H;
        public volatile boolean M;
        public final oof<? super vw5<T>> a;
        public final long c;
        public final TimeUnit d;
        public final int e;
        public long m;
        public final ywe<Object> b = new dla();
        public final AtomicLong f = new AtomicLong();
        public final AtomicBoolean L = new AtomicBoolean();
        public final AtomicInteger N = new AtomicInteger(1);

        public a(oof<? super vw5<T>> downstream, long timespan, TimeUnit unit, int bufferSize) {
            this.a = downstream;
            this.c = timespan;
            this.d = unit;
            this.e = bufferSize;
        }

        public abstract void a();

        public abstract void b();

        public abstract void c();

        @Override // defpackage.vof
        public final void cancel() {
            if (this.L.compareAndSet(false, true)) {
                d();
            }
        }

        public final void d() {
            if (this.N.decrementAndGet() == 0) {
                a();
                this.H.cancel();
                this.M = true;
                c();
            }
        }

        @Override // defpackage.oof
        public final void onComplete() {
            this.C = true;
            c();
        }

        @Override // defpackage.oof
        public final void onError(Throwable t) {
            this.F = t;
            this.C = true;
            c();
        }

        @Override // defpackage.oof
        public final void onNext(T t) {
            this.b.offer(t);
            c();
        }

        @Override // defpackage.u76, defpackage.oof
        public final void onSubscribe(vof s) {
            if (bpf.validate(this.H, s)) {
                this.H = s;
                this.a.onSubscribe(this);
                b();
            }
        }

        @Override // defpackage.vof
        public final void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.f, n);
            }
        }
    }

    public static final class b<T> extends a<T> implements Runnable {
        private static final long serialVersionUID = -6130475889925953722L;
        public final e6e Q;
        public final boolean X;
        public final long Y;
        public final e6e.c Z;
        public long g1;
        public g1h<T> h1;
        public final che i1;

        public static final class a implements Runnable {
            public final b<?> a;
            public final long b;

            public a(b<?> parent, long index) {
                this.a = parent;
                this.b = index;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.e(this);
            }
        }

        public b(oof<? super vw5<T>> actual, long timespan, TimeUnit unit, e6e scheduler, int bufferSize, long maxSize, boolean restartTimerOnMaxSize) {
            super(actual, timespan, unit, bufferSize);
            this.Q = scheduler;
            this.Y = maxSize;
            this.X = restartTimerOnMaxSize;
            if (restartTimerOnMaxSize) {
                this.Z = scheduler.createWorker();
            } else {
                this.Z = null;
            }
            this.i1 = new che();
        }

        @Override // ea6.a
        public void a() {
            this.i1.dispose();
            e6e.c cVar = this.Z;
            if (cVar != null) {
                cVar.dispose();
            }
        }

        @Override // ea6.a
        public void b() {
            if (this.L.get()) {
                return;
            }
            if (this.f.get() == 0) {
                this.H.cancel();
                this.a.onError(new qfa(ea6.b(this.m)));
                a();
                this.M = true;
                return;
            }
            this.m = 1L;
            this.N.getAndIncrement();
            this.h1 = g1h.create(this.e, this);
            ca6 ca6Var = new ca6(this.h1);
            this.a.onNext(ca6Var);
            a aVar = new a(this, 1L);
            if (this.X) {
                che cheVar = this.i1;
                e6e.c cVar = this.Z;
                long j = this.c;
                cheVar.replace(cVar.schedulePeriodically(aVar, j, j, this.d));
            } else {
                che cheVar2 = this.i1;
                e6e e6eVar = this.Q;
                long j2 = this.c;
                cheVar2.replace(e6eVar.schedulePeriodicallyDirect(aVar, j2, j2, this.d));
            }
            if (ca6Var.b()) {
                this.h1.onComplete();
            }
            this.H.request(Long.MAX_VALUE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ea6.a
        public void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            ywe<Object> yweVar = this.b;
            oof<? super vw5<T>> oofVar = this.a;
            g1h<T> g1hVarF = this.h1;
            int iAddAndGet = 1;
            while (true) {
                if (this.M) {
                    yweVar.clear();
                    g1hVarF = 0;
                    this.h1 = null;
                } else {
                    boolean z = this.C;
                    Object objPoll = yweVar.poll();
                    boolean z2 = objPoll == null;
                    if (z && z2) {
                        Throwable th = this.F;
                        if (th != null) {
                            if (g1hVarF != 0) {
                                g1hVarF.onError(th);
                            }
                            oofVar.onError(th);
                        } else {
                            if (g1hVarF != 0) {
                                g1hVarF.onComplete();
                            }
                            oofVar.onComplete();
                        }
                        a();
                        this.M = true;
                    } else if (!z2) {
                        if (objPoll instanceof a) {
                            if (((a) objPoll).b == this.m || !this.X) {
                                this.g1 = 0L;
                                g1hVarF = f(g1hVarF);
                            }
                        } else if (g1hVarF != 0) {
                            g1hVarF.onNext(objPoll);
                            long j = this.g1 + 1;
                            if (j == this.Y) {
                                this.g1 = 0L;
                                g1hVarF = f(g1hVarF);
                            } else {
                                this.g1 = j;
                            }
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        public void e(a sender) {
            this.b.offer(sender);
            c();
        }

        public g1h<T> f(g1h<T> window) {
            if (window != null) {
                window.onComplete();
                window = null;
            }
            if (this.L.get()) {
                a();
            } else {
                long j = this.m;
                if (this.f.get() == j) {
                    this.H.cancel();
                    a();
                    this.M = true;
                    this.a.onError(new qfa(ea6.b(j)));
                } else {
                    long j2 = j + 1;
                    this.m = j2;
                    this.N.getAndIncrement();
                    window = g1h.create(this.e, this);
                    this.h1 = window;
                    ca6 ca6Var = new ca6(window);
                    this.a.onNext(ca6Var);
                    if (this.X) {
                        che cheVar = this.i1;
                        e6e.c cVar = this.Z;
                        a aVar = new a(this, j2);
                        long j3 = this.c;
                        cheVar.update(cVar.schedulePeriodically(aVar, j3, j3, this.d));
                    }
                    if (ca6Var.b()) {
                        window.onComplete();
                    }
                }
            }
            return window;
        }

        @Override // java.lang.Runnable
        public void run() {
            d();
        }
    }

    public static final class c<T> extends a<T> implements Runnable {
        public static final Object g1 = new Object();
        private static final long serialVersionUID = 1155822639622580836L;
        public final e6e Q;
        public g1h<T> X;
        public final che Y;
        public final Runnable Z;

        public final class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.d();
            }
        }

        public c(oof<? super vw5<T>> actual, long timespan, TimeUnit unit, e6e scheduler, int bufferSize) {
            super(actual, timespan, unit, bufferSize);
            this.Q = scheduler;
            this.Y = new che();
            this.Z = new a();
        }

        @Override // ea6.a
        public void a() {
            this.Y.dispose();
        }

        @Override // ea6.a
        public void b() {
            if (this.L.get()) {
                return;
            }
            if (this.f.get() == 0) {
                this.H.cancel();
                this.a.onError(new qfa(ea6.b(this.m)));
                a();
                this.M = true;
                return;
            }
            this.N.getAndIncrement();
            this.X = g1h.create(this.e, this.Z);
            this.m = 1L;
            ca6 ca6Var = new ca6(this.X);
            this.a.onNext(ca6Var);
            che cheVar = this.Y;
            e6e e6eVar = this.Q;
            long j = this.c;
            cheVar.replace(e6eVar.schedulePeriodicallyDirect(this, j, j, this.d));
            if (ca6Var.b()) {
                this.X.onComplete();
            }
            this.H.request(Long.MAX_VALUE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v12, types: [g1h] */
        @Override // ea6.a
        public void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            ywe<Object> yweVar = this.b;
            oof<? super vw5<T>> oofVar = this.a;
            g1h g1hVar = (g1h<T>) this.X;
            int iAddAndGet = 1;
            while (true) {
                if (this.M) {
                    yweVar.clear();
                    this.X = null;
                    g1hVar = (g1h<T>) null;
                } else {
                    boolean z = this.C;
                    Object objPoll = yweVar.poll();
                    boolean z2 = objPoll == null;
                    if (z && z2) {
                        Throwable th = this.F;
                        if (th != null) {
                            if (g1hVar != null) {
                                g1hVar.onError(th);
                            }
                            oofVar.onError(th);
                        } else {
                            if (g1hVar != null) {
                                g1hVar.onComplete();
                            }
                            oofVar.onComplete();
                        }
                        a();
                        this.M = true;
                    } else if (!z2) {
                        if (objPoll == g1) {
                            if (g1hVar != null) {
                                g1hVar.onComplete();
                                this.X = null;
                                g1hVar = (g1h<T>) null;
                            }
                            if (this.L.get()) {
                                this.Y.dispose();
                            } else {
                                long j = this.f.get();
                                long j2 = this.m;
                                if (j == j2) {
                                    this.H.cancel();
                                    a();
                                    this.M = true;
                                    oofVar.onError(new qfa(ea6.b(this.m)));
                                } else {
                                    this.m = j2 + 1;
                                    this.N.getAndIncrement();
                                    g1hVar = (g1h<T>) g1h.create(this.e, this.Z);
                                    this.X = g1hVar;
                                    ca6 ca6Var = new ca6(g1hVar);
                                    oofVar.onNext(ca6Var);
                                    if (ca6Var.b()) {
                                        g1hVar.onComplete();
                                    }
                                }
                            }
                        } else if (g1hVar != null) {
                            g1hVar.onNext(objPoll);
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.offer(g1);
            c();
        }
    }

    public static final class d<T> extends a<T> implements Runnable {
        public static final Object Z = new Object();
        public static final Object g1 = new Object();
        private static final long serialVersionUID = -7852870764194095894L;
        public final long Q;
        public final e6e.c X;
        public final List<g1h<T>> Y;

        public static final class a implements Runnable {
            public final d<?> a;
            public final boolean b;

            public a(d<?> parent, boolean isOpen) {
                this.a = parent;
                this.b = isOpen;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.e(this.b);
            }
        }

        public d(oof<? super vw5<T>> actual, long timespan, long timeskip, TimeUnit unit, e6e.c worker, int bufferSize) {
            super(actual, timespan, unit, bufferSize);
            this.Q = timeskip;
            this.X = worker;
            this.Y = new LinkedList();
        }

        @Override // ea6.a
        public void a() {
            this.X.dispose();
        }

        @Override // ea6.a
        public void b() {
            if (this.L.get()) {
                return;
            }
            if (this.f.get() == 0) {
                this.H.cancel();
                this.a.onError(new qfa(ea6.b(this.m)));
                a();
                this.M = true;
                return;
            }
            this.m = 1L;
            this.N.getAndIncrement();
            g1h<T> g1hVarCreate = g1h.create(this.e, this);
            this.Y.add(g1hVarCreate);
            ca6 ca6Var = new ca6(g1hVarCreate);
            this.a.onNext(ca6Var);
            this.X.schedule(new a(this, false), this.c, this.d);
            e6e.c cVar = this.X;
            a aVar = new a(this, true);
            long j = this.Q;
            cVar.schedulePeriodically(aVar, j, j, this.d);
            if (ca6Var.b()) {
                g1hVarCreate.onComplete();
                this.Y.remove(g1hVarCreate);
            }
            this.H.request(Long.MAX_VALUE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ea6.a
        public void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            ywe<Object> yweVar = this.b;
            oof<? super vw5<T>> oofVar = this.a;
            List<g1h<T>> list = this.Y;
            int iAddAndGet = 1;
            while (true) {
                if (this.M) {
                    yweVar.clear();
                    list.clear();
                } else {
                    boolean z = this.C;
                    Object objPoll = yweVar.poll();
                    boolean z2 = objPoll == null;
                    if (z && z2) {
                        Throwable th = this.F;
                        if (th != null) {
                            Iterator<g1h<T>> it = list.iterator();
                            while (it.hasNext()) {
                                it.next().onError(th);
                            }
                            oofVar.onError(th);
                        } else {
                            Iterator<g1h<T>> it2 = list.iterator();
                            while (it2.hasNext()) {
                                it2.next().onComplete();
                            }
                            oofVar.onComplete();
                        }
                        a();
                        this.M = true;
                    } else if (!z2) {
                        if (objPoll == Z) {
                            if (!this.L.get()) {
                                long j = this.m;
                                if (this.f.get() != j) {
                                    this.m = j + 1;
                                    this.N.getAndIncrement();
                                    g1h<T> g1hVarCreate = g1h.create(this.e, this);
                                    list.add(g1hVarCreate);
                                    ca6 ca6Var = new ca6(g1hVarCreate);
                                    oofVar.onNext(ca6Var);
                                    this.X.schedule(new a(this, false), this.c, this.d);
                                    if (ca6Var.b()) {
                                        g1hVarCreate.onComplete();
                                    }
                                } else {
                                    this.H.cancel();
                                    qfa qfaVar = new qfa(ea6.b(j));
                                    Iterator<g1h<T>> it3 = list.iterator();
                                    while (it3.hasNext()) {
                                        it3.next().onError(qfaVar);
                                    }
                                    oofVar.onError(qfaVar);
                                    a();
                                    this.M = true;
                                }
                            }
                        } else if (objPoll != g1) {
                            Iterator<g1h<T>> it4 = list.iterator();
                            while (it4.hasNext()) {
                                it4.next().onNext(objPoll);
                            }
                        } else if (!list.isEmpty()) {
                            list.remove(0).onComplete();
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        public void e(boolean isOpen) {
            this.b.offer(isOpen ? Z : g1);
            c();
        }

        @Override // java.lang.Runnable
        public void run() {
            d();
        }
    }

    public ea6(vw5<T> source, long timespan, long timeskip, TimeUnit unit, e6e scheduler, long maxSize, int bufferSize, boolean restartTimerOnMaxSize) {
        super(source);
        this.c = timespan;
        this.d = timeskip;
        this.e = unit;
        this.f = scheduler;
        this.m = maxSize;
        this.C = bufferSize;
        this.F = restartTimerOnMaxSize;
    }

    public static String b(long index) {
        return "Unable to emit the next window (#" + index + ") due to lack of requests. Please make sure the downstream is ready to consume windows.";
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super vw5<T>> downstream) {
        if (this.c != this.d) {
            this.b.subscribe((u76) new d(downstream, this.c, this.d, this.e, this.f.createWorker(), this.C));
        } else if (this.m == Long.MAX_VALUE) {
            this.b.subscribe((u76) new c(downstream, this.c, this.e, this.f, this.C));
        } else {
            this.b.subscribe((u76) new b(downstream, this.c, this.e, this.f, this.C, this.m, this.F));
        }
    }
}
