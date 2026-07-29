package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public enum stf implements cx7.d {
    SYNTAX_PROTO2(0),
    SYNTAX_PROTO3(1),
    SYNTAX_EDITIONS(2),
    UNRECOGNIZED(-1);

    public static final int C = 2;
    public static final cx7.e<stf> F = new cx7.e<stf>() { // from class: stf.a
        @Override // cx7.e
        public stf findValueByNumber(int number) {
            return stf.forNumber(number);
        }
    };
    public static final int f = 0;
    public static final int m = 1;
    public final int a;

    public static final class b implements cx7.f {
        public static final cx7.f a = new b();

        private b() {
        }

        @Override // cx7.f
        public boolean isInRange(int number) {
            return stf.forNumber(number) != null;
        }
    }

    stf(int value) {
        this.a = value;
    }

    public static stf forNumber(int value) {
        if (value == 0) {
            return SYNTAX_PROTO2;
        }
        if (value == 1) {
            return SYNTAX_PROTO3;
        }
        if (value != 2) {
            return null;
        }
        return SYNTAX_EDITIONS;
    }

    public static cx7.e<stf> internalGetValueMap() {
        return F;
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
    public static stf valueOf(int value) {
        return forNumber(value);
    }
}
