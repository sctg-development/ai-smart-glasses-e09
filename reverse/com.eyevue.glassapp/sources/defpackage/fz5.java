package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class fz5<T> extends m1<T, Long> {

    public static final class a extends kw3<Long> implements u76<Object> {
        private static final long serialVersionUID = 4973004223787171406L;
        public vof L;
        public long M;

        public a(oof<? super Long> downstream) {
            super(downstream);
        }

        @Override // defpackage.kw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.L.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            complete(Long.valueOf(this.M));
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(Object t) {
            this.M++;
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

    public fz5(vw5<T> source) {
        super(source);
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super Long> s) {
        this.b.subscribe((u76) new a(s));
    }
}
