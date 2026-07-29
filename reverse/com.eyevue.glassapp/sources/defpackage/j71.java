package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Message;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class j71 extends b71 {
    public static final int t = 4660;
    public static final int u = 4661;
    public final List<BluetoothDevice> j;
    public final List<BluetoothDevice> k;
    public c l;
    public BluetoothLeScanner m;
    public volatile int n;
    public volatile boolean o;
    public volatile boolean p;
    public final xkb q;
    public final BluetoothAdapter.LeScanCallback r;

    @smd(21)
    public final ScanCallback s;

    public class a extends xkb {
        public a() {
        }

        @Override // defpackage.xkb, defpackage.uc7
        public void onAdapterStatus(boolean z, boolean z2) {
            if (z) {
                return;
            }
            if (j71.this.isScanning()) {
                j71.this.a(false);
            }
            j71.this.c();
        }
    }

    public class b extends ScanCallback {
        public b() {
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onBatchScanResults(List<ScanResult> list) {
            super.onBatchScanResults(list);
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int i) {
            super.onScanFailed(i);
            n48.w(j71.this.a, "onScanFailed", "Failed to scan ble. errorCode = " + i);
            if (i != 1) {
                j71.this.a(false);
            } else {
                n48.i(j71.this.a, "onScanFailed", "Repeatedly turn on Bluetooth scanning.");
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int i, ScanResult scanResult) {
            super.onScanResult(i, scanResult);
            if (scanResult == null || scanResult.getScanRecord() == null) {
                return;
            }
            j71.this.a(scanResult.getDevice(), scanResult.getRssi(), scanResult.getScanRecord().getBytes(), scanResult.isConnectable());
        }
    }

    public class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        @nrf({"MissingPermission"})
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action == null) {
                return;
            }
            switch (action) {
                case "android.bluetooth.adapter.action.DISCOVERY_FINISHED":
                    n48.d(j71.this.a, "ACTION_DISCOVERY_FINISHED", "---->");
                    j71.this.a(false);
                    break;
                case "android.bluetooth.adapter.action.DISCOVERY_STARTED":
                    n48.d(j71.this.a, "ACTION_DISCOVERY_STARTED", "---->");
                    if (!j71.this.v()) {
                        j71.this.a(true);
                        break;
                    }
                    break;
                case "android.bluetooth.device.action.FOUND":
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    if (bluetoothDevice != null && !j71.this.a("ACTION_FOUND", true)) {
                        boolean z = (j71.this.n == 1 && bluetoothDevice.getType() != 2) || (j71.this.n == 0 && bluetoothDevice.getType() != 1) || j71.this.n == 2;
                        short shortExtra = intent.getShortExtra("android.bluetooth.device.extra.RSSI", (short) 0);
                        if (z && !j71.this.k.contains(bluetoothDevice)) {
                            n48.d(j71.this.a, "ACTION_FOUND", "device : " + j71.this.j(bluetoothDevice) + ", RSSI : " + ((int) shortExtra));
                            j71.this.k.add(bluetoothDevice);
                            j71.this.d.onDiscovery(bluetoothDevice, new p31().setRssi(shortExtra).setEnableConnect(true));
                            break;
                        }
                    }
                    break;
            }
        }

        public /* synthetic */ c(j71 j71Var, a aVar) {
            this();
        }
    }

    public j71(Context context) {
        super(context);
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.o = false;
        this.p = false;
        a aVar = new a();
        this.q = aVar;
        this.r = new BluetoothAdapter.LeScanCallback() { // from class: i71
            @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
            public final void onLeScan(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
                this.a.a(bluetoothDevice, i, bArr);
            }
        };
        this.s = new b();
        BluetoothAdapter bluetoothAdapter = this.c;
        if (bluetoothAdapter != null) {
            this.m = bluetoothAdapter.getBluetoothLeScanner();
        }
        addOnBtAssistantCallback(aVar);
    }

    private boolean a(String str) {
        return a(str, false);
    }

    private void b(boolean z) {
        List<BluetoothDevice> systemConnectedBtDeviceList = c81.getSystemConnectedBtDeviceList(this.b);
        if (systemConnectedBtDeviceList == null || systemConnectedBtDeviceList.isEmpty()) {
            return;
        }
        for (BluetoothDevice bluetoothDevice : systemConnectedBtDeviceList) {
            if (z && a(bluetoothDevice)) {
                if (!this.j.contains(bluetoothDevice)) {
                    this.j.add(bluetoothDevice);
                    this.d.onDiscovery(bluetoothDevice, new p31());
                }
            } else if (!z && !a(bluetoothDevice) && !this.k.contains(bluetoothDevice)) {
                this.k.add(bluetoothDevice);
                this.d.onDiscovery(bluetoothDevice, new p31());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        a(0);
        this.o = false;
        this.p = false;
        this.j.clear();
        this.k.clear();
    }

    @Override // defpackage.b71
    public boolean d(@kya Message message) {
        int i = message.what;
        if (i == 4660) {
            n48.i(this.a, "MSG_STOP_EDR", "stopDeviceScan");
            stopDeviceScan();
        } else if (i == 4661) {
            n48.i(this.a, "MSG_STOP_BLE", "stopBLEScan");
            stopBLEScan();
        }
        return super.d(message);
    }

    public ArrayList<BluetoothDevice> getDiscoveredBluetoothDevices() {
        return this.n == 0 ? new ArrayList<>(this.j) : new ArrayList<>(this.k);
    }

    public int getScanType() {
        return this.n;
    }

    public boolean isScanning() {
        return this.p || this.o;
    }

    @Override // defpackage.b71
    public void release() {
        removeOnBtAssistantCallback(this.q);
        b();
        stopDeviceScan();
        stopBLEScan();
        c();
        super.release();
    }

    @nrf({"MissingPermission"})
    public int startBLEScan(long j) {
        if (a("startBLEScan")) {
            return pw4.g;
        }
        if (v()) {
            n48.d(this.a, "startBLEScan", "stopDeviceScan");
            if (stopDeviceScan() == 0) {
                int i = 0;
                do {
                    SystemClock.sleep(50L);
                    i += 50;
                    if (i > 1000) {
                        break;
                    }
                } while (this.c.isDiscovering());
            }
        }
        a(0);
        if (j <= 0) {
            j = 8000;
        }
        if (u()) {
            n48.i(this.a, "startBLEScan", "scanning ble ..... timeout = " + j);
            BluetoothLeScanner bluetoothLeScanner = this.m;
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.flushPendingScanResults(this.s);
            }
            c(4661, null, j);
            a(true);
            return 0;
        }
        if (this.m != null) {
            this.m.startScan(new ArrayList(), new ScanSettings.Builder().setScanMode(getBluetoothOption().getBleScanMode()).setMatchMode(1).setNumOfMatches(3).build(), this.s);
            n48.d(this.a, "startBLEScan", "startScan : true");
        } else {
            boolean zStartLeScan = this.c.startLeScan(this.r);
            n48.d(this.a, "startBLEScan", "startLeScan : " + zStartLeScan);
            if (!zStartLeScan) {
                return 8194;
            }
        }
        n48.i(this.a, "startBLEScan", "Ready to scan, timeout : " + j);
        c(4661, null, j);
        a(true);
        return 0;
    }

    @nrf({"MissingPermission"})
    public int startDeviceScan(long j, int i) {
        if (i == 0) {
            return startBLEScan(j);
        }
        if (a("startDeviceScan")) {
            return pw4.g;
        }
        if (u()) {
            stopBLEScan();
            n48.i(this.a, "startDeviceScan", "stopBLEScan.");
            SystemClock.sleep(100L);
        }
        a(i);
        long j2 = j <= 0 ? 8000L : j;
        if (v()) {
            n48.d(this.a, "startDeviceScan", "scanning br/edr ..... timeout = " + j);
            c(4660, null, j2);
            a(true);
            return 0;
        }
        a();
        boolean zStartDiscovery = this.c.startDiscovery();
        n48.d(this.a, "startDeviceScan", "startDiscovery : " + zStartDiscovery);
        if (!zStartDiscovery) {
            b();
            return 8194;
        }
        c(4660, null, j2);
        a(true);
        return 0;
    }

    @nrf({"MissingPermission"})
    public int stopBLEScan() {
        if (a("stopBLEScan", true)) {
            return pw4.g;
        }
        if (!u()) {
            this.d.onDiscoveryStatus(true, false);
            return 0;
        }
        try {
            BluetoothLeScanner bluetoothLeScanner = this.m;
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.stopScan(this.s);
                n48.d(this.a, "stopBLEScan", "stopScan");
            } else {
                this.c.stopLeScan(this.r);
                n48.d(this.a, "stopBLEScan", "stopLeScan");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        l(4661);
        a(false);
        return 0;
    }

    @nrf({"MissingPermission"})
    public int stopDeviceScan() {
        if (a("stopDeviceScan", true)) {
            return pw4.g;
        }
        if (!v()) {
            this.d.onDiscoveryStatus(false, false);
            return 0;
        }
        boolean zCancelDiscovery = this.c.cancelDiscovery();
        n48.w(this.a, "stopDeviceScan", "cancelDiscovery = " + zCancelDiscovery);
        if (!zCancelDiscovery) {
            return 8194;
        }
        l(4660);
        return 0;
    }

    public boolean u() {
        return this.o;
    }

    public boolean v() {
        return this.p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str, boolean z) {
        if (!oc2.checkHasScanPermission(this.b)) {
            n48.w(this.a, str, "Missing bluetooth scan permissions.");
            return true;
        }
        if (!z && !oc2.checkHasLocationPermission(this.b)) {
            n48.w(this.a, str, "Missing location permissions.");
            return true;
        }
        if (this.c == null) {
            n48.w(this.a, str, "The device is not supported bluetooth.");
            return true;
        }
        if (c81.isBluetoothEnable()) {
            return false;
        }
        n48.w(this.a, str, "Bluetooth is off.");
        return true;
    }

    @nrf({"MissingPermission"})
    private boolean a(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || !oc2.checkHasConnectPermission(this.b)) {
            return false;
        }
        return bluetoothDevice.getType() == 2 || bluetoothDevice.getType() == 3;
    }

    private void a(int i) {
        this.n = i;
    }

    private void b() {
        Context context;
        c cVar = this.l;
        if (cVar == null || (context = this.b) == null) {
            return;
        }
        context.unregisterReceiver(cVar);
        this.l = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @nrf({"MissingPermission"})
    public void a(BluetoothDevice bluetoothDevice, int i, byte[] bArr, boolean z) {
        if (bluetoothDevice == null || a("filterDevice", true) || this.j.contains(bluetoothDevice)) {
            return;
        }
        this.j.add(bluetoothDevice);
        this.d.onDiscovery(bluetoothDevice, new p31().setRawData(bArr).setRssi(i).setEnableConnect(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        boolean z2 = this.n == 0;
        n48.i(this.a, "notifyDiscoveryStatus", "scanType : " + this.n + ", bStart : " + z);
        if (z) {
            if (z2) {
                this.o = true;
                this.j.clear();
            } else {
                this.p = true;
                this.k.clear();
            }
        } else if (z2) {
            this.o = false;
            l(4661);
        } else {
            this.p = false;
            l(4660);
            b();
        }
        this.d.onDiscoveryStatus(z2, z);
        if (!z) {
            a(0);
        } else {
            b(z2);
        }
    }

    private void a() {
        if (this.l != null || this.b == null) {
            return;
        }
        this.l = new c(this, null);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_STARTED");
        intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
        intentFilter.addAction("android.bluetooth.device.action.FOUND");
        this.b.registerReceiver(this.l, intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
        a(bluetoothDevice, i, bArr, true);
    }
}
