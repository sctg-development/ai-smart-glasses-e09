package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public class o0b {
    public static final int a = 200;
    public static final String b = "NotificationPermissionUtils";

    public static boolean checkPermission(Context context) {
        return Build.VERSION.SDK_INT < 33 || gx2.checkSelfPermission(context, y6c.o) == 0;
    }

    public static void requestPermission(Activity activity, dnb onPermissionResult) {
        if (Build.VERSION.SDK_INT < 33) {
            onPermissionResult.permissionResult(true);
        } else if (checkPermission(activity)) {
            onPermissionResult.permissionResult(true);
        } else {
            n0b.requestPermission(activity, onPermissionResult);
        }
    }
}
