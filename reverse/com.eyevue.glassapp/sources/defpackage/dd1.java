package defpackage;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes5.dex */
public class dd1 extends vo0<xkb> {
    public void onA2dpStatus(final BluetoothDevice bluetoothDevice, final int i) {
        a(new vo0.b() { // from class: xc1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((xkb) obj).onA2dpStatus(bluetoothDevice, i);
            }
        });
    }

    public void onAdapterStatus(final boolean z, final boolean z2) {
        a(new vo0.b() { // from class: bd1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((xkb) obj).onAdapterStatus(z, z2);
            }
        });
    }

    public void onBtDeviceConnection(final BluetoothDevice bluetoothDevice, final int i) {
        a(new vo0.b() { // from class: ad1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((xkb) obj).onBtDeviceConnection(bluetoothDevice, i);
            }
        });
    }

    public void onDiscovery(final BluetoothDevice bluetoothDevice, final p31 p31Var) {
        a(new vo0.b() { // from class: yc1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((xkb) obj).onDiscovery(bluetoothDevice, p31Var);
            }
        });
    }

    public void onDiscoveryStatus(final boolean z, final boolean z2) {
        a(new vo0.b() { // from class: zc1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((xkb) obj).onDiscoveryStatus(z, z2);
            }
        });
    }

    public void onHfpStatus(final BluetoothDevice bluetoothDevice, final int i) {
        a(new vo0.b() { // from class: cd1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((xkb) obj).onHfpStatus(bluetoothDevice, i);
            }
        });
    }
}
