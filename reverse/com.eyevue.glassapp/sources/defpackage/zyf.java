package defpackage;

import android.os.Build;
import android.telephony.TelephonyManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class zyf {
    public static Method a;
    public static Method b;

    @smd(23)
    public static class a {
        private a() {
        }

        @la4
        @l1b
        @zmd(y6c.O)
        @nrf({"MissingPermission"})
        public static String a(TelephonyManager telephonyManager, int i) {
            return telephonyManager.getDeviceId(i);
        }
    }

    @smd(26)
    public static class b {
        private b() {
        }

        @la4
        @l1b
        @zmd(y6c.O)
        @nrf({"MissingPermission"})
        public static String a(TelephonyManager telephonyManager) {
            return telephonyManager.getImei();
        }
    }

    @smd(30)
    public static class c {
        private c() {
        }

        @la4
        public static int a(TelephonyManager telephonyManager) {
            return telephonyManager.getSubscriptionId();
        }
    }

    private zyf() {
    }

    @l1b
    @zmd(y6c.O)
    @nrf({"MissingPermission"})
    public static String getImei(@kya TelephonyManager telephonyManager) {
        return b.a(telephonyManager);
    }

    @nrf({"SoonBlockedPrivateApi"})
    public static int getSubscriptionId(@kya TelephonyManager telephonyManager) {
        if (Build.VERSION.SDK_INT >= 30) {
            return c.a(telephonyManager);
        }
        try {
            if (b == null) {
                Method declaredMethod = TelephonyManager.class.getDeclaredMethod("getSubId", null);
                b = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            Integer num = (Integer) b.invoke(telephonyManager, null);
            if (num == null || num.intValue() == -1) {
                return Integer.MAX_VALUE;
            }
            return num.intValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return Integer.MAX_VALUE;
        }
    }
}
