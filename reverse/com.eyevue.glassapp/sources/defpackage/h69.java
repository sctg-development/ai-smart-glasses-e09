package defpackage;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes5.dex */
public class h69 {
    public static final char[] a = "0123456789ABCDEF".toCharArray();

    public static class a {
        public final UUID a;
        public final byte[] b;
        public final boolean c;

        public a(UUID uuid, byte[] bArr, boolean z) {
            this.a = uuid;
            this.b = bArr;
            this.c = z;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[uuid='");
            sb.append(h69.getUuidToLog(this.a));
            if (this.c) {
                str = "', hexValue=" + h69.bytesToHex(this.b);
            } else {
                str = "'";
            }
            sb.append(str);
            sb.append(g2.l);
            return sb.toString();
        }
    }

    private h69() {
    }

    public static String bytesToHex(byte[] bArr) {
        if (bArr == null) {
            return "null";
        }
        if (!zwd.getShouldLogAttributeValues()) {
            return "[...]";
        }
        int length = bArr.length;
        if (length == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        int i = length - 1;
        int i2 = (length * 2) + (i * 2);
        char[] cArr = new char[i2 + 2];
        for (int i3 = 0; i3 < length; i3++) {
            byte b = bArr[i3];
            int i4 = i3 * 2;
            int i5 = i4 + 1 + i4;
            char[] cArr2 = a;
            cArr[i5] = cArr2[(b & 255) >>> 4];
            cArr[i5 + 1] = cArr2[b & 15];
        }
        for (int i6 = 0; i6 < i; i6++) {
            int i7 = i6 * 2;
            int i8 = i7 + 1 + i7;
            cArr[i8 + 2] = g2.g;
            cArr[i8 + 3] = ' ';
        }
        cArr[0] = g2.k;
        cArr[i2 + 1] = g2.l;
        return new String(cArr);
    }

    private static String commonCallbackMessage() {
        return " %24s()";
    }

    public static String commonMacMessage(BluetoothGatt bluetoothGatt) {
        return bluetoothGatt == null ? "MAC=null" : commonMacMessage(bluetoothGatt.getDevice().getAddress());
    }

    private static String commonStatusMessage() {
        return ", status=%d";
    }

    private static String commonValueMessage() {
        return ", value=%s";
    }

    public static String getUuidSetToLog(Set<UUID> set) {
        int size = set.size();
        String[] strArr = new String[size];
        Iterator<UUID> it = set.iterator();
        for (int i = 0; i < size; i++) {
            strArr[i] = getUuidToLog(it.next());
        }
        return Arrays.toString(strArr);
    }

    public static String getUuidToLog(UUID uuid) {
        return zwd.getUuidLogSetting() == 2 ? uuid.toString() : "...";
    }

    public static void logCallback(String str, BluetoothGatt bluetoothGatt, int i, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z) {
        if (zwd.isAtLeast(4)) {
            zwd.i(commonMacMessage(bluetoothGatt) + commonCallbackMessage() + commonStatusMessage() + commonValueMessage(), str, Integer.valueOf(i), new a(bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getValue(), z));
        }
    }

    public static void logConnectionUpdateCallback(String str, BluetoothGatt bluetoothGatt, int i, int i2, int i3, int i4) {
        if (zwd.isAtLeast(4)) {
            zwd.i(commonMacMessage(bluetoothGatt) + commonCallbackMessage() + commonStatusMessage() + ", interval=%d (%.2f ms), latency=%d, timeout=%d (%.0f ms)", str, Integer.valueOf(i), Integer.valueOf(i2), Float.valueOf(i2 * 1.25f), Integer.valueOf(i3), Integer.valueOf(i4), Float.valueOf(i4 * 10.0f));
        }
    }

    public static void logOperationFinished(bpb bpbVar, long j, long j2) {
        if (zwd.isAtLeast(3)) {
            zwd.d("FINISHED %s(%d) in %d ms", bpbVar.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(bpbVar)), Long.valueOf(j2 - j));
        }
    }

    public static void logOperationQueued(bpb bpbVar) {
        if (zwd.isAtLeast(3)) {
            zwd.d("QUEUED   %s(%d)", bpbVar.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(bpbVar)));
        }
    }

    public static void logOperationRemoved(bpb bpbVar) {
        if (zwd.isAtLeast(3)) {
            zwd.d("REMOVED  %s(%d)", bpbVar.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(bpbVar)));
        }
    }

    public static void logOperationRunning(bpb bpbVar) {
        zwd.i("RUNNING  %s", bpbVar);
    }

    public static void logOperationSkippedBecauseDisposedWhenAboutToRun(bpb bpbVar) {
        if (zwd.isAtLeast(2)) {
            zwd.v("SKIPPED  %s(%d) just before running — is disposed", bpbVar.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(bpbVar)));
        }
    }

    public static void logOperationStarted(bpb bpbVar) {
        if (zwd.isAtLeast(3)) {
            zwd.d("STARTED  %s(%d)", bpbVar.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(bpbVar)));
        }
    }

    public static a wrap(BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z) {
        return new a(bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getValue(), z);
    }

    public static a wrap(BluetoothGattDescriptor bluetoothGattDescriptor, boolean z) {
        return new a(bluetoothGattDescriptor.getUuid(), bluetoothGattDescriptor.getValue(), z);
    }

    public static String commonMacMessage(String str) {
        if (str == null) {
            return "MAC=null";
        }
        int macAddressLogSetting = zwd.getMacAddressLogSetting();
        if (macAddressLogSetting == 3) {
            str = str.substring(0, 15) + "XX";
        } else if (macAddressLogSetting == Integer.MAX_VALUE) {
            str = "XX:XX:XX:XX:XX:XX";
        }
        return String.format("MAC='%s'", str);
    }

    public static void logCallback(String str, BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z) {
        if (zwd.isAtLeast(4)) {
            zwd.i(commonMacMessage(bluetoothGatt) + commonCallbackMessage() + commonValueMessage(), str, new a(bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getValue(), z));
        }
    }

    public static void logCallback(String str, BluetoothGatt bluetoothGatt, int i, BluetoothGattDescriptor bluetoothGattDescriptor, boolean z) {
        if (zwd.isAtLeast(4)) {
            zwd.i(commonMacMessage(bluetoothGatt) + commonCallbackMessage() + commonStatusMessage() + commonValueMessage(), str, Integer.valueOf(i), new a(bluetoothGattDescriptor.getUuid(), bluetoothGattDescriptor.getValue(), z));
        }
    }

    public static void logCallback(String str, BluetoothGatt bluetoothGatt, int i) {
        if (zwd.isAtLeast(4)) {
            zwd.i(commonMacMessage(bluetoothGatt) + commonCallbackMessage() + commonStatusMessage(), str, Integer.valueOf(i));
        }
    }

    public static void logCallback(String str, BluetoothGatt bluetoothGatt, int i, int i2) {
        if (zwd.isAtLeast(4)) {
            zwd.i(commonMacMessage(bluetoothGatt) + commonCallbackMessage() + commonStatusMessage() + commonValueMessage(), str, Integer.valueOf(i), Integer.valueOf(i2));
        }
    }
}
