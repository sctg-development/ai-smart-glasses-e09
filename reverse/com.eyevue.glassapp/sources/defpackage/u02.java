package defpackage;

import android.bluetooth.BluetoothManager;
import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
@h8e
@m2d
@ee3
public final class u02 implements ld5<BluetoothManager> {
    public final c0d<Context> a;

    public u02(c0d<Context> c0dVar) {
        this.a = c0dVar;
    }

    public static u02 create(c0d<Context> c0dVar) {
        return new u02(c0dVar);
    }

    public static BluetoothManager provideBluetoothManager(Context context) {
        return (BluetoothManager) ypc.checkNotNullFromProvides(p02.d.j(context));
    }

    @Override // defpackage.c0d
    public BluetoothManager get() {
        return provideBluetoothManager(this.a.get());
    }
}
