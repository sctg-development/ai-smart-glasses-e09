package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class qf2 extends ie2 {
    public final ai2 a;
    public final su2<? super Throwable> b;

    public final class a implements nh2 {
        public final nh2 a;

        public a(nh2 nh2Var) {
            this.a = nh2Var;
        }

        @Override // defpackage.nh2
        public void onComplete() {
            try {
                qf2.this.b.accept(null);
                this.a.onComplete();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            try {
                qf2.this.b.accept(th);
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                th = new zm2(th, th2);
            }
            this.a.onError(th);
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.a.onSubscribe(p84Var);
        }
    }

    public qf2(ai2 ai2Var, su2<? super Throwable> su2Var) {
        this.a = ai2Var;
        this.b = su2Var;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        this.a.subscribe(new a(nh2Var));
    }
}
