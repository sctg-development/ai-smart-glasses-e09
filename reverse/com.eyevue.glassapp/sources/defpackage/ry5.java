package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ry5<T, R> extends ww5<R> {
    public final p1d<T> b;
    public final fm6<? super T, ? extends p1d<? extends R>> c;
    public final int d;
    public final zw4 e;

    public ry5(p1d<T> p1dVar, fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i, zw4 zw4Var) {
        this.b = p1dVar;
        this.c = fm6Var;
        this.d = i;
        this.e = zw4Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        if (o66.tryScalarXMapSubscribe(this.b, oofVar, this.c)) {
            return;
        }
        this.b.subscribe(gy5.subscribe(oofVar, this.c, this.d, this.e));
    }
}
