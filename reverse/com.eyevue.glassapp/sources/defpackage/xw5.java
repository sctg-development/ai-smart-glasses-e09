package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class xw5<T> extends n1<T, Boolean> {
    public final sqc<? super T> c;

    public static final class a<T> extends lw3<Boolean> implements v76<T> {
        private static final long serialVersionUID = -3521127104134758517L;
        public final sqc<? super T> L;
        public vof M;
        public boolean N;

        public a(oof<? super Boolean> oofVar, sqc<? super T> sqcVar) {
            super(oofVar);
            this.L = sqcVar;
        }

        @Override // defpackage.lw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.M.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.N) {
                return;
            }
            this.N = true;
            complete(Boolean.TRUE);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.N) {
                exd.onError(th);
            } else {
                this.N = true;
                this.a.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.N) {
                return;
            }
            try {
                if (this.L.test(t)) {
                    return;
                }
                this.N = true;
                this.M.cancel();
                complete(Boolean.FALSE);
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

    public xw5(ww5<T> ww5Var, sqc<? super T> sqcVar) {
        super(ww5Var);
        this.c = sqcVar;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super Boolean> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c));
    }
}
