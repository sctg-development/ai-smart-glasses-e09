package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public final class q57 {
    public static final long a = -862048943;
    public static final long b = 461845907;
    public static final int c = 1073741824;

    private q57() {
    }

    public static int a(int expectedEntries, double loadFactor) {
        int iMax = Math.max(expectedEntries, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax <= ((int) (loadFactor * ((double) iHighestOneBit)))) {
            return iHighestOneBit;
        }
        int i = iHighestOneBit << 1;
        if (i > 0) {
            return i;
        }
        return 1073741824;
    }

    public static boolean b(int size, int tableSize, double loadFactor) {
        return ((double) size) > loadFactor * ((double) tableSize) && tableSize < 1073741824;
    }

    public static int c(int hashCode) {
        return (int) (((long) Integer.rotateLeft((int) (((long) hashCode) * a), 15)) * b);
    }

    public static int d(@tv1 Object o) {
        return c(o == null ? 0 : o.hashCode());
    }
}
