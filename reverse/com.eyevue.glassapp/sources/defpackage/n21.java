package defpackage;

import android.bluetooth.BluetoothGattCharacteristic;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public class n21 extends d31 {

    @Deprecated
    public static final int c = -1;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public final BluetoothGattCharacteristic a;
    public final int b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @Deprecated
    public n21(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        super(createMessage(bluetoothGattCharacteristic, -1));
        this.a = bluetoothGattCharacteristic;
        this.b = -1;
    }

    private static String createMessage(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        return reasonDescription(i) + " (code " + i + ") with characteristic UUID " + bluetoothGattCharacteristic.getUuid();
    }

    private static String reasonDescription(int i) {
        if (i == 1) {
            return "Cannot set local notification";
        }
        if (i != 2) {
            return i != 3 ? "Unknown error" : "Cannot write client characteristic config descriptor";
        }
        return "Cannot find client characteristic config descriptor";
    }

    public BluetoothGattCharacteristic getBluetoothGattCharacteristic() {
        return this.a;
    }

    public int getReason() {
        return this.b;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public n21(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i, Throwable th) {
        super(createMessage(bluetoothGattCharacteristic, i), th);
        this.a = bluetoothGattCharacteristic;
        this.b = i;
    }
}
