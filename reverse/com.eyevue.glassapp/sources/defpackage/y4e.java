package defpackage;

import android.os.ParcelUuid;
import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class y4e {
    public static final int a = 1;
    public static final int b = 2;
    public static final int c = 3;
    public static final int d = 4;
    public static final int e = 5;
    public static final int f = 6;
    public static final int g = 7;
    public static final int h = 8;
    public static final int i = 9;
    public static final int j = 10;
    public static final int k = 22;
    public static final int l = 32;
    public static final int m = 33;
    public static final int n = 20;
    public static final int o = 31;
    public static final int p = 21;
    public static final int q = 255;
    public static final UUID r = UUID.fromString("00000000-0000-1000-8000-00805F9B34FB");
    public static final int s = 2;
    public static final int t = 4;
    public static final int u = 16;

    @jp7
    public y4e() {
    }

    private byte[] extractBytes(byte[] bArr, int i2, int i3) {
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        return bArr2;
    }

    private int parseServiceSolicitationUuid(byte[] bArr, int i2, int i3, int i4, List<ParcelUuid> list) {
        while (i3 > 0) {
            list.add(parseUuidFrom(extractBytes(bArr, i2, i4)));
            i3 -= i4;
            i2 += i4;
        }
        return i2;
    }

    private int parseServiceUuid(byte[] bArr, int i2, int i3, int i4, List<ParcelUuid> list) {
        while (i3 > 0) {
            list.add(parseUuidFrom(extractBytes(bArr, i2, i4)));
            i3 -= i4;
            i2 += i4;
        }
        return i2;
    }

    private static ParcelUuid parseUuidFrom(byte[] bArr) {
        long j2;
        if (bArr == null) {
            throw new IllegalArgumentException("uuidBytes cannot be null");
        }
        int length = bArr.length;
        if (length != 2 && length != 4 && length != 16) {
            throw new IllegalArgumentException("uuidBytes length invalid - " + length);
        }
        if (length == 16) {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            return new ParcelUuid(new UUID(byteBufferOrder.getLong(8), byteBufferOrder.getLong(0)));
        }
        if (length == 2) {
            j2 = ((long) (bArr[0] & 255)) + ((long) ((bArr[1] & 255) << 8));
        } else {
            j2 = ((long) ((bArr[3] & 255) << 24)) + ((long) (bArr[0] & 255)) + ((long) ((bArr[1] & 255) << 8)) + ((long) ((bArr[2] & 255) << 16));
        }
        UUID uuid = r;
        return new ParcelUuid(new UUID(uuid.getMostSignificantBits() + (j2 << 32), uuid.getLeastSignificantBits()));
    }

    public List<UUID> extractUUIDs(byte[] bArr) {
        List<ParcelUuid> serviceUuids = parseFromBytes(bArr).getServiceUuids();
        if (serviceUuids == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ParcelUuid> it = serviceUuids.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getUuid());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fe  */
    @fpd({fpd.a.LIBRARY_GROUP})
    public u4e parseFromBytes(byte[] bArr) {
        ArrayList arrayList;
        int i2;
        int i3;
        if (bArr == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SparseArray sparseArray = new SparseArray();
        HashMap map = new HashMap();
        int i4 = 0;
        String str = null;
        int i5 = -1;
        byte b2 = -2147483648;
        while (i4 < bArr.length) {
            try {
                int i6 = i4 + 1;
                int i7 = bArr[i4] & 255;
                if (i7 == 0) {
                    if (arrayList2.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = arrayList2;
                    }
                    return new v4e(arrayList, arrayList3, sparseArray, map, i5, b2, str, bArr);
                }
                int i8 = i7 - 1;
                int i9 = i4 + 2;
                int i10 = bArr[i6] & 255;
                if (i10 != 255) {
                    switch (i10) {
                        case 1:
                            i2 = i9;
                            i5 = bArr[i2] & 255;
                            break;
                        case 2:
                        case 3:
                            i2 = i9;
                            parseServiceUuid(bArr, i2, i8, 2, arrayList2);
                            break;
                        case 4:
                        case 5:
                            i2 = i9;
                            parseServiceUuid(bArr, i2, i8, 4, arrayList2);
                            break;
                        case 6:
                        case 7:
                            i2 = i9;
                            parseServiceUuid(bArr, i2, i8, 16, arrayList2);
                            break;
                        case 8:
                        case 9:
                            i2 = i9;
                            str = new String(extractBytes(bArr, i2, i8));
                            break;
                        case 10:
                            i2 = i9;
                            b2 = bArr[i2];
                            break;
                        default:
                            switch (i10) {
                                case 20:
                                    i2 = i9;
                                    parseServiceSolicitationUuid(bArr, i2, i8, 2, arrayList3);
                                    continue;
                                case 21:
                                    i2 = i9;
                                    parseServiceSolicitationUuid(bArr, i2, i8, 16, arrayList3);
                                    continue;
                                case 22:
                                    break;
                                default:
                                    switch (i10) {
                                        case 31:
                                            i2 = i9;
                                            parseServiceSolicitationUuid(bArr, i9, i8, 4, arrayList3);
                                            break;
                                        case 32:
                                        case 33:
                                            break;
                                        default:
                                            i2 = i9;
                                            continue;
                                    }
                                    break;
                            }
                            i2 = i9;
                            if (i10 == 32) {
                                i3 = 4;
                            } else {
                                i3 = i10 == 33 ? 16 : 2;
                            }
                            map.put(parseUuidFrom(extractBytes(bArr, i2, i3)), extractBytes(bArr, i2 + i3, i8 - i3));
                            break;
                    }
                } else {
                    i2 = i9;
                    sparseArray.put(((bArr[i4 + 3] & 255) << 8) + (255 & bArr[i2]), extractBytes(bArr, i4 + 4, i7 - 3));
                }
                i4 = i2 + i8;
            } catch (Exception e2) {
                zwd.e(e2, "Unable to parse scan record: %s", h69.bytesToHex(bArr));
                return new v4e(null, null, null, null, -1, Integer.MIN_VALUE, null, bArr);
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList = null;
        } else {
            arrayList = arrayList2;
        }
        return new v4e(arrayList, arrayList3, sparseArray, map, i5, b2, str, bArr);
    }
}
