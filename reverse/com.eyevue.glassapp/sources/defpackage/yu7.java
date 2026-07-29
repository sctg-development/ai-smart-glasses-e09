package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nIntSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,146:1\n100#2:147\n100#2:148\n100#2:151\n26#3:149\n26#3:150\n*S KotlinDebug\n*F\n+ 1 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n33#1:147\n133#1:148\n141#1:151\n142#1:149\n143#1:150\n*E\n"})
public final class yu7 {
    @edf
    public static final long IntSize(int i, int i2) {
        return xu7.m5243constructorimpl((((long) i2) & 4294967295L) | (((long) i) << 32));
    }

    /* JADX INFO: renamed from: getCenter-ozmzZPI, reason: not valid java name */
    public static final long m5550getCenterozmzZPI(long j) {
        return gu7.m2073constructorimpl((((j << 32) >> 33) & 4294967295L) | ((j >> 33) << 32));
    }

    @edf
    /* JADX INFO: renamed from: getCenter-ozmzZPI$annotations, reason: not valid java name */
    public static /* synthetic */ void m5551getCenterozmzZPI$annotations(long j) {
    }

    @edf
    /* JADX INFO: renamed from: roundToIntSize-uvyYCjk, reason: not valid java name */
    public static final long m5552roundToIntSizeuvyYCjk(long j) {
        int iRound = Math.round(v3f.m4818getWidthimpl(j));
        return xu7.m5243constructorimpl((((long) Math.round(v3f.m4815getHeightimpl(j))) & 4294967295L) | (((long) iRound) << 32));
    }

    @edf
    /* JADX INFO: renamed from: times-O0kMr_c, reason: not valid java name */
    public static final long m5553timesO0kMr_c(int i, long j) {
        return xu7.m5250timesYEO4UFw(j, i);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: toIntRect-ozmzZPI, reason: not valid java name */
    public static final ru7 m5554toIntRectozmzZPI(long j) {
        return su7.m4429IntRectVbeCjmY(gu7.b.m2089getZeronOccac(), j);
    }

    @edf
    /* JADX INFO: renamed from: toIntSize-uvyYCjk, reason: not valid java name */
    public static final long m5555toIntSizeuvyYCjk(long j) {
        int iM4818getWidthimpl = (int) v3f.m4818getWidthimpl(j);
        return xu7.m5243constructorimpl((((long) ((int) v3f.m4815getHeightimpl(j))) & 4294967295L) | (((long) iM4818getWidthimpl) << 32));
    }

    @edf
    /* JADX INFO: renamed from: toSize-ozmzZPI, reason: not valid java name */
    public static final long m5556toSizeozmzZPI(long j) {
        return c4f.Size(xu7.m5248getWidthimpl(j), xu7.m5247getHeightimpl(j));
    }
}
