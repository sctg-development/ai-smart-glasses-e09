package defpackage;

import android.app.PendingIntent;
import android.bluetooth.le.ScanResult;
import android.content.Intent;
import com.polidea.rxandroidble3.scan.ScanFilter;
import com.polidea.rxandroidble3.scan.ScanSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@pxf(26)
public class mm0 implements lm0 {
    public static final int e = 0;
    public final wvd a;
    public final vu b;
    public final sy7 c;
    public final dz7 d;

    @jp7
    public mm0(wvd wvdVar, vu vuVar, sy7 sy7Var, dz7 dz7Var) {
        this.a = wvdVar;
        this.b = vuVar;
        this.c = sy7Var;
        this.d = dz7Var;
    }

    private a5e convertScanResultToRxAndroidBLEModel(int i, ScanResult scanResult) {
        return this.d.apply(this.c.create(i, scanResult));
    }

    private static List<ScanResult> extractScanResults(@kya Intent intent) {
        return (List) intent.getSerializableExtra("android.bluetooth.le.extra.LIST_SCAN_RESULT");
    }

    @Override // defpackage.lm0
    public List<a5e> onScanResultReceived(@kya Intent intent) {
        int intExtra = intent.getIntExtra("android.bluetooth.le.extra.CALLBACK_TYPE", -1);
        int intExtra2 = intent.getIntExtra("android.bluetooth.le.extra.ERROR_CODE", 0);
        List<ScanResult> listExtractScanResults = extractScanResults(intent);
        ArrayList arrayList = new ArrayList();
        if (intExtra2 != 0) {
            throw new o31(intExtra2);
        }
        Iterator<ScanResult> it = listExtractScanResults.iterator();
        while (it.hasNext()) {
            arrayList.add(convertScanResultToRxAndroidBLEModel(intExtra, it.next()));
        }
        return arrayList;
    }

    @Override // defpackage.lm0
    @smd(26)
    public void scanBleDeviceInBackground(@kya PendingIntent pendingIntent, ScanSettings scanSettings, ScanFilter... scanFilterArr) {
        if (!this.a.isBluetoothEnabled()) {
            zwd.w("PendingIntent based scanning is available only when Bluetooth is ON.", new Object[0]);
            throw new o31(1);
        }
        zwd.i("Requesting pending intent based scan.", new Object[0]);
        int iStartLeScan = this.a.startLeScan(this.b.toNativeFilters(scanFilterArr), this.b.toNativeSettings(scanSettings), pendingIntent);
        if (iStartLeScan == 0) {
            return;
        }
        o31 o31Var = new o31(iStartLeScan);
        zwd.w(o31Var, "Failed to start scan", new Object[0]);
        throw o31Var;
    }

    @Override // defpackage.lm0
    @smd(26)
    public void stopBackgroundBleScan(@kya PendingIntent pendingIntent) {
        if (!this.a.isBluetoothEnabled()) {
            zwd.w("PendingIntent based scanning is available only when Bluetooth is ON.", new Object[0]);
        } else {
            zwd.i("Stopping pending intent based scan.", new Object[0]);
            this.a.stopLeScan(pendingIntent);
        }
    }
}
