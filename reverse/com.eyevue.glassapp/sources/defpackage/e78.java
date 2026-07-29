package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class e78 {

    @dza
    public final ra3 a;

    public e78(@dza ra3 ra3Var) {
        t08.checkNotNullParameter(ra3Var, "customAudience");
        this.a = ra3Var;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e78) {
            return t08.areEqual(this.a, ((e78) obj).a);
        }
        return false;
    }

    @dza
    public final ra3 getCustomAudience() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @dza
    public String toString() {
        return "JoinCustomAudience: customAudience=" + this.a;
    }
}
