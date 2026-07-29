package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class y6b<T> extends x3<T, T> {

    public static final class a<T> implements vgb<T>, p84 {
        public vgb<? super T> a;
        public p84 b;

        public a(vgb<? super T> vgbVar) {
            this.a = vgbVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            p84 p84Var = this.b;
            this.b = rr4.INSTANCE;
            this.a = rr4.asObserver();
            p84Var.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            vgb<? super T> vgbVar = this.a;
            this.b = rr4.INSTANCE;
            this.a = rr4.asObserver();
            vgbVar.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            vgb<? super T> vgbVar = this.a;
            this.b = rr4.INSTANCE;
            this.a = rr4.asObserver();
            vgbVar.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.b, p84Var)) {
                this.b = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public y6b(eeb<T> eebVar) {
        super(eebVar);
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar));
    }
}
