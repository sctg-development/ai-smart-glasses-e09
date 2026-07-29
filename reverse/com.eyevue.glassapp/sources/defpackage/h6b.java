package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class h6b<T> extends w3<T, Long> {

    public static final class a implements wgb<Object>, o84 {
        public final wgb<? super Long> a;
        public o84 b;
        public long c;

        public a(wgb<? super Long> downstream) {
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
            this.a.onNext(Long.valueOf(this.c));
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(Object t) {
            this.c++;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.b, d)) {
                this.b = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public h6b(deb<T> source) {
        super(source);
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super Long> t) {
        this.a.subscribe(new a(t));
    }
}
