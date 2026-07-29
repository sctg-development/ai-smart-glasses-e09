package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public final class ds7 implements cub {

    @dza
    public final ysh a;

    @dza
    public final cz3 b;

    public ds7(@dza ysh yshVar, @dza cz3 cz3Var) {
        this.a = yshVar;
        this.b = cz3Var;
    }

    @Override // defpackage.cub
    /* JADX INFO: renamed from: calculateBottomPadding-D9Ej5fM */
    public float mo1095calculateBottomPaddingD9Ej5fM() {
        cz3 cz3Var = this.b;
        return cz3Var.mo645toDpu2uoSUM(this.a.getBottom(cz3Var));
    }

    @Override // defpackage.cub
    /* JADX INFO: renamed from: calculateLeftPadding-u2uoSUM */
    public float mo1096calculateLeftPaddingu2uoSUM(@dza ti8 ti8Var) {
        cz3 cz3Var = this.b;
        return cz3Var.mo645toDpu2uoSUM(this.a.getLeft(cz3Var, ti8Var));
    }

    @Override // defpackage.cub
    /* JADX INFO: renamed from: calculateRightPadding-u2uoSUM */
    public float mo1097calculateRightPaddingu2uoSUM(@dza ti8 ti8Var) {
        cz3 cz3Var = this.b;
        return cz3Var.mo645toDpu2uoSUM(this.a.getRight(cz3Var, ti8Var));
    }

    @Override // defpackage.cub
    /* JADX INFO: renamed from: calculateTopPadding-D9Ej5fM */
    public float mo1098calculateTopPaddingD9Ej5fM() {
        cz3 cz3Var = this.b;
        return cz3Var.mo645toDpu2uoSUM(this.a.getTop(cz3Var));
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ds7)) {
            return false;
        }
        ds7 ds7Var = (ds7) obj;
        return t08.areEqual(this.a, ds7Var.a) && t08.areEqual(this.b, ds7Var.b);
    }

    @dza
    public final ysh getInsets() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @dza
    public String toString() {
        return "InsetsPaddingValues(insets=" + this.a + ", density=" + this.b + ')';
    }
}
