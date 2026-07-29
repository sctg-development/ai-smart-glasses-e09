package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@db8
public final class c2c {

    @dza
    public static final a b = new a(null);
    public static final int c = m974constructorimpl(0);
    public static final int d = m974constructorimpl(1);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getEvenOdd-Rg-k1Os, reason: not valid java name */
        public final int m980getEvenOddRgk1Os() {
            return c2c.d;
        }

        /* JADX INFO: renamed from: getNonZero-Rg-k1Os, reason: not valid java name */
        public final int m981getNonZeroRgk1Os() {
            return c2c.c;
        }

        private a() {
        }
    }

    private /* synthetic */ c2c(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ c2c m973boximpl(int i) {
        return new c2c(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m974constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m975equalsimpl(int i, Object obj) {
        return (obj instanceof c2c) && i == ((c2c) obj).m979unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m976equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m977hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m978toStringimpl(int i) {
        if (m976equalsimpl0(i, c)) {
            return "NonZero";
        }
        return m976equalsimpl0(i, d) ? "EvenOdd" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m975equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m977hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m978toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m979unboximpl() {
        return this.a;
    }
}
