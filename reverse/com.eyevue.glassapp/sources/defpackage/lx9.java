package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class lx9<T> extends c4b<T> implements r47<T> {
    public final nw9<T> a;

    public static final class a<T> extends ew3<T> implements yv9<T> {
        private static final long serialVersionUID = 7603343402964826922L;
        public o84 C;

        public a(wgb<? super T> downstream) {
            super(downstream);
        }

        @Override // defpackage.ew3, defpackage.o84
        public void dispose() {
            super.dispose();
            this.C.dispose();
        }

        @Override // defpackage.yv9
        public void onComplete() {
            complete();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            error(e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.C, d)) {
                this.C = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            complete(value);
        }
    }

    public lx9(nw9<T> source) {
        this.a = source;
    }

    public static <T> yv9<T> create(wgb<? super T> downstream) {
        return new a(downstream);
    }

    @Override // defpackage.r47
    public nw9<T> source() {
        return this.a;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.a.subscribe(create(observer));
    }
}
