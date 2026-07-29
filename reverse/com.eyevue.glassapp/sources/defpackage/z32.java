package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public enum z32 implements cx7.d {
    OK(0),
    CANCELLED(1),
    UNKNOWN(2),
    INVALID_ARGUMENT(3),
    DEADLINE_EXCEEDED(4),
    NOT_FOUND(5),
    ALREADY_EXISTS(6),
    PERMISSION_DENIED(7),
    UNAUTHENTICATED(16),
    RESOURCE_EXHAUSTED(8),
    FAILED_PRECONDITION(9),
    ABORTED(10),
    OUT_OF_RANGE(11),
    UNIMPLEMENTED(12),
    INTERNAL(13),
    UNAVAILABLE(14),
    DATA_LOSS(15),
    UNRECOGNIZED(-1);

    public static final int i1 = 0;
    public static final int j1 = 1;
    public static final int k1 = 2;
    public static final int l1 = 3;
    public static final int m1 = 4;
    public static final int n1 = 5;
    public static final int o1 = 6;
    public static final int p1 = 7;
    public static final int q1 = 16;
    public static final int r1 = 8;
    public static final int s1 = 9;
    public static final int t1 = 10;
    public static final int u1 = 11;
    public static final int v1 = 12;
    public static final int w1 = 13;
    public static final int x1 = 14;
    public static final int y1 = 15;
    public static final cx7.e<z32> z1 = new cx7.e<z32>() { // from class: z32.a
        @Override // cx7.e
        public z32 findValueByNumber(int i) {
            return z32.forNumber(i);
        }
    };
    public final int a;

    public static final class b implements cx7.f {
        public static final cx7.f a = new b();

        private b() {
        }

        @Override // cx7.f
        public boolean isInRange(int i) {
            return z32.forNumber(i) != null;
        }
    }

    z32(int i) {
        this.a = i;
    }

    public static z32 forNumber(int i) {
        switch (i) {
            case 0:
                return OK;
            case 1:
                return CANCELLED;
            case 2:
                return UNKNOWN;
            case 3:
                return INVALID_ARGUMENT;
            case 4:
                return DEADLINE_EXCEEDED;
            case 5:
                return NOT_FOUND;
            case 6:
                return ALREADY_EXISTS;
            case 7:
                return PERMISSION_DENIED;
            case 8:
                return RESOURCE_EXHAUSTED;
            case 9:
                return FAILED_PRECONDITION;
            case 10:
                return ABORTED;
            case 11:
                return OUT_OF_RANGE;
            case 12:
                return UNIMPLEMENTED;
            case 13:
                return INTERNAL;
            case 14:
                return UNAVAILABLE;
            case 15:
                return DATA_LOSS;
            case 16:
                return UNAUTHENTICATED;
            default:
                return null;
        }
    }

    public static cx7.e<z32> internalGetValueMap() {
        return z1;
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
    public static z32 valueOf(int i) {
        return forNumber(i);
    }
}
