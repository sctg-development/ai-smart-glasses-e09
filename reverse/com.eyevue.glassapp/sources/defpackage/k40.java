package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
public final class k40 {
    public static final String a = "AppVersionSignature";
    public static final ConcurrentMap<String, md8> b = new ConcurrentHashMap();

    private k40() {
    }

    @mkh
    public static void a() {
        b.clear();
    }

    @l1b
    private static PackageInfo getPackageInfo(@kya Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(a, "Cannot resolve info for" + context.getPackageName(), e);
            return null;
        }
    }

    @kya
    private static String getVersionCode(@l1b PackageInfo packageInfo) {
        return packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString();
    }

    @kya
    public static md8 obtain(@kya Context context) {
        String packageName = context.getPackageName();
        ConcurrentMap<String, md8> concurrentMap = b;
        md8 md8Var = concurrentMap.get(packageName);
        if (md8Var != null) {
            return md8Var;
        }
        md8 md8VarObtainVersionSignature = obtainVersionSignature(context);
        md8 md8VarPutIfAbsent = concurrentMap.putIfAbsent(packageName, md8VarObtainVersionSignature);
        return md8VarPutIfAbsent == null ? md8VarObtainVersionSignature : md8VarPutIfAbsent;
    }

    @kya
    private static md8 obtainVersionSignature(@kya Context context) {
        return new h3b(getVersionCode(getPackageInfo(context)));
    }
}
