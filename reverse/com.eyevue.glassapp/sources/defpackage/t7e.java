package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class t7e extends xm4 {
    public static final double[] l = {0.0d, 21.0d, 51.0d, 121.0d, 151.0d, 191.0d, 271.0d, 321.0d, 360.0d};
    public static final double[] m = {45.0d, 95.0d, 45.0d, 20.0d, 45.0d, 90.0d, 45.0d, 45.0d, 45.0d};
    public static final double[] n = {120.0d, 120.0d, 20.0d, 45.0d, 20.0d, 15.0d, 20.0d, 120.0d, 120.0d};

    /* JADX WARN: Illegal instructions before constructor call */
    public t7e(t57 t57Var, boolean z, double d) {
        abh abhVar = abh.EXPRESSIVE;
        jeg jegVarFromHueAndChroma = jeg.fromHueAndChroma(iq9.sanitizeDegreesDouble(t57Var.getHue() + 120.0d), 40.0d);
        double[] dArr = l;
        super(t57Var, abhVar, z, d, jegVarFromHueAndChroma, jeg.fromHueAndChroma(xm4.getRotatedHue(t57Var, dArr, m), 24.0d), jeg.fromHueAndChroma(xm4.getRotatedHue(t57Var, dArr, n), 32.0d), jeg.fromHueAndChroma(t57Var.getHue(), 8.0d), jeg.fromHueAndChroma(t57Var.getHue(), 12.0d));
    }
}
