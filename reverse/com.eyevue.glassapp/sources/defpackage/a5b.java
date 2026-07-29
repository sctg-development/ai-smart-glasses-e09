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
public final class a5b<T, U extends Collection<? super T>> extends x3<T, U> {
    public final boolean C;
    public final long b;
    public final long c;
    public final TimeUnit d;
    public final d6e e;
    public final Callable<U> f;
    public final int m;

    public static final class a<T, U extends Collection<? super T>> extends q4d<T, U, U> implements Runnable, p84 {
        public final long A1;
        public final TimeUnit B1;
        public final int C1;
        public final boolean D1;
        public final d6e.c E1;
        public U F1;
        public p84 G1;
        public p84 H1;
        public long I1;
        public long J1;
        public final Callable<U> z1;

        public a(vgb<? super U> vgbVar, Callable<U> callable, long j, TimeUnit timeUnit, int i, boolean z, d6e.c cVar) {
            super(vgbVar, new cla());
            this.z1 = callable;
            this.A1 = j;
            this.B1 = timeUnit;
            this.C1 = i;
            this.D1 = z;
            this.E1 = cVar;
        }

        @Override // defpackage.q4d, defpackage.vbb
        public /* bridge */ /* synthetic */ void accept(vgb vgbVar, Object obj) {
            accept((vgb<? super Collection>) vgbVar, (Collection) obj);
        }

        @Override // defpackage.p84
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

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.w1;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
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
                    o4d.drainLoop(this.v1, this.u1, false, this, this);
                }
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            synchronized (this) {
                this.F1 = null;
            }
            this.u1.onError(th);
            this.E1.dispose();
        }

        @Override // defpackage.vgb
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
                        U u2 = (U) d3b.requireNonNull(this.z1.call(), "The buffer supplied is null");
                        synchronized (this) {
                            this.F1 = u2;
                            this.J1++;
                        }
                        if (this.D1) {
                            d6e.c cVar = this.E1;
                            long j = this.A1;
                            this.G1 = cVar.schedulePeriodically(this, j, j, this.B1);
                        }
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        this.u1.onError(th);
                        dispose();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.H1, p84Var)) {
                this.H1 = p84Var;
                try {
                    this.F1 = (U) d3b.requireNonNull(this.z1.call(), "The buffer supplied is null");
                    this.u1.onSubscribe(this);
                    d6e.c cVar = this.E1;
                    long j = this.A1;
                    this.G1 = cVar.schedulePeriodically(this, j, j, this.B1);
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    p84Var.dispose();
                    vr4.error(th, this.u1);
                    this.E1.dispose();
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                U u = (U) d3b.requireNonNull(this.z1.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    U u2 = this.F1;
                    if (u2 != null && this.I1 == this.J1) {
                        this.F1 = u;
                        b(u2, false, this);
                    }
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                dispose();
                this.u1.onError(th);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void accept(vgb<? super U> vgbVar, U u) {
            vgbVar.onNext(u);
        }
    }

    public static final class b<T, U extends Collection<? super T>> extends q4d<T, U, U> implements Runnable, p84 {
        public final long A1;
        public final TimeUnit B1;
        public final d6e C1;
        public p84 D1;
        public U E1;
        public final AtomicReference<p84> F1;
        public final Callable<U> z1;

        public b(vgb<? super U> vgbVar, Callable<U> callable, long j, TimeUnit timeUnit, d6e d6eVar) {
            super(vgbVar, new cla());
            this.F1 = new AtomicReference<>();
            this.z1 = callable;
            this.A1 = j;
            this.B1 = timeUnit;
            this.C1 = d6eVar;
        }

        @Override // defpackage.q4d, defpackage.vbb
        public /* bridge */ /* synthetic */ void accept(vgb vgbVar, Object obj) {
            accept((vgb<? super Collection>) vgbVar, (Collection) obj);
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this.F1);
            this.D1.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.F1.get() == d94.DISPOSED;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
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
                    o4d.drainLoop(this.v1, this.u1, false, null, this);
                }
            }
            d94.dispose(this.F1);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            synchronized (this) {
                this.E1 = null;
            }
            this.u1.onError(th);
            d94.dispose(this.F1);
        }

        @Override // defpackage.vgb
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

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.D1, p84Var)) {
                this.D1 = p84Var;
                try {
                    this.E1 = (U) d3b.requireNonNull(this.z1.call(), "The buffer supplied is null");
                    this.u1.onSubscribe(this);
                    if (this.w1) {
                        return;
                    }
                    d6e d6eVar = this.C1;
                    long j = this.A1;
                    p84 p84VarSchedulePeriodicallyDirect = d6eVar.schedulePeriodicallyDirect(this, j, j, this.B1);
                    if (fra.a(this.F1, null, p84VarSchedulePeriodicallyDirect)) {
                        return;
                    }
                    p84VarSchedulePeriodicallyDirect.dispose();
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    dispose();
                    vr4.error(th, this.u1);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            U u;
            try {
                U u2 = (U) d3b.requireNonNull(this.z1.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    try {
                        u = this.E1;
                        if (u != null) {
                            this.E1 = u2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (u == null) {
                    d94.dispose(this.F1);
                } else {
                    a(u, false, this);
                }
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.u1.onError(th2);
                dispose();
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public void accept(vgb<? super U> vgbVar, U u) {
            this.u1.onNext((Object) u);
        }
    }

    public static final class c<T, U extends Collection<? super T>> extends q4d<T, U, U> implements Runnable, p84 {
        public final long A1;
        public final long B1;
        public final TimeUnit C1;
        public final d6e.c D1;
        public final List<U> E1;
        public p84 F1;
        public final Callable<U> z1;

        public final class a implements Runnable {
            public final U a;

            public a(U u) {
                this.a = u;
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

            public b(U u) {
                this.a = u;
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

        public c(vgb<? super U> vgbVar, Callable<U> callable, long j, long j2, TimeUnit timeUnit, d6e.c cVar) {
            super(vgbVar, new cla());
            this.z1 = callable;
            this.A1 = j;
            this.B1 = j2;
            this.C1 = timeUnit;
            this.D1 = cVar;
            this.E1 = new LinkedList();
        }

        @Override // defpackage.q4d, defpackage.vbb
        public /* bridge */ /* synthetic */ void accept(vgb vgbVar, Object obj) {
            accept((vgb<? super Collection>) vgbVar, (Collection) obj);
        }

        @Override // defpackage.p84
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

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.w1;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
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
                o4d.drainLoop(this.v1, this.u1, false, this.D1, this);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.x1 = true;
            e();
            this.u1.onError(th);
            this.D1.dispose();
        }

        @Override // defpackage.vgb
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

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.F1, p84Var)) {
                this.F1 = p84Var;
                try {
                    Collection collection = (Collection) d3b.requireNonNull(this.z1.call(), "The buffer supplied is null");
                    this.E1.add((U) collection);
                    this.u1.onSubscribe(this);
                    d6e.c cVar = this.D1;
                    long j = this.B1;
                    cVar.schedulePeriodically(this, j, j, this.C1);
                    this.D1.schedule(new b(collection), this.A1, this.C1);
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    p84Var.dispose();
                    vr4.error(th, this.u1);
                    this.D1.dispose();
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public void run() {
            if (this.w1) {
                return;
            }
            try {
                Collection collection = (Collection) d3b.requireNonNull(this.z1.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    try {
                        if (this.w1) {
                            return;
                        }
                        this.E1.add((U) collection);
                        this.D1.schedule(new a(collection), this.A1, this.C1);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.u1.onError(th2);
                dispose();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void accept(vgb<? super U> vgbVar, U u) {
            vgbVar.onNext(u);
        }
    }

    public a5b(eeb<T> eebVar, long j, long j2, TimeUnit timeUnit, d6e d6eVar, Callable<U> callable, int i, boolean z) {
        super(eebVar);
        this.b = j;
        this.c = j2;
        this.d = timeUnit;
        this.e = d6eVar;
        this.f = callable;
        this.m = i;
        this.C = z;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super U> vgbVar) {
        if (this.b == this.c && this.m == Integer.MAX_VALUE) {
            this.a.subscribe(new b(new pie(vgbVar), this.f, this.b, this.d, this.e));
            return;
        }
        d6e.c cVarCreateWorker = this.e.createWorker();
        if (this.b == this.c) {
            this.a.subscribe(new a(new pie(vgbVar), this.f, this.b, this.d, this.m, this.C, cVarCreateWorker));
        } else {
            this.a.subscribe(new c(new pie(vgbVar), this.f, this.b, this.c, this.d, cVarCreateWorker));
        }
    }
}
