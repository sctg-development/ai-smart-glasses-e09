package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class b16<T, U> extends m1<T, U> {
    public final im6<? super T, ? extends p1d<? extends U>> c;
    public final boolean d;
    public final int e;
    public final int f;

    public static final class a<T, U> extends AtomicReference<vof> implements u76<U>, o84 {
        private static final long serialVersionUID = -4606175640614850599L;
        public int C;
        public final long a;
        public final b<T, U> b;
        public final int c;
        public final int d;
        public volatile boolean e;
        public volatile exe<U> f;
        public long m;

        public a(b<T, U> parent, int bufferSize, long id) {
            this.a = id;
            this.b = parent;
            this.d = bufferSize;
            this.c = bufferSize >> 2;
        }

        public void a(long n) {
            if (this.C != 1) {
                long j = this.m + n;
                if (j < this.c) {
                    this.m = j;
                } else {
                    this.m = 0L;
                    get().request(j);
                }
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            bpf.cancel(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get() == bpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.e = true;
            this.b.e();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            lazySet(bpf.CANCELLED);
            this.b.h(this, t);
        }

        @Override // defpackage.oof
        public void onNext(U t) {
            if (this.C != 2) {
                this.b.j(t, this);
            } else {
                this.b.e();
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.setOnce(this, s)) {
                if (s instanceof r5d) {
                    r5d r5dVar = (r5d) s;
                    int iRequestFusion = r5dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.C = iRequestFusion;
                        this.f = r5dVar;
                        this.e = true;
                        this.b.e();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.C = iRequestFusion;
                        this.f = r5dVar;
                    }
                }
                s.request(this.d);
            }
        }
    }

    public static final class b<T, U> extends AtomicInteger implements u76<T>, vof {
        public static final a<?, ?>[] g1 = new a[0];
        public static final a<?, ?>[] h1 = new a[0];
        private static final long serialVersionUID = -2117620485640801370L;
        public final mb0 C = new mb0();
        public volatile boolean F;
        public final AtomicReference<a<?, ?>[]> H;
        public final AtomicLong L;
        public vof M;
        public long N;
        public long Q;
        public int X;
        public int Y;
        public final int Z;
        public final oof<? super U> a;
        public final im6<? super T, ? extends p1d<? extends U>> b;
        public final boolean c;
        public final int d;
        public final int e;
        public volatile ywe<U> f;
        public volatile boolean m;

        public b(oof<? super U> actual, im6<? super T, ? extends p1d<? extends U>> mapper, boolean delayErrors, int maxConcurrency, int bufferSize) {
            AtomicReference<a<?, ?>[]> atomicReference = new AtomicReference<>();
            this.H = atomicReference;
            this.L = new AtomicLong();
            this.a = actual;
            this.b = mapper;
            this.c = delayErrors;
            this.d = maxConcurrency;
            this.e = bufferSize;
            this.Z = Math.max(1, maxConcurrency >> 1);
            atomicReference.lazySet(g1);
        }

        public boolean a(a<T, U> inner) {
            a<?, ?>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = this.H.get();
                if (aVarArr == h1) {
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
                c();
                return true;
            }
            if (this.c || this.C.get() == null) {
                return false;
            }
            c();
            this.C.tryTerminateConsumer(this.a);
            return true;
        }

        public void c() {
            ywe<U> yweVar = this.f;
            if (yweVar != null) {
                yweVar.clear();
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            ywe<U> yweVar;
            if (this.F) {
                return;
            }
            this.F = true;
            this.M.cancel();
            d();
            if (getAndIncrement() != 0 || (yweVar = this.f) == null) {
                return;
            }
            yweVar.clear();
        }

        public void d() {
            AtomicReference<a<?, ?>[]> atomicReference = this.H;
            a<?, ?>[] aVarArr = h1;
            a<?, ?>[] andSet = atomicReference.getAndSet(aVarArr);
            if (andSet != aVarArr) {
                for (a<?, ?> aVar : andSet) {
                    aVar.dispose();
                }
                this.C.tryTerminateAndReport();
            }
        }

        public void e() {
            if (getAndIncrement() == 0) {
                f();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void f() {
            long j;
            long j2;
            long j3;
            boolean z;
            int i;
            int i2;
            long j4;
            long j5;
            oof<? super U> oofVar = this.a;
            int iAddAndGet = 1;
            while (!b()) {
                ywe<U> yweVar = this.f;
                long jAddAndGet = this.L.get();
                boolean z2 = jAddAndGet == Long.MAX_VALUE;
                long j6 = 0;
                if (yweVar != null) {
                    long j7 = 0;
                    j = 0;
                    while (jAddAndGet != 0) {
                        U uPoll = yweVar.poll();
                        if (b()) {
                            return;
                        }
                        if (uPoll == null) {
                            break;
                        }
                        oofVar.onNext(uPoll);
                        j++;
                        j7++;
                        jAddAndGet--;
                    }
                    if (j7 != 0) {
                        jAddAndGet = z2 ? Long.MAX_VALUE : this.L.addAndGet(-j7);
                    }
                } else {
                    j = 0;
                }
                boolean z3 = this.m;
                ywe<U> yweVar2 = this.f;
                a<?, ?>[] aVarArr = this.H.get();
                int length = aVarArr.length;
                if (z3 && ((yweVar2 == null || yweVar2.isEmpty()) && length == 0)) {
                    this.C.tryTerminateConsumer(this.a);
                    return;
                }
                int i3 = iAddAndGet;
                if (length != 0) {
                    long j8 = this.Q;
                    int i4 = this.X;
                    if (length <= i4 || aVarArr[i4].a != j8) {
                        if (length <= i4) {
                            i4 = 0;
                        }
                        for (int i5 = 0; i5 < length && aVarArr[i4].a != j8; i5++) {
                            i4++;
                            if (i4 == length) {
                                i4 = 0;
                            }
                        }
                        this.X = i4;
                        this.Q = aVarArr[i4].a;
                    }
                    int i6 = i4;
                    boolean z4 = false;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= length) {
                            z = z4;
                            break;
                        }
                        if (b()) {
                            return;
                        }
                        a<T, U> aVar = aVarArr[i6];
                        Object obj = null;
                        while (true) {
                            exe<U> exeVar = aVar.f;
                            if (exeVar == null) {
                                i = length;
                                break;
                            }
                            i = length;
                            Object obj2 = obj;
                            long j9 = j6;
                            while (true) {
                                if (jAddAndGet == j6) {
                                    j4 = j6;
                                    break;
                                }
                                if (b()) {
                                    return;
                                }
                                try {
                                    U uPoll2 = exeVar.poll();
                                    if (uPoll2 == null) {
                                        obj2 = uPoll2;
                                        j4 = 0;
                                        break;
                                    } else {
                                        oofVar.onNext(uPoll2);
                                        jAddAndGet--;
                                        j9++;
                                        obj2 = uPoll2;
                                        j6 = 0;
                                    }
                                } catch (Throwable th) {
                                    fz4.throwIfFatal(th);
                                    aVar.dispose();
                                    this.C.tryAddThrowableOrReport(th);
                                    if (!this.c) {
                                        this.M.cancel();
                                    }
                                    if (b()) {
                                        return;
                                    }
                                    i(aVar);
                                    i7++;
                                    i2 = i;
                                    z4 = true;
                                }
                            }
                            if (j9 != j4) {
                                jAddAndGet = !z2 ? this.L.addAndGet(-j9) : Long.MAX_VALUE;
                                aVar.a(j9);
                                j5 = 0;
                            } else {
                                j5 = j4;
                            }
                            if (jAddAndGet == j5 || obj2 == null) {
                                break;
                            }
                            length = i;
                            obj = obj2;
                            j6 = 0;
                        }
                        boolean z5 = aVar.e;
                        exe<U> exeVar2 = aVar.f;
                        if (z5 && (exeVar2 == null || exeVar2.isEmpty())) {
                            i(aVar);
                            if (b()) {
                                return;
                            }
                            j++;
                            z4 = true;
                        }
                        if (jAddAndGet == 0) {
                            z = z4;
                            break;
                        }
                        i6++;
                        i2 = i;
                        if (i6 == i2) {
                            i6 = 0;
                        }
                        i7++;
                        length = i2;
                        j6 = 0;
                    }
                    this.X = i6;
                    this.Q = aVarArr[i6].a;
                    j3 = j;
                    j2 = 0;
                } else {
                    j2 = 0;
                    j3 = j;
                    z = false;
                }
                if (j3 != j2 && !this.F) {
                    this.M.request(j3);
                }
                if (z) {
                    iAddAndGet = i3;
                } else {
                    iAddAndGet = addAndGet(-i3);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        public exe<U> g() {
            ywe<U> tcfVar = this.f;
            if (tcfVar == null) {
                tcfVar = this.d == Integer.MAX_VALUE ? new tcf<>(this.e) : new rcf<>(this.d);
                this.f = tcfVar;
            }
            return tcfVar;
        }

        public void h(a<T, U> inner, Throwable t) {
            if (this.C.tryAddThrowableOrReport(t)) {
                inner.e = true;
                if (!this.c) {
                    this.M.cancel();
                    for (a<?, ?> aVar : this.H.getAndSet(h1)) {
                        aVar.dispose();
                    }
                }
                e();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void i(a<T, U> inner) {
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
                    aVarArr2 = g1;
                } else {
                    a<?, ?>[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                    System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                    aVarArr2 = aVarArr3;
                }
            } while (!fra.a(this.H, aVarArr, aVarArr2));
        }

        public void j(U value, a<T, U> inner) {
            if (get() == 0 && compareAndSet(0, 1)) {
                long j = this.L.get();
                exe rcfVar = inner.f;
                if (j == 0 || !(rcfVar == null || rcfVar.isEmpty())) {
                    if (rcfVar == null) {
                        rcfVar = new rcf(this.e);
                        inner.f = rcfVar;
                    }
                    if (!rcfVar.offer(value)) {
                        onError(new qfa("Inner queue full?!"));
                    }
                } else {
                    this.a.onNext(value);
                    if (j != Long.MAX_VALUE) {
                        this.L.decrementAndGet();
                    }
                    inner.a(1L);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                exe rcfVar2 = inner.f;
                if (rcfVar2 == null) {
                    rcfVar2 = new rcf(this.e);
                    inner.f = rcfVar2;
                }
                if (!rcfVar2.offer(value)) {
                    onError(new qfa("Inner queue full?!"));
                    return;
                } else if (getAndIncrement() != 0) {
                    return;
                }
            }
            f();
        }

        public void k(U value) {
            if (get() == 0 && compareAndSet(0, 1)) {
                long j = this.L.get();
                exe<U> exeVarG = this.f;
                if (j == 0 || !(exeVarG == null || exeVarG.isEmpty())) {
                    if (exeVarG == null) {
                        exeVarG = g();
                    }
                    if (!exeVarG.offer(value)) {
                        onError(new qfa("Scalar queue full?!"));
                    }
                } else {
                    this.a.onNext(value);
                    if (j != Long.MAX_VALUE) {
                        this.L.decrementAndGet();
                    }
                    if (this.d != Integer.MAX_VALUE && !this.F) {
                        int i = this.Y + 1;
                        this.Y = i;
                        int i2 = this.Z;
                        if (i == i2) {
                            this.Y = 0;
                            this.M.request(i2);
                        }
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else if (!g().offer(value)) {
                onError(new qfa("Scalar queue full?!"));
                return;
            } else if (getAndIncrement() != 0) {
                return;
            }
            f();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.m) {
                return;
            }
            this.m = true;
            e();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.m) {
                dxd.onError(t);
                return;
            }
            if (this.C.tryAddThrowableOrReport(t)) {
                this.m = true;
                if (!this.c) {
                    for (a<?, ?> aVar : this.H.getAndSet(h1)) {
                        aVar.dispose();
                    }
                }
                e();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.m) {
                return;
            }
            try {
                p1d<? extends U> p1dVarApply = this.b.apply(t);
                Objects.requireNonNull(p1dVarApply, "The mapper returned a null Publisher");
                p1d<? extends U> p1dVar = p1dVarApply;
                if (!(p1dVar instanceof sqf)) {
                    int i = this.e;
                    long j = this.N;
                    this.N = 1 + j;
                    a aVar = new a(this, i, j);
                    if (a(aVar)) {
                        p1dVar.subscribe(aVar);
                        return;
                    }
                    return;
                }
                try {
                    Object obj = ((sqf) p1dVar).get();
                    if (obj != null) {
                        k(obj);
                        return;
                    }
                    if (this.d == Integer.MAX_VALUE || this.F) {
                        return;
                    }
                    int i2 = this.Y + 1;
                    this.Y = i2;
                    int i3 = this.Z;
                    if (i2 == i3) {
                        this.Y = 0;
                        this.M.request(i3);
                    }
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    this.C.tryAddThrowableOrReport(th);
                    e();
                }
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                this.M.cancel();
                onError(th2);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.M, s)) {
                this.M = s;
                this.a.onSubscribe(this);
                if (this.F) {
                    return;
                }
                int i = this.d;
                if (i == Integer.MAX_VALUE) {
                    s.request(Long.MAX_VALUE);
                } else {
                    s.request(i);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.L, n);
                e();
            }
        }
    }

    public b16(vw5<T> source, im6<? super T, ? extends p1d<? extends U>> mapper, boolean delayErrors, int maxConcurrency, int bufferSize) {
        super(source);
        this.c = mapper;
        this.d = delayErrors;
        this.e = maxConcurrency;
        this.f = bufferSize;
    }

    public static <T, U> u76<T> subscribe(oof<? super U> s, im6<? super T, ? extends p1d<? extends U>> mapper, boolean delayErrors, int maxConcurrency, int bufferSize) {
        return new b(s, mapper, delayErrors, maxConcurrency, bufferSize);
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super U> s) {
        if (p66.tryScalarXMapSubscribe(this.b, s, this.c)) {
            return;
        }
        this.b.subscribe((u76) subscribe(s, this.c, this.d, this.e, this.f));
    }
}
