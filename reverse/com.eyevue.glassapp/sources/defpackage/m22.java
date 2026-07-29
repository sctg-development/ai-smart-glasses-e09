package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@db8
public final class m22 {

    @dza
    public static final a b = new a(null);
    public static final int c = m3204constructorimpl(0);
    public static final int d = m3204constructorimpl(1);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getDifference-rtfAjoo, reason: not valid java name */
        public final int m3210getDifferencertfAjoo() {
            return m22.c;
        }

        /* JADX INFO: renamed from: getIntersect-rtfAjoo, reason: not valid java name */
        public final int m3211getIntersectrtfAjoo() {
            return m22.d;
        }

        private a() {
        }
    }

    private /* synthetic */ m22(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ m22 m3203boximpl(int i) {
        return new m22(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m3204constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3205equalsimpl(int i, Object obj) {
        return (obj instanceof m22) && i == ((m22) obj).m3209unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3206equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3207hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3208toStringimpl(int i) {
        if (m3206equalsimpl0(i, c)) {
            return "Difference";
        }
        return m3206equalsimpl0(i, d) ? "Intersect" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m3205equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m3207hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m3208toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3209unboximpl() {
        return this.a;
    }
}
