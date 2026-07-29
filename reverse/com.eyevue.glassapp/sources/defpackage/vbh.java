package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
public interface vbh<V extends wy> {

    public static final class a {
        @dza
        @Deprecated
        public static <V extends wy> V getEndVelocity(@dza vbh<V> vbhVar, @dza V v, @dza V v2, @dza V v3) {
            return (V) vbh.super.getEndVelocity(v, v2, v3);
        }
    }

    long getDurationNanos(@dza V v, @dza V v2, @dza V v3);

    @dza
    default V getEndVelocity(@dza V v, @dza V v2, @dza V v3) {
        return (V) getVelocityFromNanos(getDurationNanos(v, v2, v3), v, v2, v3);
    }

    @dza
    V getValueFromNanos(long j, @dza V v, @dza V v2, @dza V v3);

    @dza
    V getVelocityFromNanos(long j, @dza V v, @dza V v2, @dza V v3);

    boolean isInfinite();
}
