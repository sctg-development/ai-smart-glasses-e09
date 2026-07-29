package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* JADX INFO: loaded from: classes6.dex */
public final class fe9 {
    public static final String a = Build.MANUFACTURER.toLowerCase();

    public static Intent a(Context context) {
        String str = a;
        if (str.contains("huawei")) {
            return huawei(context);
        }
        if (str.contains("xiaomi")) {
            return xiaomi(context);
        }
        if (str.contains("oppo")) {
            return oppo(context);
        }
        if (str.contains("vivo")) {
            return vivo(context);
        }
        if (str.contains(te9.c)) {
            return meizu(context);
        }
        return null;
    }

    private static Intent huawei(Context context) {
        Intent intent = new Intent();
        intent.setClassName(c8c.a, "com.huawei.permissionmanager.ui.SingleAppActivity");
        if (s8c.b(context, intent)) {
            return intent;
        }
        intent.setClassName("com.android.packageinstaller", "com.android.packageinstaller.permission.ui.ManagePermissionsActivity");
        if (s8c.b(context, intent)) {
            return intent;
        }
        intent.setClassName(c8c.a, "com.huawei.permissionmanager.ui.MainActivity");
        if (s8c.b(context, intent)) {
            return intent;
        }
        return null;
    }

    private static Intent meizu(Context context) {
        Intent intent = new Intent("com.meizu.safe.security.SHOW_APPSEC");
        intent.putExtra("packageName", context.getPackageName());
        intent.setClassName("com.meizu.safe", "com.meizu.safe.security.AppSecActivity");
        if (s8c.b(context, intent)) {
            return intent;
        }
        return null;
    }

    private static Intent oppo(Context context) {
        Intent intent = new Intent();
        intent.putExtra("packageName", context.getPackageName());
        intent.setClassName(c8c.d, "com.color.safecenter.permission.PermissionManagerActivity");
        if (s8c.b(context, intent)) {
            return intent;
        }
        intent.setClassName("com.coloros.safecenter", "com.coloros.safecenter.permission.PermissionManagerActivity");
        if (s8c.b(context, intent)) {
            return intent;
        }
        intent.setClassName("com.coloros.securitypermission", "com.coloros.securitypermission.permission.PermissionGroupsActivity");
        if (s8c.b(context, intent)) {
            return intent;
        }
        intent.setClassName("com.coloros.securitypermission", "com.coloros.securitypermission.permission.PermissionManagerActivity");
        if (s8c.b(context, intent)) {
            return intent;
        }
        intent.setClassName(c8c.c, "com.oppo.safe.permission.PermissionAppListActivity");
        if (s8c.b(context, intent)) {
            return intent;
        }
        return null;
    }

    private static Intent vivo(Context context) {
        Intent intent = new Intent();
        intent.putExtra("packagename", context.getPackageName());
        intent.setClassName(c8c.f, "com.iqoo.secure.safeguard.SoftPermissionDetailActivity");
        if (s8c.b(context, intent)) {
            return intent;
        }
        intent.setClassName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.SoftPermissionDetailActivity");
        if (s8c.b(context, intent)) {
            return intent;
        }
        intent.setClassName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.PurviewTabActivity");
        if (s8c.b(context, intent)) {
            return intent;
        }
        intent.setClassName("com.android.packageinstaller", "com.android.packageinstaller.permission.ui.ManagePermissionsActivity");
        if (s8c.b(context, intent)) {
            return intent;
        }
        intent.setClassName(c8c.f, "com.iqoo.secure.safeguard.SoftPermissionDetailActivity");
        if (s8c.b(context, intent)) {
            return intent;
        }
        return null;
    }

    private static Intent xiaomi(Context context) {
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.putExtra("extra_pkgname", context.getPackageName());
        if (s8c.b(context, intent)) {
            return intent;
        }
        intent.setPackage(c8c.b);
        if (s8c.b(context, intent)) {
            return intent;
        }
        intent.setClassName(c8c.b, "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
        if (s8c.b(context, intent)) {
            return intent;
        }
        intent.setClassName(c8c.b, "com.miui.permcenter.permissions.PermissionsEditorActivity");
        if (s8c.b(context, intent)) {
            return intent;
        }
        return null;
    }
}
