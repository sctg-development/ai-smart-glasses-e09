package defpackage;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class c8b<T, U> extends x3<T, U> {
    public final fm6<? super T, ? extends eeb<? extends U>> b;
    public final boolean c;
    public final int d;
    public final int e;

    public static final class a<T, U> extends AtomicReference<p84> implements vgb<U> {
        private static final long serialVersionUID = -4606175640614850599L;
        public final long a;
        public final b<T, U> b;
        public volatile boolean c;
        public volatile fxe<U> d;
        public int e;

        public a(b<T, U> bVar, long j) {
            this.a = j;
            this.b = bVar;
        }

        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.c = true;
            this.b.d();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (!this.b.C.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            b<T, U> bVar = this.b;
            if (!bVar.c) {
                bVar.c();
            }
            this.c = true;
            this.b.d();
        }

        @Override // defpackage.vgb
        public void onNext(U u) {
            if (this.e == 0) {
                this.b.i(u, this);
            } else {
                this.b.d();
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.setOnce(this, p84Var) && (p84Var instanceof k4d)) {
                k4d k4dVar = (k4d) p84Var;
                int iRequestFusion = k4dVar.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.e = iRequestFusion;
                    this.d = k4dVar;
                    this.c = true;
                    this.b.d();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.e = iRequestFusion;
                    this.d = k4dVar;
                }
            }
        }
    }

    public static final class b<T, U> extends AtomicInteger implements p84, vgb<T> {
        public static final a<?, ?>[] Z = new a[0];
        public static final a<?, ?>[] g1 = new a[0];
        private static final long serialVersionUID = -2117620485640801370L;
        public final nb0 C = new nb0();
        public volatile boolean F;
        public final AtomicReference<a<?, ?>[]> H;
        public p84 L;
        public long M;
        public long N;
        public int Q;
        public Queue<eeb<? extends U>> X;
        public int Y;
        public final vgb<? super U> a;
        public final fm6<? super T, ? extends eeb<? extends U>> b;
        public final boolean c;
        public final int d;
        public final int e;
        public volatile zwe<U> f;
        public volatile boolean m;

        public b(vgb<? super U> vgbVar, fm6<? super T, ? extends eeb<? extends U>> fm6Var, boolean z, int i, int i2) {
            this.a = vgbVar;
            this.b = fm6Var;
            this.c = z;
            this.d = i;
            this.e = i2;
            if (i != Integer.MAX_VALUE) {
                this.X = new ArrayDeque(i);
            }
            this.H = new AtomicReference<>(Z);
        }

        public boolean a(a<T, U> aVar) {
            a<?, ?>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = this.H.get();
                if (aVarArr == g1) {
                    aVar.dispose();
                    return false;
                }
                int length = aVarArr.length;
                aVarArr2 = new a[length + 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                aVarArr2[length] = aVar;
            } while (!fra.a(this.H, aVarArr, aVarArr2));
            return true;
        }

        public boolean b() {
            if (this.F) {
                return true;
            }
            Throwable th = this.C.get();
            if (this.c || th == null) {
                return false;
            }
            c();
            Throwable thTerminate = this.C.terminate();
            if (thTerminate != az4.a) {
                this.a.onError(thTerminate);
            }
            return true;
        }

        public boolean c() {
            a<?, ?>[] andSet;
            this.L.dispose();
            a<?, ?>[] aVarArr = this.H.get();
            a<?, ?>[] aVarArr2 = g1;
            if (aVarArr == aVarArr2 || (andSet = this.H.getAndSet(aVarArr2)) == aVarArr2) {
                return false;
            }
            for (a<?, ?> aVar : andSet) {
                aVar.dispose();
            }
            return true;
        }

        public void d() {
            if (getAndIncrement() == 0) {
                e();
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            Throwable thTerminate;
            if (this.F) {
                return;
            }
            this.F = true;
            if (!c() || (thTerminate = this.C.terminate()) == null || thTerminate == az4.a) {
                return;
            }
            exd.onError(thTerminate);
        }

        /* JADX WARN: Code duplicated, block: B:113:0x00f5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:128:0x00fd A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:87:0x00f6  */
        /* JADX WARN: Code duplicated, block: B:90:0x00fc A[PHI: r4
          0x00fc: PHI (r4v6 int) = (r4v4 int), (r4v7 int) binds: [B:77:0x00db, B:89:0x00fa] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Multi-variable type inference failed */
        public void e() {
            int size;
            boolean z;
            vgb<? super U> vgbVar = this.a;
            int iAddAndGet = 1;
            while (!b()) {
                zwe<U> zweVar = this.f;
                int i = 0;
                if (zweVar != null) {
                    while (!b()) {
                        U uPoll = zweVar.poll();
                        if (uPoll != null) {
                            vgbVar.onNext(uPoll);
                            i++;
                        }
                    }
                    return;
                }
                if (i == 0) {
                    boolean z2 = this.m;
                    zwe<U> zweVar2 = this.f;
                    a<?, ?>[] aVarArr = this.H.get();
                    int length = aVarArr.length;
                    if (this.d != Integer.MAX_VALUE) {
                        synchronized (this) {
                            size = this.X.size();
                        }
                    } else {
                        size = 0;
                    }
                    if (z2 && ((zweVar2 == null || zweVar2.isEmpty()) && length == 0 && size == 0)) {
                        Throwable thTerminate = this.C.terminate();
                        if (thTerminate != az4.a) {
                            if (thTerminate == null) {
                                vgbVar.onComplete();
                                return;
                            } else {
                                vgbVar.onError(thTerminate);
                                return;
                            }
                        }
                        return;
                    }
                    if (length != 0) {
                        long j = this.N;
                        int i2 = this.Q;
                        if (length <= i2 || aVarArr[i2].a != j) {
                            if (length <= i2) {
                                i2 = 0;
                            }
                            for (int i3 = 0; i3 < length && aVarArr[i2].a != j; i3++) {
                                i2++;
                                if (i2 == length) {
                                    i2 = 0;
                                }
                            }
                            this.Q = i2;
                            this.N = aVarArr[i2].a;
                        }
                        for (int i4 = 0; i4 < length; i4++) {
                            if (b()) {
                                return;
                            }
                            a<T, U> aVar = aVarArr[i2];
                            fxe<U> fxeVar = aVar.d;
                            if (fxeVar != null) {
                                do {
                                    try {
                                        U uPoll2 = fxeVar.poll();
                                        if (uPoll2 == null) {
                                            z = aVar.c;
                                            fxe<U> fxeVar2 = aVar.d;
                                            if (z && (fxeVar2 == null || fxeVar2.isEmpty())) {
                                                f(aVar);
                                                if (b()) {
                                                    return;
                                                } else {
                                                    i++;
                                                }
                                            }
                                            i2++;
                                            if (i2 == length) {
                                                i2 = 0;
                                            }
                                        } else {
                                            vgbVar.onNext(uPoll2);
                                        }
                                    } catch (Throwable th) {
                                        ez4.throwIfFatal(th);
                                        aVar.dispose();
                                        this.C.addThrowable(th);
                                        if (b()) {
                                            return;
                                        }
                                        f(aVar);
                                        i++;
                                        i2++;
                                        if (i2 == length) {
                                        }
                                    }
                                } while (!b());
                                return;
                            }
                            z = aVar.c;
                            fxe<U> fxeVar3 = aVar.d;
                            if (z) {
                                f(aVar);
                                if (b()) {
                                    return;
                                } else {
                                    i++;
                                }
                            }
                            i2++;
                            if (i2 == length) {
                                i2 = 0;
                            }
                        }
                        this.Q = i2;
                        this.N = aVarArr[i2].a;
                    }
                    if (i == 0) {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else if (this.d != Integer.MAX_VALUE) {
                        h(i);
                    }
                } else if (this.d != Integer.MAX_VALUE) {
                    h(i);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void f(a<T, U> aVar) {
            a<?, ?>[] aVarArr;
            a<?, ?>[] aVarArr2;
            do {
                aVarArr = this.H.get();
                int length = aVarArr.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (aVarArr[i] == aVar) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    aVarArr2 = Z;
                } else {
                    a<?, ?>[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                    System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                    aVarArr2 = aVarArr3;
                }
            } while (!fra.a(this.H, aVarArr, aVarArr2));
        }

        public void g(eeb<? extends U> eebVar) {
            boolean z;
            while (eebVar instanceof Callable) {
                if (!j((Callable) eebVar) || this.d == Integer.MAX_VALUE) {
                    return;
                }
                synchronized (this) {
                    try {
                        eebVar = this.X.poll();
                        if (eebVar == null) {
                            z = true;
                            this.Y--;
                        } else {
                            z = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    d();
                    return;
                }
            }
            long j = this.M;
            this.M = 1 + j;
            a<T, U> aVar = new a<>(this, j);
            if (a(aVar)) {
                eebVar.subscribe(aVar);
            }
        }

        public void h(int i) {
            while (true) {
                int i2 = i - 1;
                if (i == 0) {
                    return;
                }
                synchronized (this) {
                    try {
                        eeb<? extends U> eebVarPoll = this.X.poll();
                        if (eebVarPoll == null) {
                            this.Y--;
                        } else {
                            g(eebVarPoll);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                i = i2;
            }
        }

        public void i(U u, a<T, U> aVar) {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.a.onNext(u);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                fxe ucfVar = aVar.d;
                if (ucfVar == null) {
                    ucfVar = new ucf(this.e);
                    aVar.d = ucfVar;
                }
                ucfVar.offer(u);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            e();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.F;
        }

        public boolean j(Callable<? extends U> callable) {
            try {
                U uCall = callable.call();
                if (uCall == null) {
                    return true;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.a.onNext(uCall);
                    if (decrementAndGet() == 0) {
                        return true;
                    }
                } else {
                    zwe<U> ucfVar = this.f;
                    if (ucfVar == null) {
                        ucfVar = this.d == Integer.MAX_VALUE ? new ucf<>(this.e) : new scf<>(this.d);
                        this.f = ucfVar;
                    }
                    if (!ucfVar.offer(uCall)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return true;
                    }
                    if (getAndIncrement() != 0) {
                        return false;
                    }
                }
                e();
                return true;
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.C.addThrowable(th);
                d();
                return true;
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.m) {
                return;
            }
            this.m = true;
            d();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.m) {
                exd.onError(th);
            } else if (!this.C.addThrowable(th)) {
                exd.onError(th);
            } else {
                this.m = true;
                d();
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.m) {
                return;
            }
            try {
                eeb<? extends U> eebVar = (eeb) d3b.requireNonNull(this.b.apply(t), "The mapper returned a null ObservableSource");
                if (this.d != Integer.MAX_VALUE) {
                    synchronized (this) {
                        try {
                            int i = this.Y;
                            if (i == this.d) {
                                this.X.offer(eebVar);
                                return;
                            }
                            this.Y = i + 1;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                g(eebVar);
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.L.dispose();
                onError(th2);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.L, p84Var)) {
                this.L = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public c8b(eeb<T> eebVar, fm6<? super T, ? extends eeb<? extends U>> fm6Var, boolean z, int i, int i2) {
        super(eebVar);
        this.b = fm6Var;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super U> vgbVar) {
        if (bdb.tryScalarXMapSubscribe(this.a, vgbVar, this.b)) {
            return;
        }
        this.a.subscribe(new b(vgbVar, this.b, this.c, this.d, this.e));
    }
}
