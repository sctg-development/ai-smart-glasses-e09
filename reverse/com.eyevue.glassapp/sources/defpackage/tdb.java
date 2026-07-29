package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class tdb<T> extends x3<T, T> {
    public final long b;

    public static final class a<T> implements vgb<T>, p84 {
        public final vgb<? super T> a;
        public long b;
        public p84 c;

        public a(vgb<? super T> vgbVar, long j) {
            this.a = vgbVar;
            this.b = j;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c.isDisposed();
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
            long j = this.b;
            if (j != 0) {
                this.b = j - 1;
            } else {
                this.a.onNext(t);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public tdb(eeb<T> eebVar, long j) {
        super(eebVar);
        this.b = j;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b));
    }
}
