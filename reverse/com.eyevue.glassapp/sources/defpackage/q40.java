package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@f55
public final class q40<T> implements el4<T> {
    public static final int e = 0;
    public final int a;
    public final int b;
    public final int c;

    @dza
    public final en4 d;

    public /* synthetic */ q40(int i, int i2, int i3, en4 en4Var, oo3 oo3Var) {
        this(i, i2, i3, en4Var);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q40)) {
            return false;
        }
        q40 q40Var = (q40) obj;
        if (s40.m4262equalsimpl0(this.a, q40Var.a) && this.b == q40Var.b && this.c == q40Var.c) {
            return t08.areEqual(this.d, q40Var.d);
        }
        return false;
    }

    public final int getDelayMillis() {
        return this.c;
    }

    public final int getDurationMillis() {
        return this.b;
    }

    @dza
    public final en4 getEasing() {
        return this.d;
    }

    /* JADX INFO: renamed from: getMode--9T-Mq4, reason: not valid java name */
    public final int m3908getMode9TMq4() {
        return this.a;
    }

    public int hashCode() {
        return (((((s40.m4263hashCodeimpl(this.a) * 31) + this.b) * 31) + this.c) * 31) + this.d.hashCode();
    }

    private q40(int i, int i2, int i3, en4 en4Var) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = en4Var;
    }

    @Override // defpackage.dl5, defpackage.my
    @dza
    public <V extends wy> ybh<V> vectorize(@dza wtg<T, V> wtgVar) {
        return new ech(yt7.intListOf(0, this.b), fu7.emptyIntObjectMap(), this.b, this.c, this.d, this.a, null);
    }

    public /* synthetic */ q40(int i, int i2, int i3, en4 en4Var, int i4, oo3 oo3Var) {
        this((i4 & 1) != 0 ? s40.b.m4267getArcBelow9TMq4() : i, (i4 & 2) != 0 ? 300 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? nn4.getFastOutSlowInEasing() : en4Var, null);
    }
}
