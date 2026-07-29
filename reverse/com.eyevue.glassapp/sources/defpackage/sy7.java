package defpackage;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanResult;

/* JADX INFO: loaded from: classes5.dex */
@a22
@fpd({fpd.a.LIBRARY_GROUP})
public class sy7 {
    public final y4e a;
    public final p28 b;

    @jp7
    public sy7(y4e y4eVar, p28 p28Var) {
        this.a = y4eVar;
        this.b = p28Var;
    }

    @smd(21)
    private static k4e toScanCallbackType(int i) {
        if (i == 1) {
            return k4e.CALLBACK_TYPE_ALL_MATCHES;
        }
        if (i == 2) {
            return k4e.CALLBACK_TYPE_FIRST_MATCH;
        }
        if (i == 4) {
            return k4e.CALLBACK_TYPE_MATCH_LOST;
        }
        zwd.w("Unknown callback type %d -> check android.bluetooth.le.ScanSettings", Integer.valueOf(i));
        return k4e.CALLBACK_TYPE_UNKNOWN;
    }

    public xwd create(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
        return new xwd(bluetoothDevice, i, System.nanoTime(), this.a.parseFromBytes(bArr), k4e.CALLBACK_TYPE_UNSPECIFIED, o28.LEGACY_UNKNOWN);
    }

    @smd(21)
    public xwd create(ScanResult scanResult) {
        return new xwd(scanResult.getDevice(), scanResult.getRssi(), scanResult.getTimestampNanos(), new x4e(scanResult.getScanRecord(), this.a), k4e.CALLBACK_TYPE_BATCH, this.b.check(scanResult));
    }

    @smd(21)
    public xwd create(int i, ScanResult scanResult) {
        return new xwd(scanResult.getDevice(), scanResult.getRssi(), scanResult.getTimestampNanos(), new x4e(scanResult.getScanRecord(), this.a), toScanCallbackType(i), this.b.check(scanResult));
    }
}
