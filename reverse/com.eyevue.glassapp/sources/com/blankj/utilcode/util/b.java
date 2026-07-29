package com.blankj.utilcode.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import defpackage.kya;
import defpackage.l1b;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    public static class a {
        public String a;
        public String b;
        public Drawable c;
        public String d;
        public String e;
        public int f;
        public boolean g;

        public a(String str, String str2, Drawable drawable, String str3, String str4, int i, boolean z) {
            setName(str2);
            setIcon(drawable);
            setPackageName(str);
            setPackagePath(str3);
            setVersionName(str4);
            setVersionCode(i);
            setSystem(z);
        }

        public Drawable getIcon() {
            return this.c;
        }

        public String getName() {
            return this.b;
        }

        public String getPackageName() {
            return this.a;
        }

        public String getPackagePath() {
            return this.d;
        }

        public int getVersionCode() {
            return this.f;
        }

        public String getVersionName() {
            return this.e;
        }

        public boolean isSystem() {
            return this.g;
        }

        public void setIcon(Drawable drawable) {
            this.c = drawable;
        }

        public void setName(String str) {
            this.b = str;
        }

        public void setPackageName(String str) {
            this.a = str;
        }

        public void setPackagePath(String str) {
            this.d = str;
        }

        public void setSystem(boolean z) {
            this.g = z;
        }

        public void setVersionCode(int i) {
            this.f = i;
        }

        public void setVersionName(String str) {
            this.e = str;
        }

        @kya
        public String toString() {
            String str = "{\n    pkg name: " + getPackageName() + "\n    app icon: " + getIcon() + "\n    app name: " + getName() + "\n    app path: " + getPackagePath() + "\n    app v name: " + getVersionName() + "\n    app v code: " + getVersionCode() + "\n    is system: " + isSystem() + "\n}";
            if (str != null) {
                return str;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.AppInfo.toString() marked by @androidx.annotation.NonNull");
        }
    }

    private b() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static void exitApp() {
        n.C();
        System.exit(0);
    }

    @l1b
    public static a getApkInfo(File file) {
        if (file != null && file.isFile() && file.exists()) {
            return getApkInfo(file.getAbsolutePath());
        }
        return null;
    }

    @l1b
    public static Drawable getAppIcon() {
        return getAppIcon(l.getApp().getPackageName());
    }

    public static int getAppIconId() {
        return getAppIconId(l.getApp().getPackageName());
    }

    @l1b
    public static a getAppInfo() {
        return getAppInfo(l.getApp().getPackageName());
    }

    @kya
    public static String getAppName() {
        String appName = getAppName(l.getApp().getPackageName());
        if (appName != null) {
            return appName;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppName() marked by @androidx.annotation.NonNull");
    }

    @kya
    public static String getAppPackageName() {
        String packageName = l.getApp().getPackageName();
        if (packageName != null) {
            return packageName;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppPackageName() marked by @androidx.annotation.NonNull");
    }

    @kya
    public static String getAppPath() {
        String appPath = getAppPath(l.getApp().getPackageName());
        if (appPath != null) {
            return appPath;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppPath() marked by @androidx.annotation.NonNull");
    }

    @l1b
    public static Signature[] getAppSignatures() {
        return getAppSignatures(l.getApp().getPackageName());
    }

    private static List<String> getAppSignaturesHash(String str, String str2) {
        Signature[] appSignatures;
        ArrayList arrayList = new ArrayList();
        if (!n.C0(str) && (appSignatures = getAppSignatures(str)) != null && appSignatures.length > 0) {
            for (Signature signature : appSignatures) {
                arrayList.add(n.k(n.i0(signature.toByteArray(), str2)).replaceAll("(?<=[0-9A-F]{2})[0-9A-F]{2}", ":$0"));
            }
        }
        return arrayList;
    }

    @kya
    public static List<String> getAppSignaturesMD5() {
        List<String> appSignaturesMD5 = getAppSignaturesMD5(l.getApp().getPackageName());
        if (appSignaturesMD5 != null) {
            return appSignaturesMD5;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppSignaturesMD5() marked by @androidx.annotation.NonNull");
    }

    @kya
    public static List<String> getAppSignaturesSHA1() {
        List<String> appSignaturesSHA1 = getAppSignaturesSHA1(l.getApp().getPackageName());
        if (appSignaturesSHA1 != null) {
            return appSignaturesSHA1;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppSignaturesSHA1() marked by @androidx.annotation.NonNull");
    }

    @kya
    public static List<String> getAppSignaturesSHA256() {
        List<String> appSignaturesSHA256 = getAppSignaturesSHA256(l.getApp().getPackageName());
        if (appSignaturesSHA256 != null) {
            return appSignaturesSHA256;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppSignaturesSHA256() marked by @androidx.annotation.NonNull");
    }

    public static int getAppUid() {
        return getAppUid(l.getApp().getPackageName());
    }

    public static int getAppVersionCode() {
        return getAppVersionCode(l.getApp().getPackageName());
    }

    @kya
    public static String getAppVersionName() {
        String appVersionName = getAppVersionName(l.getApp().getPackageName());
        if (appVersionName != null) {
            return appVersionName;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppVersionName() marked by @androidx.annotation.NonNull");
    }

    @kya
    public static List<a> getAppsInfo() {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = l.getApp().getPackageManager();
        if (packageManager == null) {
            return arrayList;
        }
        Iterator<PackageInfo> it = packageManager.getInstalledPackages(0).iterator();
        while (it.hasNext()) {
            a bean = getBean(packageManager, it.next());
            if (bean != null) {
                arrayList.add(bean);
            }
        }
        return arrayList;
    }

    private static a getBean(PackageManager packageManager, PackageInfo packageInfo) {
        if (packageInfo == null) {
            return null;
        }
        String str = packageInfo.versionName;
        int i = packageInfo.versionCode;
        String str2 = packageInfo.packageName;
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        if (applicationInfo == null) {
            return new a(str2, "", null, "", str, i, false);
        }
        return new a(str2, applicationInfo.loadLabel(packageManager).toString(), applicationInfo.loadIcon(packageManager), applicationInfo.sourceDir, str, i, (applicationInfo.flags & 1) != 0);
    }

    public static void installApp(String str) {
        installApp(n.O(str));
    }

    public static boolean isAppDebug() {
        return isAppDebug(l.getApp().getPackageName());
    }

    public static boolean isAppForeground() {
        return n.q0();
    }

    public static boolean isAppInstalled(String str) {
        if (n.C0(str)) {
            return false;
        }
        try {
            return l.getApp().getPackageManager().getApplicationInfo(str, 0).enabled;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static boolean isAppRoot() {
        return n.A("echo root", true).a == 0;
    }

    public static boolean isAppRunning(String str) {
        ActivityManager activityManager;
        if (!n.C0(str) && (activityManager = (ActivityManager) l.getApp().getSystemService("activity")) != null) {
            List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(Integer.MAX_VALUE);
            if (runningTasks != null && runningTasks.size() > 0) {
                for (ActivityManager.RunningTaskInfo runningTaskInfo : runningTasks) {
                    if (runningTaskInfo.baseActivity != null && str.equals(runningTaskInfo.baseActivity.getPackageName())) {
                        return true;
                    }
                }
            }
            List<ActivityManager.RunningServiceInfo> runningServices = activityManager.getRunningServices(Integer.MAX_VALUE);
            if (runningServices != null && runningServices.size() > 0) {
                Iterator<ActivityManager.RunningServiceInfo> it = runningServices.iterator();
                while (it.hasNext()) {
                    if (str.equals(it.next().service.getPackageName())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean isAppSystem() {
        return isAppSystem(l.getApp().getPackageName());
    }

    public static void launchApp(String str) {
        if (n.C0(str)) {
            return;
        }
        Intent intentX = n.X(str);
        if (intentX == null) {
            Log.e("AppUtils", "Didn't exist launcher activity.");
        } else {
            l.getApp().startActivity(intentX);
        }
    }

    public static void launchAppDetailsSettings() {
        launchAppDetailsSettings(l.getApp().getPackageName());
    }

    public static void registerAppStatusChangedListener(@kya l.d dVar) {
        if (dVar == null) {
            throw new NullPointerException("Argument 'listener' of type Utils.OnAppStatusChangedListener (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        n.addOnAppStatusChangedListener(dVar);
    }

    public static void relaunchApp() {
        relaunchApp(false);
    }

    public static void uninstallApp(String str) {
        if (n.C0(str)) {
            return;
        }
        l.getApp().startActivity(n.h0(str));
    }

    public static void unregisterAppStatusChangedListener(@kya l.d dVar) {
        if (dVar == null) {
            throw new NullPointerException("Argument 'listener' of type Utils.OnAppStatusChangedListener (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        n.removeOnAppStatusChangedListener(dVar);
    }

    @l1b
    public static Drawable getAppIcon(String str) {
        if (n.C0(str)) {
            return null;
        }
        try {
            PackageManager packageManager = l.getApp().getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (packageInfo == null) {
                return null;
            }
            return packageInfo.applicationInfo.loadIcon(packageManager);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static int getAppIconId(String str) {
        if (n.C0(str)) {
            return 0;
        }
        try {
            PackageInfo packageInfo = l.getApp().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo == null) {
                return 0;
            }
            return packageInfo.applicationInfo.icon;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    @l1b
    public static a getAppInfo(String str) {
        try {
            PackageManager packageManager = l.getApp().getPackageManager();
            if (packageManager == null) {
                return null;
            }
            return getBean(packageManager, packageManager.getPackageInfo(str, 0));
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    @kya
    public static String getAppName(String str) {
        if (n.C0(str)) {
            return "";
        }
        try {
            PackageManager packageManager = l.getApp().getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            String string = packageInfo == null ? "" : packageInfo.applicationInfo.loadLabel(packageManager).toString();
            if (string != null) {
                return string;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppName() marked by @androidx.annotation.NonNull");
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    @kya
    public static String getAppPath(String str) {
        if (n.C0(str)) {
            return "";
        }
        try {
            PackageInfo packageInfo = l.getApp().getPackageManager().getPackageInfo(str, 0);
            String str2 = packageInfo == null ? "" : packageInfo.applicationInfo.sourceDir;
            if (str2 != null) {
                return str2;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppPath() marked by @androidx.annotation.NonNull");
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    @l1b
    public static Signature[] getAppSignatures(String str) {
        if (n.C0(str)) {
            return null;
        }
        try {
            PackageManager packageManager = l.getApp().getPackageManager();
            if (Build.VERSION.SDK_INT < 28) {
                PackageInfo packageInfo = packageManager.getPackageInfo(str, 64);
                if (packageInfo == null) {
                    return null;
                }
                return packageInfo.signatures;
            }
            PackageInfo packageInfo2 = packageManager.getPackageInfo(str, 134217728);
            if (packageInfo2 == null) {
                return null;
            }
            SigningInfo signingInfo = packageInfo2.signingInfo;
            return signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    @kya
    public static List<String> getAppSignaturesMD5(String str) {
        List<String> appSignaturesHash = getAppSignaturesHash(str, "MD5");
        if (appSignaturesHash != null) {
            return appSignaturesHash;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppSignaturesMD5() marked by @androidx.annotation.NonNull");
    }

    @kya
    public static List<String> getAppSignaturesSHA1(String str) {
        List<String> appSignaturesHash = getAppSignaturesHash(str, "SHA1");
        if (appSignaturesHash != null) {
            return appSignaturesHash;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppSignaturesSHA1() marked by @androidx.annotation.NonNull");
    }

    @kya
    public static List<String> getAppSignaturesSHA256(String str) {
        List<String> appSignaturesHash = getAppSignaturesHash(str, "SHA256");
        if (appSignaturesHash != null) {
            return appSignaturesHash;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppSignaturesSHA256() marked by @androidx.annotation.NonNull");
    }

    public static int getAppUid(String str) {
        try {
            return l.getApp().getPackageManager().getApplicationInfo(str, 0).uid;
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public static int getAppVersionCode(String str) {
        if (n.C0(str)) {
            return -1;
        }
        try {
            PackageInfo packageInfo = l.getApp().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo == null) {
                return -1;
            }
            return packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return -1;
        }
    }

    @kya
    public static String getAppVersionName(String str) {
        if (n.C0(str)) {
            return "";
        }
        try {
            PackageInfo packageInfo = l.getApp().getPackageManager().getPackageInfo(str, 0);
            String str2 = packageInfo == null ? "" : packageInfo.versionName;
            if (str2 != null) {
                return str2;
            }
            throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.AppUtils.getAppVersionName() marked by @androidx.annotation.NonNull");
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static void installApp(File file) {
        Intent intentV = n.V(file);
        if (intentV == null) {
            return;
        }
        l.getApp().startActivity(intentV);
    }

    public static boolean isAppDebug(String str) {
        if (n.C0(str)) {
            return false;
        }
        try {
            return (l.getApp().getPackageManager().getApplicationInfo(str, 0).flags & 2) != 0;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean isAppForeground(@kya String str) {
        if (str != null) {
            return !n.C0(str) && str.equals(n.P());
        }
        throw new NullPointerException("Argument 'pkgName' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static boolean isAppSystem(String str) {
        if (n.C0(str)) {
            return false;
        }
        try {
            return (l.getApp().getPackageManager().getApplicationInfo(str, 0).flags & 1) != 0;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void launchAppDetailsSettings(String str) {
        if (n.C0(str)) {
            return;
        }
        Intent intentW = n.W(str, true);
        if (n.w0(intentW)) {
            l.getApp().startActivity(intentW);
        }
    }

    public static void relaunchApp(boolean z) {
        Intent intentX = n.X(l.getApp().getPackageName());
        if (intentX == null) {
            Log.e("AppUtils", "Didn't exist launcher activity.");
            return;
        }
        intentX.addFlags(335577088);
        l.getApp().startActivity(intentX);
        if (z) {
            Process.killProcess(Process.myPid());
            System.exit(0);
        }
    }

    @l1b
    public static a getApkInfo(String str) {
        PackageManager packageManager;
        PackageInfo packageArchiveInfo;
        if (n.C0(str) || (packageManager = l.getApp().getPackageManager()) == null || (packageArchiveInfo = packageManager.getPackageArchiveInfo(str, 0)) == null) {
            return null;
        }
        ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
        applicationInfo.sourceDir = str;
        applicationInfo.publicSourceDir = str;
        return getBean(packageManager, packageArchiveInfo);
    }

    public static void installApp(Uri uri) {
        Intent intentU = n.U(uri);
        if (intentU == null) {
            return;
        }
        l.getApp().startActivity(intentU);
    }

    public static void launchAppDetailsSettings(Activity activity, int i) {
        launchAppDetailsSettings(activity, i, l.getApp().getPackageName());
    }

    public static void launchAppDetailsSettings(Activity activity, int i, String str) {
        if (activity == null || n.C0(str)) {
            return;
        }
        Intent intentW = n.W(str, false);
        if (n.w0(intentW)) {
            activity.startActivityForResult(intentW, i);
        }
    }

    @l1b
    public static Signature[] getAppSignatures(File file) {
        if (file == null) {
            return null;
        }
        PackageManager packageManager = l.getApp().getPackageManager();
        if (Build.VERSION.SDK_INT >= 28) {
            PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(file.getAbsolutePath(), 134217728);
            if (packageArchiveInfo == null) {
                return null;
            }
            SigningInfo signingInfo = packageArchiveInfo.signingInfo;
            if (signingInfo.hasMultipleSigners()) {
                return signingInfo.getApkContentsSigners();
            }
            return signingInfo.getSigningCertificateHistory();
        }
        PackageInfo packageArchiveInfo2 = packageManager.getPackageArchiveInfo(file.getAbsolutePath(), 64);
        if (packageArchiveInfo2 == null) {
            return null;
        }
        return packageArchiveInfo2.signatures;
    }
}
