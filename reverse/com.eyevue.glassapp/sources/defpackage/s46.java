package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class s46<T> extends n1<T, T> {
    public final fm6<? super Throwable, ? extends p1d<? extends T>> c;
    public final boolean d;

    public static final class a<T> extends xof implements v76<T> {
        private static final long serialVersionUID = 4063763155303814625L;
        public final oof<? super T> F;
        public final fm6<? super Throwable, ? extends p1d<? extends T>> H;
        public final boolean L;
        public boolean M;
        public boolean N;
        public long Q;

        public a(oof<? super T> oofVar, fm6<? super Throwable, ? extends p1d<? extends T>> fm6Var, boolean z) {
            super(false);
            this.F = oofVar;
            this.H = fm6Var;
            this.L = z;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.N) {
                return;
            }
            this.N = true;
            this.M = true;
            this.F.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.M) {
                if (this.N) {
                    exd.onError(th);
                    return;
                } else {
                    this.F.onError(th);
                    return;
                }
            }
            this.M = true;
            if (this.L && !(th instanceof Exception)) {
                this.F.onError(th);
                return;
            }
            try {
                p1d p1dVar = (p1d) d3b.requireNonNull(this.H.apply(th), "The nextSupplier returned a null Publisher");
                long j = this.Q;
                if (j != 0) {
                    produced(j);
                }
                p1dVar.subscribe(this);
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.F.onError(new zm2(th, th2));
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.N) {
                return;
            }
            if (!this.M) {
                this.Q++;
            }
            this.F.onNext(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            setSubscription(vofVar);
        }
    }

    public s46(ww5<T> ww5Var, fm6<? super Throwable, ? extends p1d<? extends T>> fm6Var, boolean z) {
        super(ww5Var);
        this.c = fm6Var;
        this.d = z;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        a aVar = new a(oofVar, this.c, this.d);
        oofVar.onSubscribe(aVar);
        this.b.subscribe((v76) aVar);
    }
}
