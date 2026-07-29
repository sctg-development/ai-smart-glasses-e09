package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class t31 {
    private t31() {
    }

    public static int cam16Ucs(int i, int i2, double d) {
        gn1 gn1VarFromInt = gn1.fromInt(i);
        gn1 gn1VarFromInt2 = gn1.fromInt(i2);
        double jstar = gn1VarFromInt.getJstar();
        double astar = gn1VarFromInt.getAstar();
        double bstar = gn1VarFromInt.getBstar();
        return gn1.fromUcs(jstar + ((gn1VarFromInt2.getJstar() - jstar) * d), astar + ((gn1VarFromInt2.getAstar() - astar) * d), bstar + ((gn1VarFromInt2.getBstar() - bstar) * d)).toInt();
    }

    public static int harmonize(int i, int i2) {
        t57 t57VarFromInt = t57.fromInt(i);
        t57 t57VarFromInt2 = t57.fromInt(i2);
        return t57.from(iq9.sanitizeDegreesDouble(t57VarFromInt.getHue() + (Math.min(iq9.differenceDegrees(t57VarFromInt.getHue(), t57VarFromInt2.getHue()) * 0.5d, 15.0d) * iq9.rotationDirection(t57VarFromInt.getHue(), t57VarFromInt2.getHue()))), t57VarFromInt.getChroma(), t57VarFromInt.getTone()).toInt();
    }

    public static int hctHue(int i, int i2, double d) {
        return t57.from(gn1.fromInt(cam16Ucs(i, i2, d)).getHue(), gn1.fromInt(i).getChroma(), cb2.lstarFromArgb(i)).toInt();
    }
}
