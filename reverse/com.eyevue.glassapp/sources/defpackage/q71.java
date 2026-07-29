package defpackage;

import android.bluetooth.BluetoothManager;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class q71 implements ld5<p71> {
    public final c0d<BluetoothManager> a;

    public q71(c0d<BluetoothManager> c0dVar) {
        this.a = c0dVar;
    }

    public static q71 create(c0d<BluetoothManager> c0dVar) {
        return new q71(c0dVar);
    }

    public static p71 newInstance(BluetoothManager bluetoothManager) {
        return new p71(bluetoothManager);
    }

    @Override // defpackage.c0d
    public p71 get() {
        return newInstance(this.a.get());
    }
}
