package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
@en0(ym0.FULL)
@o6e("none")
public final class dna<T> extends a56<T> {
    public static final a[] N = new a[0];
    public static final a[] Q = new a[0];
    public volatile exe<T> C;
    public volatile boolean F;
    public volatile Throwable H;
    public int L;
    public int M;
    public final int e;
    public final int f;
    public final boolean m;
    public final AtomicInteger b = new AtomicInteger();
    public final AtomicReference<a<T>[]> d = new AtomicReference<>(N);
    public final AtomicReference<vof> c = new AtomicReference<>();

    public static final class a<T> extends AtomicLong implements vof {
        private static final long serialVersionUID = -363282618957264509L;
        public final oof<? super T> a;
        public final dna<T> b;
        public long c;

        public a(oof<? super T> actual, dna<T> parent) {
            this.a = actual;
            this.b = parent;
        }

        public void a() {
            if (get() != Long.MIN_VALUE) {
                this.a.onComplete();
            }
        }

        public void b(Throwable t) {
            if (get() != Long.MIN_VALUE) {
                this.a.onError(t);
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
        public void request(long n) {
            if (bpf.validate(n)) {
                long jAddCancel = wm0.addCancel(this, n);
                if (jAddCancel == Long.MIN_VALUE || jAddCancel == Long.MAX_VALUE) {
                    return;
                }
                this.b.c();
            }
        }
    }

    public dna(int bufferSize, boolean refCount) {
        this.e = bufferSize;
        this.f = bufferSize - (bufferSize >> 2);
        this.m = refCount;
    }

    @iya
    @zv1
    public static <T> dna<T> create() {
        return new dna<>(vw5.bufferSize(), false);
    }

    public boolean b(a<T> inner) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.d.get();
            if (aVarArr == Q) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = inner;
        } while (!fra.a(this.d, aVarArr, aVarArr2));
        return true;
    }

    public void c() {
        T tPoll;
        if (this.b.getAndIncrement() != 0) {
            return;
        }
        AtomicReference<a<T>[]> atomicReference = this.d;
        int i = this.L;
        int i2 = this.f;
        int i3 = this.M;
        int iAddAndGet = 1;
        while (true) {
            exe<T> exeVar = this.C;
            if (exeVar != null) {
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
                            if (aVarArr2 == Q) {
                                exeVar.clear();
                                return;
                            }
                            if (aVarArr == aVarArr2) {
                                boolean z = this.F;
                                try {
                                    tPoll = exeVar.poll();
                                } catch (Throwable th) {
                                    fz4.throwIfFatal(th);
                                    bpf.cancel(this.c);
                                    this.H = th;
                                    this.F = true;
                                    tPoll = null;
                                    z = true;
                                }
                                boolean z2 = tPoll == null;
                                if (z && z2) {
                                    Throwable th2 = this.H;
                                    if (th2 != null) {
                                        for (a<T> aVar2 : atomicReference.getAndSet(Q)) {
                                            aVar2.b(th2);
                                        }
                                        return;
                                    }
                                    for (a<T> aVar3 : atomicReference.getAndSet(Q)) {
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
                            a<T>[] aVarArr4 = Q;
                            if (aVarArr3 == aVarArr4) {
                                exeVar.clear();
                                return;
                            }
                            if (aVarArr != aVarArr3) {
                                i = i5;
                            } else if (this.F && exeVar.isEmpty()) {
                                Throwable th3 = this.H;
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
            this.L = i;
            iAddAndGet = this.b.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    public void d(a<T> inner) {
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
                } else if (aVarArr[i] == inner) {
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
            } else if (this.m) {
                if (fra.a(this.d, aVarArr, Q)) {
                    bpf.cancel(this.c);
                    this.F = true;
                    return;
                }
            } else if (fra.a(this.d, aVarArr, N)) {
                return;
            }
        }
    }

    @Override // defpackage.a56
    @zv1
    public Throwable getThrowable() {
        if (this.F) {
            return this.H;
        }
        return null;
    }

    @Override // defpackage.a56
    @zv1
    public boolean hasComplete() {
        return this.F && this.H == null;
    }

    @Override // defpackage.a56
    @zv1
    public boolean hasSubscribers() {
        return this.d.get().length != 0;
    }

    @Override // defpackage.a56
    @zv1
    public boolean hasThrowable() {
        return this.F && this.H != null;
    }

    @zv1
    public boolean offer(@iya T t) {
        bz4.nullCheck(t, "offer called with a null value.");
        if (this.F) {
            return false;
        }
        if (this.M != 0) {
            throw new IllegalStateException("offer() should not be called in fusion mode!");
        }
        if (!this.C.offer(t)) {
            return false;
        }
        c();
        return true;
    }

    @Override // defpackage.oof
    public void onComplete() {
        this.F = true;
        c();
    }

    @Override // defpackage.oof
    public void onError(@iya Throwable t) {
        bz4.nullCheck(t, "onError called with a null Throwable.");
        if (this.F) {
            dxd.onError(t);
            return;
        }
        this.H = t;
        this.F = true;
        c();
    }

    @Override // defpackage.oof
    public void onNext(@iya T t) {
        if (this.F) {
            return;
        }
        if (this.M == 0) {
            bz4.nullCheck(t, "onNext called with a null value.");
            if (!this.C.offer(t)) {
                bpf.cancel(this.c);
                onError(new qfa());
                return;
            }
        }
        c();
    }

    @Override // defpackage.oof
    public void onSubscribe(@iya vof s) {
        if (bpf.setOnce(this.c, s)) {
            if (s instanceof r5d) {
                r5d r5dVar = (r5d) s;
                int iRequestFusion = r5dVar.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.M = iRequestFusion;
                    this.C = r5dVar;
                    this.F = true;
                    c();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.M = iRequestFusion;
                    this.C = r5dVar;
                    s.request(this.e);
                    return;
                }
            }
            this.C = new rcf(this.e);
            s.request(this.e);
        }
    }

    public void start() {
        if (bpf.setOnce(this.c, os4.INSTANCE)) {
            this.C = new rcf(this.e);
        }
    }

    public void startUnbounded() {
        if (bpf.setOnce(this.c, os4.INSTANCE)) {
            this.C = new tcf(this.e);
        }
    }

    @Override // defpackage.vw5
    public void subscribeActual(@iya oof<? super T> s) {
        Throwable th;
        a<T> aVar = new a<>(s, this);
        s.onSubscribe(aVar);
        if (b(aVar)) {
            if (aVar.get() == Long.MIN_VALUE) {
                d(aVar);
                return;
            } else {
                c();
                return;
            }
        }
        if (!this.F || (th = this.H) == null) {
            s.onComplete();
        } else {
            s.onError(th);
        }
    }

    @iya
    @zv1
    public static <T> dna<T> create(boolean refCount) {
        return new dna<>(vw5.bufferSize(), refCount);
    }

    @iya
    @zv1
    public static <T> dna<T> create(int bufferSize) {
        e3b.verifyPositive(bufferSize, "bufferSize");
        return new dna<>(bufferSize, false);
    }

    @iya
    @zv1
    public static <T> dna<T> create(int bufferSize, boolean refCount) {
        e3b.verifyPositive(bufferSize, "bufferSize");
        return new dna<>(bufferSize, refCount);
    }
}
