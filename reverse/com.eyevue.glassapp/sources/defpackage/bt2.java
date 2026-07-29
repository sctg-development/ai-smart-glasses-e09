package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nConnector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Connector.kt\nandroidx/compose/ui/graphics/colorspace/Connector\n+ 2 Color.kt\nandroidx/compose/ui/graphics/Color\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,349:1\n231#2:350\n235#2,9:351\n72#3:360\n86#3:362\n22#4:361\n22#4:363\n*S KotlinDebug\n*F\n+ 1 Connector.kt\nandroidx/compose/ui/graphics/colorspace/Connector\n*L\n-1#1:350\n163#1:351,9\n165#1:360\n166#1:362\n165#1:361\n166#1:363\n*E\n"})
public class bt2 {

    @dza
    public static final a g = new a(null);

    @dza
    public final na2 a;

    @dza
    public final na2 b;

    @dza
    public final na2 c;

    @dza
    public final na2 d;
    public final int e;

    @k1b
    public final float[] f;

    public static final class a {

        /* JADX INFO: renamed from: bt2$a$a, reason: collision with other inner class name */
        public static final class C0208a extends bt2 {
            public C0208a(na2 na2Var, int i) {
                super(na2Var, na2Var, i, null);
            }

            @Override // defpackage.bt2
            @dza
            public float[] transform(@dza float[] fArr) {
                return fArr;
            }

            @Override // defpackage.bt2
            /* JADX INFO: renamed from: transformToColor-l2rxGTc$ui_graphics_release */
            public long mo938transformToColorl2rxGTc$ui_graphics_release(long j) {
                return j;
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: computeTransform-YBCOT_4, reason: not valid java name */
        public final float[] m940computeTransformYBCOT_4(na2 na2Var, na2 na2Var2, int i) {
            if (!uhd.m4662equalsimpl0(i, uhd.b.m4666getAbsoluteuksYyKA())) {
                return null;
            }
            long jM3364getModelxdoWZVw = na2Var.m3364getModelxdoWZVw();
            u92.a aVar = u92.b;
            boolean zM4640equalsimpl0 = u92.m4640equalsimpl0(jM3364getModelxdoWZVw, aVar.m4647getRgbxdoWZVw());
            boolean zM4640equalsimpl1 = u92.m4640equalsimpl0(na2Var2.m3364getModelxdoWZVw(), aVar.m4647getRgbxdoWZVw());
            if (zM4640equalsimpl0 && zM4640equalsimpl1) {
                return null;
            }
            if (!zM4640equalsimpl0 && !zM4640equalsimpl1) {
                return null;
            }
            if (!zM4640equalsimpl0) {
                na2Var = na2Var2;
            }
            t08.checkNotNull(na2Var, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
            vrd vrdVar = (vrd) na2Var;
            float[] xyz$ui_graphics_release = zM4640equalsimpl0 ? vrdVar.getWhitePoint().toXyz$ui_graphics_release() : qf7.a.getD50Xyz$ui_graphics_release();
            float[] xyz$ui_graphics_release2 = zM4640equalsimpl1 ? vrdVar.getWhitePoint().toXyz$ui_graphics_release() : qf7.a.getD50Xyz$ui_graphics_release();
            return new float[]{xyz$ui_graphics_release[0] / xyz$ui_graphics_release2[0], xyz$ui_graphics_release[1] / xyz$ui_graphics_release2[1], xyz$ui_graphics_release[2] / xyz$ui_graphics_release2[2]};
        }

        @dza
        public final bt2 identity$ui_graphics_release(@dza na2 na2Var) {
            return new C0208a(na2Var, uhd.b.m4668getRelativeuksYyKA());
        }

        private a() {
        }
    }

    @p9f({"SMAP\nConnector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Connector.kt\nandroidx/compose/ui/graphics/colorspace/Connector$RgbConnector\n+ 2 Color.kt\nandroidx/compose/ui/graphics/Color\n+ 3 ColorSpace.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpaceKt\n*L\n1#1,349:1\n231#2:350\n235#2,9:351\n716#3:360\n735#3:361\n754#3:362\n*S KotlinDebug\n*F\n+ 1 Connector.kt\nandroidx/compose/ui/graphics/colorspace/Connector$RgbConnector\n*L\n-1#1:350\n202#1:351,9\n206#1:360\n207#1:361\n208#1:362\n*E\n"})
    public static final class b extends bt2 {

        @dza
        public final vrd h;

        @dza
        public final vrd i;

        @dza
        public final float[] j;

        public /* synthetic */ b(vrd vrdVar, vrd vrdVar2, int i, oo3 oo3Var) {
            this(vrdVar, vrdVar2, i);
        }

        /* JADX INFO: renamed from: computeTransform-YBCOT_4, reason: not valid java name */
        private final float[] m941computeTransformYBCOT_4(vrd vrdVar, vrd vrdVar2, int i) {
            if (oa2.compare(vrdVar.getWhitePoint(), vrdVar2.getWhitePoint())) {
                return oa2.mul3x3(vrdVar2.getInverseTransform$ui_graphics_release(), vrdVar.getTransform$ui_graphics_release());
            }
            float[] transform$ui_graphics_release = vrdVar.getTransform$ui_graphics_release();
            float[] inverseTransform$ui_graphics_release = vrdVar2.getInverseTransform$ui_graphics_release();
            float[] xyz$ui_graphics_release = vrdVar.getWhitePoint().toXyz$ui_graphics_release();
            float[] xyz$ui_graphics_release2 = vrdVar2.getWhitePoint().toXyz$ui_graphics_release();
            irh whitePoint = vrdVar.getWhitePoint();
            qf7 qf7Var = qf7.a;
            if (!oa2.compare(whitePoint, qf7Var.getD50())) {
                float[] transform$ui_graphics_release2 = gh.b.getBradford().getTransform$ui_graphics_release();
                float[] d50Xyz$ui_graphics_release = qf7Var.getD50Xyz$ui_graphics_release();
                float[] fArrCopyOf = Arrays.copyOf(d50Xyz$ui_graphics_release, d50Xyz$ui_graphics_release.length);
                t08.checkNotNullExpressionValue(fArrCopyOf, "copyOf(this, size)");
                transform$ui_graphics_release = oa2.mul3x3(oa2.chromaticAdaptation(transform$ui_graphics_release2, xyz$ui_graphics_release, fArrCopyOf), vrdVar.getTransform$ui_graphics_release());
            }
            if (!oa2.compare(vrdVar2.getWhitePoint(), qf7Var.getD50())) {
                float[] transform$ui_graphics_release3 = gh.b.getBradford().getTransform$ui_graphics_release();
                float[] d50Xyz$ui_graphics_release2 = qf7Var.getD50Xyz$ui_graphics_release();
                float[] fArrCopyOf2 = Arrays.copyOf(d50Xyz$ui_graphics_release2, d50Xyz$ui_graphics_release2.length);
                t08.checkNotNullExpressionValue(fArrCopyOf2, "copyOf(this, size)");
                inverseTransform$ui_graphics_release = oa2.inverse3x3(oa2.mul3x3(oa2.chromaticAdaptation(transform$ui_graphics_release3, xyz$ui_graphics_release2, fArrCopyOf2), vrdVar2.getTransform$ui_graphics_release()));
            }
            if (uhd.m4662equalsimpl0(i, uhd.b.m4666getAbsoluteuksYyKA())) {
                transform$ui_graphics_release = oa2.mul3x3Diag(new float[]{xyz$ui_graphics_release[0] / xyz$ui_graphics_release2[0], xyz$ui_graphics_release[1] / xyz$ui_graphics_release2[1], xyz$ui_graphics_release[2] / xyz$ui_graphics_release2[2]}, transform$ui_graphics_release);
            }
            return oa2.mul3x3(inverseTransform$ui_graphics_release, transform$ui_graphics_release);
        }

        @Override // defpackage.bt2
        @dza
        public float[] transform(@dza float[] fArr) {
            fArr[0] = (float) this.h.getEotfFunc$ui_graphics_release().invoke(fArr[0]);
            fArr[1] = (float) this.h.getEotfFunc$ui_graphics_release().invoke(fArr[1]);
            fArr[2] = (float) this.h.getEotfFunc$ui_graphics_release().invoke(fArr[2]);
            oa2.mul3x3Float3(this.j, fArr);
            fArr[0] = (float) this.i.getOetfFunc$ui_graphics_release().invoke(fArr[0]);
            fArr[1] = (float) this.i.getOetfFunc$ui_graphics_release().invoke(fArr[1]);
            fArr[2] = (float) this.i.getOetfFunc$ui_graphics_release().invoke(fArr[2]);
            return fArr;
        }

        @Override // defpackage.bt2
        /* JADX INFO: renamed from: transformToColor-l2rxGTc$ui_graphics_release */
        public long mo938transformToColorl2rxGTc$ui_graphics_release(long j) {
            float fM1590getRedimpl = e92.m1590getRedimpl(j);
            float fM1589getGreenimpl = e92.m1589getGreenimpl(j);
            float fM1587getBlueimpl = e92.m1587getBlueimpl(j);
            float fM1586getAlphaimpl = e92.m1586getAlphaimpl(j);
            float fInvoke = (float) this.h.getEotfFunc$ui_graphics_release().invoke(fM1590getRedimpl);
            float fInvoke2 = (float) this.h.getEotfFunc$ui_graphics_release().invoke(fM1589getGreenimpl);
            float fInvoke3 = (float) this.h.getEotfFunc$ui_graphics_release().invoke(fM1587getBlueimpl);
            float[] fArr = this.j;
            return p92.Color((float) this.i.getOetfFunc$ui_graphics_release().invoke((fArr[0] * fInvoke) + (fArr[3] * fInvoke2) + (fArr[6] * fInvoke3)), (float) this.i.getOetfFunc$ui_graphics_release().invoke((fArr[1] * fInvoke) + (fArr[4] * fInvoke2) + (fArr[7] * fInvoke3)), (float) this.i.getOetfFunc$ui_graphics_release().invoke((fArr[2] * fInvoke) + (fArr[5] * fInvoke2) + (fArr[8] * fInvoke3)), fM1586getAlphaimpl, this.i);
        }

        private b(vrd vrdVar, vrd vrdVar2, int i) {
            super(vrdVar, vrdVar2, vrdVar, vrdVar2, i, null, null);
            this.h = vrdVar;
            this.i = vrdVar2;
            this.j = m941computeTransformYBCOT_4(vrdVar, vrdVar2, i);
        }
    }

    public /* synthetic */ bt2(na2 na2Var, na2 na2Var2, int i, oo3 oo3Var) {
        this(na2Var, na2Var2, i);
    }

    @dza
    public final na2 getDestination() {
        return this.b;
    }

    /* JADX INFO: renamed from: getRenderIntent-uksYyKA, reason: not valid java name */
    public final int m937getRenderIntentuksYyKA() {
        return this.e;
    }

    @dza
    public final na2 getSource() {
        return this.a;
    }

    @dza
    @x3f(3)
    public final float[] transform(float f, float f2, float f3) {
        return transform(new float[]{f, f2, f3});
    }

    /* JADX INFO: renamed from: transformToColor-l2rxGTc$ui_graphics_release, reason: not valid java name */
    public long mo938transformToColorl2rxGTc$ui_graphics_release(long j) {
        float fM1590getRedimpl = e92.m1590getRedimpl(j);
        float fM1589getGreenimpl = e92.m1589getGreenimpl(j);
        float fM1587getBlueimpl = e92.m1587getBlueimpl(j);
        float fM1586getAlphaimpl = e92.m1586getAlphaimpl(j);
        long xy$ui_graphics_release = this.c.toXy$ui_graphics_release(fM1590getRedimpl, fM1589getGreenimpl, fM1587getBlueimpl);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (xy$ui_graphics_release >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (xy$ui_graphics_release & 4294967295L));
        float z$ui_graphics_release = this.c.toZ$ui_graphics_release(fM1590getRedimpl, fM1589getGreenimpl, fM1587getBlueimpl);
        float[] fArr = this.f;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            z$ui_graphics_release *= fArr[2];
        }
        float f = fIntBitsToFloat;
        return this.d.mo1917xyzaToColorJlNiLsg$ui_graphics_release(f, fIntBitsToFloat2, z$ui_graphics_release, fM1586getAlphaimpl, this.b);
    }

    public /* synthetic */ bt2(na2 na2Var, na2 na2Var2, na2 na2Var3, na2 na2Var4, int i, float[] fArr, oo3 oo3Var) {
        this(na2Var, na2Var2, na2Var3, na2Var4, i, fArr);
    }

    @dza
    @x3f(min = 3)
    public float[] transform(@dza @x3f(min = 3) float[] fArr) {
        float[] xyz = this.c.toXyz(fArr);
        float[] fArr2 = this.f;
        if (fArr2 != null) {
            xyz[0] = xyz[0] * fArr2[0];
            xyz[1] = xyz[1] * fArr2[1];
            xyz[2] = xyz[2] * fArr2[2];
        }
        return this.d.fromXyz(xyz);
    }

    private bt2(na2 na2Var, na2 na2Var2, na2 na2Var3, na2 na2Var4, int i, float[] fArr) {
        this.a = na2Var;
        this.b = na2Var2;
        this.c = na2Var3;
        this.d = na2Var4;
        this.e = i;
        this.f = fArr;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private bt2(na2 na2Var, na2 na2Var2, int i) {
        long jM3364getModelxdoWZVw = na2Var.m3364getModelxdoWZVw();
        u92.a aVar = u92.b;
        this(na2Var, na2Var2, u92.m4640equalsimpl0(jM3364getModelxdoWZVw, aVar.m4647getRgbxdoWZVw()) ? oa2.adapt$default(na2Var, qf7.a.getD50(), null, 2, null) : na2Var, u92.m4640equalsimpl0(na2Var2.m3364getModelxdoWZVw(), aVar.m4647getRgbxdoWZVw()) ? oa2.adapt$default(na2Var2, qf7.a.getD50(), null, 2, null) : na2Var2, i, g.m940computeTransformYBCOT_4(na2Var, na2Var2, i), null);
    }
}
