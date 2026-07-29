package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class udb<T> extends w3<T, T> {
    public final long b;

    public static final class a<T> implements wgb<T>, o84 {
        public final wgb<? super T> a;
        public long b;
        public o84 c;

        public a(wgb<? super T> actual, long n) {
            this.a = actual;
            this.b = n;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            long j = this.b;
            if (j != 0) {
                this.b = j - 1;
            } else {
                this.a.onNext(t);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public udb(deb<T> source, long n) {
        super(source);
        this.b = n;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
