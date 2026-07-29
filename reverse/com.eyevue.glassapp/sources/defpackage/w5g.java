package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class w5g {

    @dza
    public static final a b = new a(null);
    public static final int c = m5001constructorimpl(1);
    public static final int d = m5001constructorimpl(2);
    public static final int e = m5001constructorimpl(3);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @edf
        /* JADX INFO: renamed from: getClip-gIe3tQ8$annotations, reason: not valid java name */
        public static /* synthetic */ void m5007getClipgIe3tQ8$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getEllipsis-gIe3tQ8$annotations, reason: not valid java name */
        public static /* synthetic */ void m5008getEllipsisgIe3tQ8$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getVisible-gIe3tQ8$annotations, reason: not valid java name */
        public static /* synthetic */ void m5009getVisiblegIe3tQ8$annotations() {
        }

        /* JADX INFO: renamed from: getClip-gIe3tQ8, reason: not valid java name */
        public final int m5010getClipgIe3tQ8() {
            return w5g.c;
        }

        /* JADX INFO: renamed from: getEllipsis-gIe3tQ8, reason: not valid java name */
        public final int m5011getEllipsisgIe3tQ8() {
            return w5g.d;
        }

        /* JADX INFO: renamed from: getVisible-gIe3tQ8, reason: not valid java name */
        public final int m5012getVisiblegIe3tQ8() {
            return w5g.e;
        }

        private a() {
        }
    }

    private /* synthetic */ w5g(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ w5g m5000boximpl(int i) {
        return new w5g(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m5001constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5002equalsimpl(int i, Object obj) {
        return (obj instanceof w5g) && i == ((w5g) obj).m5006unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5003equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5004hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5005toStringimpl(int i) {
        if (m5003equalsimpl0(i, c)) {
            return "Clip";
        }
        if (m5003equalsimpl0(i, d)) {
            return "Ellipsis";
        }
        return m5003equalsimpl0(i, e) ? "Visible" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m5002equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m5004hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m5005toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m5006unboximpl() {
        return this.a;
    }
}
