package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class jx9<T> extends vw5<T> implements r47<T> {
    public final nw9<T> b;

    public static final class a<T> extends kw3<T> implements yv9<T> {
        private static final long serialVersionUID = 7603343402964826922L;
        public o84 L;

        public a(oof<? super T> downstream) {
            super(downstream);
        }

        @Override // defpackage.kw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.L.dispose();
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.L, d)) {
                this.L = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            complete(value);
        }
    }

    public jx9(nw9<T> source) {
        this.b = source;
    }

    @Override // defpackage.r47
    public nw9<T> source() {
        return this.b;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe(new a(s));
    }
}
