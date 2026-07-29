package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
public interface xbh<V extends wy> {
    float getAbsVelocityThreshold();

    long getDurationNanos(@dza V v, @dza V v2);

    @dza
    V getTargetValue(@dza V v, @dza V v2);

    @dza
    V getValueFromNanos(long j, @dza V v, @dza V v2);

    @dza
    V getVelocityFromNanos(long j, @dza V v, @dza V v2);
}
