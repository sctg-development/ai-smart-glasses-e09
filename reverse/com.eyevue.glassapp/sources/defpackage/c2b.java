package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class c2b {
    public static final double a = -9.223372036854776E18d;
    public static final double b = 9.223372036854776E18d;
    public static final long c = 9007199254740992L;
    public static final long d = -9007199254740992L;

    private c2b() {
    }

    public static int firestoreCompareDoubleWithLong(double d2, long j) {
        if (Double.isNaN(d2) || d2 < -9.223372036854776E18d) {
            return -1;
        }
        if (d2 >= 9.223372036854776E18d) {
            return 1;
        }
        int iCompare = Long.compare((long) d2, j);
        return iCompare != 0 ? iCompare : firestoreCompareDoubles(d2, j);
    }

    public static int firestoreCompareDoubles(double d2, double d3) {
        if (d2 < d3) {
            return -1;
        }
        if (d2 > d3) {
            return 1;
        }
        if (d2 == d3) {
            return 0;
        }
        if (Double.isNaN(d3)) {
            return !Double.isNaN(d2) ? 1 : 0;
        }
        return -1;
    }
}
