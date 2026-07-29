package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class kn5 {

    @k1b
    public final String a;

    @k1b
    public final String b;

    public kn5(@k1b String str, @k1b String str2) {
        this.a = str;
        this.b = str2;
    }

    public static /* synthetic */ kn5 copy$default(kn5 kn5Var, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kn5Var.a;
        }
        if ((i & 2) != 0) {
            str2 = kn5Var.b;
        }
        return kn5Var.copy(str, str2);
    }

    @k1b
    public final String component1() {
        return this.a;
    }

    @k1b
    public final String component2() {
        return this.b;
    }

    @dza
    public final kn5 copy(@k1b String str, @k1b String str2) {
        return new kn5(str, str2);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kn5)) {
            return false;
        }
        kn5 kn5Var = (kn5) obj;
        return t08.areEqual(this.a, kn5Var.a) && t08.areEqual(this.b, kn5Var.b);
    }

    @k1b
    public final String getAuthToken() {
        return this.b;
    }

    @k1b
    public final String getFid() {
        return this.a;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @dza
    public String toString() {
        return "FirebaseInstallationId(fid=" + this.a + ", authToken=" + this.b + ')';
    }
}
