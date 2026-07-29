package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class oo7<T> implements my<T> {
    public static final int d = 8;

    @dza
    public final el4<T> a;

    @dza
    public final rjd b;
    public final long c;

    public /* synthetic */ oo7(el4 el4Var, rjd rjdVar, long j, oo3 oo3Var) {
        this(el4Var, rjdVar, j);
    }

    public boolean equals(@k1b Object obj) {
        if (!(obj instanceof oo7)) {
            return false;
        }
        oo7 oo7Var = (oo7) obj;
        return t08.areEqual(oo7Var.a, this.a) && oo7Var.b == this.b && nef.m3410equalsimpl0(oo7Var.c, this.c);
    }

    @dza
    public final el4<T> getAnimation() {
        return this.a;
    }

    /* JADX INFO: renamed from: getInitialStartOffset-Rmkjzm4, reason: not valid java name */
    public final long m3785getInitialStartOffsetRmkjzm4() {
        return this.c;
    }

    @dza
    public final rjd getRepeatMode() {
        return this.b;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + nef.m3413hashCodeimpl(this.c);
    }

    @Override // defpackage.my
    @dza
    public <V extends wy> vbh<V> vectorize(@dza wtg<T, V> wtgVar) {
        return new cch(this.a.vectorize((wtg) wtgVar), this.b, this.c, (oo3) null);
    }

    private oo7(el4<T> el4Var, rjd rjdVar, long j) {
        this.a = el4Var;
        this.b = rjdVar;
        this.c = j;
    }

    public /* synthetic */ oo7(el4 el4Var, rjd rjdVar, long j, int i, oo3 oo3Var) {
        this(el4Var, (i & 2) != 0 ? rjd.Restart : rjdVar, (i & 4) != 0 ? nef.m3408constructorimpl$default(0, 0, 2, null) : j, (oo3) null);
    }

    public /* synthetic */ oo7(el4 el4Var, rjd rjdVar, int i, oo3 oo3Var) {
        this(el4Var, (i & 2) != 0 ? rjd.Restart : rjdVar);
    }

    @qz3(level = uz3.HIDDEN, message = "This constructor has been deprecated")
    public /* synthetic */ oo7(el4 el4Var, rjd rjdVar) {
        this(el4Var, rjdVar, nef.m3408constructorimpl$default(0, 0, 2, null), (oo3) null);
    }
}
