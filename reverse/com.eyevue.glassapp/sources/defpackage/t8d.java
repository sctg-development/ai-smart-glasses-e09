package defpackage;

import android.bluetooth.BluetoothGatt;

/* JADX INFO: loaded from: classes5.dex */
public class t8d extends a2f<Integer> {
    @jp7
    public t8d(vwd vwdVar, BluetoothGatt bluetoothGatt, @esa("operation-timeout") lcg lcgVar) {
        super(bluetoothGatt, vwdVar, j31.k, lcgVar);
    }

    @Override // defpackage.a2f
    public oxe<Integer> c(vwd vwdVar) {
        return vwdVar.getOnRssiRead().firstOrError();
    }

    @Override // defpackage.a2f
    public boolean d(BluetoothGatt bluetoothGatt) {
        return bluetoothGatt.readRemoteRssi();
    }

    @Override // defpackage.a2f
    public String toString() {
        return "ReadRssiOperation{" + super.toString() + '}';
    }
}
