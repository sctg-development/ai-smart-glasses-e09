package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class bh9 {
    public static bh9 a = null;
    public static final String b = "market://details?id=";

    public static class a {
        public static final String a = "HUAWEI";
        public static final String b = "HONOR";
        public static final String c = "OPPO";
        public static final String d = "VIVO";
        public static final String e = "XIAOMI";
        public static final String f = "ONEPLUS";
        public static final String g = "SONY";
        public static final String h = "GOOGLE";
        public static final String i = "REDMI";
    }

    public static class b {
        public static final String a = "com.heytap.market";
        public static final String b = "com.bbk.appstore";
        public static final String c = "com.huawei.appmarket";
        public static final String d = "com.xiaomi.market";
        public static final String e = "com.android.vending";
        public static final String f = "com.tencent.android.qqdownloader";
    }

    private String getBrandName(String brandName) {
        if (a.a.equals(brandName)) {
            return b.c;
        }
        if (a.c.equals(brandName)) {
            return b.a;
        }
        if (a.d.equals(brandName)) {
            return b.b;
        }
        if (a.e.equals(brandName) || a.i.equals(brandName)) {
            return b.d;
        }
        if (a.b.equals(brandName)) {
            return b.c;
        }
        if (a.f.equals(brandName)) {
            return b.a;
        }
        return (a.g.equals(brandName) || a.h.equals(brandName)) ? "com.android.vending" : "";
    }

    private String getDeviceBrand() {
        return Build.BRAND;
    }

    public static bh9 getTools() {
        if (a == null) {
            a = new bh9();
        }
        return a;
    }

    private void goGooglePlay(Context context) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(b + context.getPackageName()));
            intent.setPackage("com.android.vending");
            if (!queryGooglePlayActivity(intent, context)) {
                intent = new Intent("android.intent.action.VIEW", Uri.parse("http://play.google.com/store/apps/details?id=" + context.getPackageName()));
            }
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean isCheckBaiduOrYYB(Context mContext, String packageName) {
        return isInstalled(packageName, mContext);
    }

    private boolean isInstalled(@kya String packageName, Context context) {
        PackageInfo packageInfo;
        if ("".equals(packageName) || packageName.length() <= 0) {
            return false;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        return packageInfo != null;
    }

    public static void launchAppDetail(Context context, String appPkg, String marketPkg) {
        try {
            if (TextUtils.isEmpty(appPkg)) {
                return;
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(b + appPkg));
            if (!TextUtils.isEmpty(marketPkg)) {
                intent.setPackage(marketPkg);
            }
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void openMarket(Context mContext, String packageName, String marketPackageName) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(b + packageName));
            intent.setPackage(marketPackageName);
            intent.addFlags(268435456);
            mContext.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Log.e("MarketUtils", "要跳转的应用市场不存在!" + e.getMessage());
        } catch (Exception e2) {
            Log.e("MarketUtils", "其他错误：" + e2.getMessage());
        }
    }

    private boolean queryGooglePlayActivity(Intent intent, Context context) {
        return queryPackageName(intent, context, "com.android.vending");
    }

    private boolean queryPackageName(Intent intent, Context context, String packageName) {
        Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent, 0).iterator();
        while (it.hasNext()) {
            if (it.next().activityInfo.packageName.equals(packageName)) {
                return true;
            }
        }
        return false;
    }

    public boolean startMarket(Context mContext) {
        return startMarket(mContext, mContext.getPackageName());
    }

    public boolean startMarket(Context mContext, String packageName) {
        try {
            String deviceBrand = getDeviceBrand();
            StringBuilder sb = new StringBuilder();
            sb.append("deviceBrand =");
            sb.append(deviceBrand);
            String upperCase = deviceBrand.toUpperCase();
            if (TextUtils.isEmpty(upperCase)) {
                Log.e("MarketUtils", "没有读取到手机厂商~~");
                return false;
            }
            String brandName = getBrandName(upperCase);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("marketPackageName =");
            sb2.append(brandName);
            if (brandName == null || "".equals(brandName)) {
                if (!isCheckBaiduOrYYB(mContext, b.f)) {
                    return false;
                }
                startMarket(mContext, packageName, b.f);
            }
            if (brandName.equals("com.android.vending")) {
                goGooglePlay(mContext);
                return true;
            }
            startMarket(mContext, packageName, brandName);
            return true;
        } catch (ActivityNotFoundException e) {
            Log.e("MarketUtils", "要跳转的应用市场不存在!" + e.getMessage());
            return false;
        } catch (Exception e2) {
            Log.e("MarketUtils", "其他错误：" + e2.getMessage());
            return false;
        }
    }

    public boolean startMarket(Context mContext, String packageName, String marketPackageName) {
        try {
            openMarket(mContext, packageName, marketPackageName);
            return true;
        } catch (ActivityNotFoundException e) {
            Log.e("MarketUtils", "要跳转的应用市场不存在!" + e.getMessage());
            return false;
        } catch (Exception e2) {
            Log.e("MarketUtils", "其他错误：" + e2.getMessage());
            return false;
        }
    }
}
