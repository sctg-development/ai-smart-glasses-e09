package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class b5b<T, U extends Collection<? super T>> extends w3<T, U> {
    public final boolean C;
    public final long b;
    public final long c;
    public final TimeUnit d;
    public final e6e e;
    public final sqf<U> f;
    public final int m;

    public static final class a<T, U extends Collection<? super T>> extends p4d<T, U, U> implements Runnable, o84 {
        public final long A1;
        public final TimeUnit B1;
        public final int C1;
        public final boolean D1;
        public final e6e.c E1;
        public U F1;
        public o84 G1;
        public o84 H1;
        public long I1;
        public long J1;
        public final sqf<U> z1;

        public a(wgb<? super U> actual, sqf<U> bufferSupplier, long timespan, TimeUnit unit, int maxSize, boolean restartOnMaxSize, e6e.c w) {
            super(actual, new dla());
            this.z1 = bufferSupplier;
            this.A1 = timespan;
            this.B1 = unit;
            this.C1 = maxSize;
            this.D1 = restartOnMaxSize;
            this.E1 = w;
        }

        @Override // defpackage.p4d, defpackage.ubb
        public /* bridge */ /* synthetic */ void accept(wgb a, Object v) {
            accept((wgb<? super Collection>) a, (Collection) v);
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.w1) {
                return;
            }
            this.w1 = true;
            this.H1.dispose();
            this.E1.dispose();
            synchronized (this) {
                this.F1 = null;
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.w1;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            U u;
            this.E1.dispose();
            synchronized (this) {
                u = this.F1;
                this.F1 = null;
            }
            if (u != null) {
                this.v1.offer(u);
                this.x1 = true;
                if (enter()) {
                    n4d.drainLoop(this.v1, this.u1, false, this, this);
                }
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            synchronized (this) {
                this.F1 = null;
            }
            this.u1.onError(t);
            this.E1.dispose();
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            synchronized (this) {
                try {
                    U u = this.F1;
                    if (u == null) {
                        return;
                    }
                    u.add(t);
                    if (u.size() < this.C1) {
                        return;
                    }
                    this.F1 = null;
                    this.I1++;
                    if (this.D1) {
                        this.G1.dispose();
                    }
                    b(u, false, this);
                    try {
                        U u2 = this.z1.get();
                        Objects.requireNonNull(u2, "The buffer supplied is null");
                        U u3 = u2;
                        synchronized (this) {
                            this.F1 = u3;
                            this.J1++;
                        }
                        if (this.D1) {
                            e6e.c cVar = this.E1;
                            long j = this.A1;
                            this.G1 = cVar.schedulePeriodically(this, j, j, this.B1);
                        }
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        this.u1.onError(th);
                        dispose();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.H1, d)) {
                this.H1 = d;
                try {
                    U u = this.z1.get();
                    Objects.requireNonNull(u, "The buffer supplied is null");
                    this.F1 = u;
                    this.u1.onSubscribe(this);
                    e6e.c cVar = this.E1;
                    long j = this.A1;
                    this.G1 = cVar.schedulePeriodically(this, j, j, this.B1);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    d.dispose();
                    ur4.error(th, this.u1);
                    this.E1.dispose();
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                U u = this.z1.get();
                Objects.requireNonNull(u, "The bufferSupplier returned a null buffer");
                U u2 = u;
                synchronized (this) {
                    U u3 = this.F1;
                    if (u3 != null && this.I1 == this.J1) {
                        this.F1 = u2;
                        b(u3, false, this);
                    }
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dispose();
                this.u1.onError(th);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void accept(wgb<? super U> a, U v) {
            a.onNext(v);
        }
    }

    public static final class b<T, U extends Collection<? super T>> extends p4d<T, U, U> implements Runnable, o84 {
        public final long A1;
        public final TimeUnit B1;
        public final e6e C1;
        public o84 D1;
        public U E1;
        public final AtomicReference<o84> F1;
        public final sqf<U> z1;

        public b(wgb<? super U> actual, sqf<U> bufferSupplier, long timespan, TimeUnit unit, e6e scheduler) {
            super(actual, new dla());
            this.F1 = new AtomicReference<>();
            this.z1 = bufferSupplier;
            this.A1 = timespan;
            this.B1 = unit;
            this.C1 = scheduler;
        }

        @Override // defpackage.p4d, defpackage.ubb
        public /* bridge */ /* synthetic */ void accept(wgb a, Object v) {
            accept((wgb<? super Collection>) a, (Collection) v);
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this.F1);
            this.D1.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.F1.get() == c94.DISPOSED;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            U u;
            synchronized (this) {
                u = this.E1;
                this.E1 = null;
            }
            if (u != null) {
                this.v1.offer(u);
                this.x1 = true;
                if (enter()) {
                    n4d.drainLoop(this.v1, this.u1, false, null, this);
                }
            }
            c94.dispose(this.F1);
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            synchronized (this) {
                this.E1 = null;
            }
            this.u1.onError(t);
            c94.dispose(this.F1);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            synchronized (this) {
                try {
                    U u = this.E1;
                    if (u == null) {
                        return;
                    }
                    u.add(t);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.D1, d)) {
                this.D1 = d;
                try {
                    U u = this.z1.get();
                    Objects.requireNonNull(u, "The buffer supplied is null");
                    this.E1 = u;
                    this.u1.onSubscribe(this);
                    if (c94.isDisposed(this.F1.get())) {
                        return;
                    }
                    e6e e6eVar = this.C1;
                    long j = this.A1;
                    c94.set(this.F1, e6eVar.schedulePeriodicallyDirect(this, j, j, this.B1));
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    dispose();
                    ur4.error(th, this.u1);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            U u;
            try {
                U u2 = this.z1.get();
                Objects.requireNonNull(u2, "The bufferSupplier returned a null buffer");
                U u3 = u2;
                synchronized (this) {
                    try {
                        u = this.E1;
                        if (u != null) {
                            this.E1 = u3;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (u == null) {
                    c94.dispose(this.F1);
                } else {
                    a(u, false, this);
                }
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                this.u1.onError(th2);
                dispose();
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public void accept(wgb<? super U> wgbVar, U u) {
            this.u1.onNext((Object) u);
        }
    }

    public static final class c<T, U extends Collection<? super T>> extends p4d<T, U, U> implements Runnable, o84 {
        public final long A1;
        public final long B1;
        public final TimeUnit C1;
        public final e6e.c D1;
        public final List<U> E1;
        public o84 F1;
        public final sqf<U> z1;

        public final class a implements Runnable {
            public final U a;

            public a(U b) {
                this.a = b;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (c.this) {
                    c.this.E1.remove(this.a);
                }
                c cVar = c.this;
                cVar.b(this.a, false, cVar.D1);
            }
        }

        public final class b implements Runnable {
            public final U a;

            public b(U buffer) {
                this.a = buffer;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (c.this) {
                    c.this.E1.remove(this.a);
                }
                c cVar = c.this;
                cVar.b(this.a, false, cVar.D1);
            }
        }

        public c(wgb<? super U> actual, sqf<U> bufferSupplier, long timespan, long timeskip, TimeUnit unit, e6e.c w) {
            super(actual, new dla());
            this.z1 = bufferSupplier;
            this.A1 = timespan;
            this.B1 = timeskip;
            this.C1 = unit;
            this.D1 = w;
            this.E1 = new LinkedList();
        }

        @Override // defpackage.p4d, defpackage.ubb
        public /* bridge */ /* synthetic */ void accept(wgb a2, Object v) {
            accept((wgb<? super Collection>) a2, (Collection) v);
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.w1) {
                return;
            }
            this.w1 = true;
            e();
            this.F1.dispose();
            this.D1.dispose();
        }

        public void e() {
            synchronized (this) {
                this.E1.clear();
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.w1;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.E1);
                this.E1.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.v1.offer((U) ((Collection) it.next()));
            }
            this.x1 = true;
            if (enter()) {
                n4d.drainLoop(this.v1, this.u1, false, this.D1, this);
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.x1 = true;
            e();
            this.u1.onError(t);
            this.D1.dispose();
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            synchronized (this) {
                try {
                    Iterator<U> it = this.E1.iterator();
                    while (it.hasNext()) {
                        it.next().add(t);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.F1, d)) {
                this.F1 = d;
                try {
                    U u = this.z1.get();
                    Objects.requireNonNull(u, "The buffer supplied is null");
                    U u2 = u;
                    this.E1.add(u2);
                    this.u1.onSubscribe(this);
                    e6e.c cVar = this.D1;
                    long j = this.B1;
                    cVar.schedulePeriodically(this, j, j, this.C1);
                    this.D1.schedule(new b(u2), this.A1, this.C1);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    d.dispose();
                    ur4.error(th, this.u1);
                    this.D1.dispose();
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.w1) {
                return;
            }
            try {
                U u = this.z1.get();
                Objects.requireNonNull(u, "The bufferSupplier returned a null buffer");
                U u2 = u;
                synchronized (this) {
                    try {
                        if (this.w1) {
                            return;
                        }
                        this.E1.add(u2);
                        this.D1.schedule(new a(u2), this.A1, this.C1);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                this.u1.onError(th2);
                dispose();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void accept(wgb<? super U> a2, U v) {
            a2.onNext(v);
        }
    }

    public b5b(deb<T> source, long timespan, long timeskip, TimeUnit unit, e6e scheduler, sqf<U> bufferSupplier, int maxSize, boolean restartTimerOnMaxSize) {
        super(source);
        this.b = timespan;
        this.c = timeskip;
        this.d = unit;
        this.e = scheduler;
        this.f = bufferSupplier;
        this.m = maxSize;
        this.C = restartTimerOnMaxSize;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super U> t) {
        if (this.b == this.c && this.m == Integer.MAX_VALUE) {
            this.a.subscribe(new b(new oie(t), this.f, this.b, this.d, this.e));
            return;
        }
        e6e.c cVarCreateWorker = this.e.createWorker();
        if (this.b == this.c) {
            this.a.subscribe(new a(new oie(t), this.f, this.b, this.d, this.m, this.C, cVarCreateWorker));
        } else {
            this.a.subscribe(new c(new oie(t), this.f, this.b, this.c, this.d, cVarCreateWorker));
        }
    }
}
