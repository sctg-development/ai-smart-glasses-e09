package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class f6f<T> implements el4<T> {
    public static final int b = 0;
    public final int a;

    public f6f() {
        this(0, 1, null);
    }

    public boolean equals(@k1b Object obj) {
        return (obj instanceof f6f) && ((f6f) obj).a == this.a;
    }

    public final int getDelay() {
        return this.a;
    }

    public int hashCode() {
        return this.a;
    }

    public f6f(int i) {
        this.a = i;
    }

    @Override // defpackage.dl5, defpackage.my
    @dza
    public <V extends wy> ybh<V> vectorize(@dza wtg<T, V> wtgVar) {
        return new hch(this.a);
    }

    public /* synthetic */ f6f(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 0 : i);
    }
}
