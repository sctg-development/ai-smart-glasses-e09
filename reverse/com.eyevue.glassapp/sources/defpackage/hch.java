package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 2)
public final class hch<V extends wy> implements ybh<V> {
    public static final int b = 0;
    public final int a;

    public hch() {
        this(0, 1, null);
    }

    @Override // defpackage.ybh
    public int getDelayMillis() {
        return this.a;
    }

    @Override // defpackage.ybh
    public int getDurationMillis() {
        return 0;
    }

    @Override // defpackage.vbh
    @dza
    public V getValueFromNanos(long j, @dza V v, @dza V v2, @dza V v3) {
        return j < ((long) getDelayMillis()) * 1000000 ? v : v2;
    }

    @Override // defpackage.vbh
    @dza
    public V getVelocityFromNanos(long j, @dza V v, @dza V v2, @dza V v3) {
        return v3;
    }

    public hch(int i) {
        this.a = i;
    }

    public /* synthetic */ hch(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 0 : i);
    }
}
