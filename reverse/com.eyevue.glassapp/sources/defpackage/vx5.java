package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class vx5<T> extends m1<T, T> implements u76<T> {
    public static final a[] M = new a[0];
    public static final a[] N = new a[0];
    public b<T> C;
    public int F;
    public Throwable H;
    public volatile boolean L;
    public final AtomicBoolean c;
    public final int d;
    public final AtomicReference<a<T>[]> e;
    public volatile long f;
    public final b<T> m;

    public static final class a<T> extends AtomicInteger implements vof {
        private static final long serialVersionUID = 6770240836423125754L;
        public final oof<? super T> a;
        public final vx5<T> b;
        public final AtomicLong c = new AtomicLong();
        public b<T> d;
        public int e;
        public long f;

        public a(oof<? super T> downstream, vx5<T> parent) {
            this.a = downstream;
            this.b = parent;
            this.d = parent.m;
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.c.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.b.e(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.addCancel(this.c, n);
                this.b.f(this);
            }
        }
    }

    public static final class b<T> {
        public final T[] a;
        public volatile b<T> b;

        public b(int i) {
            this.a = (T[]) new Object[i];
        }
    }

    public vx5(vw5<T> source, int capacityHint) {
        super(source);
        this.d = capacityHint;
        this.c = new AtomicBoolean();
        b<T> bVar = new b<>(capacityHint);
        this.m = bVar;
        this.C = bVar;
        this.e = new AtomicReference<>(M);
    }

    public void b(a<T> consumer) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.e.get();
            if (aVarArr == N) {
                return;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = consumer;
        } while (!fra.a(this.e, aVarArr, aVarArr2));
    }

    public long c() {
        return this.f;
    }

    public boolean d() {
        return this.c.get();
    }

    public void e(a<T> consumer) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.e.get();
            int length = aVarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (aVarArr[i] == consumer) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                aVarArr2 = M;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!fra.a(this.e, aVarArr, aVarArr2));
    }

    public void f(a<T> aVar) {
        if (aVar.getAndIncrement() != 0) {
            return;
        }
        long j = aVar.f;
        int i = aVar.e;
        b<T> bVar = aVar.d;
        AtomicLong atomicLong = aVar.c;
        oof<? super T> oofVar = aVar.a;
        int i2 = this.d;
        int iAddAndGet = 1;
        while (true) {
            boolean z = this.L;
            boolean z2 = this.f == j;
            if (z && z2) {
                aVar.d = null;
                Throwable th = this.H;
                if (th != null) {
                    oofVar.onError(th);
                    return;
                } else {
                    oofVar.onComplete();
                    return;
                }
            }
            if (!z2) {
                long j2 = atomicLong.get();
                if (j2 == Long.MIN_VALUE) {
                    aVar.d = null;
                    return;
                } else if (j2 != j) {
                    if (i == i2) {
                        bVar = bVar.b;
                        i = 0;
                    }
                    oofVar.onNext(bVar.a[i]);
                    i++;
                    j++;
                }
            }
            aVar.f = j;
            aVar.e = i;
            aVar.d = bVar;
            iAddAndGet = aVar.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    public boolean hasSubscribers() {
        return this.e.get().length != 0;
    }

    @Override // defpackage.oof
    public void onComplete() {
        this.L = true;
        for (a<T> aVar : this.e.getAndSet(N)) {
            f(aVar);
        }
    }

    @Override // defpackage.oof
    public void onError(Throwable t) {
        if (this.L) {
            dxd.onError(t);
            return;
        }
        this.H = t;
        this.L = true;
        for (a<T> aVar : this.e.getAndSet(N)) {
            f(aVar);
        }
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        int i = this.F;
        if (i == this.d) {
            b<T> bVar = new b<>(i);
            bVar.a[0] = t;
            this.F = 1;
            this.C.b = bVar;
            this.C = bVar;
        } else {
            this.C.a[i] = t;
            this.F = i + 1;
        }
        this.f++;
        for (a<T> aVar : this.e.get()) {
            f(aVar);
        }
    }

    @Override // defpackage.u76, defpackage.oof
    public void onSubscribe(vof s) {
        s.request(Long.MAX_VALUE);
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> t) {
        a<T> aVar = new a<>(t, this);
        t.onSubscribe(aVar);
        b(aVar);
        if (this.c.get() || !this.c.compareAndSet(false, true)) {
            f(aVar);
        } else {
            this.b.subscribe((u76) this);
        }
    }
}
