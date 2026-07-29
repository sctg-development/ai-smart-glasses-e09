package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class ve2 extends ie2 {
    public final ai2[] a;

    public static final class a extends AtomicInteger implements nh2 {
        private static final long serialVersionUID = -7965400327305809232L;
        public final nh2 a;
        public final ai2[] b;
        public int c;
        public final dhe d = new dhe();

        public a(nh2 nh2Var, ai2[] ai2VarArr) {
            this.a = nh2Var;
            this.b = ai2VarArr;
        }

        public void a() {
            if (!this.d.isDisposed() && getAndIncrement() == 0) {
                ai2[] ai2VarArr = this.b;
                while (!this.d.isDisposed()) {
                    int i = this.c;
                    this.c = i + 1;
                    if (i == ai2VarArr.length) {
                        this.a.onComplete();
                        return;
                    } else {
                        ai2VarArr[i].subscribe(this);
                        if (decrementAndGet() == 0) {
                            return;
                        }
                    }
                }
            }
        }

        @Override // defpackage.nh2
        public void onComplete() {
            a();
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.d.replace(p84Var);
        }
    }

    public ve2(ai2[] ai2VarArr) {
        this.a = ai2VarArr;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        a aVar = new a(nh2Var, this.a);
        nh2Var.onSubscribe(aVar.d);
        aVar.a();
    }
}
