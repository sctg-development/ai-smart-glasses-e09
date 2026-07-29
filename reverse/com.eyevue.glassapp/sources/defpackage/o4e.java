package defpackage;

import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import com.polidea.rxandroidble3.scan.ScanFilter;
import com.polidea.rxandroidble3.scan.ScanSettings;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@smd(21)
public class o4e extends m4e<xwd, ScanCallback> {

    @kya
    public final sy7 b;

    @kya
    public final vu c;

    @kya
    public final ScanSettings d;

    @kya
    public final rs4 e;

    @l1b
    public final ScanFilter[] f;

    @l1b
    public s7b<xwd> m;

    public class a extends ScanCallback {
        public a() {
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onBatchScanResults(List<ScanResult> list) {
            s7b s7bVar;
            Iterator<ScanResult> it = list.iterator();
            while (it.hasNext()) {
                xwd xwdVarCreate = o4e.this.b.create(it.next());
                if (o4e.this.e.matches(xwdVarCreate) && (s7bVar = o4e.this.m) != null) {
                    s7bVar.onNext(xwdVarCreate);
                }
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int i) {
            s7b s7bVar = o4e.this.m;
            if (s7bVar != null) {
                s7bVar.tryOnError(new o31(o4e.h(i)));
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int i, ScanResult scanResult) {
            s7b s7bVar;
            if (!o4e.this.e.isEmpty() && zwd.isAtLeast(3) && zwd.getShouldLogScannedPeripherals()) {
                ScanRecord scanRecord = scanResult.getScanRecord();
                zwd.d("%s, name=%s, rssi=%d, data=%s", h69.commonMacMessage(scanResult.getDevice().getAddress()), scanResult.getDevice().getName(), Integer.valueOf(scanResult.getRssi()), h69.bytesToHex(scanRecord != null ? scanRecord.getBytes() : null));
            }
            xwd xwdVarCreate = o4e.this.b.create(i, scanResult);
            if (!o4e.this.e.matches(xwdVarCreate) || (s7bVar = o4e.this.m) == null) {
                return;
            }
            s7bVar.onNext(xwdVarCreate);
        }
    }

    public o4e(@kya wvd wvdVar, @kya sy7 sy7Var, @kya vu vuVar, @kya ScanSettings scanSettings, @kya rs4 rs4Var, @l1b ScanFilter[] scanFilterArr) {
        super(wvdVar);
        this.b = sy7Var;
        this.d = scanSettings;
        this.e = rs4Var;
        this.f = scanFilterArr;
        this.c = vuVar;
        this.m = null;
    }

    public static int h(int i) {
        if (i == 1) {
            return 5;
        }
        if (i == 2) {
            return 6;
        }
        if (i == 3) {
            return 7;
        }
        if (i == 4) {
            return 8;
        }
        if (i == 5) {
            return 9;
        }
        zwd.w("Encountered unknown scanning error code: %d -> check android.bluetooth.le.ScanCallback", new Object[0]);
        return Integer.MAX_VALUE;
    }

    @Override // defpackage.m4e
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public ScanCallback c(s7b<xwd> s7bVar) {
        this.m = s7bVar;
        return new a();
    }

    @Override // defpackage.m4e
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean d(wvd wvdVar, ScanCallback scanCallback) {
        if (this.e.isEmpty()) {
            zwd.d("No library side filtering —> debug logs of scanned devices disabled", new Object[0]);
        }
        wvdVar.startLeScan(this.c.toNativeFilters(this.f), this.c.toNativeSettings(this.d), scanCallback);
        return true;
    }

    @Override // defpackage.m4e
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void e(wvd wvdVar, ScanCallback scanCallback) {
        wvdVar.stopLeScan(scanCallback);
        s7b<xwd> s7bVar = this.m;
        if (s7bVar != null) {
            s7bVar.onComplete();
            this.m = null;
        }
    }

    public String toString() {
        String str;
        ScanFilter[] scanFilterArr = this.f;
        boolean z = scanFilterArr == null || scanFilterArr.length == 0;
        boolean zIsEmpty = this.e.isEmpty();
        StringBuilder sb = new StringBuilder();
        sb.append("ScanOperationApi21{");
        String str2 = "";
        if (z) {
            str = "";
        } else {
            str = "ANY_MUST_MATCH -> nativeFilters=" + Arrays.toString(this.f);
        }
        sb.append(str);
        sb.append((z || zIsEmpty) ? "" : " and then ");
        if (!zIsEmpty) {
            str2 = "ANY_MUST_MATCH -> " + this.e;
        }
        sb.append(str2);
        sb.append('}');
        return sb.toString();
    }
}
