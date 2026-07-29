package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class y7e extends xm4 {
    public static final double[] l = {0.0d, 41.0d, 61.0d, 101.0d, 131.0d, 181.0d, 251.0d, 301.0d, 360.0d};
    public static final double[] m = {18.0d, 15.0d, 10.0d, 12.0d, 15.0d, 18.0d, 15.0d, 12.0d, 12.0d};
    public static final double[] n = {35.0d, 30.0d, 20.0d, 25.0d, 30.0d, 35.0d, 30.0d, 25.0d, 25.0d};

    /* JADX WARN: Illegal instructions before constructor call */
    public y7e(t57 t57Var, boolean z, double d) {
        abh abhVar = abh.VIBRANT;
        jeg jegVarFromHueAndChroma = jeg.fromHueAndChroma(t57Var.getHue(), 200.0d);
        double[] dArr = l;
        super(t57Var, abhVar, z, d, jegVarFromHueAndChroma, jeg.fromHueAndChroma(xm4.getRotatedHue(t57Var, dArr, m), 24.0d), jeg.fromHueAndChroma(xm4.getRotatedHue(t57Var, dArr, n), 32.0d), jeg.fromHueAndChroma(t57Var.getHue(), 8.0d), jeg.fromHueAndChroma(t57Var.getHue(), 12.0d));
    }
}
