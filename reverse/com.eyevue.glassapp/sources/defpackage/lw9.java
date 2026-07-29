package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class lw9<T> extends b3<T, T> {
    public final tu2<? super o84> b;
    public final tu2<? super T> c;
    public final tu2<? super Throwable> d;
    public final k8 e;
    public final k8 f;
    public final k8 m;

    public static final class a<T> implements yv9<T>, o84 {
        public final yv9<? super T> a;
        public final lw9<T> b;
        public o84 c;

        public a(yv9<? super T> actual, lw9<T> parent) {
            this.a = actual;
            this.b = parent;
        }

        public void a() {
            try {
                this.b.f.run();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(th);
            }
        }

        public void b(Throwable e) {
            try {
                this.b.d.accept(e);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                e = new an2(e, th);
            }
            this.c = c94.DISPOSED;
            this.a.onError(e);
            a();
        }

        @Override // defpackage.o84
        public void dispose() {
            try {
                this.b.m.run();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(th);
            }
            this.c.dispose();
            this.c = c94.DISPOSED;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.yv9
        public void onComplete() {
            o84 o84Var = this.c;
            c94 c94Var = c94.DISPOSED;
            if (o84Var == c94Var) {
                return;
            }
            try {
                this.b.e.run();
                this.c = c94Var;
                this.a.onComplete();
                a();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                b(th);
            }
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            if (this.c == c94.DISPOSED) {
                dxd.onError(e);
            } else {
                b(e);
            }
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                try {
                    this.b.b.accept(d);
                    this.c = d;
                    this.a.onSubscribe(this);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    d.dispose();
                    this.c = c94.DISPOSED;
                    ur4.error(th, this.a);
                }
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            o84 o84Var = this.c;
            c94 c94Var = c94.DISPOSED;
            if (o84Var == c94Var) {
                return;
            }
            try {
                this.b.c.accept(value);
                this.c = c94Var;
                this.a.onSuccess(value);
                a();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                b(th);
            }
        }
    }

    public lw9(nw9<T> source, tu2<? super o84> onSubscribeCall, tu2<? super T> onSuccessCall, tu2<? super Throwable> onErrorCall, k8 onCompleteCall, k8 onAfterTerminate, k8 onDispose) {
        super(source);
        this.b = onSubscribeCall;
        this.c = onSuccessCall;
        this.d = onErrorCall;
        this.e = onCompleteCall;
        this.f = onAfterTerminate;
        this.m = onDispose;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer, this));
    }
}
