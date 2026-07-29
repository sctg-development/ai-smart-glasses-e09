package com.eyevue.glassapp.utils;

import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.gx2;
import defpackage.y6c;

/* JADX INFO: loaded from: classes4.dex */
public class PermissionUtil {
    public static boolean checkGpsProviderEnable(Context context) {
        LocationManager locationManager;
        return (context == null || (locationManager = (LocationManager) context.getSystemService(FirebaseAnalytics.d.s)) == null || !locationManager.isProviderEnabled("gps")) ? false : true;
    }

    public static boolean checkPermissionShouldShowDialog(AppCompatActivity activity, String permission) {
        return permission != null && ActivityCompat.shouldShowRequestPermissionRationale(activity, permission);
    }

    public static boolean isHasConnectPermission(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return isHasPermission(context, y6c.v);
        }
        return true;
    }

    public static boolean isHasLocationPermission(Context context) {
        return isHasPermission(context, y6c.I);
    }

    public static boolean isHasPermission(Context context, String permission) {
        return context != null && gx2.checkSelfPermission(context, permission) == 0;
    }

    public static boolean isHasScanPermission(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return isHasPermission(context, y6c.u);
        }
        return true;
    }

    public static boolean isHasStoragePermission(Context context) {
        return isHasPermission(context, y6c.E) && isHasPermission(context, y6c.D);
    }

    public static boolean isLocationServiceEnabled(Context context) {
        LocationManager locationManager;
        if (context == null || (locationManager = (LocationManager) context.getSystemService(FirebaseAnalytics.d.s)) == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return locationManager.isLocationEnabled();
        }
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }

    public static boolean isRecordPermission(Context context) {
        return isHasPermission(context, y6c.G);
    }
}
