package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class l2b extends k2b {
    @bq7
    @nxe(version = "1.4")
    private static final int countLeadingZeroBits(int i) {
        return Integer.numberOfLeadingZeros(i);
    }

    @bq7
    @nxe(version = "1.4")
    private static final int countOneBits(int i) {
        return Integer.bitCount(i);
    }

    @bq7
    @nxe(version = "1.4")
    private static final int countTrailingZeroBits(int i) {
        return Integer.numberOfTrailingZeros(i);
    }

    @bq7
    @nxe(version = "1.2")
    private static final double fromBits(id4 id4Var, long j) {
        t08.checkNotNullParameter(id4Var, "<this>");
        return Double.longBitsToDouble(j);
    }

    @bq7
    private static final boolean isFinite(double d) {
        return (Double.isInfinite(d) || Double.isNaN(d)) ? false : true;
    }

    @bq7
    private static final boolean isInfinite(double d) {
        return Double.isInfinite(d);
    }

    @bq7
    private static final boolean isNaN(double d) {
        return Double.isNaN(d);
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.6")
    private static final int rotateLeft(int i, int i2) {
        return Integer.rotateLeft(i, i2);
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.6")
    private static final int rotateRight(int i, int i2) {
        return Integer.rotateRight(i, i2);
    }

    @bq7
    @nxe(version = "1.4")
    private static final int takeHighestOneBit(int i) {
        return Integer.highestOneBit(i);
    }

    @bq7
    @nxe(version = "1.4")
    private static final int takeLowestOneBit(int i) {
        return Integer.lowestOneBit(i);
    }

    @bq7
    @nxe(version = "1.2")
    private static final long toBits(double d) {
        return Double.doubleToLongBits(d);
    }

    @bq7
    @nxe(version = "1.2")
    private static final long toRawBits(double d) {
        return Double.doubleToRawLongBits(d);
    }

    @bq7
    @nxe(version = "1.4")
    private static final int countLeadingZeroBits(long j) {
        return Long.numberOfLeadingZeros(j);
    }

    @bq7
    @nxe(version = "1.4")
    private static final int countOneBits(long j) {
        return Long.bitCount(j);
    }

    @bq7
    @nxe(version = "1.4")
    private static final int countTrailingZeroBits(long j) {
        return Long.numberOfTrailingZeros(j);
    }

    @bq7
    @nxe(version = "1.2")
    private static final float fromBits(ns5 ns5Var, int i) {
        t08.checkNotNullParameter(ns5Var, "<this>");
        return Float.intBitsToFloat(i);
    }

    @bq7
    private static final boolean isFinite(float f) {
        return (Float.isInfinite(f) || Float.isNaN(f)) ? false : true;
    }

    @bq7
    private static final boolean isInfinite(float f) {
        return Float.isInfinite(f);
    }

    @bq7
    private static final boolean isNaN(float f) {
        return Float.isNaN(f);
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.6")
    private static final long rotateLeft(long j, int i) {
        return Long.rotateLeft(j, i);
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.6")
    private static final long rotateRight(long j, int i) {
        return Long.rotateRight(j, i);
    }

    @bq7
    @nxe(version = "1.4")
    private static final long takeHighestOneBit(long j) {
        return Long.highestOneBit(j);
    }

    @bq7
    @nxe(version = "1.4")
    private static final long takeLowestOneBit(long j) {
        return Long.lowestOneBit(j);
    }

    @bq7
    @nxe(version = "1.2")
    private static final int toBits(float f) {
        return Float.floatToIntBits(f);
    }

    @bq7
    @nxe(version = "1.2")
    private static final int toRawBits(float f) {
        return Float.floatToRawIntBits(f);
    }
}
