package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public enum f1b implements cx7.d {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);

    public static final int d = 0;
    public static final cx7.e<f1b> e = new cx7.e<f1b>() { // from class: f1b.a
        @Override // cx7.e
        public f1b findValueByNumber(int number) {
            return f1b.forNumber(number);
        }
    };
    public final int a;

    public static final class b implements cx7.f {
        public static final cx7.f a = new b();

        private b() {
        }

        @Override // cx7.f
        public boolean isInRange(int number) {
            return f1b.forNumber(number) != null;
        }
    }

    f1b(int value) {
        this.a = value;
    }

    public static f1b forNumber(int value) {
        if (value != 0) {
            return null;
        }
        return NULL_VALUE;
    }

    public static cx7.e<f1b> internalGetValueMap() {
        return e;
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
    public static f1b valueOf(int value) {
        return forNumber(value);
    }
}
