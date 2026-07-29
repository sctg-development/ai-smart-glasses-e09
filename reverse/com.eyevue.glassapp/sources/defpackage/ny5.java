package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ny5<T, R> extends ww5<R> {
    public final p1d<T> b;
    public final fm6<? super T, ? extends p1d<? extends R>> c;
    public final int d;
    public final int e;
    public final zw4 f;

    public ny5(p1d<T> p1dVar, fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i, int i2, zw4 zw4Var) {
        this.b = p1dVar;
        this.c = fm6Var;
        this.d = i;
        this.e = i2;
        this.f = zw4Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        this.b.subscribe(new ky5.a(oofVar, this.c, this.d, this.e, this.f));
    }
}
