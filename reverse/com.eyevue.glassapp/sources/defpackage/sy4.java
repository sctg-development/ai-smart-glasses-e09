package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public enum sy4 implements g2b {
    EVENT_TYPE_UNKNOWN(0),
    SESSION_START(1);

    public static final /* synthetic */ qv4 e = sv4.enumEntries(values());
    public final int a;

    sy4(int i) {
        this.a = i;
    }

    @dza
    public static qv4<sy4> getEntries() {
        return e;
    }

    @Override // defpackage.g2b
    public int getNumber() {
        return this.a;
    }
}
