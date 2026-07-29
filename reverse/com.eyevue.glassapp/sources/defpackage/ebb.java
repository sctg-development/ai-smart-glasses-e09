package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ebb<T> extends w3<T, T> {
    public final tqc<? super Throwable> b;

    public static final class a<T> implements wgb<T>, o84 {
        public final wgb<? super T> a;
        public final tqc<? super Throwable> b;
        public o84 c;

        public a(wgb<? super T> actual, tqc<? super Throwable> predicate) {
            this.a = actual;
            this.b = predicate;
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
        public void onError(Throwable e) {
            try {
                if (this.b.test(e)) {
                    this.a.onComplete();
                } else {
                    this.a.onError(e);
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(new an2(e, th));
            }
        }

        @Override // defpackage.wgb
        public void onNext(T value) {
            this.a.onNext(value);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public ebb(deb<T> source, tqc<? super Throwable> predicate) {
        super(source);
        this.b = predicate;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
