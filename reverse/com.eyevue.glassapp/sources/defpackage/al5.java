package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@rp4
public final class al5 extends v3 {
    public static final d57 a = new al5();
    public static final long b = -6505348102511208375L;
    public static final long c = -8261664234251669945L;
    public static final long d = -4288712594273399085L;
    public static final long e = -4132994306676758123L;

    @nkh
    public static long a(byte[] bytes, int offset, int length) {
        long jHashLength33To64;
        if (length <= 32) {
            jHashLength33To64 = c(bytes, offset, length, -1397348546323613475L);
        } else {
            jHashLength33To64 = length <= 64 ? hashLength33To64(bytes, offset, length) : fullFingerprint(bytes, offset, length);
        }
        long jB = b;
        long jB2 = length >= 8 ? fy8.b(bytes, offset) : -6505348102511208375L;
        if (length >= 9) {
            jB = fy8.b(bytes, (offset + length) - 8);
        }
        long jB3 = b(jHashLength33To64 + jB, jB2);
        return (jB3 == 0 || jB3 == 1) ? jB3 - 2 : jB3;
    }

    @nkh
    public static long b(long high, long low) {
        long j = (low ^ high) * e;
        long j2 = (high ^ (j ^ (j >>> 47))) * e;
        return (j2 ^ (j2 >>> 47)) * e;
    }

    @nkh
    public static long c(byte[] bytes, int offset, int length, long seed) {
        int i = length & (-8);
        int i2 = length & 7;
        long jC = seed ^ (((long) length) * e);
        for (int i3 = 0; i3 < i; i3 += 8) {
            jC = (jC ^ (shiftMix(fy8.b(bytes, offset + i3) * e) * e)) * e;
        }
        if (i2 != 0) {
            jC = (fy8.c(bytes, offset + i, i2) ^ jC) * e;
        }
        return shiftMix(shiftMix(jC) * e);
    }

    private static long fullFingerprint(byte[] bytes, int offset, int length) {
        long jB = fy8.b(bytes, offset);
        int i = offset + length;
        long jB2 = fy8.b(bytes, i - 16) ^ c;
        long jB3 = fy8.b(bytes, i - 56) ^ b;
        long[] jArr = new long[2];
        long[] jArr2 = new long[2];
        long j = length;
        weakHashLength32WithSeeds(bytes, i - 64, j, jB2, jArr);
        weakHashLength32WithSeeds(bytes, i - 32, j * c, b, jArr2);
        long jShiftMix = jB3 + (shiftMix(jArr[1]) * c);
        long jRotateRight = Long.rotateRight(jShiftMix + jB, 39) * c;
        long jRotateRight2 = Long.rotateRight(jB2, 33) * c;
        int i2 = offset;
        int i3 = (length - 1) & (-64);
        while (true) {
            long jRotateRight3 = Long.rotateRight(jRotateRight + jRotateRight2 + jArr[0] + fy8.b(bytes, i2 + 16), 37) * c;
            long jRotateRight4 = Long.rotateRight(jRotateRight2 + jArr[1] + fy8.b(bytes, i2 + 48), 42) * c;
            long j2 = jRotateRight3 ^ jArr2[1];
            long j3 = jRotateRight4 ^ jArr[0];
            long jRotateRight5 = Long.rotateRight(jShiftMix ^ jArr2[0], 33);
            weakHashLength32WithSeeds(bytes, i2, jArr[1] * c, j2 + jArr2[0], jArr);
            weakHashLength32WithSeeds(bytes, i2 + 32, jArr2[1] + jRotateRight5, j3, jArr2);
            i2 += 64;
            i3 -= 64;
            if (i3 == 0) {
                return b(b(jArr[0], jArr2[0]) + (shiftMix(j3) * c) + j2, b(jArr[1], jArr2[1]) + jRotateRight5);
            }
            jRotateRight = jRotateRight5;
            jShiftMix = j2;
            jRotateRight2 = j3;
        }
    }

    private static long hashLength33To64(byte[] bytes, int offset, int length) {
        long jB = fy8.b(bytes, offset + 24);
        int i = offset + length;
        int i2 = i - 16;
        long jB2 = fy8.b(bytes, offset) + ((((long) length) + fy8.b(bytes, i2)) * b);
        long jRotateRight = Long.rotateRight(jB2 + jB, 52);
        long jRotateRight2 = Long.rotateRight(jB2, 37);
        long jB3 = jB2 + fy8.b(bytes, offset + 8);
        long jRotateRight3 = jRotateRight2 + Long.rotateRight(jB3, 7);
        int i3 = offset + 16;
        long jB4 = jB3 + fy8.b(bytes, i3);
        long j = jB + jB4;
        long jRotateRight4 = jRotateRight + Long.rotateRight(jB4, 31) + jRotateRight3;
        long jB5 = fy8.b(bytes, i3) + fy8.b(bytes, i - 32);
        long jB6 = fy8.b(bytes, i - 8);
        long jRotateRight5 = Long.rotateRight(jB5 + jB6, 52);
        long jRotateRight6 = Long.rotateRight(jB5, 37);
        long jB7 = jB5 + fy8.b(bytes, i - 24);
        long jRotateRight7 = jRotateRight6 + Long.rotateRight(jB7, 7);
        long jB8 = jB7 + fy8.b(bytes, i2);
        return shiftMix((shiftMix(((j + jRotateRight5 + Long.rotateRight(jB8, 31) + jRotateRight7) * d) + ((jB6 + jB8 + jRotateRight4) * b)) * b) + jRotateRight4) * d;
    }

    private static long shiftMix(long val) {
        return val ^ (val >>> 47);
    }

    private static void weakHashLength32WithSeeds(byte[] bytes, int offset, long seedA, long seedB, long[] output) {
        long jB = fy8.b(bytes, offset);
        long jB2 = fy8.b(bytes, offset + 8);
        long jB3 = fy8.b(bytes, offset + 16);
        long jB4 = fy8.b(bytes, offset + 24);
        long j = seedA + jB;
        long j2 = jB2 + j + jB3;
        long jRotateRight = Long.rotateRight(seedB + j + jB4, 51) + Long.rotateRight(j2, 23);
        output[0] = j2 + jB4;
        output[1] = jRotateRight + j;
    }

    @Override // defpackage.d57
    public int bits() {
        return 64;
    }

    @Override // defpackage.v3, defpackage.u1, defpackage.d57
    public b57 hashBytes(byte[] input, int off, int len) {
        bqc.checkPositionIndexes(off, off + len, input.length);
        return b57.fromLong(a(input, off, len));
    }

    public String toString() {
        return "Hashing.fingerprint2011()";
    }
}
