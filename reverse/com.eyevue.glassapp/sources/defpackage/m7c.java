package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Environment;

/* JADX INFO: loaded from: classes5.dex */
@smd(api = 29)
public class m7c extends l7c {
    private boolean hasReadStoragePermission(@kya Context context) {
        if (bw.f() && bw.b(context) >= 33) {
            return r8c.f(context, y6c.r) || isGrantedPermission(context, "android.permission.MANAGE_EXTERNAL_STORAGE");
        }
        if (!bw.d() || bw.b(context) < 30) {
            return r8c.f(context, y6c.D);
        }
        return r8c.f(context, y6c.D) || isGrantedPermission(context, "android.permission.MANAGE_EXTERNAL_STORAGE");
    }

    private static boolean isUseDeprecationExternalStorage() {
        return Environment.isExternalStorageLegacy();
    }

    @Override // defpackage.l7c, defpackage.k7c, defpackage.j7c, defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public boolean isDoNotAskAgainPermission(@kya Activity activity, @kya String str) {
        if (r8c.i(str, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            if (r8c.f(activity, y6c.H)) {
                return (r8c.f(activity, str) || r8c.v(activity, str)) ? false : true;
            }
            return !r8c.v(activity, y6c.H);
        }
        if (r8c.i(str, y6c.z)) {
            return (!hasReadStoragePermission(activity) || r8c.f(activity, str) || r8c.v(activity, str)) ? false : true;
        }
        if (r8c.i(str, y6c.y)) {
            return (r8c.f(activity, str) || r8c.v(activity, str)) ? false : true;
        }
        if (bw.d() || !r8c.i(str, "android.permission.MANAGE_EXTERNAL_STORAGE") || isUseDeprecationExternalStorage()) {
            return super.isDoNotAskAgainPermission(activity, str);
        }
        return true;
    }

    @Override // defpackage.l7c, defpackage.k7c, defpackage.j7c, defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public boolean isGrantedPermission(@kya Context context, @kya String str) {
        if (r8c.i(str, y6c.z)) {
            return hasReadStoragePermission(context) && r8c.f(context, y6c.z);
        }
        if (r8c.h(new String[]{"android.permission.ACCESS_BACKGROUND_LOCATION", y6c.y}, str)) {
            return r8c.f(context, str);
        }
        if (bw.d() || !r8c.i(str, "android.permission.MANAGE_EXTERNAL_STORAGE") || isUseDeprecationExternalStorage()) {
            return super.isGrantedPermission(context, str);
        }
        return false;
    }
}
