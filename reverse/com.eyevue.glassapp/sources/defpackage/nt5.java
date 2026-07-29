package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class nt5 extends xtc<float[]> {

    @dza
    public final float[] d;

    public nt5(int i) {
        super(i);
        this.d = new float[i];
    }

    public final void add(float f) {
        float[] fArr = this.d;
        int iA = a();
        b(iA + 1);
        fArr[iA] = f;
    }

    @Override // defpackage.xtc
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int getSize(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return fArr.length;
    }

    @dza
    public final float[] toArray() {
        return d(this.d, new float[c()]);
    }
}
