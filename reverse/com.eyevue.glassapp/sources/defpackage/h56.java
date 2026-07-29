package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class h56<T, R> extends m1<T, R> {
    public final im6<? super vw5<T>, ? extends p1d<? extends R>> c;
    public final int d;
    public final boolean e;

    public static final class a<T> extends vw5<T> implements u76<T> {
        public static final b[] N = new b[0];
        public static final b[] Q = new b[0];
        public volatile exe<T> C;
        public int F;
        public volatile boolean H;
        public Throwable L;
        public int M;
        public final int d;
        public final int e;
        public final boolean f;
        public final AtomicInteger b = new AtomicInteger();
        public final AtomicReference<vof> m = new AtomicReference<>();
        public final AtomicReference<b<T>[]> c = new AtomicReference<>(N);

        public a(int prefetch, boolean delayError) {
            this.d = prefetch;
            this.e = prefetch - (prefetch >> 2);
            this.f = delayError;
        }

        public boolean b(b<T> s) {
            b<T>[] bVarArr;
            b[] bVarArr2;
            do {
                bVarArr = this.c.get();
                if (bVarArr == Q) {
                    return false;
                }
                int length = bVarArr.length;
                bVarArr2 = new b[length + 1];
                System.arraycopy(bVarArr, 0, bVarArr2, 0, length);
                bVarArr2[length] = s;
            } while (!fra.a(this.c, bVarArr, bVarArr2));
            return true;
        }

        public void c() {
            for (b<T> bVar : this.c.getAndSet(Q)) {
                if (bVar.get() != Long.MIN_VALUE) {
                    bVar.a.onComplete();
                }
            }
        }

        public void d() {
            AtomicReference<b<T>[]> atomicReference;
            Throwable th;
            Throwable th2;
            if (this.b.getAndIncrement() != 0) {
                return;
            }
            exe<T> exeVar = this.C;
            int i = this.M;
            int i2 = this.e;
            boolean z = this.F != 1;
            AtomicReference<b<T>[]> atomicReference2 = this.c;
            b<T>[] bVarArr = atomicReference2.get();
            int iAddAndGet = 1;
            while (true) {
                int length = bVarArr.length;
                if (exeVar == null || length == 0) {
                    atomicReference = atomicReference2;
                } else {
                    int length2 = bVarArr.length;
                    long j = Long.MAX_VALUE;
                    long j2 = Long.MAX_VALUE;
                    int i3 = 0;
                    while (i3 < length2) {
                        b<T> bVar = bVarArr[i3];
                        AtomicReference<b<T>[]> atomicReference3 = atomicReference2;
                        long j3 = bVar.get() - bVar.c;
                        if (j3 == Long.MIN_VALUE) {
                            length--;
                        } else if (j2 > j3) {
                            j2 = j3;
                        }
                        i3++;
                        atomicReference2 = atomicReference3;
                    }
                    atomicReference = atomicReference2;
                    long j4 = 0;
                    if (length == 0) {
                        j2 = 0;
                    }
                    while (true) {
                        if (j2 != j4) {
                            if (isDisposed()) {
                                exeVar.clear();
                                return;
                            }
                            boolean z2 = this.H;
                            if (z2 && !this.f && (th2 = this.L) != null) {
                                e(th2);
                                return;
                            }
                            try {
                                T tPoll = exeVar.poll();
                                boolean z3 = tPoll == null;
                                if (z2 && z3) {
                                    Throwable th3 = this.L;
                                    if (th3 != null) {
                                        e(th3);
                                        return;
                                    } else {
                                        c();
                                        return;
                                    }
                                }
                                if (!z3) {
                                    int length3 = bVarArr.length;
                                    int i4 = 0;
                                    boolean z4 = false;
                                    while (i4 < length3) {
                                        b<T> bVar2 = bVarArr[i4];
                                        long j5 = bVar2.get();
                                        if (j5 != Long.MIN_VALUE) {
                                            if (j5 != j) {
                                                bVar2.c++;
                                            }
                                            bVar2.a.onNext(tPoll);
                                        } else {
                                            z4 = true;
                                        }
                                        i4++;
                                        j = Long.MAX_VALUE;
                                    }
                                    j2--;
                                    if (z && (i = i + 1) == i2) {
                                        this.m.get().request(i2);
                                        i = 0;
                                    }
                                    b<T>[] bVarArr2 = atomicReference.get();
                                    if (z4 || bVarArr2 != bVarArr) {
                                        bVarArr = bVarArr2;
                                    } else {
                                        j4 = 0;
                                        j = Long.MAX_VALUE;
                                    }
                                }
                                atomicReference2 = atomicReference;
                            } catch (Throwable th4) {
                                fz4.throwIfFatal(th4);
                                bpf.cancel(this.m);
                                e(th4);
                                return;
                            }
                        }
                        if (j2 == j4) {
                            if (isDisposed()) {
                                exeVar.clear();
                                return;
                            }
                            boolean z5 = this.H;
                            if (z5 && !this.f && (th = this.L) != null) {
                                e(th);
                                return;
                            }
                            if (z5 && exeVar.isEmpty()) {
                                Throwable th5 = this.L;
                                if (th5 != null) {
                                    e(th5);
                                    return;
                                } else {
                                    c();
                                    return;
                                }
                            }
                        }
                    }
                }
                this.M = i;
                iAddAndGet = this.b.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (exeVar == null) {
                    exeVar = this.C;
                }
                bVarArr = atomicReference.get();
                atomicReference2 = atomicReference;
            }
        }

        public void dispose() {
            exe<T> exeVar;
            if (this.H) {
                return;
            }
            bpf.cancel(this.m);
            if (this.b.getAndIncrement() != 0 || (exeVar = this.C) == null) {
                return;
            }
            exeVar.clear();
        }

        public void e(Throwable ex) {
            for (b<T> bVar : this.c.getAndSet(Q)) {
                if (bVar.get() != Long.MIN_VALUE) {
                    bVar.a.onError(ex);
                }
            }
        }

        public void f(b<T> s) {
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
                    } else if (bVarArr[i] == s) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    bVarArr2 = N;
                } else {
                    b[] bVarArr3 = new b[length - 1];
                    System.arraycopy(bVarArr, 0, bVarArr3, 0, i);
                    System.arraycopy(bVarArr, i + 1, bVarArr3, i, (length - i) - 1);
                    bVarArr2 = bVarArr3;
                }
            } while (!fra.a(this.c, bVarArr, bVarArr2));
        }

        public boolean isDisposed() {
            return this.m.get() == bpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.H) {
                return;
            }
            this.H = true;
            d();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.H) {
                dxd.onError(t);
                return;
            }
            this.L = t;
            this.H = true;
            d();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.H) {
                return;
            }
            if (this.F != 0 || this.C.offer(t)) {
                d();
            } else {
                this.m.get().cancel();
                onError(new qfa());
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.setOnce(this.m, s)) {
                if (s instanceof r5d) {
                    r5d r5dVar = (r5d) s;
                    int iRequestFusion = r5dVar.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.F = iRequestFusion;
                        this.C = r5dVar;
                        this.H = true;
                        d();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.F = iRequestFusion;
                        this.C = r5dVar;
                        n4d.request(s, this.d);
                        return;
                    }
                }
                this.C = n4d.createQueue(this.d);
                n4d.request(s, this.d);
            }
        }

        @Override // defpackage.vw5
        public void subscribeActual(oof<? super T> s) {
            b<T> bVar = new b<>(s, this);
            s.onSubscribe(bVar);
            if (b(bVar)) {
                if (bVar.isCancelled()) {
                    f(bVar);
                    return;
                } else {
                    d();
                    return;
                }
            }
            Throwable th = this.L;
            if (th != null) {
                s.onError(th);
            } else {
                s.onComplete();
            }
        }
    }

    public static final class b<T> extends AtomicLong implements vof {
        private static final long serialVersionUID = 8664815189257569791L;
        public final oof<? super T> a;
        public final a<T> b;
        public long c;

        public b(oof<? super T> actual, a<T> parent) {
            this.a = actual;
            this.b = parent;
        }

        @Override // defpackage.vof
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.b.f(this);
                this.b.d();
            }
        }

        public boolean isCancelled() {
            return get() == Long.MIN_VALUE;
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.addCancel(this, n);
                this.b.d();
            }
        }
    }

    public static final class c<R> implements u76<R>, vof {
        public final oof<? super R> a;
        public final a<?> b;
        public vof c;

        public c(oof<? super R> actual, a<?> processor) {
            this.a = actual;
            this.b = processor;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
            this.b.dispose();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
            this.b.dispose();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.onError(t);
            this.b.dispose();
        }

        @Override // defpackage.oof
        public void onNext(R t) {
            this.a.onNext(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                this.c = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.c.request(n);
        }
    }

    public h56(vw5<T> source, im6<? super vw5<T>, ? extends p1d<? extends R>> selector, int prefetch, boolean delayError) {
        super(source);
        this.c = selector;
        this.d = prefetch;
        this.e = delayError;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        a aVar = new a(this.d, this.e);
        try {
            p1d<? extends R> p1dVarApply = this.c.apply(aVar);
            Objects.requireNonNull(p1dVarApply, "selector returned a null Publisher");
            p1dVarApply.subscribe(new c(s, aVar));
            this.b.subscribe((u76) aVar);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            os4.error(th, s);
        }
    }
}
