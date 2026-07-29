package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public final class fub implements ysh {

    @dza
    public final cub b;

    public fub(@dza cub cubVar) {
        this.b = cubVar;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fub) {
            return t08.areEqual(((fub) obj).b, this.b);
        }
        return false;
    }

    @Override // defpackage.ysh
    public int getBottom(@dza cz3 cz3Var) {
        return cz3Var.mo642roundToPx0680j_4(this.b.mo1095calculateBottomPaddingD9Ej5fM());
    }

    @Override // defpackage.ysh
    public int getLeft(@dza cz3 cz3Var, @dza ti8 ti8Var) {
        return cz3Var.mo642roundToPx0680j_4(this.b.mo1096calculateLeftPaddingu2uoSUM(ti8Var));
    }

    @Override // defpackage.ysh
    public int getRight(@dza cz3 cz3Var, @dza ti8 ti8Var) {
        return cz3Var.mo642roundToPx0680j_4(this.b.mo1097calculateRightPaddingu2uoSUM(ti8Var));
    }

    @Override // defpackage.ysh
    public int getTop(@dza cz3 cz3Var) {
        return cz3Var.mo642roundToPx0680j_4(this.b.mo1098calculateTopPaddingD9Ej5fM());
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    @dza
    public String toString() {
        ti8 ti8Var = ti8.Ltr;
        return "PaddingValues(" + ((Object) yf4.m5437toStringimpl(this.b.mo1096calculateLeftPaddingu2uoSUM(ti8Var))) + ", " + ((Object) yf4.m5437toStringimpl(this.b.mo1098calculateTopPaddingD9Ej5fM())) + ", " + ((Object) yf4.m5437toStringimpl(this.b.mo1097calculateRightPaddingu2uoSUM(ti8Var))) + ", " + ((Object) yf4.m5437toStringimpl(this.b.mo1095calculateBottomPaddingD9Ej5fM())) + ')';
    }
}
