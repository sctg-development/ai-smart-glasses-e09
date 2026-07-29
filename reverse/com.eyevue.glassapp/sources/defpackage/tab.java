package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class tab<T> extends w3<T, oza<T>> {

    public static final class a<T> implements wgb<T>, o84 {
        public final wgb<? super oza<T>> a;
        public o84 b;

        public a(wgb<? super oza<T>> downstream) {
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
            this.a.onNext(oza.createOnComplete());
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.a.onNext(oza.createOnError(t));
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.a.onNext(oza.createOnNext(t));
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.b, d)) {
                this.b = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public tab(deb<T> source) {
        super(source);
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super oza<T>> t) {
        this.a.subscribe(new a(t));
    }
}
