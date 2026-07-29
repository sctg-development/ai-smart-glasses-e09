package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class ha0<T> extends fof<T> {
    public static final a[] d = new a[0];
    public static final a[] e = new a[0];
    public final AtomicReference<a<T>[]> a = new AtomicReference<>(d);
    public Throwable b;
    public T c;

    public static final class a<T> extends ew3<T> {
        private static final long serialVersionUID = 5629876084736248016L;
        public final ha0<T> C;

        public a(wgb<? super T> actual, ha0<T> parent) {
            super(actual);
            this.C = parent;
        }

        @Override // defpackage.ew3, defpackage.o84
        public void dispose() {
            if (super.tryDispose()) {
                this.C.b(this);
            }
        }

        public void onComplete() {
            if (isDisposed()) {
                return;
            }
            this.a.onComplete();
        }

        public void onError(Throwable t) {
            if (isDisposed()) {
                dxd.onError(t);
            } else {
                this.a.onError(t);
            }
        }
    }

    @iya
    @zv1
    public static <T> ha0<T> create() {
        return new ha0<>();
    }

    public boolean a(a<T> ps) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.a.get();
            if (aVarArr == e) {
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
            int length = aVarArr.length;
            if (length == 0) {
                return;
            }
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
    @zv1
    public Throwable getThrowable() {
        if (this.a.get() == e) {
            return this.b;
        }
        return null;
    }

    @h1b
    @zv1
    public T getValue() {
        if (this.a.get() == e) {
            return this.c;
        }
        return null;
    }

    @Override // defpackage.fof
    @zv1
    public boolean hasComplete() {
        return this.a.get() == e && this.b == null;
    }

    @Override // defpackage.fof
    @zv1
    public boolean hasObservers() {
        return this.a.get().length != 0;
    }

    @Override // defpackage.fof
    @zv1
    public boolean hasThrowable() {
        return this.a.get() == e && this.b != null;
    }

    @zv1
    public boolean hasValue() {
        return this.a.get() == e && this.c != null;
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        a<T>[] aVarArr = this.a.get();
        a<T>[] aVarArr2 = e;
        if (aVarArr == aVarArr2) {
            return;
        }
        T t = this.c;
        a<T>[] andSet = this.a.getAndSet(aVarArr2);
        int i = 0;
        if (t == null) {
            int length = andSet.length;
            while (i < length) {
                andSet[i].onComplete();
                i++;
            }
            return;
        }
        int length2 = andSet.length;
        while (i < length2) {
            andSet[i].complete(t);
            i++;
        }
    }

    @Override // defpackage.wgb
    public void onError(Throwable t) {
        bz4.nullCheck(t, "onError called with a null Throwable.");
        a<T>[] aVarArr = this.a.get();
        a<T>[] aVarArr2 = e;
        if (aVarArr == aVarArr2) {
            dxd.onError(t);
            return;
        }
        this.c = null;
        this.b = t;
        for (a<T> aVar : this.a.getAndSet(aVarArr2)) {
            aVar.onError(t);
        }
    }

    @Override // defpackage.wgb
    public void onNext(T t) {
        bz4.nullCheck(t, "onNext called with a null value.");
        if (this.a.get() == e) {
            return;
        }
        this.c = t;
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onSubscribe(o84 d2) {
        if (this.a.get() == e) {
            d2.dispose();
        }
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        a<T> aVar = new a<>(observer, this);
        observer.onSubscribe(aVar);
        if (a(aVar)) {
            if (aVar.isDisposed()) {
                b(aVar);
                return;
            }
            return;
        }
        Throwable th = this.b;
        if (th != null) {
            observer.onError(th);
            return;
        }
        T t = this.c;
        if (t != null) {
            aVar.complete(t);
        } else {
            aVar.onComplete();
        }
    }
}
