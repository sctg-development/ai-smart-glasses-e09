package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class ekc {

    @dza
    public static final a b = new a(null);
    public static final int c = m1684constructorimpl(0);
    public static final int d = m1684constructorimpl(1);
    public static final int e = m1684constructorimpl(2);
    public static final int f = m1684constructorimpl(3);
    public static final int g = m1684constructorimpl(4);
    public static final int h = m1684constructorimpl(5);
    public static final int i = m1684constructorimpl(6);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getEnter-7fucELk, reason: not valid java name */
        public final int m1690getEnter7fucELk() {
            return ekc.g;
        }

        /* JADX INFO: renamed from: getExit-7fucELk, reason: not valid java name */
        public final int m1691getExit7fucELk() {
            return ekc.h;
        }

        /* JADX INFO: renamed from: getMove-7fucELk, reason: not valid java name */
        public final int m1692getMove7fucELk() {
            return ekc.f;
        }

        /* JADX INFO: renamed from: getPress-7fucELk, reason: not valid java name */
        public final int m1693getPress7fucELk() {
            return ekc.d;
        }

        /* JADX INFO: renamed from: getRelease-7fucELk, reason: not valid java name */
        public final int m1694getRelease7fucELk() {
            return ekc.e;
        }

        /* JADX INFO: renamed from: getScroll-7fucELk, reason: not valid java name */
        public final int m1695getScroll7fucELk() {
            return ekc.i;
        }

        /* JADX INFO: renamed from: getUnknown-7fucELk, reason: not valid java name */
        public final int m1696getUnknown7fucELk() {
            return ekc.c;
        }

        private a() {
        }
    }

    private /* synthetic */ ekc(int i2) {
        this.a = i2;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ekc m1683boximpl(int i2) {
        return new ekc(i2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m1684constructorimpl(int i2) {
        return i2;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1685equalsimpl(int i2, Object obj) {
        return (obj instanceof ekc) && i2 == ((ekc) obj).m1689unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1686equalsimpl0(int i2, int i3) {
        return i2 == i3;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1687hashCodeimpl(int i2) {
        return Integer.hashCode(i2);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1688toStringimpl(int i2) {
        if (m1686equalsimpl0(i2, d)) {
            return "Press";
        }
        if (m1686equalsimpl0(i2, e)) {
            return "Release";
        }
        if (m1686equalsimpl0(i2, f)) {
            return "Move";
        }
        if (m1686equalsimpl0(i2, g)) {
            return "Enter";
        }
        if (m1686equalsimpl0(i2, h)) {
            return "Exit";
        }
        return m1686equalsimpl0(i2, i) ? "Scroll" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m1685equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m1687hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m1688toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1689unboximpl() {
        return this.a;
    }
}
