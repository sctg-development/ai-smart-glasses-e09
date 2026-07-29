package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class ybf implements os5 {
    public static final int b = 0;

    @dza
    public final ds5 a;

    public ybf(@dza cz3 cz3Var) {
        this.a = new ds5(zbf.getPlatformFlingScrollFriction(), cz3Var);
    }

    private final float flingDistance(float f) {
        return this.a.flingDistance(f) * Math.signum(f);
    }

    @Override // defpackage.os5
    public float getAbsVelocityThreshold() {
        return 0.0f;
    }

    @Override // defpackage.os5
    public long getDurationNanos(float f, float f2) {
        return this.a.flingDuration(f2) * 1000000;
    }

    @Override // defpackage.os5
    public float getTargetValue(float f, float f2) {
        return f + flingDistance(f2);
    }

    @Override // defpackage.os5
    public float getValueFromNanos(long j, float f, float f2) {
        return f + this.a.flingInfo(f2).position(j / 1000000);
    }

    @Override // defpackage.os5
    public float getVelocityFromNanos(long j, float f, float f2) {
        return this.a.flingInfo(f2).velocity(j / 1000000);
    }
}
