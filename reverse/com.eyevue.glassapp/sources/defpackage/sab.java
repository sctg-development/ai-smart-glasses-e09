package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class sab<T> extends x3<T, pza<T>> {

    public static final class a<T> implements vgb<T>, p84 {
        public final vgb<? super pza<T>> a;
        public p84 b;

        public a(vgb<? super pza<T>> vgbVar) {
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
            this.a.onNext(pza.createOnComplete());
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onNext(pza.createOnError(th));
            this.a.onComplete();
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.a.onNext(pza.createOnNext(t));
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.b, p84Var)) {
                this.b = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public sab(eeb<T> eebVar) {
        super(eebVar);
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super pza<T>> vgbVar) {
        this.a.subscribe(new a(vgbVar));
    }
}
