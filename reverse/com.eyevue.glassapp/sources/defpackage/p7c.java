package defpackage;

import android.app.Activity;
import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
@smd(api = 31)
public class p7c extends o7c {
    private static Intent getAlarmPermissionIntent(@kya Context context) {
        Intent intent = new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
        intent.setData(r8c.m(context));
        return !r8c.a(context, intent) ? c8c.b(context) : intent;
    }

    private static boolean isGrantedAlarmPermission(@kya Context context) {
        return ((AlarmManager) context.getSystemService(AlarmManager.class)).canScheduleExactAlarms();
    }

    @Override // defpackage.o7c, defpackage.k7c, defpackage.j7c, defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public Intent getPermissionIntent(@kya Context context, @kya String str) {
        return r8c.i(str, y6c.b) ? getAlarmPermissionIntent(context) : super.getPermissionIntent(context, str);
    }

    @Override // defpackage.o7c, defpackage.m7c, defpackage.l7c, defpackage.k7c, defpackage.j7c, defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public boolean isDoNotAskAgainPermission(@kya Activity activity, @kya String str) {
        if (r8c.i(str, y6c.b)) {
            return false;
        }
        if (r8c.h(new String[]{y6c.u, y6c.v, y6c.w}, str)) {
            return (r8c.f(activity, str) || r8c.v(activity, str)) ? false : true;
        }
        if (activity.getApplicationInfo().targetSdkVersion < 31 || !r8c.i(str, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            return super.isDoNotAskAgainPermission(activity, str);
        }
        if (r8c.f(activity, y6c.H) || r8c.f(activity, y6c.I)) {
            return (r8c.f(activity, str) || r8c.v(activity, str)) ? false : true;
        }
        return (r8c.v(activity, y6c.H) || r8c.v(activity, y6c.I)) ? false : true;
    }

    @Override // defpackage.o7c, defpackage.m7c, defpackage.l7c, defpackage.k7c, defpackage.j7c, defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public boolean isGrantedPermission(@kya Context context, @kya String str) {
        if (r8c.i(str, y6c.b)) {
            return isGrantedAlarmPermission(context);
        }
        return r8c.h(new String[]{y6c.u, y6c.v, y6c.w}, str) ? r8c.f(context, str) : super.isGrantedPermission(context, str);
    }
}
