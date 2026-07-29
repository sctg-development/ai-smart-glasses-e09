package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class xm4 {
    public final int a;
    public final t57 b;
    public final abh c;
    public final boolean d;
    public final double e;
    public final jeg f;
    public final jeg g;
    public final jeg h;
    public final jeg i;
    public final jeg j;
    public final jeg k = jeg.fromHueAndChroma(25.0d, 84.0d);

    public xm4(t57 t57Var, abh abhVar, boolean z, double d, jeg jegVar, jeg jegVar2, jeg jegVar3, jeg jegVar4, jeg jegVar5) {
        this.a = t57Var.toInt();
        this.b = t57Var;
        this.c = abhVar;
        this.d = z;
        this.e = d;
        this.f = jegVar;
        this.g = jegVar2;
        this.h = jegVar3;
        this.i = jegVar4;
        this.j = jegVar5;
    }

    public static double getRotatedHue(t57 t57Var, double[] dArr, double[] dArr2) {
        double hue = t57Var.getHue();
        int i = 0;
        if (dArr2.length == 1) {
            return iq9.sanitizeDegreesDouble(hue + dArr2[0]);
        }
        int length = dArr.length;
        while (i <= length - 2) {
            double d = dArr[i];
            int i2 = i + 1;
            double d2 = dArr[i2];
            if (d < hue && hue < d2) {
                return iq9.sanitizeDegreesDouble(hue + dArr2[i]);
            }
            i = i2;
        }
        return hue;
    }
}
