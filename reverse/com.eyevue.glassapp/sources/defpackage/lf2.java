package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class lf2 extends he2 {
    public final zh2 a;

    public static final class a implements mh2, o84 {
        public mh2 a;
        public o84 b;

        public a(mh2 downstream) {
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

        @Override // defpackage.mh2
        public void onComplete() {
            this.b = c94.DISPOSED;
            mh2 mh2Var = this.a;
            if (mh2Var != null) {
                this.a = null;
                mh2Var.onComplete();
            }
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            this.b = c94.DISPOSED;
            mh2 mh2Var = this.a;
            if (mh2Var != null) {
                this.a = null;
                mh2Var.onError(e);
            }
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            if (c94.validate(this.b, d)) {
                this.b = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public lf2(zh2 source) {
        this.a = source;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        this.a.subscribe(new a(observer));
    }
}
