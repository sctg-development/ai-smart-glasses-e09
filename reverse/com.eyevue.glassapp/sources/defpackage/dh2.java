package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class dh2 extends ie2 {
    public final ai2[] a;

    public static final class a implements nh2 {
        public final nh2 a;
        public final xm2 b;
        public final nb0 c;
        public final AtomicInteger d;

        public a(nh2 nh2Var, xm2 xm2Var, nb0 nb0Var, AtomicInteger atomicInteger) {
            this.a = nh2Var;
            this.b = xm2Var;
            this.c = nb0Var;
            this.d = atomicInteger;
        }

        public void a() {
            if (this.d.decrementAndGet() == 0) {
                Throwable thTerminate = this.c.terminate();
                if (thTerminate == null) {
                    this.a.onComplete();
                } else {
                    this.a.onError(thTerminate);
                }
            }
        }

        @Override // defpackage.nh2
        public void onComplete() {
            a();
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            if (this.c.addThrowable(th)) {
                a();
            } else {
                exd.onError(th);
            }
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.b.add(p84Var);
        }
    }

    public dh2(ai2[] ai2VarArr) {
        this.a = ai2VarArr;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        xm2 xm2Var = new xm2();
        AtomicInteger atomicInteger = new AtomicInteger(this.a.length + 1);
        nb0 nb0Var = new nb0();
        nh2Var.onSubscribe(xm2Var);
        for (ai2 ai2Var : this.a) {
            if (xm2Var.isDisposed()) {
                return;
            }
            if (ai2Var == null) {
                nb0Var.addThrowable(new NullPointerException("A completable source is null"));
                atomicInteger.decrementAndGet();
            } else {
                ai2Var.subscribe(new a(nh2Var, xm2Var, nb0Var, atomicInteger));
            }
        }
        if (atomicInteger.decrementAndGet() == 0) {
            Throwable thTerminate = nb0Var.terminate();
            if (thTerminate == null) {
                nh2Var.onComplete();
            } else {
                nh2Var.onError(thTerminate);
            }
        }
    }
}
