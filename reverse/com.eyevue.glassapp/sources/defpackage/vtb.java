package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class vtb {

    @fpd({fpd.a.LIBRARY})
    public static final String a = "PackageManagerCompat";

    @nrf({"ActionValue"})
    public static final String b = "android.intent.action.AUTO_REVOKE_PERMISSIONS";

    @smd(30)
    public static class a {
        private a() {
        }

        public static boolean a(@kya Context context) {
            return !context.getPackageManager().isAutoRevokeWhitelisted();
        }
    }

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    private vtb() {
    }

    @fpd({fpd.a.LIBRARY})
    public static boolean areUnusedAppRestrictionsAvailable(@kya PackageManager packageManager) {
        int i = Build.VERSION.SDK_INT;
        return (i >= 30) || ((i < 30) && (getPermissionRevocationVerifierApp(packageManager) != null));
    }

    @fpd({fpd.a.LIBRARY})
    @l1b
    public static String getPermissionRevocationVerifierApp(@kya PackageManager packageManager) {
        String str = null;
        Iterator<ResolveInfo> it = packageManager.queryIntentActivities(new Intent(b).setData(Uri.fromParts(ot.l, "com.example", null)), 0).iterator();
        while (it.hasNext()) {
            String str2 = it.next().activityInfo.packageName;
            if (packageManager.checkPermission("android.permission.PACKAGE_VERIFICATION_AGENT", str2) == 0) {
                if (str != null) {
                    return str;
                }
                str = str2;
            }
        }
        return str;
    }

    @kya
    public static lx8<Integer> getUnusedAppRestrictionsStatus(@kya Context context) {
        fnd<Integer> fndVarCreate = fnd.create();
        if (!k7h.isUserUnlocked(context)) {
            fndVarCreate.set(0);
            Log.e(a, "User is in locked direct boot mode");
            return fndVarCreate;
        }
        if (!areUnusedAppRestrictionsAvailable(context.getPackageManager())) {
            fndVarCreate.set(1);
            return fndVarCreate;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        if (i < 30) {
            fndVarCreate.set(0);
            Log.e(a, "Target SDK version below API 30");
            return fndVarCreate;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            if (a.a(context)) {
                fndVarCreate.set(Integer.valueOf(i >= 31 ? 5 : 4));
            } else {
                fndVarCreate.set(2);
            }
            return fndVarCreate;
        }
        if (i2 == 30) {
            fndVarCreate.set(Integer.valueOf(a.a(context) ? 4 : 2));
            return fndVarCreate;
        }
        final o4h o4hVar = new o4h(context);
        fndVarCreate.addListener(new Runnable() { // from class: utb
            @Override // java.lang.Runnable
            public final void run() {
                o4hVar.disconnectFromService();
            }
        }, Executors.newSingleThreadExecutor());
        o4hVar.connectAndFetchResult(fndVarCreate);
        return fndVarCreate;
    }
}
