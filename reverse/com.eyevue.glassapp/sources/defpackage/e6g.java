package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
@p9f({"SMAP\nTextRange.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextRange.kt\nandroidx/compose/ui/text/TextRange\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,129:1\n107#2:130\n114#2:131\n*S KotlinDebug\n*F\n+ 1 TextRange.kt\nandroidx/compose/ui/text/TextRange\n*L\n48#1:130\n50#1:131\n*E\n"})
@bk7
public final class e6g {

    @dza
    public static final a b = new a(null);
    public static final long c = f6g.TextRange(0);
    public final long a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getZero-d9O1mEE, reason: not valid java name */
        public final long m1558getZerod9O1mEE() {
            return e6g.c;
        }

        private a() {
        }
    }

    private /* synthetic */ e6g(long j) {
        this.a = j;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ e6g m1541boximpl(long j) {
        return new e6g(j);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m1542constructorimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: contains-5zc-tL8, reason: not valid java name */
    public static final boolean m1543contains5zctL8(long j, long j2) {
        return m1551getMinimpl(j) <= m1551getMinimpl(j2) && m1550getMaximpl(j2) <= m1550getMaximpl(j);
    }

    /* JADX INFO: renamed from: contains-impl, reason: not valid java name */
    public static final boolean m1544containsimpl(long j, int i) {
        return i < m1550getMaximpl(j) && m1551getMinimpl(j) <= i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1545equalsimpl(long j, Object obj) {
        return (obj instanceof e6g) && j == ((e6g) obj).m1557unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1546equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: getCollapsed-impl, reason: not valid java name */
    public static final boolean m1547getCollapsedimpl(long j) {
        return m1553getStartimpl(j) == m1548getEndimpl(j);
    }

    /* JADX INFO: renamed from: getEnd-impl, reason: not valid java name */
    public static final int m1548getEndimpl(long j) {
        return (int) (j & 4294967295L);
    }

    /* JADX INFO: renamed from: getLength-impl, reason: not valid java name */
    public static final int m1549getLengthimpl(long j) {
        return m1550getMaximpl(j) - m1551getMinimpl(j);
    }

    /* JADX INFO: renamed from: getMax-impl, reason: not valid java name */
    public static final int m1550getMaximpl(long j) {
        return m1553getStartimpl(j) > m1548getEndimpl(j) ? m1553getStartimpl(j) : m1548getEndimpl(j);
    }

    /* JADX INFO: renamed from: getMin-impl, reason: not valid java name */
    public static final int m1551getMinimpl(long j) {
        return m1553getStartimpl(j) > m1548getEndimpl(j) ? m1548getEndimpl(j) : m1553getStartimpl(j);
    }

    /* JADX INFO: renamed from: getReversed-impl, reason: not valid java name */
    public static final boolean m1552getReversedimpl(long j) {
        return m1553getStartimpl(j) > m1548getEndimpl(j);
    }

    /* JADX INFO: renamed from: getStart-impl, reason: not valid java name */
    public static final int m1553getStartimpl(long j) {
        return (int) (j >> 32);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1554hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    /* JADX INFO: renamed from: intersects-5zc-tL8, reason: not valid java name */
    public static final boolean m1555intersects5zctL8(long j, long j2) {
        return m1551getMinimpl(j) < m1550getMaximpl(j2) && m1551getMinimpl(j2) < m1550getMaximpl(j);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1556toStringimpl(long j) {
        return "TextRange(" + m1553getStartimpl(j) + ", " + m1548getEndimpl(j) + ')';
    }

    public boolean equals(Object obj) {
        return m1545equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m1554hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m1556toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m1557unboximpl() {
        return this.a;
    }
}
