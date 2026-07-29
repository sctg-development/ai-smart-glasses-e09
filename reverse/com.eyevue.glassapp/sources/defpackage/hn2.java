package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@db8
public final class hn2 {

    @dza
    public static final a b = new a(null);
    public static final int c = m2208constructorimpl(0);
    public static final int d = m2208constructorimpl(1);
    public static final int e = m2208constructorimpl(2);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getAuto-ke2Ky5w, reason: not valid java name */
        public final int m2214getAutoke2Ky5w() {
            return hn2.c;
        }

        /* JADX INFO: renamed from: getModulateAlpha-ke2Ky5w, reason: not valid java name */
        public final int m2215getModulateAlphake2Ky5w() {
            return hn2.e;
        }

        /* JADX INFO: renamed from: getOffscreen-ke2Ky5w, reason: not valid java name */
        public final int m2216getOffscreenke2Ky5w() {
            return hn2.d;
        }

        private a() {
        }
    }

    private /* synthetic */ hn2(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ hn2 m2207boximpl(int i) {
        return new hn2(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2208constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2209equalsimpl(int i, Object obj) {
        return (obj instanceof hn2) && i == ((hn2) obj).m2213unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2210equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2211hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2212toStringimpl(int i) {
        return "CompositingStrategy(value=" + i + ')';
    }

    public boolean equals(Object obj) {
        return m2209equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m2211hashCodeimpl(this.a);
    }

    public String toString() {
        return m2212toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2213unboximpl() {
        return this.a;
    }
}
