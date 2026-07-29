package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class kw9<T> extends c3<T, T> {
    public final su2<? super p84> b;
    public final su2<? super T> c;
    public final su2<? super Throwable> d;
    public final j8 e;
    public final j8 f;
    public final j8 m;

    public static final class a<T> implements zv9<T>, p84 {
        public final zv9<? super T> a;
        public final kw9<T> b;
        public p84 c;

        public a(zv9<? super T> zv9Var, kw9<T> kw9Var) {
            this.a = zv9Var;
            this.b = kw9Var;
        }

        public void a() {
            try {
                this.b.f.run();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                exd.onError(th);
            }
        }

        public void b(Throwable th) {
            try {
                this.b.d.accept(th);
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                th = new zm2(th, th2);
            }
            this.c = d94.DISPOSED;
            this.a.onError(th);
            a();
        }

        @Override // defpackage.p84
        public void dispose() {
            try {
                this.b.m.run();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                exd.onError(th);
            }
            this.c.dispose();
            this.c = d94.DISPOSED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            p84 p84Var = this.c;
            d94 d94Var = d94.DISPOSED;
            if (p84Var == d94Var) {
                return;
            }
            try {
                this.b.e.run();
                this.c = d94Var;
                this.a.onComplete();
                a();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                b(th);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.c == d94.DISPOSED) {
                exd.onError(th);
            } else {
                b(th);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                try {
                    this.b.b.accept(p84Var);
                    this.c = p84Var;
                    this.a.onSubscribe(this);
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    p84Var.dispose();
                    this.c = d94.DISPOSED;
                    vr4.error(th, this.a);
                }
            }
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            p84 p84Var = this.c;
            d94 d94Var = d94.DISPOSED;
            if (p84Var == d94Var) {
                return;
            }
            try {
                this.b.c.accept(t);
                this.c = d94Var;
                this.a.onSuccess(t);
                a();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                b(th);
            }
        }
    }

    public kw9(ow9<T> ow9Var, su2<? super p84> su2Var, su2<? super T> su2Var2, su2<? super Throwable> su2Var3, j8 j8Var, j8 j8Var2, j8 j8Var3) {
        super(ow9Var);
        this.b = su2Var;
        this.c = su2Var2;
        this.d = su2Var3;
        this.e = j8Var;
        this.f = j8Var2;
        this.m = j8Var3;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe(new a(zv9Var, this));
    }
}
