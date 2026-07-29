package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public enum ag5 implements cx7.d {
    FIELD_BEHAVIOR_UNSPECIFIED(0),
    OPTIONAL(1),
    REQUIRED(2),
    OUTPUT_ONLY(3),
    INPUT_ONLY(4),
    IMMUTABLE(5),
    UNRECOGNIZED(-1);

    public static final int F = 0;
    public static final int H = 1;
    public static final int L = 2;
    public static final int M = 3;
    public static final int N = 4;
    public static final int Q = 5;
    public static final cx7.e<ag5> X = new cx7.e<ag5>() { // from class: ag5.a
        @Override // cx7.e
        public ag5 findValueByNumber(int i) {
            return ag5.forNumber(i);
        }
    };
    public final int a;

    public static final class b implements cx7.f {
        public static final cx7.f a = new b();

        private b() {
        }

        @Override // cx7.f
        public boolean isInRange(int i) {
            return ag5.forNumber(i) != null;
        }
    }

    ag5(int i) {
        this.a = i;
    }

    public static ag5 forNumber(int i) {
        if (i == 0) {
            return FIELD_BEHAVIOR_UNSPECIFIED;
        }
        if (i == 1) {
            return OPTIONAL;
        }
        if (i == 2) {
            return REQUIRED;
        }
        if (i == 3) {
            return OUTPUT_ONLY;
        }
        if (i == 4) {
            return INPUT_ONLY;
        }
        if (i != 5) {
            return null;
        }
        return IMMUTABLE;
    }

    public static cx7.e<ag5> internalGetValueMap() {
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
    public static ag5 valueOf(int i) {
        return forNumber(i);
    }
}
