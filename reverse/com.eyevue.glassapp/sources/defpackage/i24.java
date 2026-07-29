package defpackage;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.jieli.jl_bt_ota.util.ParseDataUtil;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class i24 {
    public static final String i = "DeviceReConnectManager";
    public static final int j = 3000;
    public static final int k = 20000;
    public static final int l = 2;
    public static final int m = 30000;
    public static long n = 65000;
    public static final int o = 2000;
    public static final int p = 37973;
    public static final int q = 37974;
    public static final int r = 37975;
    public final Context a;
    public final a81 b;
    public final z61 c;
    public volatile f8d d;
    public long e = 0;
    public final Map<String, p31> f = new HashMap();
    public final Handler g = new Handler(Looper.getMainLooper(), new a());
    public final yd1 h;

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@kya Message message) {
            switch (message.what) {
                case i24.p /* 37973 */:
                    i24.this.b();
                    break;
                case i24.q /* 37974 */:
                    n48.w(i24.i, "MSG_RECONNECT_DEVICE_TIMEOUT", "" + i24.this.d);
                    if (i24.this.d != null) {
                        i24.this.d.setState(0);
                        i24 i24Var = i24.this;
                        i24Var.a(q2b.buildError(pw4.I, i24Var.d.toString()));
                    }
                    break;
                case i24.r /* 37975 */:
                    n48.w(i24.i, "MSG_CONNECT_DEVICE_TIMEOUT", "" + i24.this.d);
                    if (i24.this.d != null) {
                        i24.this.d.setState(0);
                        i24 i24Var2 = i24.this;
                        i24Var2.a(i24Var2.d.getAddress());
                    }
                    break;
            }
            return true;
        }
    }

    public class b extends yd1 {
        public b() {
        }

        @Override // defpackage.yd1, defpackage.uc7
        public void onAdapterStatus(boolean z, boolean z2) {
            if (i24.this.isDeviceReconnecting()) {
                if (!z) {
                    n48.d(i24.i, "onAdapterStatus", "bluetooth is off.");
                } else {
                    n48.i(i24.i, "onAdapterStatus", "Bluetooth is on, so resume reconnect task.");
                    i24.this.a(i24.p, 0L);
                }
            }
        }

        @Override // defpackage.yd1, defpackage.sc7
        public void onConnection(BluetoothDevice bluetoothDevice, int i) {
            byte[] rawData;
            if (bluetoothDevice == null || !i24.this.isDeviceReconnecting() || i == 3) {
                return;
            }
            boolean z = i24.this.a(i24.r) || i24.this.f();
            n48.d(i24.i, "onConnection", "isConnecting: " + z + ", status = " + i);
            if (z) {
                p31 p31Var = (p31) i24.this.f.get(bluetoothDevice.getAddress());
                if (p31Var != null) {
                    n48.d(i24.i, "onConnection", "bleScanMessage: " + p31Var);
                    rawData = p31Var.getRawData();
                } else {
                    rawData = null;
                }
                boolean zA = i24.this.a(bluetoothDevice, rawData);
                n48.w(i24.i, "onConnection", oc2.formatString("device : %s, status : %d, isReConnectDevice : %s", i24.this.b(bluetoothDevice), Integer.valueOf(i), Boolean.valueOf(zA)));
                if (zA) {
                    if (i24.this.d != null) {
                        i24.this.d.setState(0);
                    }
                    i24.this.b(i24.r);
                    if (i == 1 || i == 4) {
                        n48.d(i24.i, "onConnection", "reconnect device success.");
                        i24.this.stopReconnectTask();
                    } else if (i == 2 || i == 0) {
                        n48.i(i24.i, "onConnection", "connect device failed.");
                        i24.this.a(bluetoothDevice.getAddress());
                    }
                }
            }
        }

        @Override // defpackage.yd1, defpackage.uc7
        public void onDiscovery(BluetoothDevice bluetoothDevice, p31 p31Var) {
            byte[] rawData;
            if (bluetoothDevice == null || !i24.this.isDeviceReconnecting()) {
                return;
            }
            if (p31Var != null) {
                i24.this.f.put(bluetoothDevice.getAddress(), p31Var);
                rawData = p31Var.getRawData();
            } else {
                rawData = null;
            }
            boolean zA = i24.this.a(bluetoothDevice, rawData);
            n48.d(i24.i, "onDiscovery", oc2.formatString("isReConnectDevice : %s, device : %s", Boolean.valueOf(zA), i24.this.b(bluetoothDevice)));
            if (zA) {
                i24.this.a(bluetoothDevice);
                i24.this.g();
            }
        }

        @Override // defpackage.yd1, defpackage.uc7
        public void onDiscoveryStatus(boolean z, boolean z2) {
            if (!i24.this.isDeviceReconnecting() || i24.this.f()) {
                return;
            }
            n48.d(i24.i, "onDiscoveryStatus", "bStart : " + z2);
            if (!z2) {
                n48.d(i24.i, "onDiscoveryStatus", "ready start scan");
                i24.this.a(i24.p, 3000L);
            } else {
                if (i24.this.d == null || i24.this.d.getState() != 0) {
                    return;
                }
                i24.this.d.setState(1);
            }
        }
    }

    public i24(Context context, a81 a81Var) {
        b bVar = new b();
        this.h = bVar;
        this.a = (Context) oc2.checkNotNull(context);
        a81 a81Var2 = (a81) oc2.checkNotNull(a81Var);
        this.b = a81Var2;
        this.c = z61.getInstance();
        a81Var2.registerBluetoothCallback(bVar);
    }

    private long c() {
        return Calendar.getInstance().getTimeInMillis();
    }

    private long d() {
        long jC = n - (c() - this.e);
        if (jC < 0) {
            return 0L;
        }
        return jC;
    }

    private f8d e() {
        if (this.d == null) {
            return null;
        }
        return this.d.cloneObject();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        return e() != null && e().getState() == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        n48.d(i, "stopScan", "---->");
        this.c.stopBLEScan();
        this.c.stopDeviceScan();
    }

    public String getReconnectAddress() {
        f8d f8dVarE = e();
        if (f8dVarE == null) {
            return null;
        }
        return f8dVarE.getAddress();
    }

    public boolean isDeviceReconnecting() {
        return a(q);
    }

    public boolean isWaitingForUpdate() {
        return e() != null;
    }

    public void release() {
        stopReconnectTask();
        this.b.unregisterBluetoothCallback(this.h);
        this.g.removeCallbacksAndMessages(null);
    }

    public void setReConnectDevMsg(f8d f8dVar) {
        if (this.d != f8dVar) {
            this.d = f8dVar;
            this.f.clear();
            n48.d(i, "setReConnectDevMsg", "" + f8dVar);
        }
    }

    public void setReconnectAddress(String str) {
        if (mj1.checkBluetoothAddress(str)) {
            if (this.d == null) {
                setReConnectDevMsg(new f8d(this.c.getBluetoothOption().getPriority(), str));
            } else {
                this.d.setAddress(str);
            }
            n48.d(i, "setReconnectAddress", "" + this.d);
        }
    }

    public void setReconnectUseADV(boolean z) {
        if (this.d != null) {
            this.d.setUseADV(z);
        }
    }

    public void startReconnectTask() {
        if (isDeviceReconnecting()) {
            return;
        }
        n48.i(i, "startReconnectTask", "start...., timeout : " + n);
        a(c());
        a(q, n);
        a(p, 0L);
    }

    public void stopReconnectTask() {
        boolean zIsDeviceReconnecting = isDeviceReconnecting();
        boolean zIsWaitingForUpdate = isWaitingForUpdate();
        n48.i(i, "stopReconnectTask", "isReconnecting : " + zIsDeviceReconnecting + ", isWaitingForUpdate : " + zIsWaitingForUpdate);
        a(0L);
        setReConnectDevMsg(null);
        g();
        this.g.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(BluetoothDevice bluetoothDevice, byte[] bArr) {
        f8d f8dVarE;
        if (bluetoothDevice == null || (f8dVarE = e()) == null) {
            return false;
        }
        String address = f8dVarE.getAddress();
        if (!mj1.checkBluetoothAddress(address)) {
            return false;
        }
        String str = i;
        n48.d(str, "checkIsReconnectDevice", "device : " + b(bluetoothDevice));
        if (!f8dVarE.isUseADV()) {
            return address.equals(bluetoothDevice.getAddress());
        }
        n48.d(str, "checkIsReconnectDevice", "advertiseRawData : " + mj1.byte2HexStr(bArr));
        p31 oTAFlagFilterWithBroad = ParseDataUtil.parseOTAFlagFilterWithBroad(bArr, m48.H);
        if (oTAFlagFilterWithBroad == null) {
            return false;
        }
        n48.d(str, "checkIsReconnectDevice", "" + oTAFlagFilterWithBroad);
        return address.equalsIgnoreCase(oTAFlagFilterWithBroad.getOldBleAddress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        int iStartBLEScan;
        f8d f8dVarE = e();
        if (f8dVarE == null) {
            n48.w(i, "doReconnectTask", "reConnectDevMsg is null.");
            stopReconnectTask();
            return;
        }
        if (!c81.isBluetoothEnable()) {
            n48.w(i, "doReconnectTask", "Bluetooth is close.");
            b(p);
            return;
        }
        if (f8dVarE.getState() == 2) {
            n48.w(i, "doReconnectTask", "Task is connecting. " + f8dVarE);
            if (a(r)) {
                return;
            }
            a(r, 30000L);
            return;
        }
        BluetoothDevice targetDevice = this.b.getTargetDevice();
        boolean z = targetDevice != null;
        String str = i;
        n48.i(str, "doReconnectTask", f8dVarE + ", isConnected : " + z);
        if (z) {
            n48.i(str, "doReconnectTask", "device is connected. " + f8dVarE + ", device = " + targetDevice);
            return;
        }
        BluetoothDevice bluetoothDeviceB = b(f8dVarE.getAddress());
        n48.w(str, "doReconnectTask", "connectedDevice : " + b(bluetoothDeviceB));
        if (bluetoothDeviceB != null) {
            a(bluetoothDeviceB);
            return;
        }
        if (f8dVarE.isUseADV() && f8dVarE.getWay() != 0) {
            f8dVarE.setWay(0);
        }
        if (this.c.isScanning()) {
            int scanType = this.c.getScanType();
            boolean z2 = scanType == 2;
            if (!z2) {
                z2 = (f8dVarE.getWay() == 1 && scanType == 1) || (f8dVarE.getWay() == 0 && scanType == 0);
            }
            n48.i(str, "doReconnectTask", "isScanOk : " + z2 + ", scanType = " + scanType);
            if (z2) {
                return;
            }
            g();
            SystemClock.sleep(100L);
        }
        long jD = d();
        n48.d(str, "doReconnectTask", "leftTime ： " + jD + ", beginTaskTime : " + this.e);
        if (jD >= n - 40000 || f8dVarE.isUseADV()) {
            long jMin = Math.min(jD, 20000L);
            if (f8dVarE.getWay() == 1) {
                iStartBLEScan = this.c.startDeviceScan(jMin, 1);
                n48.i(str, "doReconnectTask", "startDeviceScan : " + iStartBLEScan + ", scanTime = " + jMin);
            } else {
                iStartBLEScan = this.c.startBLEScan(jMin);
                n48.i(str, "doReconnectTask", "startBLEScan : " + iStartBLEScan + ", scanTime = " + jMin);
            }
        } else {
            int i2 = f8dVarE.getWay() == 1 ? 0 : 2;
            long j2 = jD - 3000;
            if (j2 > 0) {
                jD = j2;
            }
            iStartBLEScan = this.c.startDeviceScan(jD, i2);
            n48.i(str, "doReconnectTask", "startDeviceScan : " + iStartBLEScan + ", way = " + i2 + ", timeout = " + jD);
        }
        if (iStartBLEScan != 0) {
            a(p, 3000L);
        }
    }

    private void a(long j2) {
        this.e = j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothDevice bluetoothDevice) {
        String str = i;
        n48.d(str, "connectBtDevice", this.d + ", device : " + bluetoothDevice);
        if (this.d == null || this.d.getState() == 2) {
            return;
        }
        this.d.setState(2);
        long jD = d();
        n48.i(str, "connectBtDevice", "left time = " + jD);
        if (jD <= 2000) {
            a(q, 31000L);
            n48.i(str, "connectBtDevice", "Extend the time of reconnecting to the device.");
        }
        a(r, 30000L);
        s71 bluetoothOption = this.b.getBluetoothOption();
        if (bluetoothOption.isAutoConnectBle()) {
            n48.i(str, "connectBtDevice", "Start automatic BLE reconnection.");
            this.c.connectBLEDevice(bluetoothDevice, bluetoothOption.getBleConnectParam());
        } else {
            this.b.connectBluetoothDevice(bluetoothDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ep0 ep0Var) {
        if (ep0Var == null) {
            return;
        }
        if (this.b.isOTA()) {
            n48.w(i, "cbReconnectError", "error : " + ep0Var);
            this.b.onError(ep0Var);
        }
        stopReconnectTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        long jD = d();
        String str2 = i;
        n48.d(str2, "dealWithConnectFailed", "address : " + str + ", Left Time = " + jD);
        if (jD <= 2000) {
            n48.i(str2, "dealWithConnectFailed", "time not enough.");
            a(q2b.buildError(pw4.J, str));
        } else {
            n48.i(str2, "dealWithConnectFailed", "resume reconnect task.");
            a(p, 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(int i2) {
        return this.g.hasMessages(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, long j2) {
        b(i2);
        if (j2 > 0) {
            this.g.sendEmptyMessageDelayed(i2, j2);
        } else {
            this.g.sendEmptyMessage(i2);
        }
    }

    private BluetoothDevice b(String str) {
        List<BluetoothDevice> systemConnectedBtDeviceList;
        if (mj1.checkBluetoothAddress(str) && (systemConnectedBtDeviceList = c81.getSystemConnectedBtDeviceList(this.a)) != null && !systemConnectedBtDeviceList.isEmpty()) {
            for (BluetoothDevice bluetoothDevice : systemConnectedBtDeviceList) {
                if (str.equals(bluetoothDevice.getAddress())) {
                    return bluetoothDevice;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(BluetoothDevice bluetoothDevice) {
        return c81.printBtDeviceInfo(this.a, bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2) {
        this.g.removeMessages(i2);
    }
}
