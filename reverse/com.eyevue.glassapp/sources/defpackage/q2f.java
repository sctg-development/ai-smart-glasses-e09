package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class q2f<T> extends pxe<T> implements m1f<T> {
    public static final a[] e = new a[0];
    public static final a[] f = new a[0];
    public T c;
    public Throwable d;
    public final AtomicBoolean b = new AtomicBoolean();
    public final AtomicReference<a<T>[]> a = new AtomicReference<>(e);

    public static final class a<T> extends AtomicReference<q2f<T>> implements p84 {
        private static final long serialVersionUID = -7650903191002190468L;
        public final m1f<? super T> a;

        public a(m1f<? super T> m1fVar, q2f<T> q2fVar) {
            this.a = m1fVar;
            lazySet(q2fVar);
        }

        @Override // defpackage.p84
        public void dispose() {
            q2f<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.c(this);
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return get() == null;
        }
    }

    @yv1
    @hya
    public static <T> q2f<T> create() {
        return new q2f<>();
    }

    public boolean a(@hya a<T> aVar) {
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
            aVarArr2[length] = aVar;
        } while (!fra.a(this.a, aVarArr, aVarArr2));
        return true;
    }

    public int b() {
        return this.a.get().length;
    }

    public void c(@hya a<T> aVar) {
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
                aVarArr2 = e;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!fra.a(this.a, aVarArr, aVarArr2));
    }

    @g1b
    public Throwable getThrowable() {
        if (this.a.get() == f) {
            return this.d;
        }
        return null;
    }

    @g1b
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

    @Override // defpackage.m1f, defpackage.nh2
    public void onError(@hya Throwable th) {
        d3b.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.b.compareAndSet(false, true)) {
            exd.onError(th);
            return;
        }
        this.d = th;
        for (a<T> aVar : this.a.getAndSet(f)) {
            aVar.a.onError(th);
        }
    }

    @Override // defpackage.m1f, defpackage.nh2
    public void onSubscribe(@hya p84 p84Var) {
        if (this.a.get() == f) {
            p84Var.dispose();
        }
    }

    @Override // defpackage.m1f
    public void onSuccess(@hya T t) {
        d3b.requireNonNull(t, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.b.compareAndSet(false, true)) {
            this.c = t;
            for (a<T> aVar : this.a.getAndSet(f)) {
                aVar.a.onSuccess(t);
            }
        }
    }

    @Override // defpackage.pxe
    public void subscribeActual(@hya m1f<? super T> m1fVar) {
        a<T> aVar = new a<>(m1fVar, this);
        m1fVar.onSubscribe(aVar);
        if (a(aVar)) {
            if (aVar.isDisposed()) {
                c(aVar);
            }
        } else {
            Throwable th = this.d;
            if (th != null) {
                m1fVar.onError(th);
            } else {
                m1fVar.onSuccess(this.c);
            }
        }
    }
}
