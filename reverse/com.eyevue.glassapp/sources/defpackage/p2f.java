package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class p2f<T> extends oxe<T> implements l1f<T> {
    public static final a[] e = new a[0];
    public static final a[] f = new a[0];
    public T c;
    public Throwable d;
    public final AtomicBoolean b = new AtomicBoolean();
    public final AtomicReference<a<T>[]> a = new AtomicReference<>(e);

    public static final class a<T> extends AtomicReference<p2f<T>> implements o84 {
        private static final long serialVersionUID = -7650903191002190468L;
        public final l1f<? super T> a;

        public a(l1f<? super T> actual, p2f<T> parent) {
            this.a = actual;
            lazySet(parent);
        }

        @Override // defpackage.o84
        public void dispose() {
            p2f<T> andSet = getAndSet(null);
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
    public static <T> p2f<T> create() {
        return new p2f<>();
    }

    public boolean a(@iya a<T> inner) {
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

    public void c(@iya a<T> inner) {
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

    public boolean hasObservers() {
        return this.a.get().length != 0;
    }

    public boolean hasThrowable() {
        return this.a.get() == f && this.d != null;
    }

    public boolean hasValue() {
        return this.a.get() == f && this.c != null;
    }

    @Override // defpackage.l1f
    public void onError(@iya Throwable e2) {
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

    @Override // defpackage.l1f
    public void onSubscribe(@iya o84 d) {
        if (this.a.get() == f) {
            d.dispose();
        }
    }

    @Override // defpackage.l1f
    public void onSuccess(@iya T value) {
        bz4.nullCheck(value, "onSuccess called with a null value.");
        if (this.b.compareAndSet(false, true)) {
            this.c = value;
            for (a<T> aVar : this.a.getAndSet(f)) {
                aVar.a.onSuccess(value);
            }
        }
    }

    @Override // defpackage.oxe
    public void subscribeActual(@iya l1f<? super T> l1fVar) {
        a<T> aVar = new a<>(l1fVar, this);
        l1fVar.onSubscribe(aVar);
        if (a(aVar)) {
            if (aVar.isDisposed()) {
                c(aVar);
            }
        } else {
            Throwable th = this.d;
            if (th != null) {
                l1fVar.onError(th);
            } else {
                l1fVar.onSuccess(this.c);
            }
        }
    }
}
