package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class vs9<T> extends b3<T, T> {
    public final tu2<? super o84> b;
    public final k8 c;

    public static final class a<T> implements yv9<T>, o84 {
        public final yv9<? super T> a;
        public final tu2<? super o84> b;
        public final k8 c;
        public o84 d;

        public a(yv9<? super T> downstream, tu2<? super o84> onSubscribe, k8 onDispose) {
            this.a = downstream;
            this.b = onSubscribe;
            this.c = onDispose;
        }

        @Override // defpackage.o84
        public void dispose() {
            try {
                this.c.run();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(th);
            }
            this.d.dispose();
            this.d = c94.DISPOSED;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override // defpackage.yv9
        public void onComplete() {
            o84 o84Var = this.d;
            c94 c94Var = c94.DISPOSED;
            if (o84Var != c94Var) {
                this.d = c94Var;
                this.a.onComplete();
            }
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(@iya Throwable e) {
            o84 o84Var = this.d;
            c94 c94Var = c94.DISPOSED;
            if (o84Var == c94Var) {
                dxd.onError(e);
            } else {
                this.d = c94Var;
                this.a.onError(e);
            }
        }

        @Override // defpackage.yv9
        public void onSubscribe(@iya o84 d) {
            try {
                this.b.accept(d);
                if (c94.validate(this.d, d)) {
                    this.d = d;
                    this.a.onSubscribe(this);
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                d.dispose();
                this.d = c94.DISPOSED;
                ur4.error(th, this.a);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(@iya T t) {
            o84 o84Var = this.d;
            c94 c94Var = c94.DISPOSED;
            if (o84Var != c94Var) {
                this.d = c94Var;
                this.a.onSuccess(t);
            }
        }
    }

    public vs9(fr9<T> upstream, tu2<? super o84> onSubscribe, k8 onDispose) {
        super(upstream);
        this.b = onSubscribe;
        this.c = onDispose;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer, this.b, this.c));
    }
}
