package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public enum vh8 implements cx7.d {
    LAUNCH_STAGE_UNSPECIFIED(0),
    EARLY_ACCESS(1),
    ALPHA(2),
    BETA(3),
    GA(4),
    DEPRECATED(5),
    UNRECOGNIZED(-1);

    public static final int F = 0;
    public static final int H = 1;
    public static final int L = 2;
    public static final int M = 3;
    public static final int N = 4;
    public static final int Q = 5;
    public static final cx7.e<vh8> X = new cx7.e<vh8>() { // from class: vh8.a
        @Override // cx7.e
        public vh8 findValueByNumber(int i) {
            return vh8.forNumber(i);
        }
    };
    public final int a;

    public static final class b implements cx7.f {
        public static final cx7.f a = new b();

        private b() {
        }

        @Override // cx7.f
        public boolean isInRange(int i) {
            return vh8.forNumber(i) != null;
        }
    }

    vh8(int i) {
        this.a = i;
    }

    public static vh8 forNumber(int i) {
        if (i == 0) {
            return LAUNCH_STAGE_UNSPECIFIED;
        }
        if (i == 1) {
            return EARLY_ACCESS;
        }
        if (i == 2) {
            return ALPHA;
        }
        if (i == 3) {
            return BETA;
        }
        if (i == 4) {
            return GA;
        }
        if (i != 5) {
            return null;
        }
        return DEPRECATED;
    }

    public static cx7.e<vh8> internalGetValueMap() {
        return X;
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
    public static vh8 valueOf(int i) {
        return forNumber(i);
    }
}
