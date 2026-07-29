package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class i7b<T> extends x3<T, T> {
    public final su2<? super T> b;
    public final su2<? super Throwable> c;
    public final j8 d;
    public final j8 e;

    public static final class a<T> implements vgb<T>, p84 {
        public final vgb<? super T> a;
        public final su2<? super T> b;
        public final su2<? super Throwable> c;
        public final j8 d;
        public final j8 e;
        public p84 f;
        public boolean m;

        public a(vgb<? super T> vgbVar, su2<? super T> su2Var, su2<? super Throwable> su2Var2, j8 j8Var, j8 j8Var2) {
            this.a = vgbVar;
            this.b = su2Var;
            this.c = su2Var2;
            this.d = j8Var;
            this.e = j8Var2;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.f.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.f.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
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
                    ez4.throwIfFatal(th);
                    exd.onError(th);
                }
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                onError(th2);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.m) {
                exd.onError(th);
                return;
            }
            this.m = true;
            try {
                this.c.accept(th);
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                th = new zm2(th, th2);
            }
            this.a.onError(th);
            try {
                this.e.run();
            } catch (Throwable th3) {
                ez4.throwIfFatal(th3);
                exd.onError(th3);
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.m) {
                return;
            }
            try {
                this.b.accept(t);
                this.a.onNext(t);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.f.dispose();
                onError(th);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.f, p84Var)) {
                this.f = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public i7b(eeb<T> eebVar, su2<? super T> su2Var, su2<? super Throwable> su2Var2, j8 j8Var, j8 j8Var2) {
        super(eebVar);
        this.b = su2Var;
        this.c = su2Var2;
        this.d = j8Var;
        this.e = j8Var2;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b, this.c, this.d, this.e));
    }
}
