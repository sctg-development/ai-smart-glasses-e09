package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class eab<T> extends fr9<T> {
    public final deb<T> a;

    public static final class a<T> implements wgb<T>, o84 {
        public final yv9<? super T> a;
        public o84 b;
        public T c;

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
            return this.b == c94.DISPOSED;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.b = c94.DISPOSED;
            T t = this.c;
            if (t == null) {
                this.a.onComplete();
            } else {
                this.c = null;
                this.a.onSuccess(t);
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.b = c94.DISPOSED;
            this.c = null;
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.c = t;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.b, d)) {
                this.b = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public eab(deb<T> source) {
        this.a = source;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer));
    }
}
