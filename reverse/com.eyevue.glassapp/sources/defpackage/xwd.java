package defpackage;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes5.dex */
public class xwd implements b5e {
    public final BluetoothDevice a;
    public final int b;
    public final long c;
    public final u4e d;
    public final k4e e;
    public final o28 f;

    public xwd(BluetoothDevice bluetoothDevice, int i, long j, u4e u4eVar, k4e k4eVar, o28 o28Var) {
        this.a = bluetoothDevice;
        this.b = i;
        this.c = j;
        this.d = u4eVar;
        this.e = k4eVar;
        this.f = o28Var;
    }

    @Override // defpackage.b5e
    public String getAddress() {
        return this.a.getAddress();
    }

    public BluetoothDevice getBluetoothDevice() {
        return this.a;
    }

    @Override // defpackage.b5e
    public String getDeviceName() {
        BluetoothDevice bluetoothDevice = getBluetoothDevice();
        if (bluetoothDevice == null) {
            return null;
        }
        return bluetoothDevice.getName();
    }

    @Override // defpackage.b5e
    public int getRssi() {
        return this.b;
    }

    @Override // defpackage.b5e
    public k4e getScanCallbackType() {
        return this.e;
    }

    @Override // defpackage.b5e
    public u4e getScanRecord() {
        return this.d;
    }

    @Override // defpackage.b5e
    public long getTimestampNanos() {
        return this.c;
    }

    public o28 isConnectable() {
        return this.f;
    }
}
