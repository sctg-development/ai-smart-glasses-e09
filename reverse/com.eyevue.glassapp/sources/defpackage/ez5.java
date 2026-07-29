package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ez5<T> extends n1<T, Long> {

    public static final class a extends lw3<Long> implements v76<Object> {
        private static final long serialVersionUID = 4973004223787171406L;
        public vof L;
        public long M;

        public a(oof<? super Long> oofVar) {
            super(oofVar);
        }

        @Override // defpackage.lw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.L.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            complete(Long.valueOf(this.M));
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(Object obj) {
            this.M++;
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

    public ez5(ww5<T> ww5Var) {
        super(ww5Var);
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super Long> oofVar) {
        this.b.subscribe((v76) new a(oofVar));
    }
}
