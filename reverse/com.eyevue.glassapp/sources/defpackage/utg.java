package defpackage;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class utg {
    public static final String d = "TwilightManager";
    public static final int e = 6;
    public static final int f = 22;
    public static utg g;
    public final Context a;
    public final LocationManager b;
    public final a c = new a();

    public static class a {
        public boolean a;
        public long b;
    }

    @mkh
    public utg(@kya Context context, @kya LocationManager locationManager) {
        this.a = context;
        this.b = locationManager;
    }

    public static utg a(@kya Context context) {
        if (g == null) {
            Context applicationContext = context.getApplicationContext();
            g = new utg(applicationContext, (LocationManager) applicationContext.getSystemService(FirebaseAnalytics.d.s));
        }
        return g;
    }

    @mkh
    public static void c(utg utgVar) {
        g = utgVar;
    }

    @nrf({"MissingPermission"})
    private Location getLastKnownLocation() {
        Location lastKnownLocationForProvider = b7c.checkSelfPermission(this.a, y6c.I) == 0 ? getLastKnownLocationForProvider("network") : null;
        Location lastKnownLocationForProvider2 = b7c.checkSelfPermission(this.a, y6c.H) == 0 ? getLastKnownLocationForProvider("gps") : null;
        if (lastKnownLocationForProvider2 == null || lastKnownLocationForProvider == null) {
            return lastKnownLocationForProvider2 != null ? lastKnownLocationForProvider2 : lastKnownLocationForProvider;
        }
        return lastKnownLocationForProvider2.getTime() > lastKnownLocationForProvider.getTime() ? lastKnownLocationForProvider2 : lastKnownLocationForProvider;
    }

    @zmd(anyOf = {y6c.I, y6c.H})
    private Location getLastKnownLocationForProvider(String str) {
        try {
            if (this.b.isProviderEnabled(str)) {
                return this.b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private boolean isStateValid() {
        return this.c.b > System.currentTimeMillis();
    }

    private void updateState(@kya Location location) {
        long j;
        a aVar = this.c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ttg ttgVarA = ttg.a();
        ttgVarA.calculateTwilight(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        ttgVarA.calculateTwilight(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z = ttgVarA.c == 1;
        long j2 = ttgVarA.b;
        long j3 = ttgVarA.a;
        ttgVarA.calculateTwilight(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j4 = ttgVarA.b;
        if (j2 == -1 || j3 == -1) {
            j = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis <= j3) {
                j4 = jCurrentTimeMillis > j2 ? j3 : j2;
            }
            j = j4 + 60000;
        }
        aVar.a = z;
        aVar.b = j;
    }

    public boolean b() {
        a aVar = this.c;
        if (isStateValid()) {
            return aVar.a;
        }
        Location lastKnownLocation = getLastKnownLocation();
        if (lastKnownLocation != null) {
            updateState(lastKnownLocation);
            return aVar.a;
        }
        Log.i(d, "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }
}
