package defpackage;

import android.bluetooth.BluetoothGattCharacteristic;

/* JADX INFO: loaded from: classes5.dex */
public class z9g extends mf7 {
    @jp7
    public z9g(nf7 nf7Var) {
        super(nf7Var);
    }

    @Override // defpackage.mf7
    public k31 handleMismatchData(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        return new k31(this.a.createMismatchMessage(bluetoothGattCharacteristic, i), bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getProperties(), i);
    }
}
