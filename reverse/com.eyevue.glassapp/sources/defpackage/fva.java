package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class fva extends hu2<bva> {
    public static final String j = u59.tagWithPrefix("NetworkStateTracker");
    public final ConnectivityManager g;

    @smd(24)
    public b h;
    public a i;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null || !intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                return;
            }
            u59.get().debug(fva.j, "Network broadcast received", new Throwable[0]);
            fva fvaVar = fva.this;
            fvaVar.setState(fvaVar.a());
        }
    }

    @smd(24)
    public class b extends ConnectivityManager.NetworkCallback {
        public b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(@kya Network network, @kya NetworkCapabilities capabilities) {
            u59.get().debug(fva.j, String.format("Network capabilities changed: %s", capabilities), new Throwable[0]);
            fva fvaVar = fva.this;
            fvaVar.setState(fvaVar.a());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@kya Network network) {
            u59.get().debug(fva.j, "Network connection lost", new Throwable[0]);
            fva fvaVar = fva.this;
            fvaVar.setState(fvaVar.a());
        }
    }

    public fva(@kya Context context, @kya pyf taskExecutor) {
        super(context, taskExecutor);
        this.g = (ConnectivityManager) this.b.getSystemService("connectivity");
        if (isNetworkCallbackSupported()) {
            this.h = new b();
        } else {
            this.i = new a();
        }
    }

    private static boolean isNetworkCallbackSupported() {
        return true;
    }

    public bva a() {
        NetworkInfo activeNetworkInfo = this.g.getActiveNetworkInfo();
        boolean z = false;
        boolean z2 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean zB = b();
        boolean zIsActiveNetworkMetered = us2.isActiveNetworkMetered(this.g);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z = true;
        }
        return new bva(z2, zB, zIsActiveNetworkMetered, z);
    }

    @mkh
    public boolean b() {
        try {
            NetworkCapabilities networkCapabilities = this.g.getNetworkCapabilities(this.g.getActiveNetwork());
            return networkCapabilities != null && networkCapabilities.hasCapability(16);
        } catch (SecurityException e) {
            u59.get().error(j, "Unable to validate active network", e);
            return false;
        }
    }

    @Override // defpackage.hu2
    public void startTracking() {
        if (!isNetworkCallbackSupported()) {
            u59.get().debug(j, "Registering broadcast receiver", new Throwable[0]);
            this.b.registerReceiver(this.i, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            return;
        }
        try {
            u59.get().debug(j, "Registering network callback", new Throwable[0]);
            this.g.registerDefaultNetworkCallback(this.h);
        } catch (IllegalArgumentException | SecurityException e) {
            u59.get().error(j, "Received exception while registering network callback", e);
        }
    }

    @Override // defpackage.hu2
    public void stopTracking() {
        if (!isNetworkCallbackSupported()) {
            u59.get().debug(j, "Unregistering broadcast receiver", new Throwable[0]);
            this.b.unregisterReceiver(this.i);
            return;
        }
        try {
            u59.get().debug(j, "Unregistering network callback", new Throwable[0]);
            this.g.unregisterNetworkCallback(this.h);
        } catch (IllegalArgumentException | SecurityException e) {
            u59.get().error(j, "Received exception while unregistering network callback", e);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.hu2
    public bva getInitialState() {
        return a();
    }
}
