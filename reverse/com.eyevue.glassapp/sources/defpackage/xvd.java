package defpackage;

import android.bluetooth.BluetoothAdapter;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class xvd implements ld5<wvd> {
    public final c0d<BluetoothAdapter> a;

    public xvd(c0d<BluetoothAdapter> c0dVar) {
        this.a = c0dVar;
    }

    public static xvd create(c0d<BluetoothAdapter> c0dVar) {
        return new xvd(c0dVar);
    }

    public static wvd newInstance(BluetoothAdapter bluetoothAdapter) {
        return new wvd(bluetoothAdapter);
    }

    @Override // defpackage.c0d
    public wvd get() {
        return newInstance(this.a.get());
    }
}
