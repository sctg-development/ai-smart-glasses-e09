package defpackage;

import android.bluetooth.BluetoothGatt;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class jla implements ld5<ila> {
    public final c0d<vwd> a;
    public final c0d<BluetoothGatt> b;
    public final c0d<lcg> c;
    public final c0d<Integer> d;

    public jla(c0d<vwd> c0dVar, c0d<BluetoothGatt> c0dVar2, c0d<lcg> c0dVar3, c0d<Integer> c0dVar4) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
        this.d = c0dVar4;
    }

    public static jla create(c0d<vwd> c0dVar, c0d<BluetoothGatt> c0dVar2, c0d<lcg> c0dVar3, c0d<Integer> c0dVar4) {
        return new jla(c0dVar, c0dVar2, c0dVar3, c0dVar4);
    }

    public static ila newInstance(vwd vwdVar, BluetoothGatt bluetoothGatt, lcg lcgVar, int i) {
        return new ila(vwdVar, bluetoothGatt, lcgVar, i);
    }

    @Override // defpackage.c0d
    public ila get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get().intValue());
    }
}
