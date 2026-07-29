package defpackage;

import android.support.v4.media.MediaDescriptionCompat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nRgb.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Rgb.kt\nandroidx/compose/ui/graphics/colorspace/Rgb\n+ 2 ColorSpace.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpaceKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1382:1\n716#2:1383\n735#2:1384\n754#2:1388\n716#2:1389\n735#2:1390\n754#2:1391\n63#3,3:1385\n*S KotlinDebug\n*F\n+ 1 Rgb.kt\nandroidx/compose/ui/graphics/colorspace/Rgb\n*L\n897#1:1383\n898#1:1384\n908#1:1388\n920#1:1389\n921#1:1390\n922#1:1391\n900#1:1385,3\n*E\n"})
public final class vrd extends na2 {

    @dza
    public static final a v = new a(null);

    @dza
    public static final jd4 w = new jd4() { // from class: nrd
        @Override // defpackage.jd4
        public final double invoke(double d) {
            return vrd.DoubleIdentity$lambda$12(d);
        }
    };

    @dza
    public final irh g;
    public final float h;
    public final float i;

    @k1b
    public final ang j;

    @dza
    public final float[] k;

    @dza
    public final float[] l;

    @dza
    public final float[] m;

    @dza
    public final jd4 n;

    @dza
    public final gm6<Double, Double> o;

    @dza
    public final jd4 p;

    @dza
    public final jd4 q;

    @dza
    public final gm6<Double, Double> r;

    @dza
    public final jd4 s;
    public final boolean t;
    public final boolean u;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private final float area(float[] fArr) {
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            float f4 = fArr[3];
            float f5 = fArr[4];
            float f6 = fArr[5];
            float f7 = ((((((f * f4) + (f2 * f5)) + (f3 * f6)) - (f4 * f5)) - (f2 * f3)) - (f * f6)) * 0.5f;
            return f7 < 0.0f ? -f7 : f7;
        }

        private final boolean compare(double d, jd4 jd4Var, jd4 jd4Var2) {
            return Math.abs(jd4Var.invoke(d) - jd4Var2.invoke(d)) <= 0.001d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final irh computeWhitePoint(float[] fArr) {
            float[] fArrMul3x3Float3 = oa2.mul3x3Float3(fArr, new float[]{1.0f, 1.0f, 1.0f});
            float f = fArrMul3x3Float3[0];
            float f2 = fArrMul3x3Float3[1];
            float f3 = f + f2 + fArrMul3x3Float3[2];
            return new irh(f / f3, f2 / f3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] computeXYZMatrix(float[] fArr, irh irhVar) {
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            float f4 = fArr[3];
            float f5 = fArr[4];
            float f6 = fArr[5];
            float x = irhVar.getX();
            float y = irhVar.getY();
            float f7 = 1;
            float f8 = (f7 - f) / f2;
            float f9 = (f7 - f3) / f4;
            float f10 = (f7 - f5) / f6;
            float f11 = (f7 - x) / y;
            float f12 = f / f2;
            float f13 = (f3 / f4) - f12;
            float f14 = (x / y) - f12;
            float f15 = f9 - f8;
            float f16 = (f5 / f6) - f12;
            float f17 = (((f11 - f8) * f13) - (f14 * f15)) / (((f10 - f8) * f13) - (f15 * f16));
            float f18 = (f14 - (f16 * f17)) / f13;
            float f19 = (1.0f - f18) - f17;
            float f20 = f19 / f2;
            float f21 = f18 / f4;
            float f22 = f17 / f6;
            return new float[]{f20 * f, f19, f20 * ((1.0f - f) - f2), f21 * f3, f18, f21 * ((1.0f - f3) - f4), f22 * f5, f17, f22 * ((1.0f - f5) - f6)};
        }

        private final boolean contains(float[] fArr, float[] fArr2) {
            float f = fArr[0];
            float f2 = fArr2[0];
            float f3 = fArr[1];
            float f4 = fArr2[1];
            float f5 = fArr[2] - fArr2[2];
            float f6 = fArr[3] - fArr2[3];
            float f7 = fArr[4];
            float f8 = fArr2[4];
            float f9 = fArr[5];
            float f10 = fArr2[5];
            float[] fArr3 = {f - f2, f3 - f4, f5, f6, f7 - f8, f9 - f10};
            return cross(fArr3[0], fArr3[1], f2 - f8, f4 - f10) >= 0.0f && cross(fArr2[0] - fArr2[2], fArr2[1] - fArr2[3], fArr3[0], fArr3[1]) >= 0.0f && cross(fArr3[2], fArr3[3], fArr2[2] - fArr2[0], fArr2[3] - fArr2[1]) >= 0.0f && cross(fArr2[2] - fArr2[4], fArr2[3] - fArr2[5], fArr3[2], fArr3[3]) >= 0.0f && cross(fArr3[4], fArr3[5], fArr2[4] - fArr2[2], fArr2[5] - fArr2[3]) >= 0.0f && cross(fArr2[4] - fArr2[0], fArr2[5] - fArr2[1], fArr3[4], fArr3[5]) >= 0.0f;
        }

        private final float cross(float f, float f2, float f3, float f4) {
            return (f * f4) - (f2 * f3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isSrgb(float[] fArr, irh irhVar, jd4 jd4Var, jd4 jd4Var2, float f, float f2, int i) {
            if (i == 0) {
                return true;
            }
            wa2 wa2Var = wa2.a;
            if (!oa2.compare(fArr, wa2Var.getSrgbPrimaries$ui_graphics_release()) || !oa2.compare(irhVar, qf7.a.getD65()) || f != 0.0f || f2 != 1.0f) {
                return false;
            }
            vrd srgb = wa2Var.getSrgb();
            for (double d = 0.0d; d <= 1.0d; d += 0.00392156862745098d) {
                if (!compare(d, jd4Var, srgb.getOetfOrig$ui_graphics_release()) || !compare(d, jd4Var2, srgb.getEotfOrig$ui_graphics_release())) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isWideGamut(float[] fArr, float f, float f2) {
            float fArea = area(fArr);
            wa2 wa2Var = wa2.a;
            return (fArea / area(wa2Var.getNtsc1953Primaries$ui_graphics_release()) > 0.9f && contains(fArr, wa2Var.getSrgbPrimaries$ui_graphics_release())) || (f < 0.0f && f2 > 1.0f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] xyPrimaries(float[] fArr) {
            float[] fArr2 = new float[6];
            if (fArr.length == 9) {
                float f = fArr[0];
                float f2 = fArr[1];
                float f3 = f + f2 + fArr[2];
                fArr2[0] = f / f3;
                fArr2[1] = f2 / f3;
                float f4 = fArr[3];
                float f5 = fArr[4];
                float f6 = f4 + f5 + fArr[5];
                fArr2[2] = f4 / f6;
                fArr2[3] = f5 / f6;
                float f7 = fArr[6];
                float f8 = fArr[7];
                float f9 = f7 + f8 + fArr[8];
                fArr2[4] = f7 / f9;
                fArr2[5] = f8 / f9;
            } else {
                q70.copyInto$default(fArr, fArr2, 0, 0, 6, 6, (Object) null);
            }
            return fArr2;
        }

        @dza
        public final float[] computePrimaries$ui_graphics_release(@dza float[] fArr) {
            float[] fArrMul3x3Float3 = oa2.mul3x3Float3(fArr, new float[]{1.0f, 0.0f, 0.0f});
            float[] fArrMul3x3Float4 = oa2.mul3x3Float3(fArr, new float[]{0.0f, 1.0f, 0.0f});
            float[] fArrMul3x3Float5 = oa2.mul3x3Float3(fArr, new float[]{0.0f, 0.0f, 1.0f});
            float f = fArrMul3x3Float3[0];
            float f2 = fArrMul3x3Float3[1];
            float f3 = f + f2 + fArrMul3x3Float3[2];
            float f4 = fArrMul3x3Float4[0];
            float f5 = fArrMul3x3Float4[1];
            float f6 = f4 + f5 + fArrMul3x3Float4[2];
            float f7 = fArrMul3x3Float5[0];
            float f8 = fArrMul3x3Float5[1];
            float f9 = f7 + f8 + fArrMul3x3Float5[2];
            return new float[]{f / f3, f2 / f3, f4 / f6, f5 / f6, f7 / f9, f8 / f9};
        }

        private a() {
        }
    }

    public static final class b extends ah8 implements gm6<Double, Double> {
        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Double invoke(Double d) {
            return invoke(d.doubleValue());
        }

        @dza
        public final Double invoke(double d) {
            return Double.valueOf(vrd.this.getEotfOrig$ui_graphics_release().invoke(y6d.coerceIn(d, vrd.this.h, vrd.this.i)));
        }
    }

    public static final class c extends ah8 implements gm6<Double, Double> {
        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Double invoke(Double d) {
            return invoke(d.doubleValue());
        }

        @dza
        public final Double invoke(double d) {
            return Double.valueOf(y6d.coerceIn(vrd.this.getOetfOrig$ui_graphics_release().invoke(d), vrd.this.h, vrd.this.i));
        }
    }

    public vrd(@dza String str, @dza float[] fArr, @dza irh irhVar, @k1b float[] fArr2, @dza jd4 jd4Var, @dza jd4 jd4Var2, float f, float f2, @k1b ang angVar, int i) {
        super(str, u92.b.m4647getRgbxdoWZVw(), i, null);
        this.g = irhVar;
        this.h = f;
        this.i = f2;
        this.j = angVar;
        this.n = jd4Var;
        this.o = new c();
        this.p = new jd4() { // from class: ird
            @Override // defpackage.jd4
            public final double invoke(double d) {
                return vrd.oetfFunc$lambda$0(this.a, d);
            }
        };
        this.q = jd4Var2;
        this.r = new b();
        this.s = new jd4() { // from class: mrd
            @Override // defpackage.jd4
            public final double invoke(double d) {
                return vrd.eotfFunc$lambda$1(this.a, d);
            }
        };
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f >= f2) {
            throw new IllegalArgumentException("Invalid range: min=" + f + ", max=" + f2 + "; min must be strictly < max");
        }
        a aVar = v;
        float[] fArrXyPrimaries = aVar.xyPrimaries(fArr);
        this.k = fArrXyPrimaries;
        if (fArr2 == null) {
            this.l = aVar.computeXYZMatrix(fArrXyPrimaries, irhVar);
        } else {
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.l = fArr2;
        }
        this.m = oa2.inverse3x3(this.l);
        this.t = aVar.isWideGamut(fArrXyPrimaries, f, f2);
        this.u = aVar.isSrgb(fArrXyPrimaries, irhVar, jd4Var, jd4Var2, f, f2, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double DoubleIdentity$lambda$12(double d) {
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double _init_$lambda$10(double d, double d2) {
        if (d2 < 0.0d) {
            d2 = 0.0d;
        }
        return Math.pow(d2, 1.0d / d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double _init_$lambda$11(double d, double d2) {
        if (d2 < 0.0d) {
            d2 = 0.0d;
        }
        return Math.pow(d2, d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double _init_$lambda$2(gm6 gm6Var, double d) {
        return ((Number) gm6Var.invoke(Double.valueOf(d))).doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double _init_$lambda$3(gm6 gm6Var, double d) {
        return ((Number) gm6Var.invoke(Double.valueOf(d))).doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double _init_$lambda$4(gm6 gm6Var, double d) {
        return ((Number) gm6Var.invoke(Double.valueOf(d))).doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double _init_$lambda$5(gm6 gm6Var, double d) {
        return ((Number) gm6Var.invoke(Double.valueOf(d))).doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double _init_$lambda$6(ang angVar, double d) {
        return oa2.rcpResponse(d, angVar.getA(), angVar.getB(), angVar.getC(), angVar.getD(), angVar.getGamma());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double _init_$lambda$7(ang angVar, double d) {
        return oa2.rcpResponse(d, angVar.getA(), angVar.getB(), angVar.getC(), angVar.getD(), angVar.getE(), angVar.getF(), angVar.getGamma());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double _init_$lambda$8(ang angVar, double d) {
        return oa2.response(d, angVar.getA(), angVar.getB(), angVar.getC(), angVar.getD(), angVar.getGamma());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double _init_$lambda$9(ang angVar, double d) {
        return oa2.response(d, angVar.getA(), angVar.getB(), angVar.getC(), angVar.getD(), angVar.getE(), angVar.getF(), angVar.getGamma());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double eotfFunc$lambda$1(vrd vrdVar, double d) {
        return vrdVar.q.invoke(y6d.coerceIn(d, vrdVar.h, vrdVar.i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double oetfFunc$lambda$0(vrd vrdVar, double d) {
        return y6d.coerceIn(vrdVar.n.invoke(d), vrdVar.h, vrdVar.i);
    }

    @Override // defpackage.na2
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vrd.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        vrd vrdVar = (vrd) obj;
        if (Float.compare(vrdVar.h, this.h) != 0 || Float.compare(vrdVar.i, this.i) != 0 || !t08.areEqual(this.g, vrdVar.g) || !Arrays.equals(this.k, vrdVar.k)) {
            return false;
        }
        ang angVar = this.j;
        if (angVar != null) {
            return t08.areEqual(angVar, vrdVar.j);
        }
        if (vrdVar.j == null) {
            return true;
        }
        if (t08.areEqual(this.n, vrdVar.n)) {
            return t08.areEqual(this.q, vrdVar.q);
        }
        return false;
    }

    @dza
    @x3f(3)
    public final float[] fromLinear(float f, float f2, float f3) {
        return fromLinear(new float[]{f, f2, f3});
    }

    @Override // defpackage.na2
    @dza
    public float[] fromXyz(@dza float[] fArr) {
        oa2.mul3x3Float3(this.m, fArr);
        fArr[0] = (float) this.p.invoke(fArr[0]);
        fArr[1] = (float) this.p.invoke(fArr[1]);
        fArr[2] = (float) this.p.invoke(fArr[2]);
        return fArr;
    }

    @dza
    public final gm6<Double, Double> getEotf() {
        return this.r;
    }

    @dza
    public final jd4 getEotfFunc$ui_graphics_release() {
        return this.s;
    }

    @dza
    public final jd4 getEotfOrig$ui_graphics_release() {
        return this.q;
    }

    @dza
    @x3f(9)
    public final float[] getInverseTransform() {
        float[] fArr = this.m;
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        t08.checkNotNullExpressionValue(fArrCopyOf, "copyOf(this, size)");
        return fArrCopyOf;
    }

    @dza
    public final float[] getInverseTransform$ui_graphics_release() {
        return this.m;
    }

    @Override // defpackage.na2
    public float getMaxValue(int i) {
        return this.i;
    }

    @Override // defpackage.na2
    public float getMinValue(int i) {
        return this.h;
    }

    @dza
    public final gm6<Double, Double> getOetf() {
        return this.o;
    }

    @dza
    public final jd4 getOetfFunc$ui_graphics_release() {
        return this.p;
    }

    @dza
    public final jd4 getOetfOrig$ui_graphics_release() {
        return this.n;
    }

    @dza
    @x3f(MediaDescriptionCompat.BT_FOLDER_TYPE_YEARS)
    public final float[] getPrimaries() {
        float[] fArr = this.k;
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        t08.checkNotNullExpressionValue(fArrCopyOf, "copyOf(this, size)");
        return fArrCopyOf;
    }

    @dza
    public final float[] getPrimaries$ui_graphics_release() {
        return this.k;
    }

    @k1b
    public final ang getTransferParameters() {
        return this.j;
    }

    @dza
    @x3f(9)
    public final float[] getTransform() {
        float[] fArr = this.l;
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        t08.checkNotNullExpressionValue(fArrCopyOf, "copyOf(this, size)");
        return fArrCopyOf;
    }

    @dza
    public final float[] getTransform$ui_graphics_release() {
        return this.l;
    }

    @dza
    public final irh getWhitePoint() {
        return this.g;
    }

    @Override // defpackage.na2
    public int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + this.g.hashCode()) * 31) + Arrays.hashCode(this.k)) * 31;
        float f = this.h;
        int iFloatToIntBits = (iHashCode + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.i;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        ang angVar = this.j;
        int iHashCode2 = iFloatToIntBits2 + (angVar != null ? angVar.hashCode() : 0);
        return this.j == null ? (((iHashCode2 * 31) + this.n.hashCode()) * 31) + this.q.hashCode() : iHashCode2;
    }

    @Override // defpackage.na2
    public boolean isSrgb() {
        return this.u;
    }

    @Override // defpackage.na2
    public boolean isWideGamut() {
        return this.t;
    }

    @dza
    @x3f(3)
    public final float[] toLinear(float f, float f2, float f3) {
        return toLinear(new float[]{f, f2, f3});
    }

    @Override // defpackage.na2
    public long toXy$ui_graphics_release(float f, float f2, float f3) {
        float fInvoke = (float) this.s.invoke(f);
        float fInvoke2 = (float) this.s.invoke(f2);
        float fInvoke3 = (float) this.s.invoke(f3);
        float[] fArr = this.l;
        return (((long) Float.floatToRawIntBits(((fArr[0] * fInvoke) + (fArr[3] * fInvoke2)) + (fArr[6] * fInvoke3))) << 32) | (((long) Float.floatToRawIntBits((fArr[1] * fInvoke) + (fArr[4] * fInvoke2) + (fArr[7] * fInvoke3))) & 4294967295L);
    }

    @Override // defpackage.na2
    @dza
    public float[] toXyz(@dza float[] fArr) {
        fArr[0] = (float) this.s.invoke(fArr[0]);
        fArr[1] = (float) this.s.invoke(fArr[1]);
        fArr[2] = (float) this.s.invoke(fArr[2]);
        return oa2.mul3x3Float3(this.l, fArr);
    }

    @Override // defpackage.na2
    public float toZ$ui_graphics_release(float f, float f2, float f3) {
        float fInvoke = (float) this.s.invoke(f);
        float fInvoke2 = (float) this.s.invoke(f2);
        float fInvoke3 = (float) this.s.invoke(f3);
        float[] fArr = this.l;
        return (fArr[2] * fInvoke) + (fArr[5] * fInvoke2) + (fArr[8] * fInvoke3);
    }

    @Override // defpackage.na2
    /* JADX INFO: renamed from: xyzaToColor-JlNiLsg$ui_graphics_release */
    public long mo1917xyzaToColorJlNiLsg$ui_graphics_release(float f, float f2, float f3, float f4, @dza na2 na2Var) {
        float[] fArr = this.m;
        return p92.Color((float) this.p.invoke((fArr[0] * f) + (fArr[3] * f2) + (fArr[6] * f3)), (float) this.p.invoke((fArr[1] * f) + (fArr[4] * f2) + (fArr[7] * f3)), (float) this.p.invoke((fArr[2] * f) + (fArr[5] * f2) + (fArr[8] * f3)), f4, na2Var);
    }

    @dza
    @x3f(min = 3)
    public final float[] fromLinear(@dza @x3f(min = 3) float[] fArr) {
        fArr[0] = (float) this.p.invoke(fArr[0]);
        fArr[1] = (float) this.p.invoke(fArr[1]);
        fArr[2] = (float) this.p.invoke(fArr[2]);
        return fArr;
    }

    @dza
    @x3f(min = 9)
    public final float[] getInverseTransform(@dza @x3f(min = 9) float[] fArr) {
        return q70.copyInto$default(this.m, fArr, 0, 0, 0, 14, (Object) null);
    }

    @dza
    @x3f(min = MediaDescriptionCompat.BT_FOLDER_TYPE_YEARS)
    public final float[] getPrimaries(@dza @x3f(min = MediaDescriptionCompat.BT_FOLDER_TYPE_YEARS) float[] fArr) {
        return q70.copyInto$default(this.k, fArr, 0, 0, 0, 14, (Object) null);
    }

    @dza
    @x3f(min = 9)
    public final float[] getTransform(@dza @x3f(min = 9) float[] fArr) {
        return q70.copyInto$default(this.l, fArr, 0, 0, 0, 14, (Object) null);
    }

    @dza
    @x3f(min = 3)
    public final float[] toLinear(@dza @x3f(min = 3) float[] fArr) {
        fArr[0] = (float) this.s.invoke(fArr[0]);
        fArr[1] = (float) this.s.invoke(fArr[1]);
        fArr[2] = (float) this.s.invoke(fArr[2]);
        return fArr;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public vrd(@dza @x3f(min = 1) String str, @dza @x3f(9) float[] fArr, @dza final gm6<? super Double, Double> gm6Var, @dza final gm6<? super Double, Double> gm6Var2) {
        a aVar = v;
        this(str, aVar.computePrimaries$ui_graphics_release(fArr), aVar.computeWhitePoint(fArr), null, new jd4() { // from class: ord
            @Override // defpackage.jd4
            public final double invoke(double d) {
                return vrd._init_$lambda$2(gm6Var, d);
            }
        }, new jd4() { // from class: prd
            @Override // defpackage.jd4
            public final double invoke(double d) {
                return vrd._init_$lambda$3(gm6Var2, d);
            }
        }, 0.0f, 1.0f, null, -1);
    }

    public vrd(@dza @x3f(min = 1) String str, @dza @x3f(max = 9, min = MediaDescriptionCompat.BT_FOLDER_TYPE_YEARS) float[] fArr, @dza irh irhVar, @dza final gm6<? super Double, Double> gm6Var, @dza final gm6<? super Double, Double> gm6Var2, float f, float f2) {
        this(str, fArr, irhVar, null, new jd4() { // from class: srd
            @Override // defpackage.jd4
            public final double invoke(double d) {
                return vrd._init_$lambda$4(gm6Var, d);
            }
        }, new jd4() { // from class: trd
            @Override // defpackage.jd4
            public final double invoke(double d) {
                return vrd._init_$lambda$5(gm6Var2, d);
            }
        }, f, f2, null, -1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public vrd(@dza @x3f(min = 1) String str, @dza @x3f(9) float[] fArr, @dza ang angVar) {
        a aVar = v;
        this(str, aVar.computePrimaries$ui_graphics_release(fArr), aVar.computeWhitePoint(fArr), angVar, -1);
    }

    public vrd(@dza @x3f(min = 1) String str, @dza @x3f(max = 9, min = MediaDescriptionCompat.BT_FOLDER_TYPE_YEARS) float[] fArr, @dza irh irhVar, @dza ang angVar) {
        this(str, fArr, irhVar, angVar, -1);
    }

    public vrd(@dza String str, @dza float[] fArr, @dza irh irhVar, @dza final ang angVar, int i) {
        this(str, fArr, irhVar, null, (angVar.getE() == 0.0d && angVar.getF() == 0.0d) ? new jd4() { // from class: urd
            @Override // defpackage.jd4
            public final double invoke(double d) {
                return vrd._init_$lambda$6(angVar, d);
            }
        } : new jd4() { // from class: jrd
            @Override // defpackage.jd4
            public final double invoke(double d) {
                return vrd._init_$lambda$7(angVar, d);
            }
        }, (angVar.getE() == 0.0d && angVar.getF() == 0.0d) ? new jd4() { // from class: krd
            @Override // defpackage.jd4
            public final double invoke(double d) {
                return vrd._init_$lambda$8(angVar, d);
            }
        } : new jd4() { // from class: lrd
            @Override // defpackage.jd4
            public final double invoke(double d) {
                return vrd._init_$lambda$9(angVar, d);
            }
        }, 0.0f, 1.0f, angVar, i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public vrd(@dza @x3f(min = 1) String str, @dza @x3f(9) float[] fArr, double d) {
        a aVar = v;
        this(str, aVar.computePrimaries$ui_graphics_release(fArr), aVar.computeWhitePoint(fArr), d, 0.0f, 1.0f, -1);
    }

    public vrd(@dza @x3f(min = 1) String str, @dza @x3f(max = 9, min = MediaDescriptionCompat.BT_FOLDER_TYPE_YEARS) float[] fArr, @dza irh irhVar, double d) {
        this(str, fArr, irhVar, d, 0.0f, 1.0f, -1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public vrd(@dza String str, @dza float[] fArr, @dza irh irhVar, final double d, float f, float f2, int i) {
        jd4 jd4Var;
        jd4 jd4Var2;
        if (d == 1.0d) {
            jd4Var = w;
        } else {
            jd4Var = new jd4() { // from class: qrd
                @Override // defpackage.jd4
                public final double invoke(double d2) {
                    return vrd._init_$lambda$10(d, d2);
                }
            };
        }
        jd4 jd4Var3 = jd4Var;
        if (d == 1.0d) {
            jd4Var2 = w;
        } else {
            jd4Var2 = new jd4() { // from class: rrd
                @Override // defpackage.jd4
                public final double invoke(double d2) {
                    return vrd._init_$lambda$11(d, d2);
                }
            };
        }
        this(str, fArr, irhVar, null, jd4Var3, jd4Var2, f, f2, new ang(d, 1.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 96, null), i);
    }

    public vrd(@dza vrd vrdVar, @dza float[] fArr, @dza irh irhVar) {
        this(vrdVar.getName(), vrdVar.k, irhVar, fArr, vrdVar.n, vrdVar.q, vrdVar.h, vrdVar.i, vrdVar.j, -1);
    }
}
