package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class byb<T> extends mxb<T> {
    public final mxb<T> a;
    public final su2<? super T> b;
    public final su2<? super T> c;
    public final su2<? super Throwable> d;
    public final j8 e;
    public final j8 f;
    public final su2<? super vof> g;
    public final p79 h;
    public final j8 i;

    public static final class a<T> implements v76<T>, vof {
        public final oof<? super T> a;
        public final byb<T> b;
        public vof c;
        public boolean d;

        public a(oof<? super T> oofVar, byb<T> bybVar) {
            this.a = oofVar;
            this.b = bybVar;
        }

        @Override // defpackage.vof
        public void cancel() {
            try {
                this.b.i.run();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                exd.onError(th);
            }
            this.c.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            try {
                this.b.e.run();
                this.a.onComplete();
                try {
                    this.b.f.run();
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    exd.onError(th);
                }
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.a.onError(th2);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.d) {
                exd.onError(th);
                return;
            }
            this.d = true;
            try {
                this.b.d.accept(th);
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                th = new zm2(th, th2);
            }
            this.a.onError(th);
            try {
                this.b.f.run();
            } catch (Throwable th3) {
                ez4.throwIfFatal(th3);
                exd.onError(th3);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            try {
                this.b.b.accept(t);
                this.a.onNext(t);
                try {
                    this.b.c.accept(t);
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    onError(th);
                }
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                onError(th2);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.c, vofVar)) {
                this.c = vofVar;
                try {
                    this.b.g.accept(vofVar);
                    this.a.onSubscribe(this);
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    vofVar.cancel();
                    this.a.onSubscribe(ps4.INSTANCE);
                    onError(th);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            try {
                this.b.h.accept(j);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                exd.onError(th);
            }
            this.c.request(j);
        }
    }

    public byb(mxb<T> mxbVar, su2<? super T> su2Var, su2<? super T> su2Var2, su2<? super Throwable> su2Var3, j8 j8Var, j8 j8Var2, su2<? super vof> su2Var4, p79 p79Var, j8 j8Var3) {
        this.a = mxbVar;
        this.b = (su2) d3b.requireNonNull(su2Var, "onNext is null");
        this.c = (su2) d3b.requireNonNull(su2Var2, "onAfterNext is null");
        this.d = (su2) d3b.requireNonNull(su2Var3, "onError is null");
        this.e = (j8) d3b.requireNonNull(j8Var, "onComplete is null");
        this.f = (j8) d3b.requireNonNull(j8Var2, "onAfterTerminated is null");
        this.g = (su2) d3b.requireNonNull(su2Var4, "onSubscribe is null");
        this.h = (p79) d3b.requireNonNull(p79Var, "onRequest is null");
        this.i = (j8) d3b.requireNonNull(j8Var3, "onCancel is null");
    }

    @Override // defpackage.mxb
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override // defpackage.mxb
    public void subscribe(oof<? super T>[] oofVarArr) {
        if (a(oofVarArr)) {
            int length = oofVarArr.length;
            oof<? super T>[] oofVarArr2 = new oof[length];
            for (int i = 0; i < length; i++) {
                oofVarArr2[i] = new a(oofVarArr[i], this);
            }
            this.a.subscribe(oofVarArr2);
        }
    }
}
