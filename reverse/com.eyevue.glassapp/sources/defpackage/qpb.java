package defpackage;

import android.bluetooth.BluetoothGatt;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class qpb implements ld5<ppb> {
    public final c0d<vwd> a;
    public final c0d<BluetoothGatt> b;
    public final c0d<i69> c;
    public final c0d<lcg> d;
    public final c0d<e6e> e;
    public final c0d<e6e> f;
    public final c0d<t8d> g;

    public qpb(c0d<vwd> c0dVar, c0d<BluetoothGatt> c0dVar2, c0d<i69> c0dVar3, c0d<lcg> c0dVar4, c0d<e6e> c0dVar5, c0d<e6e> c0dVar6, c0d<t8d> c0dVar7) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
        this.d = c0dVar4;
        this.e = c0dVar5;
        this.f = c0dVar6;
        this.g = c0dVar7;
    }

    public static qpb create(c0d<vwd> c0dVar, c0d<BluetoothGatt> c0dVar2, c0d<i69> c0dVar3, c0d<lcg> c0dVar4, c0d<e6e> c0dVar5, c0d<e6e> c0dVar6, c0d<t8d> c0dVar7) {
        return new qpb(c0dVar, c0dVar2, c0dVar3, c0dVar4, c0dVar5, c0dVar6, c0dVar7);
    }

    public static ppb newInstance(vwd vwdVar, BluetoothGatt bluetoothGatt, i69 i69Var, lcg lcgVar, e6e e6eVar, e6e e6eVar2, c0d<t8d> c0dVar) {
        return new ppb(vwdVar, bluetoothGatt, i69Var, lcgVar, e6eVar, e6eVar2, c0dVar);
    }

    @Override // defpackage.c0d
    public ppb get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get(), this.f.get(), this.g);
    }
}
