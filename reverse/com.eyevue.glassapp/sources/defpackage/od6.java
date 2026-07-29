package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class od6 {

    @dza
    public static final a b = new a(null);
    public static final int c = m3571constructorimpl(0);
    public static final int d = m3571constructorimpl(1);
    public static final int e = m3571constructorimpl(2);
    public static final int f = m3571constructorimpl(3);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getAll-GVVA2EU, reason: not valid java name */
        public final int m3579getAllGVVA2EU() {
            return od6.d;
        }

        /* JADX INFO: renamed from: getNone-GVVA2EU, reason: not valid java name */
        public final int m3580getNoneGVVA2EU() {
            return od6.c;
        }

        /* JADX INFO: renamed from: getStyle-GVVA2EU, reason: not valid java name */
        public final int m3581getStyleGVVA2EU() {
            return od6.f;
        }

        /* JADX INFO: renamed from: getWeight-GVVA2EU, reason: not valid java name */
        public final int m3582getWeightGVVA2EU() {
            return od6.e;
        }

        private a() {
        }
    }

    private /* synthetic */ od6(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ od6 m3570boximpl(int i) {
        return new od6(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m3571constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3572equalsimpl(int i, Object obj) {
        return (obj instanceof od6) && i == ((od6) obj).m3578unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3573equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3574hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* JADX INFO: renamed from: isStyleOn-impl$ui_text_release, reason: not valid java name */
    public static final boolean m3575isStyleOnimpl$ui_text_release(int i) {
        return m3573equalsimpl0(i, d) || m3573equalsimpl0(i, f);
    }

    /* JADX INFO: renamed from: isWeightOn-impl$ui_text_release, reason: not valid java name */
    public static final boolean m3576isWeightOnimpl$ui_text_release(int i) {
        return m3573equalsimpl0(i, d) || m3573equalsimpl0(i, e);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3577toStringimpl(int i) {
        if (m3573equalsimpl0(i, c)) {
            return "None";
        }
        if (m3573equalsimpl0(i, d)) {
            return "All";
        }
        if (m3573equalsimpl0(i, e)) {
            return "Weight";
        }
        return m3573equalsimpl0(i, f) ? "Style" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m3572equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m3574hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m3577toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3578unboximpl() {
        return this.a;
    }
}
