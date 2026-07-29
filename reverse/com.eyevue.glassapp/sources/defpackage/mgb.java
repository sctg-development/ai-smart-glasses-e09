package defpackage;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class mgb<T> extends w3<T, c4b<T>> {
    public final boolean C;
    public final long b;
    public final long c;
    public final TimeUnit d;
    public final e6e e;
    public final long f;
    public final int m;

    public static abstract class a<T> extends AtomicInteger implements wgb<T>, o84 {
        private static final long serialVersionUID = 5724293814035355511L;
        public Throwable C;
        public o84 F;
        public volatile boolean L;
        public final wgb<? super c4b<T>> a;
        public final long c;
        public final TimeUnit d;
        public final int e;
        public long f;
        public volatile boolean m;
        public final ywe<Object> b = new dla();
        public final AtomicBoolean H = new AtomicBoolean();
        public final AtomicInteger M = new AtomicInteger(1);

        public a(wgb<? super c4b<T>> downstream, long timespan, TimeUnit unit, int bufferSize) {
            this.a = downstream;
            this.c = timespan;
            this.d = unit;
            this.e = bufferSize;
        }

        public abstract void a();

        public abstract void b();

        public abstract void c();

        public final void d() {
            if (this.M.decrementAndGet() == 0) {
                a();
                this.F.dispose();
                this.L = true;
                c();
            }
        }

        @Override // defpackage.o84
        public final void dispose() {
            if (this.H.compareAndSet(false, true)) {
                d();
            }
        }

        @Override // defpackage.o84
        public final boolean isDisposed() {
            return this.H.get();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public final void onComplete() {
            this.m = true;
            c();
        }

        @Override // defpackage.wgb
        public final void onError(Throwable t) {
            this.C = t;
            this.m = true;
            c();
        }

        @Override // defpackage.wgb
        public final void onNext(T t) {
            this.b.offer(t);
            c();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public final void onSubscribe(o84 d) {
            if (c94.validate(this.F, d)) {
                this.F = d;
                this.a.onSubscribe(this);
                b();
            }
        }
    }

    public static final class b<T> extends a<T> implements Runnable {
        private static final long serialVersionUID = -6130475889925953722L;
        public final e6e N;
        public final boolean Q;
        public final long X;
        public final e6e.c Y;
        public long Z;
        public h1h<T> g1;
        public final che h1;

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

        public b(wgb<? super c4b<T>> actual, long timespan, TimeUnit unit, e6e scheduler, int bufferSize, long maxSize, boolean restartTimerOnMaxSize) {
            super(actual, timespan, unit, bufferSize);
            this.N = scheduler;
            this.X = maxSize;
            this.Q = restartTimerOnMaxSize;
            if (restartTimerOnMaxSize) {
                this.Y = scheduler.createWorker();
            } else {
                this.Y = null;
            }
            this.h1 = new che();
        }

        @Override // mgb.a
        public void a() {
            this.h1.dispose();
            e6e.c cVar = this.Y;
            if (cVar != null) {
                cVar.dispose();
            }
        }

        @Override // mgb.a
        public void b() {
            if (this.H.get()) {
                return;
            }
            this.f = 1L;
            this.M.getAndIncrement();
            h1h<T> h1hVarCreate = h1h.create(this.e, this);
            this.g1 = h1hVarCreate;
            kgb kgbVar = new kgb(h1hVarCreate);
            this.a.onNext(kgbVar);
            a aVar = new a(this, 1L);
            if (this.Q) {
                che cheVar = this.h1;
                e6e.c cVar = this.Y;
                long j = this.c;
                cheVar.replace(cVar.schedulePeriodically(aVar, j, j, this.d));
            } else {
                che cheVar2 = this.h1;
                e6e e6eVar = this.N;
                long j2 = this.c;
                cheVar2.replace(e6eVar.schedulePeriodicallyDirect(aVar, j2, j2, this.d));
            }
            if (kgbVar.a()) {
                this.g1.onComplete();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // mgb.a
        public void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            ywe<Object> yweVar = this.b;
            wgb<? super c4b<T>> wgbVar = this.a;
            h1h<T> h1hVar = this.g1;
            int iAddAndGet = 1;
            while (true) {
                if (this.L) {
                    yweVar.clear();
                    h1hVar = 0;
                    this.g1 = null;
                } else {
                    boolean z = this.m;
                    Object objPoll = yweVar.poll();
                    boolean z2 = objPoll == null;
                    if (z && z2) {
                        Throwable th = this.C;
                        if (th != null) {
                            if (h1hVar != 0) {
                                h1hVar.onError(th);
                            }
                            wgbVar.onError(th);
                        } else {
                            if (h1hVar != 0) {
                                h1hVar.onComplete();
                            }
                            wgbVar.onComplete();
                        }
                        a();
                        this.L = true;
                    } else if (!z2) {
                        if (objPoll instanceof a) {
                            if (((a) objPoll).b == this.f || !this.Q) {
                                this.Z = 0L;
                                h1hVar = (h1h<T>) f(h1hVar);
                            }
                        } else if (h1hVar != 0) {
                            h1hVar.onNext(objPoll);
                            long j = this.Z + 1;
                            if (j == this.X) {
                                this.Z = 0L;
                                h1hVar = (h1h<T>) f(h1hVar);
                            } else {
                                this.Z = j;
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

        public h1h<T> f(h1h<T> window) {
            if (window != null) {
                window.onComplete();
                window = null;
            }
            if (this.H.get()) {
                a();
            } else {
                long j = this.f + 1;
                this.f = j;
                this.M.getAndIncrement();
                window = h1h.create(this.e, this);
                this.g1 = window;
                kgb kgbVar = new kgb(window);
                this.a.onNext(kgbVar);
                if (this.Q) {
                    che cheVar = this.h1;
                    e6e.c cVar = this.Y;
                    a aVar = new a(this, j);
                    long j2 = this.c;
                    cheVar.update(cVar.schedulePeriodically(aVar, j2, j2, this.d));
                }
                if (kgbVar.a()) {
                    window.onComplete();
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
        public static final Object Z = new Object();
        private static final long serialVersionUID = 1155822639622580836L;
        public final e6e N;
        public h1h<T> Q;
        public final che X;
        public final Runnable Y;

        public final class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.d();
            }
        }

        public c(wgb<? super c4b<T>> actual, long timespan, TimeUnit unit, e6e scheduler, int bufferSize) {
            super(actual, timespan, unit, bufferSize);
            this.N = scheduler;
            this.X = new che();
            this.Y = new a();
        }

        @Override // mgb.a
        public void a() {
            this.X.dispose();
        }

        @Override // mgb.a
        public void b() {
            if (this.H.get()) {
                return;
            }
            this.M.getAndIncrement();
            h1h<T> h1hVarCreate = h1h.create(this.e, this.Y);
            this.Q = h1hVarCreate;
            this.f = 1L;
            kgb kgbVar = new kgb(h1hVarCreate);
            this.a.onNext(kgbVar);
            che cheVar = this.X;
            e6e e6eVar = this.N;
            long j = this.c;
            cheVar.replace(e6eVar.schedulePeriodicallyDirect(this, j, j, this.d));
            if (kgbVar.a()) {
                this.Q.onComplete();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // mgb.a
        public void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            ywe<Object> yweVar = this.b;
            wgb<? super c4b<T>> wgbVar = this.a;
            h1h<T> h1hVar = this.Q;
            int iAddAndGet = 1;
            while (true) {
                if (this.L) {
                    yweVar.clear();
                    this.Q = null;
                    h1hVar = (h1h<T>) null;
                } else {
                    boolean z = this.m;
                    Object objPoll = yweVar.poll();
                    boolean z2 = objPoll == null;
                    if (z && z2) {
                        Throwable th = this.C;
                        if (th != null) {
                            if (h1hVar != null) {
                                h1hVar.onError(th);
                            }
                            wgbVar.onError(th);
                        } else {
                            if (h1hVar != null) {
                                h1hVar.onComplete();
                            }
                            wgbVar.onComplete();
                        }
                        a();
                        this.L = true;
                    } else if (!z2) {
                        if (objPoll == Z) {
                            if (h1hVar != null) {
                                h1hVar.onComplete();
                                this.Q = null;
                                h1hVar = (h1h<T>) null;
                            }
                            if (this.H.get()) {
                                this.X.dispose();
                            } else {
                                this.f++;
                                this.M.getAndIncrement();
                                h1hVar = (h1h<T>) h1h.create(this.e, this.Y);
                                this.Q = h1hVar;
                                kgb kgbVar = new kgb(h1hVar);
                                wgbVar.onNext(kgbVar);
                                if (kgbVar.a()) {
                                    h1hVar.onComplete();
                                }
                            }
                        } else if (h1hVar != null) {
                            h1hVar.onNext(objPoll);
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
            this.b.offer(Z);
            c();
        }
    }

    public static final class d<T> extends a<T> implements Runnable {
        public static final Object Y = new Object();
        public static final Object Z = new Object();
        private static final long serialVersionUID = -7852870764194095894L;
        public final long N;
        public final e6e.c Q;
        public final List<h1h<T>> X;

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

        public d(wgb<? super c4b<T>> actual, long timespan, long timeskip, TimeUnit unit, e6e.c worker, int bufferSize) {
            super(actual, timespan, unit, bufferSize);
            this.N = timeskip;
            this.Q = worker;
            this.X = new LinkedList();
        }

        @Override // mgb.a
        public void a() {
            this.Q.dispose();
        }

        @Override // mgb.a
        public void b() {
            if (this.H.get()) {
                return;
            }
            this.f = 1L;
            this.M.getAndIncrement();
            h1h<T> h1hVarCreate = h1h.create(this.e, this);
            this.X.add(h1hVarCreate);
            kgb kgbVar = new kgb(h1hVarCreate);
            this.a.onNext(kgbVar);
            this.Q.schedule(new a(this, false), this.c, this.d);
            e6e.c cVar = this.Q;
            a aVar = new a(this, true);
            long j = this.N;
            cVar.schedulePeriodically(aVar, j, j, this.d);
            if (kgbVar.a()) {
                h1hVarCreate.onComplete();
                this.X.remove(h1hVarCreate);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // mgb.a
        public void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            ywe<Object> yweVar = this.b;
            wgb<? super c4b<T>> wgbVar = this.a;
            List<h1h<T>> list = this.X;
            int iAddAndGet = 1;
            while (true) {
                if (this.L) {
                    yweVar.clear();
                    list.clear();
                } else {
                    boolean z = this.m;
                    Object objPoll = yweVar.poll();
                    boolean z2 = objPoll == null;
                    if (z && z2) {
                        Throwable th = this.C;
                        if (th != null) {
                            Iterator<h1h<T>> it = list.iterator();
                            while (it.hasNext()) {
                                it.next().onError(th);
                            }
                            wgbVar.onError(th);
                        } else {
                            Iterator<h1h<T>> it2 = list.iterator();
                            while (it2.hasNext()) {
                                it2.next().onComplete();
                            }
                            wgbVar.onComplete();
                        }
                        a();
                        this.L = true;
                    } else if (!z2) {
                        if (objPoll == Y) {
                            if (!this.H.get()) {
                                this.f++;
                                this.M.getAndIncrement();
                                h1h<T> h1hVarCreate = h1h.create(this.e, this);
                                list.add(h1hVarCreate);
                                kgb kgbVar = new kgb(h1hVarCreate);
                                wgbVar.onNext(kgbVar);
                                this.Q.schedule(new a(this, false), this.c, this.d);
                                if (kgbVar.a()) {
                                    h1hVarCreate.onComplete();
                                }
                            }
                        } else if (objPoll != Z) {
                            Iterator<h1h<T>> it3 = list.iterator();
                            while (it3.hasNext()) {
                                it3.next().onNext(objPoll);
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
            this.b.offer(isOpen ? Y : Z);
            c();
        }

        @Override // java.lang.Runnable
        public void run() {
            d();
        }
    }

    public mgb(c4b<T> source, long timespan, long timeskip, TimeUnit unit, e6e scheduler, long maxSize, int bufferSize, boolean restartTimerOnMaxSize) {
        super(source);
        this.b = timespan;
        this.c = timeskip;
        this.d = unit;
        this.e = scheduler;
        this.f = maxSize;
        this.m = bufferSize;
        this.C = restartTimerOnMaxSize;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super c4b<T>> downstream) {
        if (this.b != this.c) {
            this.a.subscribe(new d(downstream, this.b, this.c, this.d, this.e.createWorker(), this.m));
        } else if (this.f == Long.MAX_VALUE) {
            this.a.subscribe(new c(downstream, this.b, this.d, this.e, this.m));
        } else {
            this.a.subscribe(new b(downstream, this.b, this.d, this.e, this.m, this.f, this.C));
        }
    }
}
