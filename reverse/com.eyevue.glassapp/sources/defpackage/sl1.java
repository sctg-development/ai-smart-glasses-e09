package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public enum sl1 implements cx7.d {
    CALENDAR_PERIOD_UNSPECIFIED(0),
    DAY(1),
    WEEK(2),
    FORTNIGHT(3),
    MONTH(4),
    QUARTER(5),
    HALF(6),
    YEAR(7),
    UNRECOGNIZED(-1);

    public static final int L = 0;
    public static final int M = 1;
    public static final int N = 2;
    public static final int Q = 3;
    public static final int X = 4;
    public static final int Y = 5;
    public static final int Z = 6;
    public static final int g1 = 7;
    public static final cx7.e<sl1> h1 = new cx7.e<sl1>() { // from class: sl1.a
        @Override // cx7.e
        public sl1 findValueByNumber(int i) {
            return sl1.forNumber(i);
        }
    };
    public final int a;

    public static final class b implements cx7.f {
        public static final cx7.f a = new b();

        private b() {
        }

        @Override // cx7.f
        public boolean isInRange(int i) {
            return sl1.forNumber(i) != null;
        }
    }

    sl1(int i) {
        this.a = i;
    }

    public static sl1 forNumber(int i) {
        switch (i) {
            case 0:
                return CALENDAR_PERIOD_UNSPECIFIED;
            case 1:
                return DAY;
            case 2:
                return WEEK;
            case 3:
                return FORTNIGHT;
            case 4:
                return MONTH;
            case 5:
                return QUARTER;
            case 6:
                return HALF;
            case 7:
                return YEAR;
            default:
                return null;
        }
    }

    public static cx7.e<sl1> internalGetValueMap() {
        return h1;
    }

    public static cx7.f internalGetVerifier() {
        return b.a;
    }

    @Override // cx7.d
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static sl1 valueOf(int i) {
        return forNumber(i);
    }
}
