package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class sxe<T> extends pxe<T> implements m1f<T> {
    public static final a[] f = new a[0];
    public static final a[] m = new a[0];
    public final o2f<? extends T> a;
    public final AtomicInteger b = new AtomicInteger();
    public final AtomicReference<a<T>[]> c = new AtomicReference<>(f);
    public T d;
    public Throwable e;

    public static final class a<T> extends AtomicBoolean implements p84 {
        private static final long serialVersionUID = 7514387411091976596L;
        public final m1f<? super T> a;
        public final sxe<T> b;

        public a(m1f<? super T> m1fVar, sxe<T> sxeVar) {
            this.a = m1fVar;
            this.b = sxeVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.b.b(this);
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return get();
        }
    }

    public sxe(o2f<? extends T> o2fVar) {
        this.a = o2fVar;
    }

    public boolean a(a<T> aVar) {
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
            aVarArr2[length] = aVar;
        } while (!fra.a(this.c, aVarArr, aVarArr2));
        return true;
    }

    public void b(a<T> aVar) {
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
                aVarArr2 = f;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!fra.a(this.c, aVarArr, aVarArr2));
    }

    @Override // defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        this.e = th;
        for (a<T> aVar : this.c.getAndSet(m)) {
            if (!aVar.isDisposed()) {
                aVar.a.onError(th);
            }
        }
    }

    @Override // defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
    }

    @Override // defpackage.m1f
    public void onSuccess(T t) {
        this.d = t;
        for (a<T> aVar : this.c.getAndSet(m)) {
            if (!aVar.isDisposed()) {
                aVar.a.onSuccess(t);
            }
        }
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        a<T> aVar = new a<>(m1fVar, this);
        m1fVar.onSubscribe(aVar);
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
            m1fVar.onError(th);
        } else {
            m1fVar.onSuccess(this.d);
        }
    }
}
