package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class vjd<T> implements dl5<T> {
    public static final int e = 0;
    public final int a;

    @dza
    public final el4<T> b;

    @dza
    public final rjd c;
    public final long d;

    public /* synthetic */ vjd(int i, el4 el4Var, rjd rjdVar, long j, oo3 oo3Var) {
        this(i, el4Var, rjdVar, j);
    }

    public boolean equals(@k1b Object obj) {
        if (!(obj instanceof vjd)) {
            return false;
        }
        vjd vjdVar = (vjd) obj;
        return vjdVar.a == this.a && t08.areEqual(vjdVar.b, this.b) && vjdVar.c == this.c && nef.m3410equalsimpl0(vjdVar.d, this.d);
    }

    @dza
    public final el4<T> getAnimation() {
        return this.b;
    }

    /* JADX INFO: renamed from: getInitialStartOffset-Rmkjzm4, reason: not valid java name */
    public final long m4910getInitialStartOffsetRmkjzm4() {
        return this.d;
    }

    public final int getIterations() {
        return this.a;
    }

    @dza
    public final rjd getRepeatMode() {
        return this.c;
    }

    public int hashCode() {
        return (((((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + nef.m3413hashCodeimpl(this.d);
    }

    private vjd(int i, el4<T> el4Var, rjd rjdVar, long j) {
        this.a = i;
        this.b = el4Var;
        this.c = rjdVar;
        this.d = j;
    }

    @Override // defpackage.my
    @dza
    public <V extends wy> zbh<V> vectorize(@dza wtg<T, V> wtgVar) {
        return new gch(this.a, this.b.vectorize((wtg) wtgVar), this.c, this.d, (oo3) null);
    }

    public /* synthetic */ vjd(int i, el4 el4Var, rjd rjdVar, long j, int i2, oo3 oo3Var) {
        this(i, el4Var, (i2 & 4) != 0 ? rjd.Restart : rjdVar, (i2 & 8) != 0 ? nef.m3408constructorimpl$default(0, 0, 2, null) : j, (oo3) null);
    }

    public /* synthetic */ vjd(int i, el4 el4Var, rjd rjdVar, int i2, oo3 oo3Var) {
        this(i, el4Var, (i2 & 4) != 0 ? rjd.Restart : rjdVar);
    }

    @qz3(level = uz3.HIDDEN, message = "This constructor has been deprecated")
    public /* synthetic */ vjd(int i, el4 el4Var, rjd rjdVar) {
        this(i, el4Var, rjdVar, nef.m3408constructorimpl$default(0, 0, 2, null), (oo3) null);
    }
}
