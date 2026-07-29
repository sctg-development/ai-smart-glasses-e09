package defpackage;

import android.bluetooth.BluetoothGatt;

/* JADX INFO: loaded from: classes5.dex */
public class i31 extends d31 {
    public static final int d = -1;

    @l1b
    public final BluetoothGatt a;
    public final int b;
    public final j31 c;

    @Deprecated
    public i31(int i, j31 j31Var) {
        super(createMessage(null, i, j31Var));
        this.a = null;
        this.b = i;
        this.c = j31Var;
    }

    @nrf({"DefaultLocale"})
    private static String createMessage(@l1b BluetoothGatt bluetoothGatt, int i, j31 j31Var) {
        if (i == -1) {
            return String.format("GATT exception from MAC address %s, with type %s", getMacAddress(bluetoothGatt), j31Var);
        }
        return String.format("GATT exception from %s, status %d (%s), type %s. (Look up status 0x%02x here %s)", h69.commonMacMessage(bluetoothGatt), Integer.valueOf(i), gq6.getGattCallbackStatusDescription(i), j31Var, Integer.valueOf(i), "https://cs.android.com/android/platform/superproject/+/master:packages/modules/Bluetooth/system/stack/include/gatt_api.h");
    }

    public j31 getBleGattOperationType() {
        return this.c;
    }

    public String getMacAddress() {
        return getMacAddress(this.a);
    }

    public int getStatus() {
        return this.b;
    }

    private static String getMacAddress(@l1b BluetoothGatt bluetoothGatt) {
        if (bluetoothGatt == null || bluetoothGatt.getDevice() == null) {
            return null;
        }
        return bluetoothGatt.getDevice().getAddress();
    }

    public i31(@kya BluetoothGatt bluetoothGatt, int i, j31 j31Var) {
        super(createMessage(bluetoothGatt, i, j31Var));
        this.a = bluetoothGatt;
        this.b = i;
        this.c = j31Var;
    }

    public i31(BluetoothGatt bluetoothGatt, j31 j31Var) {
        this(bluetoothGatt, -1, j31Var);
    }
}
