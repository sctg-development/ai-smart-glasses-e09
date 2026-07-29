package defpackage;

import android.bluetooth.BluetoothGatt;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.internal.connection.ConnectionScope")
@m2d
@ee3
public final class lle implements ld5<kle> {
    public final c0d<ds2> a;
    public final c0d<BluetoothGatt> b;
    public final c0d<opb> c;

    public lle(c0d<ds2> c0dVar, c0d<BluetoothGatt> c0dVar2, c0d<opb> c0dVar3) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
    }

    public static lle create(c0d<ds2> c0dVar, c0d<BluetoothGatt> c0dVar2, c0d<opb> c0dVar3) {
        return new lle(c0dVar, c0dVar2, c0dVar3);
    }

    public static kle newInstance(ds2 ds2Var, BluetoothGatt bluetoothGatt, opb opbVar) {
        return new kle(ds2Var, bluetoothGatt, opbVar);
    }

    @Override // defpackage.c0d
    public kle get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get());
    }
}
