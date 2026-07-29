package defpackage;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.PermissionInfo;
import android.provider.Settings;

/* JADX INFO: loaded from: classes5.dex */
public final class hs6 {
    public static final String a = "OP_GET_INSTALLED_APPS";
    public static final int b = 10022;

    public static Intent a(@kya Context context) {
        if (xbc.f()) {
            return jef.a(xbc.g() ? c8c.g(context) : null, c8c.b(context));
        }
        return c8c.b(context);
    }

    public static boolean b(@kya Activity activity) {
        if (!bw.k()) {
            return false;
        }
        if (bw.n() && isSupportGetInstalledAppsPermission(activity)) {
            return (r8c.f(activity, y6c.a) || r8c.v(activity, y6c.a)) ? false : true;
        }
        if (xbc.f() && isMiuiSupportGetInstalledAppsPermission() && xbc.g()) {
            return !c(activity);
        }
        return false;
    }

    public static boolean c(@kya Context context) {
        if (!bw.k()) {
            return true;
        }
        if (bw.n() && isSupportGetInstalledAppsPermission(context)) {
            return r8c.f(context, y6c.a);
        }
        if (xbc.f() && isMiuiSupportGetInstalledAppsPermission() && xbc.g()) {
            return r8c.e(context, a, b);
        }
        return true;
    }

    private static boolean isMiuiSupportGetInstalledAppsPermission() {
        if (!bw.k()) {
            return true;
        }
        try {
            Class.forName(AppOpsManager.class.getName()).getDeclaredField(a);
            return true;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return true;
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
            return true;
        }
    }

    @smd(api = 23)
    private static boolean isSupportGetInstalledAppsPermission(Context context) {
        try {
            PermissionInfo permissionInfo = context.getPackageManager().getPermissionInfo(y6c.a, 0);
            if (permissionInfo != null) {
                if (bw.r()) {
                    return permissionInfo.getProtection() == 1;
                }
                return (permissionInfo.protectionLevel & 15) == 1;
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "oem_installed_apps_runtime_permission_enable") == 1;
        } catch (Settings.SettingNotFoundException e2) {
            e2.printStackTrace();
            return false;
        }
    }
}
