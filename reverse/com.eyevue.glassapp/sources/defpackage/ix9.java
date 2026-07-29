package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ix9<T> extends ww5<T> implements s47<T> {
    public final ow9<T> b;

    public static final class a<T> extends lw3<T> implements zv9<T> {
        private static final long serialVersionUID = 7603343402964826922L;
        public p84 L;

        public a(oof<? super T> oofVar) {
            super(oofVar);
        }

        @Override // defpackage.lw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.L.dispose();
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.L, p84Var)) {
                this.L = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            complete(t);
        }
    }

    public ix9(ow9<T> ow9Var) {
        this.b = ow9Var;
    }

    @Override // defpackage.s47
    public ow9<T> source() {
        return this.b;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe(new a(oofVar));
    }
}
