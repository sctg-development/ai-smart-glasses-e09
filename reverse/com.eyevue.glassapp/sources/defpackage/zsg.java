package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsService;
import androidx.core.app.BundleCompat;
import androidx.core.content.FileProvider;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class zsg {
    public static final String a = "android.support.customtabs.extra.LAUNCH_AS_TRUSTED_WEB_ACTIVITY";

    @fpd({fpd.a.LIBRARY})
    public static final String b = "android.support.customtabs.action.ACTION_MANAGE_TRUSTED_WEB_ACTIVITY_DATA";

    private zsg() {
    }

    public static boolean areSplashScreensSupported(@kya Context context, @kya String str, @kya String str2) {
        IntentFilter intentFilter;
        ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(new Intent().setAction(CustomTabsService.c).setPackage(str), 64);
        if (resolveInfoResolveService == null || (intentFilter = resolveInfoResolveService.filter) == null) {
            return false;
        }
        return intentFilter.hasCategory(str2);
    }

    @Deprecated
    public static void launchAsTrustedWebActivity(@kya Context context, @kya cd3 cd3Var, @kya Uri uri) {
        if (BundleCompat.getBinder(cd3Var.a.getExtras(), cd3.d) == null) {
            throw new IllegalArgumentException("Given CustomTabsIntent should be associated with a valid CustomTabsSession");
        }
        cd3Var.a.putExtra(a, true);
        cd3Var.launchUrl(context, uri);
    }

    @fpd({fpd.a.LIBRARY})
    public static void launchBrowserSiteSettings(@kya Context context, @kya fd3 fd3Var, @kya Uri uri) {
        Intent intent = new Intent(b);
        intent.setPackage(fd3Var.b().getPackageName());
        intent.setData(uri);
        Bundle bundle = new Bundle();
        BundleCompat.putBinder(bundle, cd3.d, fd3Var.a());
        intent.putExtras(bundle);
        PendingIntent pendingIntentC = fd3Var.c();
        if (pendingIntentC != null) {
            intent.putExtra(cd3.e, pendingIntentC);
        }
        context.startActivity(intent);
    }

    @ayh
    public static boolean transferSplashImage(@kya Context context, @kya File file, @kya String str, @kya String str2, @kya fd3 fd3Var) {
        Uri uriForFile = FileProvider.getUriForFile(context, str, file);
        context.grantUriPermission(str2, uriForFile, 1);
        return fd3Var.receiveFile(uriForFile, 1, null);
    }
}
