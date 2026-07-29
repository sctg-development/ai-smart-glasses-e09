package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class u46<T> extends n1<T, T> {
    public final fm6<? super Throwable, ? extends T> c;

    public static final class a<T> extends x1f<T, T> {
        private static final long serialVersionUID = -3740826063558713822L;
        public final fm6<? super Throwable, ? extends T> m;

        public a(oof<? super T> oofVar, fm6<? super Throwable, ? extends T> fm6Var) {
            super(oofVar);
            this.m = fm6Var;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            try {
                a(d3b.requireNonNull(this.m.apply(th), "The valueSupplier returned a null value"));
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.a.onError(new zm2(th, th2));
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
        public void onNext(T t) {
            this.d++;
            this.a.onNext((Object) t);
        }
    }

    public u46(ww5<T> ww5Var, fm6<? super Throwable, ? extends T> fm6Var) {
        super(ww5Var);
        this.c = fm6Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c));
    }
}
