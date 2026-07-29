package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class se2 extends he2 implements mh2 {
    public static final a[] e = new a[0];
    public static final a[] f = new a[0];
    public final zh2 a;
    public final AtomicReference<a[]> b = new AtomicReference<>(e);
    public final AtomicBoolean c = new AtomicBoolean();
    public Throwable d;

    public final class a extends AtomicBoolean implements o84 {
        private static final long serialVersionUID = 8943152917179642732L;
        public final mh2 a;

        public a(mh2 downstream) {
            this.a = downstream;
        }

        @Override // defpackage.o84
        public void dispose() {
            if (compareAndSet(false, true)) {
                se2.this.b(this);
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get();
        }
    }

    public se2(zh2 source) {
        this.a = source;
    }

    public boolean a(a inner) {
        a[] aVarArr;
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

    public void b(a inner) {
        a[] aVarArr;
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

    @Override // defpackage.mh2
    public void onComplete() {
        for (a aVar : this.b.getAndSet(f)) {
            if (!aVar.get()) {
                aVar.a.onComplete();
            }
        }
    }

    @Override // defpackage.mh2
    public void onError(Throwable e2) {
        this.d = e2;
        for (a aVar : this.b.getAndSet(f)) {
            if (!aVar.get()) {
                aVar.a.onError(e2);
            }
        }
    }

    @Override // defpackage.mh2
    public void onSubscribe(o84 d) {
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        a aVar = new a(observer);
        observer.onSubscribe(aVar);
        if (a(aVar)) {
            if (aVar.isDisposed()) {
                b(aVar);
            }
            if (this.c.compareAndSet(false, true)) {
                this.a.subscribe(this);
                return;
            }
            return;
        }
        Throwable th = this.d;
        if (th != null) {
            observer.onError(th);
        } else {
            observer.onComplete();
        }
    }
}
