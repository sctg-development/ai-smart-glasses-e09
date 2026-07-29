package defpackage;

import android.database.CursorWindow;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class na3 {

    @smd(28)
    public static class a {
        private a() {
        }

        @la4
        public static CursorWindow a(String str, long j) {
            return new CursorWindow(str, j);
        }
    }

    private na3() {
    }

    @kya
    public static CursorWindow create(@l1b String str, long j) {
        return Build.VERSION.SDK_INT >= 28 ? a.a(str, j) : new CursorWindow(str);
    }
}
