package defpackage;

import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
@g17
@vp4
public final class j5f extends ut1.v {
    public static final int C = 461845907;
    public static final double F = 0.5d;
    public static final int f = 1023;
    public static final int m = -862048943;
    public final char[] c;
    public final boolean d;
    public final long e;

    private j5f(char[] table, long filter, boolean containsZero, String description) {
        super(description);
        this.c = table;
        this.e = filter;
        this.d = containsZero;
    }

    private boolean checkFilter(int c) {
        return 1 == ((this.e >> c) & 1);
    }

    @nkh
    public static int d(int setSize) {
        if (setSize == 1) {
            return 2;
        }
        int iHighestOneBit = Integer.highestOneBit(setSize - 1) << 1;
        while (((double) iHighestOneBit) * 0.5d < setSize) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static ut1 e(BitSet chars, String description) {
        int i;
        int iCardinality = chars.cardinality();
        boolean z = chars.get(0);
        int iD = d(iCardinality);
        char[] cArr = new char[iD];
        int i2 = iD - 1;
        int iNextSetBit = chars.nextSetBit(0);
        long j = 0;
        while (iNextSetBit != -1) {
            long j2 = (1 << iNextSetBit) | j;
            int iF = f(iNextSetBit);
            while (true) {
                i = iF & i2;
                if (cArr[i] == 0) {
                    break;
                }
                iF = i + 1;
            }
            cArr[i] = (char) iNextSetBit;
            iNextSetBit = chars.nextSetBit(iNextSetBit + 1);
            j = j2;
        }
        return new j5f(cArr, j, z, description);
    }

    public static int f(int hashCode) {
        return Integer.rotateLeft(hashCode * (-862048943), 15) * 461845907;
    }

    @Override // defpackage.ut1
    public void c(BitSet table) {
        if (this.d) {
            table.set(0);
        }
        for (char c : this.c) {
            if (c != 0) {
                table.set(c);
            }
        }
    }

    @Override // defpackage.ut1
    public boolean matches(char c) {
        if (c == 0) {
            return this.d;
        }
        if (!checkFilter(c)) {
            return false;
        }
        int length = this.c.length - 1;
        int iF = f(c) & length;
        int i = iF;
        do {
            char c2 = this.c[i];
            if (c2 == 0) {
                return false;
            }
            if (c2 == c) {
                return true;
            }
            i = (i + 1) & length;
        } while (i != iF);
        return false;
    }
}
