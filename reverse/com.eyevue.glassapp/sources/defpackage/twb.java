package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class twb<T, C> extends mxb<C> {
    public final mxb<? extends T> a;
    public final Callable<? extends C> b;
    public final bz0<? super C, ? super T> c;

    public static final class a<T, C> extends jw3<T, C> {
        private static final long serialVersionUID = -4767392946044436228L;
        public final bz0<? super C, ? super T> N;
        public C Q;
        public boolean X;

        public a(oof<? super C> oofVar, C c, bz0<? super C, ? super T> bz0Var) {
            super(oofVar);
            this.Q = c;
            this.N = bz0Var;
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
            C c = this.Q;
            this.Q = null;
            complete(c);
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
                this.N.accept(this.Q, t);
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

    public twb(mxb<? extends T> mxbVar, Callable<? extends C> callable, bz0<? super C, ? super T> bz0Var) {
        this.a = mxbVar;
        this.b = callable;
        this.c = bz0Var;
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
    public void subscribe(oof<? super C>[] oofVarArr) {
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
