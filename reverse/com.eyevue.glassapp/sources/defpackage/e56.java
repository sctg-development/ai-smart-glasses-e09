package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class e56<T> extends pr2<T> implements w47<T>, dnd {
    public final p1d<T> b;
    public final int c;
    public final AtomicReference<b<T>> d = new AtomicReference<>();

    public static final class a<T> extends AtomicLong implements vof {
        private static final long serialVersionUID = 2845000326761540265L;
        public final oof<? super T> a;
        public final b<T> b;
        public long c;

        public a(oof<? super T> oofVar, b<T> bVar) {
            this.a = oofVar;
            this.b = bVar;
        }

        @Override // defpackage.vof
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.b.d(this);
                this.b.c();
            }
        }

        public boolean isCancelled() {
            return get() == Long.MIN_VALUE;
        }

        @Override // defpackage.vof
        public void request(long j) {
            xm0.addCancel(this, j);
            this.b.c();
        }
    }

    public static final class b<T> extends AtomicInteger implements v76<T>, p84 {
        public static final a[] L = new a[0];
        public static final a[] M = new a[0];
        private static final long serialVersionUID = -1672047311619175801L;
        public volatile boolean C;
        public Throwable F;
        public int H;
        public final AtomicReference<b<T>> a;
        public final AtomicReference<vof> b = new AtomicReference<>();
        public final AtomicBoolean c = new AtomicBoolean();
        public final AtomicReference<a<T>[]> d = new AtomicReference<>(L);
        public final int e;
        public volatile fxe<T> f;
        public int m;

        public b(AtomicReference<b<T>> atomicReference, int i) {
            this.a = atomicReference;
            this.e = i;
        }

        public boolean a(a<T> aVar) {
            a<T>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = this.d.get();
                if (aVarArr == M) {
                    return false;
                }
                int length = aVarArr.length;
                aVarArr2 = new a[length + 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                aVarArr2[length] = aVar;
            } while (!fra.a(this.d, aVarArr, aVarArr2));
            return true;
        }

        public boolean b(boolean z, boolean z2) {
            if (!z || !z2) {
                return false;
            }
            Throwable th = this.F;
            if (th != null) {
                e(th);
                return true;
            }
            for (a<T> aVar : this.d.getAndSet(M)) {
                if (!aVar.isCancelled()) {
                    aVar.a.onComplete();
                }
            }
            return true;
        }

        public void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            fxe<T> fxeVar = this.f;
            int i = this.H;
            int i2 = this.e;
            int i3 = i2 - (i2 >> 2);
            boolean z = this.m != 1;
            int iAddAndGet = 1;
            fxe<T> fxeVar2 = fxeVar;
            int i4 = i;
            while (true) {
                if (fxeVar2 != null) {
                    a<T>[] aVarArr = this.d.get();
                    long jMin = Long.MAX_VALUE;
                    boolean z2 = false;
                    for (a<T> aVar : aVarArr) {
                        long j = aVar.get();
                        if (j != Long.MIN_VALUE) {
                            jMin = Math.min(j - aVar.c, jMin);
                            z2 = true;
                        }
                    }
                    long j2 = 0;
                    if (!z2) {
                        jMin = 0;
                    }
                    while (true) {
                        if (jMin != j2) {
                            boolean z3 = this.C;
                            try {
                                T tPoll = fxeVar2.poll();
                                boolean z4 = tPoll == null;
                                if (b(z3, z4)) {
                                    return;
                                }
                                if (!z4) {
                                    for (a<T> aVar2 : aVarArr) {
                                        if (!aVar2.isCancelled()) {
                                            aVar2.a.onNext(tPoll);
                                            aVar2.c++;
                                        }
                                    }
                                    if (z && (i4 = i4 + 1) == i3) {
                                        this.b.get().request(i3);
                                        i4 = 0;
                                    }
                                    jMin--;
                                    if (aVarArr == this.d.get()) {
                                        j2 = 0;
                                    }
                                }
                            } catch (Throwable th) {
                                ez4.throwIfFatal(th);
                                this.b.get().cancel();
                                fxeVar2.clear();
                                this.C = true;
                                e(th);
                                return;
                            }
                        }
                        if (b(this.C, fxeVar2.isEmpty())) {
                            return;
                        }
                    }
                }
                this.H = i4;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (fxeVar2 == null) {
                    fxeVar2 = this.f;
                }
            }
        }

        public void d(a<T> aVar) {
            a<T>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = this.d.get();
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
                    aVarArr2 = L;
                } else {
                    a[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                    System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                    aVarArr2 = aVarArr3;
                }
            } while (!fra.a(this.d, aVarArr, aVarArr2));
        }

        @Override // defpackage.p84
        public void dispose() {
            this.d.getAndSet(M);
            fra.a(this.a, this, null);
            cpf.cancel(this.b);
        }

        public void e(Throwable th) {
            for (a<T> aVar : this.d.getAndSet(M)) {
                if (!aVar.isCancelled()) {
                    aVar.a.onError(th);
                }
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.d.get() == M;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.C = true;
            c();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.C) {
                exd.onError(th);
                return;
            }
            this.F = th;
            this.C = true;
            c();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.m != 0 || this.f.offer(t)) {
                c();
            } else {
                onError(new rfa("Prefetch queue is full?!"));
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.setOnce(this.b, vofVar)) {
                if (vofVar instanceof s5d) {
                    s5d s5dVar = (s5d) vofVar;
                    int iRequestFusion = s5dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.m = iRequestFusion;
                        this.f = s5dVar;
                        this.C = true;
                        c();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.m = iRequestFusion;
                        this.f = s5dVar;
                        vofVar.request(this.e);
                        return;
                    }
                }
                this.f = new scf(this.e);
                vofVar.request(this.e);
            }
        }
    }

    public e56(p1d<T> p1dVar, int i) {
        this.b = p1dVar;
        this.c = i;
    }

    @Override // defpackage.pr2
    public void connect(su2<? super p84> su2Var) {
        b<T> bVar;
        while (true) {
            bVar = this.d.get();
            if (bVar != null && !bVar.isDisposed()) {
                break;
            }
            b<T> bVar2 = new b<>(this.d, this.c);
            if (fra.a(this.d, bVar, bVar2)) {
                bVar = bVar2;
                break;
            }
        }
        boolean z = false;
        if (!bVar.c.get() && bVar.c.compareAndSet(false, true)) {
            z = true;
        }
        try {
            su2Var.accept(bVar);
            if (z) {
                this.b.subscribe(bVar);
            }
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            throw az4.wrapOrThrow(th);
        }
    }

    public int publishBufferSize() {
        return this.c;
    }

    @Override // defpackage.dnd
    public void resetIf(p84 p84Var) {
        fra.a(this.d, (b) p84Var, null);
    }

    @Override // defpackage.w47
    public p1d<T> source() {
        return this.b;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        b<T> bVar;
        while (true) {
            bVar = this.d.get();
            if (bVar != null) {
                break;
            }
            b<T> bVar2 = new b<>(this.d, this.c);
            if (fra.a(this.d, bVar, bVar2)) {
                bVar = bVar2;
                break;
            }
        }
        a<T> aVar = new a<>(oofVar, bVar);
        oofVar.onSubscribe(aVar);
        if (bVar.a(aVar)) {
            if (aVar.isCancelled()) {
                bVar.d(aVar);
                return;
            } else {
                bVar.c();
                return;
            }
        }
        Throwable th = bVar.F;
        if (th != null) {
            oofVar.onError(th);
        } else {
            oofVar.onComplete();
        }
    }
}
