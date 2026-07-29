package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class d89 {
    public final long a;
    public final long b;

    public d89(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final long component1() {
        return getFirst();
    }

    public final long component2() {
        return getSecond();
    }

    public boolean equals(@k1b Object obj) {
        if (!(obj instanceof d89)) {
            return false;
        }
        d89 d89Var = (d89) obj;
        return d89Var.a == this.a && d89Var.b == this.b;
    }

    public final long getFirst() {
        return this.a;
    }

    public final long getSecond() {
        return this.b;
    }

    public int hashCode() {
        return Long.hashCode(this.a) ^ Long.hashCode(this.b);
    }

    @dza
    public String toString() {
        return '(' + this.a + ", " + this.b + ')';
    }
}
