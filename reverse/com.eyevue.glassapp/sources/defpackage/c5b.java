package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class c5b<T> extends x3<T, T> implements vgb<T> {
    public static final a[] L = new a[0];
    public static final a[] M = new a[0];
    public int C;
    public Throwable F;
    public volatile boolean H;
    public final AtomicBoolean b;
    public final int c;
    public final AtomicReference<a<T>[]> d;
    public volatile long e;
    public final b<T> f;
    public b<T> m;

    public static final class a<T> extends AtomicInteger implements p84 {
        private static final long serialVersionUID = 6770240836423125754L;
        public final vgb<? super T> a;
        public final c5b<T> b;
        public b<T> c;
        public int d;
        public long e;
        public volatile boolean f;

        public a(vgb<? super T> vgbVar, c5b<T> c5bVar) {
            this.a = vgbVar;
            this.b = c5bVar;
            this.c = c5bVar.f;
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.f) {
                return;
            }
            this.f = true;
            this.b.d(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.f;
        }
    }

    public static final class b<T> {
        public final T[] a;
        public volatile b<T> b;

        public b(int i) {
            this.a = (T[]) new Object[i];
        }
    }

    public c5b(Observable<T> observable, int i) {
        super(observable);
        this.c = i;
        this.b = new AtomicBoolean();
        b<T> bVar = new b<>(i);
        this.f = bVar;
        this.m = bVar;
        this.d = new AtomicReference<>(L);
    }

    public void a(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.d.get();
            if (aVarArr == M) {
                return;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!fra.a(this.d, aVarArr, aVarArr2));
    }

    public long b() {
        return this.e;
    }

    public boolean c() {
        return this.b.get();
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

    public void e(a<T> aVar) {
        if (aVar.getAndIncrement() != 0) {
            return;
        }
        long j = aVar.e;
        int i = aVar.d;
        b<T> bVar = aVar.c;
        vgb<? super T> vgbVar = aVar.a;
        int i2 = this.c;
        int iAddAndGet = 1;
        while (!aVar.f) {
            boolean z = this.H;
            boolean z2 = this.e == j;
            if (z && z2) {
                aVar.c = null;
                Throwable th = this.F;
                if (th != null) {
                    vgbVar.onError(th);
                    return;
                } else {
                    vgbVar.onComplete();
                    return;
                }
            }
            if (z2) {
                aVar.e = j;
                aVar.d = i;
                aVar.c = bVar;
                iAddAndGet = aVar.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                if (i == i2) {
                    bVar = bVar.b;
                    i = 0;
                }
                vgbVar.onNext(bVar.a[i]);
                i++;
                j++;
            }
        }
        aVar.c = null;
    }

    public boolean hasObservers() {
        return this.d.get().length != 0;
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
    public void onComplete() {
        this.H = true;
        for (a<T> aVar : this.d.getAndSet(M)) {
            e(aVar);
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        this.F = th;
        this.H = true;
        for (a<T> aVar : this.d.getAndSet(M)) {
            e(aVar);
        }
    }

    @Override // defpackage.vgb
    public void onNext(T t) {
        int i = this.C;
        if (i == this.c) {
            b<T> bVar = new b<>(i);
            bVar.a[0] = t;
            this.C = 1;
            this.m.b = bVar;
            this.m = bVar;
        } else {
            this.m.a[i] = t;
            this.C = i + 1;
        }
        this.e++;
        for (a<T> aVar : this.d.get()) {
            e(aVar);
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        a<T> aVar = new a<>(vgbVar, this);
        vgbVar.onSubscribe(aVar);
        a(aVar);
        if (this.b.get() || !this.b.compareAndSet(false, true)) {
            e(aVar);
        } else {
            this.a.subscribe(this);
        }
    }
}
