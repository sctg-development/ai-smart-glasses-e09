package defpackage;

import android.bluetooth.BluetoothGattCharacteristic;

/* JADX INFO: loaded from: classes5.dex */
public abstract class mf7 {
    public final nf7 a;

    public mf7(nf7 nf7Var) {
        this.a = nf7Var;
    }

    @l1b
    public abstract k31 handleMismatchData(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i);
}
