package defpackage;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class w14 implements ld5<BluetoothDevice> {
    public final c0d<String> a;
    public final c0d<wvd> b;

    public w14(c0d<String> c0dVar, c0d<wvd> c0dVar2) {
        this.a = c0dVar;
        this.b = c0dVar2;
    }

    public static w14 create(c0d<String> c0dVar, c0d<wvd> c0dVar2) {
        return new w14(c0dVar, c0dVar2);
    }

    public static BluetoothDevice provideBluetoothDevice(String str, wvd wvdVar) {
        return (BluetoothDevice) ypc.checkNotNullFromProvides(v14.c(str, wvdVar));
    }

    @Override // defpackage.c0d
    public BluetoothDevice get() {
        return provideBluetoothDevice(this.a.get(), this.b.get());
    }
}
