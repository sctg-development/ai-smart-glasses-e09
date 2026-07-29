package com.blankj.utilcode.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.text.format.Formatter;
import defpackage.kya;
import defpackage.no3;
import defpackage.y6c;
import defpackage.zmd;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes3.dex */
public final class NetworkUtils {
    public static final long a = 3000;
    public static final Set<com.blankj.utilcode.util.l.b<l>> b = new CopyOnWriteArraySet();
    public static Timer c;
    public static l d;

    public static final class NetworkChangedReceiver extends BroadcastReceiver {
        public j a;
        public Set<k> b = new HashSet();

        public class a implements Runnable {
            public final /* synthetic */ k a;

            public a(k kVar) {
                this.a = kVar;
            }

            @Override // java.lang.Runnable
            @zmd(no3.b)
            public void run() {
                int size = NetworkChangedReceiver.this.b.size();
                NetworkChangedReceiver.this.b.add(this.a);
                if (size == 0 && NetworkChangedReceiver.this.b.size() == 1) {
                    NetworkChangedReceiver.this.a = NetworkUtils.getNetworkType();
                    com.blankj.utilcode.util.l.getApp().registerReceiver(NetworkChangedReceiver.getInstance(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                }
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ k a;

            public b(k kVar) {
                this.a = kVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                int size = NetworkChangedReceiver.this.b.size();
                NetworkChangedReceiver.this.b.remove(this.a);
                if (size == 1 && NetworkChangedReceiver.this.b.size() == 0) {
                    com.blankj.utilcode.util.l.getApp().unregisterReceiver(NetworkChangedReceiver.getInstance());
                }
            }
        }

        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            @zmd(no3.b)
            public void run() {
                j networkType = NetworkUtils.getNetworkType();
                if (NetworkChangedReceiver.this.a == networkType) {
                    return;
                }
                NetworkChangedReceiver.this.a = networkType;
                if (networkType == j.NETWORK_NO) {
                    Iterator it = NetworkChangedReceiver.this.b.iterator();
                    while (it.hasNext()) {
                        ((k) it.next()).onDisconnected();
                    }
                } else {
                    Iterator it2 = NetworkChangedReceiver.this.b.iterator();
                    while (it2.hasNext()) {
                        ((k) it2.next()).onConnected(networkType);
                    }
                }
            }
        }

        public static class d {
            public static final NetworkChangedReceiver a = new NetworkChangedReceiver();

            private d() {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static NetworkChangedReceiver getInstance() {
            return d.a;
        }

        public boolean e(k kVar) {
            if (kVar == null) {
                return false;
            }
            return this.b.contains(kVar);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                n.T0(new c(), 1000L);
            }
        }

        @zmd(no3.b)
        public void registerListener(k kVar) {
            if (kVar == null) {
                return;
            }
            n.S0(new a(kVar));
        }

        public void unregisterListener(k kVar) {
            if (kVar == null) {
                return;
            }
            n.S0(new b(kVar));
        }
    }

    public static class a extends com.blankj.utilcode.util.l.f<Boolean> {
        public a(com.blankj.utilcode.util.l.b bVar) {
            super(bVar);
        }

        @Override // com.blankj.utilcode.util.k.g
        @zmd("android.permission.INTERNET")
        public Boolean doInBackground() {
            return Boolean.valueOf(NetworkUtils.isAvailable());
        }
    }

    public static class b extends com.blankj.utilcode.util.l.f<Boolean> {
        public final /* synthetic */ String Y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(com.blankj.utilcode.util.l.b bVar, String str) {
            super(bVar);
            this.Y = str;
        }

        @Override // com.blankj.utilcode.util.k.g
        @zmd("android.permission.INTERNET")
        public Boolean doInBackground() {
            return Boolean.valueOf(NetworkUtils.isAvailableByPing(this.Y));
        }
    }

    public static class c extends com.blankj.utilcode.util.l.f<Boolean> {
        public final /* synthetic */ String Y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(com.blankj.utilcode.util.l.b bVar, String str) {
            super(bVar);
            this.Y = str;
        }

        @Override // com.blankj.utilcode.util.k.g
        @zmd("android.permission.INTERNET")
        public Boolean doInBackground() {
            return Boolean.valueOf(NetworkUtils.isAvailableByDns(this.Y));
        }
    }

    public static class d extends com.blankj.utilcode.util.l.f<Boolean> {
        public d(com.blankj.utilcode.util.l.b bVar) {
            super(bVar);
        }

        @Override // com.blankj.utilcode.util.k.g
        @zmd(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"})
        public Boolean doInBackground() {
            return Boolean.valueOf(NetworkUtils.isWifiAvailable());
        }
    }

    public static class e extends com.blankj.utilcode.util.l.f<String> {
        public final /* synthetic */ boolean Y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(com.blankj.utilcode.util.l.b bVar, boolean z) {
            super(bVar);
            this.Y = z;
        }

        @Override // com.blankj.utilcode.util.k.g
        @zmd("android.permission.INTERNET")
        public String doInBackground() {
            return NetworkUtils.getIPAddress(this.Y);
        }
    }

    public static class f extends com.blankj.utilcode.util.l.f<String> {
        public final /* synthetic */ String Y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(com.blankj.utilcode.util.l.b bVar, String str) {
            super(bVar);
            this.Y = str;
        }

        @Override // com.blankj.utilcode.util.k.g
        @zmd("android.permission.INTERNET")
        public String doInBackground() {
            return NetworkUtils.getDomainAddress(this.Y);
        }
    }

    public static class g implements Runnable {
        public final /* synthetic */ com.blankj.utilcode.util.l.b a;

        public g(com.blankj.utilcode.util.l.b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NetworkUtils.b.isEmpty()) {
                NetworkUtils.b.add(this.a);
                NetworkUtils.startScanWifi();
            } else {
                this.a.accept(NetworkUtils.d);
                NetworkUtils.b.add(this.a);
            }
        }
    }

    public static class h extends TimerTask {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator it = NetworkUtils.b.iterator();
                while (it.hasNext()) {
                    ((com.blankj.utilcode.util.l.b) it.next()).accept(NetworkUtils.d);
                }
            }
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        @zmd(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.CHANGE_WIFI_STATE", y6c.I})
        public void run() {
            NetworkUtils.startScanWifiIfEnabled();
            l wifiScanResult = NetworkUtils.getWifiScanResult();
            if (NetworkUtils.isSameScanResults(NetworkUtils.d.a, wifiScanResult.a)) {
                return;
            }
            l unused = NetworkUtils.d = wifiScanResult;
            n.S0(new a());
        }
    }

    public static class i implements Runnable {
        public final /* synthetic */ com.blankj.utilcode.util.l.b a;

        public i(com.blankj.utilcode.util.l.b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            NetworkUtils.b.remove(this.a);
            if (NetworkUtils.b.isEmpty()) {
                NetworkUtils.stopScanWifi();
            }
        }
    }

    public enum j {
        NETWORK_ETHERNET,
        NETWORK_WIFI,
        NETWORK_5G,
        NETWORK_4G,
        NETWORK_3G,
        NETWORK_2G,
        NETWORK_UNKNOWN,
        NETWORK_NO
    }

    public interface k {
        void onConnected(j jVar);

        void onDisconnected();
    }

    public static final class l {
        public List<ScanResult> a = new ArrayList();
        public List<ScanResult> b = new ArrayList();

        private static List<ScanResult> filterScanResult(List<ScanResult> list) {
            ScanResult scanResult;
            if (list == null || list.isEmpty()) {
                return new ArrayList();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(list.size());
            for (ScanResult scanResult2 : list) {
                if (!TextUtils.isEmpty(scanResult2.SSID) && ((scanResult = (ScanResult) linkedHashMap.get(scanResult2.SSID)) == null || scanResult.level < scanResult2.level)) {
                    linkedHashMap.put(scanResult2.SSID, scanResult2);
                }
            }
            return new ArrayList(linkedHashMap.values());
        }

        public List<ScanResult> getAllResults() {
            return this.a;
        }

        public List<ScanResult> getFilterResults() {
            return this.b;
        }

        public void setAllResults(List<ScanResult> list) {
            this.a = list;
            this.b = filterScanResult(list);
        }
    }

    private NetworkUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    @zmd(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.CHANGE_WIFI_STATE", y6c.I})
    public static void addOnWifiChangedConsumer(com.blankj.utilcode.util.l.b<l> bVar) {
        if (bVar == null) {
            return;
        }
        n.S0(new g(bVar));
    }

    @zmd(no3.b)
    private static NetworkInfo getActiveNetworkInfo() {
        ConnectivityManager connectivityManager = (ConnectivityManager) com.blankj.utilcode.util.l.getApp().getSystemService("connectivity");
        if (connectivityManager == null) {
            return null;
        }
        return connectivityManager.getActiveNetworkInfo();
    }

    public static String getBroadcastIpAddress() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            new LinkedList();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if (networkInterfaceNextElement.isUp() && !networkInterfaceNextElement.isLoopback()) {
                    List<InterfaceAddress> interfaceAddresses = networkInterfaceNextElement.getInterfaceAddresses();
                    int size = interfaceAddresses.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        InetAddress broadcast = interfaceAddresses.get(i2).getBroadcast();
                        if (broadcast != null) {
                            return broadcast.getHostAddress();
                        }
                    }
                }
            }
            return "";
        } catch (SocketException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    @zmd("android.permission.INTERNET")
    public static String getDomainAddress(String str) {
        try {
            return InetAddress.getByName(str).getHostAddress();
        } catch (UnknownHostException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    @zmd("android.permission.INTERNET")
    public static com.blankj.utilcode.util.l.f<String> getDomainAddressAsync(String str, @kya com.blankj.utilcode.util.l.b<String> bVar) {
        if (bVar != null) {
            return n.u(new f(bVar, str));
        }
        throw new NullPointerException("Argument 'consumer' of type Utils.Consumer<String> (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @zmd("android.permission.ACCESS_WIFI_STATE")
    public static String getGatewayByWifi() {
        WifiManager wifiManager = (WifiManager) com.blankj.utilcode.util.l.getApp().getSystemService("wifi");
        return wifiManager == null ? "" : Formatter.formatIpAddress(wifiManager.getDhcpInfo().gateway);
    }

    @zmd("android.permission.INTERNET")
    public static String getIPAddress(boolean z) {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            LinkedList<InetAddress> linkedList = new LinkedList();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if (networkInterfaceNextElement.isUp() && !networkInterfaceNextElement.isLoopback()) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        linkedList.addFirst(inetAddresses.nextElement());
                    }
                }
            }
            for (InetAddress inetAddress : linkedList) {
                if (!inetAddress.isLoopbackAddress()) {
                    String hostAddress = inetAddress.getHostAddress();
                    boolean z2 = hostAddress.indexOf(58) < 0;
                    if (z) {
                        if (z2) {
                            return hostAddress;
                        }
                    } else if (!z2) {
                        int iIndexOf = hostAddress.indexOf(37);
                        return iIndexOf < 0 ? hostAddress.toUpperCase() : hostAddress.substring(0, iIndexOf).toUpperCase();
                    }
                }
            }
            return "";
        } catch (SocketException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static com.blankj.utilcode.util.l.f<String> getIPAddressAsync(boolean z, @kya com.blankj.utilcode.util.l.b<String> bVar) {
        if (bVar != null) {
            return n.u(new e(bVar, z));
        }
        throw new NullPointerException("Argument 'consumer' of type Utils.Consumer<String> (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @zmd("android.permission.ACCESS_WIFI_STATE")
    public static String getIpAddressByWifi() {
        WifiManager wifiManager = (WifiManager) com.blankj.utilcode.util.l.getApp().getSystemService("wifi");
        return wifiManager == null ? "" : Formatter.formatIpAddress(wifiManager.getDhcpInfo().ipAddress);
    }

    public static boolean getMobileDataEnabled() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) com.blankj.utilcode.util.l.getApp().getSystemService("phone");
            if (telephonyManager == null) {
                return false;
            }
            return telephonyManager.isDataEnabled();
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @zmd("android.permission.ACCESS_WIFI_STATE")
    public static String getNetMaskByWifi() {
        WifiManager wifiManager = (WifiManager) com.blankj.utilcode.util.l.getApp().getSystemService("wifi");
        return wifiManager == null ? "" : Formatter.formatIpAddress(wifiManager.getDhcpInfo().netmask);
    }

    public static String getNetworkOperatorName() {
        TelephonyManager telephonyManager = (TelephonyManager) com.blankj.utilcode.util.l.getApp().getSystemService("phone");
        return telephonyManager == null ? "" : telephonyManager.getNetworkOperatorName();
    }

    @zmd(no3.b)
    public static j getNetworkType() {
        if (isEthernet()) {
            return j.NETWORK_ETHERNET;
        }
        NetworkInfo activeNetworkInfo = getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
            return j.NETWORK_NO;
        }
        if (activeNetworkInfo.getType() == 1) {
            return j.NETWORK_WIFI;
        }
        if (activeNetworkInfo.getType() != 0) {
            return j.NETWORK_UNKNOWN;
        }
        switch (activeNetworkInfo.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return j.NETWORK_2G;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return j.NETWORK_3G;
            case 13:
            case 18:
                return j.NETWORK_4G;
            case 19:
            default:
                String subtypeName = activeNetworkInfo.getSubtypeName();
                return (subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000")) ? j.NETWORK_3G : j.NETWORK_UNKNOWN;
            case 20:
                return j.NETWORK_5G;
        }
    }

    @zmd("android.permission.ACCESS_WIFI_STATE")
    public static String getSSID() {
        WifiInfo connectionInfo;
        WifiManager wifiManager = (WifiManager) com.blankj.utilcode.util.l.getApp().getApplicationContext().getSystemService("wifi");
        if (wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null) {
            return "";
        }
        String ssid = connectionInfo.getSSID();
        if (TextUtils.isEmpty(ssid)) {
            return "";
        }
        return (ssid.length() > 2 && ssid.charAt(0) == '\"' && ssid.charAt(ssid.length() - 1) == '\"') ? ssid.substring(1, ssid.length() - 1) : ssid;
    }

    @zmd("android.permission.ACCESS_WIFI_STATE")
    public static String getServerAddressByWifi() {
        WifiManager wifiManager = (WifiManager) com.blankj.utilcode.util.l.getApp().getSystemService("wifi");
        return wifiManager == null ? "" : Formatter.formatIpAddress(wifiManager.getDhcpInfo().serverAddress);
    }

    @zmd("android.permission.ACCESS_WIFI_STATE")
    public static boolean getWifiEnabled() {
        WifiManager wifiManager = (WifiManager) com.blankj.utilcode.util.l.getApp().getSystemService("wifi");
        if (wifiManager == null) {
            return false;
        }
        return wifiManager.isWifiEnabled();
    }

    @zmd(allOf = {"android.permission.ACCESS_WIFI_STATE", y6c.I})
    public static l getWifiScanResult() {
        List<ScanResult> scanResults;
        l lVar = new l();
        if (getWifiEnabled() && (scanResults = ((WifiManager) com.blankj.utilcode.util.l.getApp().getSystemService("wifi")).getScanResults()) != null) {
            lVar.setAllResults(scanResults);
        }
        return lVar;
    }

    @zmd(no3.b)
    public static boolean is4G() {
        NetworkInfo activeNetworkInfo = getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.getSubtype() == 13;
    }

    @zmd(no3.b)
    public static boolean is5G() {
        NetworkInfo activeNetworkInfo = getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.getSubtype() == 20;
    }

    @zmd("android.permission.INTERNET")
    public static boolean isAvailable() {
        return isAvailableByDns() || isAvailableByPing(null);
    }

    @zmd("android.permission.INTERNET")
    public static com.blankj.utilcode.util.l.f<Boolean> isAvailableAsync(@kya com.blankj.utilcode.util.l.b<Boolean> bVar) {
        if (bVar != null) {
            return n.u(new a(bVar));
        }
        throw new NullPointerException("Argument 'consumer' of type Utils.Consumer<Boolean> (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @zmd("android.permission.INTERNET")
    public static boolean isAvailableByDns() {
        return isAvailableByDns("");
    }

    @zmd("android.permission.INTERNET")
    public static void isAvailableByDnsAsync(com.blankj.utilcode.util.l.b<Boolean> bVar) {
        isAvailableByDnsAsync("", bVar);
    }

    @zmd("android.permission.INTERNET")
    public static boolean isAvailableByPing() {
        return isAvailableByPing("");
    }

    @zmd("android.permission.INTERNET")
    public static void isAvailableByPingAsync(com.blankj.utilcode.util.l.b<Boolean> bVar) {
        isAvailableByPingAsync("", bVar);
    }

    @zmd(no3.b)
    public static boolean isConnected() {
        NetworkInfo activeNetworkInfo = getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @zmd(no3.b)
    private static boolean isEthernet() {
        NetworkInfo networkInfo;
        NetworkInfo.State state;
        ConnectivityManager connectivityManager = (ConnectivityManager) com.blankj.utilcode.util.l.getApp().getSystemService("connectivity");
        if (connectivityManager == null || (networkInfo = connectivityManager.getNetworkInfo(9)) == null || (state = networkInfo.getState()) == null) {
            return false;
        }
        return state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING;
    }

    @zmd(no3.b)
    public static boolean isMobileData() {
        NetworkInfo activeNetworkInfo = getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.getType() == 0;
    }

    public static boolean isRegisteredNetworkStatusChangedListener(k kVar) {
        return NetworkChangedReceiver.getInstance().e(kVar);
    }

    private static boolean isSameScanResultContent(ScanResult scanResult, ScanResult scanResult2) {
        return scanResult != null && scanResult2 != null && n.z(scanResult.BSSID, scanResult2.BSSID) && n.z(scanResult.SSID, scanResult2.SSID) && n.z(scanResult.capabilities, scanResult2.capabilities) && scanResult.level == scanResult2.level;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isSameScanResults(List<ScanResult> list, List<ScanResult> list2) {
        if (list == null && list2 == null) {
            return true;
        }
        if (list == null || list2 == null || list.size() != list2.size()) {
            return false;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (!isSameScanResultContent(list.get(i2), list2.get(i2))) {
                return false;
            }
        }
        return true;
    }

    @zmd(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"})
    public static boolean isWifiAvailable() {
        return getWifiEnabled() && isAvailable();
    }

    @zmd(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"})
    public static com.blankj.utilcode.util.l.f<Boolean> isWifiAvailableAsync(@kya com.blankj.utilcode.util.l.b<Boolean> bVar) {
        if (bVar != null) {
            return n.u(new d(bVar));
        }
        throw new NullPointerException("Argument 'consumer' of type Utils.Consumer<Boolean> (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @zmd(no3.b)
    public static boolean isWifiConnected() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) com.blankj.utilcode.util.l.getApp().getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() != 1) ? false : true;
    }

    public static void openWirelessSettings() {
        com.blankj.utilcode.util.l.getApp().startActivity(new Intent("android.settings.WIRELESS_SETTINGS").setFlags(268435456));
    }

    @zmd(no3.b)
    public static void registerNetworkStatusChangedListener(k kVar) {
        NetworkChangedReceiver.getInstance().registerListener(kVar);
    }

    public static void removeOnWifiChangedConsumer(com.blankj.utilcode.util.l.b<l> bVar) {
        if (bVar == null) {
            return;
        }
        n.S0(new i(bVar));
    }

    @zmd("android.permission.CHANGE_WIFI_STATE")
    public static void setWifiEnabled(boolean z) {
        WifiManager wifiManager = (WifiManager) com.blankj.utilcode.util.l.getApp().getSystemService("wifi");
        if (wifiManager == null || z == wifiManager.isWifiEnabled()) {
            return;
        }
        wifiManager.setWifiEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void startScanWifi() {
        d = new l();
        Timer timer = new Timer();
        c = timer;
        timer.schedule(new h(), 0L, 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @zmd(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.CHANGE_WIFI_STATE"})
    public static void startScanWifiIfEnabled() {
        if (getWifiEnabled()) {
            ((WifiManager) com.blankj.utilcode.util.l.getApp().getSystemService("wifi")).startScan();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void stopScanWifi() {
        Timer timer = c;
        if (timer != null) {
            timer.cancel();
            c = null;
        }
    }

    public static void unregisterNetworkStatusChangedListener(k kVar) {
        NetworkChangedReceiver.getInstance().unregisterListener(kVar);
    }

    @zmd("android.permission.INTERNET")
    public static boolean isAvailableByDns(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "www.baidu.com";
        }
        try {
            return InetAddress.getByName(str) != null;
        } catch (UnknownHostException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @zmd("android.permission.INTERNET")
    public static com.blankj.utilcode.util.l.f isAvailableByDnsAsync(String str, @kya com.blankj.utilcode.util.l.b<Boolean> bVar) {
        if (bVar != null) {
            return n.u(new c(bVar, str));
        }
        throw new NullPointerException("Argument 'consumer' of type Utils.Consumer<Boolean> (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @zmd("android.permission.INTERNET")
    public static boolean isAvailableByPing(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "223.5.5.5";
        }
        return com.blankj.utilcode.util.j.execCmd(String.format("ping -c 1 %s", str), false).a == 0;
    }

    @zmd("android.permission.INTERNET")
    public static com.blankj.utilcode.util.l.f<Boolean> isAvailableByPingAsync(String str, @kya com.blankj.utilcode.util.l.b<Boolean> bVar) {
        if (bVar != null) {
            return n.u(new b(bVar, str));
        }
        throw new NullPointerException("Argument 'consumer' of type Utils.Consumer<Boolean> (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }
}
