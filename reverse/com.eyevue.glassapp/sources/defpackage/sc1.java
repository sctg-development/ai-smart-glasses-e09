package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sc1 extends vvb {

    @dza
    public final qc1 g;
    public float h = 1.0f;

    @k1b
    public j92 i;

    public sc1(@dza qc1 qc1Var) {
        this.g = qc1Var;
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
        wh4.m5069drawRectAsUm42w$default(wh4Var, this.g, 0L, 0L, this.h, null, this.i, 0, 86, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sc1) && t08.areEqual(this.g, ((sc1) obj).g);
    }

    @dza
    public final qc1 getBrush() {
        return this.g;
    }

    @Override // defpackage.vvb
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc */
    public long mo3843getIntrinsicSizeNHjbRc() {
        return this.g.mo2138getIntrinsicSizeNHjbRc();
    }

    public int hashCode() {
        return this.g.hashCode();
    }

    @dza
    public String toString() {
        return "BrushPainter(brush=" + this.g + ')';
    }
}
