package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public final class p1h implements ysh {

    @dza
    public final ysh b;

    @dza
    public final ysh c;

    public p1h(@dza ysh yshVar, @dza ysh yshVar2) {
        this.b = yshVar;
        this.c = yshVar2;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1h)) {
            return false;
        }
        p1h p1hVar = (p1h) obj;
        return t08.areEqual(p1hVar.b, this.b) && t08.areEqual(p1hVar.c, this.c);
    }

    @Override // defpackage.ysh
    public int getBottom(@dza cz3 cz3Var) {
        return Math.max(this.b.getBottom(cz3Var), this.c.getBottom(cz3Var));
    }

    @Override // defpackage.ysh
    public int getLeft(@dza cz3 cz3Var, @dza ti8 ti8Var) {
        return Math.max(this.b.getLeft(cz3Var, ti8Var), this.c.getLeft(cz3Var, ti8Var));
    }

    @Override // defpackage.ysh
    public int getRight(@dza cz3 cz3Var, @dza ti8 ti8Var) {
        return Math.max(this.b.getRight(cz3Var, ti8Var), this.c.getRight(cz3Var, ti8Var));
    }

    @Override // defpackage.ysh
    public int getTop(@dza cz3 cz3Var) {
        return Math.max(this.b.getTop(cz3Var), this.c.getTop(cz3Var));
    }

    public int hashCode() {
        return this.b.hashCode() + (this.c.hashCode() * 31);
    }

    @dza
    public String toString() {
        return '(' + this.b + " ∪ " + this.c + ')';
    }
}
