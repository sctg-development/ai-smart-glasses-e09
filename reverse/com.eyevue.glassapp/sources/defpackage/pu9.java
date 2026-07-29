package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class pu9<T> extends fr9<T> implements p47 {
    public final zh2 a;

    public static final class a<T> implements mh2, o84 {
        public final yv9<? super T> a;
        public o84 b;

        public a(yv9<? super T> downstream) {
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
            this.b = c94.DISPOSED;
            this.a.onComplete();
        }

        @Override // defpackage.mh2
        public void onError(Throwable e) {
            this.b = c94.DISPOSED;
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

    public pu9(zh2 source) {
        this.a = source;
    }

    @Override // defpackage.p47
    public zh2 source() {
        return this.a;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer));
    }
}
