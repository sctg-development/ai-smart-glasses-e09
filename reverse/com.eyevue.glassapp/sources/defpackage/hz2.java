package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class hz2 {
    public static final double a = 1.0d;
    public static final double b = 21.0d;
    public static final double c = 3.0d;
    public static final double d = 4.5d;
    public static final double e = 7.0d;
    public static final double f = 0.04d;
    public static final double g = 0.4d;

    private hz2() {
    }

    public static double darker(double d2, double d3) {
        if (d2 >= 0.0d && d2 <= 100.0d) {
            double dYFromLstar = cb2.yFromLstar(d2);
            double d4 = ((dYFromLstar + 5.0d) / d3) - 5.0d;
            if (d4 >= 0.0d && d4 <= 100.0d) {
                double dRatioOfYs = ratioOfYs(dYFromLstar, d4);
                double dAbs = Math.abs(dRatioOfYs - d3);
                if (dRatioOfYs < d3 && dAbs > 0.04d) {
                    return -1.0d;
                }
                double dLstarFromY = cb2.lstarFromY(d4) - 0.4d;
                if (dLstarFromY >= 0.0d && dLstarFromY <= 100.0d) {
                    return dLstarFromY;
                }
            }
        }
        return -1.0d;
    }

    public static double darkerUnsafe(double d2, double d3) {
        return Math.max(0.0d, darker(d2, d3));
    }

    public static double lighter(double d2, double d3) {
        if (d2 >= 0.0d && d2 <= 100.0d) {
            double dYFromLstar = cb2.yFromLstar(d2);
            double d4 = ((dYFromLstar + 5.0d) * d3) - 5.0d;
            if (d4 >= 0.0d && d4 <= 100.0d) {
                double dRatioOfYs = ratioOfYs(d4, dYFromLstar);
                double dAbs = Math.abs(dRatioOfYs - d3);
                if (dRatioOfYs < d3 && dAbs > 0.04d) {
                    return -1.0d;
                }
                double dLstarFromY = cb2.lstarFromY(d4) + 0.4d;
                if (dLstarFromY >= 0.0d && dLstarFromY <= 100.0d) {
                    return dLstarFromY;
                }
            }
        }
        return -1.0d;
    }

    public static double lighterUnsafe(double d2, double d3) {
        double dLighter = lighter(d2, d3);
        if (dLighter < 0.0d) {
            return 100.0d;
        }
        return dLighter;
    }

    public static double ratioOfTones(double d2, double d3) {
        return ratioOfYs(cb2.yFromLstar(d2), cb2.yFromLstar(d3));
    }

    public static double ratioOfYs(double d2, double d3) {
        double dMax = Math.max(d2, d3);
        if (dMax != d3) {
            d2 = d3;
        }
        return (dMax + 5.0d) / (d2 + 5.0d);
    }
}
