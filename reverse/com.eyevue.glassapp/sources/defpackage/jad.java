package defpackage;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes5.dex */
public class jad extends vf3 {
    public final BluetoothDevice d;
    public final byte[] e;
    public int f;

    public jad(BluetoothDevice bluetoothDevice, byte[] bArr) {
        super(1);
        this.f = 530;
        this.d = bluetoothDevice;
        this.e = bArr;
    }

    public byte[] getData() {
        return this.e;
    }

    public BluetoothDevice getDevice() {
        return this.d;
    }

    public int getDeviceSendMtu() {
        return this.f;
    }

    public void setDeviceSendMtu(int i) {
        this.f = i;
    }

    @Override // defpackage.vf3
    public String toString() {
        return "ReceivedDataInfo{device=" + this.d + ", data=" + mj1.byte2HexStr(this.e) + ", deviceSendMtu=" + this.f + '}';
    }
}
