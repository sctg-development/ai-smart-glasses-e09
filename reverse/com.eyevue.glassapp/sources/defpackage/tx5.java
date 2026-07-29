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
public final class tx5<T, U extends Collection<? super T>> extends m1<T, U> {
    public final int C;
    public final boolean F;
    public final long c;
    public final long d;
    public final TimeUnit e;
    public final e6e f;
    public final sqf<U> m;

    public static final class a<T, U extends Collection<? super T>> extends r4d<T, U, U> implements vof, Runnable, o84 {
        public final sqf<U> P1;
        public final long Q1;
        public final TimeUnit R1;
        public final int S1;
        public final boolean T1;
        public final e6e.c U1;
        public U V1;
        public o84 W1;
        public vof X1;
        public long Y1;
        public long Z1;

        public a(oof<? super U> actual, sqf<U> bufferSupplier, long timespan, TimeUnit unit, int maxSize, boolean restartOnMaxSize, e6e.c w) {
            super(actual, new dla());
            this.P1 = bufferSupplier;
            this.Q1 = timespan;
            this.R1 = unit;
            this.S1 = maxSize;
            this.T1 = restartOnMaxSize;
            this.U1 = w;
        }

        @Override // defpackage.r4d, defpackage.l4d
        public /* bridge */ /* synthetic */ boolean accept(oof a, Object v) {
            return accept((oof<? super Collection>) a, (Collection) v);
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.M1) {
                return;
            }
            this.M1 = true;
            dispose();
        }

        @Override // defpackage.o84
        public void dispose() {
            synchronized (this) {
                this.V1 = null;
            }
            this.X1.cancel();
            this.U1.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.U1.isDisposed();
        }

        @Override // defpackage.oof
        public void onComplete() {
            U u;
            synchronized (this) {
                u = this.V1;
                this.V1 = null;
            }
            if (u != null) {
                this.L1.offer(u);
                this.N1 = true;
                if (enter()) {
                    n4d.drainMaxLoop(this.L1, this.K1, false, this, this);
                }
                this.U1.dispose();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            synchronized (this) {
                this.V1 = null;
            }
            this.K1.onError(t);
            this.U1.dispose();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            synchronized (this) {
                try {
                    U u = this.V1;
                    if (u == null) {
                        return;
                    }
                    u.add(t);
                    if (u.size() < this.S1) {
                        return;
                    }
                    this.V1 = null;
                    this.Y1++;
                    if (this.T1) {
                        this.W1.dispose();
                    }
                    b(u, false, this);
                    try {
                        U u2 = this.P1.get();
                        Objects.requireNonNull(u2, "The supplied buffer is null");
                        U u3 = u2;
                        synchronized (this) {
                            this.V1 = u3;
                            this.Z1++;
                        }
                        if (this.T1) {
                            e6e.c cVar = this.U1;
                            long j = this.Q1;
                            this.W1 = cVar.schedulePeriodically(this, j, j, this.R1);
                        }
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        cancel();
                        this.K1.onError(th);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.X1, s)) {
                this.X1 = s;
                try {
                    U u = this.P1.get();
                    Objects.requireNonNull(u, "The supplied buffer is null");
                    this.V1 = u;
                    this.K1.onSubscribe(this);
                    e6e.c cVar = this.U1;
                    long j = this.Q1;
                    this.W1 = cVar.schedulePeriodically(this, j, j, this.R1);
                    s.request(Long.MAX_VALUE);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    this.U1.dispose();
                    s.cancel();
                    os4.error(th, this.K1);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            requested(n);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                U u = this.P1.get();
                Objects.requireNonNull(u, "The supplied buffer is null");
                U u2 = u;
                synchronized (this) {
                    U u3 = this.V1;
                    if (u3 != null && this.Y1 == this.Z1) {
                        this.V1 = u2;
                        b(u3, false, this);
                    }
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                cancel();
                this.K1.onError(th);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean accept(oof<? super U> a, U v) {
            a.onNext(v);
            return true;
        }
    }

    public static final class b<T, U extends Collection<? super T>> extends r4d<T, U, U> implements vof, Runnable, o84 {
        public final sqf<U> P1;
        public final long Q1;
        public final TimeUnit R1;
        public final e6e S1;
        public vof T1;
        public U U1;
        public final AtomicReference<o84> V1;

        public b(oof<? super U> actual, sqf<U> bufferSupplier, long timespan, TimeUnit unit, e6e scheduler) {
            super(actual, new dla());
            this.V1 = new AtomicReference<>();
            this.P1 = bufferSupplier;
            this.Q1 = timespan;
            this.R1 = unit;
            this.S1 = scheduler;
        }

        @Override // defpackage.r4d, defpackage.l4d
        public /* bridge */ /* synthetic */ boolean accept(oof a, Object v) {
            return accept((oof<? super Collection>) a, (Collection) v);
        }

        @Override // defpackage.vof
        public void cancel() {
            this.M1 = true;
            this.T1.cancel();
            c94.dispose(this.V1);
        }

        @Override // defpackage.o84
        public void dispose() {
            cancel();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.V1.get() == c94.DISPOSED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            c94.dispose(this.V1);
            synchronized (this) {
                try {
                    U u = this.U1;
                    if (u == null) {
                        return;
                    }
                    this.U1 = null;
                    this.L1.offer(u);
                    this.N1 = true;
                    if (enter()) {
                        n4d.drainMaxLoop(this.L1, this.K1, false, null, this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            c94.dispose(this.V1);
            synchronized (this) {
                this.U1 = null;
            }
            this.K1.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            synchronized (this) {
                try {
                    U u = this.U1;
                    if (u != null) {
                        u.add(t);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.T1, s)) {
                this.T1 = s;
                try {
                    U u = this.P1.get();
                    Objects.requireNonNull(u, "The supplied buffer is null");
                    this.U1 = u;
                    this.K1.onSubscribe(this);
                    if (this.M1) {
                        return;
                    }
                    s.request(Long.MAX_VALUE);
                    e6e e6eVar = this.S1;
                    long j = this.Q1;
                    o84 o84VarSchedulePeriodicallyDirect = e6eVar.schedulePeriodicallyDirect(this, j, j, this.R1);
                    if (fra.a(this.V1, null, o84VarSchedulePeriodicallyDirect)) {
                        return;
                    }
                    o84VarSchedulePeriodicallyDirect.dispose();
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    cancel();
                    os4.error(th, this.K1);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            requested(n);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                U u = this.P1.get();
                Objects.requireNonNull(u, "The supplied buffer is null");
                U u2 = u;
                synchronized (this) {
                    try {
                        U u3 = this.U1;
                        if (u3 == null) {
                            return;
                        }
                        this.U1 = u2;
                        a(u3, false, this);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                cancel();
                this.K1.onError(th2);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public boolean accept(oof<? super U> oofVar, U u) {
            this.K1.onNext((Object) u);
            return true;
        }
    }

    public static final class c<T, U extends Collection<? super T>> extends r4d<T, U, U> implements vof, Runnable {
        public final sqf<U> P1;
        public final long Q1;
        public final long R1;
        public final TimeUnit S1;
        public final e6e.c T1;
        public final List<U> U1;
        public vof V1;

        public final class a implements Runnable {
            public final U a;

            public a(U buffer) {
                this.a = buffer;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (c.this) {
                    c.this.U1.remove(this.a);
                }
                c cVar = c.this;
                cVar.b(this.a, false, cVar.T1);
            }
        }

        public c(oof<? super U> actual, sqf<U> bufferSupplier, long timespan, long timeskip, TimeUnit unit, e6e.c w) {
            super(actual, new dla());
            this.P1 = bufferSupplier;
            this.Q1 = timespan;
            this.R1 = timeskip;
            this.S1 = unit;
            this.T1 = w;
            this.U1 = new LinkedList();
        }

        @Override // defpackage.r4d, defpackage.l4d
        public /* bridge */ /* synthetic */ boolean accept(oof a2, Object v) {
            return accept((oof<? super Collection>) a2, (Collection) v);
        }

        @Override // defpackage.vof
        public void cancel() {
            this.M1 = true;
            this.V1.cancel();
            this.T1.dispose();
            d();
        }

        public void d() {
            synchronized (this) {
                this.U1.clear();
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
        public void onComplete() {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.U1);
                this.U1.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.L1.offer((U) ((Collection) it.next()));
            }
            this.N1 = true;
            if (enter()) {
                n4d.drainMaxLoop(this.L1, this.K1, false, this.T1, this);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.N1 = true;
            this.T1.dispose();
            d();
            this.K1.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            synchronized (this) {
                try {
                    Iterator<U> it = this.U1.iterator();
                    while (it.hasNext()) {
                        it.next().add(t);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.V1, s)) {
                this.V1 = s;
                try {
                    U u = this.P1.get();
                    Objects.requireNonNull(u, "The supplied buffer is null");
                    U u2 = u;
                    this.U1.add(u2);
                    this.K1.onSubscribe(this);
                    s.request(Long.MAX_VALUE);
                    e6e.c cVar = this.T1;
                    long j = this.R1;
                    cVar.schedulePeriodically(this, j, j, this.S1);
                    this.T1.schedule(new a(u2), this.Q1, this.S1);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    this.T1.dispose();
                    s.cancel();
                    os4.error(th, this.K1);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            requested(n);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.M1) {
                return;
            }
            try {
                U u = this.P1.get();
                Objects.requireNonNull(u, "The supplied buffer is null");
                U u2 = u;
                synchronized (this) {
                    try {
                        if (this.M1) {
                            return;
                        }
                        this.U1.add(u2);
                        this.T1.schedule(new a(u2), this.Q1, this.S1);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                cancel();
                this.K1.onError(th2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean accept(oof<? super U> a2, U v) {
            a2.onNext(v);
            return true;
        }
    }

    public tx5(vw5<T> source, long timespan, long timeskip, TimeUnit unit, e6e scheduler, sqf<U> bufferSupplier, int maxSize, boolean restartTimerOnMaxSize) {
        super(source);
        this.c = timespan;
        this.d = timeskip;
        this.e = unit;
        this.f = scheduler;
        this.m = bufferSupplier;
        this.C = maxSize;
        this.F = restartTimerOnMaxSize;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super U> s) {
        if (this.c == this.d && this.C == Integer.MAX_VALUE) {
            this.b.subscribe((u76) new b(new wie(s), this.m, this.c, this.e, this.f));
            return;
        }
        e6e.c cVarCreateWorker = this.f.createWorker();
        if (this.c == this.d) {
            this.b.subscribe((u76) new a(new wie(s), this.m, this.c, this.e, this.C, this.F, cVarCreateWorker));
        } else {
            this.b.subscribe((u76) new c(new wie(s), this.m, this.c, this.d, this.e, cVarCreateWorker));
        }
    }
}
