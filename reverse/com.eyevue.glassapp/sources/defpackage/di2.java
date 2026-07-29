package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class di2 extends ie2 {
    public final ai2 a;
    public final d6e b;

    public static final class a extends AtomicReference<p84> implements nh2, p84, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        public final nh2 a;
        public final dhe b = new dhe();
        public final ai2 c;

        public a(nh2 nh2Var, ai2 ai2Var) {
            this.a = nh2Var;
            this.c = ai2Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
            this.b.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.nh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.subscribe(this);
        }
    }

    public di2(ai2 ai2Var, d6e d6eVar) {
        this.a = ai2Var;
        this.b = d6eVar;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        a aVar = new a(nh2Var, this.a);
        nh2Var.onSubscribe(aVar);
        aVar.b.replace(this.b.scheduleDirect(aVar));
    }
}
