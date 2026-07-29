package defpackage;

import android.bluetooth.BluetoothGattCharacteristic;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class nf7 {
    public final ku1 a;

    @jp7
    public nf7(ku1 ku1Var) {
        this.a = ku1Var;
    }

    public String createMismatchMessage(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        return String.format(Locale.getDefault(), "Characteristic %s supports properties: %s (%d) does not have any property matching %s (%d)", h69.getUuidToLog(bluetoothGattCharacteristic.getUuid()), this.a.propertiesIntToString(bluetoothGattCharacteristic.getProperties()), Integer.valueOf(bluetoothGattCharacteristic.getProperties()), this.a.propertiesIntToString(i), Integer.valueOf(i));
    }
}
