package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@db8
public final class yj5 {

    @dza
    public static final a b = new a(null);
    public static final int c = m5450constructorimpl(0);
    public static final int d = m5450constructorimpl(1);
    public static final int e = m5450constructorimpl(2);
    public static final int f = m5450constructorimpl(3);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getHigh-f-v9h1I, reason: not valid java name */
        public final int m5456getHighfv9h1I() {
            return yj5.f;
        }

        /* JADX INFO: renamed from: getLow-f-v9h1I, reason: not valid java name */
        public final int m5457getLowfv9h1I() {
            return yj5.d;
        }

        /* JADX INFO: renamed from: getMedium-f-v9h1I, reason: not valid java name */
        public final int m5458getMediumfv9h1I() {
            return yj5.e;
        }

        /* JADX INFO: renamed from: getNone-f-v9h1I, reason: not valid java name */
        public final int m5459getNonefv9h1I() {
            return yj5.c;
        }

        private a() {
        }
    }

    private /* synthetic */ yj5(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ yj5 m5449boximpl(int i) {
        return new yj5(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m5450constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5451equalsimpl(int i, Object obj) {
        return (obj instanceof yj5) && i == ((yj5) obj).m5455unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5452equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5453hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5454toStringimpl(int i) {
        if (m5452equalsimpl0(i, c)) {
            return "None";
        }
        if (m5452equalsimpl0(i, d)) {
            return "Low";
        }
        if (m5452equalsimpl0(i, e)) {
            return "Medium";
        }
        return m5452equalsimpl0(i, f) ? "High" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m5451equalsimpl(this.a, obj);
    }

    public final int getValue() {
        return this.a;
    }

    public int hashCode() {
        return m5453hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m5454toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m5455unboximpl() {
        return this.a;
    }
}
