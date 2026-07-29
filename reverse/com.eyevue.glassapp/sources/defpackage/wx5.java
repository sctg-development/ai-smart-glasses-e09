package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class wx5<T, U> extends n1<T, U> {
    public final Callable<? extends U> c;
    public final bz0<? super U, ? super T> d;

    public static final class a<T, U> extends lw3<U> implements v76<T> {
        private static final long serialVersionUID = -3589550218733891694L;
        public final bz0<? super U, ? super T> L;
        public final U M;
        public vof N;
        public boolean Q;

        public a(oof<? super U> oofVar, U u, bz0<? super U, ? super T> bz0Var) {
            super(oofVar);
            this.L = bz0Var;
            this.M = u;
        }

        @Override // defpackage.lw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.N.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.Q) {
                return;
            }
            this.Q = true;
            complete(this.M);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.Q) {
                exd.onError(th);
            } else {
                this.Q = true;
                this.a.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.Q) {
                return;
            }
            try {
                this.L.accept(this.M, t);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.N.cancel();
                onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.N, vofVar)) {
                this.N = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public wx5(ww5<T> ww5Var, Callable<? extends U> callable, bz0<? super U, ? super T> bz0Var) {
        super(ww5Var);
        this.c = callable;
        this.d = bz0Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super U> oofVar) {
        try {
            this.b.subscribe((v76) new a(oofVar, d3b.requireNonNull(this.c.call(), "The initial value supplied is null"), this.d));
        } catch (Throwable th) {
            ps4.error(th, oofVar);
        }
    }
}
