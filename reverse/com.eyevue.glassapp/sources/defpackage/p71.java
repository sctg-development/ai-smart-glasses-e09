package defpackage;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class p71 {
    public final BluetoothManager a;

    @jp7
    public p71(BluetoothManager bluetoothManager) {
        this.a = bluetoothManager;
    }

    public List<BluetoothDevice> getConnectedPeripherals() {
        return this.a.getConnectedDevices(8);
    }
}
