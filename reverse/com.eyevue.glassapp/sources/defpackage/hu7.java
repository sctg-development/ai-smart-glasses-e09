package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nIntOffset.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,198:1\n100#2:199\n100#2:200\n100#2:202\n26#3:201\n*S KotlinDebug\n*F\n+ 1 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n34#1:199\n165#1:200\n197#1:202\n197#1:201\n*E\n"})
public final class hu7 {
    @edf
    public static final long IntOffset(int i, int i2) {
        return gu7.m2073constructorimpl((((long) i2) & 4294967295L) | (((long) i) << 32));
    }

    @edf
    /* JADX INFO: renamed from: lerp-81ZRxRo, reason: not valid java name */
    public static final long m2233lerp81ZRxRo(long j, long j2, float f) {
        return gu7.m2073constructorimpl((((long) cq9.lerp(gu7.m2079getXimpl(j), gu7.m2079getXimpl(j2), f)) << 32) | (((long) cq9.lerp(gu7.m2080getYimpl(j), gu7.m2080getYimpl(j2), f)) & 4294967295L));
    }

    @edf
    /* JADX INFO: renamed from: minus-Nv-tHpc, reason: not valid java name */
    public static final long m2234minusNvtHpc(long j, long j2) {
        return oib.Offset(kib.m2899getXimpl(j) - gu7.m2079getXimpl(j2), kib.m2900getYimpl(j) - gu7.m2080getYimpl(j2));
    }

    @edf
    /* JADX INFO: renamed from: minus-oCl6YwE, reason: not valid java name */
    public static final long m2235minusoCl6YwE(long j, long j2) {
        return oib.Offset(gu7.m2079getXimpl(j) - kib.m2899getXimpl(j2), gu7.m2080getYimpl(j) - kib.m2900getYimpl(j2));
    }

    @edf
    /* JADX INFO: renamed from: plus-Nv-tHpc, reason: not valid java name */
    public static final long m2236plusNvtHpc(long j, long j2) {
        return oib.Offset(kib.m2899getXimpl(j) + gu7.m2079getXimpl(j2), kib.m2900getYimpl(j) + gu7.m2080getYimpl(j2));
    }

    @edf
    /* JADX INFO: renamed from: plus-oCl6YwE, reason: not valid java name */
    public static final long m2237plusoCl6YwE(long j, long j2) {
        return oib.Offset(gu7.m2079getXimpl(j) + kib.m2899getXimpl(j2), gu7.m2080getYimpl(j) + kib.m2900getYimpl(j2));
    }

    @edf
    /* JADX INFO: renamed from: round-k-4lQ0M, reason: not valid java name */
    public static final long m2238roundk4lQ0M(long j) {
        int iRound = Math.round(kib.m2899getXimpl(j));
        return gu7.m2073constructorimpl((((long) Math.round(kib.m2900getYimpl(j))) & 4294967295L) | (((long) iRound) << 32));
    }

    @edf
    /* JADX INFO: renamed from: toOffset--gyyYBs, reason: not valid java name */
    public static final long m2239toOffsetgyyYBs(long j) {
        return oib.Offset(gu7.m2079getXimpl(j), gu7.m2080getYimpl(j));
    }
}
