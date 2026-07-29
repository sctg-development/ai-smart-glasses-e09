package defpackage;

import android.database.Cursor;

/* JADX INFO: loaded from: classes5.dex */
public class gzd implements jv6 {
    public static final String b = "sessionToken";
    public final n0e a;

    public gzd(n0e n0eVar) {
        this.a = n0eVar;
    }

    private byte[] get(@kya String str) {
        return (byte[]) this.a.t("SELECT value FROM globals WHERE name = ?").b(str).d(new fn6() { // from class: fzd
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return gzd.lambda$get$0((Cursor) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] lambda$get$0(Cursor cursor) {
        return cursor.getBlob(0);
    }

    private void set(@kya String str, @kya byte[] bArr) {
        this.a.p("INSERT OR REPLACE INTO globals (name, value) VALUES (?, ?)", str, bArr);
    }

    @Override // defpackage.jv6
    @kya
    public ui1 getSessionsToken() {
        byte[] bArr = get(b);
        return bArr == null ? ui1.e : ui1.copyFrom(bArr);
    }

    @Override // defpackage.jv6
    public void setSessionToken(@kya ui1 ui1Var) {
        set(b, ui1Var.toByteArray());
    }
}
