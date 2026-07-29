package defpackage;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class hn1 {
    public static final float j = 0.2f;
    public static final float k = 1.0f;
    public static final float l = 0.4f;
    public static final float m = 0.01f;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;

    public hn1(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = f8;
        this.i = f9;
    }

    @kya
    public static hn1 b(@m92 int i) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        c(i, akh.k, fArr, fArr2);
        return new hn1(fArr2[0], fArr2[1], fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6]);
    }

    public static void c(@m92 int i, @kya akh akhVar, @l1b @x3f(7) float[] fArr, @kya @x3f(3) float[] fArr2) {
        in1.f(i, fArr2);
        float[][] fArr3 = in1.a;
        float f = fArr2[0];
        float[] fArr4 = fArr3[0];
        float f2 = fArr4[0] * f;
        float f3 = fArr2[1];
        float f4 = f2 + (fArr4[1] * f3);
        float f5 = fArr2[2];
        float f6 = f4 + (fArr4[2] * f5);
        float[] fArr5 = fArr3[1];
        float f7 = (fArr5[0] * f) + (fArr5[1] * f3) + (fArr5[2] * f5);
        float[] fArr6 = fArr3[2];
        float f8 = (f * fArr6[0]) + (f3 * fArr6[1]) + (f5 * fArr6[2]);
        float f9 = akhVar.i()[0] * f6;
        float f10 = akhVar.i()[1] * f7;
        float f11 = akhVar.i()[2] * f8;
        float fPow = (float) Math.pow(((double) (akhVar.c() * Math.abs(f9))) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (akhVar.c() * Math.abs(f10))) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (akhVar.c() * Math.abs(f11))) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f9) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f10) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f11) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum3;
        float f12 = ((float) (((((double) fSignum) * 11.0d) + (((double) fSignum2) * (-12.0d))) + d)) / 11.0f;
        float f13 = ((float) (((double) (fSignum + fSignum2)) - (d * 2.0d))) / 9.0f;
        float f14 = fSignum2 * 20.0f;
        float f15 = (((fSignum * 20.0f) + f14) + (21.0f * fSignum3)) / 20.0f;
        float f16 = (((fSignum * 40.0f) + f14) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f13, f12)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f17 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f16 * akhVar.f()) / akhVar.a(), akhVar.b() * akhVar.j())) * 100.0f;
        float fB = (4.0f / akhVar.b()) * ((float) Math.sqrt(fPow4 / 100.0f)) * (akhVar.a() + 4.0f) * akhVar.d();
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, akhVar.e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * akhVar.g()) * akhVar.h()) * ((float) Math.sqrt((f12 * f12) + (f13 * f13)))) / (f15 + 0.305f), 0.9d));
        float fSqrt = ((float) Math.sqrt(((double) fPow4) / 100.0d)) * fPow5;
        float fD = akhVar.d() * fSqrt;
        float fSqrt2 = ((float) Math.sqrt((fPow5 * akhVar.b()) / (akhVar.a() + 4.0f))) * 50.0f;
        float f18 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * fD) + 1.0f)) * 43.85965f;
        double d2 = f17;
        float fCos = ((float) Math.cos(d2)) * fLog;
        float fSin = fLog * ((float) Math.sin(d2));
        fArr2[0] = fAtan2;
        fArr2[1] = fSqrt;
        if (fArr != null) {
            fArr[0] = fPow4;
            fArr[1] = fB;
            fArr[2] = fD;
            fArr[3] = fSqrt2;
            fArr[4] = f18;
            fArr[5] = fCos;
            fArr[6] = fSin;
        }
    }

    @l1b
    private static hn1 findCamByJ(@it5(from = 0.0d, to = 360.0d) float f, @it5(from = 0.0d, to = id4.d, toInclusive = false) float f2, @it5(from = 0.0d, to = za2.b) float f3) {
        float f4 = 100.0f;
        float f5 = 1000.0f;
        float f6 = 0.0f;
        hn1 hn1Var = null;
        float f7 = 1000.0f;
        while (Math.abs(f6 - f4) > 0.01f) {
            float f8 = ((f4 - f6) / 2.0f) + f6;
            int iO = fromJch(f8, f2, f).o();
            float fB = in1.b(iO);
            float fAbs = Math.abs(f3 - fB);
            if (fAbs < 0.2f) {
                hn1 hn1VarB = b(iO);
                float fA = hn1VarB.a(fromJch(hn1VarB.h(), hn1VarB.f(), f));
                if (fA <= 1.0f) {
                    hn1Var = hn1VarB;
                    f5 = fAbs;
                    f7 = fA;
                }
            }
            if (f5 == 0.0f && f7 == 0.0f) {
                break;
            }
            if (fB < f3) {
                f6 = f8;
            } else {
                f4 = f8;
            }
        }
        return hn1Var;
    }

    @kya
    private static hn1 fromJch(@it5(from = 0.0d, to = za2.b) float f, @it5(from = 0.0d, to = id4.d, toInclusive = false) float f2, @it5(from = 0.0d, to = 360.0d) float f3) {
        return fromJchInFrame(f, f2, f3, akh.k);
    }

    @kya
    private static hn1 fromJchInFrame(@it5(from = 0.0d, to = za2.b) float f, @it5(from = 0.0d, to = id4.d, toInclusive = false) float f2, @it5(from = 0.0d, to = 360.0d) float f3, akh akhVar) {
        double d = ((double) f) / 100.0d;
        float fB = (4.0f / akhVar.b()) * ((float) Math.sqrt(d)) * (akhVar.a() + 4.0f) * akhVar.d();
        float fD = f2 * akhVar.d();
        float fSqrt = ((float) Math.sqrt(((f2 / ((float) Math.sqrt(d))) * akhVar.b()) / (akhVar.a() + 4.0f))) * 50.0f;
        float f4 = (1.7f * f) / ((0.007f * f) + 1.0f);
        float fLog = ((float) Math.log((((double) fD) * 0.0228d) + 1.0d)) * 43.85965f;
        double d2 = (3.1415927f * f3) / 180.0f;
        return new hn1(f3, f2, f, fB, fD, fSqrt, f4, fLog * ((float) Math.cos(d2)), fLog * ((float) Math.sin(d2)));
    }

    public static void getM3HCTfromColor(@m92 int i, @kya @x3f(3) float[] fArr) {
        c(i, akh.k, null, fArr);
        fArr[2] = in1.b(i);
    }

    @m92
    public static int m(@it5(from = 0.0d, to = 360.0d) float f, @it5(from = 0.0d, to = id4.d, toInclusive = false) float f2, @it5(from = 0.0d, to = za2.b) float f3, @kya akh akhVar) {
        if (f2 < 1.0d || Math.round(f3) <= 0.0d || Math.round(f3) >= 100.0d) {
            return in1.a(f3);
        }
        float fMin = f < 0.0f ? 0.0f : Math.min(360.0f, f);
        hn1 hn1Var = null;
        boolean z = true;
        float f4 = 0.0f;
        float f5 = f2;
        while (Math.abs(f4 - f2) >= 0.4f) {
            hn1 hn1VarFindCamByJ = findCamByJ(fMin, f5, f3);
            if (!z) {
                if (hn1VarFindCamByJ == null) {
                    f2 = f5;
                } else {
                    f4 = f5;
                    hn1Var = hn1VarFindCamByJ;
                }
                f5 = ((f2 - f4) / 2.0f) + f4;
            } else {
                if (hn1VarFindCamByJ != null) {
                    return hn1VarFindCamByJ.n(akhVar);
                }
                f5 = ((f2 - f4) / 2.0f) + f4;
                z = false;
            }
        }
        return hn1Var == null ? in1.a(f3) : hn1Var.n(akhVar);
    }

    public static int toColor(@it5(from = 0.0d, to = 360.0d) float f, @it5(from = 0.0d, to = id4.d, toInclusive = false) float f2, @it5(from = 0.0d, to = za2.b) float f3) {
        return m(f, f2, f3, akh.k);
    }

    public float a(@kya hn1 hn1Var) {
        float fI = i() - hn1Var.i();
        float fD = d() - hn1Var.d();
        float fE = e() - hn1Var.e();
        return (float) (Math.pow(Math.sqrt((fI * fI) + (fD * fD) + (fE * fE)), 0.63d) * 1.41d);
    }

    @it5(from = id4.e, fromInclusive = false, to = id4.d, toInclusive = false)
    public float d() {
        return this.h;
    }

    @it5(from = id4.e, fromInclusive = false, to = id4.d, toInclusive = false)
    public float e() {
        return this.i;
    }

    @it5(from = 0.0d, to = id4.d, toInclusive = false)
    public float f() {
        return this.b;
    }

    @it5(from = 0.0d, to = 360.0d, toInclusive = false)
    public float g() {
        return this.a;
    }

    @it5(from = 0.0d, to = za2.b)
    public float h() {
        return this.c;
    }

    @it5(from = 0.0d, to = za2.b)
    public float i() {
        return this.g;
    }

    @it5(from = 0.0d, to = id4.d, toInclusive = false)
    public float j() {
        return this.e;
    }

    @it5(from = 0.0d, to = id4.d, toInclusive = false)
    public float k() {
        return this.d;
    }

    @it5(from = 0.0d, to = id4.d, toInclusive = false)
    public float l() {
        return this.f;
    }

    @m92
    public int n(@kya akh akhVar) {
        float fPow = (float) Math.pow(((double) ((((double) f()) == 0.0d || ((double) h()) == 0.0d) ? 0.0f : f() / ((float) Math.sqrt(((double) h()) / 100.0d)))) / Math.pow(1.64d - Math.pow(0.29d, akhVar.e()), 0.73d), 1.1111111111111112d);
        double dG = (g() * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + dG) + 3.8d)) * 0.25f;
        float fA = akhVar.a() * ((float) Math.pow(((double) h()) / 100.0d, (1.0d / ((double) akhVar.b())) / ((double) akhVar.j())));
        float fG = fCos * 3846.1538f * akhVar.g() * akhVar.h();
        float f = fA / akhVar.f();
        float fSin = (float) Math.sin(dG);
        float fCos2 = (float) Math.cos(dG);
        float f2 = (((0.305f + f) * 23.0f) * fPow) / (((fG * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f3 = fCos2 * f2;
        float f4 = f2 * fSin;
        float f5 = f * 460.0f;
        float f6 = (((451.0f * f3) + f5) + (288.0f * f4)) / 1403.0f;
        float f7 = ((f5 - (891.0f * f3)) - (261.0f * f4)) / 1403.0f;
        float f8 = ((f5 - (f3 * 220.0f)) - (f4 * 6300.0f)) / 1403.0f;
        float fSignum = Math.signum(f6) * (100.0f / akhVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f6)) * 27.13d) / (400.0d - ((double) Math.abs(f6)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f7) * (100.0f / akhVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f7)) * 27.13d) / (400.0d - ((double) Math.abs(f7)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f8) * (100.0f / akhVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f8)) * 27.13d) / (400.0d - ((double) Math.abs(f8)))), 2.380952380952381d));
        float f9 = fSignum / akhVar.i()[0];
        float f10 = fSignum2 / akhVar.i()[1];
        float f11 = fSignum3 / akhVar.i()[2];
        float[][] fArr = in1.b;
        float[] fArr2 = fArr[0];
        float f12 = (fArr2[0] * f9) + (fArr2[1] * f10) + (fArr2[2] * f11);
        float[] fArr3 = fArr[1];
        float f13 = (fArr3[0] * f9) + (fArr3[1] * f10) + (fArr3[2] * f11);
        float[] fArr4 = fArr[2];
        return za2.XYZToColor(f12, f13, (f9 * fArr4[0]) + (f10 * fArr4[1]) + (f11 * fArr4[2]));
    }

    @m92
    public int o() {
        return n(akh.k);
    }
}
