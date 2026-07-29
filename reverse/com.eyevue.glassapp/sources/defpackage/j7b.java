package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class j7b<T> extends w3<T, T> {
    public final tu2<? super T> b;
    public final tu2<? super Throwable> c;
    public final k8 d;
    public final k8 e;

    public static final class a<T> implements wgb<T>, o84 {
        public final wgb<? super T> a;
        public final tu2<? super T> b;
        public final tu2<? super Throwable> c;
        public final k8 d;
        public final k8 e;
        public o84 f;
        public boolean m;

        public a(wgb<? super T> actual, tu2<? super T> onNext, tu2<? super Throwable> onError, k8 onComplete, k8 onAfterTerminate) {
            this.a = actual;
            this.b = onNext;
            this.c = onError;
            this.d = onComplete;
            this.e = onAfterTerminate;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.f.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.f.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.m) {
                return;
            }
            try {
                this.d.run();
                this.m = true;
                this.a.onComplete();
                try {
                    this.e.run();
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    dxd.onError(th);
                }
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                onError(th2);
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.m) {
                dxd.onError(t);
                return;
            }
            this.m = true;
            try {
                this.c.accept(t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                t = new an2(t, th);
            }
            this.a.onError(t);
            try {
                this.e.run();
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                dxd.onError(th2);
            }
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.m) {
                return;
            }
            try {
                this.b.accept(t);
                this.a.onNext(t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.f.dispose();
                onError(th);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.f, d)) {
                this.f = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public j7b(deb<T> source, tu2<? super T> onNext, tu2<? super Throwable> onError, k8 onComplete, k8 onAfterTerminate) {
        super(source);
        this.b = onNext;
        this.c = onError;
        this.d = onComplete;
        this.e = onAfterTerminate;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> t) {
        this.a.subscribe(new a(t, this.b, this.c, this.d, this.e));
    }
}
