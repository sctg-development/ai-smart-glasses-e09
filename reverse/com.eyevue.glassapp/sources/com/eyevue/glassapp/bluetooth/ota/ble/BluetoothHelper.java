package com.eyevue.glassapp.bluetooth.ota.ble;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import com.eyevue.glassapp.bluetooth.ota.BTEventCbHelper;
import com.eyevue.glassapp.bluetooth.ota.ConfigHelper;
import com.eyevue.glassapp.bluetooth.ota.OnBTEventCallback;
import com.eyevue.glassapp.bluetooth.ota.ble.BluetoothHelper;
import com.eyevue.glassapp.bluetooth.ota.ble.interfaces.BleEventCallback;
import com.eyevue.glassapp.bluetooth.ota.ble.interfaces.OnWriteDataCallback;
import com.eyevue.glassapp.bluetooth.ota.ble.model.BleScanInfo;
import com.eyevue.glassapp.bluetooth.ota.spp.SppManager;
import com.eyevue.glassapp.bluetooth.ota.spp.interfaces.OnWriteSppDataCallback;
import com.eyevue.glassapp.bluetooth.ota.spp.interfaces.SppEventCallback;
import com.eyevue.glassapp.utils.AppUtil;
import defpackage.c81;
import defpackage.ddf;
import defpackage.dza;
import defpackage.k1b;
import defpackage.n48;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.t08;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 0)
public final class BluetoothHelper {

    @dza
    public static final String TAG = "BluetoothHelper";

    @k1b
    private static volatile BluetoothHelper instance;

    @dza
    private final BluetoothHelper$bleEventCallback$1 bleEventCallback;

    @dza
    private final BleManager bleManager;

    @dza
    private final BTEventCbHelper btEventCbHelper;

    @dza
    private final ConfigHelper configHelper = ConfigHelper.Companion.getInstance();

    @dza
    private final BluetoothHelper$sppEventCallback$1 sppEventCallback;

    @dza
    private final SppManager sppManager;

    @dza
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @p9f({"SMAP\nBluetoothHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BluetoothHelper.kt\ncom/eyevue/glassapp/bluetooth/ota/ble/BluetoothHelper$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,270:1\n1#2:271\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        @dza
        public final BluetoothHelper getInstance() {
            BluetoothHelper bluetoothHelper = BluetoothHelper.instance;
            if (bluetoothHelper == null) {
                synchronized (this) {
                    bluetoothHelper = BluetoothHelper.instance;
                    if (bluetoothHelper == null) {
                        bluetoothHelper = new BluetoothHelper();
                        Companion companion = BluetoothHelper.Companion;
                        BluetoothHelper.instance = bluetoothHelper;
                    }
                }
            }
            return bluetoothHelper;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.eyevue.glassapp.bluetooth.ota.ble.BluetoothHelper$bleEventCallback$1, com.eyevue.glassapp.bluetooth.ota.ble.interfaces.BleEventCallback] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.eyevue.glassapp.bluetooth.ota.ble.BluetoothHelper$sppEventCallback$1, com.eyevue.glassapp.bluetooth.ota.spp.interfaces.SppEventCallback] */
    public BluetoothHelper() {
        BleManager bleManager = BleManager.getInstance();
        t08.checkNotNull(bleManager);
        this.bleManager = bleManager;
        SppManager sppManager = SppManager.getInstance();
        t08.checkNotNull(sppManager);
        this.sppManager = sppManager;
        this.btEventCbHelper = new BTEventCbHelper();
        ?? r2 = new BleEventCallback() { // from class: com.eyevue.glassapp.bluetooth.ota.ble.BluetoothHelper$bleEventCallback$1
            @Override // com.eyevue.glassapp.bluetooth.ota.ble.interfaces.BleEventCallback, com.eyevue.glassapp.bluetooth.ota.ble.interfaces.IBleEventCallback
            public void onAdapterChange(boolean z) {
                this.this$0.btEventCbHelper.onAdapterChange(z);
            }

            @Override // com.eyevue.glassapp.bluetooth.ota.ble.interfaces.BleEventCallback, com.eyevue.glassapp.bluetooth.ota.ble.interfaces.IBleEventCallback
            public void onBleConnection(BluetoothDevice bluetoothDevice, int i) {
                this.this$0.btEventCbHelper.onDeviceConnection(bluetoothDevice, 0, i);
            }

            @Override // com.eyevue.glassapp.bluetooth.ota.ble.interfaces.BleEventCallback, com.eyevue.glassapp.bluetooth.ota.ble.interfaces.IBleEventCallback
            public void onBleDataBlockChanged(BluetoothDevice bluetoothDevice, int i, int i2) {
                this.this$0.btEventCbHelper.onBleMtuChange(bluetoothDevice, i, i2);
            }

            @Override // com.eyevue.glassapp.bluetooth.ota.ble.interfaces.BleEventCallback, com.eyevue.glassapp.bluetooth.ota.ble.interfaces.IBleEventCallback
            public void onBleDataNotification(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr) {
                this.this$0.btEventCbHelper.onReceiveData(bluetoothDevice, 0, uuid2, bArr);
            }

            @Override // com.eyevue.glassapp.bluetooth.ota.ble.interfaces.BleEventCallback, com.eyevue.glassapp.bluetooth.ota.ble.interfaces.IBleEventCallback
            public void onDiscoveryBle(BluetoothDevice bluetoothDevice, BleScanInfo bleScanInfo) {
                this.this$0.btEventCbHelper.onDiscovery(bluetoothDevice, bleScanInfo);
            }

            @Override // com.eyevue.glassapp.bluetooth.ota.ble.interfaces.BleEventCallback, com.eyevue.glassapp.bluetooth.ota.ble.interfaces.IBleEventCallback
            public void onDiscoveryBleChange(boolean z) {
                this.this$0.btEventCbHelper.onDiscoveryChange(z, 0);
            }
        };
        this.bleEventCallback = r2;
        ?? r3 = new SppEventCallback() { // from class: com.eyevue.glassapp.bluetooth.ota.ble.BluetoothHelper$sppEventCallback$1
            @Override // com.eyevue.glassapp.bluetooth.ota.spp.interfaces.SppEventCallback, com.eyevue.glassapp.bluetooth.ota.spp.interfaces.ISppEventCallback
            public void onAdapterChange(boolean z) {
                this.this$0.btEventCbHelper.onAdapterChange(z);
            }

            @Override // com.eyevue.glassapp.bluetooth.ota.spp.interfaces.SppEventCallback, com.eyevue.glassapp.bluetooth.ota.spp.interfaces.ISppEventCallback
            public void onDiscoveryDevice(BluetoothDevice bluetoothDevice, int i) {
                this.this$0.btEventCbHelper.onDiscovery(bluetoothDevice, new BleScanInfo().setRssi(i));
            }

            @Override // com.eyevue.glassapp.bluetooth.ota.spp.interfaces.SppEventCallback, com.eyevue.glassapp.bluetooth.ota.spp.interfaces.ISppEventCallback
            public void onDiscoveryDeviceChange(boolean z) {
                this.this$0.btEventCbHelper.onDiscoveryChange(z, 1);
            }

            @Override // com.eyevue.glassapp.bluetooth.ota.spp.interfaces.SppEventCallback, com.eyevue.glassapp.bluetooth.ota.spp.interfaces.ISppEventCallback
            public void onReceiveSppData(BluetoothDevice bluetoothDevice, UUID uuid, byte[] bArr) {
                this.this$0.btEventCbHelper.onReceiveData(bluetoothDevice, 1, uuid, bArr);
            }

            @Override // com.eyevue.glassapp.bluetooth.ota.spp.interfaces.SppEventCallback, com.eyevue.glassapp.bluetooth.ota.spp.interfaces.ISppEventCallback
            public void onSppConnection(BluetoothDevice bluetoothDevice, UUID uuid, int i) {
                if (i == 2 && this.this$0.configHelper.isUseMultiSppChannel() && !t08.areEqual(UUID.fromString(this.this$0.configHelper.getCustomSppChannel()), uuid)) {
                    n48.i(BluetoothHelper.TAG, "onSppConnection", "skip custom uuid = " + uuid);
                    return;
                }
                n48.d(BluetoothHelper.TAG, "onSppConnection", "device : " + this.this$0.printDeviceInfo(bluetoothDevice) + ", uuid = " + uuid + ", status = " + i);
                this.this$0.btEventCbHelper.onDeviceConnection(bluetoothDevice, 1, i);
            }
        };
        this.sppEventCallback = r3;
        bleManager.registerBleEventCallback(r2);
        sppManager.registerSppEventCallback(r3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String printDeviceInfo(BluetoothDevice bluetoothDevice) {
        return AppUtil.printBtDeviceInfo(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void writeDataToDevice$lambda$0(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z, byte[] bArr) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void writeDataToDevice$lambda$1(BluetoothDevice bluetoothDevice, UUID uuid, boolean z, byte[] bArr) {
    }

    public final boolean connectBleDevice(@k1b BluetoothDevice bluetoothDevice) {
        return this.bleManager.connectBleDevice(bluetoothDevice);
    }

    public final boolean connectDevice(@k1b BluetoothDevice bluetoothDevice) {
        return this.configHelper.isBleWay() ? this.bleManager.connectBleDevice(bluetoothDevice) : this.sppManager.connectSpp(bluetoothDevice);
    }

    public final void destroy() {
        this.bleManager.unregisterBleEventCallback(this.bleEventCallback);
        this.bleManager.destroy();
        this.sppManager.unregisterSppEventCallback(this.sppEventCallback);
        this.sppManager.release();
        this.btEventCbHelper.release();
        instance = null;
    }

    public final void disconnectDevice(@k1b BluetoothDevice bluetoothDevice) {
        if (this.configHelper.isBleWay()) {
            this.bleManager.disconnectBleDevice(bluetoothDevice);
        } else {
            this.sppManager.disconnectSpp(bluetoothDevice, null);
        }
    }

    public final int getBleMtu() {
        if (this.configHelper.isBleWay()) {
            return this.bleManager.getBleMtu(getConnectedDevice());
        }
        return 20;
    }

    @k1b
    public final BluetoothDevice getConnectedDevice() {
        return this.configHelper.isBleWay() ? this.bleManager.getConnectedBtDevice() : this.sppManager.getConnectedSppDevice();
    }

    @k1b
    public final BluetoothGatt getConnectedGatt() {
        if (this.configHelper.isBleWay()) {
            return this.bleManager.getConnectedBtGatt(getConnectedDevice());
        }
        return null;
    }

    @k1b
    public final BluetoothDevice getConnectingDevice() {
        return this.configHelper.isBleWay() ? this.bleManager.getConnectingDevice() : this.sppManager.getConnectingSppDevice();
    }

    public final boolean isConnected() {
        return getConnectedDevice() != null;
    }

    public final boolean isConnecting() {
        return this.configHelper.isBleWay() ? this.bleManager.isBleScanning() : this.sppManager.isSppConnecting();
    }

    public final boolean isDeviceConnected(@k1b BluetoothDevice bluetoothDevice) {
        return c81.deviceEquals(getConnectedDevice(), bluetoothDevice);
    }

    public final boolean isScanning() {
        return this.configHelper.isBleWay() ? this.bleManager.isBleScanning() : this.sppManager.isScanning();
    }

    public final void reconnectDevice(@k1b String str, boolean z) {
        if (this.configHelper.isBleWay()) {
            this.bleManager.reconnectDevice(str, z);
        }
    }

    public final void registerCallback(@dza OnBTEventCallback onBTEventCallback) {
        t08.checkNotNullParameter(onBTEventCallback, "callback");
        this.btEventCbHelper.registerCallback(onBTEventCallback);
    }

    public final boolean startScan(long j) {
        return this.configHelper.isBleWay() ? this.bleManager.startLeScan(j) : this.sppManager.startDeviceScan(j);
    }

    public final void stopScan() {
        if (this.configHelper.isBleWay()) {
            this.bleManager.stopLeScan();
        } else {
            this.sppManager.stopDeviceScan();
        }
    }

    public final void unregisterCallback(@dza OnBTEventCallback onBTEventCallback) {
        t08.checkNotNullParameter(onBTEventCallback, "callback");
        this.btEventCbHelper.unregisterCallback(onBTEventCallback);
    }

    public final boolean writeDataToDevice(@k1b BluetoothDevice bluetoothDevice, @k1b byte[] bArr) {
        if (bluetoothDevice == null || bArr == null || bArr.length == 0) {
            return false;
        }
        if (this.bleManager.getConnectedBtDevice() != null) {
            this.bleManager.writeDataByBleAsync(bluetoothDevice, BleManager.BLE_UUID_SERVICE, BleManager.BLE_UUID_WRITE, bArr, new OnWriteDataCallback() { // from class: n71
                @Override // com.eyevue.glassapp.bluetooth.ota.ble.interfaces.OnWriteDataCallback
                public final void onBleResult(BluetoothDevice bluetoothDevice2, UUID uuid, UUID uuid2, boolean z, byte[] bArr2) {
                    BluetoothHelper.writeDataToDevice$lambda$0(bluetoothDevice2, uuid, uuid2, z, bArr2);
                }
            });
            return true;
        }
        if (this.sppManager.getConnectedSppDevice() == null) {
            return true;
        }
        this.sppManager.writeDataToSppAsync(bluetoothDevice, SppManager.UUID_SPP, bArr, new OnWriteSppDataCallback() { // from class: o71
            @Override // com.eyevue.glassapp.bluetooth.ota.spp.interfaces.OnWriteSppDataCallback
            public final void onSppResult(BluetoothDevice bluetoothDevice2, UUID uuid, boolean z, byte[] bArr2) {
                BluetoothHelper.writeDataToDevice$lambda$1(bluetoothDevice2, uuid, z, bArr2);
            }
        });
        return true;
    }
}
