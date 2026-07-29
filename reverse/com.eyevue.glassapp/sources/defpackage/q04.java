package defpackage;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;

/* JADX INFO: loaded from: classes5.dex */
public class q04 extends a2f<byte[]> {
    public final BluetoothGattDescriptor e;
    public final byte[] f;
    public final int m;

    public q04(vwd vwdVar, BluetoothGatt bluetoothGatt, @esa("operation-timeout") lcg lcgVar, int i, BluetoothGattDescriptor bluetoothGattDescriptor, byte[] bArr) {
        super(bluetoothGatt, vwdVar, j31.i, lcgVar);
        this.m = i;
        this.e = bluetoothGattDescriptor;
        this.f = bArr;
    }

    @Override // defpackage.a2f
    public oxe<byte[]> c(vwd vwdVar) {
        return vwdVar.getOnDescriptorWrite().filter(qh1.descriptorPredicate(this.e)).firstOrError().map(qh1.getBytesFromAssociation());
    }

    @Override // defpackage.a2f
    public boolean d(BluetoothGatt bluetoothGatt) {
        this.e.setValue(this.f);
        BluetoothGattCharacteristic characteristic = this.e.getCharacteristic();
        int writeType = characteristic.getWriteType();
        characteristic.setWriteType(this.m);
        boolean zWriteDescriptor = bluetoothGatt.writeDescriptor(this.e);
        characteristic.setWriteType(writeType);
        return zWriteDescriptor;
    }

    @Override // defpackage.a2f
    public String toString() {
        return "DescriptorWriteOperation{" + super.toString() + ", descriptor=" + new h69.a(this.e.getUuid(), this.f, true) + '}';
    }
}
