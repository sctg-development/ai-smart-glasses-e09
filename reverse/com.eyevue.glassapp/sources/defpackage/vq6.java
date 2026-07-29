package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class vq6 implements Comparable<vq6> {
    public final double a;
    public final double b;

    public vq6(double d, double d2) {
        if (Double.isNaN(d) || d < -90.0d || d > 90.0d) {
            throw new IllegalArgumentException("Latitude must be in the range of [-90, 90]");
        }
        if (Double.isNaN(d2) || d2 < -180.0d || d2 > 180.0d) {
            throw new IllegalArgumentException("Longitude must be in the range of [-180, 180]");
        }
        this.a = d;
        this.b = d2;
    }

    public boolean equals(@l1b Object obj) {
        if (!(obj instanceof vq6)) {
            return false;
        }
        vq6 vq6Var = (vq6) obj;
        return this.a == vq6Var.a && this.b == vq6Var.b;
    }

    public double getLatitude() {
        return this.a;
    }

    public double getLongitude() {
        return this.b;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.a);
        int i = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.b);
        return (i * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    @kya
    public String toString() {
        return "GeoPoint { latitude=" + this.a + ", longitude=" + this.b + " }";
    }

    @Override // java.lang.Comparable
    public int compareTo(@kya vq6 vq6Var) {
        int iCompareDoubles = v8h.compareDoubles(this.a, vq6Var.a);
        return iCompareDoubles == 0 ? v8h.compareDoubles(this.b, vq6Var.b) : iCompareDoubles;
    }
}
