package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
@smd(api = 26)
public class k7c extends j7c {
    private static Intent getInstallPermissionIntent(@kya Context context) {
        Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
        intent.setData(r8c.m(context));
        return !r8c.a(context, intent) ? c8c.b(context) : intent;
    }

    private static Intent getPictureInPicturePermissionIntent(@kya Context context) {
        Intent intent = new Intent("android.settings.PICTURE_IN_PICTURE_SETTINGS");
        intent.setData(r8c.m(context));
        return !r8c.a(context, intent) ? c8c.b(context) : intent;
    }

    private static boolean isGrantedInstallPermission(@kya Context context) {
        return context.getPackageManager().canRequestPackageInstalls();
    }

    private static boolean isGrantedPictureInPicturePermission(@kya Context context) {
        return r8c.d(context, "android:picture_in_picture");
    }

    @Override // defpackage.j7c, defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public Intent getPermissionIntent(@kya Context context, @kya String str) {
        if (r8c.i(str, y6c.d)) {
            return getInstallPermissionIntent(context);
        }
        return r8c.i(str, y6c.e) ? getPictureInPicturePermissionIntent(context) : super.getPermissionIntent(context, str);
    }

    @Override // defpackage.j7c, defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public boolean isDoNotAskAgainPermission(@kya Activity activity, @kya String str) {
        if (r8c.i(str, y6c.d) || r8c.i(str, y6c.e)) {
            return false;
        }
        if (r8c.h(new String[]{y6c.B, y6c.C}, str)) {
            return (r8c.f(activity, str) || r8c.v(activity, str)) ? false : true;
        }
        return super.isDoNotAskAgainPermission(activity, str);
    }

    @Override // defpackage.j7c, defpackage.i7c, defpackage.h7c, defpackage.g7c, defpackage.f7c, defpackage.e7c
    public boolean isGrantedPermission(@kya Context context, @kya String str) {
        if (r8c.i(str, y6c.d)) {
            return isGrantedInstallPermission(context);
        }
        if (r8c.i(str, y6c.e)) {
            return isGrantedPictureInPicturePermission(context);
        }
        return r8c.h(new String[]{y6c.B, y6c.C}, str) ? r8c.f(context, str) : super.isGrantedPermission(context, str);
    }
}
