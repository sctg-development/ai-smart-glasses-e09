package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class f7g {

    @dza
    public static final a b = new a(null);
    public static final long c = m1771constructorimpl(0);
    public static final long d = m1771constructorimpl(4294967296L);
    public static final long e = m1771constructorimpl(8589934592L);
    public final long a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getEm-UIouoOA, reason: not valid java name */
        public final long m1777getEmUIouoOA() {
            return f7g.e;
        }

        /* JADX INFO: renamed from: getSp-UIouoOA, reason: not valid java name */
        public final long m1778getSpUIouoOA() {
            return f7g.d;
        }

        /* JADX INFO: renamed from: getUnspecified-UIouoOA, reason: not valid java name */
        public final long m1779getUnspecifiedUIouoOA() {
            return f7g.c;
        }

        private a() {
        }
    }

    private /* synthetic */ f7g(long j) {
        this.a = j;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ f7g m1770boximpl(long j) {
        return new f7g(j);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m1771constructorimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1772equalsimpl(long j, Object obj) {
        return (obj instanceof f7g) && j == ((f7g) obj).m1776unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1773equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1774hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1775toStringimpl(long j) {
        if (m1773equalsimpl0(j, c)) {
            return "Unspecified";
        }
        if (m1773equalsimpl0(j, d)) {
            return "Sp";
        }
        return m1773equalsimpl0(j, e) ? "Em" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m1772equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m1774hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m1775toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m1776unboximpl() {
        return this.a;
    }
}
