package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nFloatAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatAnimationSpec.kt\nandroidx/compose/animation/core/FloatTweenSpec\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,265:1\n71#2,16:266\n*S KotlinDebug\n*F\n+ 1 FloatAnimationSpec.kt\nandroidx/compose/animation/core/FloatTweenSpec\n*L\n218#1:266,16\n*E\n"})
public final class rt5 implements hs5 {
    public static final int f = 0;
    public final int a;
    public final int b;

    @dza
    public final en4 c;
    public final long d;
    public final long e;

    public rt5() {
        this(0, 0, null, 7, null);
    }

    private final long clampPlayTimeNanos(long j) {
        return y6d.coerceIn(j - this.e, 0L, this.d);
    }

    public final int getDelay() {
        return this.b;
    }

    public final int getDuration() {
        return this.a;
    }

    @Override // defpackage.hs5
    public long getDurationNanos(float f2, float f3, float f4) {
        return ((long) (this.b + this.a)) * 1000000;
    }

    @Override // defpackage.hs5
    public float getValueFromNanos(long j, float f2, float f3, float f4) {
        float fClampPlayTimeNanos = this.a == 0 ? 1.0f : clampPlayTimeNanos(j) / this.d;
        en4 en4Var = this.c;
        if (fClampPlayTimeNanos < 0.0f) {
            fClampPlayTimeNanos = 0.0f;
        }
        return ibh.lerp(f2, f3, en4Var.transform(fClampPlayTimeNanos <= 1.0f ? fClampPlayTimeNanos : 1.0f));
    }

    @Override // defpackage.hs5
    public float getVelocityFromNanos(long j, float f2, float f3, float f4) {
        long jClampPlayTimeNanos = clampPlayTimeNanos(j);
        if (jClampPlayTimeNanos < 0) {
            return 0.0f;
        }
        if (jClampPlayTimeNanos == 0) {
            return f4;
        }
        return (getValueFromNanos(jClampPlayTimeNanos, f2, f3, f4) - getValueFromNanos(jClampPlayTimeNanos - 1000000, f2, f3, f4)) * 1000.0f;
    }

    public rt5(int i, int i2, @dza en4 en4Var) {
        this.a = i;
        this.b = i2;
        this.c = en4Var;
        this.d = ((long) i) * 1000000;
        this.e = ((long) i2) * 1000000;
    }

    public /* synthetic */ rt5(int i, int i2, en4 en4Var, int i3, oo3 oo3Var) {
        this((i3 & 1) != 0 ? 300 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? nn4.getFastOutSlowInEasing() : en4Var);
    }
}
