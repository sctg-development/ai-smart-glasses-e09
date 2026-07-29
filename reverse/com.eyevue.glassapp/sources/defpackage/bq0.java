package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class bq0 implements cx1.b {
    public static final String c = "BaseMediaChunkOutput";
    public final int[] a;
    public final x2e[] b;

    public bq0(int[] iArr, x2e[] x2eVarArr) {
        this.a = iArr;
        this.b = x2eVarArr;
    }

    public int[] getWriteIndices() {
        int[] iArr = new int[this.b.length];
        int i = 0;
        while (true) {
            x2e[] x2eVarArr = this.b;
            if (i >= x2eVarArr.length) {
                return iArr;
            }
            iArr[i] = x2eVarArr[i].getWriteIndex();
            i++;
        }
    }

    public void setSampleOffsetUs(long j) {
        for (x2e x2eVar : this.b) {
            x2eVar.setSampleOffsetUs(j);
        }
    }

    @Override // cx1.b
    public rgg track(int i, int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i3 >= iArr.length) {
                q49.e(c, "Unmatched track of type: " + i2);
                return new b74();
            }
            if (i2 == iArr[i3]) {
                return this.b[i3];
            }
            i3++;
        }
    }
}
