package defpackage;

import android.bluetooth.BluetoothGattCharacteristic;

/* JADX INFO: loaded from: classes5.dex */
public class n69 extends mf7 {
    @jp7
    public n69(nf7 nf7Var) {
        super(nf7Var);
    }

    @Override // defpackage.mf7
    public k31 handleMismatchData(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        zwd.w(this.a.createMismatchMessage(bluetoothGattCharacteristic, i), new Object[0]);
        return null;
    }
}
