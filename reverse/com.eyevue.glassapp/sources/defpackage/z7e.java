package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class z7e extends dn4 {
    public static final boolean s = false;
    public double p;
    public double q;
    public double r;

    public z7e(String str) {
        this.a = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.p = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i = iIndexOf2 + 1;
        this.q = Double.parseDouble(str.substring(i, str.indexOf(44, i)).trim());
    }

    private double dfunc(double d) {
        double d2 = this.q;
        if (d < d2) {
            double d3 = this.p;
            return ((d3 * d2) * d2) / ((((d2 - d) * d3) + d) * ((d3 * (d2 - d)) + d));
        }
        double d4 = this.p;
        return (((d2 - 1.0d) * d4) * (d2 - 1.0d)) / (((((-d4) * (d2 - d)) - d) + 1.0d) * ((((-d4) * (d2 - d)) - d) + 1.0d));
    }

    private double func(double d) {
        double d2 = this.q;
        return d < d2 ? (d2 * d) / (d + (this.p * (d2 - d))) : ((1.0d - d2) * (d - 1.0d)) / ((1.0d - d) - (this.p * (d2 - d)));
    }

    @Override // defpackage.dn4
    public double get(double d) {
        return func(d);
    }

    @Override // defpackage.dn4
    public double getDiff(double d) {
        return dfunc(d);
    }
}
