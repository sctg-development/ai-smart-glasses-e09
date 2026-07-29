package defpackage;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.provider.Settings;

/* JADX INFO: loaded from: classes5.dex */
@smd(api = 23)
public class j7c extends i7c {
    private static Intent getIgnoreBatteryPermissionIntent(@kya Context context) {
        Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
        intent.setData(r8c.m(context));
        if (!r8c.a(context, intent)) {
            intent = new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
        }
        return !r8c.a(context, intent) ? c8c.b(context) : intent;
    }

    private static Intent getNotDisturbPermissionIntent(@kya Context context) {
        Intent intent;
        if (bw.c()) {
            intent = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_DETAIL_SETTINGS");
            intent.setData(r8c.m(context));
            if (xbc.d() || xbc.e()) {
                intent = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
            }
        } else {
            intent = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
        }
        return !r8c.a(context, intent) ? c8c.b(context) : intent;
    }

    private static Intent getSettingPermissionIntent(@kya Context context) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(r8c.m(context));
        return !r8c.a(context, intent) ? c8c.b(context) : intent;
    }

    private static boolean isGrantedIgnoreBatteryPermission(@kya Context context) {
        return ((PowerManager) context.getSystemService(PowerManager.class)).isIgnoringBatteryOptimizations(context.getPackageName());
    }

    private static boolean isGrantedNotDisturbPermission(@kya Context context) {
        return ((NotificationManager) context.getSystemService(NotificationManager.class)).isNotificationPolicyAccessGranted();
    }

    private static boolean isGrantedSettingPermission(@kya Context context) {
        if (bw.n()) {
            return Settings.System.canWrite(context);
        }
        return true;
    }

    @Override // defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public Intent getPermissionIntent(@kya Context context, @kya String str) {
        if (r8c.i(str, y6c.g)) {
            return getSettingPermissionIntent(context);
        }
        if (r8c.i(str, y6c.i)) {
            return getNotDisturbPermissionIntent(context);
        }
        return r8c.i(str, y6c.h) ? getIgnoreBatteryPermissionIntent(context) : super.getPermissionIntent(context, str);
    }

    @Override // defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public boolean isDoNotAskAgainPermission(@kya Activity activity, @kya String str) {
        if (y6c.b(str) > bw.a()) {
            if (r8c.i(str, y6c.n)) {
                return false;
            }
            if (r8c.i(str, y6c.o)) {
                return super.isDoNotAskAgainPermission(activity, str);
            }
            if (r8c.i(str, y6c.p)) {
                return (r8c.f(activity, y6c.H) || r8c.v(activity, y6c.H)) ? false : true;
            }
            if (r8c.i(str, y6c.q)) {
                return (r8c.f(activity, y6c.V) || r8c.v(activity, y6c.V)) ? false : true;
            }
            if (r8c.h(new String[]{y6c.r, y6c.s, y6c.t}, str)) {
                return (r8c.f(activity, y6c.D) || r8c.v(activity, y6c.D)) ? false : true;
            }
            if (r8c.i(str, y6c.u)) {
                return (r8c.f(activity, y6c.H) || r8c.v(activity, y6c.H)) ? false : true;
            }
            if (r8c.h(new String[]{y6c.v, y6c.w}, str)) {
                return false;
            }
            if (r8c.i(str, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                return (r8c.f(activity, y6c.H) || r8c.v(activity, y6c.H)) ? false : true;
            }
            if (r8c.i(str, y6c.y)) {
                return false;
            }
            if (r8c.i(str, y6c.z)) {
                return (r8c.f(activity, y6c.D) || r8c.v(activity, y6c.D)) ? false : true;
            }
            if (r8c.i(str, y6c.A) || r8c.i(str, y6c.C)) {
                return false;
            }
            if (r8c.i(str, y6c.B)) {
                return (r8c.f(activity, y6c.O) || r8c.v(activity, y6c.O)) ? false : true;
            }
        }
        if (r8c.h(new String[]{y6c.a, y6c.o}, str)) {
            return super.isDoNotAskAgainPermission(activity, str);
        }
        if (y6c.e(str)) {
            return false;
        }
        return (r8c.f(activity, str) || r8c.v(activity, str)) ? false : true;
    }

    @Override // defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public boolean isGrantedPermission(@kya Context context, @kya String str) {
        if (y6c.b(str) > bw.a()) {
            if (r8c.i(str, y6c.n)) {
                return true;
            }
            if (r8c.i(str, y6c.o)) {
                return super.isGrantedPermission(context, str);
            }
            if (r8c.i(str, y6c.p)) {
                return r8c.f(context, y6c.H);
            }
            if (r8c.i(str, y6c.q)) {
                return r8c.f(context, y6c.V);
            }
            if (r8c.h(new String[]{y6c.r, y6c.s, y6c.t}, str)) {
                return r8c.f(context, y6c.D);
            }
            if (r8c.i(str, y6c.u)) {
                return r8c.f(context, y6c.H);
            }
            if (r8c.h(new String[]{y6c.v, y6c.w}, str)) {
                return true;
            }
            if (r8c.i(str, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
                return r8c.f(context, y6c.D) && r8c.f(context, y6c.E);
            }
            if (r8c.i(str, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                return r8c.f(context, y6c.H);
            }
            if (r8c.i(str, y6c.y)) {
                return true;
            }
            if (r8c.i(str, y6c.z)) {
                return r8c.f(context, y6c.D);
            }
            if (r8c.i(str, y6c.A) || r8c.i(str, y6c.C)) {
                return true;
            }
            if (r8c.i(str, y6c.B)) {
                return r8c.f(context, y6c.O);
            }
        }
        if (r8c.h(new String[]{y6c.a, y6c.o}, str)) {
            return super.isGrantedPermission(context, str);
        }
        if (!y6c.e(str)) {
            return r8c.f(context, str);
        }
        if (r8c.i(str, y6c.g)) {
            return isGrantedSettingPermission(context);
        }
        if (r8c.i(str, y6c.i)) {
            return isGrantedNotDisturbPermission(context);
        }
        return r8c.i(str, y6c.h) ? isGrantedIgnoreBatteryPermission(context) : super.isGrantedPermission(context, str);
    }
}
