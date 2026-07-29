package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class d56<T> extends or2<T> implements v47<T> {
    public final p1d<T> b;
    public final int c;
    public final AtomicReference<b<T>> d = new AtomicReference<>();

    public static final class a<T> extends AtomicLong implements vof {
        private static final long serialVersionUID = 2845000326761540265L;
        public final oof<? super T> a;
        public final b<T> b;
        public long c;

        public a(oof<? super T> downstream, b<T> parent) {
            this.a = downstream;
            this.b = parent;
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
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.addCancel(this, n);
                this.b.c();
            }
        }
    }

    public static final class b<T> extends AtomicInteger implements u76<T>, o84 {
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
        public volatile exe<T> f;
        public int m;

        public b(AtomicReference<b<T>> current, int bufferSize) {
            this.a = current;
            this.e = bufferSize;
        }

        public boolean a(a<T> inner) {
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
                aVarArr2[length] = inner;
            } while (!fra.a(this.d, aVarArr, aVarArr2));
            return true;
        }

        public boolean b(boolean isDone, boolean isEmpty) {
            if (!isDone || !isEmpty) {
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
            exe<T> exeVar = this.f;
            int i = this.H;
            int i2 = this.e;
            int i3 = i2 - (i2 >> 2);
            boolean z = this.m != 1;
            int iAddAndGet = 1;
            exe<T> exeVar2 = exeVar;
            int i4 = i;
            while (true) {
                if (exeVar2 != null) {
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
                                T tPoll = exeVar2.poll();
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
                                fz4.throwIfFatal(th);
                                this.b.get().cancel();
                                exeVar2.clear();
                                this.C = true;
                                e(th);
                                return;
                            }
                        }
                        if (b(this.C, exeVar2.isEmpty())) {
                            return;
                        }
                    }
                }
                this.H = i4;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (exeVar2 == null) {
                    exeVar2 = this.f;
                }
            }
        }

        public void d(a<T> inner) {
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
                    aVarArr2 = L;
                } else {
                    a[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                    System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                    aVarArr2 = aVarArr3;
                }
            } while (!fra.a(this.d, aVarArr, aVarArr2));
        }

        @Override // defpackage.o84
        public void dispose() {
            this.d.getAndSet(M);
            fra.a(this.a, this, null);
            bpf.cancel(this.b);
        }

        public void e(Throwable ex) {
            for (a<T> aVar : this.d.getAndSet(M)) {
                if (!aVar.isCancelled()) {
                    aVar.a.onError(ex);
                }
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d.get() == M;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.C = true;
            c();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.C) {
                dxd.onError(t);
                return;
            }
            this.F = t;
            this.C = true;
            c();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.m != 0 || this.f.offer(t)) {
                c();
            } else {
                onError(new qfa("Prefetch queue is full?!"));
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.setOnce(this.b, s)) {
                if (s instanceof r5d) {
                    r5d r5dVar = (r5d) s;
                    int iRequestFusion = r5dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.m = iRequestFusion;
                        this.f = r5dVar;
                        this.C = true;
                        c();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.m = iRequestFusion;
                        this.f = r5dVar;
                        s.request(this.e);
                        return;
                    }
                }
                this.f = new rcf(this.e);
                s.request(this.e);
            }
        }
    }

    public d56(p1d<T> source, int bufferSize) {
        this.b = source;
        this.c = bufferSize;
    }

    @Override // defpackage.or2
    public void connect(tu2<? super o84> connection) {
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
            connection.accept(bVar);
            if (z) {
                this.b.subscribe(bVar);
            }
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            throw bz4.wrapOrThrow(th);
        }
    }

    @Override // defpackage.or2
    public void reset() {
        b<T> bVar = this.d.get();
        if (bVar == null || !bVar.isDisposed()) {
            return;
        }
        fra.a(this.d, bVar, null);
    }

    @Override // defpackage.v47
    public p1d<T> source() {
        return this.b;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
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
        a<T> aVar = new a<>(s, bVar);
        s.onSubscribe(aVar);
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
            aVar.a.onError(th);
        } else {
            aVar.a.onComplete();
        }
    }
}
