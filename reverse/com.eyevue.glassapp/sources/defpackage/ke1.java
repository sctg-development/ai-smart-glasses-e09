package defpackage;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes5.dex */
public class ke1 extends vo0<sc7> implements sc7 {
    @Override // defpackage.uc7
    public void onA2dpStatus(final BluetoothDevice bluetoothDevice, final int i) {
        a(new vo0.b() { // from class: je1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((sc7) obj).onA2dpStatus(bluetoothDevice, i);
            }
        });
    }

    @Override // defpackage.uc7
    public void onAdapterStatus(final boolean z, final boolean z2) {
        a(new vo0.b() { // from class: ae1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((sc7) obj).onAdapterStatus(z, z2);
            }
        });
    }

    @Override // defpackage.sc7
    public void onBleDataBlockChanged(final BluetoothDevice bluetoothDevice, final int i, final int i2) {
        a(new vo0.b() { // from class: ce1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((sc7) obj).onBleDataBlockChanged(bluetoothDevice, i, i2);
            }
        });
    }

    @Override // defpackage.uc7
    public void onBtDeviceConnection(final BluetoothDevice bluetoothDevice, final int i) {
        a(new vo0.b() { // from class: be1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((sc7) obj).onBtDeviceConnection(bluetoothDevice, i);
            }
        });
    }

    @Override // defpackage.sc7
    public void onConnection(final BluetoothDevice bluetoothDevice, final int i) {
        a(new vo0.b() { // from class: zd1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((sc7) obj).onConnection(bluetoothDevice, i);
            }
        });
    }

    @Override // defpackage.uc7
    public void onDiscovery(final BluetoothDevice bluetoothDevice, final p31 p31Var) {
        a(new vo0.b() { // from class: he1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((sc7) obj).onDiscovery(bluetoothDevice, p31Var);
            }
        });
    }

    @Override // defpackage.uc7
    public void onDiscoveryStatus(final boolean z, final boolean z2) {
        a(new vo0.b() { // from class: fe1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((sc7) obj).onDiscoveryStatus(z, z2);
            }
        });
    }

    @Override // defpackage.sc7
    public void onError(final ep0 ep0Var) {
        a(new vo0.b() { // from class: de1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((sc7) obj).onError(ep0Var);
            }
        });
    }

    @Override // defpackage.uc7
    public void onHfpStatus(final BluetoothDevice bluetoothDevice, final int i) {
        a(new vo0.b() { // from class: ie1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((sc7) obj).onHfpStatus(bluetoothDevice, i);
            }
        });
    }

    @Override // defpackage.sc7
    public void onMandatoryUpgrade(final BluetoothDevice bluetoothDevice) {
        a(new vo0.b() { // from class: ge1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((sc7) obj).onMandatoryUpgrade(bluetoothDevice);
            }
        });
    }

    @Override // defpackage.sc7
    public void onReceiveCommand(final BluetoothDevice bluetoothDevice, final sb2 sb2Var) {
        a(new vo0.b() { // from class: ee1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((sc7) obj).onReceiveCommand(bluetoothDevice, sb2Var);
            }
        });
    }
}
