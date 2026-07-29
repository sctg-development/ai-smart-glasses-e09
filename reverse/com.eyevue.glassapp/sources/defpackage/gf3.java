package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public enum gf3 implements g2b {
    COLLECTION_UNKNOWN(0),
    COLLECTION_SDK_NOT_INSTALLED(1),
    COLLECTION_ENABLED(2),
    COLLECTION_DISABLED(3),
    COLLECTION_DISABLED_REMOTE(4),
    COLLECTION_SAMPLED(5);

    public static final /* synthetic */ qv4 F = sv4.enumEntries(values());
    public final int a;

    gf3(int i) {
        this.a = i;
    }

    @dza
    public static qv4<gf3> getEntries() {
        return F;
    }

    @Override // defpackage.g2b
    public int getNumber() {
        return this.a;
    }
}
