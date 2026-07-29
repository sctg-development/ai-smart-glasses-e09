package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class iw6 {
    public final float[] a;
    public final int[] b;

    public iw6(float[] fArr, int[] iArr) {
        this.a = fArr;
        this.b = iArr;
    }

    public int[] getColors() {
        return this.b;
    }

    public float[] getPositions() {
        return this.a;
    }

    public int getSize() {
        return this.b.length;
    }

    public void lerp(iw6 iw6Var, iw6 iw6Var2, float f) {
        if (iw6Var.b.length == iw6Var2.b.length) {
            for (int i = 0; i < iw6Var.b.length; i++) {
                this.a[i] = pfa.lerp(iw6Var.a[i], iw6Var2.a[i], f);
                this.b[i] = zp6.evaluate(f, iw6Var.b[i], iw6Var2.b[i]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + iw6Var.b.length + " vs " + iw6Var2.b.length + wja.d);
    }
}
