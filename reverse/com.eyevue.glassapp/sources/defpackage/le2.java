package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class le2 extends ie2 {
    public final ai2 a;
    public final ai2 b;

    public static final class a implements nh2 {
        public final AtomicReference<p84> a;
        public final nh2 b;

        public a(AtomicReference<p84> atomicReference, nh2 nh2Var) {
            this.a = atomicReference;
            this.b = nh2Var;
        }

        @Override // defpackage.nh2
        public void onComplete() {
            this.b.onComplete();
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            this.b.onError(th);
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.replace(this.a, p84Var);
        }
    }

    public static final class b extends AtomicReference<p84> implements nh2, p84 {
        private static final long serialVersionUID = -4101678820158072998L;
        public final nh2 a;
        public final ai2 b;

        public b(nh2 nh2Var, ai2 ai2Var) {
            this.a = nh2Var;
            this.b = ai2Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.nh2
        public void onComplete() {
            this.b.subscribe(new a(this, this.a));
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.setOnce(this, p84Var)) {
                this.a.onSubscribe(this);
            }
        }
    }

    public le2(ai2 ai2Var, ai2 ai2Var2) {
        this.a = ai2Var;
        this.b = ai2Var2;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        this.a.subscribe(new b(nh2Var, this.b));
    }
}
