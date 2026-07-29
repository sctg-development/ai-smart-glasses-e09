package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class re2 extends ie2 implements nh2 {
    public static final a[] e = new a[0];
    public static final a[] f = new a[0];
    public final ai2 a;
    public final AtomicReference<a[]> b = new AtomicReference<>(e);
    public final AtomicBoolean c = new AtomicBoolean();
    public Throwable d;

    public final class a extends AtomicBoolean implements p84 {
        private static final long serialVersionUID = 8943152917179642732L;
        public final nh2 a;

        public a(nh2 nh2Var) {
            this.a = nh2Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            if (compareAndSet(false, true)) {
                re2.this.b(this);
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return get();
        }
    }

    public re2(ai2 ai2Var) {
        this.a = ai2Var;
    }

    public boolean a(a aVar) {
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
            aVarArr2[length] = aVar;
        } while (!fra.a(this.b, aVarArr, aVarArr2));
        return true;
    }

    public void b(a aVar) {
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
        } while (!fra.a(this.b, aVarArr, aVarArr2));
    }

    @Override // defpackage.nh2
    public void onComplete() {
        for (a aVar : this.b.getAndSet(f)) {
            if (!aVar.get()) {
                aVar.a.onComplete();
            }
        }
    }

    @Override // defpackage.nh2
    public void onError(Throwable th) {
        this.d = th;
        for (a aVar : this.b.getAndSet(f)) {
            if (!aVar.get()) {
                aVar.a.onError(th);
            }
        }
    }

    @Override // defpackage.nh2
    public void onSubscribe(p84 p84Var) {
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        a aVar = new a(nh2Var);
        nh2Var.onSubscribe(aVar);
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
            nh2Var.onError(th);
        } else {
            nh2Var.onComplete();
        }
    }
}
