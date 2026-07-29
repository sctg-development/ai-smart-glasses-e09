package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class cy5<T, R> extends ww5<R> {

    @g1b
    public final p1d<? extends T>[] b;

    @g1b
    public final Iterable<? extends p1d<? extends T>> c;
    public final fm6<? super Object[], ? extends R> d;
    public final int e;
    public final boolean f;

    public static final class a<T, R> extends qt0<R> {
        private static final long serialVersionUID = -5082275438355852221L;
        public int C;
        public int F;
        public volatile boolean H;
        public final AtomicLong L;
        public volatile boolean M;
        public final AtomicReference<Throwable> N;
        public final oof<? super R> a;
        public final fm6<? super Object[], ? extends R> b;
        public final b<T>[] c;
        public final ucf<Object> d;
        public final Object[] e;
        public final boolean f;
        public boolean m;

        public a(oof<? super R> oofVar, fm6<? super Object[], ? extends R> fm6Var, int i, int i2, boolean z) {
            this.a = oofVar;
            this.b = fm6Var;
            b<T>[] bVarArr = new b[i];
            for (int i3 = 0; i3 < i; i3++) {
                bVarArr[i3] = new b<>(this, i3, i2);
            }
            this.c = bVarArr;
            this.e = new Object[i];
            this.d = new ucf<>(i2);
            this.L = new AtomicLong();
            this.N = new AtomicReference<>();
            this.f = z;
        }

        public void a() {
            for (b<T> bVar : this.c) {
                bVar.cancel();
            }
        }

        public boolean b(boolean z, boolean z2, oof<?> oofVar, ucf<?> ucfVar) {
            if (this.H) {
                a();
                ucfVar.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            if (this.f) {
                if (!z2) {
                    return false;
                }
                a();
                Throwable thTerminate = az4.terminate(this.N);
                if (thTerminate == null || thTerminate == az4.a) {
                    oofVar.onComplete();
                } else {
                    oofVar.onError(thTerminate);
                }
                return true;
            }
            Throwable thTerminate2 = az4.terminate(this.N);
            if (thTerminate2 != null && thTerminate2 != az4.a) {
                a();
                ucfVar.clear();
                oofVar.onError(thTerminate2);
                return true;
            }
            if (!z2) {
                return false;
            }
            a();
            oofVar.onComplete();
            return true;
        }

        public void c() {
            oof<? super R> oofVar = this.a;
            ucf<?> ucfVar = this.d;
            int iAddAndGet = 1;
            do {
                long j = this.L.get();
                long j2 = 0;
                while (j2 != j) {
                    boolean z = this.M;
                    Object objPoll = ucfVar.poll();
                    boolean z2 = objPoll == null;
                    if (b(z, z2, oofVar, ucfVar)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    try {
                        oofVar.onNext((Object) d3b.requireNonNull(this.b.apply((Object[]) ucfVar.poll()), "The combiner returned a null value"));
                        ((b) objPoll).requestOne();
                        j2++;
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        a();
                        az4.addThrowable(this.N, th);
                        oofVar.onError(az4.terminate(this.N));
                        return;
                    }
                }
                if (j2 == j && b(this.M, ucfVar.isEmpty(), oofVar, ucfVar)) {
                    return;
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.L.addAndGet(-j2);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // defpackage.vof
        public void cancel() {
            this.H = true;
            a();
        }

        @Override // defpackage.fxe
        public void clear() {
            this.d.clear();
        }

        public void d() {
            oof<? super R> oofVar = this.a;
            ucf<Object> ucfVar = this.d;
            int iAddAndGet = 1;
            while (!this.H) {
                Throwable th = this.N.get();
                if (th != null) {
                    ucfVar.clear();
                    oofVar.onError(th);
                    return;
                }
                boolean z = this.M;
                boolean zIsEmpty = ucfVar.isEmpty();
                if (!zIsEmpty) {
                    oofVar.onNext(null);
                }
                if (z && zIsEmpty) {
                    oofVar.onComplete();
                    return;
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            ucfVar.clear();
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.m) {
                d();
            } else {
                c();
            }
        }

        public void e(int i) {
            int i2;
            synchronized (this) {
                try {
                    Object[] objArr = this.e;
                    if (objArr[i] != null && (i2 = this.F + 1) != objArr.length) {
                        this.F = i2;
                    } else {
                        this.M = true;
                        drain();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f(int i, Throwable th) {
            if (!az4.addThrowable(this.N, th)) {
                exd.onError(th);
            } else {
                if (this.f) {
                    e(i);
                    return;
                }
                a();
                this.M = true;
                drain();
            }
        }

        public void g(int i, T t) {
            boolean z;
            synchronized (this) {
                try {
                    Object[] objArr = this.e;
                    int i2 = this.C;
                    if (objArr[i] == null) {
                        i2++;
                        this.C = i2;
                    }
                    objArr[i] = t;
                    if (objArr.length == i2) {
                        this.d.offer(this.c[i], objArr.clone());
                        z = false;
                    } else {
                        z = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                this.c[i].requestOne();
            } else {
                drain();
            }
        }

        public void h(p1d<? extends T>[] p1dVarArr, int i) {
            b<T>[] bVarArr = this.c;
            for (int i2 = 0; i2 < i && !this.M && !this.H; i2++) {
                p1dVarArr[i2].subscribe(bVarArr[i2]);
            }
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return this.d.isEmpty();
        }

        @Override // defpackage.fxe
        @g1b
        public R poll() throws Exception {
            Object objPoll = this.d.poll();
            if (objPoll == null) {
                return null;
            }
            R r = (R) d3b.requireNonNull(this.b.apply((Object[]) this.d.poll()), "The combiner returned a null value");
            ((b) objPoll).requestOne();
            return r;
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.L, j);
                drain();
            }
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            if ((i & 4) != 0) {
                return 0;
            }
            int i2 = i & 2;
            this.m = i2 != 0;
            return i2;
        }
    }

    public static final class b<T> extends AtomicReference<vof> implements v76<T> {
        private static final long serialVersionUID = -8730235182291002949L;
        public final a<T, ?> a;
        public final int b;
        public final int c;
        public final int d;
        public int e;

        public b(a<T, ?> aVar, int i, int i2) {
            this.a = aVar;
            this.b = i;
            this.c = i2;
            this.d = i2 - (i2 >> 2);
        }

        public void cancel() {
            cpf.cancel(this);
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.e(this.b);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.f(this.b, th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.g(this.b, t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.setOnce(this, vofVar, this.c);
        }

        public void requestOne() {
            int i = this.e + 1;
            if (i != this.d) {
                this.e = i;
            } else {
                this.e = 0;
                get().request(i);
            }
        }
    }

    public final class c implements fm6<T, R> {
        public c() {
        }

        @Override // defpackage.fm6
        public R apply(T t) throws Exception {
            return cy5.this.d.apply(new Object[]{t});
        }
    }

    public cy5(@hya p1d<? extends T>[] p1dVarArr, @hya fm6<? super Object[], ? extends R> fm6Var, int i, boolean z) {
        this.b = p1dVarArr;
        this.c = null;
        this.d = fm6Var;
        this.e = i;
        this.f = z;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        int length;
        p1d<? extends T>[] p1dVarArr = this.b;
        if (p1dVarArr == null) {
            p1dVarArr = new p1d[8];
            try {
                Iterator it = (Iterator) d3b.requireNonNull(this.c.iterator(), "The iterator returned is null");
                length = 0;
                while (it.hasNext()) {
                    try {
                        try {
                            p1d<? extends T> p1dVar = (p1d) d3b.requireNonNull(it.next(), "The publisher returned by the iterator is null");
                            if (length == p1dVarArr.length) {
                                p1d<? extends T>[] p1dVarArr2 = new p1d[(length >> 2) + length];
                                System.arraycopy(p1dVarArr, 0, p1dVarArr2, 0, length);
                                p1dVarArr = p1dVarArr2;
                            }
                            p1dVarArr[length] = p1dVar;
                            length++;
                        } catch (Throwable th) {
                            ez4.throwIfFatal(th);
                            ps4.error(th, oofVar);
                            return;
                        }
                    } catch (Throwable th2) {
                        ez4.throwIfFatal(th2);
                        ps4.error(th2, oofVar);
                        return;
                    }
                }
            } catch (Throwable th3) {
                ez4.throwIfFatal(th3);
                ps4.error(th3, oofVar);
                return;
            }
        } else {
            length = p1dVarArr.length;
        }
        int i = length;
        if (i == 0) {
            ps4.complete(oofVar);
        } else {
            if (i == 1) {
                p1dVarArr[0].subscribe(new m36.b(oofVar, new c()));
                return;
            }
            a aVar = new a(oofVar, this.d, i, this.e, this.f);
            oofVar.onSubscribe(aVar);
            aVar.h(p1dVarArr, i);
        }
    }

    public cy5(@hya Iterable<? extends p1d<? extends T>> iterable, @hya fm6<? super Object[], ? extends R> fm6Var, int i, boolean z) {
        this.b = null;
        this.c = iterable;
        this.d = fm6Var;
        this.e = i;
        this.f = z;
    }
}
