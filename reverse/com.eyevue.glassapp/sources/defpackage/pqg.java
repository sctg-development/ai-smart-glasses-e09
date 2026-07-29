package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public final class pqg {
    public static final Logger a = Logger.getLogger(pqg.class.getName());
    public static final byte[] b = bda.d.getBytes(uu1.a);

    private pqg() {
    }

    private static boolean endsWith(byte[] bArr, byte[] bArr2) {
        int length = bArr.length - bArr2.length;
        if (length < 0) {
            return false;
        }
        for (int i = length; i < bArr.length; i++) {
            if (bArr[i] != bArr2[i - length]) {
                return false;
            }
        }
        return true;
    }

    private static boolean isSpecCompliantAscii(byte[] bArr) {
        for (byte b2 : bArr) {
            if (b2 < 32 || b2 > 126) {
                return false;
            }
        }
        return true;
    }

    private static byte[][] serializeHeadersWithCommasInBin(byte[][] bArr, int i) {
        ArrayList arrayList = new ArrayList(bArr.length + 10);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(bArr[i2]);
        }
        while (i < bArr.length) {
            byte[] bArr2 = bArr[i];
            byte[] bArr3 = bArr[i + 1];
            if (endsWith(bArr2, b)) {
                int i3 = 0;
                for (int i4 = 0; i4 <= bArr3.length; i4++) {
                    if (i4 == bArr3.length || bArr3[i4] == 44) {
                        byte[] bArrDecode = dp0.base64().decode(new String(bArr3, i3, i4 - i3, uu1.a));
                        arrayList.add(bArr2);
                        arrayList.add(bArrDecode);
                        i3 = i4 + 1;
                    }
                }
            } else {
                arrayList.add(bArr2);
                arrayList.add(bArr3);
            }
            i += 2;
        }
        return (byte[][]) arrayList.toArray(new byte[0][]);
    }

    public static byte[][] toHttp2Headers(bda bdaVar) {
        byte[][] bArrSerialize = my7.serialize(bdaVar);
        if (bArrSerialize == null) {
            return new byte[0][];
        }
        int i = 0;
        for (int i2 = 0; i2 < bArrSerialize.length; i2 += 2) {
            byte[] bArr = bArrSerialize[i2];
            byte[] bArr2 = bArrSerialize[i2 + 1];
            if (endsWith(bArr, b)) {
                bArrSerialize[i] = bArr;
                bArrSerialize[i + 1] = my7.b.encode(bArr2).getBytes(uu1.a);
            } else {
                if (isSpecCompliantAscii(bArr2)) {
                    bArrSerialize[i] = bArr;
                    bArrSerialize[i + 1] = bArr2;
                } else {
                    String str = new String(bArr, uu1.a);
                    a.warning("Metadata key=" + str + ", value=" + Arrays.toString(bArr2) + " contains invalid ASCII characters");
                }
            }
            i += 2;
        }
        return i == bArrSerialize.length ? bArrSerialize : (byte[][]) Arrays.copyOfRange(bArrSerialize, 0, i);
    }

    @aw1
    public static byte[][] toRawSerializedHeaders(byte[][] bArr) {
        for (int i = 0; i < bArr.length; i += 2) {
            byte[] bArr2 = bArr[i];
            int i2 = i + 1;
            byte[] bArr3 = bArr[i2];
            if (endsWith(bArr2, b)) {
                for (byte b2 : bArr3) {
                    if (b2 == 44) {
                        return serializeHeadersWithCommasInBin(bArr, i);
                    }
                }
                bArr[i2] = dp0.base64().decode(new String(bArr3, uu1.a));
            }
        }
        return bArr;
    }
}
