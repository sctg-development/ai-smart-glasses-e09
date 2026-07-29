package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;

/* JADX INFO: loaded from: classes6.dex */
public class wua {
    public final ConnectivityManager a;
    public final b b = new b();
    public c c;

    public class b extends ConnectivityManager.NetworkCallback {
        private b() {
        }

        private String getNetworkType(NetworkCapabilities networkCapabilities) {
            if (networkCapabilities == null) {
                return "Bilinmeyen ağ";
            }
            if (networkCapabilities.hasTransport(1)) {
                return "WiFi";
            }
            if (!networkCapabilities.hasTransport(0)) {
                return networkCapabilities.hasTransport(3) ? "Ethernet" : "Diğer ağlar";
            }
            String str = (Build.VERSION.SDK_INT < 29 || !networkCapabilities.hasCapability(18)) ? "Mobil veri" : "5G";
            if ("Mobil veri".equals(str) && networkCapabilities.hasCapability(9)) {
                str = "4G";
            }
            return ("Mobil veri".equals(str) && networkCapabilities.hasCapability(3)) ? "3G" : str;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            if (wua.this.c != null) {
                wua.this.c.onNetworkAvailable(getNetworkType(wua.this.a.getNetworkCapabilities(network)));
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            if (wua.this.c != null) {
                wua.this.c.onNetworkLost();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            super.onUnavailable();
            if (wua.this.c != null) {
                wua.this.c.onNetworkLost();
            }
        }
    }

    public interface c {
        void onNetworkAvailable(String str);

        void onNetworkLost();
    }

    public wua(Context context) {
        this.a = (ConnectivityManager) context.getSystemService("connectivity");
    }

    public void setNetworkChangeListener(c cVar) {
        this.c = cVar;
    }

    public void startMonitoring() {
        this.a.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).addTransportType(1).addTransportType(0).addTransportType(3).build(), this.b);
    }

    public void stopMonitoring() {
        this.a.unregisterNetworkCallback(this.b);
    }
}
