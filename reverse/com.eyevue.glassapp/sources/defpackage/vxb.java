package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class vxb<T, R> extends mxb<R> {
    public final mxb<T> a;
    public final fm6<? super T, ? extends R> b;

    public static final class a<T, R> implements dq2<T>, vof {
        public final dq2<? super R> a;
        public final fm6<? super T, ? extends R> b;
        public vof c;
        public boolean d;

        public a(dq2<? super R> dq2Var, fm6<? super T, ? extends R> fm6Var) {
            this.a = dq2Var;
            this.b = fm6Var;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.d) {
                exd.onError(th);
            } else {
                this.d = true;
                this.a.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            try {
                this.a.onNext(d3b.requireNonNull(this.b.apply(t), "The mapper returned a null value"));
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                cancel();
                onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.c, vofVar)) {
                this.c = vofVar;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            this.c.request(j);
        }

        @Override // defpackage.dq2
        public boolean tryOnNext(T t) {
            if (this.d) {
                return false;
            }
            try {
                return this.a.tryOnNext(d3b.requireNonNull(this.b.apply(t), "The mapper returned a null value"));
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                cancel();
                onError(th);
                return false;
            }
        }
    }

    public static final class b<T, R> implements v76<T>, vof {
        public final oof<? super R> a;
        public final fm6<? super T, ? extends R> b;
        public vof c;
        public boolean d;

        public b(oof<? super R> oofVar, fm6<? super T, ? extends R> fm6Var) {
            this.a = oofVar;
            this.b = fm6Var;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.d) {
                exd.onError(th);
            } else {
                this.d = true;
                this.a.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            try {
                this.a.onNext(d3b.requireNonNull(this.b.apply(t), "The mapper returned a null value"));
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                cancel();
                onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.c, vofVar)) {
                this.c = vofVar;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            this.c.request(j);
        }
    }

    public vxb(mxb<T> mxbVar, fm6<? super T, ? extends R> fm6Var) {
        this.a = mxbVar;
        this.b = fm6Var;
    }

    @Override // defpackage.mxb
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override // defpackage.mxb
    public void subscribe(oof<? super R>[] oofVarArr) {
        if (a(oofVarArr)) {
            int length = oofVarArr.length;
            oof<? super T>[] oofVarArr2 = new oof[length];
            for (int i = 0; i < length; i++) {
                oof<? super R> oofVar = oofVarArr[i];
                if (oofVar instanceof dq2) {
                    oofVarArr2[i] = new a((dq2) oofVar, this.b);
                } else {
                    oofVarArr2[i] = new b(oofVar, this.b);
                }
            }
            this.a.subscribe(oofVarArr2);
        }
    }
}
