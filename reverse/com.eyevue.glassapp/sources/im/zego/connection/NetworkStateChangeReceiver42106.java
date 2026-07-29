package im.zego.connection;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.CellSignalStrength;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class NetworkStateChangeReceiver42106 extends BroadcastReceiver {
    private int mCellSignalDbm = 0;
    private int mCellSignalLevel = 0;
    private Context mContext;
    private PhoneStateListener mPhoneStateListener;
    private TelephonyManager mTelephonyManager;
    private long mThis;

    private int calculateCdmaSignalLevel(int dbm) {
        if (dbm >= -89) {
            return 4;
        }
        if (dbm >= -97) {
            return 3;
        }
        if (dbm >= -105) {
            return 2;
        }
        return dbm >= -113 ? 1 : 0;
    }

    private int calculateGsmSignalLevel(int asu) {
        if (asu <= 2 || asu == 99) {
            return 0;
        }
        if (asu >= 12) {
            return 4;
        }
        if (asu >= 8) {
            return 3;
        }
        return asu >= 5 ? 2 : 1;
    }

    private void getCachedCellSignalInfo() {
        TelephonyManager telephonyManager;
        if (Build.VERSION.SDK_INT < 28 || (telephonyManager = this.mTelephonyManager) == null) {
            return;
        }
        try {
            SignalStrength signalStrength = telephonyManager.getSignalStrength();
            if (signalStrength != null) {
                int[] cellSignalDetail = getCellSignalDetail(signalStrength);
                this.mCellSignalDbm = cellSignalDetail[0];
                this.mCellSignalLevel = cellSignalDetail[1];
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private int[] getCellSignalDetail(SignalStrength signalStrength) {
        int iCalculateCdmaSignalLevel;
        int level;
        int i = 0;
        try {
            if (signalStrength == null) {
                return new int[]{0, 0};
            }
            try {
                int i2 = Build.VERSION.SDK_INT;
                try {
                    if (i2 >= 29) {
                        List cellSignalStrengths = signalStrength.getCellSignalStrengths();
                        if (cellSignalStrengths.size() > 0) {
                            int dbm = ((CellSignalStrength) cellSignalStrengths.get(0)).getDbm();
                            level = ((CellSignalStrength) cellSignalStrengths.get(0)).getLevel();
                            i = dbm;
                        } else {
                            level = 0;
                        }
                    } else {
                        if (signalStrength.isGsm()) {
                            int gsmSignalStrength = signalStrength.getGsmSignalStrength();
                            if (gsmSignalStrength < 0 || gsmSignalStrength > 31) {
                                iCalculateCdmaSignalLevel = 0;
                            } else {
                                int i3 = (gsmSignalStrength * 2) - 113;
                                try {
                                    iCalculateCdmaSignalLevel = calculateGsmSignalLevel(gsmSignalStrength);
                                    i = i3;
                                } catch (Exception e) {
                                    e = e;
                                    iCalculateCdmaSignalLevel = 0;
                                    i = i3;
                                    e.printStackTrace();
                                    return new int[]{i, iCalculateCdmaSignalLevel};
                                } catch (Throwable unused) {
                                    iCalculateCdmaSignalLevel = 0;
                                    i = i3;
                                }
                            }
                        } else {
                            int cdmaDbm = signalStrength.getCdmaDbm();
                            iCalculateCdmaSignalLevel = calculateCdmaSignalLevel(cdmaDbm);
                            i = cdmaDbm;
                        }
                        try {
                            level = signalStrength.getLevel();
                        } catch (Exception e2) {
                            e = e2;
                            e.printStackTrace();
                            return new int[]{i, iCalculateCdmaSignalLevel};
                        }
                    }
                    return new int[]{i, level};
                } catch (Exception e3) {
                    e = e3;
                    iCalculateCdmaSignalLevel = 0;
                    i = i2;
                } catch (Throwable unused2) {
                    iCalculateCdmaSignalLevel = 0;
                    i = i2;
                }
            } catch (Exception e4) {
                e = e4;
                iCalculateCdmaSignalLevel = 0;
            } catch (Throwable unused3) {
                iCalculateCdmaSignalLevel = 0;
            }
        } catch (Throwable unused4) {
        }
        return new int[]{i, iCalculateCdmaSignalLevel};
    }

    private int getNetTypeDetail(NetworkInfo ni) {
        int type = ni.getType();
        if (type != 0) {
            if (type != 1) {
                return type != 9 ? 32 : 1;
            }
            return 2;
        }
        switch (ni.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return 3;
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
                return 4;
            case 13:
            case 18:
                return 5;
            case 19:
            default:
                return 32;
            case 20:
                return 6;
        }
    }

    public static native void onNetTypeChanged(long pThis, int nt, int active_vpn, String ni);

    private void registerPhoneStateListener() {
    }

    private void unregisterPhoneStateListener() {
    }

    public void checkCurrentNetType() {
        onReceive(null, null);
    }

    public int getCellSignalDbm() {
        return this.mCellSignalDbm;
    }

    public int getCellSignalLevel() {
        return this.mCellSignalLevel;
    }

    public int getWifiSignalDbm() {
        WifiInfo connectionInfo;
        WifiManager wifiManager = (WifiManager) this.mContext.getSystemService("wifi");
        if (wifiManager == null || !wifiManager.isWifiEnabled() || (connectionInfo = wifiManager.getConnectionInfo()) == null) {
            return 0;
        }
        return connectionInfo.getRssi();
    }

    public int getWifiSignalLevel() {
        WifiInfo connectionInfo;
        WifiManager wifiManager = (WifiManager) this.mContext.getSystemService("wifi");
        if (wifiManager == null || !wifiManager.isWifiEnabled() || (connectionInfo = wifiManager.getConnectionInfo()) == null) {
            return 0;
        }
        return WifiManager.calculateSignalLevel(connectionInfo.getRssi(), 5);
    }

    public synchronized int init(Context ctx) {
        this.mContext = ctx;
        if (ctx == null) {
            return -1;
        }
        this.mTelephonyManager = (TelephonyManager) ctx.getSystemService("phone");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        this.mContext.registerReceiver(this, intentFilter);
        onReceive(null, null);
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0035  */
    /* JADX WARN: Code duplicated, block: B:23:0x0036 A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x0012, B:11:0x001c, B:13:0x0022, B:24:0x003e, B:23:0x0036), top: B:29:0x0001 }] */
    @Override // android.content.BroadcastReceiver
    public synchronized void onReceive(Context context, Intent intent) {
        NetworkInfo activeNetworkInfo;
        int i;
        String string;
        NetworkCapabilities networkCapabilities;
        try {
            Context context2 = this.mContext;
            if (context2 == null) {
                return;
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
            int netTypeDetail = 0;
            if (connectivityManager != null) {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                Network activeNetwork = connectivityManager.getActiveNetwork();
                if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null && networkCapabilities.hasTransport(4)) {
                    i = 1;
                }
                string = "";
                if (activeNetworkInfo == null) {
                    string = activeNetworkInfo.toString();
                    netTypeDetail = getNetTypeDetail(activeNetworkInfo);
                }
                onNetTypeChanged(this.mThis, netTypeDetail, i, string);
            }
            activeNetworkInfo = null;
            i = 0;
            string = "";
            if (activeNetworkInfo == null) {
                string = activeNetworkInfo.toString();
                netTypeDetail = getNetTypeDetail(activeNetworkInfo);
            }
            onNetTypeChanged(this.mThis, netTypeDetail, i, string);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setThis(long pThis) {
        this.mThis = pThis;
    }

    public synchronized int uninit() {
        Context context = this.mContext;
        if (context == null) {
            return -1;
        }
        context.unregisterReceiver(this);
        this.mContext = null;
        return 0;
    }
}
