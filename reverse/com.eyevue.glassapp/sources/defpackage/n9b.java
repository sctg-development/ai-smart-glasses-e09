package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class n9b<T> extends x3<T, T> {

    public static final class a<T> implements vgb<T>, p84 {
        public final vgb<? super T> a;
        public p84 b;

        public a(vgb<? super T> vgbVar) {
            this.a = vgbVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.b.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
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

    public n9b(eeb<T> eebVar) {
        super(eebVar);
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar));
    }
}
