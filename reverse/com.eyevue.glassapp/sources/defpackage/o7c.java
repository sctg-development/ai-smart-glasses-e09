package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Environment;

/* JADX INFO: loaded from: classes5.dex */
@smd(api = 30)
public class o7c extends m7c {
    private static Intent getManageStoragePermissionIntent(@kya Context context) {
        Intent intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
        intent.setData(r8c.m(context));
        if (!r8c.a(context, intent)) {
            intent = new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION");
        }
        return !r8c.a(context, intent) ? c8c.b(context) : intent;
    }

    private static boolean isGrantedManageStoragePermission() {
        return Environment.isExternalStorageManager();
    }

    @Override // defpackage.k7c, defpackage.j7c, defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public Intent getPermissionIntent(@kya Context context, @kya String str) {
        return r8c.i(str, "android.permission.MANAGE_EXTERNAL_STORAGE") ? getManageStoragePermissionIntent(context) : super.getPermissionIntent(context, str);
    }

    @Override // defpackage.m7c, defpackage.l7c, defpackage.k7c, defpackage.j7c, defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public boolean isDoNotAskAgainPermission(@kya Activity activity, @kya String str) {
        if (r8c.i(str, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
            return false;
        }
        return super.isDoNotAskAgainPermission(activity, str);
    }

    @Override // defpackage.m7c, defpackage.l7c, defpackage.k7c, defpackage.j7c, defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public boolean isGrantedPermission(@kya Context context, @kya String str) {
        return r8c.i(str, "android.permission.MANAGE_EXTERNAL_STORAGE") ? isGrantedManageStoragePermission() : super.isGrantedPermission(context, str);
    }
}
