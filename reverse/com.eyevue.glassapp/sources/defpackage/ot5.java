package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class ot5 implements hs5 {
    public static final int e = 8;
    public final float a;
    public final float b;
    public final float c;

    @dza
    public final ncf d;

    public ot5() {
        this(0.0f, 0.0f, 0.0f, 7, null);
    }

    public final float getDampingRatio() {
        return this.a;
    }

    @Override // defpackage.hs5
    public long getDurationNanos(float f, float f2, float f3) {
        float stiffness = this.d.getStiffness();
        float dampingRatio = this.d.getDampingRatio();
        float f4 = f - f2;
        float f5 = this.c;
        return lcf.estimateAnimationDurationMillis(stiffness, dampingRatio, f3 / f5, f4 / f5, 1.0f) * 1000000;
    }

    @Override // defpackage.hs5
    public float getEndVelocity(float f, float f2, float f3) {
        return 0.0f;
    }

    public final float getStiffness() {
        return this.b;
    }

    @Override // defpackage.hs5
    public float getValueFromNanos(long j, float f, float f2, float f3) {
        this.d.setFinalPosition(f2);
        return via.m4891getValueimpl(this.d.m3386updateValuesIJZedt4$animation_core_release(f, f3, j / 1000000));
    }

    @Override // defpackage.hs5
    public float getVelocityFromNanos(long j, float f, float f2, float f3) {
        this.d.setFinalPosition(f2);
        return via.m4892getVelocityimpl(this.d.m3386updateValuesIJZedt4$animation_core_release(f, f3, j / 1000000));
    }

    public ot5(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        ncf ncfVar = new ncf(1.0f);
        ncfVar.setDampingRatio(f);
        ncfVar.setStiffness(f2);
        this.d = ncfVar;
    }

    public /* synthetic */ ot5(float f, float f2, float f3, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? 1.0f : f, (i & 2) != 0 ? 1500.0f : f2, (i & 4) != 0 ? 0.01f : f3);
    }
}
