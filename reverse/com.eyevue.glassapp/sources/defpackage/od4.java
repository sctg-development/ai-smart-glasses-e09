package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class od4 extends xtc<double[]> {

    @dza
    public final double[] d;

    public od4(int i) {
        super(i);
        this.d = new double[i];
    }

    public final void add(double d) {
        double[] dArr = this.d;
        int iA = a();
        b(iA + 1);
        dArr[iA] = d;
    }

    @Override // defpackage.xtc
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int getSize(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return dArr.length;
    }

    @dza
    public final double[] toArray() {
        return d(this.d, new double[c()]);
    }
}
