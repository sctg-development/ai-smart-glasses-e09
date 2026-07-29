package androidx.profileinstaller;

import android.content.Context;
import defpackage.kya;
import defpackage.smd;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: androidx.profileinstaller.a$a, reason: collision with other inner class name */
    @smd(api = 21)
    public static class C0178a {
        private C0178a() {
        }

        public static File a(Context context) {
            return context.getCodeCacheDir();
        }
    }

    @smd(api = 24)
    public static class b {
        private b() {
        }

        public static File a(Context context) {
            return context.createDeviceProtectedStorageContext().getCodeCacheDir();
        }
    }

    private a() {
    }

    public static boolean a(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = a(file2) && z;
        }
        return z;
    }

    public static void b(@kya Context context, @kya ProfileInstallReceiver.a aVar) {
        if (a(b.a(context))) {
            aVar.onResultReceived(14, null);
        } else {
            aVar.onResultReceived(15, null);
        }
    }
}
