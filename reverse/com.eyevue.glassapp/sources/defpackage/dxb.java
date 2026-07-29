package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class dxb<T> extends mxb<T> {
    public final mxb<T> a;
    public final sqc<? super T> b;

    public static abstract class a<T> implements dq2<T>, vof {
        public final sqc<? super T> a;
        public vof b;
        public boolean c;

        public a(sqc<? super T> sqcVar) {
            this.a = sqcVar;
        }

        @Override // defpackage.vof
        public final void cancel() {
            this.b.cancel();
        }

        @Override // defpackage.oof
        public final void onNext(T t) {
            if (tryOnNext(t) || this.c) {
                return;
            }
            this.b.request(1L);
        }

        @Override // defpackage.vof
        public final void request(long j) {
            this.b.request(j);
        }
    }

    public static final class b<T> extends a<T> {
        public final dq2<? super T> d;

        public b(dq2<? super T> dq2Var, sqc<? super T> sqcVar) {
            super(sqcVar);
            this.d = dq2Var;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.d.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.c) {
                exd.onError(th);
            } else {
                this.c = true;
                this.d.onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.b, vofVar)) {
                this.b = vofVar;
                this.d.onSubscribe(this);
            }
        }

        @Override // defpackage.dq2
        public boolean tryOnNext(T t) {
            if (!this.c) {
                try {
                    if (this.a.test(t)) {
                        return this.d.tryOnNext(t);
                    }
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    cancel();
                    onError(th);
                }
            }
            return false;
        }
    }

    public static final class c<T> extends a<T> {
        public final oof<? super T> d;

        public c(oof<? super T> oofVar, sqc<? super T> sqcVar) {
            super(sqcVar);
            this.d = oofVar;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.d.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.c) {
                exd.onError(th);
            } else {
                this.c = true;
                this.d.onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.b, vofVar)) {
                this.b = vofVar;
                this.d.onSubscribe(this);
            }
        }

        @Override // defpackage.dq2
        public boolean tryOnNext(T t) {
            if (!this.c) {
                try {
                    if (this.a.test(t)) {
                        this.d.onNext(t);
                        return true;
                    }
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    cancel();
                    onError(th);
                }
            }
            return false;
        }
    }

    public dxb(mxb<T> mxbVar, sqc<? super T> sqcVar) {
        this.a = mxbVar;
        this.b = sqcVar;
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
                oof<? super T> oofVar = oofVarArr[i];
                if (oofVar instanceof dq2) {
                    oofVarArr2[i] = new b((dq2) oofVar, this.b);
                } else {
                    oofVarArr2[i] = new c(oofVar, this.b);
                }
            }
            this.a.subscribe(oofVarArr2);
        }
    }
}
