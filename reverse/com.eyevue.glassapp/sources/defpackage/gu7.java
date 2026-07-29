package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
@p9f({"SMAP\nIntOffset.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntOffset.kt\nandroidx/compose/ui/unit/IntOffset\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,198:1\n107#2:199\n114#2:200\n100#2:201\n107#2,8:202\n107#2:210\n114#2:211\n100#2:212\n107#2:213\n114#2:214\n100#2:215\n107#2,8:216\n100#2:224\n107#2:225\n114#2:227\n100#2:229\n107#2:230\n114#2:232\n100#2:234\n107#2:235\n114#2:236\n100#2:237\n26#3:226\n26#3:228\n26#3:231\n26#3:233\n*S KotlinDebug\n*F\n+ 1 IntOffset.kt\nandroidx/compose/ui/unit/IntOffset\n*L\n47#1:199\n54#1:200\n67#1:201\n66#1:202,8\n76#1:210\n77#1:211\n75#1:212\n88#1:213\n89#1:214\n87#1:215\n96#1:216,8\n96#1:224\n108#1:225\n109#1:227\n107#1:229\n123#1:230\n124#1:232\n122#1:234\n138#1:235\n139#1:236\n137#1:237\n108#1:226\n109#1:228\n123#1:231\n124#1:233\n*E\n"})
@bk7
public final class gu7 {

    @dza
    public static final a b = new a(null);
    public static final long c = m2073constructorimpl(0);
    public final long a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getZero-nOcc-ac, reason: not valid java name */
        public final long m2089getZeronOccac() {
            return gu7.c;
        }

        private a() {
        }
    }

    private /* synthetic */ gu7(long j) {
        this.a = j;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ gu7 m2070boximpl(long j) {
        return new gu7(j);
    }

    @edf
    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final int m2071component1impl(long j) {
        return m2079getXimpl(j);
    }

    @edf
    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final int m2072component2impl(long j) {
        return m2080getYimpl(j);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2073constructorimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: copy-iSbpLlY, reason: not valid java name */
    public static final long m2074copyiSbpLlY(long j, int i, int i2) {
        return m2073constructorimpl((((long) i) << 32) | (((long) i2) & 4294967295L));
    }

    /* JADX INFO: renamed from: copy-iSbpLlY$default, reason: not valid java name */
    public static /* synthetic */ long m2075copyiSbpLlY$default(long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = (int) (j >> 32);
        }
        if ((i3 & 2) != 0) {
            i2 = (int) (4294967295L & j);
        }
        return m2074copyiSbpLlY(j, i, i2);
    }

    @edf
    /* JADX INFO: renamed from: div-Bjo55l4, reason: not valid java name */
    public static final long m2076divBjo55l4(long j, float f) {
        return m2073constructorimpl((((long) Math.round(((int) (j >> 32)) / f)) << 32) | (((long) Math.round(((int) (j & 4294967295L)) / f)) & 4294967295L));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2077equalsimpl(long j, Object obj) {
        return (obj instanceof gu7) && j == ((gu7) obj).m2088unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2078equalsimpl0(long j, long j2) {
        return j == j2;
    }

    @o1d
    public static /* synthetic */ void getPackedValue$annotations() {
    }

    @edf
    public static /* synthetic */ void getX$annotations() {
    }

    /* JADX INFO: renamed from: getX-impl, reason: not valid java name */
    public static final int m2079getXimpl(long j) {
        return (int) (j >> 32);
    }

    @edf
    public static /* synthetic */ void getY$annotations() {
    }

    /* JADX INFO: renamed from: getY-impl, reason: not valid java name */
    public static final int m2080getYimpl(long j) {
        return (int) (j & 4294967295L);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2081hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    @edf
    /* JADX INFO: renamed from: minus-qkQi6aY, reason: not valid java name */
    public static final long m2082minusqkQi6aY(long j, long j2) {
        return m2073constructorimpl((((long) (((int) (j >> 32)) - ((int) (j2 >> 32)))) << 32) | (((long) (((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L)))) & 4294967295L));
    }

    @edf
    /* JADX INFO: renamed from: plus-qkQi6aY, reason: not valid java name */
    public static final long m2083plusqkQi6aY(long j, long j2) {
        return m2073constructorimpl((((long) (((int) (j >> 32)) + ((int) (j2 >> 32)))) << 32) | (((long) (((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L)))) & 4294967295L));
    }

    @edf
    /* JADX INFO: renamed from: rem-Bjo55l4, reason: not valid java name */
    public static final long m2084remBjo55l4(long j, int i) {
        return m2073constructorimpl((((long) (((int) (j >> 32)) % i)) << 32) | (((long) (((int) (j & 4294967295L)) % i)) & 4294967295L));
    }

    @edf
    /* JADX INFO: renamed from: times-Bjo55l4, reason: not valid java name */
    public static final long m2085timesBjo55l4(long j, float f) {
        return m2073constructorimpl((((long) Math.round(((int) (j >> 32)) * f)) << 32) | (((long) Math.round(((int) (j & 4294967295L)) * f)) & 4294967295L));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2086toStringimpl(long j) {
        return '(' + m2079getXimpl(j) + ", " + m2080getYimpl(j) + ')';
    }

    @edf
    /* JADX INFO: renamed from: unaryMinus-nOcc-ac, reason: not valid java name */
    public static final long m2087unaryMinusnOccac(long j) {
        int i = -((int) (j >> 32));
        return m2073constructorimpl((((long) (-((int) (j & 4294967295L)))) & 4294967295L) | (((long) i) << 32));
    }

    public boolean equals(Object obj) {
        return m2077equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m2081hashCodeimpl(this.a);
    }

    @dza
    @edf
    public String toString() {
        return m2086toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m2088unboximpl() {
        return this.a;
    }
}
