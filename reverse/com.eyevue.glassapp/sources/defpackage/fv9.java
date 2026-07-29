package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class fv9<T> extends b3<T, Boolean> {

    public static final class a<T> implements yv9<T>, o84 {
        public final yv9<? super Boolean> a;
        public o84 b;

        public a(yv9<? super Boolean> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.b.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.a.onSuccess(Boolean.TRUE);
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.b, d)) {
                this.b = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            this.a.onSuccess(Boolean.FALSE);
        }
    }

    public fv9(nw9<T> source) {
        super(source);
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super Boolean> observer) {
        this.a.subscribe(new a(observer));
    }
}
