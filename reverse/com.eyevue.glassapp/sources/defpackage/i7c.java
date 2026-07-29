package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
@smd(api = 21)
public class i7c extends h7c {
    private static Intent getPackagePermissionIntent(@kya Context context) {
        Intent intent = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
        if (bw.c()) {
            intent.setData(r8c.m(context));
        }
        return !r8c.a(context, intent) ? c8c.b(context) : intent;
    }

    private static boolean isGrantedPackagePermission(@kya Context context) {
        return r8c.d(context, "android:get_usage_stats");
    }

    @Override // defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public Intent getPermissionIntent(@kya Context context, @kya String str) {
        return r8c.i(str, y6c.j) ? getPackagePermissionIntent(context) : super.getPermissionIntent(context, str);
    }

    @Override // defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public boolean isDoNotAskAgainPermission(@kya Activity activity, @kya String str) {
        if (r8c.i(str, y6c.j)) {
            return false;
        }
        return super.isDoNotAskAgainPermission(activity, str);
    }

    @Override // defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public boolean isGrantedPermission(@kya Context context, @kya String str) {
        return r8c.i(str, y6c.j) ? isGrantedPackagePermission(context) : super.isGrantedPermission(context, str);
    }
}
