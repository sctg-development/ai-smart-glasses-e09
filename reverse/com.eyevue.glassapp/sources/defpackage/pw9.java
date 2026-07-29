package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class pw9<T> extends fr9<T> implements yv9<T> {
    public static final a[] e = new a[0];
    public static final a[] f = new a[0];
    public T c;
    public Throwable d;
    public final AtomicBoolean b = new AtomicBoolean();
    public final AtomicReference<a<T>[]> a = new AtomicReference<>(e);

    public static final class a<T> extends AtomicReference<pw9<T>> implements o84 {
        private static final long serialVersionUID = -7650903191002190468L;
        public final yv9<? super T> a;

        public a(yv9<? super T> actual, pw9<T> parent) {
            this.a = actual;
            lazySet(parent);
        }

        @Override // defpackage.o84
        public void dispose() {
            pw9<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.c(this);
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get() == null;
        }
    }

    @iya
    @zv1
    public static <T> pw9<T> create() {
        return new pw9<>();
    }

    public boolean a(a<T> inner) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.a.get();
            if (aVarArr == f) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = inner;
        } while (!fra.a(this.a, aVarArr, aVarArr2));
        return true;
    }

    public int b() {
        return this.a.get().length;
    }

    public void c(a<T> inner) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.a.get();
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
                aVarArr2 = e;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!fra.a(this.a, aVarArr, aVarArr2));
    }

    @h1b
    public Throwable getThrowable() {
        if (this.a.get() == f) {
            return this.d;
        }
        return null;
    }

    @h1b
    public T getValue() {
        if (this.a.get() == f) {
            return this.c;
        }
        return null;
    }

    public boolean hasComplete() {
        return this.a.get() == f && this.c == null && this.d == null;
    }

    public boolean hasObservers() {
        return this.a.get().length != 0;
    }

    public boolean hasThrowable() {
        return this.a.get() == f && this.d != null;
    }

    public boolean hasValue() {
        return this.a.get() == f && this.c != null;
    }

    @Override // defpackage.yv9
    public void onComplete() {
        if (this.b.compareAndSet(false, true)) {
            for (a<T> aVar : this.a.getAndSet(f)) {
                aVar.a.onComplete();
            }
        }
    }

    @Override // defpackage.yv9, defpackage.l1f
    public void onError(Throwable e2) {
        bz4.nullCheck(e2, "onError called with a null Throwable.");
        if (!this.b.compareAndSet(false, true)) {
            dxd.onError(e2);
            return;
        }
        this.d = e2;
        for (a<T> aVar : this.a.getAndSet(f)) {
            aVar.a.onError(e2);
        }
    }

    @Override // defpackage.yv9
    public void onSubscribe(o84 d) {
        if (this.a.get() == f) {
            d.dispose();
        }
    }

    @Override // defpackage.yv9
    public void onSuccess(T value) {
        bz4.nullCheck(value, "onSuccess called with a null value.");
        if (this.b.compareAndSet(false, true)) {
            this.c = value;
            for (a<T> aVar : this.a.getAndSet(f)) {
                aVar.a.onSuccess(value);
            }
        }
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> yv9Var) {
        a<T> aVar = new a<>(yv9Var, this);
        yv9Var.onSubscribe(aVar);
        if (a(aVar)) {
            if (aVar.isDisposed()) {
                c(aVar);
                return;
            }
            return;
        }
        Throwable th = this.d;
        if (th != null) {
            yv9Var.onError(th);
            return;
        }
        T t = this.c;
        if (t == null) {
            yv9Var.onComplete();
        } else {
            yv9Var.onSuccess(t);
        }
    }
}
