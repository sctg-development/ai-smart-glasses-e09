package com.polidea.rxandroidble3.scan;

import android.bluetooth.BluetoothAdapter;
import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import defpackage.b5e;
import defpackage.h69;
import defpackage.l1b;
import defpackage.l4e;
import defpackage.u4e;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class ScanFilter implements Parcelable, l4e {

    @l1b
    public final byte[] C;

    @l1b
    public final byte[] F;
    public final int H;

    @l1b
    public final byte[] L;

    @l1b
    public final byte[] M;

    @l1b
    public final String a;

    @l1b
    public final String b;

    @l1b
    public final ParcelUuid c;

    @l1b
    public final ParcelUuid d;

    @l1b
    public final ParcelUuid e;

    @l1b
    public final ParcelUuid f;

    @l1b
    public final ParcelUuid m;
    public static final ScanFilter N = new b().build();
    public static final Parcelable.Creator<ScanFilter> CREATOR = new a();

    public class a implements Parcelable.Creator<ScanFilter> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ScanFilter createFromParcel(Parcel parcel) {
            b bVar = new b();
            if (parcel.readInt() == 1) {
                bVar.setDeviceName(parcel.readString());
            }
            if (parcel.readInt() == 1) {
                bVar.setDeviceAddress(parcel.readString());
            }
            if (parcel.readInt() == 1) {
                ParcelUuid parcelUuid = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                bVar.setServiceUuid(parcelUuid);
                if (parcel.readInt() == 1) {
                    bVar.setServiceUuid(parcelUuid, (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader()));
                }
            }
            if (parcel.readInt() == 1) {
                ParcelUuid parcelUuid2 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                bVar.setServiceSolicitationUuid(parcelUuid2);
                if (parcel.readInt() == 1) {
                    bVar.setServiceSolicitationUuid(parcelUuid2, (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader()));
                }
            }
            if (parcel.readInt() == 1) {
                ParcelUuid parcelUuid3 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                if (parcel.readInt() == 1) {
                    byte[] bArr = new byte[parcel.readInt()];
                    parcel.readByteArray(bArr);
                    if (parcel.readInt() == 0) {
                        bVar.setServiceData(parcelUuid3, bArr);
                    } else {
                        byte[] bArr2 = new byte[parcel.readInt()];
                        parcel.readByteArray(bArr2);
                        bVar.setServiceData(parcelUuid3, bArr, bArr2);
                    }
                }
            }
            int i = parcel.readInt();
            if (parcel.readInt() == 1) {
                byte[] bArr3 = new byte[parcel.readInt()];
                parcel.readByteArray(bArr3);
                if (parcel.readInt() == 0) {
                    bVar.setManufacturerData(i, bArr3);
                } else {
                    byte[] bArr4 = new byte[parcel.readInt()];
                    parcel.readByteArray(bArr4);
                    bVar.setManufacturerData(i, bArr3, bArr4);
                }
            }
            return bVar.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ScanFilter[] newArray(int i) {
            return new ScanFilter[i];
        }
    }

    public ScanFilter(@l1b String str, @l1b String str2, @l1b ParcelUuid parcelUuid, @l1b ParcelUuid parcelUuid2, @l1b ParcelUuid parcelUuid3, @l1b ParcelUuid parcelUuid4, @l1b ParcelUuid parcelUuid5, @l1b byte[] bArr, @l1b byte[] bArr2, int i, @l1b byte[] bArr3, @l1b byte[] bArr4) {
        this.a = str;
        this.c = parcelUuid;
        this.d = parcelUuid2;
        this.e = parcelUuid3;
        this.f = parcelUuid4;
        this.b = str2;
        this.m = parcelUuid5;
        this.C = bArr;
        this.F = bArr2;
        this.H = i;
        this.L = bArr3;
        this.M = bArr4;
    }

    private static boolean deepEquals(byte[] bArr, byte[] bArr2) {
        return bArr == bArr2 || !(bArr == null || bArr2 == null || !Arrays.equals(bArr, bArr2));
    }

    public static ScanFilter empty() {
        return new b().build();
    }

    private static boolean matchesPartialData(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr3 == null || bArr3.length < bArr.length) {
            return false;
        }
        if (bArr2 == null) {
            for (int i = 0; i < bArr.length; i++) {
                if (bArr3[i] != bArr[i]) {
                    return false;
                }
            }
            return true;
        }
        for (int i2 = 0; i2 < bArr.length; i2++) {
            byte b2 = bArr2[i2];
            if ((bArr3[i2] & b2) != (b2 & bArr[i2])) {
                return false;
            }
        }
        return true;
    }

    private static boolean matchesServiceSolicitationUuids(ParcelUuid parcelUuid, ParcelUuid parcelUuid2, List<ParcelUuid> list) {
        if (parcelUuid == null) {
            return true;
        }
        if (list == null) {
            return false;
        }
        Iterator<ParcelUuid> it = list.iterator();
        while (it.hasNext()) {
            if (matchesServiceUuid(parcelUuid.getUuid(), parcelUuid2 == null ? null : parcelUuid2.getUuid(), it.next().getUuid())) {
                return true;
            }
        }
        return false;
    }

    private static boolean matchesServiceUuid(UUID uuid, UUID uuid2, UUID uuid3) {
        if (uuid2 == null) {
            return uuid.equals(uuid3);
        }
        if ((uuid.getLeastSignificantBits() & uuid2.getLeastSignificantBits()) != (uuid3.getLeastSignificantBits() & uuid2.getLeastSignificantBits())) {
            return false;
        }
        return (uuid.getMostSignificantBits() & uuid2.getMostSignificantBits()) == (uuid2.getMostSignificantBits() & uuid3.getMostSignificantBits());
    }

    private static boolean matchesServiceUuids(ParcelUuid parcelUuid, ParcelUuid parcelUuid2, List<ParcelUuid> list) {
        if (parcelUuid == null) {
            return true;
        }
        if (list == null) {
            return false;
        }
        Iterator<ParcelUuid> it = list.iterator();
        while (it.hasNext()) {
            if (matchesServiceUuid(parcelUuid.getUuid(), parcelUuid2 == null ? null : parcelUuid2.getUuid(), it.next().getUuid())) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ScanFilter scanFilter = (ScanFilter) obj;
        return equals(this.a, scanFilter.a) && equals(this.b, scanFilter.b) && this.H == scanFilter.H && deepEquals(this.L, scanFilter.L) && deepEquals(this.M, scanFilter.M) && equals(this.m, scanFilter.m) && deepEquals(this.C, scanFilter.C) && deepEquals(this.F, scanFilter.F) && equals(this.c, scanFilter.c) && equals(this.d, scanFilter.d) && equals(this.e, scanFilter.e) && equals(this.f, scanFilter.f);
    }

    @l1b
    public String getDeviceAddress() {
        return this.b;
    }

    @l1b
    public String getDeviceName() {
        return this.a;
    }

    @l1b
    public byte[] getManufacturerData() {
        return this.L;
    }

    @l1b
    public byte[] getManufacturerDataMask() {
        return this.M;
    }

    public int getManufacturerId() {
        return this.H;
    }

    @l1b
    public byte[] getServiceData() {
        return this.C;
    }

    @l1b
    public byte[] getServiceDataMask() {
        return this.F;
    }

    @l1b
    public ParcelUuid getServiceDataUuid() {
        return this.m;
    }

    @l1b
    public ParcelUuid getServiceSolicitationUuid() {
        return this.e;
    }

    @l1b
    public ParcelUuid getServiceSolicitationUuidMask() {
        return this.f;
    }

    @l1b
    public ParcelUuid getServiceUuid() {
        return this.c;
    }

    @l1b
    public ParcelUuid getServiceUuidMask() {
        return this.d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.H), Integer.valueOf(Arrays.hashCode(this.L)), Integer.valueOf(Arrays.hashCode(this.M)), this.m, Integer.valueOf(Arrays.hashCode(this.C)), Integer.valueOf(Arrays.hashCode(this.F)), this.c, this.d, this.e, this.f});
    }

    @Override // defpackage.l4e
    public boolean isAllFieldsEmpty() {
        return equals(N);
    }

    @Override // defpackage.l4e
    public boolean matches(b5e b5eVar) {
        if (b5eVar == null) {
            return false;
        }
        String address = b5eVar.getAddress();
        String str = this.b;
        if (str != null && !str.equals(address)) {
            return false;
        }
        u4e scanRecord = b5eVar.getScanRecord();
        String str2 = this.a;
        if (str2 != null && !str2.equals(b5eVar.getDeviceName()) && (scanRecord == null || !this.a.equals(scanRecord.getDeviceName()))) {
            return false;
        }
        if (scanRecord == null) {
            return this.c == null && this.L == null && this.C == null;
        }
        ParcelUuid parcelUuid = this.c;
        if (parcelUuid != null && !matchesServiceUuids(parcelUuid, this.d, scanRecord.getServiceUuids())) {
            return false;
        }
        ParcelUuid parcelUuid2 = this.e;
        if (parcelUuid2 != null && !matchesServiceSolicitationUuids(parcelUuid2, this.f, scanRecord.getServiceSolicitationUuids())) {
            return false;
        }
        ParcelUuid parcelUuid3 = this.m;
        if (parcelUuid3 != null && !matchesPartialData(this.C, this.F, scanRecord.getServiceData(parcelUuid3))) {
            return false;
        }
        int i = this.H;
        return i < 0 || matchesPartialData(this.L, this.M, scanRecord.getManufacturerSpecificData(i));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("BluetoothLeScanFilter [mDeviceName=");
        sb.append(this.a);
        sb.append(", ");
        sb.append(h69.commonMacMessage(this.b));
        sb.append(", mUuid=");
        ParcelUuid parcelUuid = this.c;
        sb.append(parcelUuid == null ? null : h69.getUuidToLog(parcelUuid.getUuid()));
        sb.append(", mUuidMask=");
        ParcelUuid parcelUuid2 = this.d;
        sb.append(parcelUuid2 == null ? null : h69.getUuidToLog(parcelUuid2.getUuid()));
        sb.append(", mSolicitedUuid=");
        ParcelUuid parcelUuid3 = this.e;
        sb.append(parcelUuid3 == null ? null : h69.getUuidToLog(parcelUuid3.getUuid()));
        sb.append(", mSolicitedUuidMask=");
        ParcelUuid parcelUuid4 = this.f;
        sb.append(parcelUuid4 == null ? null : h69.getUuidToLog(parcelUuid4.getUuid()));
        sb.append(", mServiceDataUuid=");
        ParcelUuid parcelUuid5 = this.m;
        sb.append(parcelUuid5 != null ? h69.getUuidToLog(parcelUuid5.getUuid()) : null);
        sb.append(", mServiceData=");
        sb.append(Arrays.toString(this.C));
        sb.append(", mServiceDataMask=");
        sb.append(Arrays.toString(this.F));
        sb.append(", mManufacturerId=");
        sb.append(this.H);
        sb.append(", mManufacturerData=");
        sb.append(Arrays.toString(this.L));
        sb.append(", mManufacturerDataMask=");
        sb.append(Arrays.toString(this.M));
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a == null ? 0 : 1);
        String str = this.a;
        if (str != null) {
            parcel.writeString(str);
        }
        parcel.writeInt(this.b == null ? 0 : 1);
        String str2 = this.b;
        if (str2 != null) {
            parcel.writeString(str2);
        }
        parcel.writeInt(this.c == null ? 0 : 1);
        ParcelUuid parcelUuid = this.c;
        if (parcelUuid != null) {
            parcel.writeParcelable(parcelUuid, i);
            parcel.writeInt(this.d == null ? 0 : 1);
            ParcelUuid parcelUuid2 = this.d;
            if (parcelUuid2 != null) {
                parcel.writeParcelable(parcelUuid2, i);
            }
        }
        parcel.writeInt(this.e == null ? 0 : 1);
        ParcelUuid parcelUuid3 = this.e;
        if (parcelUuid3 != null) {
            parcel.writeParcelable(parcelUuid3, i);
            parcel.writeInt(this.f == null ? 0 : 1);
            ParcelUuid parcelUuid4 = this.f;
            if (parcelUuid4 != null) {
                parcel.writeParcelable(parcelUuid4, i);
            }
        }
        parcel.writeInt(this.m == null ? 0 : 1);
        ParcelUuid parcelUuid5 = this.m;
        if (parcelUuid5 != null) {
            parcel.writeParcelable(parcelUuid5, i);
            parcel.writeInt(this.C == null ? 0 : 1);
            byte[] bArr = this.C;
            if (bArr != null) {
                parcel.writeInt(bArr.length);
                parcel.writeByteArray(this.C);
                parcel.writeInt(this.F == null ? 0 : 1);
                byte[] bArr2 = this.F;
                if (bArr2 != null) {
                    parcel.writeInt(bArr2.length);
                    parcel.writeByteArray(this.F);
                }
            }
        }
        parcel.writeInt(this.H);
        parcel.writeInt(this.L == null ? 0 : 1);
        byte[] bArr3 = this.L;
        if (bArr3 != null) {
            parcel.writeInt(bArr3.length);
            parcel.writeByteArray(this.L);
            parcel.writeInt(this.M == null ? 0 : 1);
            byte[] bArr4 = this.M;
            if (bArr4 != null) {
                parcel.writeInt(bArr4.length);
                parcel.writeByteArray(this.M);
            }
        }
    }

    public static final class b {
        public String a;
        public String b;
        public ParcelUuid c;
        public ParcelUuid d;
        public ParcelUuid e;
        public ParcelUuid f;
        public ParcelUuid g;
        public byte[] h;
        public byte[] i;
        public int j = -1;
        public byte[] k;
        public byte[] l;

        public ScanFilter build() {
            return new ScanFilter(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l);
        }

        public b setDeviceAddress(String str) {
            if (str == null || BluetoothAdapter.checkBluetoothAddress(str)) {
                this.b = str;
                return this;
            }
            throw new IllegalArgumentException("invalid device address " + str);
        }

        public b setDeviceName(String str) {
            this.a = str;
            return this;
        }

        public b setManufacturerData(int i, byte[] bArr) {
            if (bArr != null && i < 0) {
                throw new IllegalArgumentException("invalid manufacture id");
            }
            this.j = i;
            this.k = bArr;
            this.l = null;
            return this;
        }

        public b setServiceData(ParcelUuid parcelUuid, byte[] bArr) {
            if (parcelUuid == null) {
                throw new IllegalArgumentException("serviceDataUuid is null");
            }
            this.g = parcelUuid;
            this.h = bArr;
            this.i = null;
            return this;
        }

        public b setServiceSolicitationUuid(ParcelUuid parcelUuid) {
            this.e = parcelUuid;
            this.f = null;
            return this;
        }

        public b setServiceUuid(ParcelUuid parcelUuid) {
            this.c = parcelUuid;
            this.d = null;
            return this;
        }

        public b setServiceSolicitationUuid(@l1b ParcelUuid parcelUuid, @l1b ParcelUuid parcelUuid2) {
            if (parcelUuid2 != null && parcelUuid == null) {
                throw new IllegalArgumentException("SolicitationUuid is null while SolicitationUuidMask is not null!");
            }
            this.e = parcelUuid;
            this.f = parcelUuid2;
            return this;
        }

        public b setServiceUuid(ParcelUuid parcelUuid, ParcelUuid parcelUuid2) {
            if (this.d != null && this.c == null) {
                throw new IllegalArgumentException("uuid is null while uuidMask is not null!");
            }
            this.c = parcelUuid;
            this.d = parcelUuid2;
            return this;
        }

        public b setManufacturerData(int i, byte[] bArr, byte[] bArr2) {
            if (bArr != null && i < 0) {
                throw new IllegalArgumentException("invalid manufacture id");
            }
            byte[] bArr3 = this.l;
            if (bArr3 != null) {
                byte[] bArr4 = this.k;
                if (bArr4 != null) {
                    if (bArr4.length != bArr3.length) {
                        throw new IllegalArgumentException("size mismatch for manufacturerData and manufacturerDataMask");
                    }
                } else {
                    throw new IllegalArgumentException("manufacturerData is null while manufacturerDataMask is not null");
                }
            }
            this.j = i;
            this.k = bArr;
            this.l = bArr2;
            return this;
        }

        public b setServiceData(ParcelUuid parcelUuid, byte[] bArr, byte[] bArr2) {
            if (parcelUuid != null) {
                byte[] bArr3 = this.i;
                if (bArr3 != null) {
                    byte[] bArr4 = this.h;
                    if (bArr4 != null) {
                        if (bArr4.length != bArr3.length) {
                            throw new IllegalArgumentException("size mismatch for service data and service data mask");
                        }
                    } else {
                        throw new IllegalArgumentException("serviceData is null while serviceDataMask is not null");
                    }
                }
                this.g = parcelUuid;
                this.h = bArr;
                this.i = bArr2;
                return this;
            }
            throw new IllegalArgumentException("serviceDataUuid is null");
        }
    }

    private static boolean equals(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }
}
