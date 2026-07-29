package com.eyevue.glassapp.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.eyevue.glassapp.bluetooth.ReConnectHelper;
import com.eyevue.glassapp.bluetooth.ota.ble.BleManager;
import com.eyevue.glassapp.bluetooth.ota.ble.interfaces.BleEventCallback;
import com.eyevue.glassapp.bluetooth.ota.ble.model.BleScanInfo;
import com.jieli.jl_bt_ota.util.ParseDataUtil;
import defpackage.c81;
import defpackage.ddf;
import defpackage.dza;
import defpackage.i24;
import defpackage.k1b;
import defpackage.m48;
import defpackage.n48;
import defpackage.oo3;
import defpackage.p31;
import defpackage.t08;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 0)
public final class ReConnectHelper {
    private static final long FAILED_DELAY = 3000;
    private static final int MSG_PROCESS_TASK = 2;
    private static final int MSG_RECONNECT_TIMEOUT = 1;
    private static final long SCAN_TIMEOUT = 20000;

    @dza
    private final BleEventCallback bleEventCallback;

    @dza
    private final Map<String, p31> mBleAdvCache;

    @dza
    private final BleManager mBtManager;

    @dza
    private final Context mContext;

    @dza
    private final List<ReconnectParam> mParams;

    @dza
    private final Handler mUIHandler;

    @dza
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final String TAG = ReConnectHelper.class.getSimpleName();
    private static final long RECONNECT_TIMEOUT = i24.n;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        private Companion() {
        }
    }

    @ddf(parameters = 0)
    public static final class ReconnectParam {
        public static final int $stable = 8;

        @k1b
        private String connectAddress;

        @dza
        private final String deviceAddress;
        private final boolean isUseNewADV;

        public ReconnectParam(@dza String str, boolean z) {
            t08.checkNotNullParameter(str, "deviceAddress");
            this.deviceAddress = str;
            this.isUseNewADV = z;
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !t08.areEqual(ReconnectParam.class, obj.getClass())) {
                return false;
            }
            ReconnectParam reconnectParam = (ReconnectParam) obj;
            return this.isUseNewADV == reconnectParam.isUseNewADV && t08.areEqual(this.deviceAddress, reconnectParam.deviceAddress);
        }

        @k1b
        public final String getConnectAddress() {
            return this.connectAddress;
        }

        @dza
        public final String getDeviceAddress() {
            return this.deviceAddress;
        }

        public int hashCode() {
            return Objects.hash(this.deviceAddress, Boolean.valueOf(this.isUseNewADV));
        }

        public final boolean isUseNewADV() {
            return this.isUseNewADV;
        }

        public final void setConnectAddress(@k1b String str) {
            this.connectAddress = str;
        }

        @dza
        public String toString() {
            return "ReconnectParam{deviceAddress='" + this.deviceAddress + "', isUseNewADV=" + this.isUseNewADV + ", connectAddress='" + this.connectAddress + "'}";
        }
    }

    public ReConnectHelper(@dza Context context, @dza BleManager bleManager) {
        t08.checkNotNullParameter(context, "mContext");
        t08.checkNotNullParameter(bleManager, "mBtManager");
        this.mContext = context;
        this.mBtManager = bleManager;
        this.mParams = new ArrayList();
        this.mBleAdvCache = new HashMap();
        this.mUIHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: g8d
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return ReConnectHelper.mUIHandler$lambda$0(this.a, message);
            }
        });
        BleEventCallback bleEventCallback = new BleEventCallback() { // from class: com.eyevue.glassapp.bluetooth.ReConnectHelper$bleEventCallback$1
            @Override // com.eyevue.glassapp.bluetooth.ota.ble.interfaces.BleEventCallback, com.eyevue.glassapp.bluetooth.ota.ble.interfaces.IBleEventCallback
            public void onAdapterChange(boolean z) {
                if (this.this$0.isReconnecting() && z) {
                    n48.i(ReConnectHelper.TAG, "onAdapterChange : bluetooth is on, try to start le scan.");
                    this.this$0.mUIHandler.sendEmptyMessage(2);
                }
            }

            @Override // com.eyevue.glassapp.bluetooth.ota.ble.interfaces.BleEventCallback, com.eyevue.glassapp.bluetooth.ota.ble.interfaces.IBleEventCallback
            public void onBleConnection(BluetoothDevice bluetoothDevice, int i) {
                if (!this.this$0.isReconnecting() || bluetoothDevice == null) {
                    return;
                }
                p31 p31Var = (p31) this.this$0.mBleAdvCache.get(bluetoothDevice.getAddress());
                if (this.this$0.isReconnectDevice(bluetoothDevice, p31Var)) {
                    n48.i(ReConnectHelper.TAG, "onBleConnection : " + bluetoothDevice + ", status = " + i + ", " + p31Var);
                    if (i == 0) {
                        n48.i(ReConnectHelper.TAG, "-onConnection- resume reconnect task.");
                        this.this$0.mUIHandler.sendEmptyMessage(2);
                        return;
                    }
                    if (i != 2) {
                        return;
                    }
                    n48.w(ReConnectHelper.TAG, "onBleConnection : removeParam >>> " + bluetoothDevice.getAddress());
                    ReConnectHelper reConnectHelper = this.this$0;
                    String address = bluetoothDevice.getAddress();
                    t08.checkNotNullExpressionValue(address, "getAddress(...)");
                    reConnectHelper.removeParam(address);
                }
            }

            @Override // com.eyevue.glassapp.bluetooth.ota.ble.interfaces.BleEventCallback, com.eyevue.glassapp.bluetooth.ota.ble.interfaces.IBleEventCallback
            public void onDiscoveryBle(BluetoothDevice bluetoothDevice, BleScanInfo bleScanInfo) {
                t08.checkNotNullParameter(bleScanInfo, "bleScanMessage");
                if (!this.this$0.isReconnecting() || bluetoothDevice == null) {
                    return;
                }
                p31 oTAFlagFilterWithBroad = ParseDataUtil.parseOTAFlagFilterWithBroad(bleScanInfo.getRawData(), m48.H);
                if (oTAFlagFilterWithBroad != null) {
                    this.this$0.mBleAdvCache.put(bluetoothDevice.getAddress(), oTAFlagFilterWithBroad);
                    n48.d(ReConnectHelper.TAG, "onDiscoveryBle : put data in map.");
                }
                boolean zIsReconnectDevice = this.this$0.isReconnectDevice(bluetoothDevice, oTAFlagFilterWithBroad);
                n48.d(ReConnectHelper.TAG, "onDiscoveryBle : " + bluetoothDevice + ", isReconnectDevice = " + zIsReconnectDevice + ", " + oTAFlagFilterWithBroad);
                if (zIsReconnectDevice) {
                    this.this$0.stopBtScan();
                    ReConnectHelper reConnectHelper = this.this$0;
                    String address = bluetoothDevice.getAddress();
                    t08.checkNotNullExpressionValue(address, "getAddress(...)");
                    ReConnectHelper.ReconnectParam cacheParam = reConnectHelper.getCacheParam(address);
                    if (cacheParam != null) {
                        cacheParam.setConnectAddress(bluetoothDevice.getAddress());
                    }
                    n48.d(ReConnectHelper.TAG, "onDiscoveryBle : " + bluetoothDevice + ", param = " + cacheParam);
                    this.this$0.mBtManager.connectBleDevice(bluetoothDevice);
                }
            }

            @Override // com.eyevue.glassapp.bluetooth.ota.ble.interfaces.BleEventCallback, com.eyevue.glassapp.bluetooth.ota.ble.interfaces.IBleEventCallback
            public void onDiscoveryBleChange(boolean z) {
                if (this.this$0.isReconnecting()) {
                    boolean zIsConnecting = this.this$0.mBtManager.isConnecting();
                    n48.i(ReConnectHelper.TAG, "onDiscoveryBleChange : " + z + ", isConnecting = " + zIsConnecting);
                    if (z || zIsConnecting) {
                        return;
                    }
                    this.this$0.mUIHandler.sendEmptyMessage(2);
                }
            }
        };
        this.bleEventCallback = bleEventCallback;
        bleManager.registerBleEventCallback(bleEventCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReconnectParam getCacheParam(String str) {
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            return null;
        }
        p31 p31Var = this.mBleAdvCache.get(str);
        Iterator it = new ArrayList(this.mParams).iterator();
        t08.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ReconnectParam reconnectParam = (ReconnectParam) it.next();
            if (t08.areEqual(str, reconnectParam.getDeviceAddress()) || (p31Var != null && t08.areEqual(reconnectParam.getDeviceAddress(), p31Var.getOldBleAddress()))) {
                return reconnectParam;
            }
        }
        return null;
    }

    private final BluetoothDevice getSystemConnectedDevice() {
        List<BluetoothDevice> systemConnectedBtDeviceList = c81.getSystemConnectedBtDeviceList(this.mContext);
        if (systemConnectedBtDeviceList != null && !systemConnectedBtDeviceList.isEmpty()) {
            for (BluetoothDevice bluetoothDevice : systemConnectedBtDeviceList) {
                if (isReconnectDevice(bluetoothDevice, null)) {
                    return bluetoothDevice;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isReconnectDevice(BluetoothDevice bluetoothDevice, p31 p31Var) {
        boolean zAreEqual = false;
        if (bluetoothDevice != null && !this.mParams.isEmpty()) {
            Iterator it = new ArrayList(this.mParams).iterator();
            t08.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                ReconnectParam reconnectParam = (ReconnectParam) it.next();
                zAreEqual = (reconnectParam.isUseNewADV() && p31Var != null && p31Var.isOTA()) ? t08.areEqual(reconnectParam.getDeviceAddress(), p31Var.getOldBleAddress()) : t08.areEqual(reconnectParam.getDeviceAddress(), bluetoothDevice.getAddress());
                if (zAreEqual) {
                    break;
                }
            }
        }
        return zAreEqual;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean mUIHandler$lambda$0(ReConnectHelper reConnectHelper, Message message) {
        t08.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
        int i = message.what;
        if (i == 1) {
            reConnectHelper.stopBtScan();
            reConnectHelper.mParams.clear();
        } else if (i != 2) {
            Object obj = message.obj;
            if (obj instanceof String) {
                t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                reConnectHelper.removeParam((String) obj);
            }
        } else {
            reConnectHelper.processReconnectTask();
        }
        return true;
    }

    private final void processReconnectTask() {
        if (this.mBtManager.isBleScanning()) {
            this.mUIHandler.sendEmptyMessageDelayed(2, 3000L);
            return;
        }
        BluetoothDevice systemConnectedDevice = getSystemConnectedDevice();
        if (systemConnectedDevice == null) {
            if (this.mBtManager.startLeScan(20000L)) {
                return;
            }
            n48.i(TAG, "processReconnectTask : start Le scan failed.");
            this.mUIHandler.sendEmptyMessageDelayed(2, 3000L);
            return;
        }
        String address = systemConnectedDevice.getAddress();
        t08.checkNotNullExpressionValue(address, "getAddress(...)");
        ReconnectParam cacheParam = getCacheParam(address);
        if (cacheParam != null) {
            cacheParam.setConnectAddress(systemConnectedDevice.getAddress());
        }
        this.mBtManager.connectBleDevice(systemConnectedDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeParam(String str) {
        ReconnectParam cacheParam = getCacheParam(str);
        if (cacheParam == null) {
            return;
        }
        if (this.mParams.remove(cacheParam)) {
            this.mUIHandler.removeMessages(cacheParam.hashCode());
            if (this.mParams.isEmpty()) {
                this.mUIHandler.removeMessages(1);
                return;
            }
        }
        this.mUIHandler.sendEmptyMessage(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopBtScan() {
        this.mBtManager.stopLeScan();
    }

    public final boolean isMatchAddress(@dza String str, @dza String str2) {
        t08.checkNotNullParameter(str, "srcAddress");
        t08.checkNotNullParameter(str2, "checkAddress");
        ReconnectParam cacheParam = getCacheParam(str);
        if (cacheParam == null || !BluetoothAdapter.checkBluetoothAddress(str2)) {
            return false;
        }
        return t08.areEqual(str2, cacheParam.getDeviceAddress()) || t08.areEqual(str2, cacheParam.getConnectAddress());
    }

    public final boolean isReconnecting() {
        return this.mUIHandler.hasMessages(1);
    }

    public final boolean putParam(@k1b ReconnectParam reconnectParam) {
        if (reconnectParam == null) {
            return false;
        }
        if (this.mParams.contains(reconnectParam)) {
            return true;
        }
        if (!this.mParams.add(reconnectParam)) {
            return false;
        }
        Handler handler = this.mUIHandler;
        int iHashCode = this.mParams.hashCode();
        long j = RECONNECT_TIMEOUT;
        handler.sendEmptyMessageDelayed(iHashCode, j);
        if (!isReconnecting()) {
            Handler handler2 = this.mUIHandler;
            handler2.sendMessageDelayed(handler2.obtainMessage(1, reconnectParam.getDeviceAddress()), j + ((long) 10000));
            this.mUIHandler.sendEmptyMessage(2);
        }
        return true;
    }

    public final void release() {
        this.mParams.clear();
        this.mBleAdvCache.clear();
        this.mUIHandler.removeCallbacksAndMessages(null);
        this.mBtManager.unregisterBleEventCallback(this.bleEventCallback);
    }
}
