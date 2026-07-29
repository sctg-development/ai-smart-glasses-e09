package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class e4g {

    @dza
    public static final a b = new a(null);
    public static final int c = m1523constructorimpl(0);
    public static final int d = m1523constructorimpl(1);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getHandwritingDeletePreview-s-xJuwY, reason: not valid java name */
        public final int m1529getHandwritingDeletePreviewsxJuwY() {
            return e4g.d;
        }

        /* JADX INFO: renamed from: getHandwritingSelectPreview-s-xJuwY, reason: not valid java name */
        public final int m1530getHandwritingSelectPreviewsxJuwY() {
            return e4g.c;
        }

        private a() {
        }
    }

    private /* synthetic */ e4g(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ e4g m1522boximpl(int i) {
        return new e4g(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m1523constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1524equalsimpl(int i, Object obj) {
        return (obj instanceof e4g) && i == ((e4g) obj).m1528unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1525equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1526hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1527toStringimpl(int i) {
        return "TextHighlightType(value=" + i + ')';
    }

    public boolean equals(Object obj) {
        return m1524equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m1526hashCodeimpl(this.a);
    }

    public String toString() {
        return m1527toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1528unboximpl() {
        return this.a;
    }
}
