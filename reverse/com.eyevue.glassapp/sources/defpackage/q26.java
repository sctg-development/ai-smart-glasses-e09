package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class q26<T> extends n1<T, T> {

    public static final class a<T> implements v76<T>, s5d<T> {
        public final oof<? super T> a;
        public vof b;

        public a(oof<? super T> oofVar) {
            this.a = oofVar;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.b.cancel();
        }

        @Override // defpackage.fxe
        public void clear() {
        }

        @Override // defpackage.fxe
        public boolean isEmpty() {
            return true;
        }

        @Override // defpackage.fxe
        public boolean offer(T t) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.b, vofVar)) {
                this.b = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() {
            return null;
        }

        @Override // defpackage.vof
        public void request(long j) {
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            return i & 2;
        }

        @Override // defpackage.fxe
        public boolean offer(T t, T t2) {
            throw new UnsupportedOperationException("Should not be called!");
        }
    }

    public q26(ww5<T> ww5Var) {
        super(ww5Var);
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar));
    }
}
