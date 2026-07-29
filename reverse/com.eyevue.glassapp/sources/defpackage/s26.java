package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class s26<T> extends ie2 implements mo6<T> {
    public final ww5<T> a;

    public static final class a<T> implements v76<T>, p84 {
        public final nh2 a;
        public vof b;

        public a(nh2 nh2Var) {
            this.a = nh2Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.b.cancel();
            this.b = cpf.CANCELLED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b == cpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.b = cpf.CANCELLED;
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.b = cpf.CANCELLED;
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.b, vofVar)) {
                this.b = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public s26(ww5<T> ww5Var) {
        this.a = ww5Var;
    }

    @Override // defpackage.mo6
    public ww5<T> fuseToFlowable() {
        return exd.onAssembly(new q26(this.a));
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        this.a.subscribe((v76) new a(nh2Var));
    }
}
