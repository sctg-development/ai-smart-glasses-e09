package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class gee {
    public static final int c = 0;

    @dza
    public final zqh a;

    @dza
    public final zqh b;

    public gee(@dza zqh zqhVar, @dza zqh zqhVar2) {
        this.a = zqhVar;
        this.b = zqhVar2;
    }

    public static /* synthetic */ gee copy$default(gee geeVar, zqh zqhVar, zqh zqhVar2, int i, Object obj) {
        if ((i & 1) != 0) {
            zqhVar = geeVar.a;
        }
        if ((i & 2) != 0) {
            zqhVar2 = geeVar.b;
        }
        return geeVar.copy(zqhVar, zqhVar2);
    }

    @dza
    public final zqh component1() {
        return this.a;
    }

    @dza
    public final zqh component2() {
        return this.b;
    }

    @dza
    public final gee copy(@dza zqh zqhVar, @dza zqh zqhVar2) {
        return new gee(zqhVar, zqhVar2);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gee)) {
            return false;
        }
        gee geeVar = (gee) obj;
        return this.a == geeVar.a && this.b == geeVar.b;
    }

    @dza
    public final zqh getEndAffinity() {
        return this.b;
    }

    @dza
    public final zqh getStartAffinity() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @dza
    public String toString() {
        return "SelectionWedgeAffinity(startAffinity=" + this.a + ", endAffinity=" + this.b + ')';
    }

    public gee(@dza zqh zqhVar) {
        this(zqhVar, zqhVar);
    }
}
