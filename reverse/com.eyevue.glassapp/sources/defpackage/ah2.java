package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class ah2 extends ie2 {
    public final ai2[] a;

    public static final class a extends AtomicInteger implements nh2 {
        private static final long serialVersionUID = -8360547806504310570L;
        public final nh2 a;
        public final AtomicBoolean b;
        public final xm2 c;

        public a(nh2 nh2Var, AtomicBoolean atomicBoolean, xm2 xm2Var, int i) {
            this.a = nh2Var;
            this.b = atomicBoolean;
            this.c = xm2Var;
            lazySet(i);
        }

        @Override // defpackage.nh2
        public void onComplete() {
            if (decrementAndGet() == 0 && this.b.compareAndSet(false, true)) {
                this.a.onComplete();
            }
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            this.c.dispose();
            if (this.b.compareAndSet(false, true)) {
                this.a.onError(th);
            } else {
                exd.onError(th);
            }
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.c.add(p84Var);
        }
    }

    public ah2(ai2[] ai2VarArr) {
        this.a = ai2VarArr;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        xm2 xm2Var = new xm2();
        a aVar = new a(nh2Var, new AtomicBoolean(), xm2Var, this.a.length + 1);
        nh2Var.onSubscribe(xm2Var);
        for (ai2 ai2Var : this.a) {
            if (xm2Var.isDisposed()) {
                return;
            }
            if (ai2Var == null) {
                xm2Var.dispose();
                aVar.onError(new NullPointerException("A completable source is null"));
                return;
            }
            ai2Var.subscribe(aVar);
        }
        aVar.onComplete();
    }
}
