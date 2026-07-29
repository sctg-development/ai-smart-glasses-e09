package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class dyb<T, R> extends mxb<R> {
    public final mxb<? extends T> a;
    public final Callable<R> b;
    public final fz0<R, ? super T, R> c;

    public static final class a<T, R> extends jw3<T, R> {
        private static final long serialVersionUID = 8200530050639449080L;
        public final fz0<R, ? super T, R> N;
        public R Q;
        public boolean X;

        public a(oof<? super R> oofVar, R r, fz0<R, ? super T, R> fz0Var) {
            super(oofVar);
            this.Q = r;
            this.N = fz0Var;
        }

        @Override // defpackage.jw3, defpackage.lw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.L.cancel();
        }

        @Override // defpackage.jw3, defpackage.oof
        public void onComplete() {
            if (this.X) {
                return;
            }
            this.X = true;
            R r = this.Q;
            this.Q = null;
            complete(r);
        }

        @Override // defpackage.jw3, defpackage.oof
        public void onError(Throwable th) {
            if (this.X) {
                exd.onError(th);
                return;
            }
            this.X = true;
            this.Q = null;
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.X) {
                return;
            }
            try {
                this.Q = (R) d3b.requireNonNull(this.N.apply(this.Q, t), "The reducer returned a null value");
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                cancel();
                onError(th);
            }
        }

        @Override // defpackage.jw3, defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.L, vofVar)) {
                this.L = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public dyb(mxb<? extends T> mxbVar, Callable<R> callable, fz0<R, ? super T, R> fz0Var) {
        this.a = mxbVar;
        this.b = callable;
        this.c = fz0Var;
    }

    public void b(oof<?>[] oofVarArr, Throwable th) {
        for (oof<?> oofVar : oofVarArr) {
            ps4.error(th, oofVar);
        }
    }

    @Override // defpackage.mxb
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override // defpackage.mxb
    public void subscribe(oof<? super R>[] oofVarArr) {
        if (a(oofVarArr)) {
            int length = oofVarArr.length;
            oof<? super Object>[] oofVarArr2 = new oof[length];
            for (int i = 0; i < length; i++) {
                try {
                    oofVarArr2[i] = new a(oofVarArr[i], d3b.requireNonNull(this.b.call(), "The initialSupplier returned a null value"), this.c);
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    b(oofVarArr, th);
                    return;
                }
            }
            this.a.subscribe(oofVarArr2);
        }
    }
}
