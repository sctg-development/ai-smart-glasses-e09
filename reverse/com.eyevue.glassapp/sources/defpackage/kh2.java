package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class kh2 extends ie2 {
    public final ai2 a;
    public final d6e b;

    public static final class a extends AtomicReference<p84> implements nh2, p84, Runnable {
        private static final long serialVersionUID = 8571289934935992137L;
        public final nh2 a;
        public final d6e b;
        public Throwable c;

        public a(nh2 nh2Var, d6e d6eVar) {
            this.a = nh2Var;
            this.b = d6eVar;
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
            d94.replace(this, this.b.scheduleDirect(this));
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            this.c = th;
            d94.replace(this, this.b.scheduleDirect(this));
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.setOnce(this, p84Var)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.c;
            if (th == null) {
                this.a.onComplete();
            } else {
                this.c = null;
                this.a.onError(th);
            }
        }
    }

    public kh2(ai2 ai2Var, d6e d6eVar) {
        this.a = ai2Var;
        this.b = d6eVar;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        this.a.subscribe(new a(nh2Var, this.b));
    }
}
