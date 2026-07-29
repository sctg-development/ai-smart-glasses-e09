package defpackage;

import android.content.Context;
import com.polidea.rxandroidble3.scan.ScanFilter;
import com.polidea.rxandroidble3.scan.ScanSettings;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public abstract class yvd {

    public enum a {
        BLUETOOTH_NOT_AVAILABLE,
        LOCATION_PERMISSION_NOT_GRANTED,
        BLUETOOTH_NOT_ENABLED,
        LOCATION_SERVICES_NOT_ENABLED,
        READY
    }

    public static yvd create(@kya Context context) {
        return ae3.builder().applicationContext(context.getApplicationContext()).build().rxBleClient();
    }

    @Deprecated
    public static void setLogLevel(int i) {
        zwd.setLogLevel(i);
    }

    public static void updateLogOptions(c59 c59Var) {
        zwd.updateLogOptions(c59Var);
    }

    public abstract lm0 getBackgroundScanner();

    public abstract nwd getBleDevice(@kya String str);

    public abstract Set<nwd> getBondedDevices();

    public abstract Set<nwd> getConnectedPeripherals();

    public abstract String[] getRecommendedConnectRuntimePermissions();

    public abstract String[] getRecommendedScanRuntimePermissions();

    public abstract a getState();

    public abstract boolean isConnectRuntimePermissionGranted();

    public abstract boolean isScanRuntimePermissionGranted();

    public abstract c4b<a> observeStateChanges();

    public abstract c4b<a5e> scanBleDevices(ScanSettings scanSettings, ScanFilter... scanFilterArr);

    @Deprecated
    public abstract c4b<bxd> scanBleDevices(@l1b UUID... uuidArr);
}
