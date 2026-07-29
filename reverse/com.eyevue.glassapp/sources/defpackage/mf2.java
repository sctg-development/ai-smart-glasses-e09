package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class mf2 extends ie2 {
    public final ai2 a;
    public final d6e b;

    public static final class a implements nh2, p84, Runnable {
        public final nh2 a;
        public final d6e b;
        public p84 c;
        public volatile boolean d;

        public a(nh2 nh2Var, d6e d6eVar) {
            this.a = nh2Var;
            this.b = d6eVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.d = true;
            this.b.scheduleDirect(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.d;
        }

        @Override // defpackage.nh2
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.a.onComplete();
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            if (this.d) {
                exd.onError(th);
            } else {
                this.a.onError(th);
            }
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.dispose();
            this.c = d94.DISPOSED;
        }
    }

    public mf2(ai2 ai2Var, d6e d6eVar) {
        this.a = ai2Var;
        this.b = d6eVar;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        this.a.subscribe(new a(nh2Var, this.b));
    }
}
