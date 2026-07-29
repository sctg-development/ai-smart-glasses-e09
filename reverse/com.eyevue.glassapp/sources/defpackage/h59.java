package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public enum h59 implements cx7.d {
    DEFAULT(0),
    DEBUG(100),
    INFO(200),
    NOTICE(300),
    WARNING(400),
    ERROR(500),
    CRITICAL(600),
    ALERT(700),
    EMERGENCY(800),
    UNRECOGNIZED(-1);

    public static final int M = 0;
    public static final int N = 100;
    public static final int Q = 200;
    public static final int X = 300;
    public static final int Y = 400;
    public static final int Z = 500;
    public static final int g1 = 600;
    public static final int h1 = 700;
    public static final int i1 = 800;
    public static final cx7.e<h59> j1 = new cx7.e<h59>() { // from class: h59.a
        @Override // cx7.e
        public h59 findValueByNumber(int i) {
            return h59.forNumber(i);
        }
    };
    public final int a;

    public static final class b implements cx7.f {
        public static final cx7.f a = new b();

        private b() {
        }

        @Override // cx7.f
        public boolean isInRange(int i) {
            return h59.forNumber(i) != null;
        }
    }

    h59(int i) {
        this.a = i;
    }

    public static h59 forNumber(int i) {
        if (i == 0) {
            return DEFAULT;
        }
        if (i == 100) {
            return DEBUG;
        }
        if (i == 200) {
            return INFO;
        }
        if (i == 300) {
            return NOTICE;
        }
        if (i == 400) {
            return WARNING;
        }
        if (i == 500) {
            return ERROR;
        }
        if (i == 600) {
            return CRITICAL;
        }
        if (i == 700) {
            return ALERT;
        }
        if (i != 800) {
            return null;
        }
        return EMERGENCY;
    }

    public static cx7.e<h59> internalGetValueMap() {
        return j1;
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
    public static h59 valueOf(int i) {
        return forNumber(i);
    }
}
