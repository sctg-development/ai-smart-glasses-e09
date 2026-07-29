package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class bcd {
    public static float[] byteToFloat(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        FloatBuffer floatBufferAllocate = FloatBuffer.allocate(bArr.length / 2);
        for (int i = 0; i < floatBufferAllocate.capacity(); i++) {
            floatBufferAllocate.put(byteBufferWrap.getShort(i * 2));
        }
        return floatBufferAllocate.array();
    }

    public static long getMaxDecibels(byte[] bArr) {
        short[] shorts = yi1.toShorts(bArr);
        if (shorts == null) {
            return 0L;
        }
        float f = 2.0f;
        for (float f2 : shorts) {
            if (Math.abs(f) < Math.abs(f2)) {
                f = f2;
            }
        }
        return Math.round(Math.log10(f) * 20.0d);
    }
}
