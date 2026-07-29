package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class v extends m03 {
    public static final int f = 0;

    public v(@dza s03 s03Var, @dza s03 s03Var2, @dza s03 s03Var3, @dza s03 s03Var4) {
        super(s03Var, s03Var2, s03Var3, s03Var4);
    }

    /* JADX INFO: renamed from: toRadius-Bz7bX_o, reason: not valid java name */
    private final long m4800toRadiusBz7bX_o(float f2) {
        return p03.CornerRadius$default(f2, 0.0f, 2, null);
    }

    @Override // defpackage.m03
    @dza
    /* JADX INFO: renamed from: createOutline-LjSzlW0 */
    public vrb mo3149createOutlineLjSzlW0(long j, float f2, float f3, float f4, float f5, @dza ti8 ti8Var) {
        return ((f2 + f3) + f4) + f5 == 0.0f ? new vrb.b(c4f.m994toRectuvyYCjk(j)) : new vrb.c(gtd.m2065RoundRectZAM2FJo(c4f.m994toRectuvyYCjk(j), p03.CornerRadius$default(f2, 0.0f, 2, null), p03.CornerRadius$default(f3, 0.0f, 2, null), p03.CornerRadius$default(f4, 0.0f, 2, null), p03.CornerRadius$default(f5, 0.0f, 2, null)));
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return t08.areEqual(getTopStart(), vVar.getTopStart()) && t08.areEqual(getTopEnd(), vVar.getTopEnd()) && t08.areEqual(getBottomEnd(), vVar.getBottomEnd()) && t08.areEqual(getBottomStart(), vVar.getBottomStart());
    }

    public int hashCode() {
        return (((((getTopStart().hashCode() * 31) + getTopEnd().hashCode()) * 31) + getBottomEnd().hashCode()) * 31) + getBottomStart().hashCode();
    }

    @dza
    public String toString() {
        return "AbsoluteRoundedCornerShape(topLeft = " + getTopStart() + ", topRight = " + getTopEnd() + ", bottomRight = " + getBottomEnd() + ", bottomLeft = " + getBottomStart() + ')';
    }

    @Override // defpackage.m03
    @dza
    public v copy(@dza s03 s03Var, @dza s03 s03Var2, @dza s03 s03Var3, @dza s03 s03Var4) {
        return new v(s03Var, s03Var2, s03Var3, s03Var4);
    }
}
