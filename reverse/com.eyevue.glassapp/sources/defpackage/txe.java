package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class txe<T> extends oxe<T> implements l1f<T> {
    public static final a[] f = new a[0];
    public static final a[] m = new a[0];
    public final n2f<? extends T> a;
    public final AtomicInteger b = new AtomicInteger();
    public final AtomicReference<a<T>[]> c = new AtomicReference<>(f);
    public T d;
    public Throwable e;

    public static final class a<T> extends AtomicBoolean implements o84 {
        private static final long serialVersionUID = 7514387411091976596L;
        public final l1f<? super T> a;
        public final txe<T> b;

        public a(l1f<? super T> actual, txe<T> parent) {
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
    }

    public txe(n2f<? extends T> source) {
        this.a = source;
    }

    public boolean a(a<T> observer) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.c.get();
            if (aVarArr == m) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = observer;
        } while (!fra.a(this.c, aVarArr, aVarArr2));
        return true;
    }

    public void b(a<T> observer) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.c.get();
            int length = aVarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (aVarArr[i] == observer) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                aVarArr2 = f;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!fra.a(this.c, aVarArr, aVarArr2));
    }

    @Override // defpackage.l1f
    public void onError(Throwable e) {
        this.e = e;
        for (a<T> aVar : this.c.getAndSet(m)) {
            if (!aVar.isDisposed()) {
                aVar.a.onError(e);
            }
        }
    }

    @Override // defpackage.l1f
    public void onSubscribe(o84 d) {
    }

    @Override // defpackage.l1f
    public void onSuccess(T value) {
        this.d = value;
        for (a<T> aVar : this.c.getAndSet(m)) {
            if (!aVar.isDisposed()) {
                aVar.a.onSuccess(value);
            }
        }
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> l1fVar) {
        a<T> aVar = new a<>(l1fVar, this);
        l1fVar.onSubscribe(aVar);
        if (a(aVar)) {
            if (aVar.isDisposed()) {
                b(aVar);
            }
            if (this.b.getAndIncrement() == 0) {
                this.a.subscribe(this);
                return;
            }
            return;
        }
        Throwable th = this.e;
        if (th != null) {
            l1fVar.onError(th);
        } else {
            l1fVar.onSuccess(this.d);
        }
    }
}
