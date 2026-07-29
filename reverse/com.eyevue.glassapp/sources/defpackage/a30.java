package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a30 {
    public final String a;
    public final String b;
    public final List<ye1> c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final b14 h;

    public a30(String str, String str2, List<ye1> list, String str3, String str4, String str5, String str6, b14 b14Var) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = b14Var;
    }

    public static a30 create(Context context, le7 le7Var, String str, String str2, List<ye1> list, b14 b14Var) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        String installerPackageName = le7Var.getInstallerPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String appBuildVersion = getAppBuildVersion(packageInfo);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = le7.h;
        }
        return new a30(str, str2, list, installerPackageName, packageName, appBuildVersion, str3, b14Var);
    }

    private static String getAppBuildVersion(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : Integer.toString(packageInfo.versionCode);
    }
}
