package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ts9<T> extends c3<T, T> {
    public final bz0<? super T, ? super Throwable> b;

    public static final class a<T> implements zv9<T>, p84 {
        public final zv9<? super T> a;
        public final bz0<? super T, ? super Throwable> b;
        public p84 c;

        public a(zv9<? super T> zv9Var, bz0<? super T, ? super Throwable> bz0Var) {
            this.a = zv9Var;
            this.b = bz0Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.dispose();
            this.c = d94.DISPOSED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.c = d94.DISPOSED;
            try {
                this.b.accept(null, null);
                this.a.onComplete();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.c = d94.DISPOSED;
            try {
                this.b.accept(null, th);
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                th = new zm2(th, th2);
            }
            this.a.onError(th);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            this.c = d94.DISPOSED;
            try {
                this.b.accept(t, null);
                this.a.onSuccess(t);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public ts9(ow9<T> ow9Var, bz0<? super T, ? super Throwable> bz0Var) {
        super(ow9Var);
        this.b = bz0Var;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe(new a(zv9Var, this.b));
    }
}
