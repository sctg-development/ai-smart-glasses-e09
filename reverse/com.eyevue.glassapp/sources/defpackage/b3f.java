package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class b3f<T> extends vw5<T> {
    public final n2f<? extends T> b;

    public static final class a<T> extends kw3<T> implements l1f<T> {
        private static final long serialVersionUID = 187782011903685568L;
        public o84 L;

        public a(oof<? super T> downstream) {
            super(downstream);
        }

        @Override // defpackage.kw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.L.dispose();
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            if (c94.validate(this.L, d)) {
                this.L = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            complete(value);
        }
    }

    public b3f(n2f<? extends T> source) {
        this.b = source;
    }

    @Override // defpackage.vw5
    public void subscribeActual(final oof<? super T> s) {
        this.b.subscribe(new a(s));
    }
}
