package com.eyevue.glassapp.bluetooth;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import defpackage.gx2;
import defpackage.nrf;
import defpackage.y6c;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class CommonUtil {

    @nrf({"StaticFieldLeak"})
    private static Context mainContext;
    private static Handler mainHandler;

    public static void checkAllNotNull(Object... references) {
        for (Object obj : references) {
            obj.getClass();
        }
    }

    public static boolean checkHasConnectPermission(Context context) {
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return checkHasPermission(context, y6c.v);
        }
        return true;
    }

    public static boolean checkHasPermission(Context context, String permission) {
        return context != null && gx2.checkSelfPermission(context, permission) == 0;
    }

    public static boolean checkHasScanPermission(Context context) {
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return checkHasPermission(context, y6c.u);
        }
        return true;
    }

    public static <T> T checkNotNull(T obj) {
        obj.getClass();
        return obj;
    }

    public static String formatString(String format, Object... args) {
        return String.format(Locale.ENGLISH, format, args);
    }

    public static long getCurrentTime() {
        return Calendar.getInstance().getTimeInMillis();
    }

    public static Context getMainContext() {
        return mainContext;
    }

    public static Handler getMainHandler() {
        return mainHandler;
    }

    public static boolean isHasLocationPermission() {
        return isHasLocationPermission(mainContext);
    }

    public static boolean isHasPermission(Context context, String permission) {
        return context != null && gx2.checkSelfPermission(context, permission) == 0;
    }

    public static boolean isHasStoragePermission() {
        return isHasStoragePermission(mainContext);
    }

    private static void releaseMainContext() {
        Handler handler = mainHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            mainHandler = null;
        }
        if (mainContext != null) {
            mainContext = null;
            System.gc();
        }
    }

    public static void setMainContext(Context context) {
        mainContext = (Context) checkNotNull(context);
        mainHandler = new Handler(mainContext.getMainLooper());
    }

    public void finalize() throws Throwable {
        releaseMainContext();
        super.finalize();
    }

    public static <T> T checkNotNull(T obj, String errMsg) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(errMsg);
    }

    public static boolean isHasLocationPermission(Context context) {
        return Build.VERSION.SDK_INT >= 31 || isHasPermission(context, y6c.I) || isHasPermission(context, y6c.H);
    }

    public static boolean isHasStoragePermission(Context context) {
        return isHasPermission(context, y6c.E) || isHasPermission(context, y6c.D);
    }
}
