package defpackage;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes5.dex */
public interface uc7 {
    void onA2dpStatus(BluetoothDevice bluetoothDevice, int i);

    void onAdapterStatus(boolean z, boolean z2);

    void onBtDeviceConnection(BluetoothDevice bluetoothDevice, int i);

    void onDiscovery(BluetoothDevice bluetoothDevice, p31 p31Var);

    void onDiscoveryStatus(boolean z, boolean z2);

    void onHfpStatus(BluetoothDevice bluetoothDevice, int i);
}
