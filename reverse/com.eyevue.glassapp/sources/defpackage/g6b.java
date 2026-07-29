package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class g6b<T> extends x3<T, Long> {

    public static final class a implements vgb<Object>, p84 {
        public final vgb<? super Long> a;
        public p84 b;
        public long c;

        public a(vgb<? super Long> vgbVar) {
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
            this.a.onNext(Long.valueOf(this.c));
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(Object obj) {
            this.c++;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.b, p84Var)) {
                this.b = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public g6b(eeb<T> eebVar) {
        super(eebVar);
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super Long> vgbVar) {
        this.a.subscribe(new a(vgbVar));
    }
}
