package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class qxb<T> extends mxb<T> {
    public final p1d<T>[] a;

    public qxb(p1d<T>[] p1dVarArr) {
        this.a = p1dVarArr;
    }

    @Override // defpackage.mxb
    public int parallelism() {
        return this.a.length;
    }

    @Override // defpackage.mxb
    public void subscribe(oof<? super T>[] oofVarArr) {
        if (a(oofVarArr)) {
            int length = oofVarArr.length;
            for (int i = 0; i < length; i++) {
                this.a[i].subscribe(oofVarArr[i]);
            }
        }
    }
}
