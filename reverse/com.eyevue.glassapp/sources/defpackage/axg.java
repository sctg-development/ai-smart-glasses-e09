package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@db8
@noh(markerClass = {s65.class})
@nxe(version = "1.5")
public final class axg implements Comparable<axg> {

    @dza
    public static final a b = new a(null);
    public static final byte c = 0;
    public static final byte d = -1;
    public static final int e = 1;
    public static final int f = 8;
    public final byte a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    @j08
    @o1d
    private /* synthetic */ axg(byte b2) {
        this.a = b2;
    }

    @bq7
    /* JADX INFO: renamed from: and-7apg3OU, reason: not valid java name */
    private static final byte m795and7apg3OU(byte b2, byte b3) {
        return m802constructorimpl((byte) (b2 & b3));
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ axg m796boximpl(byte b2) {
        return new axg(b2);
    }

    @bq7
    /* JADX INFO: renamed from: compareTo-7apg3OU, reason: not valid java name */
    private int m797compareTo7apg3OU(byte b2) {
        return t08.compare(m852unboximpl() & 255, b2 & 255);
    }

    @bq7
    /* JADX INFO: renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    private static final int m799compareToVKZWuLQ(byte b2, long j) {
        return Long.compareUnsigned(iyg.m2347constructorimpl(((long) b2) & 255), j);
    }

    @bq7
    /* JADX INFO: renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    private static final int m800compareToWZ4Q5Ns(byte b2, int i) {
        return Integer.compareUnsigned(qxg.m4029constructorimpl(b2 & 255), i);
    }

    @bq7
    /* JADX INFO: renamed from: compareTo-xj2QHRw, reason: not valid java name */
    private static final int m801compareToxj2QHRw(byte b2, short s) {
        return t08.compare(b2 & 255, s & czg.d);
    }

    @j08
    @o1d
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static byte m802constructorimpl(byte b2) {
        return b2;
    }

    @bq7
    /* JADX INFO: renamed from: dec-w2LRezQ, reason: not valid java name */
    private static final byte m803decw2LRezQ(byte b2) {
        return m802constructorimpl((byte) (b2 - 1));
    }

    @bq7
    /* JADX INFO: renamed from: div-7apg3OU, reason: not valid java name */
    private static final int m804div7apg3OU(byte b2, byte b3) {
        return Integer.divideUnsigned(qxg.m4029constructorimpl(b2 & 255), qxg.m4029constructorimpl(b3 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: div-VKZWuLQ, reason: not valid java name */
    private static final long m805divVKZWuLQ(byte b2, long j) {
        return Long.divideUnsigned(iyg.m2347constructorimpl(((long) b2) & 255), j);
    }

    @bq7
    /* JADX INFO: renamed from: div-WZ4Q5Ns, reason: not valid java name */
    private static final int m806divWZ4Q5Ns(byte b2, int i) {
        return Integer.divideUnsigned(qxg.m4029constructorimpl(b2 & 255), i);
    }

    @bq7
    /* JADX INFO: renamed from: div-xj2QHRw, reason: not valid java name */
    private static final int m807divxj2QHRw(byte b2, short s) {
        return Integer.divideUnsigned(qxg.m4029constructorimpl(b2 & 255), qxg.m4029constructorimpl(s & czg.d));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m808equalsimpl(byte b2, Object obj) {
        return (obj instanceof axg) && b2 == ((axg) obj).m852unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m809equalsimpl0(byte b2, byte b3) {
        return b2 == b3;
    }

    @bq7
    /* JADX INFO: renamed from: floorDiv-7apg3OU, reason: not valid java name */
    private static final int m810floorDiv7apg3OU(byte b2, byte b3) {
        return Integer.divideUnsigned(qxg.m4029constructorimpl(b2 & 255), qxg.m4029constructorimpl(b3 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: floorDiv-VKZWuLQ, reason: not valid java name */
    private static final long m811floorDivVKZWuLQ(byte b2, long j) {
        return Long.divideUnsigned(iyg.m2347constructorimpl(((long) b2) & 255), j);
    }

    @bq7
    /* JADX INFO: renamed from: floorDiv-WZ4Q5Ns, reason: not valid java name */
    private static final int m812floorDivWZ4Q5Ns(byte b2, int i) {
        return Integer.divideUnsigned(qxg.m4029constructorimpl(b2 & 255), i);
    }

    @bq7
    /* JADX INFO: renamed from: floorDiv-xj2QHRw, reason: not valid java name */
    private static final int m813floorDivxj2QHRw(byte b2, short s) {
        return Integer.divideUnsigned(qxg.m4029constructorimpl(b2 & 255), qxg.m4029constructorimpl(s & czg.d));
    }

    @o1d
    public static /* synthetic */ void getData$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m814hashCodeimpl(byte b2) {
        return Byte.hashCode(b2);
    }

    @bq7
    /* JADX INFO: renamed from: inc-w2LRezQ, reason: not valid java name */
    private static final byte m815incw2LRezQ(byte b2) {
        return m802constructorimpl((byte) (b2 + 1));
    }

    @bq7
    /* JADX INFO: renamed from: inv-w2LRezQ, reason: not valid java name */
    private static final byte m816invw2LRezQ(byte b2) {
        return m802constructorimpl((byte) (~b2));
    }

    @bq7
    /* JADX INFO: renamed from: minus-7apg3OU, reason: not valid java name */
    private static final int m817minus7apg3OU(byte b2, byte b3) {
        return qxg.m4029constructorimpl(qxg.m4029constructorimpl(b2 & 255) - qxg.m4029constructorimpl(b3 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: minus-VKZWuLQ, reason: not valid java name */
    private static final long m818minusVKZWuLQ(byte b2, long j) {
        return iyg.m2347constructorimpl(iyg.m2347constructorimpl(((long) b2) & 255) - j);
    }

    @bq7
    /* JADX INFO: renamed from: minus-WZ4Q5Ns, reason: not valid java name */
    private static final int m819minusWZ4Q5Ns(byte b2, int i) {
        return qxg.m4029constructorimpl(qxg.m4029constructorimpl(b2 & 255) - i);
    }

    @bq7
    /* JADX INFO: renamed from: minus-xj2QHRw, reason: not valid java name */
    private static final int m820minusxj2QHRw(byte b2, short s) {
        return qxg.m4029constructorimpl(qxg.m4029constructorimpl(b2 & 255) - qxg.m4029constructorimpl(s & czg.d));
    }

    @bq7
    /* JADX INFO: renamed from: mod-7apg3OU, reason: not valid java name */
    private static final byte m821mod7apg3OU(byte b2, byte b3) {
        return m802constructorimpl((byte) Integer.remainderUnsigned(qxg.m4029constructorimpl(b2 & 255), qxg.m4029constructorimpl(b3 & 255)));
    }

    @bq7
    /* JADX INFO: renamed from: mod-VKZWuLQ, reason: not valid java name */
    private static final long m822modVKZWuLQ(byte b2, long j) {
        return Long.remainderUnsigned(iyg.m2347constructorimpl(((long) b2) & 255), j);
    }

    @bq7
    /* JADX INFO: renamed from: mod-WZ4Q5Ns, reason: not valid java name */
    private static final int m823modWZ4Q5Ns(byte b2, int i) {
        return Integer.remainderUnsigned(qxg.m4029constructorimpl(b2 & 255), i);
    }

    @bq7
    /* JADX INFO: renamed from: mod-xj2QHRw, reason: not valid java name */
    private static final short m824modxj2QHRw(byte b2, short s) {
        return czg.m1154constructorimpl((short) Integer.remainderUnsigned(qxg.m4029constructorimpl(b2 & 255), qxg.m4029constructorimpl(s & czg.d)));
    }

    @bq7
    /* JADX INFO: renamed from: or-7apg3OU, reason: not valid java name */
    private static final byte m825or7apg3OU(byte b2, byte b3) {
        return m802constructorimpl((byte) (b2 | b3));
    }

    @bq7
    /* JADX INFO: renamed from: plus-7apg3OU, reason: not valid java name */
    private static final int m826plus7apg3OU(byte b2, byte b3) {
        return qxg.m4029constructorimpl(qxg.m4029constructorimpl(b2 & 255) + qxg.m4029constructorimpl(b3 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: plus-VKZWuLQ, reason: not valid java name */
    private static final long m827plusVKZWuLQ(byte b2, long j) {
        return iyg.m2347constructorimpl(iyg.m2347constructorimpl(((long) b2) & 255) + j);
    }

    @bq7
    /* JADX INFO: renamed from: plus-WZ4Q5Ns, reason: not valid java name */
    private static final int m828plusWZ4Q5Ns(byte b2, int i) {
        return qxg.m4029constructorimpl(qxg.m4029constructorimpl(b2 & 255) + i);
    }

    @bq7
    /* JADX INFO: renamed from: plus-xj2QHRw, reason: not valid java name */
    private static final int m829plusxj2QHRw(byte b2, short s) {
        return qxg.m4029constructorimpl(qxg.m4029constructorimpl(b2 & 255) + qxg.m4029constructorimpl(s & czg.d));
    }

    @bq7
    /* JADX INFO: renamed from: rangeTo-7apg3OU, reason: not valid java name */
    private static final gyg m830rangeTo7apg3OU(byte b2, byte b3) {
        return new gyg(qxg.m4029constructorimpl(b2 & 255), qxg.m4029constructorimpl(b3 & 255), null);
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    /* JADX INFO: renamed from: rangeUntil-7apg3OU, reason: not valid java name */
    private static final gyg m831rangeUntil7apg3OU(byte b2, byte b3) {
        return zyg.m6384untilJ1ME1BU(qxg.m4029constructorimpl(b2 & 255), qxg.m4029constructorimpl(b3 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: rem-7apg3OU, reason: not valid java name */
    private static final int m832rem7apg3OU(byte b2, byte b3) {
        return Integer.remainderUnsigned(qxg.m4029constructorimpl(b2 & 255), qxg.m4029constructorimpl(b3 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: rem-VKZWuLQ, reason: not valid java name */
    private static final long m833remVKZWuLQ(byte b2, long j) {
        return Long.remainderUnsigned(iyg.m2347constructorimpl(((long) b2) & 255), j);
    }

    @bq7
    /* JADX INFO: renamed from: rem-WZ4Q5Ns, reason: not valid java name */
    private static final int m834remWZ4Q5Ns(byte b2, int i) {
        return Integer.remainderUnsigned(qxg.m4029constructorimpl(b2 & 255), i);
    }

    @bq7
    /* JADX INFO: renamed from: rem-xj2QHRw, reason: not valid java name */
    private static final int m835remxj2QHRw(byte b2, short s) {
        return Integer.remainderUnsigned(qxg.m4029constructorimpl(b2 & 255), qxg.m4029constructorimpl(s & czg.d));
    }

    @bq7
    /* JADX INFO: renamed from: times-7apg3OU, reason: not valid java name */
    private static final int m836times7apg3OU(byte b2, byte b3) {
        return qxg.m4029constructorimpl(qxg.m4029constructorimpl(b2 & 255) * qxg.m4029constructorimpl(b3 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: times-VKZWuLQ, reason: not valid java name */
    private static final long m837timesVKZWuLQ(byte b2, long j) {
        return iyg.m2347constructorimpl(iyg.m2347constructorimpl(((long) b2) & 255) * j);
    }

    @bq7
    /* JADX INFO: renamed from: times-WZ4Q5Ns, reason: not valid java name */
    private static final int m838timesWZ4Q5Ns(byte b2, int i) {
        return qxg.m4029constructorimpl(qxg.m4029constructorimpl(b2 & 255) * i);
    }

    @bq7
    /* JADX INFO: renamed from: times-xj2QHRw, reason: not valid java name */
    private static final int m839timesxj2QHRw(byte b2, short s) {
        return qxg.m4029constructorimpl(qxg.m4029constructorimpl(b2 & 255) * qxg.m4029constructorimpl(s & czg.d));
    }

    @bq7
    /* JADX INFO: renamed from: toByte-impl, reason: not valid java name */
    private static final byte m840toByteimpl(byte b2) {
        return b2;
    }

    @bq7
    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    private static final double m841toDoubleimpl(byte b2) {
        return b4h.uintToDouble(b2 & 255);
    }

    @bq7
    /* JADX INFO: renamed from: toFloat-impl, reason: not valid java name */
    private static final float m842toFloatimpl(byte b2) {
        return (float) b4h.uintToDouble(b2 & 255);
    }

    @bq7
    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    private static final int m843toIntimpl(byte b2) {
        return b2 & 255;
    }

    @bq7
    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    private static final long m844toLongimpl(byte b2) {
        return ((long) b2) & 255;
    }

    @bq7
    /* JADX INFO: renamed from: toShort-impl, reason: not valid java name */
    private static final short m845toShortimpl(byte b2) {
        return (short) (b2 & 255);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m846toStringimpl(byte b2) {
        return String.valueOf(b2 & 255);
    }

    @bq7
    /* JADX INFO: renamed from: toUByte-w2LRezQ, reason: not valid java name */
    private static final byte m847toUBytew2LRezQ(byte b2) {
        return b2;
    }

    @bq7
    /* JADX INFO: renamed from: toUInt-pVg5ArA, reason: not valid java name */
    private static final int m848toUIntpVg5ArA(byte b2) {
        return qxg.m4029constructorimpl(b2 & 255);
    }

    @bq7
    /* JADX INFO: renamed from: toULong-s-VKNKU, reason: not valid java name */
    private static final long m849toULongsVKNKU(byte b2) {
        return iyg.m2347constructorimpl(((long) b2) & 255);
    }

    @bq7
    /* JADX INFO: renamed from: toUShort-Mh2AYeg, reason: not valid java name */
    private static final short m850toUShortMh2AYeg(byte b2) {
        return czg.m1154constructorimpl((short) (b2 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: xor-7apg3OU, reason: not valid java name */
    private static final byte m851xor7apg3OU(byte b2, byte b3) {
        return m802constructorimpl((byte) (b2 ^ b3));
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(axg axgVar) {
        return t08.compare(m852unboximpl() & 255, axgVar.m852unboximpl() & 255);
    }

    public boolean equals(Object obj) {
        return m808equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m814hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m846toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ byte m852unboximpl() {
        return this.a;
    }

    @bq7
    /* JADX INFO: renamed from: compareTo-7apg3OU, reason: not valid java name */
    private static int m798compareTo7apg3OU(byte b2, byte b3) {
        return t08.compare(b2 & 255, b3 & 255);
    }
}
