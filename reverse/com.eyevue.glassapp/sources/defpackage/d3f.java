package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class d3f<T> extends c4b<T> {
    public final n2f<? extends T> a;

    public static final class a<T> extends ew3<T> implements l1f<T> {
        private static final long serialVersionUID = 3786543492451018833L;
        public o84 C;

        public a(wgb<? super T> downstream) {
            super(downstream);
        }

        @Override // defpackage.ew3, defpackage.o84
        public void dispose() {
            super.dispose();
            this.C.dispose();
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            error(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            if (c94.validate(this.C, d)) {
                this.C = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            complete(value);
        }
    }

    public d3f(n2f<? extends T> source) {
        this.a = source;
    }

    public static <T> l1f<T> create(wgb<? super T> downstream) {
        return new a(downstream);
    }

    @Override // defpackage.c4b
    public void subscribeActual(final wgb<? super T> observer) {
        this.a.subscribe(create(observer));
    }
}
