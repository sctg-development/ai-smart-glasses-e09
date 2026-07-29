package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes4.dex */
public class zua {
    public static final String b = "NetworkParser";
    public static final String c = "wifi";
    public static final String d = "2g";
    public static final String e = "3g";
    public static final String f = "4g";
    public static final String g = "5g";
    public static final String h = "unknown";
    public static final String i = "wifi";
    public static final String j = "moblie";
    public static final String k = "no_network";

    @nrf({"StaticFieldLeak"})
    public static zua l;
    public final Context a = n9h.getAppContext();

    private zua() {
    }

    private NetworkInfo getCurNetworkInfo() {
        return ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
    }

    public static zua getInstance() {
        if (l == null) {
            l = new zua();
        }
        return l;
    }

    private String getNetworkName(int networkType) {
        r59.d("NetworkParser", "getNetworkName networkType " + networkType);
        if (networkType == 0) {
            networkType = getNetworkTypeOnQualcomm();
        }
        if (networkType == 20) {
            return "5g";
        }
        switch (networkType) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "2g";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3g";
            case 13:
                return "4g";
            default:
                return "unknown";
        }
    }

    private int getNetworkTypeOnQualcomm() {
        try {
            Class<?> cls = Class.forName("android.telephony.MSimTelephonyManager");
            Object systemService = this.a.getSystemService("phone_msim");
            Integer num = (Integer) cls.getMethod("getPreferredDataSubscription", null).invoke(systemService, null);
            num.intValue();
            return ((Integer) cls.getMethod("getNetworkType", Integer.TYPE).invoke(systemService, num)).intValue();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException | Exception unused) {
            return 0;
        }
    }

    private String getOperator() {
        try {
            String subscriberId = getTelephonyManager().getSubscriberId();
            if (subscriberId == null) {
                return "";
            }
            if (!subscriberId.startsWith("46000") && !subscriberId.startsWith("46002")) {
                if (subscriberId.startsWith("46001")) {
                    return "un";
                }
                return (subscriberId.startsWith("46003") || subscriberId.startsWith("46011")) ? "net" : "";
            }
            return "cm";
        } catch (Exception e2) {
            r59.e("NetworkParser", "[CP_DL]DownloadReceiver.onReceive Exception:" + e2.getMessage());
            return "";
        }
    }

    private String getSubType(NetworkInfo info) {
        if (info == null) {
            return null;
        }
        try {
            if (info.getType() == 0) {
                return getNetworkName(getTelephonyManager().getNetworkType());
            }
            if (info.getType() == 1) {
                return "wifi";
            }
            return null;
        } catch (Exception e2) {
            r59.e("NetworkParser", "getSubType ", e2);
            return null;
        }
    }

    private TelephonyManager getTelephonyManager() {
        return (TelephonyManager) this.a.getSystemService("phone");
    }

    public static boolean hasNetworkButWifi() {
        String networkType = getInstance().getNetworkType();
        return (networkType == null || networkType.equals("wifi")) ? false : true;
    }

    public String getNetwork() {
        return getSubType(getCurNetworkInfo());
    }

    public String getNetworkType() {
        String network = getNetwork();
        if (network == null) {
            return null;
        }
        if (!f9h.isNetworkOnline(this.a)) {
            r59.d("NetworkParser", "can't connect to the internet");
            return null;
        }
        if (network.equals("wifi")) {
            return "wifi";
        }
        return getOperator() + network;
    }

    public boolean isNetworkConnected() {
        NetworkInfo curNetworkInfo = getCurNetworkInfo();
        if (curNetworkInfo != null) {
            return curNetworkInfo.isConnected();
        }
        return false;
    }

    public String networkType() {
        try {
            NetworkInfo curNetworkInfo = getCurNetworkInfo();
            r59.d("NetworkParser", "network type is " + curNetworkInfo);
            if (curNetworkInfo == null) {
                return "no_network";
            }
            if (curNetworkInfo.getType() == 0) {
                return "moblie";
            }
            return curNetworkInfo.getType() == 1 ? "wifi" : "no_network";
        } catch (Exception e2) {
            r59.e("NetworkParser", "networkType ", e2);
            return "no_network";
        }
    }
}
