package defpackage;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class d8b<T, U> extends w3<T, U> {
    public final im6<? super T, ? extends deb<? extends U>> b;
    public final boolean c;
    public final int d;
    public final int e;

    public static final class a<T, U> extends AtomicReference<o84> implements wgb<U> {
        private static final long serialVersionUID = -4606175640614850599L;
        public final long a;
        public final b<T, U> b;
        public volatile boolean c;
        public volatile exe<U> d;
        public int e;

        public a(b<T, U> parent, long id) {
            this.a = id;
            this.b = parent;
        }

        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.c = true;
            this.b.d();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.b.C.tryAddThrowableOrReport(t)) {
                b<T, U> bVar = this.b;
                if (!bVar.c) {
                    bVar.c();
                }
                this.c = true;
                this.b.d();
            }
        }

        @Override // defpackage.wgb
        public void onNext(U t) {
            if (this.e == 0) {
                this.b.i(t, this);
            } else {
                this.b.d();
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this, d) && (d instanceof j4d)) {
                j4d j4dVar = (j4d) d;
                int iRequestFusion = j4dVar.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.e = iRequestFusion;
                    this.d = j4dVar;
                    this.c = true;
                    this.b.d();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.e = iRequestFusion;
                    this.d = j4dVar;
                }
            }
        }
    }

    public static final class b<T, U> extends AtomicInteger implements o84, wgb<T> {
        public static final a<?, ?>[] Y = new a[0];
        public static final a<?, ?>[] Z = new a[0];
        private static final long serialVersionUID = -2117620485640801370L;
        public final mb0 C = new mb0();
        public volatile boolean F;
        public final AtomicReference<a<?, ?>[]> H;
        public o84 L;
        public long M;
        public int N;
        public Queue<deb<? extends U>> Q;
        public int X;
        public final wgb<? super U> a;
        public final im6<? super T, ? extends deb<? extends U>> b;
        public final boolean c;
        public final int d;
        public final int e;
        public volatile ywe<U> f;
        public volatile boolean m;

        public b(wgb<? super U> actual, im6<? super T, ? extends deb<? extends U>> mapper, boolean delayErrors, int maxConcurrency, int bufferSize) {
            this.a = actual;
            this.b = mapper;
            this.c = delayErrors;
            this.d = maxConcurrency;
            this.e = bufferSize;
            if (maxConcurrency != Integer.MAX_VALUE) {
                this.Q = new ArrayDeque(maxConcurrency);
            }
            this.H = new AtomicReference<>(Y);
        }

        public boolean a(a<T, U> inner) {
            a<?, ?>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = this.H.get();
                if (aVarArr == Z) {
                    inner.dispose();
                    return false;
                }
                int length = aVarArr.length;
                aVarArr2 = new a[length + 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                aVarArr2[length] = inner;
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
            this.C.tryTerminateConsumer(this.a);
            return true;
        }

        public boolean c() {
            this.L.dispose();
            AtomicReference<a<?, ?>[]> atomicReference = this.H;
            a<?, ?>[] aVarArr = Z;
            a<?, ?>[] andSet = atomicReference.getAndSet(aVarArr);
            if (andSet == aVarArr) {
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

        @Override // defpackage.o84
        public void dispose() {
            this.F = true;
            if (c()) {
                this.C.tryTerminateAndReport();
            }
        }

        /* JADX WARN: Code duplicated, block: B:104:0x00c5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:67:0x00c4 A[PHI: r4
          0x00c4: PHI (r4v6 int) = (r4v4 int), (r4v7 int) binds: [B:57:0x00aa, B:66:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Multi-variable type inference failed */
        public void e() {
            int size;
            boolean z;
            wgb<? super U> wgbVar = this.a;
            int iAddAndGet = 1;
            while (!b()) {
                ywe<U> yweVar = this.f;
                int i = 0;
                if (yweVar != null) {
                    while (!b()) {
                        U uPoll = yweVar.poll();
                        if (uPoll != null) {
                            wgbVar.onNext(uPoll);
                            i++;
                        }
                    }
                    return;
                }
                if (i == 0) {
                    boolean z2 = this.m;
                    ywe<U> yweVar2 = this.f;
                    a<?, ?>[] aVarArr = this.H.get();
                    int length = aVarArr.length;
                    if (this.d != Integer.MAX_VALUE) {
                        synchronized (this) {
                            size = this.Q.size();
                        }
                    } else {
                        size = 0;
                    }
                    if (z2 && ((yweVar2 == null || yweVar2.isEmpty()) && length == 0 && size == 0)) {
                        this.C.tryTerminateConsumer(this.a);
                        return;
                    }
                    if (length != 0) {
                        int iMin = Math.min(length - 1, this.N);
                        for (int i2 = 0; i2 < length; i2++) {
                            if (b()) {
                                return;
                            }
                            a<T, U> aVar = aVarArr[iMin];
                            exe<U> exeVar = aVar.d;
                            if (exeVar != null) {
                                do {
                                    try {
                                        U uPoll2 = exeVar.poll();
                                        if (uPoll2 == null) {
                                            z = aVar.c;
                                            exe<U> exeVar2 = aVar.d;
                                            if (z && (exeVar2 == null || exeVar2.isEmpty())) {
                                                f(aVar);
                                                i++;
                                            }
                                            iMin++;
                                            if (iMin == length) {
                                                iMin = 0;
                                            }
                                        } else {
                                            wgbVar.onNext(uPoll2);
                                        }
                                    } catch (Throwable th) {
                                        fz4.throwIfFatal(th);
                                        aVar.dispose();
                                        this.C.tryAddThrowableOrReport(th);
                                        if (b()) {
                                            return;
                                        }
                                        f(aVar);
                                        i++;
                                        iMin++;
                                        if (iMin == length) {
                                        }
                                    }
                                } while (!b());
                                return;
                            }
                            z = aVar.c;
                            exe<U> exeVar3 = aVar.d;
                            if (z) {
                                f(aVar);
                                i++;
                            }
                            iMin++;
                            if (iMin == length) {
                                iMin = 0;
                            }
                        }
                        this.N = iMin;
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
        public void f(a<T, U> inner) {
            a<?, ?>[] aVarArr;
            a<?, ?>[] aVarArr2;
            do {
                aVarArr = this.H.get();
                int length = aVarArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (aVarArr[i] == inner) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    aVarArr2 = Y;
                } else {
                    a<?, ?>[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                    System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                    aVarArr2 = aVarArr3;
                }
            } while (!fra.a(this.H, aVarArr, aVarArr2));
        }

        public void g(deb<? extends U> p) {
            boolean z;
            while (p instanceof sqf) {
                if (!j((sqf) p) || this.d == Integer.MAX_VALUE) {
                    return;
                }
                synchronized (this) {
                    try {
                        p = this.Q.poll();
                        if (p == null) {
                            z = true;
                            this.X--;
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
                p.subscribe(aVar);
            }
        }

        public void h(int innerCompleted) {
            while (true) {
                int i = innerCompleted - 1;
                if (innerCompleted == 0) {
                    return;
                }
                synchronized (this) {
                    try {
                        deb<? extends U> debVarPoll = this.Q.poll();
                        if (debVarPoll == null) {
                            this.X--;
                        } else {
                            g(debVarPoll);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                innerCompleted = i;
            }
        }

        public void i(U value, a<T, U> inner) {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.a.onNext(value);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                exe tcfVar = inner.d;
                if (tcfVar == null) {
                    tcfVar = new tcf(this.e);
                    inner.d = tcfVar;
                }
                tcfVar.offer(value);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            e();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.F;
        }

        public boolean j(sqf<? extends U> value) {
            try {
                U u = value.get();
                if (u == null) {
                    return true;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.a.onNext(u);
                    if (decrementAndGet() == 0) {
                        return true;
                    }
                } else {
                    ywe<U> tcfVar = this.f;
                    if (tcfVar == null) {
                        tcfVar = this.d == Integer.MAX_VALUE ? new tcf<>(this.e) : new rcf<>(this.d);
                        this.f = tcfVar;
                    }
                    tcfVar.offer(u);
                    if (getAndIncrement() != 0) {
                        return false;
                    }
                }
                e();
                return true;
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.C.tryAddThrowableOrReport(th);
                d();
                return true;
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.m) {
                return;
            }
            this.m = true;
            d();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.m) {
                dxd.onError(t);
            } else if (this.C.tryAddThrowableOrReport(t)) {
                this.m = true;
                d();
            }
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.m) {
                return;
            }
            try {
                deb<? extends U> debVarApply = this.b.apply(t);
                Objects.requireNonNull(debVarApply, "The mapper returned a null ObservableSource");
                deb<? extends U> debVar = debVarApply;
                if (this.d != Integer.MAX_VALUE) {
                    synchronized (this) {
                        try {
                            int i = this.X;
                            if (i == this.d) {
                                this.Q.offer(debVar);
                                return;
                            }
                            this.X = i + 1;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                g(debVar);
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                this.L.dispose();
                onError(th2);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.L, d)) {
                this.L = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public d8b(deb<T> source, im6<? super T, ? extends deb<? extends U>> mapper, boolean delayErrors, int maxConcurrency, int bufferSize) {
        super(source);
        this.b = mapper;
        this.c = delayErrors;
        this.d = maxConcurrency;
        this.e = bufferSize;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super U> t) {
        if (cdb.tryScalarXMapSubscribe(this.a, t, this.b)) {
            return;
        }
        this.a.subscribe(new b(t, this.b, this.c, this.d, this.e));
    }
}
