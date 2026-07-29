package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class bbh {
    public static final int d = 0;
    public static final int e = 1;
    public static final long[] f = {128, 64, 32, 16, 8, 4, 2, 1};
    public final byte[] a = new byte[8];
    public int b;
    public int c;

    public static long assembleVarint(byte[] bArr, int i, boolean z) {
        long j = ((long) bArr[0]) & 255;
        if (z) {
            j &= ~f[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (((long) bArr[i2]) & 255);
        }
        return j;
    }

    public static int parseUnsignedVarintLength(int i) {
        int i2 = 0;
        while (true) {
            long[] jArr = f;
            if (i2 >= jArr.length) {
                return -1;
            }
            if ((jArr[i2] & ((long) i)) != 0) {
                return i2 + 1;
            }
            i2++;
        }
    }

    public int getLastLength() {
        return this.c;
    }

    public long readUnsignedVarint(q85 q85Var, boolean z, boolean z2, int i) throws IOException {
        if (this.b == 0) {
            if (!q85Var.readFully(this.a, 0, 1, z)) {
                return -1L;
            }
            int unsignedVarintLength = parseUnsignedVarintLength(this.a[0] & 255);
            this.c = unsignedVarintLength;
            if (unsignedVarintLength == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.b = 1;
        }
        int i2 = this.c;
        if (i2 > i) {
            this.b = 0;
            return -2L;
        }
        if (i2 != 1) {
            q85Var.readFully(this.a, 1, i2 - 1);
        }
        this.b = 0;
        return assembleVarint(this.a, this.c, z2);
    }

    public void reset() {
        this.b = 0;
        this.c = 0;
    }
}
