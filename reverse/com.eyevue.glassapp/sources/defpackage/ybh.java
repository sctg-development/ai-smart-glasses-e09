package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
public interface ybh<V extends wy> extends zbh<V> {

    public static final class a {
        @Deprecated
        public static <V extends wy> long getDurationNanos(@dza ybh<V> ybhVar, @dza V v, @dza V v2, @dza V v3) {
            return ybh.super.getDurationNanos(v, v2, v3);
        }

        @dza
        @Deprecated
        public static <V extends wy> V getEndVelocity(@dza ybh<V> ybhVar, @dza V v, @dza V v2, @dza V v3) {
            return (V) ybh.super.getEndVelocity(v, v2, v3);
        }

        @Deprecated
        public static <V extends wy> boolean isInfinite(@dza ybh<V> ybhVar) {
            return ybh.super.isInfinite();
        }
    }

    int getDelayMillis();

    int getDurationMillis();

    @Override // defpackage.vbh
    default long getDurationNanos(@dza V v, @dza V v2, @dza V v3) {
        return ((long) (getDelayMillis() + getDurationMillis())) * 1000000;
    }
}
