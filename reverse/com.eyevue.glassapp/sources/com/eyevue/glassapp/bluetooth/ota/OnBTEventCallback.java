package com.eyevue.glassapp.bluetooth.ota;

import android.bluetooth.BluetoothDevice;
import com.eyevue.glassapp.bluetooth.ota.ble.model.BleScanInfo;
import defpackage.ddf;
import defpackage.k1b;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 1)
public class OnBTEventCallback {
    public static final int $stable = 0;

    public void onAdapterChange(boolean z) {
    }

    public void onBleMtuChange(@k1b BluetoothDevice bluetoothDevice, int i, int i2) {
    }

    public void onDeviceConnection(@k1b BluetoothDevice bluetoothDevice, int i, int i2) {
    }

    public void onDiscovery(@k1b BluetoothDevice bluetoothDevice, @k1b BleScanInfo bleScanInfo) {
    }

    public void onDiscoveryChange(boolean z, int i) {
    }

    public void onReceiveData(@k1b BluetoothDevice bluetoothDevice, int i, @k1b UUID uuid, @k1b byte[] bArr) {
    }
}
