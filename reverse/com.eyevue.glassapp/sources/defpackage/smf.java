package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@db8
public final class smf {

    @dza
    public static final a b = new a(null);
    public static final int c = m4399constructorimpl(0);
    public static final int d = m4399constructorimpl(1);
    public static final int e = m4399constructorimpl(2);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getButt-KaPHkGw, reason: not valid java name */
        public final int m4405getButtKaPHkGw() {
            return smf.c;
        }

        /* JADX INFO: renamed from: getRound-KaPHkGw, reason: not valid java name */
        public final int m4406getRoundKaPHkGw() {
            return smf.d;
        }

        /* JADX INFO: renamed from: getSquare-KaPHkGw, reason: not valid java name */
        public final int m4407getSquareKaPHkGw() {
            return smf.e;
        }

        private a() {
        }
    }

    private /* synthetic */ smf(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ smf m4398boximpl(int i) {
        return new smf(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m4399constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4400equalsimpl(int i, Object obj) {
        return (obj instanceof smf) && i == ((smf) obj).m4404unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4401equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4402hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4403toStringimpl(int i) {
        if (m4401equalsimpl0(i, c)) {
            return "Butt";
        }
        if (m4401equalsimpl0(i, d)) {
            return "Round";
        }
        return m4401equalsimpl0(i, e) ? "Square" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m4400equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m4402hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m4403toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m4404unboximpl() {
        return this.a;
    }
}
