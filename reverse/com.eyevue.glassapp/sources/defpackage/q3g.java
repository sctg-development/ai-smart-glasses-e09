package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class q3g {

    @dza
    public ti8 a;

    @dza
    public cz3 b;

    @dza
    public lc6.b c;

    @dza
    public s6g d;

    @dza
    public Object e;
    public long f = m3906computeMinSizeYbymL2g();

    public q3g(@dza ti8 ti8Var, @dza cz3 cz3Var, @dza lc6.b bVar, @dza s6g s6gVar, @dza Object obj) {
        this.a = ti8Var;
        this.b = cz3Var;
        this.c = bVar;
        this.d = s6gVar;
        this.e = obj;
    }

    /* JADX INFO: renamed from: computeMinSize-YbymL2g, reason: not valid java name */
    private final long m3906computeMinSizeYbymL2g() {
        return o2g.computeSizeForDefaultText$default(this.d, this.b, this.c, null, 0, 24, null);
    }

    @dza
    public final cz3 getDensity() {
        return this.b;
    }

    @dza
    public final lc6.b getFontFamilyResolver() {
        return this.c;
    }

    @dza
    public final ti8 getLayoutDirection() {
        return this.a;
    }

    /* JADX INFO: renamed from: getMinSize-YbymL2g, reason: not valid java name */
    public final long m3907getMinSizeYbymL2g() {
        return this.f;
    }

    @dza
    public final s6g getResolvedStyle() {
        return this.d;
    }

    @dza
    public final Object getTypeface() {
        return this.e;
    }

    public final void setDensity(@dza cz3 cz3Var) {
        this.b = cz3Var;
    }

    public final void setFontFamilyResolver(@dza lc6.b bVar) {
        this.c = bVar;
    }

    public final void setLayoutDirection(@dza ti8 ti8Var) {
        this.a = ti8Var;
    }

    public final void setResolvedStyle(@dza s6g s6gVar) {
        this.d = s6gVar;
    }

    public final void setTypeface(@dza Object obj) {
        this.e = obj;
    }

    public final void update(@dza ti8 ti8Var, @dza cz3 cz3Var, @dza lc6.b bVar, @dza s6g s6gVar, @dza Object obj) {
        if (ti8Var == this.a && t08.areEqual(cz3Var, this.b) && t08.areEqual(bVar, this.c) && t08.areEqual(s6gVar, this.d) && t08.areEqual(obj, this.e)) {
            return;
        }
        this.a = ti8Var;
        this.b = cz3Var;
        this.c = bVar;
        this.d = s6gVar;
        this.e = obj;
        this.f = m3906computeMinSizeYbymL2g();
    }
}
