package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@db8
public final class yvb {

    @dza
    public static final a b = new a(null);
    public static final int c = m5562constructorimpl(0);
    public static final int d = m5562constructorimpl(1);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getFill-TiuSbCo, reason: not valid java name */
        public final int m5568getFillTiuSbCo() {
            return yvb.c;
        }

        /* JADX INFO: renamed from: getStroke-TiuSbCo, reason: not valid java name */
        public final int m5569getStrokeTiuSbCo() {
            return yvb.d;
        }

        private a() {
        }
    }

    private /* synthetic */ yvb(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ yvb m5561boximpl(int i) {
        return new yvb(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m5562constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5563equalsimpl(int i, Object obj) {
        return (obj instanceof yvb) && i == ((yvb) obj).m5567unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5564equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5565hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5566toStringimpl(int i) {
        if (m5564equalsimpl0(i, c)) {
            return "Fill";
        }
        return m5564equalsimpl0(i, d) ? "Stroke" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m5563equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m5565hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m5566toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m5567unboximpl() {
        return this.a;
    }
}
