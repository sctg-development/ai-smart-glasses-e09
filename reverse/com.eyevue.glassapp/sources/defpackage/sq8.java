package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class sq8 {

    @dza
    public final ch a;

    @dza
    public final String b;

    public sq8(@dza ch chVar, @dza String str) {
        t08.checkNotNullParameter(chVar, "buyer");
        t08.checkNotNullParameter(str, "name");
        this.a = chVar;
        this.b = str;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sq8)) {
            return false;
        }
        sq8 sq8Var = (sq8) obj;
        return t08.areEqual(this.a, sq8Var.a) && t08.areEqual(this.b, sq8Var.b);
    }

    @dza
    public final ch getBuyer() {
        return this.a;
    }

    @dza
    public final String getName() {
        return this.b;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @dza
    public String toString() {
        return "LeaveCustomAudience: buyer=" + this.a + ", name=" + this.b;
    }
}
