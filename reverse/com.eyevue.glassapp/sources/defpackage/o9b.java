package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class o9b<T> extends w3<T, T> {

    public static final class a<T> implements wgb<T>, o84 {
        public final wgb<? super T> a;
        public o84 b;

        public a(wgb<? super T> downstream) {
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
            this.a.onNext(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.b, d)) {
                this.b = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public o9b(deb<T> source) {
        super(source);
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> o) {
        this.a.subscribe(new a(o));
    }
}
