package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
@g17
@np4
public final class xc2 {
    public static final byte a = 0;
    public static final int b = 5;
    public static final int c = 32;
    public static final int d = 31;
    public static final int e = 1073741823;
    public static final int f = 3;
    public static final int g = 4;
    public static final int h = 256;
    public static final int i = 255;
    public static final int j = 65536;
    public static final int k = 65535;

    private xc2() {
    }

    public static Object a(int buckets) {
        if (buckets >= 2 && buckets <= 1073741824 && Integer.highestOneBit(buckets) == buckets) {
            if (buckets <= 256) {
                return new byte[buckets];
            }
            return buckets <= 65536 ? new short[buckets] : new int[buckets];
        }
        throw new IllegalArgumentException("must be power of 2 between 2^1 and 2^30: " + buckets);
    }

    public static int b(int value, int mask) {
        return value & (~mask);
    }

    public static int c(int entry, int mask) {
        return entry & mask;
    }

    public static int d(int prefix, int suffix, int mask) {
        return (prefix & (~mask)) | (suffix & mask);
    }

    public static int e(int mask) {
        return (mask < 32 ? 4 : 2) * (mask + 1);
    }

    public static int f(@tv1 Object key, @tv1 Object value, int mask, Object table, int[] entries, Object[] keys, @tv1 Object[] values) {
        int iD = q57.d(key);
        int i2 = iD & mask;
        int iH = h(table, i2);
        if (iH == 0) {
            return -1;
        }
        int iB = b(iD, mask);
        int i3 = -1;
        while (true) {
            int i4 = iH - 1;
            int i5 = entries[i4];
            if (b(i5, mask) == iB && v3b.equal(key, keys[i4]) && (values == null || v3b.equal(value, values[i4]))) {
                int iC = c(i5, mask);
                if (i3 == -1) {
                    i(table, i2, iC);
                } else {
                    entries[i3] = d(entries[i3], iC, mask);
                }
                return i4;
            }
            int iC2 = c(i5, mask);
            if (iC2 == 0) {
                return -1;
            }
            i3 = i4;
            iH = iC2;
        }
    }

    public static void g(Object table) {
        if (table instanceof byte[]) {
            Arrays.fill((byte[]) table, (byte) 0);
        } else if (table instanceof short[]) {
            Arrays.fill((short[]) table, (short) 0);
        } else {
            Arrays.fill((int[]) table, 0);
        }
    }

    public static int h(Object table, int index) {
        if (table instanceof byte[]) {
            return ((byte[]) table)[index] & 255;
        }
        return table instanceof short[] ? ((short[]) table)[index] & czg.d : ((int[]) table)[index];
    }

    public static void i(Object table, int index, int entry) {
        if (table instanceof byte[]) {
            ((byte[]) table)[index] = (byte) entry;
        } else if (table instanceof short[]) {
            ((short[]) table)[index] = (short) entry;
        } else {
            ((int[]) table)[index] = entry;
        }
    }

    public static int j(int expectedSize) {
        return Math.max(4, q57.a(expectedSize + 1, 1.0d));
    }
}
