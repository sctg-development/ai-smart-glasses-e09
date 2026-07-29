package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class z6b<T> extends w3<T, T> {

    public static final class a<T> implements wgb<T>, o84 {
        public wgb<? super T> a;
        public o84 b;

        public a(wgb<? super T> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.o84
        public void dispose() {
            o84 o84Var = this.b;
            this.b = qr4.INSTANCE;
            this.a = qr4.asObserver();
            o84Var.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            wgb<? super T> wgbVar = this.a;
            this.b = qr4.INSTANCE;
            this.a = qr4.asObserver();
            wgbVar.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            wgb<? super T> wgbVar = this.a;
            this.b = qr4.INSTANCE;
            this.a = qr4.asObserver();
            wgbVar.onError(t);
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

    public z6b(deb<T> source) {
        super(source);
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.a.subscribe(new a(observer));
    }
}
