package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class bi2 extends he2 implements mh2 {
    public static final a[] d = new a[0];
    public static final a[] e = new a[0];
    public Throwable c;
    public final AtomicBoolean b = new AtomicBoolean();
    public final AtomicReference<a[]> a = new AtomicReference<>(d);

    public static final class a extends AtomicReference<bi2> implements o84 {
        private static final long serialVersionUID = -7650903191002190468L;
        public final mh2 a;

        public a(mh2 actual, bi2 parent) {
            this.a = actual;
            lazySet(parent);
        }

        @Override // defpackage.o84
        public void dispose() {
            bi2 andSet = getAndSet(null);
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
    public static bi2 create() {
        return new bi2();
    }

    public boolean a(a inner) {
        a[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.a.get();
            if (aVarArr == e) {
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

    public void c(a inner) {
        a[] aVarArr;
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
                aVarArr2 = d;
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
        if (this.a.get() == e) {
            return this.c;
        }
        return null;
    }

    public boolean hasComplete() {
        return this.a.get() == e && this.c == null;
    }

    public boolean hasObservers() {
        return this.a.get().length != 0;
    }

    public boolean hasThrowable() {
        return this.a.get() == e && this.c != null;
    }

    @Override // defpackage.mh2
    public void onComplete() {
        if (this.b.compareAndSet(false, true)) {
            for (a aVar : this.a.getAndSet(e)) {
                aVar.a.onComplete();
            }
        }
    }

    @Override // defpackage.mh2
    public void onError(Throwable e2) {
        bz4.nullCheck(e2, "onError called with a null Throwable.");
        if (!this.b.compareAndSet(false, true)) {
            dxd.onError(e2);
            return;
        }
        this.c = e2;
        for (a aVar : this.a.getAndSet(e)) {
            aVar.a.onError(e2);
        }
    }

    @Override // defpackage.mh2
    public void onSubscribe(o84 d2) {
        if (this.a.get() == e) {
            d2.dispose();
        }
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        a aVar = new a(observer, this);
        observer.onSubscribe(aVar);
        if (a(aVar)) {
            if (aVar.isDisposed()) {
                c(aVar);
            }
        } else {
            Throwable th = this.c;
            if (th != null) {
                observer.onError(th);
            } else {
                observer.onComplete();
            }
        }
    }
}
