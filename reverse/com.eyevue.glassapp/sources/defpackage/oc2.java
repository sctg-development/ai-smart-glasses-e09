package defpackage;

import android.content.Context;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class oc2 {

    @nrf({"StaticFieldLeak"})
    public static WeakReference<Context> a = null;
    public static final boolean b = true;

    private static void a() {
        WeakReference<Context> weakReference = a;
        if (weakReference != null) {
            weakReference.clear();
            System.gc();
        }
    }

    public static <T> void callbackError(String str, String str2, qc7<T> qc7Var, ep0 ep0Var) {
        if (ep0Var == null) {
            return;
        }
        n48.w(str, str2, ep0Var.toString());
        if (qc7Var != null) {
            qc7Var.onError(ep0Var);
        }
    }

    public static void checkAllNotNull(Object... objArr) {
        for (Object obj : objArr) {
            obj.getClass();
        }
    }

    public static boolean checkHasConnectPermission(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return checkHasPermission(context, y6c.v);
        }
        return true;
    }

    public static boolean checkHasLocationPermission(Context context) {
        return Build.VERSION.SDK_INT >= 31 || checkHasPermission(context, y6c.H) || checkHasPermission(context, y6c.I);
    }

    public static boolean checkHasPermission(Context context, String str) {
        return context != null && gx2.checkSelfPermission(context, str) == 0;
    }

    public static boolean checkHasScanPermission(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return checkHasPermission(context, y6c.u);
        }
        return true;
    }

    public static <T> T checkNotNull(T t) {
        t.getClass();
        return t;
    }

    public static String formatInt(int i) {
        return formatString("%d(0x%X)", Integer.valueOf(i), Integer.valueOf(i));
    }

    public static String formatString(String str, Object... objArr) {
        return String.format(Locale.ENGLISH, str, objArr);
    }

    public static long getCurrentTime() {
        return Calendar.getInstance().getTimeInMillis();
    }

    public static Context getMainContext() {
        WeakReference<Context> weakReference = a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public static void setMainContext(Context context) {
        a = new WeakReference<>((Context) checkNotNull(context));
    }

    public static <T> T checkNotNull(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }
}
