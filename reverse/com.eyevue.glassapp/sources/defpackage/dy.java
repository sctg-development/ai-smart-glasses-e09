package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
public interface dy<T, V extends wy> {

    public static final class a {
        @Deprecated
        public static <T, V extends wy> boolean isFinishedFromNanos(@dza dy<T, V> dyVar, long j) {
            return dy.super.isFinishedFromNanos(j);
        }
    }

    long getDurationNanos();

    T getTargetValue();

    @dza
    wtg<T, V> getTypeConverter();

    T getValueFromNanos(long j);

    @dza
    V getVelocityVectorFromNanos(long j);

    default boolean isFinishedFromNanos(long j) {
        return j >= getDurationNanos();
    }

    boolean isInfinite();
}
