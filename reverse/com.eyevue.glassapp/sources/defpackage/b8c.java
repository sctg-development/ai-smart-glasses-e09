package defpackage;

import android.content.pm.PermissionInfo;
import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class b8c {

    @smd(28)
    public static class a {
        private a() {
        }

        @la4
        public static int a(PermissionInfo permissionInfo) {
            return permissionInfo.getProtection();
        }

        @la4
        public static int b(PermissionInfo permissionInfo) {
            return permissionInfo.getProtectionFlags();
        }
    }

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    @nrf({"UniqueConstants"})
    public @interface c {
    }

    private b8c() {
    }

    @nrf({"WrongConstant"})
    public static int getProtection(@kya PermissionInfo permissionInfo) {
        return Build.VERSION.SDK_INT >= 28 ? a.a(permissionInfo) : permissionInfo.protectionLevel & 15;
    }

    @nrf({"WrongConstant"})
    public static int getProtectionFlags(@kya PermissionInfo permissionInfo) {
        return Build.VERSION.SDK_INT >= 28 ? a.b(permissionInfo) : permissionInfo.protectionLevel & (-16);
    }
}
