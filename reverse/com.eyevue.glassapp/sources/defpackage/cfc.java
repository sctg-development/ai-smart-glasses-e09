package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cfc implements htb {

    @dza
    public final jy9 a;

    @dza
    public final b99 b;

    public cfc(@dza jy9 jy9Var, @dza b99 b99Var) {
        this.a = jy9Var;
        this.b = b99Var;
    }

    public static /* synthetic */ cfc copy$default(cfc cfcVar, jy9 jy9Var, b99 b99Var, int i, Object obj) {
        if ((i & 1) != 0) {
            jy9Var = cfcVar.a;
        }
        if ((i & 2) != 0) {
            b99Var = cfcVar.b;
        }
        return cfcVar.copy(jy9Var, b99Var);
    }

    @dza
    public final jy9 component1() {
        return this.a;
    }

    @dza
    public final b99 component2() {
        return this.b;
    }

    @dza
    public final cfc copy(@dza jy9 jy9Var, @dza b99 b99Var) {
        return new cfc(jy9Var, b99Var);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cfc)) {
            return false;
        }
        cfc cfcVar = (cfc) obj;
        return t08.areEqual(this.a, cfcVar.a) && t08.areEqual(this.b, cfcVar.b);
    }

    @dza
    public final b99 getPlaceable() {
        return this.b;
    }

    @dza
    public final jy9 getResult() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @Override // defpackage.htb
    public boolean isValidOwnerScope() {
        return this.b.getCoordinates().isAttached();
    }

    @dza
    public String toString() {
        return "PlaceableResult(result=" + this.a + ", placeable=" + this.b + ')';
    }
}
