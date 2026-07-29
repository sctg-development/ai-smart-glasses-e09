package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public enum di3 implements cx7.d {
    DAY_OF_WEEK_UNSPECIFIED(0),
    MONDAY(1),
    TUESDAY(2),
    WEDNESDAY(3),
    THURSDAY(4),
    FRIDAY(5),
    SATURDAY(6),
    SUNDAY(7),
    UNRECOGNIZED(-1);

    public static final int L = 0;
    public static final int M = 1;
    public static final int N = 2;
    public static final int Q = 3;
    public static final int X = 4;
    public static final int Y = 5;
    public static final int Z = 6;
    public static final int g1 = 7;
    public static final cx7.e<di3> h1 = new cx7.e<di3>() { // from class: di3.a
        @Override // cx7.e
        public di3 findValueByNumber(int i) {
            return di3.forNumber(i);
        }
    };
    public final int a;

    public static final class b implements cx7.f {
        public static final cx7.f a = new b();

        private b() {
        }

        @Override // cx7.f
        public boolean isInRange(int i) {
            return di3.forNumber(i) != null;
        }
    }

    di3(int i) {
        this.a = i;
    }

    public static di3 forNumber(int i) {
        switch (i) {
            case 0:
                return DAY_OF_WEEK_UNSPECIFIED;
            case 1:
                return MONDAY;
            case 2:
                return TUESDAY;
            case 3:
                return WEDNESDAY;
            case 4:
                return THURSDAY;
            case 5:
                return FRIDAY;
            case 6:
                return SATURDAY;
            case 7:
                return SUNDAY;
            default:
                return null;
        }
    }

    public static cx7.e<di3> internalGetValueMap() {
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
    public static di3 valueOf(int i) {
        return forNumber(i);
    }
}
