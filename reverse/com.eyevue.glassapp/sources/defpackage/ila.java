package defpackage;

import android.bluetooth.BluetoothGatt;

/* JADX INFO: loaded from: classes5.dex */
@smd(21)
public class ila extends a2f<Integer> {
    public final int e;

    @jp7
    public ila(vwd vwdVar, BluetoothGatt bluetoothGatt, lcg lcgVar, int i) {
        super(bluetoothGatt, vwdVar, j31.l, lcgVar);
        this.e = i;
    }

    @Override // defpackage.a2f
    public oxe<Integer> c(vwd vwdVar) {
        return vwdVar.getOnMtuChanged().firstOrError();
    }

    @Override // defpackage.a2f
    public boolean d(BluetoothGatt bluetoothGatt) {
        return bluetoothGatt.requestMtu(this.e);
    }

    @Override // defpackage.a2f
    public String toString() {
        return "MtuRequestOperation{" + super.toString() + ", mtu=" + this.e + '}';
    }
}
