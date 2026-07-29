package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class br8 extends m4e<ywd, BluetoothAdapter.LeScanCallback> {

    @l1b
    public final Set<UUID> b;
    public final y4e c;

    public class a implements BluetoothAdapter.LeScanCallback {
        public final /* synthetic */ s7b a;

        public a(s7b s7bVar) {
            this.a = s7bVar;
        }

        @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
        public void onLeScan(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
            if (br8.this.b != null && zwd.isAtLeast(3)) {
                zwd.d("%s, name=%s, rssi=%d, data=%s", h69.commonMacMessage(bluetoothDevice.getAddress()), bluetoothDevice.getName(), Integer.valueOf(i), h69.bytesToHex(bArr));
            }
            br8 br8Var = br8.this;
            if (br8Var.b == null || br8Var.c.extractUUIDs(bArr).containsAll(br8.this.b)) {
                this.a.onNext(new ywd(bluetoothDevice, i, bArr));
            }
        }
    }

    public br8(UUID[] uuidArr, wvd wvdVar, y4e y4eVar) {
        super(wvdVar);
        this.c = y4eVar;
        if (uuidArr == null || uuidArr.length <= 0) {
            this.b = null;
            return;
        }
        HashSet hashSet = new HashSet(uuidArr.length);
        this.b = hashSet;
        Collections.addAll(hashSet, uuidArr);
    }

    @Override // defpackage.m4e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public BluetoothAdapter.LeScanCallback c(s7b<ywd> s7bVar) {
        return new a(s7bVar);
    }

    @Override // defpackage.m4e
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean d(wvd wvdVar, BluetoothAdapter.LeScanCallback leScanCallback) {
        if (this.b == null) {
            zwd.d("No library side filtering —> debug logs of scanned devices disabled", new Object[0]);
        }
        return wvdVar.startLegacyLeScan(leScanCallback);
    }

    @Override // defpackage.m4e
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void e(wvd wvdVar, BluetoothAdapter.LeScanCallback leScanCallback) {
        wvdVar.stopLegacyLeScan(leScanCallback);
    }

    @kya
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("LegacyScanOperation{");
        if (this.b == null) {
            str = "";
        } else {
            str = "ALL_MUST_MATCH -> uuids=" + h69.getUuidSetToLog(this.b);
        }
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
