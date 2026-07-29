package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class oh2 extends ie2 {
    public final ai2 a;
    public final sqc<? super Throwable> b;

    public final class a implements nh2 {
        public final nh2 a;

        public a(nh2 nh2Var) {
            this.a = nh2Var;
        }

        @Override // defpackage.nh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            try {
                if (oh2.this.b.test(th)) {
                    this.a.onComplete();
                } else {
                    this.a.onError(th);
                }
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.a.onError(new zm2(th, th2));
            }
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.a.onSubscribe(p84Var);
        }
    }

    public oh2(ai2 ai2Var, sqc<? super Throwable> sqcVar) {
        this.a = ai2Var;
        this.b = sqcVar;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        this.a.subscribe(new a(nh2Var));
    }
}
