package defpackage;

import android.bluetooth.BluetoothGatt;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class zr2 implements ld5<BluetoothGatt> {
    public final c0d<l71> a;

    public zr2(c0d<l71> c0dVar) {
        this.a = c0dVar;
    }

    public static zr2 create(c0d<l71> c0dVar) {
        return new zr2(c0dVar);
    }

    public static BluetoothGatt provideBluetoothGatt(l71 l71Var) {
        return (BluetoothGatt) ypc.checkNotNullFromProvides(wr2.m(l71Var));
    }

    @Override // defpackage.c0d
    public BluetoothGatt get() {
        return provideBluetoothGatt(this.a.get());
    }
}
