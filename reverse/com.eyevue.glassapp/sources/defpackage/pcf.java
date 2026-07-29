package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class pcf<T> implements dl5<T> {
    public static final int d = 0;
    public final float a;
    public final float b;

    @k1b
    public final T c;

    public pcf() {
        this(0.0f, 0.0f, null, 7, null);
    }

    public boolean equals(@k1b Object obj) {
        if (!(obj instanceof pcf)) {
            return false;
        }
        pcf pcfVar = (pcf) obj;
        return pcfVar.a == this.a && pcfVar.b == this.b && t08.areEqual(pcfVar.c, this.c);
    }

    public final float getDampingRatio() {
        return this.a;
    }

    public final float getStiffness() {
        return this.b;
    }

    @k1b
    public final T getVisibilityThreshold() {
        return this.c;
    }

    public int hashCode() {
        T t = this.c;
        return ((((t != null ? t.hashCode() : 0) * 31) + Float.hashCode(this.a)) * 31) + Float.hashCode(this.b);
    }

    public pcf(float f, float f2, @k1b T t) {
        this.a = f;
        this.b = f2;
        this.c = t;
    }

    @Override // defpackage.dl5, defpackage.my
    @dza
    public <V extends wy> ich<V> vectorize(@dza wtg<T, V> wtgVar) {
        return new ich<>(this.a, this.b, ny.convert(wtgVar, this.c));
    }

    public /* synthetic */ pcf(float f, float f2, Object obj, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? 1.0f : f, (i & 2) != 0 ? 1500.0f : f2, (i & 4) != 0 ? null : obj);
    }
}
