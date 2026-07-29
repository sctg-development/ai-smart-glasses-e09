package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class gc7 {

    @dza
    public static final a b = new a(null);
    public static final int c = m1930constructorimpl(1);
    public static final int d = m1930constructorimpl(2);
    public static final int e = m1930constructorimpl(Integer.MIN_VALUE);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getAuto-vmbZdU8, reason: not valid java name */
        public final int m1936getAutovmbZdU8() {
            return gc7.d;
        }

        /* JADX INFO: renamed from: getNone-vmbZdU8, reason: not valid java name */
        public final int m1937getNonevmbZdU8() {
            return gc7.c;
        }

        /* JADX INFO: renamed from: getUnspecified-vmbZdU8, reason: not valid java name */
        public final int m1938getUnspecifiedvmbZdU8() {
            return gc7.e;
        }

        private a() {
        }
    }

    private /* synthetic */ gc7(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ gc7 m1929boximpl(int i) {
        return new gc7(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m1930constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1931equalsimpl(int i, Object obj) {
        return (obj instanceof gc7) && i == ((gc7) obj).m1935unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1932equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1933hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1934toStringimpl(int i) {
        if (m1932equalsimpl0(i, c)) {
            return "Hyphens.None";
        }
        if (m1932equalsimpl0(i, d)) {
            return "Hyphens.Auto";
        }
        return m1932equalsimpl0(i, e) ? "Hyphens.Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m1931equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m1933hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m1934toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1935unboximpl() {
        return this.a;
    }
}
