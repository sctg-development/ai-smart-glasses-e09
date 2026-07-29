package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ywb<T, R> extends mxb<R> {
    public final mxb<T> a;
    public final fm6<? super T, ? extends p1d<? extends R>> b;
    public final int c;
    public final zw4 d;

    public ywb(mxb<T> mxbVar, fm6<? super T, ? extends p1d<? extends R>> fm6Var, int i, zw4 zw4Var) {
        this.a = mxbVar;
        this.b = (fm6) d3b.requireNonNull(fm6Var, "mapper");
        this.c = i;
        this.d = (zw4) d3b.requireNonNull(zw4Var, "errorMode");
    }

    @Override // defpackage.mxb
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override // defpackage.mxb
    public void subscribe(oof<? super R>[] oofVarArr) {
        if (a(oofVarArr)) {
            int length = oofVarArr.length;
            oof<? super T>[] oofVarArr2 = new oof[length];
            for (int i = 0; i < length; i++) {
                oofVarArr2[i] = gy5.subscribe(oofVarArr[i], this.b, this.c, this.d);
            }
            this.a.subscribe(oofVarArr2);
        }
    }
}
