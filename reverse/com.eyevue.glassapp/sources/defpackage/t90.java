package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class t90<T> extends a56<T> {
    public static final a[] e = new a[0];
    public static final a[] f = new a[0];
    public final AtomicReference<a<T>[]> b = new AtomicReference<>(e);
    public Throwable c;
    public T d;

    public static final class a<T> extends kw3<T> {
        private static final long serialVersionUID = 5629876084736248016L;
        public final t90<T> L;

        public a(oof<? super T> actual, t90<T> parent) {
            super(actual);
            this.L = parent;
        }

        @Override // defpackage.kw3, defpackage.vof
        public void cancel() {
            if (super.tryCancel()) {
                this.L.c(this);
            }
        }

        public void onComplete() {
            if (isCancelled()) {
                return;
            }
            this.a.onComplete();
        }

        public void onError(Throwable t) {
            if (isCancelled()) {
                dxd.onError(t);
            } else {
                this.a.onError(t);
            }
        }
    }

    @iya
    @zv1
    public static <T> t90<T> create() {
        return new t90<>();
    }

    public boolean b(a<T> ps) {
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
            aVarArr2[length] = ps;
        } while (!fra.a(this.b, aVarArr, aVarArr2));
        return true;
    }

    public void c(a<T> ps) {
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
                aVarArr2 = e;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!fra.a(this.b, aVarArr, aVarArr2));
    }

    @Override // defpackage.a56
    @h1b
    @zv1
    public Throwable getThrowable() {
        if (this.b.get() == f) {
            return this.c;
        }
        return null;
    }

    @h1b
    @zv1
    public T getValue() {
        if (this.b.get() == f) {
            return this.d;
        }
        return null;
    }

    @Override // defpackage.a56
    @zv1
    public boolean hasComplete() {
        return this.b.get() == f && this.c == null;
    }

    @Override // defpackage.a56
    @zv1
    public boolean hasSubscribers() {
        return this.b.get().length != 0;
    }

    @Override // defpackage.a56
    @zv1
    public boolean hasThrowable() {
        return this.b.get() == f && this.c != null;
    }

    @zv1
    public boolean hasValue() {
        return this.b.get() == f && this.d != null;
    }

    @Override // defpackage.oof
    public void onComplete() {
        a<T>[] aVarArr = this.b.get();
        a<T>[] aVarArr2 = f;
        if (aVarArr == aVarArr2) {
            return;
        }
        T t = this.d;
        a<T>[] andSet = this.b.getAndSet(aVarArr2);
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

    @Override // defpackage.oof
    public void onError(@iya Throwable t) {
        bz4.nullCheck(t, "onError called with a null Throwable.");
        a<T>[] aVarArr = this.b.get();
        a<T>[] aVarArr2 = f;
        if (aVarArr == aVarArr2) {
            dxd.onError(t);
            return;
        }
        this.d = null;
        this.c = t;
        for (a<T> aVar : this.b.getAndSet(aVarArr2)) {
            aVar.onError(t);
        }
    }

    @Override // defpackage.oof
    public void onNext(@iya T t) {
        bz4.nullCheck(t, "onNext called with a null value.");
        if (this.b.get() == f) {
            return;
        }
        this.d = t;
    }

    @Override // defpackage.oof
    public void onSubscribe(@iya vof s) {
        if (this.b.get() == f) {
            s.cancel();
        } else {
            s.request(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.vw5
    public void subscribeActual(@iya oof<? super T> s) {
        a<T> aVar = new a<>(s, this);
        s.onSubscribe(aVar);
        if (b(aVar)) {
            if (aVar.isCancelled()) {
                c(aVar);
                return;
            }
            return;
        }
        Throwable th = this.c;
        if (th != null) {
            s.onError(th);
            return;
        }
        T t = this.d;
        if (t != null) {
            aVar.complete(t);
        } else {
            aVar.onComplete();
        }
    }
}
