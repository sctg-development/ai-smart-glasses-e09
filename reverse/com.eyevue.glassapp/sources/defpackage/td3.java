package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class td3 extends m03 {
    public static final int f = 0;

    public td3(@dza s03 s03Var, @dza s03 s03Var2, @dza s03 s03Var3, @dza s03 s03Var4) {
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
        ti8 ti8Var2 = ti8.Ltr;
        float f6 = ti8Var == ti8Var2 ? f2 : f3;
        w1cVarPath.moveTo(0.0f, f6);
        w1cVarPath.lineTo(f6, 0.0f);
        if (ti8Var == ti8Var2) {
            f2 = f3;
        }
        w1cVarPath.lineTo(v3f.m4818getWidthimpl(j) - f2, 0.0f);
        w1cVarPath.lineTo(v3f.m4818getWidthimpl(j), f2);
        float f7 = ti8Var == ti8Var2 ? f4 : f5;
        w1cVarPath.lineTo(v3f.m4818getWidthimpl(j), v3f.m4815getHeightimpl(j) - f7);
        w1cVarPath.lineTo(v3f.m4818getWidthimpl(j) - f7, v3f.m4815getHeightimpl(j));
        if (ti8Var == ti8Var2) {
            f4 = f5;
        }
        w1cVarPath.lineTo(f4, v3f.m4815getHeightimpl(j));
        w1cVarPath.lineTo(0.0f, v3f.m4815getHeightimpl(j) - f4);
        w1cVarPath.close();
        return new vrb.a(w1cVarPath);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof td3)) {
            return false;
        }
        td3 td3Var = (td3) obj;
        return t08.areEqual(getTopStart(), td3Var.getTopStart()) && t08.areEqual(getTopEnd(), td3Var.getTopEnd()) && t08.areEqual(getBottomEnd(), td3Var.getBottomEnd()) && t08.areEqual(getBottomStart(), td3Var.getBottomStart());
    }

    public int hashCode() {
        return (((((getTopStart().hashCode() * 31) + getTopEnd().hashCode()) * 31) + getBottomEnd().hashCode()) * 31) + getBottomStart().hashCode();
    }

    @dza
    public String toString() {
        return "CutCornerShape(topStart = " + getTopStart() + ", topEnd = " + getTopEnd() + ", bottomEnd = " + getBottomEnd() + ", bottomStart = " + getBottomStart() + ')';
    }

    @Override // defpackage.m03
    @dza
    public td3 copy(@dza s03 s03Var, @dza s03 s03Var2, @dza s03 s03Var3, @dza s03 s03Var4) {
        return new td3(s03Var, s03Var2, s03Var3, s03Var4);
    }
}
