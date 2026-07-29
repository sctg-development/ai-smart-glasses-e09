package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.iflytek.aikit.core.Auth;
import java.io.File;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public class m14 {
    public static Context a() {
        return Auth.d().a();
    }

    public static String fa() {
        return "";
    }

    public static String fb() {
        try {
            return Settings.Secure.getString(a().getContentResolver(), "android_id");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String fc() {
        String serial;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                try {
                    serial = Build.getSerial();
                } catch (Exception unused) {
                    serial = null;
                }
                if (TextUtils.isEmpty(serial)) {
                    try {
                        Class<?> cls = Class.forName("android.os.SystemProperties");
                        Method method = cls.getMethod("get", String.class, String.class);
                        String str = (String) method.invoke(cls, "persist.sys.get.sn2", null);
                        try {
                            serial = TextUtils.isEmpty(str) ? (String) method.invoke(cls, "ro.serialno", null) : str;
                        } catch (Exception unused2) {
                        }
                    } catch (Exception unused3) {
                    }
                }
            } else {
                serial = Build.SERIAL;
            }
            if (!TextUtils.isEmpty(serial)) {
                return serial;
            }
            Class<?> cls2 = Class.forName("android.os.SystemProperties");
            return (String) cls2.getMethod("get", String.class, String.class).invoke(cls2, "gsm.scril.sn", null);
        } catch (Exception unused4) {
            return "";
        }
    }

    public static String fd() {
        return "";
    }

    public static String fe() {
        return Auth.d().c();
    }

    public static boolean ff() {
        String[] strArr = {"/system/bin/", "/system/xbin/", "/sbin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/xbin/", "/data/local/bin/", "/data/local/"};
        for (int i = 0; i < 8; i++) {
            if (new File(strArr[i] + u32.z).exists()) {
                return true;
            }
        }
        return false;
    }

    public static String fg() {
        try {
            PackageInfo packageInfo = a().getPackageManager().getPackageInfo(a().getPackageName(), 64);
            if (packageInfo == null) {
                return "";
            }
            try {
                return new String(packageInfo.signatures[0].toByteArray());
            } catch (Throwable th) {
                th.printStackTrace();
                return "";
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static String fh() {
        return a().getPackageName();
    }

    public static int getSDKVersion() {
        return Build.VERSION.SDK_INT;
    }
}
