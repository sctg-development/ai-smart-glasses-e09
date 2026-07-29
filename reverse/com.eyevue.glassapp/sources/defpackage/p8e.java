package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class p8e {
    public static final int d = 0;

    @dza
    public final dm6<Float> a;

    @dza
    public final dm6<Float> b;
    public final boolean c;

    public p8e(@dza dm6<Float> dm6Var, @dza dm6<Float> dm6Var2, boolean z) {
        this.a = dm6Var;
        this.b = dm6Var2;
        this.c = z;
    }

    @dza
    public final dm6<Float> getMaxValue() {
        return this.b;
    }

    public final boolean getReverseScrolling() {
        return this.c;
    }

    @dza
    public final dm6<Float> getValue() {
        return this.a;
    }

    @dza
    public String toString() {
        return "ScrollAxisRange(value=" + this.a.invoke().floatValue() + ", maxValue=" + this.b.invoke().floatValue() + ", reverseScrolling=" + this.c + ')';
    }

    public /* synthetic */ p8e(dm6 dm6Var, dm6 dm6Var2, boolean z, int i, oo3 oo3Var) {
        this(dm6Var, dm6Var2, (i & 4) != 0 ? false : z);
    }
}
