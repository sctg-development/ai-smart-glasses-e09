package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@db8
public final class vf7 {

    @dza
    public static final a b = new a(null);
    public static final int c = m4848constructorimpl(0);
    public static final int d = m4848constructorimpl(1);
    public static final int e = m4848constructorimpl(2);
    public static final int f = m4848constructorimpl(3);
    public static final int g = m4848constructorimpl(4);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getAlpha8-_sVssgQ, reason: not valid java name */
        public final int m4854getAlpha8_sVssgQ() {
            return vf7.d;
        }

        /* JADX INFO: renamed from: getArgb8888-_sVssgQ, reason: not valid java name */
        public final int m4855getArgb8888_sVssgQ() {
            return vf7.c;
        }

        /* JADX INFO: renamed from: getF16-_sVssgQ, reason: not valid java name */
        public final int m4856getF16_sVssgQ() {
            return vf7.f;
        }

        /* JADX INFO: renamed from: getGpu-_sVssgQ, reason: not valid java name */
        public final int m4857getGpu_sVssgQ() {
            return vf7.g;
        }

        /* JADX INFO: renamed from: getRgb565-_sVssgQ, reason: not valid java name */
        public final int m4858getRgb565_sVssgQ() {
            return vf7.e;
        }

        private a() {
        }
    }

    private /* synthetic */ vf7(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ vf7 m4847boximpl(int i) {
        return new vf7(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m4848constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4849equalsimpl(int i, Object obj) {
        return (obj instanceof vf7) && i == ((vf7) obj).m4853unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4850equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4851hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4852toStringimpl(int i) {
        if (m4850equalsimpl0(i, c)) {
            return "Argb8888";
        }
        if (m4850equalsimpl0(i, d)) {
            return "Alpha8";
        }
        if (m4850equalsimpl0(i, e)) {
            return "Rgb565";
        }
        if (m4850equalsimpl0(i, f)) {
            return "F16";
        }
        return m4850equalsimpl0(i, g) ? "Gpu" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m4849equalsimpl(this.a, obj);
    }

    public final int getValue() {
        return this.a;
    }

    public int hashCode() {
        return m4851hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m4852toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m4853unboximpl() {
        return this.a;
    }
}
