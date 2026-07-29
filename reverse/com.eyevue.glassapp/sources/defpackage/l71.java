package defpackage;

import android.bluetooth.BluetoothGatt;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
@ks2
public class l71 {
    public final AtomicReference<BluetoothGatt> a = new AtomicReference<>();

    @jp7
    public l71() {
    }

    public BluetoothGatt getBluetoothGatt() {
        return this.a.get();
    }

    public void updateBluetoothGatt(@kya BluetoothGatt bluetoothGatt) {
        fra.a(this.a, null, bluetoothGatt);
    }
}
