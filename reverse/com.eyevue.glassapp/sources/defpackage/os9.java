package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class os9<T> extends b3<T, T> {

    public static final class a<T> implements yv9<T>, o84 {
        public yv9<? super T> a;
        public o84 b;

        public a(yv9<? super T> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.a = null;
            this.b.dispose();
            this.b = c94.DISPOSED;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.b = c94.DISPOSED;
            yv9<? super T> yv9Var = this.a;
            if (yv9Var != null) {
                this.a = null;
                yv9Var.onComplete();
            }
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.b = c94.DISPOSED;
            yv9<? super T> yv9Var = this.a;
            if (yv9Var != null) {
                this.a = null;
                yv9Var.onError(e);
            }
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
            this.b = c94.DISPOSED;
            yv9<? super T> yv9Var = this.a;
            if (yv9Var != null) {
                this.a = null;
                yv9Var.onSuccess(value);
            }
        }
    }

    public os9(nw9<T> source) {
        super(source);
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer));
    }
}
