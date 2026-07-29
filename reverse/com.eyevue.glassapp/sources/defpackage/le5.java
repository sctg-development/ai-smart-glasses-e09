package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@rp4
public final class le5 extends v3 {
    public static final d57 a = new le5();
    public static final long b = -4348849565147123417L;
    public static final long c = -5435081209227447693L;
    public static final long d = -7286425919675154353L;

    @nkh
    public static long a(byte[] bytes, int offset, int length) {
        if (length <= 32) {
            return length <= 16 ? hashLength0to16(bytes, offset, length) : hashLength17to32(bytes, offset, length);
        }
        return length <= 64 ? hashLength33To64(bytes, offset, length) : hashLength65Plus(bytes, offset, length);
    }

    private static long hashLength0to16(byte[] bytes, int offset, int length) {
        if (length >= 8) {
            long j = (((long) length) * 2) + d;
            long jB = fy8.b(bytes, offset) + d;
            long jB2 = fy8.b(bytes, (offset + length) - 8);
            return hashLength16((Long.rotateRight(jB2, 37) * j) + jB, (Long.rotateRight(jB, 25) + jB2) * j, j);
        }
        if (length >= 4) {
            return hashLength16(((long) length) + ((((long) fy8.a(bytes, offset)) & 4294967295L) << 3), ((long) fy8.a(bytes, (offset + length) - 4)) & 4294967295L, ((long) (length * 2)) + d);
        }
        if (length <= 0) {
            return d;
        }
        return shiftMix((((long) ((bytes[offset] & 255) + ((bytes[(length >> 1) + offset] & 255) << 8))) * d) ^ (((long) (length + ((bytes[offset + (length - 1)] & 255) << 2))) * b)) * d;
    }

    private static long hashLength16(long u, long v, long mul) {
        long j = (u ^ v) * mul;
        long j2 = ((j ^ (j >>> 47)) ^ v) * mul;
        return (j2 ^ (j2 >>> 47)) * mul;
    }

    private static long hashLength17to32(byte[] bytes, int offset, int length) {
        long j = (((long) length) * 2) + d;
        long jB = fy8.b(bytes, offset) * c;
        long jB2 = fy8.b(bytes, offset + 8);
        int i = offset + length;
        long jB3 = fy8.b(bytes, i - 8) * j;
        return hashLength16((fy8.b(bytes, i - 16) * d) + Long.rotateRight(jB + jB2, 43) + Long.rotateRight(jB3, 30), jB3 + jB + Long.rotateRight(jB2 + d, 18), j);
    }

    private static long hashLength33To64(byte[] bytes, int offset, int length) {
        long j = (((long) length) * 2) + d;
        long jB = fy8.b(bytes, offset) * d;
        long jB2 = fy8.b(bytes, offset + 8);
        int i = offset + length;
        long jB3 = fy8.b(bytes, i - 8) * j;
        long jRotateRight = Long.rotateRight(jB + jB2, 43) + Long.rotateRight(jB3, 30) + (fy8.b(bytes, i - 16) * d);
        long jHashLength16 = hashLength16(jRotateRight, jB3 + Long.rotateRight(jB2 + d, 18) + jB, j);
        long jB4 = fy8.b(bytes, offset + 16) * j;
        long jB5 = fy8.b(bytes, offset + 24);
        long jB6 = (jRotateRight + fy8.b(bytes, i - 32)) * j;
        return hashLength16(((jHashLength16 + fy8.b(bytes, i - 24)) * j) + Long.rotateRight(jB4 + jB5, 43) + Long.rotateRight(jB6, 30), jB4 + Long.rotateRight(jB5 + jB, 18) + jB6, j);
    }

    private static long hashLength65Plus(byte[] bytes, int offset, int length) {
        long j = 81;
        long j2 = (j * c) + 113;
        long jShiftMix = shiftMix((j2 * d) + 113) * d;
        long[] jArr = new long[2];
        long[] jArr2 = new long[2];
        long jB = (j * d) + fy8.b(bytes, offset);
        int i = length - 1;
        int i2 = offset + ((i / 64) * 64);
        int i3 = i & 63;
        int i4 = i2 + i3;
        int i5 = i4 - 63;
        int i6 = offset;
        while (true) {
            long jRotateRight = Long.rotateRight(jB + j2 + jArr[0] + fy8.b(bytes, i6 + 8), 37) * c;
            long jRotateRight2 = Long.rotateRight(j2 + jArr[1] + fy8.b(bytes, i6 + 48), 42) * c;
            long j3 = jRotateRight ^ jArr2[1];
            long jB2 = jRotateRight2 + jArr[0] + fy8.b(bytes, i6 + 40);
            long jRotateRight3 = Long.rotateRight(jShiftMix + jArr2[0], 33) * c;
            weakHashLength32WithSeeds(bytes, i6, jArr[1] * c, j3 + jArr2[0], jArr);
            weakHashLength32WithSeeds(bytes, i6 + 32, jRotateRight3 + jArr2[1], jB2 + fy8.b(bytes, i6 + 16), jArr2);
            int i7 = i6 + 64;
            if (i7 == i2) {
                long j4 = c + ((j3 & 255) << 1);
                long j5 = jArr2[0] + ((long) i3);
                jArr2[0] = j5;
                long j6 = jArr[0] + j5;
                jArr[0] = j6;
                jArr2[0] = jArr2[0] + j6;
                long jRotateRight4 = Long.rotateRight(jRotateRight3 + jB2 + jArr[0] + fy8.b(bytes, i4 - 55), 37) * j4;
                long jRotateRight5 = Long.rotateRight(jB2 + jArr[1] + fy8.b(bytes, i4 - 15), 42) * j4;
                long j7 = jRotateRight4 ^ (jArr2[1] * 9);
                long jB3 = jRotateRight5 + (jArr[0] * 9) + fy8.b(bytes, i4 - 23);
                long jRotateRight6 = Long.rotateRight(j3 + jArr2[0], 33) * j4;
                weakHashLength32WithSeeds(bytes, i5, jArr[1] * j4, j7 + jArr2[0], jArr);
                weakHashLength32WithSeeds(bytes, i4 - 31, jRotateRight6 + jArr2[1], jB3 + fy8.b(bytes, i4 - 47), jArr2);
                return hashLength16(hashLength16(jArr[0], jArr2[0], j4) + (shiftMix(jB3) * b) + j7, hashLength16(jArr[1], jArr2[1], j4) + jRotateRight6, j4);
            }
            i6 = i7;
            jShiftMix = j3;
            j2 = jB2;
            jB = jRotateRight3;
        }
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
        long jRotateRight = Long.rotateRight(seedB + j + jB4, 21) + Long.rotateRight(j2, 44);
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
        return "Hashing.farmHashFingerprint64()";
    }
}
