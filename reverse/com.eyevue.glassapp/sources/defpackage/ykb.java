package defpackage;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ykb extends BluetoothGattCallback {
    public abstract void onBleConnection(BluetoothDevice bluetoothDevice, int i);

    public void onConnectionUpdatedCallback(BluetoothGatt bluetoothGatt, int i, int i2, int i3, int i4) {
    }

    public void onSwitchBleDevice(BluetoothDevice bluetoothDevice) {
    }
}
