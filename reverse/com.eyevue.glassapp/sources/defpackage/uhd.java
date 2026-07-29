package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@db8
public final class uhd {

    @dza
    public static final a b = new a(null);
    public static final int c = m4660constructorimpl(0);
    public static final int d = m4660constructorimpl(1);
    public static final int e = m4660constructorimpl(2);
    public static final int f = m4660constructorimpl(3);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getAbsolute-uksYyKA, reason: not valid java name */
        public final int m4666getAbsoluteuksYyKA() {
            return uhd.f;
        }

        /* JADX INFO: renamed from: getPerceptual-uksYyKA, reason: not valid java name */
        public final int m4667getPerceptualuksYyKA() {
            return uhd.c;
        }

        /* JADX INFO: renamed from: getRelative-uksYyKA, reason: not valid java name */
        public final int m4668getRelativeuksYyKA() {
            return uhd.d;
        }

        /* JADX INFO: renamed from: getSaturation-uksYyKA, reason: not valid java name */
        public final int m4669getSaturationuksYyKA() {
            return uhd.e;
        }

        private a() {
        }
    }

    private /* synthetic */ uhd(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ uhd m4659boximpl(int i) {
        return new uhd(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m4660constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4661equalsimpl(int i, Object obj) {
        return (obj instanceof uhd) && i == ((uhd) obj).m4665unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4662equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4663hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4664toStringimpl(int i) {
        if (m4662equalsimpl0(i, c)) {
            return "Perceptual";
        }
        if (m4662equalsimpl0(i, d)) {
            return "Relative";
        }
        if (m4662equalsimpl0(i, e)) {
            return b15.l1;
        }
        return m4662equalsimpl0(i, f) ? "Absolute" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m4661equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m4663hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m4664toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m4665unboximpl() {
        return this.a;
    }
}
