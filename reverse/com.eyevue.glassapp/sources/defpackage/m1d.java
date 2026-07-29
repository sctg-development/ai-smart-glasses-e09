package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class m1d<T> extends fof<T> {
    public static final a[] c = new a[0];
    public static final a[] d = new a[0];
    public final AtomicReference<a<T>[]> a = new AtomicReference<>(d);
    public Throwable b;

    public static final class a<T> extends AtomicBoolean implements o84 {
        private static final long serialVersionUID = 3562861878281475070L;
        public final wgb<? super T> a;
        public final m1d<T> b;

        public a(wgb<? super T> actual, m1d<T> parent) {
            this.a = actual;
            this.b = parent;
        }

        @Override // defpackage.o84
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.b.b(this);
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get();
        }

        public void onComplete() {
            if (get()) {
                return;
            }
            this.a.onComplete();
        }

        public void onError(Throwable t) {
            if (get()) {
                dxd.onError(t);
            } else {
                this.a.onError(t);
            }
        }

        public void onNext(T t) {
            if (get()) {
                return;
            }
            this.a.onNext(t);
        }
    }

    @iya
    @zv1
    public static <T> m1d<T> create() {
        return new m1d<>();
    }

    public boolean a(a<T> ps) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.a.get();
            if (aVarArr == c) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = ps;
        } while (!fra.a(this.a, aVarArr, aVarArr2));
        return true;
    }

    public void b(a<T> ps) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.a.get();
            if (aVarArr == c || aVarArr == d) {
                return;
            }
            int length = aVarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (aVarArr[i] == ps) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                aVarArr2 = d;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!fra.a(this.a, aVarArr, aVarArr2));
    }

    @Override // defpackage.fof
    @h1b
    @zv1
    public Throwable getThrowable() {
        if (this.a.get() == c) {
            return this.b;
        }
        return null;
    }

    @Override // defpackage.fof
    @zv1
    public boolean hasComplete() {
        return this.a.get() == c && this.b == null;
    }

    @Override // defpackage.fof
    @zv1
    public boolean hasObservers() {
        return this.a.get().length != 0;
    }

    @Override // defpackage.fof
    @zv1
    public boolean hasThrowable() {
        return this.a.get() == c && this.b != null;
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        a<T>[] aVarArr = this.a.get();
        a<T>[] aVarArr2 = c;
        if (aVarArr == aVarArr2) {
            return;
        }
        for (a<T> aVar : this.a.getAndSet(aVarArr2)) {
            aVar.onComplete();
        }
    }

    @Override // defpackage.wgb
    public void onError(Throwable t) {
        bz4.nullCheck(t, "onError called with a null Throwable.");
        a<T>[] aVarArr = this.a.get();
        a<T>[] aVarArr2 = c;
        if (aVarArr == aVarArr2) {
            dxd.onError(t);
            return;
        }
        this.b = t;
        for (a<T> aVar : this.a.getAndSet(aVarArr2)) {
            aVar.onError(t);
        }
    }

    @Override // defpackage.wgb
    public void onNext(T t) {
        bz4.nullCheck(t, "onNext called with a null value.");
        for (a<T> aVar : this.a.get()) {
            aVar.onNext(t);
        }
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onSubscribe(o84 d2) {
        if (this.a.get() == c) {
            d2.dispose();
        }
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> t) {
        a<T> aVar = new a<>(t, this);
        t.onSubscribe(aVar);
        if (a(aVar)) {
            if (aVar.isDisposed()) {
                b(aVar);
            }
        } else {
            Throwable th = this.b;
            if (th != null) {
                t.onError(th);
            } else {
                t.onComplete();
            }
        }
    }
}
