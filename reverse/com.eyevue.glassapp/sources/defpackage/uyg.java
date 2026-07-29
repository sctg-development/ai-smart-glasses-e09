package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "UNumbersKt")
public final class uyg {
    @bq7
    @noh(markerClass = {s65.class, l65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: countLeadingZeroBits-7apg3OU, reason: not valid java name */
    private static final int m4771countLeadingZeroBits7apg3OU(byte b) {
        return Integer.numberOfLeadingZeros(b & 255) - 24;
    }

    @bq7
    @noh(markerClass = {s65.class, l65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: countLeadingZeroBits-VKZWuLQ, reason: not valid java name */
    private static final int m4772countLeadingZeroBitsVKZWuLQ(long j) {
        return Long.numberOfLeadingZeros(j);
    }

    @bq7
    @noh(markerClass = {s65.class, l65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: countLeadingZeroBits-WZ4Q5Ns, reason: not valid java name */
    private static final int m4773countLeadingZeroBitsWZ4Q5Ns(int i) {
        return Integer.numberOfLeadingZeros(i);
    }

    @bq7
    @noh(markerClass = {s65.class, l65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: countLeadingZeroBits-xj2QHRw, reason: not valid java name */
    private static final int m4774countLeadingZeroBitsxj2QHRw(short s) {
        return Integer.numberOfLeadingZeros(s & czg.d) - 16;
    }

    @bq7
    @noh(markerClass = {s65.class, l65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: countOneBits-7apg3OU, reason: not valid java name */
    private static final int m4775countOneBits7apg3OU(byte b) {
        return Integer.bitCount(qxg.m4029constructorimpl(b & 255));
    }

    @bq7
    @noh(markerClass = {s65.class, l65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: countOneBits-VKZWuLQ, reason: not valid java name */
    private static final int m4776countOneBitsVKZWuLQ(long j) {
        return Long.bitCount(j);
    }

    @bq7
    @noh(markerClass = {s65.class, l65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: countOneBits-WZ4Q5Ns, reason: not valid java name */
    private static final int m4777countOneBitsWZ4Q5Ns(int i) {
        return Integer.bitCount(i);
    }

    @bq7
    @noh(markerClass = {s65.class, l65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: countOneBits-xj2QHRw, reason: not valid java name */
    private static final int m4778countOneBitsxj2QHRw(short s) {
        return Integer.bitCount(qxg.m4029constructorimpl(s & czg.d));
    }

    @bq7
    @noh(markerClass = {s65.class, l65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: countTrailingZeroBits-7apg3OU, reason: not valid java name */
    private static final int m4779countTrailingZeroBits7apg3OU(byte b) {
        return Integer.numberOfTrailingZeros(b | 256);
    }

    @bq7
    @noh(markerClass = {s65.class, l65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: countTrailingZeroBits-VKZWuLQ, reason: not valid java name */
    private static final int m4780countTrailingZeroBitsVKZWuLQ(long j) {
        return Long.numberOfTrailingZeros(j);
    }

    @bq7
    @noh(markerClass = {s65.class, l65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: countTrailingZeroBits-WZ4Q5Ns, reason: not valid java name */
    private static final int m4781countTrailingZeroBitsWZ4Q5Ns(int i) {
        return Integer.numberOfTrailingZeros(i);
    }

    @bq7
    @noh(markerClass = {s65.class, l65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: countTrailingZeroBits-xj2QHRw, reason: not valid java name */
    private static final int m4782countTrailingZeroBitsxj2QHRw(short s) {
        return Integer.numberOfTrailingZeros(s | 65536);
    }

    @bq7
    @noh(markerClass = {l65.class, s65.class})
    @nxe(version = "1.6")
    /* JADX INFO: renamed from: rotateLeft-JSWoG40, reason: not valid java name */
    private static final long m4783rotateLeftJSWoG40(long j, int i) {
        return iyg.m2347constructorimpl(Long.rotateLeft(j, i));
    }

    @bq7
    @noh(markerClass = {l65.class, s65.class})
    @nxe(version = "1.6")
    /* JADX INFO: renamed from: rotateLeft-LxnNnR4, reason: not valid java name */
    private static final byte m4784rotateLeftLxnNnR4(byte b, int i) {
        return axg.m802constructorimpl(m2b.rotateLeft(b, i));
    }

    @bq7
    @noh(markerClass = {l65.class, s65.class})
    @nxe(version = "1.6")
    /* JADX INFO: renamed from: rotateLeft-V7xB4Y4, reason: not valid java name */
    private static final int m4785rotateLeftV7xB4Y4(int i, int i2) {
        return qxg.m4029constructorimpl(Integer.rotateLeft(i, i2));
    }

    @bq7
    @noh(markerClass = {l65.class, s65.class})
    @nxe(version = "1.6")
    /* JADX INFO: renamed from: rotateLeft-olVBNx4, reason: not valid java name */
    private static final short m4786rotateLeftolVBNx4(short s, int i) {
        return czg.m1154constructorimpl(m2b.rotateLeft(s, i));
    }

    @bq7
    @noh(markerClass = {l65.class, s65.class})
    @nxe(version = "1.6")
    /* JADX INFO: renamed from: rotateRight-JSWoG40, reason: not valid java name */
    private static final long m4787rotateRightJSWoG40(long j, int i) {
        return iyg.m2347constructorimpl(Long.rotateRight(j, i));
    }

    @bq7
    @noh(markerClass = {l65.class, s65.class})
    @nxe(version = "1.6")
    /* JADX INFO: renamed from: rotateRight-LxnNnR4, reason: not valid java name */
    private static final byte m4788rotateRightLxnNnR4(byte b, int i) {
        return axg.m802constructorimpl(m2b.rotateRight(b, i));
    }

    @bq7
    @noh(markerClass = {l65.class, s65.class})
    @nxe(version = "1.6")
    /* JADX INFO: renamed from: rotateRight-V7xB4Y4, reason: not valid java name */
    private static final int m4789rotateRightV7xB4Y4(int i, int i2) {
        return qxg.m4029constructorimpl(Integer.rotateRight(i, i2));
    }

    @bq7
    @noh(markerClass = {l65.class, s65.class})
    @nxe(version = "1.6")
    /* JADX INFO: renamed from: rotateRight-olVBNx4, reason: not valid java name */
    private static final short m4790rotateRightolVBNx4(short s, int i) {
        return czg.m1154constructorimpl(m2b.rotateRight(s, i));
    }

    @bq7
    @noh(markerClass = {s65.class, l65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: takeHighestOneBit-7apg3OU, reason: not valid java name */
    private static final byte m4791takeHighestOneBit7apg3OU(byte b) {
        return axg.m802constructorimpl((byte) Integer.highestOneBit(b & 255));
    }

    @bq7
    @noh(markerClass = {s65.class, l65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: takeHighestOneBit-VKZWuLQ, reason: not valid java name */
    private static final long m4792takeHighestOneBitVKZWuLQ(long j) {
        return iyg.m2347constructorimpl(Long.highestOneBit(j));
    }

    @bq7
    @noh(markerClass = {s65.class, l65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: takeHighestOneBit-WZ4Q5Ns, reason: not valid java name */
    private static final int m4793takeHighestOneBitWZ4Q5Ns(int i) {
        return qxg.m4029constructorimpl(Integer.highestOneBit(i));
    }

    @bq7
    @noh(markerClass = {s65.class, l65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: takeHighestOneBit-xj2QHRw, reason: not valid java name */
    private static final short m4794takeHighestOneBitxj2QHRw(short s) {
        return czg.m1154constructorimpl((short) Integer.highestOneBit(s & czg.d));
    }

    @bq7
    @noh(markerClass = {s65.class, l65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: takeLowestOneBit-7apg3OU, reason: not valid java name */
    private static final byte m4795takeLowestOneBit7apg3OU(byte b) {
        return axg.m802constructorimpl((byte) Integer.lowestOneBit(b & 255));
    }

    @bq7
    @noh(markerClass = {s65.class, l65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: takeLowestOneBit-VKZWuLQ, reason: not valid java name */
    private static final long m4796takeLowestOneBitVKZWuLQ(long j) {
        return iyg.m2347constructorimpl(Long.lowestOneBit(j));
    }

    @bq7
    @noh(markerClass = {s65.class, l65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: takeLowestOneBit-WZ4Q5Ns, reason: not valid java name */
    private static final int m4797takeLowestOneBitWZ4Q5Ns(int i) {
        return qxg.m4029constructorimpl(Integer.lowestOneBit(i));
    }

    @bq7
    @noh(markerClass = {s65.class, l65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: takeLowestOneBit-xj2QHRw, reason: not valid java name */
    private static final short m4798takeLowestOneBitxj2QHRw(short s) {
        return czg.m1154constructorimpl((short) Integer.lowestOneBit(s & czg.d));
    }
}
