package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ye {

    @dza
    public final String a;
    public final boolean b;

    public ye(@dza String str, boolean z) {
        t08.checkNotNullParameter(str, "adId");
        this.a = str;
        this.b = z;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ye)) {
            return false;
        }
        ye yeVar = (ye) obj;
        return t08.areEqual(this.a, yeVar.a) && this.b == yeVar.b;
    }

    @dza
    public final String getAdId() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + Boolean.hashCode(this.b);
    }

    public final boolean isLimitAdTrackingEnabled() {
        return this.b;
    }

    @dza
    public String toString() {
        return "AdId: adId=" + this.a + ", isLimitAdTrackingEnabled=" + this.b;
    }

    public /* synthetic */ ye(String str, boolean z, int i, oo3 oo3Var) {
        this(str, (i & 2) != 0 ? false : z);
    }
}
