package defpackage;

import android.app.ActivityManager;
import android.os.Environment;
import com.blankj.utilcode.util.l;
import com.blankj.utilcode.util.n;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class mz1 {
    private mz1() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    @smd(api = 19)
    public static void cleanAppUserData() {
        ((ActivityManager) l.getApp().getSystemService("activity")).clearApplicationUserData();
    }

    public static boolean cleanCustomDir(String str) {
        return n.t(n.O(str));
    }

    public static boolean cleanExternalCache() {
        return "mounted".equals(Environment.getExternalStorageState()) && n.t(l.getApp().getExternalCacheDir());
    }

    public static boolean cleanInternalCache() {
        return n.t(l.getApp().getCacheDir());
    }

    public static boolean cleanInternalDbByName(String str) {
        return l.getApp().deleteDatabase(str);
    }

    public static boolean cleanInternalDbs() {
        return n.t(new File(l.getApp().getFilesDir().getParent(), "databases"));
    }

    public static boolean cleanInternalFiles() {
        return n.t(l.getApp().getFilesDir());
    }

    public static boolean cleanInternalSp() {
        return n.t(new File(l.getApp().getFilesDir().getParent(), "shared_prefs"));
    }
}
