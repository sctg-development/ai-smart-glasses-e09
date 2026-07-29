package defpackage;

import android.database.sqlite.SQLiteCursor;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class sxd {

    @smd(28)
    public static class a {
        private a() {
        }

        @la4
        public static void a(SQLiteCursor sQLiteCursor, boolean z) {
            sQLiteCursor.setFillWindowForwardOnly(z);
        }
    }

    private sxd() {
    }

    public static void setFillWindowForwardOnly(@kya SQLiteCursor sQLiteCursor, boolean z) {
        if (Build.VERSION.SDK_INT >= 28) {
            a.a(sQLiteCursor, z);
        }
    }
}
