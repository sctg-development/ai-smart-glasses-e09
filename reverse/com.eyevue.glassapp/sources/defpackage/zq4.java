package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class zq4 {

    @dza
    public static final a b = new a(null);
    public static final int c = m5660constructorimpl(0);
    public static final int d = m5660constructorimpl(1);
    public static final int e = m5660constructorimpl(2);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getAll-_3YsG6Y, reason: not valid java name */
        public final int m5666getAll_3YsG6Y() {
            return zq4.e;
        }

        /* JADX INFO: renamed from: getDefault-_3YsG6Y, reason: not valid java name */
        public final int m5667getDefault_3YsG6Y() {
            return zq4.c;
        }

        /* JADX INFO: renamed from: getNone-_3YsG6Y, reason: not valid java name */
        public final int m5668getNone_3YsG6Y() {
            return zq4.d;
        }

        private a() {
        }
    }

    private /* synthetic */ zq4(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ zq4 m5659boximpl(int i) {
        return new zq4(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m5660constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5661equalsimpl(int i, Object obj) {
        return (obj instanceof zq4) && i == ((zq4) obj).m5665unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5662equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5663hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5664toStringimpl(int i) {
        if (i == c) {
            return "EmojiSupportMatch.Default";
        }
        if (i == d) {
            return "EmojiSupportMatch.None";
        }
        if (i == e) {
            return "EmojiSupportMatch.All";
        }
        return "Invalid(value=" + i + ')';
    }

    public boolean equals(Object obj) {
        return m5661equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m5663hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m5664toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m5665unboximpl() {
        return this.a;
    }
}
