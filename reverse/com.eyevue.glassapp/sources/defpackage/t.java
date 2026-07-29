package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class t extends m03 {
    public static final int f = 0;

    public t(@dza s03 s03Var, @dza s03 s03Var2, @dza s03 s03Var3, @dza s03 s03Var4) {
        super(s03Var, s03Var2, s03Var3, s03Var4);
    }

    @Override // defpackage.m03
    @dza
    /* JADX INFO: renamed from: createOutline-LjSzlW0 */
    public vrb mo3149createOutlineLjSzlW0(long j, float f2, float f3, float f4, float f5, @dza ti8 ti8Var) {
        if (f2 + f3 + f5 + f4 == 0.0f) {
            return new vrb.b(c4f.m994toRectuvyYCjk(j));
        }
        w1c w1cVarPath = hu.Path();
        w1cVarPath.moveTo(0.0f, f2);
        w1cVarPath.lineTo(f2, 0.0f);
        w1cVarPath.lineTo(v3f.m4818getWidthimpl(j) - f3, 0.0f);
        w1cVarPath.lineTo(v3f.m4818getWidthimpl(j), f3);
        w1cVarPath.lineTo(v3f.m4818getWidthimpl(j), v3f.m4815getHeightimpl(j) - f4);
        w1cVarPath.lineTo(v3f.m4818getWidthimpl(j) - f4, v3f.m4815getHeightimpl(j));
        w1cVarPath.lineTo(f5, v3f.m4815getHeightimpl(j));
        w1cVarPath.lineTo(0.0f, v3f.m4815getHeightimpl(j) - f5);
        w1cVarPath.close();
        return new vrb.a(w1cVarPath);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return t08.areEqual(getTopStart(), tVar.getTopStart()) && t08.areEqual(getTopEnd(), tVar.getTopEnd()) && t08.areEqual(getBottomEnd(), tVar.getBottomEnd()) && t08.areEqual(getBottomStart(), tVar.getBottomStart());
    }

    public int hashCode() {
        return (((((getTopStart().hashCode() * 31) + getTopEnd().hashCode()) * 31) + getBottomEnd().hashCode()) * 31) + getBottomStart().hashCode();
    }

    @dza
    public String toString() {
        return "AbsoluteCutCornerShape(topLeft = " + getTopStart() + ", topRight = " + getTopEnd() + ", bottomRight = " + getBottomEnd() + ", bottomLeft = " + getBottomStart() + ')';
    }

    @Override // defpackage.m03
    @dza
    public t copy(@dza s03 s03Var, @dza s03 s03Var2, @dza s03 s03Var3, @dza s03 s03Var4) {
        return new t(s03Var, s03Var2, s03Var3, s03Var4);
    }
}
