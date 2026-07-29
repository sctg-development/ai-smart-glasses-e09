package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xbf implements os5 {
    public final float a;

    public xbf(@dza cz3 cz3Var) {
        this.a = cz3Var.getDensity() * 386.0878f * 160.0f * 0.84f;
    }

    private final double getSplineDeceleration(float f) {
        return ls.a.deceleration(f, zuh.b * this.a);
    }

    public final float flingDistance(float f) {
        return ((float) (((double) (zuh.b * this.a)) * Math.exp((zuh.e / zuh.f) * getSplineDeceleration(f)))) * Math.signum(f);
    }

    @Override // defpackage.os5
    public float getAbsVelocityThreshold() {
        return 0.0f;
    }

    @Override // defpackage.os5
    public long getDurationNanos(float f, float f2) {
        return (long) (Math.exp(getSplineDeceleration(f2) / zuh.f) * 1.0E9d);
    }

    @Override // defpackage.os5
    public float getTargetValue(float f, float f2) {
        return f + flingDistance(f2);
    }

    @Override // defpackage.os5
    public float getValueFromNanos(long j, float f, float f2) {
        long durationNanos = getDurationNanos(0.0f, f2);
        return f + (flingDistance(f2) * ls.a.m3140getDistanceCoefficientimpl(ls.a.m3135flingPositionLfoxSSI(durationNanos > 0 ? j / durationNanos : 1.0f)));
    }

    @Override // defpackage.os5
    public float getVelocityFromNanos(long j, float f, float f2) {
        long durationNanos = getDurationNanos(0.0f, f2);
        return ((ls.a.m3141getVelocityCoefficientimpl(ls.a.m3135flingPositionLfoxSSI(durationNanos > 0 ? j / durationNanos : 1.0f)) * flingDistance(f2)) / durationNanos) * 1.0E9f;
    }
}
