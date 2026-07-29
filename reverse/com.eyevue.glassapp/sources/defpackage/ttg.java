package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class ttg {
    public static ttg d = null;
    public static final int e = 0;
    public static final int f = 1;
    public static final float g = 0.017453292f;
    public static final float h = 9.0E-4f;
    public static final float i = -0.10471976f;
    public static final float j = 0.0334196f;
    public static final float k = 3.49066E-4f;
    public static final float l = 5.236E-6f;
    public static final float m = 0.4092797f;
    public static final long n = 946728000000L;
    public long a;
    public long b;
    public int c;

    public static ttg a() {
        if (d == null) {
            d = new ttg();
        }
        return d;
    }

    public void calculateTwilight(long j2, double d2, double d3) {
        float f2 = (j2 - n) / 8.64E7f;
        float f3 = (0.01720197f * f2) + 6.24006f;
        double d4 = f3;
        double dSin = (Math.sin(d4) * 0.03341960161924362d) + d4 + (Math.sin(2.0f * f3) * 3.4906598739326E-4d) + (Math.sin(f3 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double d5 = (-d3) / 360.0d;
        double dRound = ((double) (Math.round(((double) (f2 - 9.0E-4f)) - d5) + 9.0E-4f)) + d5 + (Math.sin(d4) * 0.0053d) + (Math.sin(2.0d * dSin) * (-0.0069d));
        double dAsin = Math.asin(Math.sin(dSin) * Math.sin(0.4092797040939331d));
        double d6 = 0.01745329238474369d * d2;
        double dSin2 = (Math.sin(-0.10471975803375244d) - (Math.sin(d6) * Math.sin(dAsin))) / (Math.cos(d6) * Math.cos(dAsin));
        if (dSin2 >= 1.0d) {
            this.c = 1;
            this.a = -1L;
            this.b = -1L;
        } else {
            if (dSin2 <= -1.0d) {
                this.c = 0;
                this.a = -1L;
                this.b = -1L;
                return;
            }
            double dAcos = (float) (Math.acos(dSin2) / 6.283185307179586d);
            this.a = Math.round((dRound + dAcos) * 8.64E7d) + n;
            long jRound = Math.round((dRound - dAcos) * 8.64E7d) + n;
            this.b = jRound;
            if (jRound >= j2 || this.a <= j2) {
                this.c = 1;
            } else {
                this.c = 0;
            }
        }
    }
}
