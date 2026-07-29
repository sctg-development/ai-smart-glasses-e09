package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class rg2 extends ie2 {
    public final ai2 a;

    public static final class a implements nh2, p84 {
        public final nh2 a;
        public p84 b;

        public a(nh2 nh2Var) {
            this.a = nh2Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.b.dispose();
            this.b = d94.DISPOSED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b.isDisposed();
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
            if (d94.validate(this.b, p84Var)) {
                this.b = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public rg2(ai2 ai2Var) {
        this.a = ai2Var;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        this.a.subscribe(new a(nh2Var));
    }
}
