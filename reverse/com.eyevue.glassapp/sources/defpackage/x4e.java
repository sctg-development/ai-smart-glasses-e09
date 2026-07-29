package defpackage;

import android.bluetooth.le.ScanRecord;
import android.os.Build;
import android.os.ParcelUuid;
import android.util.SparseArray;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@smd(21)
@fpd({fpd.a.LIBRARY_GROUP})
public class x4e implements u4e {
    public final ScanRecord a;
    public final y4e b;

    public x4e(ScanRecord scanRecord, y4e y4eVar) {
        this.a = scanRecord;
        this.b = y4eVar;
    }

    @Override // defpackage.u4e
    public int getAdvertiseFlags() {
        return this.a.getAdvertiseFlags();
    }

    @Override // defpackage.u4e
    public byte[] getBytes() {
        return this.a.getBytes();
    }

    @Override // defpackage.u4e
    @l1b
    public String getDeviceName() {
        return this.a.getDeviceName();
    }

    @Override // defpackage.u4e
    public SparseArray<byte[]> getManufacturerSpecificData() {
        return this.a.getManufacturerSpecificData();
    }

    @Override // defpackage.u4e
    public Map<ParcelUuid, byte[]> getServiceData() {
        return this.a.getServiceData();
    }

    @Override // defpackage.u4e
    public List<ParcelUuid> getServiceSolicitationUuids() {
        return Build.VERSION.SDK_INT >= 29 ? this.a.getServiceSolicitationUuids() : this.b.parseFromBytes(this.a.getBytes()).getServiceSolicitationUuids();
    }

    @Override // defpackage.u4e
    public List<ParcelUuid> getServiceUuids() {
        return this.a.getServiceUuids();
    }

    @Override // defpackage.u4e
    public int getTxPowerLevel() {
        return this.a.getTxPowerLevel();
    }

    @Override // defpackage.u4e
    @l1b
    public byte[] getManufacturerSpecificData(int i) {
        return this.a.getManufacturerSpecificData(i);
    }

    @Override // defpackage.u4e
    @l1b
    public byte[] getServiceData(ParcelUuid parcelUuid) {
        return this.a.getServiceData(parcelUuid);
    }
}
