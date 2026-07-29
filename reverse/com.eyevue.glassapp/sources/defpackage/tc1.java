package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tc1 implements x3g {

    @dza
    public final zoe b;
    public final float c;

    public tc1(@dza zoe zoeVar, float f) {
        this.b = zoeVar;
        this.c = f;
    }

    public static /* synthetic */ tc1 copy$default(tc1 tc1Var, zoe zoeVar, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            zoeVar = tc1Var.b;
        }
        if ((i & 2) != 0) {
            f = tc1Var.c;
        }
        return tc1Var.copy(zoeVar, f);
    }

    @dza
    public final zoe component1() {
        return this.b;
    }

    public final float component2() {
        return this.c;
    }

    @dza
    public final tc1 copy(@dza zoe zoeVar, float f) {
        return new tc1(zoeVar, f);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tc1)) {
            return false;
        }
        tc1 tc1Var = (tc1) obj;
        return t08.areEqual(this.b, tc1Var.b) && Float.compare(this.c, tc1Var.c) == 0;
    }

    @Override // defpackage.x3g
    public float getAlpha() {
        return this.c;
    }

    @Override // defpackage.x3g
    @dza
    public qc1 getBrush() {
        return this.b;
    }

    @Override // defpackage.x3g
    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public long mo4488getColor0d7_KjU() {
        return e92.b.m1620getUnspecified0d7_KjU();
    }

    @dza
    public final zoe getValue() {
        return this.b;
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + Float.hashCode(this.c);
    }

    @dza
    public String toString() {
        return "BrushStyle(value=" + this.b + ", alpha=" + this.c + ')';
    }
}
