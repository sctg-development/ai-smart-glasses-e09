package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public enum rtf implements bx7.c {
    SYNTAX_PROTO2(0),
    SYNTAX_PROTO3(1),
    SYNTAX_EDITIONS(2),
    UNRECOGNIZED(-1);

    public static final int C = 2;
    public static final bx7.d<rtf> F = new bx7.d<rtf>() { // from class: rtf.a
        @Override // bx7.d
        public rtf findValueByNumber(int number) {
            return rtf.forNumber(number);
        }
    };
    public static final int f = 0;
    public static final int m = 1;
    public final int a;

    public static final class b implements bx7.e {
        public static final bx7.e a = new b();

        private b() {
        }

        @Override // bx7.e
        public boolean isInRange(int number) {
            return rtf.forNumber(number) != null;
        }
    }

    rtf(int value) {
        this.a = value;
    }

    public static rtf forNumber(int value) {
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

    public static bx7.d<rtf> internalGetValueMap() {
        return F;
    }

    public static bx7.e internalGetVerifier() {
        return b.a;
    }

    @Override // bx7.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static rtf valueOf(int value) {
        return forNumber(value);
    }
}
