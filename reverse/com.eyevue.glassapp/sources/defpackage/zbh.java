package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
public interface zbh<V extends wy> extends vbh<V> {

    public static final class a {
        @dza
        @Deprecated
        public static <V extends wy> V getEndVelocity(@dza zbh<V> zbhVar, @dza V v, @dza V v2, @dza V v3) {
            return (V) zbh.super.getEndVelocity(v, v2, v3);
        }

        @Deprecated
        public static <V extends wy> boolean isInfinite(@dza zbh<V> zbhVar) {
            return zbh.super.isInfinite();
        }
    }

    @Override // defpackage.vbh
    default boolean isInfinite() {
        return false;
    }
}
