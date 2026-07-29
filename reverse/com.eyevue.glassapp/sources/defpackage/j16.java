package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class j16<T, U> extends ww5<U> {
    public final p1d<T> b;
    public final fm6<? super T, ? extends p1d<? extends U>> c;
    public final boolean d;
    public final int e;
    public final int f;

    public j16(p1d<T> p1dVar, fm6<? super T, ? extends p1d<? extends U>> fm6Var, boolean z, int i, int i2) {
        this.b = p1dVar;
        this.c = fm6Var;
        this.d = z;
        this.e = i;
        this.f = i2;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super U> oofVar) {
        if (o66.tryScalarXMapSubscribe(this.b, oofVar, this.c)) {
            return;
        }
        this.b.subscribe(a16.subscribe(oofVar, this.c, this.d, this.e, this.f));
    }
}
