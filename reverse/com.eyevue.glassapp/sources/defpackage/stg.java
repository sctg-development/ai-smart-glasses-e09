package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class stg<T> implements el4<T> {
    public static final int d = 0;
    public final int a;
    public final int b;

    @dza
    public final en4 c;

    public stg() {
        this(0, 0, null, 7, null);
    }

    public boolean equals(@k1b Object obj) {
        if (!(obj instanceof stg)) {
            return false;
        }
        stg stgVar = (stg) obj;
        return stgVar.a == this.a && stgVar.b == this.b && t08.areEqual(stgVar.c, this.c);
    }

    public final int getDelay() {
        return this.b;
    }

    public final int getDurationMillis() {
        return this.a;
    }

    @dza
    public final en4 getEasing() {
        return this.c;
    }

    public int hashCode() {
        return (((this.a * 31) + this.c.hashCode()) * 31) + this.b;
    }

    public stg(int i, int i2, @dza en4 en4Var) {
        this.a = i;
        this.b = i2;
        this.c = en4Var;
    }

    @Override // defpackage.dl5, defpackage.my
    @dza
    public <V extends wy> jch<V> vectorize(@dza wtg<T, V> wtgVar) {
        return new jch<>(this.a, this.b, this.c);
    }

    public /* synthetic */ stg(int i, int i2, en4 en4Var, int i3, oo3 oo3Var) {
        this((i3 & 1) != 0 ? 300 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? nn4.getFastOutSlowInEasing() : en4Var);
    }
}
