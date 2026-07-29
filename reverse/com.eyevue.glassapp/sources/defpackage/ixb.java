package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ixb<T, R> extends mxb<R> {
    public final mxb<T> a;
    public final fm6<? super T, ? extends p1d<? extends R>> b;
    public final boolean c;
    public final int d;
    public final int e;

    public ixb(mxb<T> mxbVar, fm6<? super T, ? extends p1d<? extends R>> fm6Var, boolean z, int i, int i2) {
        this.a = mxbVar;
        this.b = fm6Var;
        this.c = z;
        this.d = i;
        this.e = i2;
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
                oofVarArr2[i] = a16.subscribe(oofVarArr[i], this.b, this.c, this.d, this.e);
            }
            this.a.subscribe(oofVarArr2);
        }
    }
}
