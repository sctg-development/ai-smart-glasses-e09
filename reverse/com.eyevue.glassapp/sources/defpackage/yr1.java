package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public enum yr1 implements cx7.d {
    CHANGE_TYPE_UNSPECIFIED(0),
    ADDED(1),
    REMOVED(2),
    MODIFIED(3),
    UNRECOGNIZED(-1);

    public static final int C = 1;
    public static final int F = 2;
    public static final int H = 3;
    public static final cx7.e<yr1> L = new cx7.e<yr1>() { // from class: yr1.a
        @Override // cx7.e
        public yr1 findValueByNumber(int i) {
            return yr1.forNumber(i);
        }
    };
    public static final int m = 0;
    public final int a;

    public static final class b implements cx7.f {
        public static final cx7.f a = new b();

        private b() {
        }

        @Override // cx7.f
        public boolean isInRange(int i) {
            return yr1.forNumber(i) != null;
        }
    }

    yr1(int i) {
        this.a = i;
    }

    public static yr1 forNumber(int i) {
        if (i == 0) {
            return CHANGE_TYPE_UNSPECIFIED;
        }
        if (i == 1) {
            return ADDED;
        }
        if (i == 2) {
            return REMOVED;
        }
        if (i != 3) {
            return null;
        }
        return MODIFIED;
    }

    public static cx7.e<yr1> internalGetValueMap() {
        return L;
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
    public static yr1 valueOf(int i) {
        return forNumber(i);
    }
}
