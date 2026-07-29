package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w92 extends vvb {
    public final long g;
    public float h;

    @k1b
    public j92 i;
    public final long j;

    public /* synthetic */ w92(long j, oo3 oo3Var) {
        this(j);
    }

    @Override // defpackage.vvb
    public boolean a(float f) {
        this.h = f;
        return true;
    }

    @Override // defpackage.vvb
    public boolean b(@k1b j92 j92Var) {
        this.i = j92Var;
        return true;
    }

    @Override // defpackage.vvb
    public void d(@dza wh4 wh4Var) {
        wh4.m5070drawRectnJ9OG0$default(wh4Var, this.g, 0L, 0L, this.h, null, this.i, 0, 86, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w92) && e92.m1585equalsimpl0(this.g, ((w92) obj).g);
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m5013getColor0d7_KjU() {
        return this.g;
    }

    @Override // defpackage.vvb
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc */
    public long mo3843getIntrinsicSizeNHjbRc() {
        return this.j;
    }

    public int hashCode() {
        return e92.m1591hashCodeimpl(this.g);
    }

    @dza
    public String toString() {
        return "ColorPainter(color=" + ((Object) e92.m1592toStringimpl(this.g)) + ')';
    }

    private w92(long j) {
        this.g = j;
        this.h = 1.0f;
        this.j = v3f.b.m4826getUnspecifiedNHjbRc();
    }
}
