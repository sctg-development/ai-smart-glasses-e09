package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@db8
public final class wy8 {

    @dza
    public static final a b = new a(null);
    public static final int c = m5151constructorimpl(0);
    public static final int d = m5151constructorimpl(1);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getAssertive-0phEisY, reason: not valid java name */
        public final int m5157getAssertive0phEisY() {
            return wy8.d;
        }

        /* JADX INFO: renamed from: getPolite-0phEisY, reason: not valid java name */
        public final int m5158getPolite0phEisY() {
            return wy8.c;
        }

        private a() {
        }
    }

    private /* synthetic */ wy8(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ wy8 m5150boximpl(int i) {
        return new wy8(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m5151constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5152equalsimpl(int i, Object obj) {
        return (obj instanceof wy8) && i == ((wy8) obj).m5156unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5153equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5154hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5155toStringimpl(int i) {
        if (m5153equalsimpl0(i, c)) {
            return "Polite";
        }
        return m5153equalsimpl0(i, d) ? "Assertive" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m5152equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m5154hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m5155toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m5156unboximpl() {
        return this.a;
    }
}
