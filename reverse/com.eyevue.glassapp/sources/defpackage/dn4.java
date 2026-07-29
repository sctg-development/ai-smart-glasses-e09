package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class dn4 {
    public static final String c = "cubic(0.4, 0.0, 0.2, 1)";
    public static final String d = "cubic(0.4, 0.05, 0.8, 0.7)";
    public static final String e = "cubic(0.0, 0.0, 0.2, 0.95)";
    public static final String f = "cubic(1, 1, 0, 0)";
    public static final String g = "cubic(0.36, 0, 0.66, -0.56)";
    public static final String h = "cubic(0.34, 1.56, 0.64, 1)";
    public static final String m = "anticipate";
    public static final String n = "overshoot";
    public String a = "identity";
    public static dn4 b = new dn4();
    public static final String k = "standard";
    public static final String j = "accelerate";
    public static final String i = "decelerate";
    public static final String l = "linear";
    public static String[] o = {k, j, i, l};

    public static dn4 getInterpolator(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new a(str);
        }
        if (str.startsWith("spline")) {
            return new phf(str);
        }
        if (str.startsWith("Schlick")) {
            return new z7e(str);
        }
        switch (str) {
            case "accelerate":
                return new a(d);
            case "decelerate":
                return new a(e);
            case "anticipate":
                return new a(g);
            case "linear":
                return new a(f);
            case "overshoot":
                return new a(h);
            case "standard":
                return new a(c);
            default:
                System.err.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(o));
                return b;
        }
    }

    public double get(double d2) {
        return d2;
    }

    public double getDiff(double d2) {
        return 1.0d;
    }

    public String toString() {
        return this.a;
    }

    public static class a extends dn4 {
        public static double t = 0.01d;
        public static double u = 1.0E-4d;
        public double p;
        public double q;
        public double r;
        public double s;

        public a(String str) {
            this.a = str;
            int iIndexOf = str.indexOf(40);
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            this.p = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
            int i = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(44, i);
            this.q = Double.parseDouble(str.substring(i, iIndexOf3).trim());
            int i2 = iIndexOf3 + 1;
            int iIndexOf4 = str.indexOf(44, i2);
            this.r = Double.parseDouble(str.substring(i2, iIndexOf4).trim());
            int i3 = iIndexOf4 + 1;
            this.s = Double.parseDouble(str.substring(i3, str.indexOf(41, i3)).trim());
        }

        private double getDiffX(double d) {
            double d2 = 1.0d - d;
            double d3 = this.p;
            double d4 = this.r;
            return (d2 * 3.0d * d2 * d3) + (d2 * 6.0d * d * (d4 - d3)) + (3.0d * d * d * (1.0d - d4));
        }

        private double getDiffY(double d) {
            double d2 = 1.0d - d;
            double d3 = this.q;
            double d4 = this.s;
            return (d2 * 3.0d * d2 * d3) + (d2 * 6.0d * d * (d4 - d3)) + (3.0d * d * d * (1.0d - d4));
        }

        private double getX(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            return (this.p * d2 * d3 * d) + (this.r * d3 * d * d) + (d * d * d);
        }

        private double getY(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            return (this.q * d2 * d3 * d) + (this.s * d3 * d * d) + (d * d * d);
        }

        public void a(double d, double d2, double d3, double d4) {
            this.p = d;
            this.q = d2;
            this.r = d3;
            this.s = d4;
        }

        @Override // defpackage.dn4
        public double get(double d) {
            if (d <= 0.0d) {
                return 0.0d;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double d2 = 0.5d;
            double d3 = 0.5d;
            while (d2 > t) {
                d2 *= 0.5d;
                d3 = getX(d3) < d ? d3 + d2 : d3 - d2;
            }
            double d4 = d3 - d2;
            double x = getX(d4);
            double d5 = d3 + d2;
            double x2 = getX(d5);
            double y = getY(d4);
            return (((getY(d5) - y) * (d - x)) / (x2 - x)) + y;
        }

        @Override // defpackage.dn4
        public double getDiff(double d) {
            double d2 = 0.5d;
            double d3 = 0.5d;
            while (d2 > u) {
                d2 *= 0.5d;
                d3 = getX(d3) < d ? d3 + d2 : d3 - d2;
            }
            double d4 = d3 - d2;
            double d5 = d3 + d2;
            return (getY(d5) - getY(d4)) / (getX(d5) - getX(d4));
        }

        public a(double d, double d2, double d3, double d4) {
            a(d, d2, d3, d4);
        }
    }
}
