package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class um2 extends ds1 {
    public final ds1 a;
    public final zl1 b;

    private um2(ds1 ds1Var, zl1 zl1Var) {
        this.a = (ds1) bqc.checkNotNull(ds1Var, "channelCreds");
        this.b = (zl1) bqc.checkNotNull(zl1Var, "callCreds");
    }

    public static ds1 create(ds1 ds1Var, zl1 zl1Var) {
        return new um2(ds1Var, zl1Var);
    }

    public zl1 getCallCredentials() {
        return this.b;
    }

    public ds1 getChannelCredentials() {
        return this.a;
    }

    @Override // defpackage.ds1
    public ds1 withoutBearerTokens() {
        return this.a.withoutBearerTokens();
    }
}
