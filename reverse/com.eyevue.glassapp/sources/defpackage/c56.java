package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class c56<T> extends pr2<T> implements w47<T>, f56<T> {
    public static final long f = Long.MIN_VALUE;
    public final ww5<T> b;
    public final AtomicReference<c<T>> c;
    public final int d;
    public final p1d<T> e;

    public static final class a<T> implements p1d<T> {
        public final AtomicReference<c<T>> a;
        public final int b;

        public a(AtomicReference<c<T>> atomicReference, int i) {
            this.a = atomicReference;
            this.b = i;
        }

        @Override // defpackage.p1d
        public void subscribe(oof<? super T> oofVar) {
            c<T> cVar;
            b<T> bVar = new b<>(oofVar);
            oofVar.onSubscribe(bVar);
            while (true) {
                cVar = this.a.get();
                if (cVar == null || cVar.isDisposed()) {
                    c<T> cVar2 = new c<>(this.a, this.b);
                    if (fra.a(this.a, cVar, cVar2)) {
                        cVar = cVar2;
                    } else {
                        continue;
                    }
                }
                if (cVar.a(bVar)) {
                    break;
                }
            }
            if (bVar.get() == Long.MIN_VALUE) {
                cVar.d(bVar);
            } else {
                bVar.b = cVar;
            }
            cVar.c();
        }
    }

    public static final class b<T> extends AtomicLong implements vof {
        private static final long serialVersionUID = -4453897557930727610L;
        public final oof<? super T> a;
        public volatile c<T> b;
        public long c;

        public b(oof<? super T> oofVar) {
            this.a = oofVar;
        }

        @Override // defpackage.vof
        public void cancel() {
            c<T> cVar;
            if (get() == Long.MIN_VALUE || getAndSet(Long.MIN_VALUE) == Long.MIN_VALUE || (cVar = this.b) == null) {
                return;
            }
            cVar.d(this);
            cVar.c();
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.addCancel(this, j);
                c<T> cVar = this.b;
                if (cVar != null) {
                    cVar.c();
                }
            }
        }
    }

    public static final class c<T> extends AtomicInteger implements v76<T>, p84 {
        public static final b[] F = new b[0];
        public static final b[] H = new b[0];
        private static final long serialVersionUID = -202316842419149694L;
        public volatile fxe<T> C;
        public final AtomicReference<c<T>> a;
        public final int b;
        public volatile Object f;
        public int m;
        public final AtomicReference<vof> e = new AtomicReference<>();
        public final AtomicReference<b<T>[]> c = new AtomicReference<>(F);
        public final AtomicBoolean d = new AtomicBoolean();

        public c(AtomicReference<c<T>> atomicReference, int i) {
            this.a = atomicReference;
            this.b = i;
        }

        public boolean a(b<T> bVar) {
            b<T>[] bVarArr;
            b[] bVarArr2;
            do {
                bVarArr = this.c.get();
                if (bVarArr == H) {
                    return false;
                }
                int length = bVarArr.length;
                bVarArr2 = new b[length + 1];
                System.arraycopy(bVarArr, 0, bVarArr2, 0, length);
                bVarArr2[length] = bVar;
            } while (!fra.a(this.c, bVarArr, bVarArr2));
            return true;
        }

        public boolean b(Object obj, boolean z) {
            int i = 0;
            if (obj != null) {
                if (!j0b.isComplete(obj)) {
                    Throwable error = j0b.getError(obj);
                    fra.a(this.a, this, null);
                    b<T>[] andSet = this.c.getAndSet(H);
                    if (andSet.length != 0) {
                        int length = andSet.length;
                        while (i < length) {
                            andSet[i].a.onError(error);
                            i++;
                        }
                    } else {
                        exd.onError(error);
                    }
                    return true;
                }
                if (z) {
                    fra.a(this.a, this, null);
                    b<T>[] andSet2 = this.c.getAndSet(H);
                    int length2 = andSet2.length;
                    while (i < length2) {
                        andSet2[i].a.onComplete();
                        i++;
                    }
                    return true;
                }
            }
            return false;
        }

        public void c() {
            T tPoll;
            T tPoll2;
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<b<T>[]> atomicReference = this.c;
            boolean z = true;
            b<T>[] bVarArr = atomicReference.get();
            int iAddAndGet = 1;
            while (true) {
                Object obj = this.f;
                fxe<T> fxeVar = this.C;
                boolean z2 = (fxeVar == null || fxeVar.isEmpty()) ? z : false;
                if (b(obj, z2)) {
                    return;
                }
                if (!z2) {
                    int length = bVarArr.length;
                    int i = 0;
                    long jMin = Long.MAX_VALUE;
                    for (b<T> bVar : bVarArr) {
                        long j = bVar.get();
                        if (j != Long.MIN_VALUE) {
                            jMin = Math.min(jMin, j - bVar.c);
                        } else {
                            i++;
                        }
                    }
                    if (length == i) {
                        Object objError = this.f;
                        try {
                            tPoll = fxeVar.poll();
                        } catch (Throwable th) {
                            ez4.throwIfFatal(th);
                            this.e.get().cancel();
                            objError = j0b.error(th);
                            this.f = objError;
                            tPoll = null;
                        }
                        if (b(objError, tPoll == null ? z : false)) {
                            return;
                        }
                        if (this.m != z) {
                            this.e.get().request(1L);
                        }
                    } else {
                        int i2 = 0;
                        while (true) {
                            long j2 = i2;
                            if (j2 < jMin) {
                                Object objError2 = this.f;
                                try {
                                    tPoll2 = fxeVar.poll();
                                } catch (Throwable th2) {
                                    ez4.throwIfFatal(th2);
                                    this.e.get().cancel();
                                    objError2 = j0b.error(th2);
                                    this.f = objError2;
                                    tPoll2 = null;
                                }
                                boolean z3 = tPoll2 == null ? z : false;
                                if (b(objError2, z3)) {
                                    return;
                                }
                                if (z3) {
                                    z2 = z3;
                                } else {
                                    Object value = j0b.getValue(tPoll2);
                                    int length2 = bVarArr.length;
                                    int i3 = 0;
                                    boolean z4 = false;
                                    while (i3 < length2) {
                                        b<T> bVar2 = bVarArr[i3];
                                        long j3 = bVar2.get();
                                        if (j3 != Long.MIN_VALUE) {
                                            if (j3 != Long.MAX_VALUE) {
                                                bVar2.c++;
                                            }
                                            bVar2.a.onNext(value);
                                        } else {
                                            fxeVar = fxeVar;
                                            z3 = z3;
                                            z4 = true;
                                        }
                                        i3++;
                                        fxeVar = fxeVar;
                                        z3 = z3;
                                    }
                                    fxe<T> fxeVar2 = fxeVar;
                                    boolean z5 = z3;
                                    i2++;
                                    b<T>[] bVarArr2 = atomicReference.get();
                                    if (z4 || bVarArr2 != bVarArr) {
                                        if (i2 != 0 && this.m != 1) {
                                            this.e.get().request(i2);
                                        }
                                        bVarArr = bVarArr2;
                                        z = true;
                                    } else {
                                        fxeVar = fxeVar2;
                                        z2 = z5;
                                        z = true;
                                    }
                                }
                            }
                            if (i2 != 0) {
                                z = true;
                                if (this.m != 1) {
                                    this.e.get().request(j2);
                                }
                            } else {
                                z = true;
                            }
                            if (jMin == 0 || z2) {
                            }
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                } else {
                    bVarArr = atomicReference.get();
                }
            }
        }

        public void d(b<T> bVar) {
            b<T>[] bVarArr;
            b[] bVarArr2;
            do {
                bVarArr = this.c.get();
                int length = bVarArr.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (bVarArr[i].equals(bVar)) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    bVarArr2 = F;
                } else {
                    b[] bVarArr3 = new b[length - 1];
                    System.arraycopy(bVarArr, 0, bVarArr3, 0, i);
                    System.arraycopy(bVarArr, i + 1, bVarArr3, i, (length - i) - 1);
                    bVarArr2 = bVarArr3;
                }
            } while (!fra.a(this.c, bVarArr, bVarArr2));
        }

        @Override // defpackage.p84
        public void dispose() {
            b<T>[] bVarArr = this.c.get();
            b<T>[] bVarArr2 = H;
            if (bVarArr == bVarArr2 || this.c.getAndSet(bVarArr2) == bVarArr2) {
                return;
            }
            fra.a(this.a, this, null);
            cpf.cancel(this.e);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c.get() == H;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.f == null) {
                this.f = j0b.complete();
                c();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.f != null) {
                exd.onError(th);
            } else {
                this.f = j0b.error(th);
                c();
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.m != 0 || this.C.offer(t)) {
                c();
            } else {
                onError(new rfa("Prefetch queue is full?!"));
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.setOnce(this.e, vofVar)) {
                if (vofVar instanceof s5d) {
                    s5d s5dVar = (s5d) vofVar;
                    int iRequestFusion = s5dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.m = iRequestFusion;
                        this.C = s5dVar;
                        this.f = j0b.complete();
                        c();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.m = iRequestFusion;
                        this.C = s5dVar;
                        vofVar.request(this.b);
                        return;
                    }
                }
                this.C = new scf(this.b);
                vofVar.request(this.b);
            }
        }
    }

    private c56(p1d<T> p1dVar, ww5<T> ww5Var, AtomicReference<c<T>> atomicReference, int i) {
        this.e = p1dVar;
        this.b = ww5Var;
        this.c = atomicReference;
        this.d = i;
    }

    public static <T> pr2<T> create(ww5<T> ww5Var, int i) {
        AtomicReference atomicReference = new AtomicReference();
        return exd.onAssembly((pr2) new c56(new a(atomicReference, i), ww5Var, atomicReference, i));
    }

    @Override // defpackage.pr2
    public void connect(su2<? super p84> su2Var) {
        c<T> cVar;
        while (true) {
            cVar = this.c.get();
            if (cVar != null && !cVar.isDisposed()) {
                break;
            }
            c<T> cVar2 = new c<>(this.c, this.d);
            if (fra.a(this.c, cVar, cVar2)) {
                cVar = cVar2;
                break;
            }
        }
        boolean z = false;
        if (!cVar.d.get() && cVar.d.compareAndSet(false, true)) {
            z = true;
        }
        try {
            su2Var.accept(cVar);
            if (z) {
                this.b.subscribe((v76) cVar);
            }
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            throw az4.wrapOrThrow(th);
        }
    }

    @Override // defpackage.f56
    public int publishBufferSize() {
        return this.d;
    }

    @Override // defpackage.f56
    public p1d<T> publishSource() {
        return this.b;
    }

    @Override // defpackage.w47
    public p1d<T> source() {
        return this.b;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.e.subscribe(oofVar);
    }
}
