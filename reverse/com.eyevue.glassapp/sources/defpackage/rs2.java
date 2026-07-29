package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public class rs2 extends ConnectivityManager.NetworkCallback {
    public static final String c = "com.woke.transapp.net.change.action";
    public final String a;
    public NetworkRequest b;

    public static class b {
        public static final rs2 a = new rs2();

        private b() {
        }
    }

    public static rs2 get() {
        return b.a;
    }

    public void disEnable(Context context) {
        ((ConnectivityManager) context.getSystemService("connectivity")).unregisterNetworkCallback(this);
        Log.i("ConnectionStateMonitor", "disEnable:call..");
    }

    public void enable(Context context) {
        try {
            ((ConnectivityManager) context.getSystemService("connectivity")).registerNetworkCallback(this.b, this);
            Log.i("ConnectionStateMonitor", "enable:register ok");
        } catch (Exception e) {
            Log.e("ConnectionStateMonitor", "enable:register error:" + e.getMessage());
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        super.onAvailable(network);
        Log.i("ConnectionStateMonitor", "onAvailable:network connection!");
        gqd.getAppContext().sendBroadcast(new Intent(c));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        super.onCapabilitiesChanged(network, networkCapabilities);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        super.onLost(network);
        Log.i("ConnectionStateMonitor", "onLost:Network disconnection!");
    }

    private rs2() {
        this.a = "ConnectionStateMonitor";
        this.b = null;
        try {
            this.b = new NetworkRequest.Builder().addCapability(13).addTransportType(0).addTransportType(1).build();
            Log.i("ConnectionStateMonitor", "ConnectionStateMonitor:build ok!");
        } catch (Exception e) {
            Log.e("ConnectionStateMonitor", "ConnectionStateMonitor:error:" + e.getMessage());
        }
    }
}
