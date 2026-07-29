package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class of2 extends ie2 {
    public final ai2 a;
    public final j8 b;

    public static final class a extends AtomicInteger implements nh2, p84 {
        private static final long serialVersionUID = 4109457741734051389L;
        public final nh2 a;
        public final j8 b;
        public p84 c;

        public a(nh2 nh2Var, j8 j8Var) {
            this.a = nh2Var;
            this.b = j8Var;
        }

        public void a() {
            if (compareAndSet(0, 1)) {
                try {
                    this.b.run();
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    exd.onError(th);
                }
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.dispose();
            a();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.nh2
        public void onComplete() {
            this.a.onComplete();
            a();
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
            a();
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public of2(ai2 ai2Var, j8 j8Var) {
        this.a = ai2Var;
        this.b = j8Var;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        this.a.subscribe(new a(nh2Var, this.b));
    }
}
