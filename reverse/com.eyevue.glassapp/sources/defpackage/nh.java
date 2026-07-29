package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public final class nh implements ysh {

    @dza
    public final ysh b;

    @dza
    public final ysh c;

    public nh(@dza ysh yshVar, @dza ysh yshVar2) {
        this.b = yshVar;
        this.c = yshVar2;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nh)) {
            return false;
        }
        nh nhVar = (nh) obj;
        return t08.areEqual(nhVar.b, this.b) && t08.areEqual(nhVar.c, this.c);
    }

    @Override // defpackage.ysh
    public int getBottom(@dza cz3 cz3Var) {
        return this.b.getBottom(cz3Var) + this.c.getBottom(cz3Var);
    }

    @Override // defpackage.ysh
    public int getLeft(@dza cz3 cz3Var, @dza ti8 ti8Var) {
        return this.b.getLeft(cz3Var, ti8Var) + this.c.getLeft(cz3Var, ti8Var);
    }

    @Override // defpackage.ysh
    public int getRight(@dza cz3 cz3Var, @dza ti8 ti8Var) {
        return this.b.getRight(cz3Var, ti8Var) + this.c.getRight(cz3Var, ti8Var);
    }

    @Override // defpackage.ysh
    public int getTop(@dza cz3 cz3Var) {
        return this.b.getTop(cz3Var) + this.c.getTop(cz3Var);
    }

    public int hashCode() {
        return this.b.hashCode() + (this.c.hashCode() * 31);
    }

    @dza
    public String toString() {
        return '(' + this.b + " + " + this.c + ')';
    }
}
