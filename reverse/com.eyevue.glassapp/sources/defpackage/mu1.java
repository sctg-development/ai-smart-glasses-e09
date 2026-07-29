package defpackage;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;

/* JADX INFO: loaded from: classes5.dex */
public class mu1 extends a2f<byte[]> {
    public final BluetoothGattCharacteristic e;
    public final byte[] f;

    public mu1(vwd vwdVar, BluetoothGatt bluetoothGatt, @esa("operation-timeout") lcg lcgVar, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        super(bluetoothGatt, vwdVar, j31.e, lcgVar);
        this.e = bluetoothGattCharacteristic;
        this.f = bArr;
    }

    @Override // defpackage.a2f
    public oxe<byte[]> c(vwd vwdVar) {
        return vwdVar.getOnCharacteristicWrite().filter(qh1.characteristicUUIDPredicate(this.e.getUuid())).firstOrError().map(qh1.getBytesFromAssociation());
    }

    @Override // defpackage.a2f
    public boolean d(BluetoothGatt bluetoothGatt) {
        this.e.setValue(this.f);
        return bluetoothGatt.writeCharacteristic(this.e);
    }

    @Override // defpackage.a2f
    public String toString() {
        return "CharacteristicWriteOperation{" + super.toString() + ", characteristic=" + new h69.a(this.e.getUuid(), this.f, true) + '}';
    }
}
