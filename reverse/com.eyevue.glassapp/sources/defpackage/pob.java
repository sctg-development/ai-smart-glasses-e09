package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class pob {
    public static final int b = 0;

    @dza
    public final String a;

    public pob(@dza String str) {
        this.a = str;
    }

    public static /* synthetic */ pob copy$default(pob pobVar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pobVar.a;
        }
        return pobVar.copy(str);
    }

    @dza
    public final String component1() {
        return this.a;
    }

    @dza
    public final pob copy(@dza String str) {
        return new pob(str);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pob) && t08.areEqual(this.a, ((pob) obj).a);
    }

    @dza
    public final String getKey() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @dza
    public String toString() {
        return "OpaqueKey(key=" + this.a + ')';
    }
}
