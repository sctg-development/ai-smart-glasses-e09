package defpackage;

import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class mja extends jja {
    public static final String L = "KeyPosition";
    public static final float M = 20.0f;
    public static final int N = 2;
    public static final int O = 1;
    public static final int P = 0;
    public static final int Q = 2;
    public int A;
    public int B;
    public float C;
    public float D;
    public float E;
    public float F;
    public float G;
    public float H;
    public int I;
    public float J;
    public float K;
    public int y;
    public String z;

    public mja() {
        int i = jja.m;
        this.y = i;
        this.z = null;
        this.A = i;
        this.B = 0;
        this.C = Float.NaN;
        this.D = Float.NaN;
        this.E = Float.NaN;
        this.F = Float.NaN;
        this.G = Float.NaN;
        this.H = Float.NaN;
        this.I = 0;
        this.J = Float.NaN;
        this.K = Float.NaN;
        this.k = 2;
    }

    private void calcCartesianPosition(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        float f7 = Float.isNaN(this.E) ? 0.0f : this.E;
        float f8 = Float.isNaN(this.H) ? 0.0f : this.H;
        float f9 = Float.isNaN(this.F) ? 0.0f : this.F;
        this.J = (int) (f + (f7 * f5) + ((Float.isNaN(this.G) ? 0.0f : this.G) * f6));
        this.K = (int) (f2 + (f5 * f8) + (f6 * f9));
    }

    private void calcPathPosition(float f, float f2, float f3, float f4) {
        float f5 = f3 - f;
        float f6 = f4 - f2;
        float f7 = this.E;
        float f8 = this.F;
        this.J = f + (f5 * f7) + ((-f6) * f8);
        this.K = f2 + (f6 * f7) + (f5 * f8);
    }

    private void calcScreenPosition(int i, int i2) {
        float f = this.E;
        float f2 = 0;
        this.J = (i * f) + f2;
        this.K = (i2 * f) + f2;
    }

    @Override // defpackage.jja
    public void addValues(HashMap<String, acf> map) {
    }

    @Override // defpackage.jja
    public jja copy(jja jjaVar) {
        super.copy(jjaVar);
        mja mjaVar = (mja) jjaVar;
        this.z = mjaVar.z;
        this.A = mjaVar.A;
        this.B = mjaVar.B;
        this.C = mjaVar.C;
        this.D = Float.NaN;
        this.E = mjaVar.E;
        this.F = mjaVar.F;
        this.G = mjaVar.G;
        this.H = mjaVar.H;
        this.J = mjaVar.J;
        this.K = mjaVar.K;
        return this;
    }

    public void e(int i, int i2, float f, float f2, float f3, float f4) {
        int i3 = this.I;
        if (i3 == 1) {
            calcPathPosition(f, f2, f3, f4);
        } else if (i3 != 2) {
            calcCartesianPosition(f, f2, f3, f4);
        } else {
            calcScreenPosition(i, i2);
        }
    }

    public float f() {
        return this.J;
    }

    public float g() {
        return this.K;
    }

    @Override // defpackage.jja
    public void getAttributeNames(HashSet<String> hashSet) {
    }

    @Override // defpackage.svg
    public int getId(String str) {
        return svg.g.getId(str);
    }

    public void h(jt5 jt5Var, jt5 jt5Var2, float f, float f2, String[] strArr, float[] fArr) {
        float fCenterX = jt5Var.centerX();
        float fCenterY = jt5Var.centerY();
        float fCenterX2 = jt5Var2.centerX() - fCenterX;
        float fCenterY2 = jt5Var2.centerY() - fCenterY;
        String str = strArr[0];
        if (str == null) {
            strArr[0] = "percentX";
            fArr[0] = (f - fCenterX) / fCenterX2;
            strArr[1] = "percentY";
            fArr[1] = (f2 - fCenterY) / fCenterY2;
            return;
        }
        if ("percentX".equals(str)) {
            fArr[0] = (f - fCenterX) / fCenterX2;
            fArr[1] = (f2 - fCenterY) / fCenterY2;
        } else {
            fArr[1] = (f - fCenterX) / fCenterX2;
            fArr[0] = (f2 - fCenterY) / fCenterY2;
        }
    }

    public void i(jt5 jt5Var, jt5 jt5Var2, float f, float f2, String[] strArr, float[] fArr) {
        float fCenterX = jt5Var.centerX();
        float fCenterY = jt5Var.centerY();
        float fCenterX2 = jt5Var2.centerX() - fCenterX;
        float fCenterY2 = jt5Var2.centerY() - fCenterY;
        float fHypot = (float) Math.hypot(fCenterX2, fCenterY2);
        if (fHypot < 1.0E-4d) {
            System.out.println("distance ~ 0");
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            return;
        }
        float f3 = fCenterX2 / fHypot;
        float f4 = fCenterY2 / fHypot;
        float f5 = f2 - fCenterY;
        float f6 = f - fCenterX;
        float f7 = ((f3 * f5) - (f6 * f4)) / fHypot;
        float f8 = ((f3 * f6) + (f4 * f5)) / fHypot;
        String str = strArr[0];
        if (str != null) {
            if ("percentX".equals(str)) {
                fArr[0] = f8;
                fArr[1] = f7;
                return;
            }
            return;
        }
        strArr[0] = "percentX";
        strArr[1] = "percentY";
        fArr[0] = f8;
        fArr[1] = f7;
    }

    public boolean intersects(int i, int i2, jt5 jt5Var, jt5 jt5Var2, float f, float f2) {
        e(i, i2, jt5Var.centerX(), jt5Var.centerY(), jt5Var2.centerX(), jt5Var2.centerY());
        return Math.abs(f - this.J) < 20.0f && Math.abs(f2 - this.K) < 20.0f;
    }

    public void j(xja xjaVar, jt5 jt5Var, jt5 jt5Var2, float f, float f2, String[] strArr, float[] fArr) {
        jt5Var.centerX();
        jt5Var.centerY();
        jt5Var2.centerX();
        jt5Var2.centerY();
        xja parent = xjaVar.getParent();
        int width = parent.getWidth();
        int height = parent.getHeight();
        String str = strArr[0];
        if (str == null) {
            strArr[0] = "percentX";
            fArr[0] = f / width;
            strArr[1] = "percentY";
            fArr[1] = f2 / height;
            return;
        }
        if ("percentX".equals(str)) {
            fArr[0] = f / width;
            fArr[1] = f2 / height;
        } else {
            fArr[1] = f / width;
            fArr[0] = f2 / height;
        }
    }

    public void positionAttributes(xja xjaVar, jt5 jt5Var, jt5 jt5Var2, float f, float f2, String[] strArr, float[] fArr) {
        int i = this.I;
        if (i == 1) {
            i(jt5Var, jt5Var2, f, f2, strArr, fArr);
        } else if (i != 2) {
            h(jt5Var, jt5Var2, f, f2, strArr, fArr);
        } else {
            j(xjaVar, jt5Var, jt5Var2, f, f2, strArr, fArr);
        }
    }

    @Override // defpackage.jja, defpackage.svg
    public boolean setValue(int i, int i2) {
        if (i == 100) {
            this.h = i2;
            return true;
        }
        if (i == 508) {
            this.y = i2;
            return true;
        }
        if (i != 510) {
            return super.setValue(i, i2);
        }
        this.I = i2;
        return true;
    }

    @Override // defpackage.jja
    public jja clone() {
        return new mja().copy(this);
    }

    @Override // defpackage.jja, defpackage.svg
    public boolean setValue(int i, float f) {
        switch (i) {
            case 503:
                this.C = f;
                return true;
            case 504:
                this.D = f;
                return true;
            case svg.g.m /* 505 */:
                this.C = f;
                this.D = f;
                return true;
            case svg.g.n /* 506 */:
                this.E = f;
                return true;
            case svg.g.o /* 507 */:
                this.F = f;
                return true;
            default:
                return super.setValue(i, f);
        }
    }

    @Override // defpackage.jja, defpackage.svg
    public boolean setValue(int i, String str) {
        if (i != 501) {
            return super.setValue(i, str);
        }
        this.z = str.toString();
        return true;
    }
}
