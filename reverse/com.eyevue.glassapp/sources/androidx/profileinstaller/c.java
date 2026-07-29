package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.util.Log;
import defpackage.ayh;
import defpackage.fpd;
import defpackage.j63;
import defpackage.kya;
import defpackage.l1b;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class c {
    public static final int A = 14;
    public static final int B = 15;
    public static final int C = 16;
    public static final String a = "ProfileInstaller";
    public static final String b = "/data/misc/profiles/cur/0";
    public static final String c = "primary.prof";
    public static final String d = "dexopt/baseline.prof";
    public static final String e = "dexopt/baseline.profm";
    public static final String f = "profileinstaller_profileWrittenFor_lastUpdateTime.dat";
    public static final d g = new a();

    @kya
    public static final d h = new b();
    public static final int i = 1;
    public static final int j = 2;
    public static final int k = 3;
    public static final int l = 4;
    public static final int m = 5;
    public static final int n = 1;
    public static final int o = 2;
    public static final int p = 3;
    public static final int q = 4;
    public static final int r = 5;
    public static final int s = 6;
    public static final int t = 7;
    public static final int u = 8;
    public static final int v = 9;
    public static final int w = 10;
    public static final int x = 11;
    public static final int y = 12;
    public static final int z = 13;

    public class a implements d {
        @Override // androidx.profileinstaller.c.d
        public void onDiagnosticReceived(int i, @l1b Object obj) {
        }

        @Override // androidx.profileinstaller.c.d
        public void onResultReceived(int i, @l1b Object obj) {
        }
    }

    public class b implements d {
        public static final String a = "ProfileInstaller";

        @Override // androidx.profileinstaller.c.d
        public void onDiagnosticReceived(int i, @l1b Object obj) {
        }

        @Override // androidx.profileinstaller.c.d
        public void onResultReceived(int i, @l1b Object obj) {
            String str;
            switch (i) {
                case 1:
                    str = "RESULT_INSTALL_SUCCESS";
                    break;
                case 2:
                    str = "RESULT_ALREADY_INSTALLED";
                    break;
                case 3:
                    str = "RESULT_UNSUPPORTED_ART_VERSION";
                    break;
                case 4:
                    str = "RESULT_NOT_WRITABLE";
                    break;
                case 5:
                    str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                    break;
                case 6:
                    str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                    break;
                case 7:
                    str = "RESULT_IO_EXCEPTION";
                    break;
                case 8:
                    str = "RESULT_PARSE_EXCEPTION";
                    break;
                case 9:
                default:
                    str = "";
                    break;
                case 10:
                    str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                    break;
                case 11:
                    str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                    break;
            }
            if (i == 6 || i == 7 || i == 8) {
                Log.e("ProfileInstaller", str, (Throwable) obj);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.c$c, reason: collision with other inner class name */
    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0179c {
    }

    public interface d {
        void onDiagnosticReceived(int i, @l1b Object obj);

        void onResultReceived(int i, @l1b Object obj);
    }

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    private c() {
    }

    @fpd({fpd.a.LIBRARY})
    public static boolean c(@kya File file) {
        return new File(file, f).delete();
    }

    @ayh
    public static void d(@kya Context context, @kya Executor executor, @kya d dVar) {
        c(context.getFilesDir());
        h(executor, dVar, 11, null);
    }

    public static void e(@kya Executor executor, @kya final d dVar, final int i2, @l1b final Object obj) {
        executor.execute(new Runnable() { // from class: cwc
            @Override // java.lang.Runnable
            public final void run() {
                dVar.onDiagnosticReceived(i2, obj);
            }
        });
    }

    @fpd({fpd.a.LIBRARY})
    @ayh
    public static boolean f(PackageInfo packageInfo, File file, d dVar) {
        File file2 = new File(file, f);
        if (!file2.exists()) {
            return false;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file2));
            try {
                long j2 = dataInputStream.readLong();
                dataInputStream.close();
                boolean z2 = j2 == packageInfo.lastUpdateTime;
                if (z2) {
                    dVar.onResultReceived(2, null);
                }
                return z2;
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    @fpd({fpd.a.LIBRARY})
    public static void g(@kya PackageInfo packageInfo, @kya File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, f)));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    public static void h(@kya Executor executor, @kya final d dVar, final int i2, @l1b final Object obj) {
        executor.execute(new Runnable() { // from class: bwc
            @Override // java.lang.Runnable
            public final void run() {
                dVar.onResultReceived(i2, obj);
            }
        });
    }

    @ayh
    public static void i(@kya Context context, @kya Executor executor, @kya d dVar, boolean z2) {
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        boolean z3 = false;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z2 && f(packageInfo, filesDir, dVar)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Skipping profile installation for ");
                sb.append(context.getPackageName());
                androidx.profileinstaller.d.a(context, false);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Installing profile for ");
            sb2.append(context.getPackageName());
            if (transcodeAndWrite(assets, packageName, packageInfo, filesDir, name, executor, dVar) && z2) {
                z3 = true;
            }
            androidx.profileinstaller.d.a(context, z3);
        } catch (PackageManager.NameNotFoundException e2) {
            dVar.onResultReceived(7, e2);
            androidx.profileinstaller.d.a(context, false);
        }
    }

    @ayh
    public static void j(@kya Context context, @kya Executor executor, @kya d dVar) {
        try {
            g(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
            h(executor, dVar, 10, null);
        } catch (PackageManager.NameNotFoundException e2) {
            h(executor, dVar, 7, e2);
        }
    }

    private static boolean transcodeAndWrite(@kya AssetManager assetManager, @kya String str, @kya PackageInfo packageInfo, @kya File file, @kya String str2, @kya Executor executor, @kya d dVar) {
        androidx.profileinstaller.b bVar = new androidx.profileinstaller.b(assetManager, executor, dVar, str2, d, e, new File(new File(b, str), "primary.prof"));
        if (!bVar.deviceAllowsProfileInstallerAotWrites()) {
            return false;
        }
        boolean zWrite = bVar.read().transcodeIfNeeded().write();
        if (zWrite) {
            g(packageInfo, file);
        }
        return zWrite;
    }

    @ayh
    public static void writeProfile(@kya Context context) {
        writeProfile(context, new j63(), g);
    }

    @ayh
    public static void writeProfile(@kya Context context, @kya Executor executor, @kya d dVar) {
        i(context, executor, dVar, false);
    }
}
