package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class m56<T> extends n1<T, T> {
    public final fz0<T, T, T> c;

    public static final class a<T> extends lw3<T> implements v76<T> {
        private static final long serialVersionUID = -4663883003264602070L;
        public final fz0<T, T, T> L;
        public vof M;

        public a(oof<? super T> oofVar, fz0<T, T, T> fz0Var) {
            super(oofVar);
            this.L = fz0Var;
        }

        @Override // defpackage.lw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.M.cancel();
            this.M = cpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            vof vofVar = this.M;
            cpf cpfVar = cpf.CANCELLED;
            if (vofVar == cpfVar) {
                return;
            }
            this.M = cpfVar;
            T t = this.b;
            if (t != null) {
                complete(t);
            } else {
                this.a.onComplete();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            vof vofVar = this.M;
            cpf cpfVar = cpf.CANCELLED;
            if (vofVar == cpfVar) {
                exd.onError(th);
            } else {
                this.M = cpfVar;
                this.a.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.M == cpf.CANCELLED) {
                return;
            }
            T t2 = this.b;
            if (t2 == null) {
                this.b = t;
                return;
            }
            try {
                this.b = (T) d3b.requireNonNull(this.L.apply(t2, t), "The reducer returned a null value");
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.M.cancel();
                onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.M, vofVar)) {
                this.M = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public m56(ww5<T> ww5Var, fz0<T, T, T> fz0Var) {
        super(ww5Var);
        this.c = fz0Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c));
    }
}
