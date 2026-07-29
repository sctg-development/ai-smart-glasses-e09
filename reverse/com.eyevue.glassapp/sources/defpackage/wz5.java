package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class wz5<T> extends n1<T, T> {

    public static final class a<T> implements v76<T>, vof {
        public oof<? super T> a;
        public vof b;

        public a(oof<? super T> oofVar) {
            this.a = oofVar;
        }

        @Override // defpackage.vof
        public void cancel() {
            vof vofVar = this.b;
            this.b = rr4.INSTANCE;
            this.a = rr4.asSubscriber();
            vofVar.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            oof<? super T> oofVar = this.a;
            this.b = rr4.INSTANCE;
            this.a = rr4.asSubscriber();
            oofVar.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            oof<? super T> oofVar = this.a;
            this.b = rr4.INSTANCE;
            this.a = rr4.asSubscriber();
            oofVar.onError(th);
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

    public wz5(ww5<T> ww5Var) {
        super(ww5Var);
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar));
    }
}
