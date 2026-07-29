package defpackage;

import android.os.Environment;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class kw4 {

    @Deprecated
    public static final String a = "unknown";

    @smd(21)
    public static class a {
        private a() {
        }

        @la4
        public static String a(File file) {
            return Environment.getExternalStorageState(file);
        }
    }

    private kw4() {
    }

    @kya
    public static String getStorageState(@kya File file) {
        return a.a(file);
    }
}
