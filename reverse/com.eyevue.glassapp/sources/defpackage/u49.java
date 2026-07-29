package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public enum u49 implements g2b {
    LOG_ENVIRONMENT_UNKNOWN(0),
    LOG_ENVIRONMENT_AUTOPUSH(1),
    LOG_ENVIRONMENT_STAGING(2),
    LOG_ENVIRONMENT_PROD(3);

    public static final /* synthetic */ qv4 m = sv4.enumEntries(values());
    public final int a;

    u49(int i) {
        this.a = i;
    }

    @dza
    public static qv4<u49> getEntries() {
        return m;
    }

    @Override // defpackage.g2b
    public int getNumber() {
        return this.a;
    }
}
