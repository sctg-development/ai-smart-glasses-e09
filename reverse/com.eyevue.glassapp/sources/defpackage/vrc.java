package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyLayoutPrefetchState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchMetrics\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,505:1\n31#2,6:506\n31#2,6:512\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchMetrics\n*L\n177#1:506,6\n193#1:512,6\n*E\n"})
@u55
public final class vrc {
    public static final int e = 8;

    @dza
    public final qpa<Object> a = l3b.mutableObjectLongMapOf();

    @dza
    public final qpa<Object> b = l3b.mutableObjectLongMapOf();
    public long c;
    public long d;

    /* JADX INFO: Access modifiers changed from: private */
    public final long calculateAverageTime(long j, long j2) {
        if (j2 == 0) {
            return j;
        }
        long j3 = 4;
        return (j / j3) + ((j2 / j3) * ((long) 3));
    }

    public final long getAverageCompositionTimeNanos() {
        return this.c;
    }

    @dza
    public final qpa<Object> getAverageCompositionTimeNanosByContentType() {
        return this.a;
    }

    public final long getAverageMeasureTimeNanos() {
        return this.d;
    }

    @dza
    public final qpa<Object> getAverageMeasureTimeNanosByContentType() {
        return this.b;
    }

    public final void recordCompositionTiming$foundation_release(@k1b Object obj, @dza dm6<u1h> dm6Var) {
        long jNanoTime = System.nanoTime();
        dm6Var.invoke();
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        if (obj != null) {
            getAverageCompositionTimeNanosByContentType().set(obj, calculateAverageTime(jNanoTime2, getAverageCompositionTimeNanosByContentType().getOrDefault(obj, 0L)));
        }
        this.c = calculateAverageTime(jNanoTime2, getAverageCompositionTimeNanos());
    }

    public final void recordMeasureTiming$foundation_release(@k1b Object obj, @dza dm6<u1h> dm6Var) {
        long jNanoTime = System.nanoTime();
        dm6Var.invoke();
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        if (obj != null) {
            getAverageMeasureTimeNanosByContentType().set(obj, calculateAverageTime(jNanoTime2, getAverageMeasureTimeNanosByContentType().getOrDefault(obj, 0L)));
        }
        this.d = calculateAverageTime(jNanoTime2, getAverageMeasureTimeNanos());
    }
}
