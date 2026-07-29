package defpackage;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
@zj7
@rp4
public final class pna extends u1 implements Serializable {
    public static final d57 b = new pna(0);
    public static final d57 c = new pna(p57.a);
    private static final long serialVersionUID = 0;
    public final int a;

    public static final class a extends h5 {
        public static final int g = 16;
        public static final long h = -8663945395140668459L;
        public static final long i = 5545529020109919103L;
        public long d;
        public long e;
        public int f;

        public a(int seed) {
            super(16);
            long j = seed;
            this.d = j;
            this.e = j;
            this.f = 0;
        }

        private void bmix64(long k1, long k2) {
            long jMixK1 = mixK1(k1) ^ this.d;
            this.d = jMixK1;
            long jRotateLeft = Long.rotateLeft(jMixK1, 27);
            long j = this.e;
            this.d = ((jRotateLeft + j) * 5) + 1390208809;
            long jMixK2 = mixK2(k2) ^ j;
            this.e = jMixK2;
            this.e = ((Long.rotateLeft(jMixK2, 31) + this.d) * 5) + 944331445;
        }

        private static long fmix64(long k) {
            long j = (k ^ (k >>> 33)) * (-49064778989728563L);
            long j2 = (j ^ (j >>> 33)) * (-4265267296055464877L);
            return j2 ^ (j2 >>> 33);
        }

        private static long mixK1(long k1) {
            return Long.rotateLeft(k1 * h, 31) * i;
        }

        private static long mixK2(long k2) {
            return Long.rotateLeft(k2 * i, 33) * h;
        }

        @Override // defpackage.h5
        public b57 a() {
            long j = this.d;
            int i2 = this.f;
            long j2 = j ^ ((long) i2);
            long j3 = this.e ^ ((long) i2);
            long j4 = j2 + j3;
            this.d = j4;
            this.e = j3 + j4;
            this.d = fmix64(j4);
            long jFmix64 = fmix64(this.e);
            long j5 = this.d + jFmix64;
            this.d = j5;
            this.e = jFmix64 + j5;
            return b57.b(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.d).putLong(this.e).array());
        }

        @Override // defpackage.h5
        public void b(ByteBuffer bb) {
            bmix64(bb.getLong(), bb.getLong());
            this.f += 16;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // defpackage.h5
        public void c(ByteBuffer bb) {
            long j;
            long j2;
            long j3;
            long j4;
            long j5;
            long j6;
            long j7;
            this.f += bb.remaining();
            long j8 = 0;
            switch (bb.remaining()) {
                case 1:
                    j = 0;
                    j7 = j ^ ((long) y3h.toInt(bb.get(0)));
                    this.d = mixK1(j7) ^ this.d;
                    this.e ^= mixK2(j8);
                    return;
                case 2:
                    j2 = 0;
                    j = j2 ^ (((long) y3h.toInt(bb.get(1))) << 8);
                    j7 = j ^ ((long) y3h.toInt(bb.get(0)));
                    this.d = mixK1(j7) ^ this.d;
                    this.e ^= mixK2(j8);
                    return;
                case 3:
                    j3 = 0;
                    j2 = (((long) y3h.toInt(bb.get(2))) << 16) ^ j3;
                    j = j2 ^ (((long) y3h.toInt(bb.get(1))) << 8);
                    j7 = j ^ ((long) y3h.toInt(bb.get(0)));
                    this.d = mixK1(j7) ^ this.d;
                    this.e ^= mixK2(j8);
                    return;
                case 4:
                    j4 = 0;
                    j3 = j4 ^ (((long) y3h.toInt(bb.get(3))) << 24);
                    j2 = (((long) y3h.toInt(bb.get(2))) << 16) ^ j3;
                    j = j2 ^ (((long) y3h.toInt(bb.get(1))) << 8);
                    j7 = j ^ ((long) y3h.toInt(bb.get(0)));
                    this.d = mixK1(j7) ^ this.d;
                    this.e ^= mixK2(j8);
                    return;
                case 5:
                    j5 = 0;
                    j4 = j5 ^ (((long) y3h.toInt(bb.get(4))) << 32);
                    j3 = j4 ^ (((long) y3h.toInt(bb.get(3))) << 24);
                    j2 = (((long) y3h.toInt(bb.get(2))) << 16) ^ j3;
                    j = j2 ^ (((long) y3h.toInt(bb.get(1))) << 8);
                    j7 = j ^ ((long) y3h.toInt(bb.get(0)));
                    this.d = mixK1(j7) ^ this.d;
                    this.e ^= mixK2(j8);
                    return;
                case 6:
                    j6 = 0;
                    j5 = (((long) y3h.toInt(bb.get(5))) << 40) ^ j6;
                    j4 = j5 ^ (((long) y3h.toInt(bb.get(4))) << 32);
                    j3 = j4 ^ (((long) y3h.toInt(bb.get(3))) << 24);
                    j2 = (((long) y3h.toInt(bb.get(2))) << 16) ^ j3;
                    j = j2 ^ (((long) y3h.toInt(bb.get(1))) << 8);
                    j7 = j ^ ((long) y3h.toInt(bb.get(0)));
                    this.d = mixK1(j7) ^ this.d;
                    this.e ^= mixK2(j8);
                    return;
                case 7:
                    j6 = ((long) y3h.toInt(bb.get(6))) << 48;
                    j5 = (((long) y3h.toInt(bb.get(5))) << 40) ^ j6;
                    j4 = j5 ^ (((long) y3h.toInt(bb.get(4))) << 32);
                    j3 = j4 ^ (((long) y3h.toInt(bb.get(3))) << 24);
                    j2 = (((long) y3h.toInt(bb.get(2))) << 16) ^ j3;
                    j = j2 ^ (((long) y3h.toInt(bb.get(1))) << 8);
                    j7 = j ^ ((long) y3h.toInt(bb.get(0)));
                    this.d = mixK1(j7) ^ this.d;
                    this.e ^= mixK2(j8);
                    return;
                case 8:
                    j7 = bb.getLong();
                    this.d = mixK1(j7) ^ this.d;
                    this.e ^= mixK2(j8);
                    return;
                case 9:
                    j8 ^= (long) y3h.toInt(bb.get(8));
                    j7 = bb.getLong();
                    this.d = mixK1(j7) ^ this.d;
                    this.e ^= mixK2(j8);
                    return;
                case 10:
                    j8 ^= ((long) y3h.toInt(bb.get(9))) << 8;
                    j8 ^= (long) y3h.toInt(bb.get(8));
                    j7 = bb.getLong();
                    this.d = mixK1(j7) ^ this.d;
                    this.e ^= mixK2(j8);
                    return;
                case 11:
                    j8 ^= ((long) y3h.toInt(bb.get(10))) << 16;
                    j8 ^= ((long) y3h.toInt(bb.get(9))) << 8;
                    j8 ^= (long) y3h.toInt(bb.get(8));
                    j7 = bb.getLong();
                    this.d = mixK1(j7) ^ this.d;
                    this.e ^= mixK2(j8);
                    return;
                case 12:
                    j8 ^= ((long) y3h.toInt(bb.get(11))) << 24;
                    j8 ^= ((long) y3h.toInt(bb.get(10))) << 16;
                    j8 ^= ((long) y3h.toInt(bb.get(9))) << 8;
                    j8 ^= (long) y3h.toInt(bb.get(8));
                    j7 = bb.getLong();
                    this.d = mixK1(j7) ^ this.d;
                    this.e ^= mixK2(j8);
                    return;
                case 13:
                    j8 ^= ((long) y3h.toInt(bb.get(12))) << 32;
                    j8 ^= ((long) y3h.toInt(bb.get(11))) << 24;
                    j8 ^= ((long) y3h.toInt(bb.get(10))) << 16;
                    j8 ^= ((long) y3h.toInt(bb.get(9))) << 8;
                    j8 ^= (long) y3h.toInt(bb.get(8));
                    j7 = bb.getLong();
                    this.d = mixK1(j7) ^ this.d;
                    this.e ^= mixK2(j8);
                    return;
                case 14:
                    j8 ^= ((long) y3h.toInt(bb.get(13))) << 40;
                    j8 ^= ((long) y3h.toInt(bb.get(12))) << 32;
                    j8 ^= ((long) y3h.toInt(bb.get(11))) << 24;
                    j8 ^= ((long) y3h.toInt(bb.get(10))) << 16;
                    j8 ^= ((long) y3h.toInt(bb.get(9))) << 8;
                    j8 ^= (long) y3h.toInt(bb.get(8));
                    j7 = bb.getLong();
                    this.d = mixK1(j7) ^ this.d;
                    this.e ^= mixK2(j8);
                    return;
                case 15:
                    j8 = ((long) y3h.toInt(bb.get(14))) << 48;
                    j8 ^= ((long) y3h.toInt(bb.get(13))) << 40;
                    j8 ^= ((long) y3h.toInt(bb.get(12))) << 32;
                    j8 ^= ((long) y3h.toInt(bb.get(11))) << 24;
                    j8 ^= ((long) y3h.toInt(bb.get(10))) << 16;
                    j8 ^= ((long) y3h.toInt(bb.get(9))) << 8;
                    j8 ^= (long) y3h.toInt(bb.get(8));
                    j7 = bb.getLong();
                    this.d = mixK1(j7) ^ this.d;
                    this.e ^= mixK2(j8);
                    return;
                default:
                    throw new AssertionError("Should never get here.");
            }
        }
    }

    public pna(int seed) {
        this.a = seed;
    }

    @Override // defpackage.d57
    public int bits() {
        return 128;
    }

    public boolean equals(@tv1 Object object) {
        return (object instanceof pna) && this.a == ((pna) object).a;
    }

    public int hashCode() {
        return pna.class.hashCode() ^ this.a;
    }

    @Override // defpackage.d57
    public o57 newHasher() {
        return new a(this.a);
    }

    public String toString() {
        return "Hashing.murmur3_128(" + this.a + wja.d;
    }
}
