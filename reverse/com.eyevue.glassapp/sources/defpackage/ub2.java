package defpackage;

import android.bluetooth.BluetoothDevice;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class ub2 {
    public final HashMap<String, sb2> a = new HashMap<>();

    public static String getCacheCommandKey(BluetoothDevice bluetoothDevice, int i, int i2) {
        return getCacheCommandKey(bluetoothDevice == null ? "00:00:00:00:00:00" : bluetoothDevice.getAddress(), i, i2);
    }

    public sb2 getCommand(BluetoothDevice bluetoothDevice, int i, int i2) {
        return this.a.get(getCacheCommandKey(bluetoothDevice, i, i2));
    }

    public void putCommandBase(BluetoothDevice bluetoothDevice, sb2 sb2Var) {
        if (sb2Var != null) {
            if (sb2Var.getType() == 2 || sb2Var.getType() == 3) {
                this.a.put(getCacheCommandKey(bluetoothDevice, sb2Var.getId(), sb2Var.getOpCodeSn()), sb2Var);
            }
        }
    }

    public void release() {
        this.a.clear();
    }

    public void removeCommandBase(BluetoothDevice bluetoothDevice, zq0 zq0Var) {
        if (zq0Var != null) {
            removeCommandBase(bluetoothDevice, zq0Var.getOpCode(), zq0Var.getOpCodeSn());
        }
    }

    public void removeCommandBase(BluetoothDevice bluetoothDevice, int i, int i2) {
        this.a.remove(getCacheCommandKey(bluetoothDevice, i, i2));
    }

    public static String getCacheCommandKey(String str, int i, int i2) {
        return oc2.formatString("%s-%s-%s", str, Integer.valueOf(i), Integer.valueOf(i2));
    }
}
