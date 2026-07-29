package defpackage;

import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@rp4
public abstract class y61 implements t61.c {
    public static final y61 a = new a("MURMUR128_MITZ_32", 0);
    public static final y61 b = new y61("MURMUR128_MITZ_64", 1) { // from class: y61.b
        {
            a aVar = null;
        }

        private long lowerEight(byte[] bytes) {
            return z89.fromBytes(bytes[7], bytes[6], bytes[5], bytes[4], bytes[3], bytes[2], bytes[1], bytes[0]);
        }

        private long upperEight(byte[] bytes) {
            return z89.fromBytes(bytes[15], bytes[14], bytes[13], bytes[12], bytes[11], bytes[10], bytes[9], bytes[8]);
        }

        @Override // t61.c
        public <T> boolean mightContain(@ozb T object, jo6<? super T> funnel, int numHashFunctions, c bits) {
            long jB = bits.b();
            byte[] bArrC = p57.murmur3_128().hashObject(object, funnel).c();
            long jLowerEight = lowerEight(bArrC);
            long jUpperEight = upperEight(bArrC);
            for (int i = 0; i < numHashFunctions; i++) {
                if (!bits.e((Long.MAX_VALUE & jLowerEight) % jB)) {
                    return false;
                }
                jLowerEight += jUpperEight;
            }
            return true;
        }

        @Override // t61.c
        public <T> boolean put(@ozb T object, jo6<? super T> funnel, int numHashFunctions, c bits) {
            long jB = bits.b();
            byte[] bArrC = p57.murmur3_128().hashObject(object, funnel).c();
            long jLowerEight = lowerEight(bArrC);
            long jUpperEight = upperEight(bArrC);
            boolean zH = false;
            for (int i = 0; i < numHashFunctions; i++) {
                zH |= bits.h((Long.MAX_VALUE & jLowerEight) % jB);
                jLowerEight += jUpperEight;
            }
            return zH;
        }
    };
    public static final /* synthetic */ y61[] c = $values();

    public final enum a extends y61 {
        public a(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal, null);
        }

        @Override // t61.c
        public <T> boolean mightContain(@ozb T object, jo6<? super T> funnel, int numHashFunctions, c bits) {
            long jB = bits.b();
            long jAsLong = p57.murmur3_128().hashObject(object, funnel).asLong();
            int i = (int) jAsLong;
            int i2 = (int) (jAsLong >>> 32);
            for (int i3 = 1; i3 <= numHashFunctions; i3++) {
                int i4 = (i3 * i2) + i;
                if (i4 < 0) {
                    i4 = ~i4;
                }
                if (!bits.e(((long) i4) % jB)) {
                    return false;
                }
            }
            return true;
        }

        @Override // t61.c
        public <T> boolean put(@ozb T object, jo6<? super T> funnel, int numHashFunctions, c bits) {
            long jB = bits.b();
            long jAsLong = p57.murmur3_128().hashObject(object, funnel).asLong();
            int i = (int) jAsLong;
            int i2 = (int) (jAsLong >>> 32);
            boolean zH = false;
            for (int i3 = 1; i3 <= numHashFunctions; i3++) {
                int i4 = (i3 * i2) + i;
                if (i4 < 0) {
                    i4 = ~i4;
                }
                zH |= bits.h(((long) i4) % jB);
            }
            return zH;
        }
    }

    private static /* synthetic */ y61[] $values() {
        return new y61[]{a, b};
    }

    private y61(String $enum$name, int $enum$ordinal) {
        super($enum$name, $enum$ordinal);
    }

    public static y61 valueOf(String name) {
        return (y61) Enum.valueOf(y61.class, name);
    }

    public static y61[] values() {
        return (y61[]) c.clone();
    }

    public /* synthetic */ y61(String str, int i, a aVar) {
        this(str, i);
    }

    public static final class c {
        public static final int c = 6;
        public final AtomicLongArray a;
        public final a79 b;

        public c(long bits) {
            bqc.checkArgument(bits > 0, "data length is zero!");
            this.a = new AtomicLongArray(y08.checkedCast(e89.divide(bits, 64L, RoundingMode.CEILING)));
            this.b = d79.create();
        }

        public static long[] toPlainArray(AtomicLongArray atomicLongArray) {
            int length = atomicLongArray.length();
            long[] jArr = new long[length];
            for (int i = 0; i < length; i++) {
                jArr[i] = atomicLongArray.get(i);
            }
            return jArr;
        }

        public long a() {
            return this.b.sum();
        }

        public long b() {
            return ((long) this.a.length()) * 64;
        }

        public c c() {
            return new c(toPlainArray(this.a));
        }

        public int d() {
            return this.a.length();
        }

        public boolean e(long bitIndex) {
            return ((1 << ((int) bitIndex)) & this.a.get((int) (bitIndex >>> 6))) != 0;
        }

        public boolean equals(@tv1 Object o) {
            if (o instanceof c) {
                return Arrays.equals(toPlainArray(this.a), toPlainArray(((c) o).a));
            }
            return false;
        }

        public void f(c other) {
            bqc.checkArgument(this.a.length() == other.a.length(), "BitArrays must be of equal length (%s != %s)", this.a.length(), other.a.length());
            for (int i = 0; i < this.a.length(); i++) {
                g(i, other.a.get(i));
            }
        }

        public void g(int i, long longValue) {
            long j;
            long j2;
            do {
                j = this.a.get(i);
                j2 = j | longValue;
                if (j == j2) {
                    return;
                }
            } while (!this.a.compareAndSet(i, j, j2));
            this.b.add(Long.bitCount(j2) - Long.bitCount(j));
        }

        public boolean h(long bitIndex) {
            long j;
            long j2;
            if (e(bitIndex)) {
                return false;
            }
            int i = (int) (bitIndex >>> 6);
            long j3 = 1 << ((int) bitIndex);
            do {
                j = this.a.get(i);
                j2 = j | j3;
                if (j == j2) {
                    return false;
                }
            } while (!this.a.compareAndSet(i, j, j2));
            this.b.increment();
            return true;
        }

        public int hashCode() {
            return Arrays.hashCode(toPlainArray(this.a));
        }

        public c(long[] data) {
            bqc.checkArgument(data.length > 0, "data length is zero!");
            this.a = new AtomicLongArray(data);
            this.b = d79.create();
            long jBitCount = 0;
            for (long j : data) {
                jBitCount += (long) Long.bitCount(j);
            }
            this.b.add(jBitCount);
        }
    }
}
