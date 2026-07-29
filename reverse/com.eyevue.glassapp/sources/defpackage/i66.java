package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class i66<T> extends n1<T, T> {
    public final fm6<? super ww5<Throwable>, ? extends p1d<?>> c;

    public static final class a<T> extends a66.c<T, Throwable> {
        private static final long serialVersionUID = -2680129890138081029L;

        public a(oof<? super T> oofVar, b56<Throwable> b56Var, vof vofVar) {
            super(oofVar, b56Var, vofVar);
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.L.cancel();
            this.F.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            c(th);
        }
    }

    public i66(ww5<T> ww5Var, fm6<? super ww5<Throwable>, ? extends p1d<?>> fm6Var) {
        super(ww5Var);
        this.c = fm6Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        vie vieVar = new vie(oofVar);
        b56<T> serialized = f1h.create(8).toSerialized();
        try {
            p1d p1dVar = (p1d) d3b.requireNonNull(this.c.apply(serialized), "handler returned a null Publisher");
            a66.b bVar = new a66.b(this.b);
            a aVar = new a(vieVar, serialized, bVar);
            bVar.d = aVar;
            oofVar.onSubscribe(aVar);
            p1dVar.subscribe(bVar);
            bVar.onNext(0);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            ps4.error(th, oofVar);
        }
    }
}
