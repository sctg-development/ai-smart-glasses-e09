package defpackage;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattDescriptor;

/* JADX INFO: loaded from: classes5.dex */
public class n04 extends a2f<ph1<BluetoothGattDescriptor>> {
    public final BluetoothGattDescriptor e;

    @jp7
    public n04(vwd vwdVar, BluetoothGatt bluetoothGatt, @esa("operation-timeout") lcg lcgVar, BluetoothGattDescriptor bluetoothGattDescriptor) {
        super(bluetoothGatt, vwdVar, j31.h, lcgVar);
        this.e = bluetoothGattDescriptor;
    }

    @Override // defpackage.a2f
    public oxe<ph1<BluetoothGattDescriptor>> c(vwd vwdVar) {
        return vwdVar.getOnDescriptorRead().filter(qh1.descriptorPredicate(this.e)).firstOrError();
    }

    @Override // defpackage.a2f
    public boolean d(BluetoothGatt bluetoothGatt) {
        return bluetoothGatt.readDescriptor(this.e);
    }

    @Override // defpackage.a2f
    public String toString() {
        return "DescriptorReadOperation{" + super.toString() + ", descriptor=" + h69.wrap(this.e, false) + '}';
    }
}
