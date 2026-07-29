package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@db8
public final class wjc {

    @dza
    public static final a b = new a(null);
    public static final int c = m5114constructorimpl(0);
    public static final int d = m5114constructorimpl(1);
    public static final int e = m5114constructorimpl(2);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getLines-r_lszbg, reason: not valid java name */
        public final int m5120getLinesr_lszbg() {
            return wjc.d;
        }

        /* JADX INFO: renamed from: getPoints-r_lszbg, reason: not valid java name */
        public final int m5121getPointsr_lszbg() {
            return wjc.c;
        }

        /* JADX INFO: renamed from: getPolygon-r_lszbg, reason: not valid java name */
        public final int m5122getPolygonr_lszbg() {
            return wjc.e;
        }

        private a() {
        }
    }

    private /* synthetic */ wjc(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ wjc m5113boximpl(int i) {
        return new wjc(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m5114constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5115equalsimpl(int i, Object obj) {
        return (obj instanceof wjc) && i == ((wjc) obj).m5119unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5116equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5117hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5118toStringimpl(int i) {
        if (m5116equalsimpl0(i, c)) {
            return "Points";
        }
        if (m5116equalsimpl0(i, d)) {
            return "Lines";
        }
        return m5116equalsimpl0(i, e) ? "Polygon" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m5115equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m5117hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m5118toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m5119unboximpl() {
        return this.a;
    }
}
