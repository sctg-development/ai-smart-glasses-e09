package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class h76<T> extends n1<T, T> {
    public final long c;

    public static final class a<T> implements v76<T>, vof {
        public final oof<? super T> a;
        public long b;
        public vof c;

        public a(oof<? super T> oofVar, long j) {
            this.a = oofVar;
            this.b = j;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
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
            long j = this.b;
            if (j != 0) {
                this.b = j - 1;
            } else {
                this.a.onNext(t);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.c, vofVar)) {
                long j = this.b;
                this.c = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(j);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            this.c.request(j);
        }
    }

    public h76(ww5<T> ww5Var, long j) {
        super(ww5Var);
        this.c = j;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c));
    }
}
