package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class t23 implements bne {
    public final df3 a;
    public final s23 b;

    public t23(df3 df3Var, mi5 mi5Var) {
        this.a = df3Var;
        this.b = new s23(mi5Var);
    }

    @l1b
    public String getAppQualitySessionId(@kya String str) {
        return this.b.getAppQualitySessionId(str);
    }

    @Override // defpackage.bne
    @kya
    public bne.a getSessionSubscriberName() {
        return bne.a.CRASHLYTICS;
    }

    @Override // defpackage.bne
    public boolean isDataCollectionEnabled() {
        return this.a.isAutomaticDataCollectionEnabled();
    }

    @Override // defpackage.bne
    public void onSessionChanged(@kya bne.b bVar) {
        w59.getLogger().d("App Quality Sessions session changed: " + bVar);
        this.b.rotateAppQualitySessionId(bVar.getSessionId());
    }

    public void setSessionId(@l1b String str) {
        this.b.rotateSessionId(str);
    }
}
