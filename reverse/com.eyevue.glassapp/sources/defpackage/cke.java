package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class cke<ReqT, RespT> extends xke.c<ReqT, RespT> {
    public final hea<ReqT, RespT> a;
    public final cc0 b;
    public final String c;

    public cke(hea<ReqT, RespT> heaVar, cc0 cc0Var, @i1b String str) {
        this.a = heaVar;
        this.b = cc0Var;
        this.c = str;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof cke)) {
            return false;
        }
        cke ckeVar = (cke) obj;
        return v3b.equal(this.a, ckeVar.a) && v3b.equal(this.b, ckeVar.b) && v3b.equal(this.c, ckeVar.c);
    }

    @Override // xke.c
    public cc0 getAttributes() {
        return this.b;
    }

    @Override // xke.c
    @i1b
    public String getAuthority() {
        return this.c;
    }

    @Override // xke.c
    public hea<ReqT, RespT> getMethodDescriptor() {
        return this.a;
    }

    public int hashCode() {
        return v3b.hashCode(this.a, this.b, this.c);
    }
}
