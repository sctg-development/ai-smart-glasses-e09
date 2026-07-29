package defpackage;

import android.bluetooth.BluetoothGatt;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class js2 implements ld5<is2> {
    public final c0d<vwd> a;
    public final c0d<BluetoothGatt> b;
    public final c0d<lcg> c;
    public final c0d<Integer> d;
    public final c0d<lcg> e;

    public js2(c0d<vwd> c0dVar, c0d<BluetoothGatt> c0dVar2, c0d<lcg> c0dVar3, c0d<Integer> c0dVar4, c0d<lcg> c0dVar5) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
        this.d = c0dVar4;
        this.e = c0dVar5;
    }

    public static js2 create(c0d<vwd> c0dVar, c0d<BluetoothGatt> c0dVar2, c0d<lcg> c0dVar3, c0d<Integer> c0dVar4, c0d<lcg> c0dVar5) {
        return new js2(c0dVar, c0dVar2, c0dVar3, c0dVar4, c0dVar5);
    }

    public static is2 newInstance(vwd vwdVar, BluetoothGatt bluetoothGatt, lcg lcgVar, int i, lcg lcgVar2) {
        return new is2(vwdVar, bluetoothGatt, lcgVar, i, lcgVar2);
    }

    @Override // defpackage.c0d
    public is2 get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get().intValue(), this.e.get());
    }
}
