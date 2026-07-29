package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class u1g {

    @dza
    public static final a b = new a(null);
    public static final int c = m4564constructorimpl(1);
    public static final int d = m4564constructorimpl(2);
    public static final int e = m4564constructorimpl(3);
    public static final int f = m4564constructorimpl(4);
    public static final int g = m4564constructorimpl(5);
    public static final int h = m4564constructorimpl(Integer.MIN_VALUE);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getContent-s_7X-co, reason: not valid java name */
        public final int m4570getContents_7Xco() {
            return u1g.e;
        }

        /* JADX INFO: renamed from: getContentOrLtr-s_7X-co, reason: not valid java name */
        public final int m4571getContentOrLtrs_7Xco() {
            return u1g.f;
        }

        /* JADX INFO: renamed from: getContentOrRtl-s_7X-co, reason: not valid java name */
        public final int m4572getContentOrRtls_7Xco() {
            return u1g.g;
        }

        /* JADX INFO: renamed from: getLtr-s_7X-co, reason: not valid java name */
        public final int m4573getLtrs_7Xco() {
            return u1g.c;
        }

        /* JADX INFO: renamed from: getRtl-s_7X-co, reason: not valid java name */
        public final int m4574getRtls_7Xco() {
            return u1g.d;
        }

        /* JADX INFO: renamed from: getUnspecified-s_7X-co, reason: not valid java name */
        public final int m4575getUnspecifieds_7Xco() {
            return u1g.h;
        }

        private a() {
        }
    }

    private /* synthetic */ u1g(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ u1g m4563boximpl(int i) {
        return new u1g(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m4564constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4565equalsimpl(int i, Object obj) {
        return (obj instanceof u1g) && i == ((u1g) obj).m4569unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4566equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4567hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4568toStringimpl(int i) {
        if (m4566equalsimpl0(i, c)) {
            return "Ltr";
        }
        if (m4566equalsimpl0(i, d)) {
            return "Rtl";
        }
        if (m4566equalsimpl0(i, e)) {
            return "Content";
        }
        if (m4566equalsimpl0(i, f)) {
            return "ContentOrLtr";
        }
        if (m4566equalsimpl0(i, g)) {
            return "ContentOrRtl";
        }
        return m4566equalsimpl0(i, h) ? "Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m4565equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m4567hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m4568toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m4569unboximpl() {
        return this.a;
    }
}
