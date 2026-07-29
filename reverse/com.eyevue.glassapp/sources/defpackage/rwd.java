package defpackage;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.internal.DeviceScope")
@m2d
@ee3
public final class rwd implements ld5<qwd> {
    public final c0d<BluetoothDevice> a;
    public final c0d<ct2> b;
    public final c0d<ny0<jwd.d>> c;
    public final c0d<gw1> d;

    public rwd(c0d<BluetoothDevice> c0dVar, c0d<ct2> c0dVar2, c0d<ny0<jwd.d>> c0dVar3, c0d<gw1> c0dVar4) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
        this.d = c0dVar4;
    }

    public static rwd create(c0d<BluetoothDevice> c0dVar, c0d<ct2> c0dVar2, c0d<ny0<jwd.d>> c0dVar3, c0d<gw1> c0dVar4) {
        return new rwd(c0dVar, c0dVar2, c0dVar3, c0dVar4);
    }

    public static qwd newInstance(BluetoothDevice bluetoothDevice, ct2 ct2Var, ny0<jwd.d> ny0Var, gw1 gw1Var) {
        return new qwd(bluetoothDevice, ct2Var, ny0Var, gw1Var);
    }

    @Override // defpackage.c0d
    public qwd get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }
}
