package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class je2 extends ie2 {
    public final ai2[] a;
    public final Iterable<? extends ai2> b;

    public static final class a implements nh2 {
        public final AtomicBoolean a;
        public final xm2 b;
        public final nh2 c;
        public p84 d;

        public a(AtomicBoolean atomicBoolean, xm2 xm2Var, nh2 nh2Var) {
            this.a = atomicBoolean;
            this.b = xm2Var;
            this.c = nh2Var;
        }

        @Override // defpackage.nh2
        public void onComplete() {
            if (this.a.compareAndSet(false, true)) {
                this.b.delete(this.d);
                this.b.dispose();
                this.c.onComplete();
            }
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            if (!this.a.compareAndSet(false, true)) {
                exd.onError(th);
                return;
            }
            this.b.delete(this.d);
            this.b.dispose();
            this.c.onError(th);
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.d = p84Var;
            this.b.add(p84Var);
        }
    }

    public je2(ai2[] ai2VarArr, Iterable<? extends ai2> iterable) {
        this.a = ai2VarArr;
        this.b = iterable;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        int length;
        ai2[] ai2VarArr = this.a;
        if (ai2VarArr == null) {
            ai2VarArr = new ai2[8];
            try {
                length = 0;
                for (ai2 ai2Var : this.b) {
                    if (ai2Var == null) {
                        vr4.error(new NullPointerException("One of the sources is null"), nh2Var);
                        return;
                    }
                    if (length == ai2VarArr.length) {
                        ai2[] ai2VarArr2 = new ai2[(length >> 2) + length];
                        System.arraycopy(ai2VarArr, 0, ai2VarArr2, 0, length);
                        ai2VarArr = ai2VarArr2;
                    }
                    int i = length + 1;
                    ai2VarArr[length] = ai2Var;
                    length = i;
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                vr4.error(th, nh2Var);
                return;
            }
        } else {
            length = ai2VarArr.length;
        }
        xm2 xm2Var = new xm2();
        nh2Var.onSubscribe(xm2Var);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        for (int i2 = 0; i2 < length; i2++) {
            ai2 ai2Var2 = ai2VarArr[i2];
            if (xm2Var.isDisposed()) {
                return;
            }
            if (ai2Var2 == null) {
                Throwable nullPointerException = new NullPointerException("One of the sources is null");
                if (!atomicBoolean.compareAndSet(false, true)) {
                    exd.onError(nullPointerException);
                    return;
                } else {
                    xm2Var.dispose();
                    nh2Var.onError(nullPointerException);
                    return;
                }
            }
            ai2Var2.subscribe(new a(atomicBoolean, xm2Var, nh2Var));
        }
        if (length == 0) {
            nh2Var.onComplete();
        }
    }
}
