package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class c8c {
    public static final String a = "com.huawei.systemmanager";
    public static final String b = "com.miui.securitycenter";
    public static final String c = "com.oppo.safe";
    public static final String d = "com.color.safecenter";
    public static final String e = "com.oplus.safecenter";
    public static final String f = "com.iqoo.secure";

    @kya
    public static Intent a() {
        return new Intent("android.settings.SETTINGS");
    }

    @kya
    public static Intent b(@kya Context context) {
        return c(context, null);
    }

    @kya
    public static Intent c(@kya Context context, @l1b List<String> list) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(r8c.m(context));
        if (list != null && !list.isEmpty() && xbc.b()) {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("permissionList", list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
            intent.putExtras(bundle);
            intent.putExtra("isGetPermission", true);
        }
        if (r8c.a(context, intent)) {
            return intent;
        }
        Intent intent2 = new Intent("android.settings.APPLICATION_SETTINGS");
        if (r8c.a(context, intent2)) {
            return intent2;
        }
        Intent intent3 = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
        return r8c.a(context, intent3) ? intent3 : a();
    }

    @l1b
    public static Intent d(Context context) {
        Intent intent = new Intent("com.oppo.safe.permission.PermissionTopActivity");
        Intent intentK = k(context);
        if (!r8c.a(context, intent)) {
            intent = null;
        }
        return r8c.a(context, intentK) ? jef.a(intent, intentK) : intent;
    }

    @l1b
    public static Intent e(Context context) {
        Intent intent = new Intent();
        intent.setClassName(a, "com.huawei.systemmanager.addviewmonitor.AddViewMonitorActivity");
        Intent intent2 = new Intent();
        intent2.setClassName(a, "com.huawei.notificationmanager.ui.NotificationManagmentActivity");
        Intent intentF = f(context);
        String strA = xbc.a();
        if (strA == null) {
            strA = "";
        }
        if (strA.startsWith("3.0")) {
            if (!r8c.a(context, intent2)) {
                intent2 = null;
            }
            if (r8c.a(context, intent)) {
                intent2 = jef.a(intent2, intent);
            }
        } else {
            if (!r8c.a(context, intent)) {
                intent = null;
            }
            intent2 = r8c.a(context, intent2) ? jef.a(intent, intent2) : intent;
        }
        return r8c.a(context, intentF) ? jef.a(intent2, intentF) : intent2;
    }

    @l1b
    public static Intent f(Context context) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(a);
        if (r8c.a(context, launchIntentForPackage)) {
            return launchIntentForPackage;
        }
        return null;
    }

    @l1b
    public static Intent g(Context context) {
        Intent intentPutExtra = new Intent().setAction("miui.intent.action.APP_PERM_EDITOR").putExtra("extra_pkgname", context.getPackageName());
        Intent intentO = o(context);
        if (!r8c.a(context, intentPutExtra)) {
            intentPutExtra = null;
        }
        return r8c.a(context, intentO) ? jef.a(intentPutExtra, intentO) : intentPutExtra;
    }

    @l1b
    public static Intent h(Context context) {
        return g(context);
    }

    @l1b
    public static Intent i(Context context) {
        Intent intent = new Intent();
        intent.setClassName("com.android.settings", "com.android.settings.Settings$AppOpsDetailsActivity");
        Bundle bundle = new Bundle();
        bundle.putString(ot.l, context.getPackageName());
        intent.putExtra(":settings:show_fragment_args", bundle);
        intent.setData(r8c.m(context));
        if (r8c.a(context, intent)) {
            return intent;
        }
        return null;
    }

    @l1b
    public static Intent j(Context context) {
        return i(context);
    }

    @l1b
    public static Intent k(Context context) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(c);
        if (r8c.a(context, launchIntentForPackage)) {
            return launchIntentForPackage;
        }
        Intent launchIntentForPackage2 = context.getPackageManager().getLaunchIntentForPackage(d);
        if (r8c.a(context, launchIntentForPackage2)) {
            return launchIntentForPackage2;
        }
        Intent launchIntentForPackage3 = context.getPackageManager().getLaunchIntentForPackage(e);
        if (r8c.a(context, launchIntentForPackage3)) {
            return launchIntentForPackage3;
        }
        return null;
    }

    @l1b
    public static Intent l(Context context) {
        Intent intent = new Intent("permission.intent.action.softPermissionDetail");
        intent.putExtra("packagename", context.getPackageName());
        if (r8c.a(context, intent)) {
            return intent;
        }
        return null;
    }

    @l1b
    public static Intent m(Context context) {
        Intent intentN = n(context);
        if (r8c.a(context, intentN)) {
            return intentN;
        }
        return null;
    }

    @l1b
    public static Intent n(Context context) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(f);
        if (r8c.a(context, launchIntentForPackage)) {
            return launchIntentForPackage;
        }
        return null;
    }

    @l1b
    public static Intent o(Context context) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(b);
        if (r8c.a(context, launchIntentForPackage)) {
            return launchIntentForPackage;
        }
        return null;
    }
}
