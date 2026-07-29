package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
public class hf0 {
    private static short[] bytesToShorts(byte[] bArr) {
        short[] sArr = new short[bArr.length / 2];
        ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(sArr);
        return sArr;
    }

    public static byte[] linearResample(byte[] bArr, int i, int i2) {
        short[] sArrBytesToShorts = bytesToShorts(bArr);
        float f = i / i2;
        int length = (int) (sArrBytesToShorts.length / f);
        short[] sArr = new short[length];
        for (int i3 = 0; i3 < length; i3++) {
            float f2 = i3 * f;
            int i4 = (int) f2;
            float f3 = f2 - i4;
            sArr[i3] = (short) ((sArrBytesToShorts[i4] * (1.0f - f3)) + (sArrBytesToShorts[Math.min(i4 + 1, sArrBytesToShorts.length - 1)] * f3));
        }
        return shortsToBytes(sArr);
    }

    private static byte[] shortsToBytes(short[] sArr) {
        byte[] bArr = new byte[sArr.length * 2];
        ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().put(sArr);
        return bArr;
    }
}
