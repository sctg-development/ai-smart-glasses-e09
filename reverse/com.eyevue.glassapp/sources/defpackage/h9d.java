package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class h9d {

    @dza
    public static final a b = new a(null);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getComposition-6f8NoZ8, reason: not valid java name */
        public final int m2153getComposition6f8NoZ8() {
            return h9d.m2144constructorimpl(1);
        }

        /* JADX INFO: renamed from: getSnapshotFlow-6f8NoZ8, reason: not valid java name */
        public final int m2154getSnapshotFlow6f8NoZ8() {
            return h9d.m2144constructorimpl(4);
        }

        /* JADX INFO: renamed from: getSnapshotStateObserver-6f8NoZ8, reason: not valid java name */
        public final int m2155getSnapshotStateObserver6f8NoZ8() {
            return h9d.m2144constructorimpl(2);
        }

        private a() {
        }
    }

    private /* synthetic */ h9d(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ h9d m2143boximpl(int i) {
        return new h9d(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2144constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ int m2145constructorimpl$default(int i, int i2, oo3 oo3Var) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return m2144constructorimpl(i);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2146equalsimpl(int i, Object obj) {
        return (obj instanceof h9d) && i == ((h9d) obj).m2152unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2147equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2148hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* JADX INFO: renamed from: isReadIn-h_f27i8, reason: not valid java name */
    public static final boolean m2149isReadInh_f27i8(int i, int i2) {
        return (i & i2) != 0;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2150toStringimpl(int i) {
        return "ReaderKind(mask=" + i + ')';
    }

    /* JADX INFO: renamed from: withReadIn-3QSx2Dw, reason: not valid java name */
    public static final int m2151withReadIn3QSx2Dw(int i, int i2) {
        return m2144constructorimpl(i | i2);
    }

    public boolean equals(Object obj) {
        return m2146equalsimpl(this.a, obj);
    }

    public final int getMask() {
        return this.a;
    }

    public int hashCode() {
        return m2148hashCodeimpl(this.a);
    }

    public String toString() {
        return m2150toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2152unboximpl() {
        return this.a;
    }
}
