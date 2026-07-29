package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@db8
public final class gdh {

    @dza
    public static final a b = new a(null);
    public static final int c = m1947constructorimpl(0);
    public static final int d = m1947constructorimpl(1);
    public static final int e = m1947constructorimpl(2);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getTriangleFan-c2xauaI, reason: not valid java name */
        public final int m1953getTriangleFanc2xauaI() {
            return gdh.e;
        }

        /* JADX INFO: renamed from: getTriangleStrip-c2xauaI, reason: not valid java name */
        public final int m1954getTriangleStripc2xauaI() {
            return gdh.d;
        }

        /* JADX INFO: renamed from: getTriangles-c2xauaI, reason: not valid java name */
        public final int m1955getTrianglesc2xauaI() {
            return gdh.c;
        }

        private a() {
        }
    }

    private /* synthetic */ gdh(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ gdh m1946boximpl(int i) {
        return new gdh(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m1947constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1948equalsimpl(int i, Object obj) {
        return (obj instanceof gdh) && i == ((gdh) obj).m1952unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1949equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1950hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1951toStringimpl(int i) {
        if (m1949equalsimpl0(i, c)) {
            return "Triangles";
        }
        if (m1949equalsimpl0(i, d)) {
            return "TriangleStrip";
        }
        return m1949equalsimpl0(i, e) ? "TriangleFan" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m1948equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m1950hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m1951toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1952unboximpl() {
        return this.a;
    }
}
