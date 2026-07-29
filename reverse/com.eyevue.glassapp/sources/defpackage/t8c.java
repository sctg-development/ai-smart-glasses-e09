package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes7.dex */
public final class t8c {
    public static final rte<String, Integer> a;

    static {
        rte<String, Integer> rteVar = new rte<>(13);
        a = rteVar;
        rteVar.put(y6c.S, 14);
        rteVar.put(y6c.Q, 16);
        rteVar.put(y6c.D, 16);
        rteVar.put(y6c.R, 16);
        rteVar.put(y6c.V, 20);
        rteVar.put(y6c.f, 23);
        rteVar.put(y6c.g, 23);
        rteVar.put(y6c.B, 26);
        rteVar.put(y6c.C, 26);
        rteVar.put(y6c.A, 28);
        rteVar.put(y6c.y, 29);
        rteVar.put(y6c.z, 29);
        rteVar.put("android.permission.ACCESS_BACKGROUND_LOCATION", 29);
    }

    private t8c() {
    }

    private static boolean hasSelfPermission(Context context, String str) {
        try {
            return b7c.checkSelfPermission(context, str) == 0;
        } catch (RuntimeException unused) {
            return false;
        }
    }

    public static boolean hasSelfPermissions(Context context, String... strArr) {
        for (String str : strArr) {
            if (permissionExists(str) && !hasSelfPermission(context, str)) {
                return false;
            }
        }
        return true;
    }

    private static boolean permissionExists(String str) {
        Integer num = a.get(str);
        return num == null || Build.VERSION.SDK_INT >= num.intValue();
    }

    public static boolean shouldShowRequestPermissionRationale(Activity activity, String... strArr) {
        for (String str : strArr) {
            if (ActivityCompat.shouldShowRequestPermissionRationale(activity, str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean verifyPermissions(int... iArr) {
        if (iArr.length == 0) {
            return false;
        }
        for (int i : iArr) {
            if (i != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean shouldShowRequestPermissionRationale(Fragment fragment, String... strArr) {
        for (String str : strArr) {
            if (fragment.shouldShowRequestPermissionRationale(str)) {
                return true;
            }
        }
        return false;
    }
}
