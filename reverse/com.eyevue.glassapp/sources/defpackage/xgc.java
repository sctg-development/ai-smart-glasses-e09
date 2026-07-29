package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class xgc {
    public static final int c = 0;

    @k1b
    public final ogc a;

    @k1b
    public final kgc b;

    public /* synthetic */ xgc(int i, oo3 oo3Var) {
        this(i);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xgc)) {
            return false;
        }
        xgc xgcVar = (xgc) obj;
        return t08.areEqual(this.b, xgcVar.b) && t08.areEqual(this.a, xgcVar.a);
    }

    @k1b
    public final kgc getParagraphStyle() {
        return this.b;
    }

    @k1b
    public final ogc getSpanStyle() {
        return this.a;
    }

    public int hashCode() {
        ogc ogcVar = this.a;
        int iHashCode = (ogcVar != null ? ogcVar.hashCode() : 0) * 31;
        kgc kgcVar = this.b;
        return iHashCode + (kgcVar != null ? kgcVar.hashCode() : 0);
    }

    @dza
    public String toString() {
        return "PlatformTextStyle(spanStyle=" + this.a + ", paragraphSyle=" + this.b + ')';
    }

    public xgc(@k1b ogc ogcVar, @k1b kgc kgcVar) {
        this.a = ogcVar;
        this.b = kgcVar;
    }

    public /* synthetic */ xgc(boolean z, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? false : z);
    }

    public xgc(boolean z) {
        this((ogc) null, new kgc(z));
    }

    private xgc(int i) {
        this((ogc) null, new kgc(i, (oo3) null));
    }
}
