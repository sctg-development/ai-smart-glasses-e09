package defpackage;

import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class us2 {
    public static final int a = 1;
    public static final int b = 2;
    public static final int c = 3;

    @smd(24)
    public static class a {
        private a() {
        }

        @la4
        public static int a(ConnectivityManager connectivityManager) {
            return connectivityManager.getRestrictBackgroundStatus();
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    private us2() {
    }

    @l1b
    @zmd(no3.b)
    @nrf({"ReferencesDeprecated"})
    public static NetworkInfo getNetworkInfoFromBroadcast(@kya ConnectivityManager connectivityManager, @kya Intent intent) {
        NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
        if (networkInfo != null) {
            return connectivityManager.getNetworkInfo(networkInfo.getType());
        }
        return null;
    }

    public static int getRestrictBackgroundStatus(@kya ConnectivityManager connectivityManager) {
        return a.a(connectivityManager);
    }

    @zmd(no3.b)
    public static boolean isActiveNetworkMetered(@kya ConnectivityManager connectivityManager) {
        return connectivityManager.isActiveNetworkMetered();
    }
}
