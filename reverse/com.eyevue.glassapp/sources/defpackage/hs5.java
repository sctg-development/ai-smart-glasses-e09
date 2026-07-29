package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface hs5 extends my<Float> {

    public static final class a {
        @Deprecated
        public static float getEndVelocity(@dza hs5 hs5Var, float f, float f2, float f3) {
            return hs5.super.getEndVelocity(f, f2, f3);
        }

        @dza
        @Deprecated
        public static <V extends wy> ach<V> vectorize(@dza hs5 hs5Var, @dza wtg<Float, V> wtgVar) {
            return hs5.super.vectorize((wtg) wtgVar);
        }
    }

    long getDurationNanos(float f, float f2, float f3);

    default float getEndVelocity(float f, float f2, float f3) {
        return getVelocityFromNanos(getDurationNanos(f, f2, f3), f, f2, f3);
    }

    float getValueFromNanos(long j, float f, float f2, float f3);

    float getVelocityFromNanos(long j, float f, float f2, float f3);

    @Override // defpackage.my
    @dza
    default <V extends wy> ach<V> vectorize(@dza wtg<Float, V> wtgVar) {
        return new ach<>(this);
    }
}
