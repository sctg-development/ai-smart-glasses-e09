package defpackage;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;

/* JADX INFO: loaded from: classes5.dex */
public class g31 extends i31 {
    public final BluetoothGattCharacteristic e;

    public g31(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i, j31 j31Var) {
        super(bluetoothGatt, i, j31Var);
        this.e = bluetoothGattCharacteristic;
    }
}
