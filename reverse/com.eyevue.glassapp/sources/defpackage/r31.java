package defpackage;

import android.bluetooth.BluetoothDevice;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class r31 {

    @kya
    public final q31 a;
    public int b;
    public int c;

    public r31(@kya BluetoothDevice bluetoothDevice, @kya UUID uuid, @kya UUID uuid2, @kya byte[] bArr) {
        this(bluetoothDevice, uuid, uuid2, 0, bArr, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((r31) obj).a);
    }

    public wkb getCallback() {
        return this.a.getCallback();
    }

    @kya
    public UUID getCharacteristicUUID() {
        return this.a.getCharacteristicUUID();
    }

    @kya
    public byte[] getData() {
        return this.a.getData();
    }

    @kya
    public BluetoothDevice getDevice() {
        return this.a.getDevice();
    }

    @kya
    public q31 getSendParam() {
        return this.a;
    }

    @kya
    public UUID getServiceUUID() {
        return this.a.getServiceUUID();
    }

    public int getStatus() {
        return this.c;
    }

    public int getWriteType() {
        return this.a.getWriteType();
    }

    public int hashCode() {
        return Objects.hash(this.a);
    }

    public boolean isSendFailedOverLimit() {
        int i = this.b + 1;
        this.b = i;
        if (i >= this.a.getRetryLimit()) {
            return true;
        }
        this.c = -1;
        return false;
    }

    public r31 setCallback(wkb wkbVar) {
        this.a.setCallback(wkbVar);
        return this;
    }

    public r31 setStatus(int i) {
        this.c = i;
        return this;
    }

    public String toString() {
        return "BleSendTask{sendParam=" + this.a + ", retryCount=" + this.b + ", status=" + this.c + '}';
    }

    public r31(@kya BluetoothDevice bluetoothDevice, @kya UUID uuid, @kya UUID uuid2, int i, @kya byte[] bArr, wkb wkbVar) {
        this(new q31(bluetoothDevice, uuid, uuid2, i, bArr, 3, wkbVar));
    }

    public r31(@kya q31 q31Var) {
        this.a = q31Var;
        this.b = 0;
        this.c = -1;
    }
}
