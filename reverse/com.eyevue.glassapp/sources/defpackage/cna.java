package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
@fn0(zm0.FULL)
@p6e("none")
public final class cna<T> extends b56<T> {
    public static final a[] Q = new a[0];
    public static final a[] X = new a[0];
    public final boolean C;
    public volatile fxe<T> F;
    public volatile boolean H;
    public volatile Throwable L;
    public int M;
    public int N;
    public final AtomicInteger b;
    public final AtomicReference<vof> c;
    public final AtomicReference<a<T>[]> d;
    public final AtomicBoolean e;
    public final int f;
    public final int m;

    public static final class a<T> extends AtomicLong implements vof {
        private static final long serialVersionUID = -363282618957264509L;
        public final oof<? super T> a;
        public final cna<T> b;
        public long c;

        public a(oof<? super T> oofVar, cna<T> cnaVar) {
            this.a = oofVar;
            this.b = cnaVar;
        }

        public void a() {
            if (get() != Long.MIN_VALUE) {
                this.a.onComplete();
            }
        }

        public void b(Throwable th) {
            if (get() != Long.MIN_VALUE) {
                this.a.onError(th);
            }
        }

        public void c(T t) {
            if (get() != Long.MIN_VALUE) {
                this.c++;
                this.a.onNext(t);
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.b.d(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            long j2;
            long j3;
            if (cpf.validate(j)) {
                do {
                    j2 = get();
                    if (j2 == Long.MIN_VALUE) {
                        return;
                    }
                    if (j2 == Long.MAX_VALUE) {
                        return;
                    } else {
                        j3 = j2 + j;
                    }
                } while (!compareAndSet(j2, j3 >= 0 ? j3 : Long.MAX_VALUE));
                this.b.c();
            }
        }
    }

    public cna(int i, boolean z) {
        d3b.verifyPositive(i, "bufferSize");
        this.f = i;
        this.m = i - (i >> 2);
        this.b = new AtomicInteger();
        this.d = new AtomicReference<>(Q);
        this.c = new AtomicReference<>();
        this.C = z;
        this.e = new AtomicBoolean();
    }

    @yv1
    @hya
    public static <T> cna<T> create() {
        return new cna<>(ww5.bufferSize(), false);
    }

    public boolean b(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.d.get();
            if (aVarArr == X) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!fra.a(this.d, aVarArr, aVarArr2));
        return true;
    }

    public void c() {
        T tPoll;
        if (this.b.getAndIncrement() != 0) {
            return;
        }
        AtomicReference<a<T>[]> atomicReference = this.d;
        int i = this.M;
        int i2 = this.m;
        int i3 = this.N;
        int iAddAndGet = 1;
        while (true) {
            fxe<T> fxeVar = this.F;
            if (fxeVar != null) {
                a<T>[] aVarArr = atomicReference.get();
                if (aVarArr.length != 0) {
                    int length = aVarArr.length;
                    long j = -1;
                    long jMin = -1;
                    int i4 = 0;
                    while (i4 < length) {
                        a<T> aVar = aVarArr[i4];
                        long j2 = aVar.get();
                        if (j2 >= 0) {
                            jMin = jMin == j ? j2 - aVar.c : Math.min(jMin, j2 - aVar.c);
                        }
                        i4++;
                        j = -1;
                    }
                    int i5 = i;
                    while (true) {
                        if (jMin > 0) {
                            a<T>[] aVarArr2 = atomicReference.get();
                            if (aVarArr2 == X) {
                                fxeVar.clear();
                                return;
                            }
                            if (aVarArr == aVarArr2) {
                                boolean z = this.H;
                                try {
                                    tPoll = fxeVar.poll();
                                } catch (Throwable th) {
                                    ez4.throwIfFatal(th);
                                    cpf.cancel(this.c);
                                    this.L = th;
                                    this.H = true;
                                    tPoll = null;
                                    z = true;
                                }
                                boolean z2 = tPoll == null;
                                if (z && z2) {
                                    Throwable th2 = this.L;
                                    if (th2 != null) {
                                        for (a<T> aVar2 : atomicReference.getAndSet(X)) {
                                            aVar2.b(th2);
                                        }
                                        return;
                                    }
                                    for (a<T> aVar3 : atomicReference.getAndSet(X)) {
                                        aVar3.a();
                                    }
                                    return;
                                }
                                if (!z2) {
                                    for (a<T> aVar4 : aVarArr) {
                                        aVar4.c(tPoll);
                                    }
                                    jMin--;
                                    if (i3 != 1 && (i5 = i5 + 1) == i2) {
                                        this.c.get().request(i2);
                                        i5 = 0;
                                    }
                                }
                            }
                            i = i5;
                        }
                        if (jMin == 0) {
                            a<T>[] aVarArr3 = atomicReference.get();
                            a<T>[] aVarArr4 = X;
                            if (aVarArr3 == aVarArr4) {
                                fxeVar.clear();
                                return;
                            }
                            if (aVarArr != aVarArr3) {
                                i = i5;
                            } else if (this.H && fxeVar.isEmpty()) {
                                Throwable th3 = this.L;
                                if (th3 != null) {
                                    for (a<T> aVar5 : atomicReference.getAndSet(aVarArr4)) {
                                        aVar5.b(th3);
                                    }
                                    return;
                                }
                                for (a<T> aVar6 : atomicReference.getAndSet(aVarArr4)) {
                                    aVar6.a();
                                }
                                return;
                            }
                        }
                        i = i5;
                    }
                }
            }
            this.M = i;
            iAddAndGet = this.b.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    public void d(a<T> aVar) {
        while (true) {
            a<T>[] aVarArr = this.d.get();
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
            if (length != 1) {
                a[] aVarArr2 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, i);
                System.arraycopy(aVarArr, i + 1, aVarArr2, i, (length - i) - 1);
                if (fra.a(this.d, aVarArr, aVarArr2)) {
                    return;
                }
            } else if (this.C) {
                if (fra.a(this.d, aVarArr, X)) {
                    cpf.cancel(this.c);
                    this.e.set(true);
                    return;
                }
            } else if (fra.a(this.d, aVarArr, Q)) {
                return;
            }
        }
    }

    @Override // defpackage.b56
    public Throwable getThrowable() {
        if (this.e.get()) {
            return this.L;
        }
        return null;
    }

    @Override // defpackage.b56
    public boolean hasComplete() {
        return this.e.get() && this.L == null;
    }

    @Override // defpackage.b56
    public boolean hasSubscribers() {
        return this.d.get().length != 0;
    }

    @Override // defpackage.b56
    public boolean hasThrowable() {
        return this.e.get() && this.L != null;
    }

    public boolean offer(T t) {
        if (this.e.get()) {
            return false;
        }
        d3b.requireNonNull(t, "offer called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.N != 0 || !this.F.offer(t)) {
            return false;
        }
        c();
        return true;
    }

    @Override // defpackage.oof
    public void onComplete() {
        if (this.e.compareAndSet(false, true)) {
            this.H = true;
            c();
        }
    }

    @Override // defpackage.oof
    public void onError(Throwable th) {
        d3b.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.e.compareAndSet(false, true)) {
            exd.onError(th);
            return;
        }
        this.L = th;
        this.H = true;
        c();
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        if (this.e.get()) {
            return;
        }
        if (this.N == 0) {
            d3b.requireNonNull(t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            if (!this.F.offer(t)) {
                cpf.cancel(this.c);
                onError(new rfa());
                return;
            }
        }
        c();
    }

    @Override // defpackage.oof
    public void onSubscribe(vof vofVar) {
        if (cpf.setOnce(this.c, vofVar)) {
            if (vofVar instanceof s5d) {
                s5d s5dVar = (s5d) vofVar;
                int iRequestFusion = s5dVar.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.N = iRequestFusion;
                    this.F = s5dVar;
                    this.H = true;
                    c();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.N = iRequestFusion;
                    this.F = s5dVar;
                    vofVar.request(this.f);
                    return;
                }
            }
            this.F = new scf(this.f);
            vofVar.request(this.f);
        }
    }

    public void start() {
        if (cpf.setOnce(this.c, ps4.INSTANCE)) {
            this.F = new scf(this.f);
        }
    }

    public void startUnbounded() {
        if (cpf.setOnce(this.c, ps4.INSTANCE)) {
            this.F = new ucf(this.f);
        }
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        Throwable th;
        a<T> aVar = new a<>(oofVar, this);
        oofVar.onSubscribe(aVar);
        if (b(aVar)) {
            if (aVar.get() == Long.MIN_VALUE) {
                d(aVar);
                return;
            } else {
                c();
                return;
            }
        }
        if ((this.e.get() || !this.C) && (th = this.L) != null) {
            oofVar.onError(th);
        } else {
            oofVar.onComplete();
        }
    }

    @yv1
    @hya
    public static <T> cna<T> create(boolean z) {
        return new cna<>(ww5.bufferSize(), z);
    }

    @yv1
    @hya
    public static <T> cna<T> create(int i) {
        return new cna<>(i, false);
    }

    @yv1
    @hya
    public static <T> cna<T> create(int i, boolean z) {
        return new cna<>(i, z);
    }
}
