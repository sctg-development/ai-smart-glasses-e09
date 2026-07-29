package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class n86<T> extends n1<T, T> {

    public static final class a<T> extends lw3<T> implements v76<T> {
        private static final long serialVersionUID = -5467847744262967226L;
        public vof L;

        public a(oof<? super T> oofVar) {
            super(oofVar);
        }

        @Override // defpackage.lw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.L.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            T t = this.b;
            if (t != null) {
                complete(t);
            } else {
                this.a.onComplete();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.b = null;
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.b = t;
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.L, vofVar)) {
                this.L = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public n86(ww5<T> ww5Var) {
        super(ww5Var);
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar));
    }
}
