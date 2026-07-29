package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nVelocityTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VelocityTracker.kt\nandroidx/compose/ui/input/pointer/util/VelocityTracker\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,734:1\n42#2,7:735\n*S KotlinDebug\n*F\n+ 1 VelocityTracker.kt\nandroidx/compose/ui/input/pointer/util/VelocityTracker\n*L\n105#1:735,7\n*E\n"})
public final class och {
    public static final int f = 8;

    @dza
    public final nch.a a;

    @dza
    public final nch b;

    @dza
    public final nch c;
    public long d;
    public long e;

    public och() {
        nch.a aVar = rch.getVelocityTrackerStrategyUseImpulse() ? nch.a.Impulse : nch.a.Lsq2;
        this.a = aVar;
        this.b = new nch(false, aVar, 1, null);
        this.c = new nch(false, aVar, 1, null);
        this.d = kib.b.m2915getZeroF1C5BW0();
    }

    private static /* synthetic */ void getStrategy$annotations() {
    }

    /* JADX INFO: renamed from: addPosition-Uv8p0NA, reason: not valid java name */
    public final void m3565addPositionUv8p0NA(long j, long j2) {
        this.b.addDataPoint(j, kib.m2899getXimpl(j2));
        this.c.addDataPoint(j, kib.m2900getYimpl(j2));
    }

    /* JADX INFO: renamed from: calculateVelocity-9UxMQ8M, reason: not valid java name */
    public final long m3566calculateVelocity9UxMQ8M() {
        return m3567calculateVelocityAH228Gc(lch.Velocity(Float.MAX_VALUE, Float.MAX_VALUE));
    }

    /* JADX INFO: renamed from: calculateVelocity-AH228Gc, reason: not valid java name */
    public final long m3567calculateVelocityAH228Gc(long j) {
        if (!(kch.m2580getXimpl(j) > 0.0f && kch.m2581getYimpl(j) > 0.0f)) {
            op7.throwIllegalStateException("maximumVelocity should be a positive value. You specified=" + ((Object) kch.m2587toStringimpl(j)));
        }
        return lch.Velocity(this.b.calculateVelocity(kch.m2580getXimpl(j)), this.c.calculateVelocity(kch.m2581getYimpl(j)));
    }

    /* JADX INFO: renamed from: getCurrentPointerPositionAccumulator-F1C5BW0$ui_release, reason: not valid java name */
    public final long m3568getCurrentPointerPositionAccumulatorF1C5BW0$ui_release() {
        return this.d;
    }

    public final long getLastMoveEventTimeStamp$ui_release() {
        return this.e;
    }

    public final void resetTracking() {
        this.b.resetTracking();
        this.c.resetTracking();
        this.e = 0L;
    }

    /* JADX INFO: renamed from: setCurrentPointerPositionAccumulator-k-4lQ0M$ui_release, reason: not valid java name */
    public final void m3569setCurrentPointerPositionAccumulatork4lQ0M$ui_release(long j) {
        this.d = j;
    }

    public final void setLastMoveEventTimeStamp$ui_release(long j) {
        this.e = j;
    }
}
