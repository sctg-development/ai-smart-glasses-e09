package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class hr7 {

    @dza
    public static final a b = new a(null);
    public static final int c = m2222constructorimpl(1);
    public static final int d = m2222constructorimpl(2);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getKeyboard-aOaMEAU, reason: not valid java name */
        public final int m2228getKeyboardaOaMEAU() {
            return hr7.d;
        }

        /* JADX INFO: renamed from: getTouch-aOaMEAU, reason: not valid java name */
        public final int m2229getTouchaOaMEAU() {
            return hr7.c;
        }

        private a() {
        }
    }

    private /* synthetic */ hr7(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ hr7 m2221boximpl(int i) {
        return new hr7(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2222constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2223equalsimpl(int i, Object obj) {
        return (obj instanceof hr7) && i == ((hr7) obj).m2227unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2224equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2225hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2226toStringimpl(int i) {
        if (m2224equalsimpl0(i, c)) {
            return "Touch";
        }
        return m2224equalsimpl0(i, d) ? "Keyboard" : "Error";
    }

    public boolean equals(Object obj) {
        return m2223equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m2225hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m2226toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2227unboximpl() {
        return this.a;
    }
}
