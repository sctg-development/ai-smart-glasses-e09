package defpackage;

import android.bluetooth.BluetoothGatt;

/* JADX INFO: loaded from: classes5.dex */
public class is2 extends a2f<Long> {
    public final int e;
    public final lcg f;

    @jp7
    public is2(vwd vwdVar, BluetoothGatt bluetoothGatt, lcg lcgVar, int i, lcg lcgVar2) {
        super(bluetoothGatt, vwdVar, j31.m, lcgVar);
        this.e = i;
        this.f = lcgVar2;
    }

    private static String connectionPriorityToString(int i) {
        if (i != 0) {
            return i != 2 ? "CONNECTION_PRIORITY_HIGH" : "CONNECTION_PRIORITY_LOW_POWER";
        }
        return "CONNECTION_PRIORITY_BALANCED";
    }

    @Override // defpackage.a2f
    public oxe<Long> c(vwd vwdVar) {
        lcg lcgVar = this.f;
        return oxe.timer(lcgVar.a, lcgVar.b, lcgVar.c);
    }

    @Override // defpackage.a2f
    @smd(21)
    public boolean d(BluetoothGatt bluetoothGatt) throws f31, IllegalArgumentException {
        return bluetoothGatt.requestConnectionPriority(this.e);
    }

    @Override // defpackage.a2f
    public String toString() {
        return "ConnectionPriorityChangeOperation{" + super.toString() + ", connectionPriority=" + connectionPriorityToString(this.e) + ", successTimeout=" + this.f + '}';
    }
}
