package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class qs5 implements os5 {
    public static final int c = 0;
    public final float a;
    public final float b;

    /* JADX WARN: Illegal instructions before constructor call */
    public qs5() {
        float f = 0.0f;
        this(f, f, 3, null);
    }

    @Override // defpackage.os5
    public float getAbsVelocityThreshold() {
        return this.a;
    }

    @Override // defpackage.os5
    public long getDurationNanos(float f, float f2) {
        return ((long) ((((float) Math.log(getAbsVelocityThreshold() / Math.abs(f2))) * 1000.0f) / this.b)) * 1000000;
    }

    @Override // defpackage.os5
    public float getTargetValue(float f, float f2) {
        if (Math.abs(f2) <= getAbsVelocityThreshold()) {
            return f;
        }
        double dLog = Math.log(Math.abs(getAbsVelocityThreshold() / f2));
        float f3 = this.b;
        return (f - (f2 / f3)) + ((f2 / f3) * ((float) Math.exp((((double) f3) * ((dLog / ((double) f3)) * ((double) 1000))) / ((double) 1000.0f))));
    }

    @Override // defpackage.os5
    public float getValueFromNanos(long j, float f, float f2) {
        float f3 = this.b;
        return (f - (f2 / f3)) + ((f2 / f3) * ((float) Math.exp((f3 * (j / 1000000)) / 1000.0f)));
    }

    @Override // defpackage.os5
    public float getVelocityFromNanos(long j, float f, float f2) {
        return f2 * ((float) Math.exp(((j / 1000000) / 1000.0f) * this.b));
    }

    public qs5(@it5(from = 0.0d, fromInclusive = false) float f, @it5(from = 0.0d, fromInclusive = false) float f2) {
        this.a = Math.max(1.0E-7f, Math.abs(f2));
        this.b = Math.max(1.0E-4f, f) * (-4.2f);
    }

    public /* synthetic */ qs5(float f, float f2, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? 1.0f : f, (i & 2) != 0 ? 0.1f : f2);
    }
}
