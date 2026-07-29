package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class ich<V extends wy> implements zbh<V> {
    public static final int d = 8;
    public final float a;
    public final float b;
    public final /* synthetic */ ach<V> c;

    private ich(float f, float f2, yy yyVar) {
        this.a = f;
        this.b = f2;
        this.c = new ach<>(yyVar);
    }

    public final float getDampingRatio() {
        return this.a;
    }

    @Override // defpackage.vbh
    public long getDurationNanos(@dza V v, @dza V v2, @dza V v3) {
        return this.c.getDurationNanos(v, v2, v3);
    }

    @Override // defpackage.vbh
    @dza
    public V getEndVelocity(@dza V v, @dza V v2, @dza V v3) {
        return (V) this.c.getEndVelocity(v, v2, v3);
    }

    public final float getStiffness() {
        return this.b;
    }

    @Override // defpackage.vbh
    @dza
    public V getValueFromNanos(long j, @dza V v, @dza V v2, @dza V v3) {
        return (V) this.c.getValueFromNanos(j, v, v2, v3);
    }

    @Override // defpackage.vbh
    @dza
    public V getVelocityFromNanos(long j, @dza V v, @dza V v2, @dza V v3) {
        return (V) this.c.getVelocityFromNanos(j, v, v2, v3);
    }

    @Override // defpackage.zbh, defpackage.vbh
    public boolean isInfinite() {
        return this.c.isInfinite();
    }

    public /* synthetic */ ich(float f, float f2, wy wyVar, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? 1.0f : f, (i & 2) != 0 ? 1500.0f : f2, (i & 4) != 0 ? null : wyVar);
    }

    public ich(float f, float f2, @k1b V v) {
        this(f, f2, wbh.createSpringAnimations(v, f, f2));
    }
}
