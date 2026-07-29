package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class vh2 extends ie2 {
    public final ai2 a;
    public final su2<? super p84> b;
    public final su2<? super Throwable> c;
    public final j8 d;
    public final j8 e;
    public final j8 f;
    public final j8 m;

    public final class a implements nh2, p84 {
        public final nh2 a;
        public p84 b;

        public a(nh2 nh2Var) {
            this.a = nh2Var;
        }

        public void a() {
            try {
                vh2.this.f.run();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                exd.onError(th);
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            try {
                vh2.this.m.run();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                exd.onError(th);
            }
            this.b.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.nh2
        public void onComplete() {
            if (this.b == d94.DISPOSED) {
                return;
            }
            try {
                vh2.this.d.run();
                vh2.this.e.run();
                this.a.onComplete();
                a();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            if (this.b == d94.DISPOSED) {
                exd.onError(th);
                return;
            }
            try {
                vh2.this.c.accept(th);
                vh2.this.e.run();
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                th = new zm2(th, th2);
            }
            this.a.onError(th);
            a();
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            try {
                vh2.this.b.accept(p84Var);
                if (d94.validate(this.b, p84Var)) {
                    this.b = p84Var;
                    this.a.onSubscribe(this);
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                p84Var.dispose();
                this.b = d94.DISPOSED;
                vr4.error(th, this.a);
            }
        }
    }

    public vh2(ai2 ai2Var, su2<? super p84> su2Var, su2<? super Throwable> su2Var2, j8 j8Var, j8 j8Var2, j8 j8Var3, j8 j8Var4) {
        this.a = ai2Var;
        this.b = su2Var;
        this.c = su2Var2;
        this.d = j8Var;
        this.e = j8Var2;
        this.f = j8Var3;
        this.m = j8Var4;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        this.a.subscribe(new a(nh2Var));
    }
}
