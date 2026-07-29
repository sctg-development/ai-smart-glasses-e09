package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class zw5<T> extends pxe<Boolean> implements mo6<Boolean> {
    public final ww5<T> a;
    public final sqc<? super T> b;

    public static final class a<T> implements v76<T>, p84 {
        public final m1f<? super Boolean> a;
        public final sqc<? super T> b;
        public vof c;
        public boolean d;

        public a(m1f<? super Boolean> m1fVar, sqc<? super T> sqcVar) {
            this.a = m1fVar;
            this.b = sqcVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.cancel();
            this.c = cpf.CANCELLED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c == cpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.c = cpf.CANCELLED;
            this.a.onSuccess(Boolean.TRUE);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.d) {
                exd.onError(th);
                return;
            }
            this.d = true;
            this.c = cpf.CANCELLED;
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            try {
                if (this.b.test(t)) {
                    return;
                }
                this.d = true;
                this.c.cancel();
                this.c = cpf.CANCELLED;
                this.a.onSuccess(Boolean.FALSE);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.c.cancel();
                this.c = cpf.CANCELLED;
                onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.c, vofVar)) {
                this.c = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public zw5(ww5<T> ww5Var, sqc<? super T> sqcVar) {
        this.a = ww5Var;
        this.b = sqcVar;
    }

    @Override // defpackage.mo6
    public ww5<Boolean> fuseToFlowable() {
        return exd.onAssembly(new xw5(this.a, this.b));
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super Boolean> m1fVar) {
        this.a.subscribe((v76) new a(m1fVar, this.b));
    }
}
