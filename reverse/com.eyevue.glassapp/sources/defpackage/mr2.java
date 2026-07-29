package defpackage;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class mr2 implements ld5<lr2> {
    public final c0d<BluetoothDevice> a;
    public final c0d<t21> b;
    public final c0d<vwd> c;
    public final c0d<l71> d;
    public final c0d<lcg> e;
    public final c0d<Boolean> f;
    public final c0d<qs2> g;

    public mr2(c0d<BluetoothDevice> c0dVar, c0d<t21> c0dVar2, c0d<vwd> c0dVar3, c0d<l71> c0dVar4, c0d<lcg> c0dVar5, c0d<Boolean> c0dVar6, c0d<qs2> c0dVar7) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
        this.d = c0dVar4;
        this.e = c0dVar5;
        this.f = c0dVar6;
        this.g = c0dVar7;
    }

    public static mr2 create(c0d<BluetoothDevice> c0dVar, c0d<t21> c0dVar2, c0d<vwd> c0dVar3, c0d<l71> c0dVar4, c0d<lcg> c0dVar5, c0d<Boolean> c0dVar6, c0d<qs2> c0dVar7) {
        return new mr2(c0dVar, c0dVar2, c0dVar3, c0dVar4, c0dVar5, c0dVar6, c0dVar7);
    }

    public static lr2 newInstance(BluetoothDevice bluetoothDevice, t21 t21Var, vwd vwdVar, l71 l71Var, lcg lcgVar, boolean z, qs2 qs2Var) {
        return new lr2(bluetoothDevice, t21Var, vwdVar, l71Var, lcgVar, z, qs2Var);
    }

    @Override // defpackage.c0d
    public lr2 get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get(), this.f.get().booleanValue(), this.g.get());
    }
}
