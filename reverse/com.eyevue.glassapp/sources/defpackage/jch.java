package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class jch<V extends wy> implements ybh<V> {
    public static final int e = 8;
    public final int a;
    public final int b;

    @dza
    public final en4 c;

    @dza
    public final ach<V> d;

    public jch() {
        this(0, 0, null, 7, null);
    }

    @Override // defpackage.ybh
    public int getDelayMillis() {
        return this.b;
    }

    @Override // defpackage.ybh
    public int getDurationMillis() {
        return this.a;
    }

    @dza
    public final en4 getEasing() {
        return this.c;
    }

    @Override // defpackage.vbh
    @dza
    public V getValueFromNanos(long j, @dza V v, @dza V v2, @dza V v3) {
        return (V) this.d.getValueFromNanos(j, v, v2, v3);
    }

    @Override // defpackage.vbh
    @dza
    public V getVelocityFromNanos(long j, @dza V v, @dza V v2, @dza V v3) {
        return (V) this.d.getVelocityFromNanos(j, v, v2, v3);
    }

    public jch(int i, int i2, @dza en4 en4Var) {
        this.a = i;
        this.b = i2;
        this.c = en4Var;
        this.d = new ach<>(new rt5(getDurationMillis(), getDelayMillis(), en4Var));
    }

    public /* synthetic */ jch(int i, int i2, en4 en4Var, int i3, oo3 oo3Var) {
        this((i3 & 1) != 0 ? 300 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? nn4.getFastOutSlowInEasing() : en4Var);
    }
}
