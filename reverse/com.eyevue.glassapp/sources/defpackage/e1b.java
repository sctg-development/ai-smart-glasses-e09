package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public enum e1b implements bx7.c {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);

    public static final int d = 0;
    public static final bx7.d<e1b> e = new bx7.d<e1b>() { // from class: e1b.a
        @Override // bx7.d
        public e1b findValueByNumber(int number) {
            return e1b.forNumber(number);
        }
    };
    public final int a;

    public static final class b implements bx7.e {
        public static final bx7.e a = new b();

        private b() {
        }

        @Override // bx7.e
        public boolean isInRange(int number) {
            return e1b.forNumber(number) != null;
        }
    }

    e1b(int value) {
        this.a = value;
    }

    public static e1b forNumber(int value) {
        if (value != 0) {
            return null;
        }
        return NULL_VALUE;
    }

    public static bx7.d<e1b> internalGetValueMap() {
        return e;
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
    public static e1b valueOf(int value) {
        return forNumber(value);
    }
}
