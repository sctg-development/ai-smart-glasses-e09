package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class gz5<T> extends pxe<Long> implements mo6<Long> {
    public final ww5<T> a;

    public static final class a implements v76<Object>, p84 {
        public final m1f<? super Long> a;
        public vof b;
        public long c;

        public a(m1f<? super Long> m1fVar) {
            this.a = m1fVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.b.cancel();
            this.b = cpf.CANCELLED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b == cpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.b = cpf.CANCELLED;
            this.a.onSuccess(Long.valueOf(this.c));
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.b = cpf.CANCELLED;
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(Object obj) {
            this.c++;
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.b, vofVar)) {
                this.b = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public gz5(ww5<T> ww5Var) {
        this.a = ww5Var;
    }

    @Override // defpackage.mo6
    public ww5<Long> fuseToFlowable() {
        return exd.onAssembly(new ez5(this.a));
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super Long> m1fVar) {
        this.a.subscribe((v76) new a(m1fVar));
    }
}
