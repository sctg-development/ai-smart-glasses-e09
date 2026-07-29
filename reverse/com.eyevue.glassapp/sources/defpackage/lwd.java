package defpackage;

import android.bluetooth.BluetoothGatt;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.internal.connection.ConnectionScope")
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class lwd implements ld5<kwd> {
    public final c0d<ds2> a;
    public final c0d<vwd> b;
    public final c0d<BluetoothGatt> c;
    public final c0d<kle> d;
    public final c0d<a0b> e;
    public final c0d<hla> f;
    public final c0d<r04> g;
    public final c0d<opb> h;
    public final c0d<jwd.c> i;
    public final c0d<e6e> j;
    public final c0d<kf7> k;

    public lwd(c0d<ds2> c0dVar, c0d<vwd> c0dVar2, c0d<BluetoothGatt> c0dVar3, c0d<kle> c0dVar4, c0d<a0b> c0dVar5, c0d<hla> c0dVar6, c0d<r04> c0dVar7, c0d<opb> c0dVar8, c0d<jwd.c> c0dVar9, c0d<e6e> c0dVar10, c0d<kf7> c0dVar11) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
        this.d = c0dVar4;
        this.e = c0dVar5;
        this.f = c0dVar6;
        this.g = c0dVar7;
        this.h = c0dVar8;
        this.i = c0dVar9;
        this.j = c0dVar10;
        this.k = c0dVar11;
    }

    public static lwd create(c0d<ds2> c0dVar, c0d<vwd> c0dVar2, c0d<BluetoothGatt> c0dVar3, c0d<kle> c0dVar4, c0d<a0b> c0dVar5, c0d<hla> c0dVar6, c0d<r04> c0dVar7, c0d<opb> c0dVar8, c0d<jwd.c> c0dVar9, c0d<e6e> c0dVar10, c0d<kf7> c0dVar11) {
        return new lwd(c0dVar, c0dVar2, c0dVar3, c0dVar4, c0dVar5, c0dVar6, c0dVar7, c0dVar8, c0dVar9, c0dVar10, c0dVar11);
    }

    public static kwd newInstance(ds2 ds2Var, vwd vwdVar, BluetoothGatt bluetoothGatt, Object obj, Object obj2, Object obj3, Object obj4, opb opbVar, c0d<jwd.c> c0dVar, e6e e6eVar, kf7 kf7Var) {
        return new kwd(ds2Var, vwdVar, bluetoothGatt, (kle) obj, (a0b) obj2, (hla) obj3, (r04) obj4, opbVar, c0dVar, e6eVar, kf7Var);
    }

    @Override // defpackage.c0d
    public kwd get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get(), this.f.get(), this.g.get(), this.h.get(), this.i, this.j.get(), this.k.get());
    }
}
