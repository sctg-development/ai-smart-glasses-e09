package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wa2 {

    @dza
    public static final wa2 a = new wa2();

    @dza
    public static final float[] b;

    @dza
    public static final float[] c;

    @dza
    public static final ang d;

    @dza
    public static final ang e;

    @dza
    public static final vrd f;

    @dza
    public static final vrd g;

    @dza
    public static final vrd h;

    @dza
    public static final vrd i;

    @dza
    public static final vrd j;

    @dza
    public static final vrd k;

    @dza
    public static final vrd l;

    @dza
    public static final vrd m;

    @dza
    public static final vrd n;

    @dza
    public static final vrd o;

    @dza
    public static final vrd p;

    @dza
    public static final vrd q;

    @dza
    public static final vrd r;

    @dza
    public static final vrd s;

    @dza
    public static final na2 t;

    @dza
    public static final na2 u;

    @dza
    public static final vrd v;

    @dza
    public static final na2 w;

    @dza
    public static final na2[] x;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        b = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        c = fArr2;
        ang angVar = new ang(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 0.0d, 0.0d, 96, null);
        d = angVar;
        ang angVar2 = new ang(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 0.0d, 0.0d, 96, null);
        e = angVar2;
        qf7 qf7Var = qf7.a;
        vrd vrdVar = new vrd("sRGB IEC61966-2.1", fArr, qf7Var.getD65(), angVar, 0);
        f = vrdVar;
        vrd vrdVar2 = new vrd("sRGB IEC61966-2.1 (Linear)", fArr, qf7Var.getD65(), 1.0d, 0.0f, 1.0f, 1);
        g = vrdVar2;
        vrd vrdVar3 = new vrd("scRGB-nl IEC 61966-2-2:2003", fArr, qf7Var.getD65(), null, new jd4() { // from class: ua2
            @Override // defpackage.jd4
            public final double invoke(double d2) {
                return wa2.ExtendedSrgb$lambda$0(d2);
            }
        }, new jd4() { // from class: va2
            @Override // defpackage.jd4
            public final double invoke(double d2) {
                return wa2.ExtendedSrgb$lambda$1(d2);
            }
        }, -0.799f, 2.399f, angVar, 2);
        h = vrdVar3;
        vrd vrdVar4 = new vrd("scRGB IEC 61966-2-2:2003", fArr, qf7Var.getD65(), 1.0d, -0.5f, 7.499f, 3);
        i = vrdVar4;
        vrd vrdVar5 = new vrd("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, qf7Var.getD65(), new ang(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d, 96, null), 4);
        j = vrdVar5;
        vrd vrdVar6 = new vrd("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, qf7Var.getD65(), new ang(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d, 0.0d, 0.0d, 96, null), 5);
        k = vrdVar6;
        vrd vrdVar7 = new vrd("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new irh(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        l = vrdVar7;
        vrd vrdVar8 = new vrd("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, qf7Var.getD65(), angVar, 7);
        m = vrdVar8;
        vrd vrdVar9 = new vrd("NTSC (1953)", fArr2, qf7Var.getC(), new ang(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d, 96, null), 8);
        n = vrdVar9;
        vrd vrdVar10 = new vrd("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, qf7Var.getD65(), new ang(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d, 96, null), 9);
        o = vrdVar10;
        vrd vrdVar11 = new vrd("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, qf7Var.getD65(), 2.2d, 0.0f, 1.0f, 10);
        p = vrdVar11;
        vrd vrdVar12 = new vrd("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, qf7Var.getD50(), new ang(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d, 0.0d, 0.0d, 96, null), 11);
        q = vrdVar12;
        vrd vrdVar13 = new vrd("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, qf7Var.getD60(), 1.0d, -65504.0f, 65504.0f, 12);
        r = vrdVar13;
        vrd vrdVar14 = new vrd("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, qf7Var.getD60(), 1.0d, -65504.0f, 65504.0f, 13);
        s = vrdVar14;
        g0i g0iVar = new g0i("Generic XYZ", 14);
        t = g0iVar;
        tg8 tg8Var = new tg8("Generic L*a*b*", 15);
        u = tg8Var;
        vrd vrdVar15 = new vrd("None", fArr, qf7Var.getD65(), angVar2, 16);
        v = vrdVar15;
        nkb nkbVar = new nkb("Oklab", 17);
        w = nkbVar;
        x = new na2[]{vrdVar, vrdVar2, vrdVar3, vrdVar4, vrdVar5, vrdVar6, vrdVar7, vrdVar8, vrdVar9, vrdVar10, vrdVar11, vrdVar12, vrdVar13, vrdVar14, g0iVar, tg8Var, vrdVar15, nkbVar};
    }

    private wa2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double ExtendedSrgb$lambda$0(double d2) {
        return oa2.absRcpResponse(d2, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 2.4d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double ExtendedSrgb$lambda$1(double d2) {
        return oa2.absResponse(d2, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 2.4d);
    }

    @dza
    public final vrd getAces() {
        return r;
    }

    @dza
    public final vrd getAcescg() {
        return s;
    }

    @dza
    public final vrd getAdobeRgb() {
        return p;
    }

    @dza
    public final vrd getBt2020() {
        return k;
    }

    @dza
    public final vrd getBt709() {
        return j;
    }

    @dza
    public final na2 getCieLab() {
        return u;
    }

    @dza
    public final na2 getCieXyz() {
        return t;
    }

    @dza
    public final na2 getColorSpace$ui_graphics_release(int i2) {
        return getColorSpacesArray$ui_graphics_release()[i2];
    }

    @dza
    public final na2[] getColorSpacesArray$ui_graphics_release() {
        return x;
    }

    @dza
    public final vrd getDciP3() {
        return l;
    }

    @dza
    public final vrd getDisplayP3() {
        return m;
    }

    @dza
    public final vrd getExtendedSrgb() {
        return h;
    }

    @dza
    public final vrd getLinearExtendedSrgb() {
        return i;
    }

    @dza
    public final vrd getLinearSrgb() {
        return g;
    }

    @dza
    public final vrd getNtsc1953() {
        return n;
    }

    @dza
    public final float[] getNtsc1953Primaries$ui_graphics_release() {
        return c;
    }

    @dza
    public final na2 getOklab() {
        return w;
    }

    @dza
    public final vrd getProPhotoRgb() {
        return q;
    }

    @dza
    public final vrd getSmpteC() {
        return o;
    }

    @dza
    public final vrd getSrgb() {
        return f;
    }

    @dza
    public final float[] getSrgbPrimaries$ui_graphics_release() {
        return b;
    }

    @dza
    public final ang getSrgbTransferParameters$ui_graphics_release() {
        return d;
    }

    @dza
    public final vrd getUnspecified$ui_graphics_release() {
        return v;
    }

    @k1b
    public final na2 match(@dza @x3f(9) float[] fArr, @dza ang angVar) {
        for (na2 na2Var : x) {
            if (u92.m4640equalsimpl0(na2Var.m3364getModelxdoWZVw(), u92.b.m4647getRgbxdoWZVw())) {
                na2 na2VarAdapt$default = oa2.adapt$default(na2Var, qf7.a.getD50(), null, 2, null);
                t08.checkNotNull(na2VarAdapt$default, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
                vrd vrdVar = (vrd) na2VarAdapt$default;
                if (oa2.compare(fArr, vrdVar.getTransform$ui_graphics_release()) && oa2.compare(angVar, vrdVar.getTransferParameters())) {
                    return na2Var;
                }
            }
        }
        return null;
    }
}
