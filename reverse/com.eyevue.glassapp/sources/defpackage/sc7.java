package defpackage;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes5.dex */
public interface sc7 extends uc7 {
    void onBleDataBlockChanged(BluetoothDevice bluetoothDevice, int i, int i2);

    void onConnection(BluetoothDevice bluetoothDevice, int i);

    void onError(ep0 ep0Var);

    void onMandatoryUpgrade(BluetoothDevice bluetoothDevice);

    void onReceiveCommand(BluetoothDevice bluetoothDevice, sb2 sb2Var);
}
