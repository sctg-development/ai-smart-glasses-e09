package defpackage;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;

/* JADX INFO: loaded from: classes5.dex */
public interface tc7 {
    void addOnRcspCallback(jnb jnbVar);

    void connectBluetoothDevice(BluetoothDevice bluetoothDevice);

    void disconnectBluetoothDevice(BluetoothDevice bluetoothDevice);

    BluetoothGatt getConnectedBluetoothGatt();

    BluetoothDevice getConnectedDevice();

    void onBtDeviceConnection(BluetoothDevice bluetoothDevice, int i);

    void onError(ep0 ep0Var);

    void onMtuChanged(BluetoothGatt bluetoothGatt, int i, int i2);

    void onReceiveDeviceData(BluetoothDevice bluetoothDevice, byte[] bArr);

    void registerBluetoothCallback(yd1 yd1Var);

    void removeRcspCallback(jnb jnbVar);

    boolean sendDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr);

    void unregisterBluetoothCallback(yd1 yd1Var);
}
