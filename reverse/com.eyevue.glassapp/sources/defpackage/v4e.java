package defpackage;

import android.os.ParcelUuid;
import android.util.SparseArray;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class v4e implements u4e {
    public final int a;

    @l1b
    public final List<ParcelUuid> b;

    @l1b
    public final List<ParcelUuid> c;
    public final SparseArray<byte[]> d;
    public final Map<ParcelUuid, byte[]> e;
    public final int f;
    public final String g;
    public final byte[] h;

    public v4e(@l1b List<ParcelUuid> list, @l1b List<ParcelUuid> list2, SparseArray<byte[]> sparseArray, Map<ParcelUuid, byte[]> map, int i, int i2, String str, byte[] bArr) {
        this.b = list;
        this.c = list2;
        this.d = sparseArray;
        this.e = map;
        this.g = str;
        this.a = i;
        this.f = i2;
        this.h = bArr;
    }

    @Override // defpackage.u4e
    public int getAdvertiseFlags() {
        return this.a;
    }

    @Override // defpackage.u4e
    public byte[] getBytes() {
        return this.h;
    }

    @Override // defpackage.u4e
    @l1b
    public String getDeviceName() {
        return this.g;
    }

    @Override // defpackage.u4e
    public SparseArray<byte[]> getManufacturerSpecificData() {
        return this.d;
    }

    @Override // defpackage.u4e
    public Map<ParcelUuid, byte[]> getServiceData() {
        return this.e;
    }

    @Override // defpackage.u4e
    @l1b
    public List<ParcelUuid> getServiceSolicitationUuids() {
        return this.c;
    }

    @Override // defpackage.u4e
    @l1b
    public List<ParcelUuid> getServiceUuids() {
        return this.b;
    }

    @Override // defpackage.u4e
    public int getTxPowerLevel() {
        return this.f;
    }

    @Override // defpackage.u4e
    @l1b
    public byte[] getManufacturerSpecificData(int i) {
        return this.d.get(i);
    }

    @Override // defpackage.u4e
    @l1b
    public byte[] getServiceData(ParcelUuid parcelUuid) {
        if (parcelUuid == null) {
            return null;
        }
        return this.e.get(parcelUuid);
    }
}
