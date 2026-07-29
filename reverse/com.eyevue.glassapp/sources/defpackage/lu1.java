package defpackage;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;

/* JADX INFO: loaded from: classes5.dex */
public class lu1 extends a2f<byte[]> {
    public final BluetoothGattCharacteristic e;

    public lu1(vwd vwdVar, BluetoothGatt bluetoothGatt, @esa("operation-timeout") lcg lcgVar, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        super(bluetoothGatt, vwdVar, j31.d, lcgVar);
        this.e = bluetoothGattCharacteristic;
    }

    @Override // defpackage.a2f
    public oxe<byte[]> c(vwd vwdVar) {
        return vwdVar.getOnCharacteristicRead().filter(qh1.characteristicUUIDPredicate(this.e.getUuid())).firstOrError().map(qh1.getBytesFromAssociation());
    }

    @Override // defpackage.a2f
    public boolean d(BluetoothGatt bluetoothGatt) {
        return bluetoothGatt.readCharacteristic(this.e);
    }

    @Override // defpackage.a2f
    public String toString() {
        return "CharacteristicReadOperation{" + super.toString() + ", characteristic=" + h69.wrap(this.e, false) + '}';
    }
}
