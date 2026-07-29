package defpackage;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes5.dex */
public interface zkb {
    void onConnection(BluetoothDevice bluetoothDevice, int i);

    void onReceivedData(BluetoothDevice bluetoothDevice, byte[] bArr);
}
