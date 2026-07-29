package com.eyevue.glassapp.helper;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.MacAddress;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiNetworkSpecifier;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PatternMatcher;
import android.os.SystemClock;
import android.util.Log;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.i;
import com.blankj.utilcode.util.k;
import com.eyevue.common.R;
import com.eyevue.glassapp.helper.WifiApConnector;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.watchfun.base.BaseApplication;
import defpackage.bh9;
import defpackage.f00;
import defpackage.kya;
import defpackage.ou6;
import defpackage.r59;
import defpackage.rc4;
import defpackage.smd;
import defpackage.vrh;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class WifiApConnector {
    private int connectSessionId;
    private ConnectivityManager connectivityManager;
    private int consecutiveScanStartFailureCount;
    private boolean isColorOsConnection;
    private boolean isHarmonyConnection;
    private boolean isRegisterNetwork;
    private boolean isRegisterPost;
    private boolean isXiaomiConnection;
    private long lastApWifiSuccessTime;
    private long lastScanStartedTime;
    private long lastScanTriggerTime;
    private final Context mContext;
    private ConnectivityManager.NetworkCallback networkCallback;
    private NetworkRequest networkRequest;
    private String pendingBssid;
    private String pendingPassword;
    private String pendingSsid;
    private Runnable timeoutRunnable;
    private boolean usePatternMatch;
    private WifiApCallback wifiApCallback;
    private WifiManager wifiManager;
    public final String TAG = "WifiApConnector";
    private int connectTimes = 0;
    private final int MAX_CONNECT_TIME = 3;
    private final long RETRY_INTERVAL_MS = 2000;
    private final long HARMONY_UNAVAILABLE_CLEANUP_DELAY_MS = 3000;
    private final int MAX_SCAN_WAIT_COUNT = 20;
    private final int MAX_SCAN_WAIT_COUNT_HARMONY = 36;
    private final long SCAN_WAIT_INTERVAL_MS = 1000;
    private final long MIN_SCAN_TRIGGER_INTERVAL_MS = 15000;
    private final long MIN_CONNECT_AFTER_SCAN_MS = 2000;
    private final long MAX_SCAN_RESULT_AGE_MS = 10000;
    private final int MAX_CONSECUTIVE_SCAN_START_FAILURE_COUNT = 3;
    private final long CONNECT_TIME_OUT = 60000;
    private final long CONNECT_TIME_OUT_HARMONY = 120000;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final int NET_ERROR = 1001;
    private final int NET_FAIL = 1002;
    private final int WIFI_FAIL = 1003;
    private final int SET_NET_FAIL = 1004;
    private final int CONNECT_FAIL_MAX = 1005;
    private final int CONNECT_TIME_OUT_FAIL = 1006;
    private final int AP_REACHABILITY_PORT = 80;
    private final int AP_REACHABILITY_MAX_ATTEMPTS = 6;
    private final long AP_REACHABILITY_INTERVAL_MS = 500;
    private final int AP_REACHABILITY_TIMEOUT_MS = 1500;
    private final AtomicBoolean isReachabilityProbing = new AtomicBoolean(false);
    private final BroadcastReceiver postConnectionReceiver = new BroadcastReceiver() { // from class: com.eyevue.glassapp.helper.WifiApConnector.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.wifi.action.WIFI_NETWORK_SUGGESTION_POST_CONNECTION".equals(intent.getAction())) {
                r59.e("WifiApConnector", "收到 WiFi Suggestion 连接广播，当前 Specifier 流程忽略");
            }
        }
    };

    /* JADX INFO: renamed from: com.eyevue.glassapp.helper.WifiApConnector$1, reason: invalid class name */
    public class AnonymousClass1 extends ConnectivityManager.NetworkCallback {
        final /* synthetic */ int val$sessionId;

        public AnonymousClass1(final int val$sessionId) {
            this.val$sessionId = val$sessionId;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onUnavailable$0(int i) {
            if (WifiApConnector.this.isCurrentSession(i) && Build.VERSION.SDK_INT >= 29) {
                WifiApConnector.this.postConnectTimeout(i);
                WifiApConnector wifiApConnector = WifiApConnector.this;
                wifiApConnector.connectAfterTargetScanResult(wifiApConnector.pendingSsid, WifiApConnector.this.pendingPassword, 0, i);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@kya Network network) {
            ConnectivityManager connectivityManager;
            super.onAvailable(network);
            if (WifiApConnector.this.isCurrentSession(this.val$sessionId) && (connectivityManager = WifiApConnector.this.connectivityManager) != null) {
                WifiApConnector.this.removeConnectTimeout();
                connectivityManager.bindProcessToNetwork(network);
                r59.e("WifiApConnector", "WiFi 连接成功: " + WifiApConnector.this.pendingSsid);
                WifiApConnector.this.checkNetworkCapabilities(network);
                WifiApConnector.this.notifyApConnectedWhenReachable(this.val$sessionId);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(@kya Network network, @kya NetworkCapabilities caps) {
            super.onCapabilitiesChanged(network, caps);
            if (WifiApConnector.this.isCurrentSession(this.val$sessionId)) {
                WifiApConnector.this.checkNetworkCapabilities(network);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@kya Network network) {
            super.onLost(network);
            if (WifiApConnector.this.isCurrentSession(this.val$sessionId)) {
                WifiApConnector.this.isReachabilityProbing.set(false);
                r59.e("WifiApConnector", "WiFi 连接丢失");
                WifiApConnector.this.notifyErrorAndEndSession(this.val$sessionId, "WiFi 连接已断开");
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            super.onUnavailable();
            if (WifiApConnector.this.isCurrentSession(this.val$sessionId)) {
                WifiApConnector.this.isReachabilityProbing.set(false);
                r59.e("WifiApConnector", "网络不可用, 重试次数: " + WifiApConnector.this.connectTimes);
                if (WifiApConnector.this.connectTimes >= 3) {
                    ToastUtils.showShort(WifiApConnector.this.mContext.getString(R.string.eyevue_failed_tip) + ou6.a.d + 1005);
                    WifiApConnector.this.notifyErrorAndEndSession(this.val$sessionId, "连接失败，已达最大重试次数");
                    return;
                }
                WifiApConnector.access$708(WifiApConnector.this);
                if (WifiApConnector.this.isHarmonyConnection || WifiApConnector.this.isXiaomiConnection) {
                    WifiApConnector.this.usePatternMatch = false;
                } else if (WifiApConnector.this.isColorOsConnection) {
                    WifiApConnector wifiApConnector = WifiApConnector.this;
                    wifiApConnector.usePatternMatch = true ^ wifiApConnector.usePatternMatch;
                } else {
                    WifiApConnector.this.usePatternMatch = true;
                }
                WifiApConnector.this.removeConnectTimeout();
                Handler handler = WifiApConnector.this.handler;
                final int i = this.val$sessionId;
                handler.postDelayed(new Runnable() { // from class: com.eyevue.glassapp.helper.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onUnavailable$0(i);
                    }
                }, 2000L);
            }
        }
    }

    public interface WifiApCallback {
        void onApWifiConnected();

        void onError(String message);
    }

    public WifiApConnector(Context context) {
        this.mContext = context;
    }

    public static /* synthetic */ int access$708(WifiApConnector wifiApConnector) {
        int i = wifiApConnector.connectTimes;
        wifiApConnector.connectTimes = i + 1;
        return i;
    }

    private void bindToCurrentWifiNetwork() {
        ConnectivityManager connectivityManager = this.connectivityManager;
        if (connectivityManager == null) {
            return;
        }
        try {
            Network[] allNetworks = connectivityManager.getAllNetworks();
            if (allNetworks == null) {
                return;
            }
            for (Network network : allNetworks) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                    connectivityManager.bindProcessToNetwork(network);
                    checkNetworkCapabilities(network);
                    return;
                }
            }
        } catch (Exception e) {
            r59.e("WifiApConnector", "绑定当前 WiFi 网络失败: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkNetworkCapabilities(Network network) {
        ConnectivityManager connectivityManager = this.connectivityManager;
        if (connectivityManager == null) {
            return;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
        if (networkCapabilities != null) {
            Log.e("WifiApConnector", networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16) ? "网络验证：具备互联网访问权限" : "网络验证：局域网连接（AP 热点预期行为）");
        } else {
            Log.e("WifiApConnector", "网络验证：无法获取网络能力");
        }
    }

    private void clearNetworkCallbackReferenceIfSame(ConnectivityManager.NetworkCallback callback) {
        if (this.networkCallback != callback) {
            return;
        }
        this.isRegisterNetwork = false;
        this.networkCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @smd(api = 29)
    public void connectAfterTargetScanResult(final String ssid, final String password, final int waitCount, final int sessionId) {
        if (isCurrentSession(sessionId)) {
            int maxScanWaitCount = getMaxScanWaitCount();
            if (shouldTriggerScan(waitCount)) {
                if (startScanSafe()) {
                    this.consecutiveScanStartFailureCount = 0;
                } else {
                    this.consecutiveScanStartFailureCount++;
                    r59.e("WifiApConnector", "连续触发 WiFi 扫描失败次数: " + this.consecutiveScanStartFailureCount);
                }
            }
            ScanResult scanResultFindTargetScanResult = findTargetScanResult(ssid);
            if (scanResultFindTargetScanResult != null && shouldWaitForScanSettled()) {
                r59.e("WifiApConnector", "主动扫描已启动并扫描到目标热点，等待系统扫描结果稳定后再拉起连接页: " + ssid);
                this.handler.postDelayed(new Runnable() { // from class: xrh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$connectAfterTargetScanResult$1(ssid, password, waitCount, sessionId);
                    }
                }, 1000L);
                return;
            }
            if (scanResultFindTargetScanResult != null) {
                r59.e("WifiApConnector", "准备发起 WiFi 连接: " + ssid + ", 已等待扫描次数: " + waitCount + ", 最大等待次数: " + maxScanWaitCount);
                connectWithSpecifier(ssid, password, scanResultFindTargetScanResult, sessionId);
                return;
            }
            if (this.consecutiveScanStartFailureCount >= 3) {
                r59.e("WifiApConnector", "连续 3 次触发 WiFi 扫描失败，直接拉起系统连接: " + ssid);
                connectWithSpecifier(ssid, password, null, sessionId);
                return;
            }
            if (waitCount < maxScanWaitCount) {
                this.handler.postDelayed(new Runnable() { // from class: yrh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$connectAfterTargetScanResult$2(ssid, password, waitCount, sessionId);
                    }
                }, 1000L);
                return;
            }
            r59.e("WifiApConnector", "准备发起 WiFi 连接: " + ssid + ", 已等待扫描次数: " + waitCount + ", 最大等待次数: " + maxScanWaitCount);
            connectWithSpecifier(ssid, password, null, sessionId);
        }
    }

    private void connectLegacy(String ssid, String password, int sessionId) {
        if (isCurrentSession(sessionId)) {
            WifiManager wifiManager = this.wifiManager;
            if (wifiManager == null) {
                ToastUtils.showShort(this.mContext.getString(R.string.eyevue_failed_tip) + ou6.a.d + 1003);
                notifyErrorAndEndSession(sessionId, "WiFi 服务不可用");
                return;
            }
            if (!wifiManager.isWifiEnabled()) {
                this.wifiManager.setWifiEnabled(true);
            }
            List<WifiConfiguration> configuredNetworks = this.wifiManager.getConfiguredNetworks();
            if (configuredNetworks != null) {
                for (WifiConfiguration wifiConfiguration : configuredNetworks) {
                    String str = wifiConfiguration.SSID;
                    if (str != null) {
                        if (str.equals("\"" + ssid + "\"")) {
                            this.wifiManager.removeNetwork(wifiConfiguration.networkId);
                        }
                    }
                }
            }
            WifiConfiguration wifiConfiguration2 = new WifiConfiguration();
            wifiConfiguration2.SSID = "\"" + ssid + "\"";
            wifiConfiguration2.preSharedKey = "\"" + password + "\"";
            wifiConfiguration2.allowedKeyManagement.set(1);
            wifiConfiguration2.allowedAuthAlgorithms.set(0);
            wifiConfiguration2.allowedGroupCiphers.set(3);
            wifiConfiguration2.allowedGroupCiphers.set(2);
            wifiConfiguration2.allowedPairwiseCiphers.set(2);
            wifiConfiguration2.allowedPairwiseCiphers.set(1);
            wifiConfiguration2.allowedProtocols.set(1);
            wifiConfiguration2.allowedProtocols.set(0);
            int iAddNetwork = this.wifiManager.addNetwork(wifiConfiguration2);
            if (iAddNetwork == -1) {
                r59.e("WifiApConnector", "添加网络配置失败");
                ToastUtils.showShort(this.mContext.getString(R.string.eyevue_failed_tip) + ou6.a.d + 1004);
                notifyErrorAndEndSession(sessionId, "配置网络失败");
                return;
            }
            this.wifiManager.disconnect();
            boolean zEnableNetwork = this.wifiManager.enableNetwork(iAddNetwork, true);
            this.wifiManager.reconnect();
            r59.e("WifiApConnector", "enableNetwork: " + zEnableNetwork + ", ssid: " + ssid);
        }
    }

    @smd(api = 29)
    private void connectWithSpecifier(String ssid, String password, ScanResult targetResult, int sessionId) {
        if (isCurrentSession(sessionId)) {
            unregisterNetworkCallback();
            if (targetResult != null) {
                this.pendingBssid = targetResult.BSSID;
            }
            postConnectTimeout(sessionId);
            ConnectivityManager connectivityManager = this.connectivityManager;
            if (connectivityManager == null) {
                ToastUtils.showShort(this.mContext.getString(R.string.eyevue_failed_tip) + ou6.a.d + 1001);
                notifyErrorAndEndSession(sessionId, "网络服务不可用");
                return;
            }
            WifiNetworkSpecifier.Builder wpa2Passphrase = vrh.a().setWpa2Passphrase(password);
            if (this.usePatternMatch) {
                wpa2Passphrase.setSsidPattern(new PatternMatcher(ssid, 0));
            } else {
                wpa2Passphrase.setSsid(ssid);
            }
            setTargetBssidIfAvailable(wpa2Passphrase, targetResult);
            this.networkRequest = new NetworkRequest.Builder().addTransportType(1).removeCapability(12).setNetworkSpecifier(wpa2Passphrase.build()).build();
            try {
                ConnectivityManager.NetworkCallback networkCallbackCreateNetworkCallback = createNetworkCallback(sessionId);
                this.networkCallback = networkCallbackCreateNetworkCallback;
                this.isRegisterNetwork = true;
                connectivityManager.requestNetwork(this.networkRequest, networkCallbackCreateNetworkCallback);
                StringBuilder sb = new StringBuilder();
                sb.append("已发起网络连接请求: ");
                sb.append(ssid);
                sb.append(", 匹配模式: ");
                sb.append(this.usePatternMatch ? "LiteralPatternSsid" : "ExactSsid");
                r59.e("WifiApConnector", sb.toString());
            } catch (Exception e) {
                this.isRegisterNetwork = false;
                this.networkCallback = null;
                r59.e("WifiApConnector", "发起网络连接请求失败: " + e.getMessage());
                ToastUtils.showShort(this.mContext.getString(R.string.eyevue_failed_tip) + ou6.a.d + 1002);
                notifyErrorAndEndSession(sessionId, "发起网络连接请求失败");
            }
        }
    }

    private ConnectivityManager.NetworkCallback createNetworkCallback(int sessionId) {
        return new AnonymousClass1(sessionId);
    }

    private void ensureManagers() {
        if (this.wifiManager == null) {
            this.wifiManager = (WifiManager) this.mContext.getSystemService("wifi");
        }
        if (this.connectivityManager == null) {
            this.connectivityManager = (ConnectivityManager) BaseApplication.getInstance().getSystemService("connectivity");
        }
    }

    private void ensureWifiEnabled() {
        WifiManager wifiManager = this.wifiManager;
        if (wifiManager == null || wifiManager.isWifiEnabled()) {
            return;
        }
        r59.e("WifiApConnector", "打开 WiFi 开关结果: " + this.wifiManager.setWifiEnabled(true));
    }

    private String extractHost(String baseUrl) {
        if (baseUrl == null || baseUrl.trim().isEmpty()) {
            return "";
        }
        String strTrim = baseUrl.trim();
        if (strTrim.startsWith("http://")) {
            strTrim = strTrim.substring(7);
        } else if (strTrim.startsWith("https://")) {
            strTrim = strTrim.substring(8);
        }
        int iIndexOf = strTrim.indexOf(47);
        return iIndexOf >= 0 ? strTrim.substring(0, iIndexOf) : strTrim;
    }

    private ScanResult findTargetScanResult(String ssid) {
        WifiManager wifiManager = this.wifiManager;
        if (wifiManager == null) {
            return null;
        }
        try {
            List<ScanResult> scanResults = wifiManager.getScanResults();
            if (scanResults == null) {
                return null;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            ScanResult scanResult = null;
            for (ScanResult scanResult2 : scanResults) {
                if (scanResult2 != null && ssid.equals(scanResult2.SSID)) {
                    long scanResultAgeMs = getScanResultAgeMs(scanResult2, jElapsedRealtime);
                    if (scanResultAgeMs >= 0 && scanResultAgeMs > 10000) {
                        r59.e("WifiApConnector", "忽略过期目标热点扫描缓存: " + ssid + ", bssid: " + scanResult2.BSSID + ", ageMs: " + scanResultAgeMs);
                    } else if (scanResult == null || scanResult2.level > scanResult.level) {
                        scanResult = scanResult2;
                    }
                }
            }
            if (scanResult != null) {
                r59.e("WifiApConnector", "扫描到目标热点: " + ssid + ", bssid: " + scanResult.BSSID + ", level: " + scanResult.level + ", ageMs: " + getScanResultAgeMs(scanResult, jElapsedRealtime) + ", capabilities: " + scanResult.capabilities);
            }
            return scanResult;
        } catch (Exception e) {
            r59.e("WifiApConnector", "读取 WiFi 扫描结果失败: " + e.getMessage());
            return null;
        }
    }

    private long getConnectTimeoutMs() {
        return this.isHarmonyConnection ? 120000L : 60000L;
    }

    private int getMaxScanWaitCount() {
        return this.isHarmonyConnection ? 36 : 20;
    }

    private String getRomName(boolean harmonyOs, boolean honorPhone, boolean colorOs, boolean xiaomiPhone) {
        if (honorPhone) {
            return bh9.a.b;
        }
        if (harmonyOs) {
            return "HarmonyOS";
        }
        if (xiaomiPhone) {
            return "Xiaomi/Redmi";
        }
        return colorOs ? "ColorOS" : "Non-Harmony/HONOR/ColorOS/Xiaomi";
    }

    private long getScanResultAgeMs(ScanResult result, long nowUs) {
        long j = result.timestamp;
        if (j <= 0) {
            return -1L;
        }
        return Math.max(0L, (nowUs - j) / 1000);
    }

    private String getSystemProperty(String key) {
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, key);
            if (objInvoke == null) {
                return null;
            }
            return objInvoke.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    private boolean isColorOs() {
        String systemProperty = getSystemProperty(i.x);
        if (systemProperty != null && systemProperty.toLowerCase(Locale.US).contains("coloros")) {
            return true;
        }
        String str = Build.BRAND;
        String lowerCase = str == null ? "" : str.toLowerCase(Locale.US);
        String str2 = Build.MANUFACTURER;
        String lowerCase2 = str2 == null ? "" : str2.toLowerCase(Locale.US);
        String str3 = Build.DISPLAY;
        return lowerCase.contains("oppo") || lowerCase.contains("realme") || lowerCase.contains("oneplus") || lowerCase2.contains("oppo") || lowerCase2.contains("realme") || lowerCase2.contains("oneplus") || (str3 != null ? str3.toLowerCase(Locale.US) : "").contains("coloros");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isCurrentSession(int sessionId) {
        return sessionId == this.connectSessionId;
    }

    private boolean isHarmonyOs() {
        try {
            Object objInvoke = Class.forName("com.huawei.system.BuildEx").getMethod("getOsBrand", null).invoke(null, null);
            if (objInvoke != null && "Harmony".equalsIgnoreCase(objInvoke.toString())) {
                return true;
            }
        } catch (Exception unused) {
        }
        String str = Build.DISPLAY;
        String lowerCase = str == null ? "" : str.toLowerCase();
        String str2 = Build.VERSION.INCREMENTAL;
        String lowerCase2 = str2 != null ? str2.toLowerCase() : "";
        return lowerCase.contains("harmony") || lowerCase.contains("hongmeng") || lowerCase2.contains("harmony") || lowerCase2.contains("hongmeng");
    }

    private boolean isHonorPhone() {
        String str = Build.BRAND;
        String lowerCase = str == null ? "" : str.toLowerCase(Locale.US);
        String str2 = Build.MANUFACTURER;
        return lowerCase.contains("honor") || (str2 != null ? str2.toLowerCase(Locale.US) : "").contains("honor");
    }

    private boolean isHostReachable(String host, int port, int timeoutMs) {
        try {
            Socket socket = new Socket();
            try {
                socket.connect(new InetSocketAddress(host, port), timeoutMs);
                socket.close();
                return true;
            } catch (Throwable th) {
                try {
                    socket.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean isLocationEnabled() {
        if (Build.VERSION.SDK_INT < 28) {
            return true;
        }
        try {
            LocationManager locationManager = (LocationManager) this.mContext.getSystemService(FirebaseAnalytics.d.s);
            return locationManager != null && locationManager.isLocationEnabled();
        } catch (Exception e) {
            r59.e("WifiApConnector", "检测定位开关失败: " + e.getMessage());
            return true;
        }
    }

    private boolean isUnavailableBssid(String bssid) {
        return bssid == null || "02:00:00:00:00:00".equalsIgnoreCase(bssid);
    }

    private boolean isXiaomiPhone() {
        String str = Build.BRAND;
        String lowerCase = str == null ? "" : str.toLowerCase(Locale.US);
        String str2 = Build.MANUFACTURER;
        String lowerCase2 = str2 != null ? str2.toLowerCase(Locale.US) : "";
        return lowerCase.contains("xiaomi") || lowerCase.contains("redmi") || lowerCase2.contains("xiaomi") || lowerCase2.contains("redmi");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$connectAfterTargetScanResult$1(String str, String str2, int i, int i2) {
        connectAfterTargetScanResult(str, str2, i + 1, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$connectAfterTargetScanResult$2(String str, String str2, int i, int i2) {
        connectAfterTargetScanResult(str, str2, i + 1, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$connectApwifi$0() {
        ToastUtils.showShort(R.string.string_open_location_tip);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyApConnectedWhenReachable$6(long j, int i, boolean z) {
        this.isReachabilityProbing.set(false);
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (!isCurrentSession(i)) {
            r59.e("WifiApConnector", "AP reachability probe aborted: session changed, elapsed=" + jCurrentTimeMillis + "ms");
            return;
        }
        if (!z) {
            ToastUtils.showShort(R.string.eyevue_network_loss);
            r59.e("WifiApConnector", "AP reachability probe failed, elapsed=" + jCurrentTimeMillis + "ms");
            notifyErrorAndEndSession(i, "AP网络未就绪");
            return;
        }
        r59.e("WifiApConnector", "AP reachability probe success, elapsed=" + jCurrentTimeMillis + "ms");
        if (System.currentTimeMillis() - this.lastApWifiSuccessTime < 1000) {
            return;
        }
        this.lastApWifiSuccessTime = System.currentTimeMillis();
        WifiApCallback wifiApCallback = this.wifiApCallback;
        if (wifiApCallback != null) {
            wifiApCallback.onApWifiConnected();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyApConnectedWhenReachable$7(String str, final long j, final int i) {
        final boolean zWaitForHostReachable = waitForHostReachable(str, 80, 6, 500L);
        runOnUi(new Runnable() { // from class: ash
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$notifyApConnectedWhenReachable$6(j, i, zWaitForHostReachable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyErrorAndEndSession$5(WifiApCallback wifiApCallback, String str) {
        if (wifiApCallback != null) {
            wifiApCallback.onError(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyIfAlreadyConnectedToTarget$4(int i) {
        WifiApCallback wifiApCallback;
        if (!isCurrentSession(i) || (wifiApCallback = this.wifiApCallback) == null) {
            return;
        }
        wifiApCallback.onApWifiConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$postConnectTimeout$3(int i) {
        if (isCurrentSession(i)) {
            r59.e("WifiApConnector", "连接超时");
            ToastUtils.showShort(this.mContext.getString(R.string.eyevue_failed_tip) + ou6.a.d + 1006);
            notifyErrorAndEndSession(i, "连接超时");
        }
    }

    private String normalizeSsid(String ssid) {
        if (ssid == null) {
            return null;
        }
        return (ssid.length() >= 2 && ssid.startsWith("\"") && ssid.endsWith("\"")) ? ssid.substring(1, ssid.length() - 1) : ssid;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyApConnectedWhenReachable(final int sessionId) {
        if (isCurrentSession(sessionId)) {
            if (!this.isReachabilityProbing.compareAndSet(false, true)) {
                r59.e("WifiApConnector", "AP reachability probe skipped: probing in progress");
                return;
            }
            final String strExtractHost = extractHost(f00.e0);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            r59.e("WifiApConnector", "AP reachability probe start, host=" + strExtractHost + ", port=80");
            k.getCachedPool().execute(new Runnable() { // from class: dsh
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$notifyApConnectedWhenReachable$7(strExtractHost, jCurrentTimeMillis, sessionId);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyErrorAndEndSession(int sessionId, String message) {
        notifyErrorAndEndSession(sessionId, message, true);
    }

    private boolean notifyIfAlreadyConnectedToTarget(final int sessionId) {
        WifiManager wifiManager;
        if (isCurrentSession(sessionId) && (wifiManager = this.wifiManager) != null) {
            try {
                WifiInfo connectionInfo = wifiManager.getConnectionInfo();
                if (connectionInfo == null) {
                    return false;
                }
                String strNormalizeSsid = normalizeSsid(connectionInfo.getSSID());
                String bssid = connectionInfo.getBSSID();
                String str = this.pendingSsid;
                boolean z = str != null && str.equals(strNormalizeSsid);
                boolean z2 = this.pendingBssid == null || isUnavailableBssid(bssid) || this.pendingBssid.equalsIgnoreCase(bssid);
                if (!z || !z2) {
                    r59.e("WifiApConnector", "Harmony/HONOR 延迟重试前检查当前 WiFi 未命中目标: ssid=" + strNormalizeSsid + ", bssid=" + bssid);
                    return false;
                }
                removeConnectTimeout();
                bindToCurrentWifiNetwork();
                r59.e("WifiApConnector", "Harmony/HONOR 延迟重试前已连接目标热点，跳过二次拉起系统页: " + strNormalizeSsid + ", bssid=" + bssid);
                if (System.currentTimeMillis() - this.lastApWifiSuccessTime < 1000) {
                    return true;
                }
                this.lastApWifiSuccessTime = System.currentTimeMillis();
                runOnUi(new Runnable() { // from class: csh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$notifyIfAlreadyConnectedToTarget$4(sessionId);
                    }
                });
                return true;
            } catch (Exception e) {
                r59.e("WifiApConnector", "检查当前 WiFi 是否已连接目标热点失败: " + e.getMessage());
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postConnectTimeout(final int sessionId) {
        removeConnectTimeout();
        Runnable runnable = new Runnable() { // from class: bsh
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$postConnectTimeout$3(sessionId);
            }
        };
        this.timeoutRunnable = runnable;
        this.handler.postDelayed(runnable, getConnectTimeoutMs());
    }

    private void registerPostConnectionReceiver() {
        if (this.isRegisterPost) {
            return;
        }
        this.isRegisterPost = true;
        this.mContext.registerReceiver(this.postConnectionReceiver, new IntentFilter("android.net.wifi.action.WIFI_NETWORK_SUGGESTION_POST_CONNECTION"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeConnectTimeout() {
        Runnable runnable = this.timeoutRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
            this.timeoutRunnable = null;
        }
    }

    private void runOnUi(Runnable r) {
        k.runOnUiThread(r);
    }

    @smd(api = 29)
    private void setTargetBssidIfAvailable(WifiNetworkSpecifier.Builder builder, ScanResult targetResult) {
        String str;
        if (targetResult == null || (str = targetResult.BSSID) == null) {
            return;
        }
        try {
            builder.setBssid(MacAddress.fromString(str));
            r59.e("WifiApConnector", "指定目标热点 BSSID: " + targetResult.BSSID);
        } catch (Exception e) {
            r59.e("WifiApConnector", "指定目标热点 BSSID 失败: " + e.getMessage());
        }
    }

    private boolean shouldTriggerScan(int waitCount) {
        return waitCount == 0 || System.currentTimeMillis() - this.lastScanTriggerTime >= 15000;
    }

    private boolean shouldWaitForScanSettled() {
        return this.lastScanStartedTime > 0 && System.currentTimeMillis() - this.lastScanStartedTime < 2000;
    }

    private boolean startScanSafe() {
        if (this.wifiManager == null) {
            return false;
        }
        try {
            this.lastScanTriggerTime = System.currentTimeMillis();
            boolean zStartScan = this.wifiManager.startScan();
            if (zStartScan) {
                this.lastScanStartedTime = this.lastScanTriggerTime;
                r59.e("WifiApConnector", "触发 WiFi 扫描: true");
            } else {
                r59.e("WifiApConnector", "触发 WiFi 扫描: false（可能被系统限频，继续使用已有扫描结果轮询）");
            }
            List<ScanResult> scanResults = this.wifiManager.getScanResults();
            if (scanResults != null) {
                r59.e("WifiApConnector", "当前扫描结果数量: " + scanResults.size());
            }
            return zStartScan;
        } catch (Exception e) {
            r59.e("WifiApConnector", "触发 WiFi 扫描失败: " + e.getMessage());
            return false;
        }
    }

    private void unbindProcessNetworkSafe() {
        ConnectivityManager connectivityManager = this.connectivityManager;
        if (connectivityManager == null) {
            return;
        }
        try {
            connectivityManager.bindProcessToNetwork(null);
        } catch (Exception e) {
            r59.e("WifiApConnector", "解绑进程网络失败: " + e.getMessage());
        }
    }

    private void unregisterNetworkCallback() {
        if (this.isRegisterNetwork) {
            this.isRegisterNetwork = false;
            ConnectivityManager connectivityManager = this.connectivityManager;
            ConnectivityManager.NetworkCallback networkCallback = this.networkCallback;
            this.networkCallback = null;
            if (connectivityManager == null || networkCallback == null) {
                return;
            }
            try {
                connectivityManager.unregisterNetworkCallback(networkCallback);
            } catch (Exception e) {
                r59.e("WifiApConnector", "注销 networkCallback 失败: " + e.getMessage());
            }
        }
    }

    private boolean waitForHostReachable(String host, int port, int maxAttempts, long intervalMs) {
        if (host == null || host.trim().isEmpty()) {
            r59.e("WifiApConnector", "AP reachability probe failed: empty host");
            return false;
        }
        int i = 0;
        while (i < maxAttempts) {
            i++;
            if (isHostReachable(host, port, 1500)) {
                r59.e("WifiApConnector", "AP reachability probe attempt " + i + rc4.b + maxAttempts + " success");
                return true;
            }
            r59.e("WifiApConnector", "AP reachability probe attempt " + i + rc4.b + maxAttempts + " failed");
            try {
                Thread.sleep(intervalMs);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                r59.e("WifiApConnector", "AP reachability probe interrupted");
            }
        }
        return false;
    }

    public void connectApwifi(String ssid, String password, WifiApCallback callback) {
        int i = this.connectSessionId + 1;
        this.connectSessionId = i;
        this.handler.removeCallbacksAndMessages(null);
        unregisterNetworkCallback();
        ensureManagers();
        unbindProcessNetworkSafe();
        this.wifiApCallback = callback;
        this.pendingSsid = ssid;
        this.pendingPassword = password;
        this.connectTimes = 0;
        this.isReachabilityProbing.set(false);
        this.consecutiveScanStartFailureCount = 0;
        this.lastScanTriggerTime = 0L;
        this.lastScanStartedTime = 0L;
        boolean zIsHonorPhone = isHonorPhone();
        boolean z = isHarmonyOs() || zIsHonorPhone;
        boolean zIsColorOs = isColorOs();
        boolean zIsXiaomiPhone = isXiaomiPhone();
        this.isHarmonyConnection = z;
        this.isColorOsConnection = zIsColorOs;
        this.isXiaomiConnection = zIsXiaomiPhone;
        this.usePatternMatch = (z || zIsColorOs || zIsXiaomiPhone) ? false : true;
        StringBuilder sb = new StringBuilder();
        sb.append("系统识别: ");
        sb.append(getRomName(z, zIsHonorPhone, zIsColorOs, zIsXiaomiPhone));
        sb.append(", 首次匹配模式: ");
        sb.append(this.usePatternMatch ? "Pattern" : "ExactSsid");
        r59.e("WifiApConnector", sb.toString());
        if (Build.VERSION.SDK_INT < 29) {
            r59.e("WifiApConnector", "connectToWifi: Android Q 以下");
            postConnectTimeout(i);
            connectLegacy(ssid, password, i);
            return;
        }
        r59.e("WifiApConnector", "connectToWifi: Android Q+");
        if (!isLocationEnabled()) {
            runOnUi(new Runnable() { // from class: wrh
                @Override // java.lang.Runnable
                public final void run() {
                    WifiApConnector.lambda$connectApwifi$0();
                }
            });
            notifyErrorAndEndSession(i, "请先打开定位后再连接热点");
        } else {
            postConnectTimeout(i);
            ensureWifiEnabled();
            connectAfterTargetScanResult(ssid, password, 0, i);
        }
    }

    public void disconnectAp() {
        this.connectSessionId++;
        this.connectTimes = 3;
        this.isReachabilityProbing.set(false);
        this.handler.removeCallbacksAndMessages(null);
        unregisterNetworkCallback();
        if (this.connectivityManager != null) {
            unbindProcessNetworkSafe();
            this.connectivityManager = null;
        }
        this.wifiManager = null;
        this.wifiApCallback = null;
        this.pendingSsid = null;
        this.pendingPassword = null;
        this.pendingBssid = null;
        if (this.isRegisterPost) {
            this.isRegisterPost = false;
            try {
                this.mContext.unregisterReceiver(this.postConnectionReceiver);
            } catch (Exception e) {
                r59.e("WifiApConnector", "注销 postConnectionReceiver 失败: " + e.getMessage());
            }
        }
    }

    public void init() {
        this.wifiManager = (WifiManager) this.mContext.getSystemService("wifi");
        this.connectivityManager = (ConnectivityManager) BaseApplication.getInstance().getSystemService("connectivity");
        this.connectTimes = 0;
        registerPostConnectionReceiver();
    }

    private void notifyErrorAndEndSession(int sessionId, final String message, boolean unregisterImmediately) {
        if (isCurrentSession(sessionId)) {
            final WifiApCallback wifiApCallback = this.wifiApCallback;
            this.isReachabilityProbing.set(false);
            removeConnectTimeout();
            if (unregisterImmediately) {
                unregisterNetworkCallback();
            }
            unbindProcessNetworkSafe();
            this.connectSessionId++;
            runOnUi(new Runnable() { // from class: zrh
                @Override // java.lang.Runnable
                public final void run() {
                    WifiApConnector.lambda$notifyErrorAndEndSession$5(wifiApCallback, message);
                }
            });
        }
    }
}
