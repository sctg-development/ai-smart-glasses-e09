package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class o26<T> extends n1<T, T> {

    public static final class a<T> implements v76<T>, vof {
        public final oof<? super T> a;
        public vof b;

        public a(oof<? super T> oofVar) {
            this.a = oofVar;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.b.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.b, vofVar)) {
                this.b = vofVar;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            this.b.request(j);
        }
    }

    public o26(ww5<T> ww5Var) {
        super(ww5Var);
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar));
    }
}
