package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class u8b<T> extends c4b<T> implements p47 {
    public final zh2 a;

    public static final class a<T> extends f1<T> implements mh2 {
        public final wgb<? super T> a;
        public o84 b;

        public a(wgb<? super T> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.f1, defpackage.o84
        public void dispose() {
            this.b.dispose();
            this.b = c94.DISPOSED;
        }

        @Override // defpackage.f1, defpackage.o84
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

    public u8b(zh2 source) {
        this.a = source;
    }

    @Override // defpackage.p47
    public zh2 source() {
        return this.a;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.a.subscribe(new a(observer));
    }
}
