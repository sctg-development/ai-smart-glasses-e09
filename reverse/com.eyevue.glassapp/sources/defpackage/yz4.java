package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public final class yz4 implements ysh {

    @dza
    public final ysh b;

    @dza
    public final ysh c;

    public yz4(@dza ysh yshVar, @dza ysh yshVar2) {
        this.b = yshVar;
        this.c = yshVar2;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yz4)) {
            return false;
        }
        yz4 yz4Var = (yz4) obj;
        return t08.areEqual(yz4Var.b, this.b) && t08.areEqual(yz4Var.c, this.c);
    }

    @Override // defpackage.ysh
    public int getBottom(@dza cz3 cz3Var) {
        return y6d.coerceAtLeast(this.b.getBottom(cz3Var) - this.c.getBottom(cz3Var), 0);
    }

    @Override // defpackage.ysh
    public int getLeft(@dza cz3 cz3Var, @dza ti8 ti8Var) {
        return y6d.coerceAtLeast(this.b.getLeft(cz3Var, ti8Var) - this.c.getLeft(cz3Var, ti8Var), 0);
    }

    @Override // defpackage.ysh
    public int getRight(@dza cz3 cz3Var, @dza ti8 ti8Var) {
        return y6d.coerceAtLeast(this.b.getRight(cz3Var, ti8Var) - this.c.getRight(cz3Var, ti8Var), 0);
    }

    @Override // defpackage.ysh
    public int getTop(@dza cz3 cz3Var) {
        return y6d.coerceAtLeast(this.b.getTop(cz3Var) - this.c.getTop(cz3Var), 0);
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + this.c.hashCode();
    }

    @dza
    public String toString() {
        return '(' + this.b + " - " + this.c + ')';
    }
}
