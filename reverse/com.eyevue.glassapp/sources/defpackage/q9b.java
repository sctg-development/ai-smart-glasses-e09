package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class q9b<T> extends w3<T, T> {

    public static final class a<T> implements wgb<T>, o84 {
        public final wgb<? super T> a;
        public o84 b;

        public a(wgb<? super T> t) {
            this.a = t;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.b.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.wgb
        public void onNext(T v) {
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            this.b = d;
            this.a.onSubscribe(this);
        }
    }

    public q9b(deb<T> source) {
        super(source);
    }

    @Override // defpackage.c4b
    public void subscribeActual(final wgb<? super T> t) {
        this.a.subscribe(new a(t));
    }
}
