package defpackage;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class ph1<T> {
    public final T a;
    public final byte[] b;

    public ph1(@kya T t, byte[] bArr) {
        this.a = t;
        this.b = bArr;
    }

    public static <T> ph1<T> create(T t, byte[] bArr) {
        return new ph1<>(t, bArr);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ph1)) {
            return false;
        }
        ph1 ph1Var = (ph1) obj;
        return Arrays.equals(ph1Var.b, this.b) && ph1Var.a.equals(this.a);
    }

    public int hashCode() {
        return this.a.hashCode() ^ Arrays.hashCode(this.b);
    }

    public String toString() {
        String simpleName;
        T t = this.a;
        if (t instanceof BluetoothGattCharacteristic) {
            simpleName = BluetoothGattCharacteristic.class.getSimpleName() + wja.c + ((BluetoothGattCharacteristic) this.a).getUuid().toString() + wja.d;
        } else if (t instanceof BluetoothGattDescriptor) {
            simpleName = BluetoothGattDescriptor.class.getSimpleName() + wja.c + ((BluetoothGattDescriptor) this.a).getUuid().toString() + wja.d;
        } else if (t instanceof UUID) {
            simpleName = UUID.class.getSimpleName() + wja.c + this.a.toString() + wja.d;
        } else {
            simpleName = t.getClass().getSimpleName();
        }
        return getClass().getSimpleName() + "[first=" + simpleName + ", second=" + Arrays.toString(this.b) + "]";
    }
}
