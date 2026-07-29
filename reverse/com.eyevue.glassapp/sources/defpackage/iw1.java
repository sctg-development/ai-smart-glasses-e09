package defpackage;

import android.content.ContentResolver;
import android.location.LocationManager;
import android.os.Build;
import android.provider.Settings;

/* JADX INFO: loaded from: classes5.dex */
public class iw1 {
    public final ContentResolver a;
    public final LocationManager b;

    @jp7
    public iw1(ContentResolver contentResolver, LocationManager locationManager) {
        this.a = contentResolver;
        this.b = locationManager;
    }

    private boolean isLocationProviderEnabledBelowApi19() {
        return this.b.isProviderEnabled("network") || this.b.isProviderEnabled("gps");
    }

    @smd(19)
    private boolean isLocationProviderEnabledBelowApi28() {
        try {
            return Settings.Secure.getInt(this.a, "location_mode") != 0;
        } catch (Settings.SettingNotFoundException e) {
            zwd.w(e, "Could not use LOCATION_MODE check. Falling back to a legacy/heuristic function.", new Object[0]);
            return isLocationProviderEnabledBelowApi19();
        }
    }

    public boolean isLocationProviderEnabled() {
        return Build.VERSION.SDK_INT >= 28 ? this.b.isLocationEnabled() : isLocationProviderEnabledBelowApi28();
    }
}
