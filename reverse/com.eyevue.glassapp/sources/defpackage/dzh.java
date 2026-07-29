package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public enum dzh {
    OBJ('{', '}'),
    LIST(g2.k, g2.l),
    MAP('{', '}'),
    POLY_OBJ(g2.k, g2.l);

    public static final /* synthetic */ qv4 C = sv4.enumEntries(values());

    @cb8
    public final char a;

    @cb8
    public final char b;

    dzh(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @dza
    public static qv4<dzh> getEntries() {
        return C;
    }
}
