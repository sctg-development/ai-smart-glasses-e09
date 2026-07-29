package defpackage;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattDescriptor;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class o04 implements ld5<n04> {
    public final c0d<vwd> a;
    public final c0d<BluetoothGatt> b;
    public final c0d<lcg> c;
    public final c0d<BluetoothGattDescriptor> d;

    public o04(c0d<vwd> c0dVar, c0d<BluetoothGatt> c0dVar2, c0d<lcg> c0dVar3, c0d<BluetoothGattDescriptor> c0dVar4) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
        this.d = c0dVar4;
    }

    public static o04 create(c0d<vwd> c0dVar, c0d<BluetoothGatt> c0dVar2, c0d<lcg> c0dVar3, c0d<BluetoothGattDescriptor> c0dVar4) {
        return new o04(c0dVar, c0dVar2, c0dVar3, c0dVar4);
    }

    public static n04 newInstance(vwd vwdVar, BluetoothGatt bluetoothGatt, lcg lcgVar, BluetoothGattDescriptor bluetoothGattDescriptor) {
        return new n04(vwdVar, bluetoothGatt, lcgVar, bluetoothGattDescriptor);
    }

    @Override // defpackage.c0d
    public n04 get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }
}
