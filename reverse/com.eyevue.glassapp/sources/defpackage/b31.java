package defpackage;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import androidx.media3.exoplayer.d;

/* JADX INFO: loaded from: classes5.dex */
public class b31 {
    public static final int i = 2;

    @kya
    public final BluetoothDevice a;
    public BluetoothGatt b;
    public int c;
    public int d;

    @kya
    public final s21 e;
    public final int f;
    public int g;
    public boolean h;

    public b31(@kya BluetoothDevice bluetoothDevice, @kya s21 s21Var) {
        this(bluetoothDevice, s21Var, 2);
    }

    public boolean equals(@l1b Object obj) {
        if (obj instanceof b31) {
            return this.a.equals(((b31) obj).a);
        }
        return false;
    }

    public int getBleMtu() {
        return this.c;
    }

    public BluetoothGatt getBluetoothGatt() {
        return this.b;
    }

    @kya
    public s21 getConnectParam() {
        return this.e;
    }

    public int getConnection() {
        return this.d;
    }

    @kya
    public BluetoothDevice getDevice() {
        return this.a;
    }

    public int getRetryCount() {
        return this.g;
    }

    public int getRetryLimit() {
        return this.f;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public boolean isConnectATT() {
        return this.e.getTransport() == 1;
    }

    public boolean isConnected() {
        return this.d == 2 && this.b != null;
    }

    public boolean isOverRetryLimit() {
        int i2 = this.g + 1;
        this.g = i2;
        return i2 >= this.f;
    }

    public boolean isUsing() {
        return this.h;
    }

    @nrf({"Range"})
    public b31 setBleMtu(@nu7(from = d.z, to = 509) int i2) {
        if (i2 >= 128) {
            i2 -= 6;
        }
        this.c = i2;
        return this;
    }

    public b31 setBluetoothGatt(BluetoothGatt bluetoothGatt) {
        this.b = bluetoothGatt;
        return this;
    }

    public b31 setConnection(int i2) {
        this.d = i2;
        if (i2 != 2) {
            setUsing(false);
            return this;
        }
        this.g = 0;
        this.e.resetRetryCount();
        return this;
    }

    public b31 setUsing(boolean z) {
        this.h = z;
        return this;
    }

    public String toString() {
        return "BleDevice{device=" + this.a + ", \nconnectParam=" + this.e + ", \nbluetoothGatt=" + this.b + ", bleMtu=" + this.c + ", connection=" + c81.printBtConnectionState(this.d) + ", isUsing=" + this.h + '}';
    }

    public b31(@kya BluetoothDevice bluetoothDevice, @kya s21 s21Var, int i2) {
        this.c = 20;
        this.d = 0;
        this.a = bluetoothDevice;
        this.e = s21Var;
        this.f = i2;
        s21Var.resetRetryCount();
    }
}
