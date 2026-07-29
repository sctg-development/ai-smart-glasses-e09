package defpackage;

import com.arthenica.ffmpegkit.StreamInformation;
import com.eyevue.glassapp.view.photo.a;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class qja implements Comparable<qja> {
    public static final String i1 = "MotionPaths";
    public static final boolean j1 = false;
    public static final boolean k1 = false;
    public static final int l1 = 0;
    public static final int m1 = 1;
    public static final int n1 = 2;
    public static final int o1 = 3;
    public static final int p1 = 4;
    public static final int q1 = 5;
    public static final int r1 = 1;
    public static final int s1 = 0;
    public static final int t1 = 2;
    public static String[] u1 = {a.r, "x", "y", StreamInformation.KEY_WIDTH, StreamInformation.KEY_HEIGHT, "pathRotate"};
    public float C;
    public float F;
    public float H;
    public int L;
    public int M;
    public float N;
    public uia Q;
    public HashMap<String, qd3> X;
    public int Y;
    public int Z;
    public dn4 a;
    public int b;
    public float c;
    public float d;
    public float e;
    public float f;
    public double[] g1;
    public double[] h1;
    public float m;

    public qja() {
        this.b = 0;
        this.F = Float.NaN;
        this.H = Float.NaN;
        this.L = -1;
        this.M = -1;
        this.N = Float.NaN;
        this.Q = null;
        this.X = new HashMap<>();
        this.Y = 0;
        this.g1 = new double[18];
        this.h1 = new double[18];
    }

    private boolean diff(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return Float.isNaN(f) != Float.isNaN(f2);
        }
        return Math.abs(f - f2) > 1.0E-6f;
    }

    private static final float xRotate(float f, float f2, float f3, float f4, float f5, float f6) {
        return (((f5 - f3) * f2) - ((f6 - f4) * f)) + f3;
    }

    private static final float yRotate(float f, float f2, float f3, float f4, float f5, float f6) {
        return ((f5 - f3) * f) + ((f6 - f4) * f2) + f4;
    }

    public void a(qja qjaVar, boolean[] zArr, String[] strArr, boolean z) {
        boolean zDiff = diff(this.e, qjaVar.e);
        boolean zDiff2 = diff(this.f, qjaVar.f);
        zArr[0] = zArr[0] | diff(this.d, qjaVar.d);
        boolean z2 = zDiff | zDiff2 | z;
        zArr[1] = zArr[1] | z2;
        zArr[2] = z2 | zArr[2];
        zArr[3] = zArr[3] | diff(this.m, qjaVar.m);
        zArr[4] = diff(this.C, qjaVar.C) | zArr[4];
    }

    public void applyParameters(xja xjaVar) {
        this.a = dn4.getInterpolator(xjaVar.i.c);
        xja.a aVar = xjaVar.i;
        this.L = aVar.d;
        this.M = aVar.a;
        this.F = aVar.h;
        this.b = aVar.e;
        this.Z = aVar.b;
        this.H = xjaVar.j.d;
        this.N = 0.0f;
        for (String str : xjaVar.getCustomAttributeNames()) {
            qd3 customAttribute = xjaVar.getCustomAttribute(str);
            if (customAttribute != null && customAttribute.isContinuous()) {
                this.X.put(str, customAttribute);
            }
        }
    }

    public void b(double[] dArr, int[] iArr) {
        float[] fArr = {this.d, this.e, this.f, this.m, this.C, this.F};
        int i = 0;
        for (int i2 : iArr) {
            if (i2 < 6) {
                dArr[i] = fArr[i2];
                i++;
            }
        }
    }

    public void c(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.m;
        float f2 = this.C;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f3 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 3) {
                f = f3;
            } else if (i3 == 4) {
                f2 = f3;
            }
        }
        fArr[i] = f;
        fArr[i + 1] = f2;
    }

    public void configureRelativeTo(uia uiaVar) {
        uiaVar.i(this.H);
    }

    public void d(double d, int[] iArr, double[] dArr, float[] fArr, int i) {
        float fSin = this.e;
        float fCos = this.f;
        float f = this.m;
        float f2 = this.C;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f3 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                fSin = f3;
            } else if (i3 == 2) {
                fCos = f3;
            } else if (i3 == 3) {
                f = f3;
            } else if (i3 == 4) {
                f2 = f3;
            }
        }
        uia uiaVar = this.Q;
        if (uiaVar != null) {
            float[] fArr2 = new float[2];
            uiaVar.getCenter(d, fArr2, new float[2]);
            float f4 = fArr2[0];
            float f5 = fArr2[1];
            double d2 = f4;
            double d3 = fSin;
            double d4 = fCos;
            fSin = (float) ((d2 + (Math.sin(d4) * d3)) - ((double) (f / 2.0f)));
            fCos = (float) ((((double) f5) - (d3 * Math.cos(d4))) - ((double) (f2 / 2.0f)));
        }
        fArr[i] = fSin + (f / 2.0f) + 0.0f;
        fArr[i + 1] = fCos + (f2 / 2.0f) + 0.0f;
    }

    public void e(double d, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f = this.e;
        float f2 = this.f;
        float f3 = this.m;
        float f4 = this.C;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f9 = (float) dArr[i];
            float f10 = (float) dArr2[i];
            int i2 = iArr[i];
            if (i2 == 1) {
                f = f9;
                f5 = f10;
            } else if (i2 == 2) {
                f2 = f9;
                f7 = f10;
            } else if (i2 == 3) {
                f3 = f9;
                f6 = f10;
            } else if (i2 == 4) {
                f4 = f9;
                f8 = f10;
            }
        }
        float f11 = 2.0f;
        float f12 = (f6 / 2.0f) + f5;
        float fCos = (f8 / 2.0f) + f7;
        uia uiaVar = this.Q;
        if (uiaVar != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            uiaVar.getCenter(d, fArr3, fArr4);
            float f13 = fArr3[0];
            float f14 = fArr3[1];
            float f15 = fArr4[0];
            float f16 = fArr4[1];
            double d2 = f;
            double d3 = f2;
            float fSin = (float) ((((double) f13) + (Math.sin(d3) * d2)) - ((double) (f3 / 2.0f)));
            float fCos2 = (float) ((((double) f14) - (d2 * Math.cos(d3))) - ((double) (f4 / 2.0f)));
            double d4 = f5;
            double d5 = f7;
            float fSin2 = (float) (((double) f15) + (Math.sin(d3) * d4) + (Math.cos(d3) * d5));
            fCos = (float) ((((double) f16) - (d4 * Math.cos(d3))) + (Math.sin(d3) * d5));
            f12 = fSin2;
            f = fSin;
            f2 = fCos2;
            f11 = 2.0f;
        }
        fArr[0] = f + (f3 / f11) + 0.0f;
        fArr[1] = f2 + (f4 / f11) + 0.0f;
        fArr2[0] = f12;
        fArr2[1] = fCos;
    }

    public void f(double d, int[] iArr, double[] dArr, float[] fArr, int i) {
        float fSin = this.e;
        float fCos = this.f;
        float f = this.m;
        float f2 = this.C;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f3 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                fSin = f3;
            } else if (i3 == 2) {
                fCos = f3;
            } else if (i3 == 3) {
                f = f3;
            } else if (i3 == 4) {
                f2 = f3;
            }
        }
        uia uiaVar = this.Q;
        if (uiaVar != null) {
            float[] fArr2 = new float[2];
            uiaVar.getCenter(d, fArr2, new float[2]);
            float f4 = fArr2[0];
            float f5 = fArr2[1];
            double d2 = f4;
            double d3 = fSin;
            double d4 = fCos;
            fSin = (float) ((d2 + (Math.sin(d4) * d3)) - ((double) (f / 2.0f)));
            fCos = (float) ((((double) f5) - (d3 * Math.cos(d4))) - ((double) (f2 / 2.0f)));
        }
        fArr[i] = fSin + (f / 2.0f) + 0.0f;
        fArr[i + 1] = fCos + (f2 / 2.0f) + 0.0f;
    }

    public int g(String str, double[] dArr, int i) {
        qd3 qd3Var = this.X.get(str);
        int i2 = 0;
        if (qd3Var == null) {
            return 0;
        }
        if (qd3Var.numberOfInterpolatedValues() == 1) {
            dArr[i] = qd3Var.getValueToInterpolate();
            return 1;
        }
        int iNumberOfInterpolatedValues = qd3Var.numberOfInterpolatedValues();
        float[] fArr = new float[iNumberOfInterpolatedValues];
        qd3Var.getValuesToInterpolate(fArr);
        while (i2 < iNumberOfInterpolatedValues) {
            dArr[i] = fArr[i2];
            i2++;
            i++;
        }
        return iNumberOfInterpolatedValues;
    }

    public int h(String str) {
        qd3 qd3Var = this.X.get(str);
        if (qd3Var == null) {
            return 0;
        }
        return qd3Var.numberOfInterpolatedValues();
    }

    public void i(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.e;
        float fCos = this.f;
        float f2 = this.m;
        float f3 = this.C;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f4 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f = f4;
            } else if (i3 == 2) {
                fCos = f4;
            } else if (i3 == 3) {
                f2 = f4;
            } else if (i3 == 4) {
                f3 = f4;
            }
        }
        uia uiaVar = this.Q;
        if (uiaVar != null) {
            float centerX = uiaVar.getCenterX();
            float centerY = this.Q.getCenterY();
            double d = f;
            double d2 = fCos;
            float fSin = (float) ((((double) centerX) + (Math.sin(d2) * d)) - ((double) (f2 / 2.0f)));
            fCos = (float) ((((double) centerY) - (d * Math.cos(d2))) - ((double) (f3 / 2.0f)));
            f = fSin;
        }
        float f5 = f2 + f;
        float f6 = f3 + fCos;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i] = f + 0.0f;
        fArr[i + 1] = fCos + 0.0f;
        fArr[i + 2] = f5 + 0.0f;
        fArr[i + 3] = fCos + 0.0f;
        fArr[i + 4] = f5 + 0.0f;
        fArr[i + 5] = f6 + 0.0f;
        fArr[i + 6] = f + 0.0f;
        fArr[i + 7] = f6 + 0.0f;
    }

    public boolean j(String str) {
        return this.X.containsKey(str);
    }

    public void k(mja mjaVar, qja qjaVar, qja qjaVar2) {
        float f = mjaVar.h / 100.0f;
        this.c = f;
        this.b = mjaVar.B;
        float f2 = Float.isNaN(mjaVar.C) ? f : mjaVar.C;
        float f3 = Float.isNaN(mjaVar.D) ? f : mjaVar.D;
        float f4 = qjaVar2.m;
        float f5 = qjaVar.m;
        float f6 = qjaVar2.C;
        float f7 = qjaVar.C;
        this.d = this.c;
        float f8 = qjaVar.e;
        float f9 = qjaVar.f;
        float f10 = (qjaVar2.e + (f4 / 2.0f)) - ((f5 / 2.0f) + f8);
        float f11 = (qjaVar2.f + (f6 / 2.0f)) - (f9 + (f7 / 2.0f));
        float f12 = (f4 - f5) * f2;
        float f13 = f12 / 2.0f;
        this.e = (int) ((f8 + (f10 * f)) - f13);
        float f14 = (f6 - f7) * f3;
        float f15 = f14 / 2.0f;
        this.f = (int) ((f9 + (f11 * f)) - f15);
        this.m = (int) (f5 + f12);
        this.C = (int) (f7 + f14);
        float f16 = Float.isNaN(mjaVar.E) ? f : mjaVar.E;
        float f17 = Float.isNaN(mjaVar.H) ? 0.0f : mjaVar.H;
        if (!Float.isNaN(mjaVar.F)) {
            f = mjaVar.F;
        }
        float f18 = Float.isNaN(mjaVar.G) ? 0.0f : mjaVar.G;
        this.Y = 0;
        this.e = (int) (((qjaVar.e + (f16 * f10)) + (f18 * f11)) - f13);
        this.f = (int) (((qjaVar.f + (f10 * f17)) + (f11 * f)) - f15);
        this.a = dn4.getInterpolator(mjaVar.z);
        this.L = mjaVar.A;
    }

    public void l(mja mjaVar, qja qjaVar, qja qjaVar2) {
        float f = mjaVar.h / 100.0f;
        this.c = f;
        this.b = mjaVar.B;
        float f2 = Float.isNaN(mjaVar.C) ? f : mjaVar.C;
        float f3 = Float.isNaN(mjaVar.D) ? f : mjaVar.D;
        float f4 = qjaVar2.m - qjaVar.m;
        float f5 = qjaVar2.C - qjaVar.C;
        this.d = this.c;
        if (!Float.isNaN(mjaVar.E)) {
            f = mjaVar.E;
        }
        float f6 = qjaVar.e;
        float f7 = qjaVar.m;
        float f8 = qjaVar.f;
        float f9 = qjaVar.C;
        float f10 = (qjaVar2.e + (qjaVar2.m / 2.0f)) - ((f7 / 2.0f) + f6);
        float f11 = (qjaVar2.f + (qjaVar2.C / 2.0f)) - ((f9 / 2.0f) + f8);
        float f12 = f10 * f;
        float f13 = f4 * f2;
        float f14 = f13 / 2.0f;
        this.e = (int) ((f6 + f12) - f14);
        float f15 = f * f11;
        float f16 = f5 * f3;
        float f17 = f16 / 2.0f;
        this.f = (int) ((f8 + f15) - f17);
        this.m = (int) (f7 + f13);
        this.C = (int) (f9 + f16);
        float f18 = Float.isNaN(mjaVar.F) ? 0.0f : mjaVar.F;
        this.Y = 1;
        float f19 = (int) ((qjaVar.e + f12) - f14);
        float f20 = (int) ((qjaVar.f + f15) - f17);
        this.e = f19 + ((-f11) * f18);
        this.f = f20 + (f10 * f18);
        this.M = this.M;
        this.a = dn4.getInterpolator(mjaVar.z);
        this.L = mjaVar.A;
    }

    public void m(int i, int i2, mja mjaVar, qja qjaVar, qja qjaVar2) {
        float fMin;
        float f;
        float f2 = mjaVar.h / 100.0f;
        this.c = f2;
        this.b = mjaVar.B;
        this.Y = mjaVar.I;
        float f3 = Float.isNaN(mjaVar.C) ? f2 : mjaVar.C;
        float f4 = Float.isNaN(mjaVar.D) ? f2 : mjaVar.D;
        float f5 = qjaVar2.m;
        float f6 = qjaVar.m;
        float f7 = qjaVar2.C;
        float f8 = qjaVar.C;
        this.d = this.c;
        this.m = (int) (f6 + ((f5 - f6) * f3));
        this.C = (int) (f8 + ((f7 - f8) * f4));
        int i3 = mjaVar.I;
        if (i3 == 1) {
            float f9 = Float.isNaN(mjaVar.E) ? f2 : mjaVar.E;
            float f10 = qjaVar2.e;
            float f11 = qjaVar.e;
            this.e = (f9 * (f10 - f11)) + f11;
            if (!Float.isNaN(mjaVar.F)) {
                f2 = mjaVar.F;
            }
            float f12 = qjaVar2.f;
            float f13 = qjaVar.f;
            this.f = (f2 * (f12 - f13)) + f13;
        } else if (i3 != 2) {
            float f14 = Float.isNaN(mjaVar.E) ? f2 : mjaVar.E;
            float f15 = qjaVar2.e;
            float f16 = qjaVar.e;
            this.e = (f14 * (f15 - f16)) + f16;
            if (!Float.isNaN(mjaVar.F)) {
                f2 = mjaVar.F;
            }
            float f17 = qjaVar2.f;
            float f18 = qjaVar.f;
            this.f = (f2 * (f17 - f18)) + f18;
        } else {
            if (Float.isNaN(mjaVar.E)) {
                float f19 = qjaVar2.e;
                float f20 = qjaVar.e;
                fMin = ((f19 - f20) * f2) + f20;
            } else {
                fMin = Math.min(f4, f3) * mjaVar.E;
            }
            this.e = fMin;
            if (Float.isNaN(mjaVar.F)) {
                float f21 = qjaVar2.f;
                float f22 = qjaVar.f;
                f = (f2 * (f21 - f22)) + f22;
            } else {
                f = mjaVar.F;
            }
            this.f = f;
        }
        this.M = qjaVar.M;
        this.a = dn4.getInterpolator(mjaVar.z);
        this.L = mjaVar.A;
    }

    public void n(int i, int i2, mja mjaVar, qja qjaVar, qja qjaVar2) {
        float f = mjaVar.h / 100.0f;
        this.c = f;
        this.b = mjaVar.B;
        float f2 = Float.isNaN(mjaVar.C) ? f : mjaVar.C;
        float f3 = Float.isNaN(mjaVar.D) ? f : mjaVar.D;
        float f4 = qjaVar2.m;
        float f5 = qjaVar.m;
        float f6 = qjaVar2.C;
        float f7 = qjaVar.C;
        this.d = this.c;
        float f8 = qjaVar.e;
        float f9 = qjaVar.f;
        float f10 = qjaVar2.e + (f4 / 2.0f);
        float f11 = qjaVar2.f + (f6 / 2.0f);
        float f12 = (f4 - f5) * f2;
        this.e = (int) ((f8 + ((f10 - ((f5 / 2.0f) + f8)) * f)) - (f12 / 2.0f));
        float f13 = (f6 - f7) * f3;
        this.f = (int) ((f9 + ((f11 - (f9 + (f7 / 2.0f))) * f)) - (f13 / 2.0f));
        this.m = (int) (f5 + f12);
        this.C = (int) (f7 + f13);
        this.Y = 2;
        if (!Float.isNaN(mjaVar.E)) {
            this.e = (int) (mjaVar.E * ((int) (i - this.m)));
        }
        if (!Float.isNaN(mjaVar.F)) {
            this.f = (int) (mjaVar.F * ((int) (i2 - this.C)));
        }
        this.M = this.M;
        this.a = dn4.getInterpolator(mjaVar.z);
        this.L = mjaVar.A;
    }

    public void o(float f, float f2, float f3, float f4) {
        this.e = f;
        this.f = f2;
        this.m = f3;
        this.C = f4;
    }

    public void p(float f, float f2, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f7 = (float) dArr[i];
            double d = dArr2[i];
            int i2 = iArr[i];
            if (i2 == 1) {
                f3 = f7;
            } else if (i2 == 2) {
                f5 = f7;
            } else if (i2 == 3) {
                f4 = f7;
            } else if (i2 == 4) {
                f6 = f7;
            }
        }
        float f8 = f3 - ((0.0f * f4) / 2.0f);
        float f9 = f5 - ((0.0f * f6) / 2.0f);
        fArr[0] = (f8 * (1.0f - f)) + (((f4 * 1.0f) + f8) * f) + 0.0f;
        fArr[1] = (f9 * (1.0f - f2)) + (((f6 * 1.0f) + f9) * f2) + 0.0f;
    }

    public void q(float f, xja xjaVar, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3) {
        float f2;
        float f3;
        float f4 = this.e;
        float f5 = this.f;
        float f6 = this.m;
        float f7 = this.C;
        if (iArr.length != 0 && this.g1.length <= iArr[iArr.length - 1]) {
            int i = iArr[iArr.length - 1] + 1;
            this.g1 = new double[i];
            this.h1 = new double[i];
        }
        Arrays.fill(this.g1, Double.NaN);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            double[] dArr4 = this.g1;
            int i3 = iArr[i2];
            dArr4[i3] = dArr[i2];
            this.h1[i3] = dArr2[i2];
        }
        float f8 = Float.NaN;
        int i4 = 0;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        while (true) {
            double[] dArr5 = this.g1;
            if (i4 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i4]) && (dArr3 == null || dArr3[i4] == 0.0d)) {
                f3 = f8;
            } else {
                double d = dArr3 != null ? dArr3[i4] : 0.0d;
                if (!Double.isNaN(this.g1[i4])) {
                    d = this.g1[i4] + d;
                }
                f3 = f8;
                float f13 = (float) d;
                float f14 = (float) this.h1[i4];
                if (i4 == 1) {
                    f8 = f3;
                    f9 = f14;
                    f4 = f13;
                } else if (i4 == 2) {
                    f8 = f3;
                    f10 = f14;
                    f5 = f13;
                } else if (i4 == 3) {
                    f8 = f3;
                    f11 = f14;
                    f6 = f13;
                } else if (i4 == 4) {
                    f8 = f3;
                    f12 = f14;
                    f7 = f13;
                } else if (i4 == 5) {
                    f8 = f13;
                }
                i4++;
            }
            f8 = f3;
            i4++;
        }
        float f15 = f8;
        uia uiaVar = this.Q;
        if (uiaVar != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            uiaVar.getCenter(f, fArr, fArr2);
            float f16 = fArr[0];
            float f17 = fArr[1];
            float f18 = fArr2[0];
            float f19 = fArr2[1];
            double d2 = f4;
            double d3 = f5;
            float fSin = (float) ((((double) f16) + (Math.sin(d3) * d2)) - ((double) (f6 / 2.0f)));
            f2 = f7;
            float fCos = (float) ((((double) f17) - (Math.cos(d3) * d2)) - ((double) (f7 / 2.0f)));
            double d4 = f9;
            double d5 = f10;
            float fSin2 = (float) (((double) f18) + (Math.sin(d3) * d4) + (Math.cos(d3) * d2 * d5));
            float fCos2 = (float) ((((double) f19) - (d4 * Math.cos(d3))) + (d2 * Math.sin(d3) * d5));
            if (dArr2.length >= 2) {
                dArr2[0] = fSin2;
                dArr2[1] = fCos2;
            }
            if (!Float.isNaN(f15)) {
                xjaVar.setRotationZ((float) (((double) f15) + Math.toDegrees(Math.atan2(fCos2, fSin2))));
            }
            f4 = fSin;
            f5 = fCos;
        } else {
            f2 = f7;
            if (!Float.isNaN(f15)) {
                xjaVar.setRotationZ((float) (((double) 0.0f) + ((double) f15) + Math.toDegrees(Math.atan2(f10 + (f12 / 2.0f), f9 + (f11 / 2.0f)))));
            }
        }
        float f20 = f4 + 0.5f;
        float f21 = f5 + 0.5f;
        xjaVar.layout((int) f20, (int) f21, (int) (f20 + f6), (int) (f21 + f2));
    }

    public void setupRelative(uia uiaVar, qja qjaVar) {
        double d = ((this.e + (this.m / 2.0f)) - qjaVar.e) - (qjaVar.m / 2.0f);
        double d2 = ((this.f + (this.C / 2.0f)) - qjaVar.f) - (qjaVar.C / 2.0f);
        this.Q = uiaVar;
        this.e = (float) Math.hypot(d2, d);
        if (Float.isNaN(this.N)) {
            this.f = (float) (Math.atan2(d2, d) + 1.5707963267948966d);
        } else {
            this.f = (float) Math.toRadians(this.N);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(qja qjaVar) {
        return Float.compare(this.d, qjaVar.d);
    }

    public qja(int i, int i2, mja mjaVar, qja qjaVar, qja qjaVar2) {
        this.b = 0;
        this.F = Float.NaN;
        this.H = Float.NaN;
        this.L = -1;
        this.M = -1;
        this.N = Float.NaN;
        this.Q = null;
        this.X = new HashMap<>();
        this.Y = 0;
        this.g1 = new double[18];
        this.h1 = new double[18];
        if (qjaVar.M != -1) {
            m(i, i2, mjaVar, qjaVar, qjaVar2);
            return;
        }
        int i3 = mjaVar.I;
        if (i3 == 1) {
            l(mjaVar, qjaVar, qjaVar2);
        } else if (i3 != 2) {
            k(mjaVar, qjaVar, qjaVar2);
        } else {
            n(i, i2, mjaVar, qjaVar, qjaVar2);
        }
    }
}
