package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class ltd extends m03 {
    public static final int f = 0;

    public ltd(@dza s03 s03Var, @dza s03 s03Var2, @dza s03 s03Var3, @dza s03 s03Var4) {
        super(s03Var, s03Var2, s03Var3, s03Var4);
    }

    @Override // defpackage.m03
    @dza
    /* JADX INFO: renamed from: createOutline-LjSzlW0, reason: not valid java name */
    public vrb mo3149createOutlineLjSzlW0(long j, float f2, float f3, float f4, float f5, @dza ti8 ti8Var) {
        if (f2 + f3 + f4 + f5 == 0.0f) {
            return new vrb.b(c4f.m994toRectuvyYCjk(j));
        }
        ocd ocdVarM994toRectuvyYCjk = c4f.m994toRectuvyYCjk(j);
        ti8 ti8Var2 = ti8.Ltr;
        return new vrb.c(gtd.m2065RoundRectZAM2FJo(ocdVarM994toRectuvyYCjk, p03.CornerRadius$default(ti8Var == ti8Var2 ? f2 : f3, 0.0f, 2, null), p03.CornerRadius$default(ti8Var == ti8Var2 ? f3 : f2, 0.0f, 2, null), p03.CornerRadius$default(ti8Var == ti8Var2 ? f4 : f5, 0.0f, 2, null), p03.CornerRadius$default(ti8Var == ti8Var2 ? f5 : f4, 0.0f, 2, null)));
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ltd)) {
            return false;
        }
        ltd ltdVar = (ltd) obj;
        return t08.areEqual(getTopStart(), ltdVar.getTopStart()) && t08.areEqual(getTopEnd(), ltdVar.getTopEnd()) && t08.areEqual(getBottomEnd(), ltdVar.getBottomEnd()) && t08.areEqual(getBottomStart(), ltdVar.getBottomStart());
    }

    public int hashCode() {
        return (((((getTopStart().hashCode() * 31) + getTopEnd().hashCode()) * 31) + getBottomEnd().hashCode()) * 31) + getBottomStart().hashCode();
    }

    @dza
    public String toString() {
        return "RoundedCornerShape(topStart = " + getTopStart() + ", topEnd = " + getTopEnd() + ", bottomEnd = " + getBottomEnd() + ", bottomStart = " + getBottomStart() + ')';
    }

    @Override // defpackage.m03
    @dza
    public ltd copy(@dza s03 s03Var, @dza s03 s03Var2, @dza s03 s03Var3, @dza s03 s03Var4) {
        return new ltd(s03Var, s03Var2, s03Var3, s03Var4);
    }
}
