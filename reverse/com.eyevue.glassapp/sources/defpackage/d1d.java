package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public final class d1d {

    @dza
    public final String a;
    public final long b;

    public d1d(@dza String str, long j) {
        t08.checkNotNullParameter(str, "type");
        this.a = str;
        this.b = j;
    }

    public static /* synthetic */ d1d copy$default(d1d d1dVar, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = d1dVar.a;
        }
        if ((i & 2) != 0) {
            j = d1dVar.b;
        }
        return d1dVar.copy(str, j);
    }

    @dza
    public final String component1() {
        return this.a;
    }

    public final long component2() {
        return this.b;
    }

    @dza
    public final d1d copy(@dza String str, long j) {
        t08.checkNotNullParameter(str, "type");
        return new d1d(str, j);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1d)) {
            return false;
        }
        d1d d1dVar = (d1d) obj;
        return t08.areEqual(this.a, d1dVar.a) && this.b == d1dVar.b;
    }

    public final long getAlg() {
        return this.b;
    }

    @dza
    public final String getType() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + Long.hashCode(this.b);
    }

    @dza
    public String toString() {
        return "PublicKeyCredentialParameters(type=" + this.a + ", alg=" + this.b + ')';
    }
}
