package defpackage;

import android.bluetooth.BluetoothGatt;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class u8d implements ld5<t8d> {
    public final c0d<vwd> a;
    public final c0d<BluetoothGatt> b;
    public final c0d<lcg> c;

    public u8d(c0d<vwd> c0dVar, c0d<BluetoothGatt> c0dVar2, c0d<lcg> c0dVar3) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
    }

    public static u8d create(c0d<vwd> c0dVar, c0d<BluetoothGatt> c0dVar2, c0d<lcg> c0dVar3) {
        return new u8d(c0dVar, c0dVar2, c0dVar3);
    }

    public static t8d newInstance(vwd vwdVar, BluetoothGatt bluetoothGatt, lcg lcgVar) {
        return new t8d(vwdVar, bluetoothGatt, lcgVar);
    }

    @Override // defpackage.c0d
    public t8d get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get());
    }
}
