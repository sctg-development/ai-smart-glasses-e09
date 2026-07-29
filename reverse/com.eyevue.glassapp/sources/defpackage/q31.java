package defpackage;

import android.bluetooth.BluetoothDevice;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class q31 {
    public static final int h = 3;

    @kya
    public final BluetoothDevice a;

    @kya
    public final UUID b;

    @kya
    public final UUID c;
    public final int d;

    @kya
    public final byte[] e;
    public final int f;
    public wkb g;

    public q31(@kya BluetoothDevice bluetoothDevice, @kya UUID uuid, @kya UUID uuid2, @kya byte[] bArr) {
        this(bluetoothDevice, uuid, uuid2, bArr, 3, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            q31 q31Var = (q31) obj;
            if (this.a.equals(q31Var.a) && this.b.equals(q31Var.b) && this.c.equals(q31Var.c)) {
                return true;
            }
        }
        return false;
    }

    public wkb getCallback() {
        return this.g;
    }

    @kya
    public UUID getCharacteristicUUID() {
        return this.c;
    }

    @kya
    public byte[] getData() {
        return this.e;
    }

    @kya
    public BluetoothDevice getDevice() {
        return this.a;
    }

    public int getRetryLimit() {
        return this.f;
    }

    @kya
    public UUID getServiceUUID() {
        return this.b;
    }

    public int getWriteType() {
        return this.d;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }

    public q31 setCallback(wkb wkbVar) {
        this.g = wkbVar;
        return this;
    }

    public String toString() {
        return "BleSendParam{device=" + this.a + ", serviceUUID=" + x9h.read16BitUUID(this.b) + ", characteristicUUID=" + x9h.read16BitUUID(this.c) + ", writeType=" + this.d + ", data=" + mj1.byte2HexStr(this.e) + ", retryLimit=" + this.f + ", callback=" + this.g + '}';
    }

    public q31(@kya BluetoothDevice bluetoothDevice, @kya UUID uuid, @kya UUID uuid2, @kya byte[] bArr, wkb wkbVar) {
        this(bluetoothDevice, uuid, uuid2, 0, bArr, 3, wkbVar);
    }

    public q31(@kya BluetoothDevice bluetoothDevice, @kya UUID uuid, @kya UUID uuid2, @kya byte[] bArr, int i, wkb wkbVar) {
        this(bluetoothDevice, uuid, uuid2, 0, bArr, i, wkbVar);
    }

    public q31(@kya BluetoothDevice bluetoothDevice, @kya UUID uuid, @kya UUID uuid2, int i, @kya byte[] bArr, int i2, wkb wkbVar) {
        this.a = bluetoothDevice;
        this.b = uuid;
        this.c = uuid2;
        this.d = i;
        this.e = bArr;
        this.f = i2;
        setCallback(wkbVar);
    }
}
