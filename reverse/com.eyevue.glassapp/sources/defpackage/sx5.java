package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class sx5<T, U extends Collection<? super T>> extends n1<T, U> {
    public final int C;
    public final boolean F;
    public final long c;
    public final long d;
    public final TimeUnit e;
    public final d6e f;
    public final Callable<U> m;

    public static final class a<T, U extends Collection<? super T>> extends s4d<T, U, U> implements vof, Runnable, p84 {
        public final Callable<U> P1;
        public final long Q1;
        public final TimeUnit R1;
        public final int S1;
        public final boolean T1;
        public final d6e.c U1;
        public U V1;
        public p84 W1;
        public vof X1;
        public long Y1;
        public long Z1;

        public a(oof<? super U> oofVar, Callable<U> callable, long j, TimeUnit timeUnit, int i, boolean z, d6e.c cVar) {
            super(oofVar, new cla());
            this.P1 = callable;
            this.Q1 = j;
            this.R1 = timeUnit;
            this.S1 = i;
            this.T1 = z;
            this.U1 = cVar;
        }

        @Override // defpackage.s4d, defpackage.m4d
        public /* bridge */ /* synthetic */ boolean accept(oof oofVar, Object obj) {
            return accept((oof<? super Collection>) oofVar, (Collection) obj);
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.M1) {
                return;
            }
            this.M1 = true;
            dispose();
        }

        @Override // defpackage.p84
        public void dispose() {
            synchronized (this) {
                this.V1 = null;
            }
            this.X1.cancel();
            this.U1.dispose();
        }

        @Override // defpackage.p84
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
                    o4d.drainMaxLoop(this.L1, this.K1, false, this, this);
                }
                this.U1.dispose();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            synchronized (this) {
                this.V1 = null;
            }
            this.K1.onError(th);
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
                        U u2 = (U) d3b.requireNonNull(this.P1.call(), "The supplied buffer is null");
                        synchronized (this) {
                            this.V1 = u2;
                            this.Z1++;
                        }
                        if (this.T1) {
                            d6e.c cVar = this.U1;
                            long j = this.Q1;
                            this.W1 = cVar.schedulePeriodically(this, j, j, this.R1);
                        }
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        cancel();
                        this.K1.onError(th);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.X1, vofVar)) {
                this.X1 = vofVar;
                try {
                    this.V1 = (U) d3b.requireNonNull(this.P1.call(), "The supplied buffer is null");
                    this.K1.onSubscribe(this);
                    d6e.c cVar = this.U1;
                    long j = this.Q1;
                    this.W1 = cVar.schedulePeriodically(this, j, j, this.R1);
                    vofVar.request(Long.MAX_VALUE);
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    this.U1.dispose();
                    vofVar.cancel();
                    ps4.error(th, this.K1);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            requested(j);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                U u = (U) d3b.requireNonNull(this.P1.call(), "The supplied buffer is null");
                synchronized (this) {
                    U u2 = this.V1;
                    if (u2 != null && this.Y1 == this.Z1) {
                        this.V1 = u;
                        b(u2, false, this);
                    }
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                cancel();
                this.K1.onError(th);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean accept(oof<? super U> oofVar, U u) {
            oofVar.onNext(u);
            return true;
        }
    }

    public static final class b<T, U extends Collection<? super T>> extends s4d<T, U, U> implements vof, Runnable, p84 {
        public final Callable<U> P1;
        public final long Q1;
        public final TimeUnit R1;
        public final d6e S1;
        public vof T1;
        public U U1;
        public final AtomicReference<p84> V1;

        public b(oof<? super U> oofVar, Callable<U> callable, long j, TimeUnit timeUnit, d6e d6eVar) {
            super(oofVar, new cla());
            this.V1 = new AtomicReference<>();
            this.P1 = callable;
            this.Q1 = j;
            this.R1 = timeUnit;
            this.S1 = d6eVar;
        }

        @Override // defpackage.s4d, defpackage.m4d
        public /* bridge */ /* synthetic */ boolean accept(oof oofVar, Object obj) {
            return accept((oof<? super Collection>) oofVar, (Collection) obj);
        }

        @Override // defpackage.vof
        public void cancel() {
            this.M1 = true;
            this.T1.cancel();
            d94.dispose(this.V1);
        }

        @Override // defpackage.p84
        public void dispose() {
            cancel();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.V1.get() == d94.DISPOSED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            d94.dispose(this.V1);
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
                        o4d.drainMaxLoop(this.L1, this.K1, false, null, this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            d94.dispose(this.V1);
            synchronized (this) {
                this.U1 = null;
            }
            this.K1.onError(th);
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

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.T1, vofVar)) {
                this.T1 = vofVar;
                try {
                    this.U1 = (U) d3b.requireNonNull(this.P1.call(), "The supplied buffer is null");
                    this.K1.onSubscribe(this);
                    if (this.M1) {
                        return;
                    }
                    vofVar.request(Long.MAX_VALUE);
                    d6e d6eVar = this.S1;
                    long j = this.Q1;
                    p84 p84VarSchedulePeriodicallyDirect = d6eVar.schedulePeriodicallyDirect(this, j, j, this.R1);
                    if (fra.a(this.V1, null, p84VarSchedulePeriodicallyDirect)) {
                        return;
                    }
                    p84VarSchedulePeriodicallyDirect.dispose();
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    cancel();
                    ps4.error(th, this.K1);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            requested(j);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                U u = (U) d3b.requireNonNull(this.P1.call(), "The supplied buffer is null");
                synchronized (this) {
                    try {
                        U u2 = this.U1;
                        if (u2 == null) {
                            return;
                        }
                        this.U1 = u;
                        a(u2, false, this);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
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

    public static final class c<T, U extends Collection<? super T>> extends s4d<T, U, U> implements vof, Runnable {
        public final Callable<U> P1;
        public final long Q1;
        public final long R1;
        public final TimeUnit S1;
        public final d6e.c T1;
        public final List<U> U1;
        public vof V1;

        public final class a implements Runnable {
            public final U a;

            public a(U u) {
                this.a = u;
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

        public c(oof<? super U> oofVar, Callable<U> callable, long j, long j2, TimeUnit timeUnit, d6e.c cVar) {
            super(oofVar, new cla());
            this.P1 = callable;
            this.Q1 = j;
            this.R1 = j2;
            this.S1 = timeUnit;
            this.T1 = cVar;
            this.U1 = new LinkedList();
        }

        @Override // defpackage.s4d, defpackage.m4d
        public /* bridge */ /* synthetic */ boolean accept(oof oofVar, Object obj) {
            return accept((oof<? super Collection>) oofVar, (Collection) obj);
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
                o4d.drainMaxLoop(this.L1, this.K1, false, this.T1, this);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.N1 = true;
            this.T1.dispose();
            d();
            this.K1.onError(th);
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

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.V1, vofVar)) {
                this.V1 = vofVar;
                try {
                    Collection collection = (Collection) d3b.requireNonNull(this.P1.call(), "The supplied buffer is null");
                    this.U1.add((U) collection);
                    this.K1.onSubscribe(this);
                    vofVar.request(Long.MAX_VALUE);
                    d6e.c cVar = this.T1;
                    long j = this.R1;
                    cVar.schedulePeriodically(this, j, j, this.S1);
                    this.T1.schedule(new a(collection), this.Q1, this.S1);
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    this.T1.dispose();
                    vofVar.cancel();
                    ps4.error(th, this.K1);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            requested(j);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public void run() {
            if (this.M1) {
                return;
            }
            try {
                Collection collection = (Collection) d3b.requireNonNull(this.P1.call(), "The supplied buffer is null");
                synchronized (this) {
                    try {
                        if (this.M1) {
                            return;
                        }
                        this.U1.add((U) collection);
                        this.T1.schedule(new a(collection), this.Q1, this.S1);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                cancel();
                this.K1.onError(th2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean accept(oof<? super U> oofVar, U u) {
            oofVar.onNext(u);
            return true;
        }
    }

    public sx5(ww5<T> ww5Var, long j, long j2, TimeUnit timeUnit, d6e d6eVar, Callable<U> callable, int i, boolean z) {
        super(ww5Var);
        this.c = j;
        this.d = j2;
        this.e = timeUnit;
        this.f = d6eVar;
        this.m = callable;
        this.C = i;
        this.F = z;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super U> oofVar) {
        if (this.c == this.d && this.C == Integer.MAX_VALUE) {
            this.b.subscribe((v76) new b(new vie(oofVar), this.m, this.c, this.e, this.f));
            return;
        }
        d6e.c cVarCreateWorker = this.f.createWorker();
        if (this.c == this.d) {
            this.b.subscribe((v76) new a(new vie(oofVar), this.m, this.c, this.e, this.C, this.F, cVarCreateWorker));
        } else {
            this.b.subscribe((v76) new c(new vie(oofVar), this.m, this.c, this.d, this.e, cVarCreateWorker));
        }
    }
}
