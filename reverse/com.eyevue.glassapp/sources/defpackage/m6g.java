package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class m6g {
    public static final int c = 0;
    public final long a;
    public final long b;

    public /* synthetic */ m6g(long j, long j2, oo3 oo3Var) {
        this(j, j2);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m6g)) {
            return false;
        }
        m6g m6gVar = (m6g) obj;
        return e92.m1585equalsimpl0(this.a, m6gVar.a) && e92.m1585equalsimpl0(this.b, m6gVar.b);
    }

    /* JADX INFO: renamed from: getBackgroundColor-0d7_KjU, reason: not valid java name */
    public final long m3221getBackgroundColor0d7_KjU() {
        return this.b;
    }

    /* JADX INFO: renamed from: getHandleColor-0d7_KjU, reason: not valid java name */
    public final long m3222getHandleColor0d7_KjU() {
        return this.a;
    }

    public int hashCode() {
        return (e92.m1591hashCodeimpl(this.a) * 31) + e92.m1591hashCodeimpl(this.b);
    }

    @dza
    public String toString() {
        return "SelectionColors(selectionHandleColor=" + ((Object) e92.m1592toStringimpl(this.a)) + ", selectionBackgroundColor=" + ((Object) e92.m1592toStringimpl(this.b)) + ')';
    }

    private m6g(long j, long j2) {
        this.a = j;
        this.b = j2;
    }
}
