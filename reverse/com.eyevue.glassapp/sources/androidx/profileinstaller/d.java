package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import defpackage.ayh;
import defpackage.fnd;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.la4;
import defpackage.lx8;
import defpackage.smd;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final String a = "/data/misc/profiles/ref/";
    public static final String b = "/data/misc/profiles/cur/0/";
    public static final String c = "primary.prof";
    public static final String d = "profileInstalled";
    public static final String g = "ProfileVerifier";
    public static final fnd<c> e = fnd.create();
    public static final Object f = new Object();

    @l1b
    public static c h = null;

    @smd(33)
    public static class a {
        private a() {
        }

        @la4
        public static PackageInfo a(PackageManager packageManager, Context context) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    @fpd({fpd.a.LIBRARY})
    public static class b {
        public static final int e = 1;
        public final int a;
        public final int b;
        public final long c;
        public final long d;

        public b(int i, int i2, long j, long j2) {
            this.a = i;
            this.b = i2;
            this.c = j;
            this.d = j2;
        }

        public static b a(@kya File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        public void b(@kya File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.a);
                dataOutputStream.writeInt(this.b);
                dataOutputStream.writeLong(this.c);
                dataOutputStream.writeLong(this.d);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.b == bVar.b && this.c == bVar.c && this.a == bVar.a && this.d == bVar.d;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.b), Long.valueOf(this.c), Integer.valueOf(this.a), Long.valueOf(this.d));
        }
    }

    public static class c {
        public static final int d = 16;
        public static final int e = 0;
        public static final int f = 1;
        public static final int g = 2;
        public static final int h = 3;
        public static final int i = 65536;
        public static final int j = 131072;
        public static final int k = 196608;
        public static final int l = 262144;
        public final int a;
        public final boolean b;
        public final boolean c;

        @fpd({fpd.a.LIBRARY})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        public c(int i2, boolean z, boolean z2) {
            this.a = i2;
            this.c = z2;
            this.b = z;
        }

        public int getProfileInstallResultCode() {
            return this.a;
        }

        public boolean hasProfileEnqueuedForCompilation() {
            return this.c;
        }

        public boolean isCompiledWithProfile() {
            return this.b;
        }
    }

    private d() {
    }

    @kya
    @fpd({fpd.a.LIBRARY})
    @ayh
    public static c a(@kya Context context, boolean z) {
        b bVarA;
        int i;
        c cVar;
        if (!z && (cVar = h) != null) {
            return cVar;
        }
        synchronized (f) {
            if (!z) {
                try {
                    c cVar2 = h;
                    if (cVar2 != null) {
                        return cVar2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int i2 = Build.VERSION.SDK_INT;
            int i3 = 0;
            if (i2 >= 28 && i2 != 30) {
                File file = new File(new File(a, context.getPackageName()), "primary.prof");
                long length = file.length();
                boolean z2 = file.exists() && length > 0;
                File file2 = new File(new File(b, context.getPackageName()), "primary.prof");
                long length2 = file2.length();
                boolean z3 = file2.exists() && length2 > 0;
                try {
                    long packageLastUpdateTime = getPackageLastUpdateTime(context);
                    File file3 = new File(context.getFilesDir(), d);
                    if (file3.exists()) {
                        try {
                            bVarA = b.a(file3);
                        } catch (IOException unused) {
                            return setCompilationStatus(131072, z2, z3);
                        }
                    } else {
                        bVarA = null;
                    }
                    if (bVarA != null && bVarA.c == packageLastUpdateTime && (i = bVarA.b) != 2) {
                        i3 = i;
                    } else if (z2) {
                        i3 = 1;
                    } else if (z3) {
                        i3 = 2;
                    }
                    if (z && z3 && i3 != 1) {
                        i3 = 2;
                    }
                    if (bVarA != null && bVarA.b == 2 && i3 == 1 && length < bVarA.d) {
                        i3 = 3;
                    }
                    b bVar = new b(1, i3, packageLastUpdateTime, length2);
                    if (bVarA == null || !bVarA.equals(bVar)) {
                        try {
                            bVar.b(file3);
                        } catch (IOException unused2) {
                            i3 = c.k;
                        }
                    }
                    return setCompilationStatus(i3, z2, z3);
                } catch (PackageManager.NameNotFoundException unused3) {
                    return setCompilationStatus(65536, z2, z3);
                }
            }
            return setCompilationStatus(262144, false, false);
        }
    }

    @kya
    public static lx8<c> getCompilationStatusAsync() {
        return e;
    }

    private static long getPackageLastUpdateTime(Context context) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? a.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    private static c setCompilationStatus(int i, boolean z, boolean z2) {
        c cVar = new c(i, z, z2);
        h = cVar;
        e.set(cVar);
        return h;
    }

    @kya
    @ayh
    public static c writeProfileVerification(@kya Context context) {
        return a(context, false);
    }
}
