package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ci2 extends ie2 implements nh2 {
    public static final a[] d = new a[0];
    public static final a[] e = new a[0];
    public Throwable c;
    public final AtomicBoolean b = new AtomicBoolean();
    public final AtomicReference<a[]> a = new AtomicReference<>(d);

    public static final class a extends AtomicReference<ci2> implements p84 {
        private static final long serialVersionUID = -7650903191002190468L;
        public final nh2 a;

        public a(nh2 nh2Var, ci2 ci2Var) {
            this.a = nh2Var;
            lazySet(ci2Var);
        }

        @Override // defpackage.p84
        public void dispose() {
            ci2 andSet = getAndSet(null);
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
    public static ci2 create() {
        return new ci2();
    }

    public boolean a(a aVar) {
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
            aVarArr2[length] = aVar;
        } while (!fra.a(this.a, aVarArr, aVarArr2));
        return true;
    }

    public int b() {
        return this.a.get().length;
    }

    public void c(a aVar) {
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
                aVarArr2 = d;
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

    @Override // defpackage.nh2
    public void onComplete() {
        if (this.b.compareAndSet(false, true)) {
            for (a aVar : this.a.getAndSet(e)) {
                aVar.a.onComplete();
            }
        }
    }

    @Override // defpackage.nh2
    public void onError(Throwable th) {
        d3b.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.b.compareAndSet(false, true)) {
            exd.onError(th);
            return;
        }
        this.c = th;
        for (a aVar : this.a.getAndSet(e)) {
            aVar.a.onError(th);
        }
    }

    @Override // defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        if (this.a.get() == e) {
            p84Var.dispose();
        }
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        a aVar = new a(nh2Var, this);
        nh2Var.onSubscribe(aVar);
        if (a(aVar)) {
            if (aVar.isDisposed()) {
                c(aVar);
            }
        } else {
            Throwable th = this.c;
            if (th != null) {
                nh2Var.onError(th);
            } else {
                nh2Var.onComplete();
            }
        }
    }
}
