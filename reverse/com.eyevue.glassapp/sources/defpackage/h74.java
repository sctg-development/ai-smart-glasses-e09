package defpackage;

import android.bluetooth.BluetoothManager;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class h74 implements ld5<g74> {
    public final c0d<vwd> a;
    public final c0d<l71> b;
    public final c0d<String> c;
    public final c0d<BluetoothManager> d;
    public final c0d<e6e> e;
    public final c0d<lcg> f;
    public final c0d<qs2> g;

    public h74(c0d<vwd> c0dVar, c0d<l71> c0dVar2, c0d<String> c0dVar3, c0d<BluetoothManager> c0dVar4, c0d<e6e> c0dVar5, c0d<lcg> c0dVar6, c0d<qs2> c0dVar7) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
        this.d = c0dVar4;
        this.e = c0dVar5;
        this.f = c0dVar6;
        this.g = c0dVar7;
    }

    public static h74 create(c0d<vwd> c0dVar, c0d<l71> c0dVar2, c0d<String> c0dVar3, c0d<BluetoothManager> c0dVar4, c0d<e6e> c0dVar5, c0d<lcg> c0dVar6, c0d<qs2> c0dVar7) {
        return new h74(c0dVar, c0dVar2, c0dVar3, c0dVar4, c0dVar5, c0dVar6, c0dVar7);
    }

    public static g74 newInstance(vwd vwdVar, l71 l71Var, String str, BluetoothManager bluetoothManager, e6e e6eVar, lcg lcgVar, qs2 qs2Var) {
        return new g74(vwdVar, l71Var, str, bluetoothManager, e6eVar, lcgVar, qs2Var);
    }

    @Override // defpackage.c0d
    public g74 get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get(), this.f.get(), this.g.get());
    }
}
