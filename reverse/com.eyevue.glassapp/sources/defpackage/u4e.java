package defpackage;

import android.os.ParcelUuid;
import android.util.SparseArray;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface u4e {
    int getAdvertiseFlags();

    byte[] getBytes();

    @l1b
    String getDeviceName();

    SparseArray<byte[]> getManufacturerSpecificData();

    @l1b
    byte[] getManufacturerSpecificData(int i);

    Map<ParcelUuid, byte[]> getServiceData();

    @l1b
    byte[] getServiceData(ParcelUuid parcelUuid);

    List<ParcelUuid> getServiceSolicitationUuids();

    List<ParcelUuid> getServiceUuids();

    int getTxPowerLevel();
}
