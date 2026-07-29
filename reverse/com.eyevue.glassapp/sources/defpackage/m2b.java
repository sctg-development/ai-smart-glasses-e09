package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class m2b extends l2b {
    @bq7
    @nxe(version = "1.4")
    private static final int countLeadingZeroBits(byte b) {
        return Integer.numberOfLeadingZeros(b & 255) - 24;
    }

    @bq7
    @nxe(version = "1.4")
    private static final int countOneBits(byte b) {
        return Integer.bitCount(b & 255);
    }

    @bq7
    @nxe(version = "1.4")
    private static final int countTrailingZeroBits(byte b) {
        return Integer.numberOfTrailingZeros(b | 256);
    }

    @noh(markerClass = {l65.class})
    @nxe(version = "1.6")
    public static final byte rotateLeft(byte b, int i) {
        int i2 = i & 7;
        return (byte) (((b & 255) >>> (8 - i2)) | (b << i2));
    }

    @noh(markerClass = {l65.class})
    @nxe(version = "1.6")
    public static final byte rotateRight(byte b, int i) {
        int i2 = i & 7;
        return (byte) (((b & 255) >>> i2) | (b << (8 - i2)));
    }

    @bq7
    @nxe(version = "1.4")
    private static final byte takeHighestOneBit(byte b) {
        return (byte) Integer.highestOneBit(b & 255);
    }

    @bq7
    @nxe(version = "1.4")
    private static final byte takeLowestOneBit(byte b) {
        return (byte) Integer.lowestOneBit(b);
    }

    @bq7
    @nxe(version = "1.4")
    private static final int countLeadingZeroBits(short s) {
        return Integer.numberOfLeadingZeros(s & czg.d) - 16;
    }

    @bq7
    @nxe(version = "1.4")
    private static final int countOneBits(short s) {
        return Integer.bitCount(s & czg.d);
    }

    @bq7
    @nxe(version = "1.4")
    private static final int countTrailingZeroBits(short s) {
        return Integer.numberOfTrailingZeros(s | 65536);
    }

    @noh(markerClass = {l65.class})
    @nxe(version = "1.6")
    public static final short rotateLeft(short s, int i) {
        int i2 = i & 15;
        return (short) (((s & 65535) >>> (16 - i2)) | (s << i2));
    }

    @noh(markerClass = {l65.class})
    @nxe(version = "1.6")
    public static final short rotateRight(short s, int i) {
        int i2 = i & 15;
        return (short) (((s & 65535) >>> i2) | (s << (16 - i2)));
    }

    @bq7
    @nxe(version = "1.4")
    private static final short takeHighestOneBit(short s) {
        return (short) Integer.highestOneBit(s & czg.d);
    }

    @bq7
    @nxe(version = "1.4")
    private static final short takeLowestOneBit(short s) {
        return (short) Integer.lowestOneBit(s);
    }
}
