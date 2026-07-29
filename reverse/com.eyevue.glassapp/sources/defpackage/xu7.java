package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
@p9f({"SMAP\nIntSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,146:1\n107#2:147\n114#2:148\n107#2:149\n114#2:150\n100#2:151\n107#2:152\n114#2:153\n100#2:154\n*S KotlinDebug\n*F\n+ 1 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n46#1:147\n53#1:148\n67#1:149\n68#1:150\n66#1:151\n78#1:152\n79#1:153\n77#1:154\n*E\n"})
@bk7
public final class xu7 {

    @dza
    public static final a b = new a(null);
    public static final long c = m5243constructorimpl(0);
    public final long a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getZero-YbymL2g, reason: not valid java name */
        public final long m5253getZeroYbymL2g() {
            return xu7.c;
        }

        private a() {
        }
    }

    private /* synthetic */ xu7(long j) {
        this.a = j;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ xu7 m5240boximpl(long j) {
        return new xu7(j);
    }

    @edf
    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final int m5241component1impl(long j) {
        return m5248getWidthimpl(j);
    }

    @edf
    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final int m5242component2impl(long j) {
        return m5247getHeightimpl(j);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m5243constructorimpl(long j) {
        return j;
    }

    @edf
    /* JADX INFO: renamed from: div-YEO4UFw, reason: not valid java name */
    public static final long m5244divYEO4UFw(long j, int i) {
        return m5243constructorimpl((((long) (((int) (j >> 32)) / i)) << 32) | (((long) (((int) (j & 4294967295L)) / i)) & 4294967295L));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5245equalsimpl(long j, Object obj) {
        return (obj instanceof xu7) && j == ((xu7) obj).m5252unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5246equalsimpl0(long j, long j2) {
        return j == j2;
    }

    @edf
    public static /* synthetic */ void getHeight$annotations() {
    }

    /* JADX INFO: renamed from: getHeight-impl, reason: not valid java name */
    public static final int m5247getHeightimpl(long j) {
        return (int) (j & 4294967295L);
    }

    @o1d
    public static /* synthetic */ void getPackedValue$annotations() {
    }

    @edf
    public static /* synthetic */ void getWidth$annotations() {
    }

    /* JADX INFO: renamed from: getWidth-impl, reason: not valid java name */
    public static final int m5248getWidthimpl(long j) {
        return (int) (j >> 32);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5249hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    @edf
    /* JADX INFO: renamed from: times-YEO4UFw, reason: not valid java name */
    public static final long m5250timesYEO4UFw(long j, int i) {
        return m5243constructorimpl((((long) (((int) (j >> 32)) * i)) << 32) | (((long) (((int) (j & 4294967295L)) * i)) & 4294967295L));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5251toStringimpl(long j) {
        return m5248getWidthimpl(j) + " x " + m5247getHeightimpl(j);
    }

    public boolean equals(Object obj) {
        return m5245equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m5249hashCodeimpl(this.a);
    }

    @dza
    @edf
    public String toString() {
        return m5251toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m5252unboximpl() {
        return this.a;
    }
}
