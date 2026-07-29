package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes5.dex */
public class n4e extends m4e<xwd, BluetoothAdapter.LeScanCallback> {

    @kya
    public final sy7 b;

    @kya
    public final rs4 c;

    public class a implements BluetoothAdapter.LeScanCallback {
        public final /* synthetic */ s7b a;

        public a(s7b s7bVar) {
            this.a = s7bVar;
        }

        @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
        public void onLeScan(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
            if (!n4e.this.c.isEmpty() && zwd.isAtLeast(3) && zwd.getShouldLogScannedPeripherals()) {
                zwd.d("%s, name=%s, rssi=%d, data=%s", h69.commonMacMessage(bluetoothDevice.getAddress()), bluetoothDevice.getName(), Integer.valueOf(i), h69.bytesToHex(bArr));
            }
            xwd xwdVarCreate = n4e.this.b.create(bluetoothDevice, i, bArr);
            if (n4e.this.c.matches(xwdVarCreate)) {
                this.a.onNext(xwdVarCreate);
            }
        }
    }

    public n4e(@kya wvd wvdVar, @kya sy7 sy7Var, @kya rs4 rs4Var) {
        super(wvdVar);
        this.b = sy7Var;
        this.c = rs4Var;
    }

    @Override // defpackage.m4e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public BluetoothAdapter.LeScanCallback c(s7b<xwd> s7bVar) {
        return new a(s7bVar);
    }

    @Override // defpackage.m4e
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean d(wvd wvdVar, BluetoothAdapter.LeScanCallback leScanCallback) {
        if (this.c.isEmpty()) {
            zwd.d("No library side filtering —> debug logs of scanned devices disabled", new Object[0]);
        }
        return wvdVar.startLegacyLeScan(leScanCallback);
    }

    @Override // defpackage.m4e
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void e(wvd wvdVar, BluetoothAdapter.LeScanCallback leScanCallback) {
        wvdVar.stopLegacyLeScan(leScanCallback);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("ScanOperationApi18{");
        if (this.c.isEmpty()) {
            str = "";
        } else {
            str = "ANY_MUST_MATCH -> " + this.c;
        }
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
