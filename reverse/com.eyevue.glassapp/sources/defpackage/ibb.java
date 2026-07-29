package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ibb<T> extends w3<T, T> {
    public final im6<? super Throwable, ? extends T> b;

    public static final class a<T> implements wgb<T>, o84 {
        public final wgb<? super T> a;
        public final im6<? super Throwable, ? extends T> b;
        public o84 c;

        public a(wgb<? super T> actual, im6<? super Throwable, ? extends T> valueSupplier) {
            this.a = actual;
            this.b = valueSupplier;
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
            try {
                T tApply = this.b.apply(t);
                if (tApply != null) {
                    this.a.onNext(tApply);
                    this.a.onComplete();
                } else {
                    NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                    nullPointerException.initCause(t);
                    this.a.onError(nullPointerException);
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(new an2(t, th));
            }
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public ibb(deb<T> source, im6<? super Throwable, ? extends T> valueSupplier) {
        super(source);
        this.b = valueSupplier;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> t) {
        this.a.subscribe(new a(t, this.b));
    }
}
