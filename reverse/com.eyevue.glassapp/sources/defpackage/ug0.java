package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public final class ug0 {

    @dza
    public final String a;

    @dza
    public final String b;
    public final boolean c;

    @dza
    public final String d;

    public ug0(@dza String str, @dza String str2, boolean z, @dza String str3) {
        t08.checkNotNullParameter(str, "authenticatorAttachment");
        t08.checkNotNullParameter(str2, "residentKey");
        t08.checkNotNullParameter(str3, "userVerification");
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = str3;
    }

    public static /* synthetic */ ug0 copy$default(ug0 ug0Var, String str, String str2, boolean z, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ug0Var.a;
        }
        if ((i & 2) != 0) {
            str2 = ug0Var.b;
        }
        if ((i & 4) != 0) {
            z = ug0Var.c;
        }
        if ((i & 8) != 0) {
            str3 = ug0Var.d;
        }
        return ug0Var.copy(str, str2, z, str3);
    }

    @dza
    public final String component1() {
        return this.a;
    }

    @dza
    public final String component2() {
        return this.b;
    }

    public final boolean component3() {
        return this.c;
    }

    @dza
    public final String component4() {
        return this.d;
    }

    @dza
    public final ug0 copy(@dza String str, @dza String str2, boolean z, @dza String str3) {
        t08.checkNotNullParameter(str, "authenticatorAttachment");
        t08.checkNotNullParameter(str2, "residentKey");
        t08.checkNotNullParameter(str3, "userVerification");
        return new ug0(str, str2, z, str3);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ug0)) {
            return false;
        }
        ug0 ug0Var = (ug0) obj;
        return t08.areEqual(this.a, ug0Var.a) && t08.areEqual(this.b, ug0Var.b) && this.c == ug0Var.c && t08.areEqual(this.d, ug0Var.d);
    }

    @dza
    public final String getAuthenticatorAttachment() {
        return this.a;
    }

    public final boolean getRequireResidentKey() {
        return this.c;
    }

    @dza
    public final String getResidentKey() {
        return this.b;
    }

    @dza
    public final String getUserVerification() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        boolean z = this.c;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode + r1) * 31) + this.d.hashCode();
    }

    @dza
    public String toString() {
        return "AuthenticatorSelectionCriteria(authenticatorAttachment=" + this.a + ", residentKey=" + this.b + ", requireResidentKey=" + this.c + ", userVerification=" + this.d + ')';
    }

    public /* synthetic */ ug0(String str, String str2, boolean z, String str3, int i, oo3 oo3Var) {
        this(str, str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? "preferred" : str3);
    }
}
