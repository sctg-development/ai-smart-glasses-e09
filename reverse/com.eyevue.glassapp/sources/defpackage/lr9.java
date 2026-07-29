package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class lr9<T> extends fr9<T> implements yv9<T> {
    public static final a[] e = new a[0];
    public static final a[] f = new a[0];
    public final AtomicReference<nw9<T>> a;
    public final AtomicReference<a<T>[]> b = new AtomicReference<>(e);
    public T c;
    public Throwable d;

    public static final class a<T> extends AtomicReference<lr9<T>> implements o84 {
        private static final long serialVersionUID = -5791853038359966195L;
        public final yv9<? super T> a;

        public a(yv9<? super T> actual, lr9<T> parent) {
            super(parent);
            this.a = actual;
        }

        @Override // defpackage.o84
        public void dispose() {
            lr9<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.b(this);
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get() == null;
        }
    }

    public lr9(nw9<T> source) {
        this.a = new AtomicReference<>(source);
    }

    public boolean a(a<T> inner) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.b.get();
            if (aVarArr == f) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = inner;
        } while (!fra.a(this.b, aVarArr, aVarArr2));
        return true;
    }

    public void b(a<T> inner) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.b.get();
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
        } while (!fra.a(this.b, aVarArr, aVarArr2));
    }

    @Override // defpackage.yv9
    public void onComplete() {
        for (a<T> aVar : this.b.getAndSet(f)) {
            if (!aVar.isDisposed()) {
                aVar.a.onComplete();
            }
        }
    }

    @Override // defpackage.yv9, defpackage.l1f
    public void onError(Throwable e2) {
        this.d = e2;
        for (a<T> aVar : this.b.getAndSet(f)) {
            if (!aVar.isDisposed()) {
                aVar.a.onError(e2);
            }
        }
    }

    @Override // defpackage.yv9
    public void onSubscribe(o84 d) {
    }

    @Override // defpackage.yv9
    public void onSuccess(T value) {
        this.c = value;
        for (a<T> aVar : this.b.getAndSet(f)) {
            if (!aVar.isDisposed()) {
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
                b(aVar);
                return;
            }
            nw9<T> andSet = this.a.getAndSet(null);
            if (andSet != null) {
                andSet.subscribe(this);
                return;
            }
            return;
        }
        if (aVar.isDisposed()) {
            return;
        }
        Throwable th = this.d;
        if (th != null) {
            yv9Var.onError(th);
            return;
        }
        T t = this.c;
        if (t != null) {
            yv9Var.onSuccess(t);
        } else {
            yv9Var.onComplete();
        }
    }
}
