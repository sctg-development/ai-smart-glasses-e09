package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class a16<T, U> extends n1<T, U> {
    public final fm6<? super T, ? extends p1d<? extends U>> c;
    public final boolean d;
    public final int e;
    public final int f;

    public static final class a<T, U> extends AtomicReference<vof> implements v76<U>, p84 {
        private static final long serialVersionUID = -4606175640614850599L;
        public int C;
        public final long a;
        public final b<T, U> b;
        public final int c;
        public final int d;
        public volatile boolean e;
        public volatile fxe<U> f;
        public long m;

        public a(b<T, U> bVar, long j) {
            this.a = j;
            this.b = bVar;
            int i = bVar.e;
            this.d = i;
            this.c = i >> 2;
        }

        public void a(long j) {
            if (this.C != 1) {
                long j2 = this.m + j;
                if (j2 < this.c) {
                    this.m = j2;
                } else {
                    this.m = 0L;
                    get().request(j2);
                }
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            cpf.cancel(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return get() == cpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.e = true;
            this.b.e();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            lazySet(cpf.CANCELLED);
            this.b.i(this, th);
        }

        @Override // defpackage.oof
        public void onNext(U u) {
            if (this.C != 2) {
                this.b.k(u, this);
            } else {
                this.b.e();
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.setOnce(this, vofVar)) {
                if (vofVar instanceof s5d) {
                    s5d s5dVar = (s5d) vofVar;
                    int iRequestFusion = s5dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.C = iRequestFusion;
                        this.f = s5dVar;
                        this.e = true;
                        this.b.e();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.C = iRequestFusion;
                        this.f = s5dVar;
                    }
                }
                vofVar.request(this.d);
            }
        }
    }

    public static final class b<T, U> extends AtomicInteger implements v76<T>, vof {
        public static final a<?, ?>[] g1 = new a[0];
        public static final a<?, ?>[] h1 = new a[0];
        private static final long serialVersionUID = -2117620485640801370L;
        public final nb0 C = new nb0();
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
        public final fm6<? super T, ? extends p1d<? extends U>> b;
        public final boolean c;
        public final int d;
        public final int e;
        public volatile zwe<U> f;
        public volatile boolean m;

        public b(oof<? super U> oofVar, fm6<? super T, ? extends p1d<? extends U>> fm6Var, boolean z, int i, int i2) {
            AtomicReference<a<?, ?>[]> atomicReference = new AtomicReference<>();
            this.H = atomicReference;
            this.L = new AtomicLong();
            this.a = oofVar;
            this.b = fm6Var;
            this.c = z;
            this.d = i;
            this.e = i2;
            this.Z = Math.max(1, i >> 1);
            atomicReference.lazySet(g1);
        }

        public boolean a(a<T, U> aVar) {
            a<?, ?>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = this.H.get();
                if (aVarArr == h1) {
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
                c();
                return true;
            }
            if (this.c || this.C.get() == null) {
                return false;
            }
            c();
            Throwable thTerminate = this.C.terminate();
            if (thTerminate != az4.a) {
                this.a.onError(thTerminate);
            }
            return true;
        }

        public void c() {
            zwe<U> zweVar = this.f;
            if (zweVar != null) {
                zweVar.clear();
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            zwe<U> zweVar;
            if (this.F) {
                return;
            }
            this.F = true;
            this.M.cancel();
            d();
            if (getAndIncrement() != 0 || (zweVar = this.f) == null) {
                return;
            }
            zweVar.clear();
        }

        public void d() {
            a<?, ?>[] andSet;
            a<?, ?>[] aVarArr = this.H.get();
            a<?, ?>[] aVarArr2 = h1;
            if (aVarArr == aVarArr2 || (andSet = this.H.getAndSet(aVarArr2)) == aVarArr2) {
                return;
            }
            for (a<?, ?> aVar : andSet) {
                aVar.dispose();
            }
            Throwable thTerminate = this.C.terminate();
            if (thTerminate == null || thTerminate == az4.a) {
                return;
            }
            exd.onError(thTerminate);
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
            boolean z;
            int i;
            int i2;
            long j3;
            Object obj;
            oof<? super U> oofVar = this.a;
            int iAddAndGet = 1;
            while (!b()) {
                zwe<U> zweVar = this.f;
                long jAddAndGet = this.L.get();
                boolean z2 = jAddAndGet == Long.MAX_VALUE;
                long j4 = 0;
                long j5 = 0;
                if (zweVar != null) {
                    do {
                        long j6 = 0;
                        obj = null;
                        while (jAddAndGet != 0) {
                            U uPoll = zweVar.poll();
                            if (b()) {
                                return;
                            }
                            if (uPoll == null) {
                                obj = uPoll;
                                break;
                            }
                            oofVar.onNext(uPoll);
                            j5++;
                            j6++;
                            jAddAndGet--;
                            obj = uPoll;
                        }
                        if (j6 != 0) {
                            jAddAndGet = z2 ? Long.MAX_VALUE : this.L.addAndGet(-j6);
                        }
                        if (jAddAndGet == 0) {
                            break;
                        }
                    } while (obj != null);
                }
                boolean z3 = this.m;
                zwe<U> zweVar2 = this.f;
                a<?, ?>[] aVarArr = this.H.get();
                int length = aVarArr.length;
                if (z3 && ((zweVar2 == null || zweVar2.isEmpty()) && length == 0)) {
                    Throwable thTerminate = this.C.terminate();
                    if (thTerminate != az4.a) {
                        if (thTerminate == null) {
                            oofVar.onComplete();
                            return;
                        } else {
                            oofVar.onError(thTerminate);
                            return;
                        }
                    }
                    return;
                }
                int i3 = iAddAndGet;
                if (length != 0) {
                    long j7 = this.Q;
                    int i4 = this.X;
                    if (length <= i4 || aVarArr[i4].a != j7) {
                        if (length <= i4) {
                            i4 = 0;
                        }
                        for (int i5 = 0; i5 < length && aVarArr[i4].a != j7; i5++) {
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
                        Object obj2 = null;
                        while (!b()) {
                            fxe<U> fxeVar = aVar.f;
                            if (fxeVar == null) {
                                i = length;
                            } else {
                                i = length;
                                Object obj3 = obj2;
                                long j8 = j4;
                                while (jAddAndGet != j4) {
                                    try {
                                        U uPoll2 = fxeVar.poll();
                                        if (uPoll2 == null) {
                                            obj3 = uPoll2;
                                            j4 = 0;
                                            break;
                                        }
                                        oofVar.onNext(uPoll2);
                                        if (b()) {
                                            return;
                                        }
                                        jAddAndGet--;
                                        j8++;
                                        obj3 = uPoll2;
                                        j4 = 0;
                                    } catch (Throwable th) {
                                        ez4.throwIfFatal(th);
                                        aVar.dispose();
                                        this.C.addThrowable(th);
                                        if (!this.c) {
                                            this.M.cancel();
                                        }
                                        if (b()) {
                                            return;
                                        }
                                        j(aVar);
                                        i7++;
                                        z4 = true;
                                        i2 = 1;
                                    }
                                }
                                if (j8 != j4) {
                                    jAddAndGet = !z2 ? this.L.addAndGet(-j8) : Long.MAX_VALUE;
                                    aVar.a(j8);
                                    j3 = 0;
                                } else {
                                    j3 = j4;
                                }
                                if (jAddAndGet != j3 && obj3 != null) {
                                    length = i;
                                    obj2 = obj3;
                                    j4 = 0;
                                }
                            }
                            boolean z5 = aVar.e;
                            fxe<U> fxeVar2 = aVar.f;
                            if (z5 && (fxeVar2 == null || fxeVar2.isEmpty())) {
                                j(aVar);
                                if (b()) {
                                    return;
                                }
                                j5++;
                                z4 = true;
                            }
                            if (jAddAndGet == 0) {
                                z = z4;
                                break;
                            }
                            i6++;
                            if (i6 == i) {
                                i6 = 0;
                            }
                            i2 = 1;
                            i7 += i2;
                            length = i;
                            j4 = 0;
                        }
                        return;
                    }
                    this.X = i6;
                    this.Q = aVarArr[i6].a;
                    j2 = j5;
                    j = 0;
                } else {
                    j = 0;
                    j2 = j5;
                    z = false;
                }
                if (j2 != j && !this.F) {
                    this.M.request(j2);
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

        public fxe<U> g(a<T, U> aVar) {
            fxe<U> fxeVar = aVar.f;
            if (fxeVar != null) {
                return fxeVar;
            }
            scf scfVar = new scf(this.e);
            aVar.f = scfVar;
            return scfVar;
        }

        public fxe<U> h() {
            zwe<U> ucfVar = this.f;
            if (ucfVar == null) {
                ucfVar = this.d == Integer.MAX_VALUE ? new ucf<>(this.e) : new scf<>(this.d);
                this.f = ucfVar;
            }
            return ucfVar;
        }

        public void i(a<T, U> aVar, Throwable th) {
            if (!this.C.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            aVar.e = true;
            if (!this.c) {
                this.M.cancel();
                for (a<?, ?> aVar2 : this.H.getAndSet(h1)) {
                    aVar2.dispose();
                }
            }
            e();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void j(a<T, U> aVar) {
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
                    aVarArr2 = g1;
                } else {
                    a<?, ?>[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                    System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                    aVarArr2 = aVarArr3;
                }
            } while (!fra.a(this.H, aVarArr, aVarArr2));
        }

        public void k(U u, a<T, U> aVar) {
            if (get() == 0 && compareAndSet(0, 1)) {
                long j = this.L.get();
                fxe<U> fxeVarG = aVar.f;
                if (j == 0 || !(fxeVarG == null || fxeVarG.isEmpty())) {
                    if (fxeVarG == null) {
                        fxeVarG = g(aVar);
                    }
                    if (!fxeVarG.offer(u)) {
                        onError(new rfa("Inner queue full?!"));
                        return;
                    }
                } else {
                    this.a.onNext(u);
                    if (j != Long.MAX_VALUE) {
                        this.L.decrementAndGet();
                    }
                    aVar.a(1L);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                fxe scfVar = aVar.f;
                if (scfVar == null) {
                    scfVar = new scf(this.e);
                    aVar.f = scfVar;
                }
                if (!scfVar.offer(u)) {
                    onError(new rfa("Inner queue full?!"));
                    return;
                } else if (getAndIncrement() != 0) {
                    return;
                }
            }
            f();
        }

        public void l(U u) {
            if (get() == 0 && compareAndSet(0, 1)) {
                long j = this.L.get();
                fxe<U> fxeVarH = this.f;
                if (j == 0 || !(fxeVarH == null || fxeVarH.isEmpty())) {
                    if (fxeVarH == null) {
                        fxeVarH = h();
                    }
                    if (!fxeVarH.offer(u)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return;
                    }
                } else {
                    this.a.onNext(u);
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
            } else if (!h().offer(u)) {
                onError(new IllegalStateException("Scalar queue full?!"));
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
        public void onError(Throwable th) {
            if (this.m) {
                exd.onError(th);
                return;
            }
            if (!this.C.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            this.m = true;
            if (!this.c) {
                for (a<?, ?> aVar : this.H.getAndSet(h1)) {
                    aVar.dispose();
                }
            }
            e();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.m) {
                return;
            }
            try {
                p1d p1dVar = (p1d) d3b.requireNonNull(this.b.apply(t), "The mapper returned a null Publisher");
                if (!(p1dVar instanceof Callable)) {
                    long j = this.N;
                    this.N = 1 + j;
                    a aVar = new a(this, j);
                    if (a(aVar)) {
                        p1dVar.subscribe(aVar);
                        return;
                    }
                    return;
                }
                try {
                    Object objCall = ((Callable) p1dVar).call();
                    if (objCall != null) {
                        l(objCall);
                        return;
                    }
                    if (this.d == Integer.MAX_VALUE || this.F) {
                        return;
                    }
                    int i = this.Y + 1;
                    this.Y = i;
                    int i2 = this.Z;
                    if (i == i2) {
                        this.Y = 0;
                        this.M.request(i2);
                    }
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    this.C.addThrowable(th);
                    e();
                }
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.M.cancel();
                onError(th2);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.M, vofVar)) {
                this.M = vofVar;
                this.a.onSubscribe(this);
                if (this.F) {
                    return;
                }
                int i = this.d;
                if (i == Integer.MAX_VALUE) {
                    vofVar.request(Long.MAX_VALUE);
                } else {
                    vofVar.request(i);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.L, j);
                e();
            }
        }
    }

    public a16(ww5<T> ww5Var, fm6<? super T, ? extends p1d<? extends U>> fm6Var, boolean z, int i, int i2) {
        super(ww5Var);
        this.c = fm6Var;
        this.d = z;
        this.e = i;
        this.f = i2;
    }

    public static <T, U> v76<T> subscribe(oof<? super U> oofVar, fm6<? super T, ? extends p1d<? extends U>> fm6Var, boolean z, int i, int i2) {
        return new b(oofVar, fm6Var, z, i, i2);
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super U> oofVar) {
        if (o66.tryScalarXMapSubscribe(this.b, oofVar, this.c)) {
            return;
        }
        this.b.subscribe((v76) subscribe(oofVar, this.c, this.d, this.e, this.f));
    }
}
