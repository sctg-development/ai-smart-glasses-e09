package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public final class f1d {

    @dza
    public final String a;

    @dza
    public final String b;

    public f1d(@dza String str, @dza String str2) {
        t08.checkNotNullParameter(str, "name");
        t08.checkNotNullParameter(str2, "id");
        this.a = str;
        this.b = str2;
    }

    public static /* synthetic */ f1d copy$default(f1d f1dVar, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = f1dVar.a;
        }
        if ((i & 2) != 0) {
            str2 = f1dVar.b;
        }
        return f1dVar.copy(str, str2);
    }

    @dza
    public final String component1() {
        return this.a;
    }

    @dza
    public final String component2() {
        return this.b;
    }

    @dza
    public final f1d copy(@dza String str, @dza String str2) {
        t08.checkNotNullParameter(str, "name");
        t08.checkNotNullParameter(str2, "id");
        return new f1d(str, str2);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1d)) {
            return false;
        }
        f1d f1dVar = (f1d) obj;
        return t08.areEqual(this.a, f1dVar.a) && t08.areEqual(this.b, f1dVar.b);
    }

    @dza
    public final String getId() {
        return this.b;
    }

    @dza
    public final String getName() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @dza
    public String toString() {
        return "PublicKeyCredentialRpEntity(name=" + this.a + ", id=" + this.b + ')';
    }
}
