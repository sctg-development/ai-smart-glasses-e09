package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@db8
public final class umf {

    @dza
    public static final a b = new a(null);
    public static final int c = m4672constructorimpl(0);
    public static final int d = m4672constructorimpl(1);
    public static final int e = m4672constructorimpl(2);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getBevel-LxFBmk8, reason: not valid java name */
        public final int m4678getBevelLxFBmk8() {
            return umf.e;
        }

        /* JADX INFO: renamed from: getMiter-LxFBmk8, reason: not valid java name */
        public final int m4679getMiterLxFBmk8() {
            return umf.c;
        }

        /* JADX INFO: renamed from: getRound-LxFBmk8, reason: not valid java name */
        public final int m4680getRoundLxFBmk8() {
            return umf.d;
        }

        private a() {
        }
    }

    private /* synthetic */ umf(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ umf m4671boximpl(int i) {
        return new umf(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m4672constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4673equalsimpl(int i, Object obj) {
        return (obj instanceof umf) && i == ((umf) obj).m4677unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4674equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4675hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4676toStringimpl(int i) {
        if (m4674equalsimpl0(i, c)) {
            return "Miter";
        }
        if (m4674equalsimpl0(i, d)) {
            return "Round";
        }
        return m4674equalsimpl0(i, e) ? "Bevel" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m4673equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m4675hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m4676toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m4677unboximpl() {
        return this.a;
    }
}
