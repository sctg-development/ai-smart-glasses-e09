package defpackage;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattDescriptor;

/* JADX INFO: loaded from: classes5.dex */
public class h31 extends i31 {
    public final BluetoothGattDescriptor e;

    public h31(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i, j31 j31Var) {
        super(bluetoothGatt, i, j31Var);
        this.e = bluetoothGattDescriptor;
    }
}
