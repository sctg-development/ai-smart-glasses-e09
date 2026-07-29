package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class ih3 {
    public final hh3 a;
    public final String b;
    public final String c;
    public final boolean d;

    public ih3(hh3 hh3Var, String str, String str2, boolean z) {
        this.a = hh3Var;
        this.b = str;
        this.c = str2;
        this.d = z;
    }

    public hh3 getDatabaseId() {
        return this.a;
    }

    public String getHost() {
        return this.c;
    }

    public String getPersistenceKey() {
        return this.b;
    }

    public boolean isSslEnabled() {
        return this.d;
    }

    public String toString() {
        return "DatabaseInfo(databaseId:" + this.a + " host:" + this.c + wja.d;
    }
}
