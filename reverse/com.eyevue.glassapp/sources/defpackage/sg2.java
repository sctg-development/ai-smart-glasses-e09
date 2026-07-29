package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class sg2 extends he2 {
    public final zh2 a;

    public static final class a implements mh2, o84 {
        public final mh2 a;
        public o84 b;

        public a(mh2 downstream) {
            this.a = downstream;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.b.dispose();
            this.b = c94.DISPOSED;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.mh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.mh2
        public void onSubscribe(o84 d) {
            if (c94.validate(this.b, d)) {
                this.b = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public sg2(zh2 source) {
        this.a = source;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        this.a.subscribe(new a(observer));
    }
}
