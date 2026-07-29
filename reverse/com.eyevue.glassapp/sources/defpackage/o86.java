package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class o86<T> extends m1<T, T> {

    public static final class a<T> extends kw3<T> implements u76<T> {
        private static final long serialVersionUID = -5467847744262967226L;
        public vof L;

        public a(oof<? super T> downstream) {
            super(downstream);
        }

        @Override // defpackage.kw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.L.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            T t = this.b;
            if (t != null) {
                complete(t);
            } else {
                this.a.onComplete();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.b = null;
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.b = t;
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.L, s)) {
                this.L = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
    }

    public o86(vw5<T> source) {
        super(source);
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s));
    }
}
