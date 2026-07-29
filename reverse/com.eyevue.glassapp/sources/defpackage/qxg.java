package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@db8
@noh(markerClass = {s65.class})
@nxe(version = "1.5")
public final class qxg implements Comparable<qxg> {

    @dza
    public static final a b = new a(null);
    public static final int c = 0;
    public static final int d = -1;
    public static final int e = 4;
    public static final int f = 32;
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    @j08
    @o1d
    private /* synthetic */ qxg(int i) {
        this.a = i;
    }

    @bq7
    /* JADX INFO: renamed from: and-WZ4Q5Ns, reason: not valid java name */
    private static final int m4022andWZ4Q5Ns(int i, int i2) {
        return m4029constructorimpl(i & i2);
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ qxg m4023boximpl(int i) {
        return new qxg(i);
    }

    @bq7
    /* JADX INFO: renamed from: compareTo-7apg3OU, reason: not valid java name */
    private static final int m4024compareTo7apg3OU(int i, byte b2) {
        return Integer.compareUnsigned(i, m4029constructorimpl(b2 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    private static final int m4025compareToVKZWuLQ(int i, long j) {
        return Long.compareUnsigned(iyg.m2347constructorimpl(((long) i) & 4294967295L), j);
    }

    @bq7
    /* JADX INFO: renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    private int m4026compareToWZ4Q5Ns(int i) {
        return b4h.uintCompare(m4081unboximpl(), i);
    }

    @bq7
    /* JADX INFO: renamed from: compareTo-xj2QHRw, reason: not valid java name */
    private static final int m4028compareToxj2QHRw(int i, short s) {
        return Integer.compareUnsigned(i, m4029constructorimpl(s & czg.d));
    }

    @j08
    @o1d
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m4029constructorimpl(int i) {
        return i;
    }

    @bq7
    /* JADX INFO: renamed from: dec-pVg5ArA, reason: not valid java name */
    private static final int m4030decpVg5ArA(int i) {
        return m4029constructorimpl(i - 1);
    }

    @bq7
    /* JADX INFO: renamed from: div-7apg3OU, reason: not valid java name */
    private static final int m4031div7apg3OU(int i, byte b2) {
        return Integer.divideUnsigned(i, m4029constructorimpl(b2 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: div-VKZWuLQ, reason: not valid java name */
    private static final long m4032divVKZWuLQ(int i, long j) {
        return Long.divideUnsigned(iyg.m2347constructorimpl(((long) i) & 4294967295L), j);
    }

    @bq7
    /* JADX INFO: renamed from: div-WZ4Q5Ns, reason: not valid java name */
    private static final int m4033divWZ4Q5Ns(int i, int i2) {
        return b4h.m868uintDivideJ1ME1BU(i, i2);
    }

    @bq7
    /* JADX INFO: renamed from: div-xj2QHRw, reason: not valid java name */
    private static final int m4034divxj2QHRw(int i, short s) {
        return Integer.divideUnsigned(i, m4029constructorimpl(s & czg.d));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4035equalsimpl(int i, Object obj) {
        return (obj instanceof qxg) && i == ((qxg) obj).m4081unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4036equalsimpl0(int i, int i2) {
        return i == i2;
    }

    @bq7
    /* JADX INFO: renamed from: floorDiv-7apg3OU, reason: not valid java name */
    private static final int m4037floorDiv7apg3OU(int i, byte b2) {
        return Integer.divideUnsigned(i, m4029constructorimpl(b2 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: floorDiv-VKZWuLQ, reason: not valid java name */
    private static final long m4038floorDivVKZWuLQ(int i, long j) {
        return Long.divideUnsigned(iyg.m2347constructorimpl(((long) i) & 4294967295L), j);
    }

    @bq7
    /* JADX INFO: renamed from: floorDiv-WZ4Q5Ns, reason: not valid java name */
    private static final int m4039floorDivWZ4Q5Ns(int i, int i2) {
        return Integer.divideUnsigned(i, i2);
    }

    @bq7
    /* JADX INFO: renamed from: floorDiv-xj2QHRw, reason: not valid java name */
    private static final int m4040floorDivxj2QHRw(int i, short s) {
        return Integer.divideUnsigned(i, m4029constructorimpl(s & czg.d));
    }

    @o1d
    public static /* synthetic */ void getData$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4041hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @bq7
    /* JADX INFO: renamed from: inc-pVg5ArA, reason: not valid java name */
    private static final int m4042incpVg5ArA(int i) {
        return m4029constructorimpl(i + 1);
    }

    @bq7
    /* JADX INFO: renamed from: inv-pVg5ArA, reason: not valid java name */
    private static final int m4043invpVg5ArA(int i) {
        return m4029constructorimpl(~i);
    }

    @bq7
    /* JADX INFO: renamed from: minus-7apg3OU, reason: not valid java name */
    private static final int m4044minus7apg3OU(int i, byte b2) {
        return m4029constructorimpl(i - m4029constructorimpl(b2 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: minus-VKZWuLQ, reason: not valid java name */
    private static final long m4045minusVKZWuLQ(int i, long j) {
        return iyg.m2347constructorimpl(iyg.m2347constructorimpl(((long) i) & 4294967295L) - j);
    }

    @bq7
    /* JADX INFO: renamed from: minus-WZ4Q5Ns, reason: not valid java name */
    private static final int m4046minusWZ4Q5Ns(int i, int i2) {
        return m4029constructorimpl(i - i2);
    }

    @bq7
    /* JADX INFO: renamed from: minus-xj2QHRw, reason: not valid java name */
    private static final int m4047minusxj2QHRw(int i, short s) {
        return m4029constructorimpl(i - m4029constructorimpl(s & czg.d));
    }

    @bq7
    /* JADX INFO: renamed from: mod-7apg3OU, reason: not valid java name */
    private static final byte m4048mod7apg3OU(int i, byte b2) {
        return axg.m802constructorimpl((byte) Integer.remainderUnsigned(i, m4029constructorimpl(b2 & 255)));
    }

    @bq7
    /* JADX INFO: renamed from: mod-VKZWuLQ, reason: not valid java name */
    private static final long m4049modVKZWuLQ(int i, long j) {
        return Long.remainderUnsigned(iyg.m2347constructorimpl(((long) i) & 4294967295L), j);
    }

    @bq7
    /* JADX INFO: renamed from: mod-WZ4Q5Ns, reason: not valid java name */
    private static final int m4050modWZ4Q5Ns(int i, int i2) {
        return Integer.remainderUnsigned(i, i2);
    }

    @bq7
    /* JADX INFO: renamed from: mod-xj2QHRw, reason: not valid java name */
    private static final short m4051modxj2QHRw(int i, short s) {
        return czg.m1154constructorimpl((short) Integer.remainderUnsigned(i, m4029constructorimpl(s & czg.d)));
    }

    @bq7
    /* JADX INFO: renamed from: or-WZ4Q5Ns, reason: not valid java name */
    private static final int m4052orWZ4Q5Ns(int i, int i2) {
        return m4029constructorimpl(i | i2);
    }

    @bq7
    /* JADX INFO: renamed from: plus-7apg3OU, reason: not valid java name */
    private static final int m4053plus7apg3OU(int i, byte b2) {
        return m4029constructorimpl(i + m4029constructorimpl(b2 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: plus-VKZWuLQ, reason: not valid java name */
    private static final long m4054plusVKZWuLQ(int i, long j) {
        return iyg.m2347constructorimpl(iyg.m2347constructorimpl(((long) i) & 4294967295L) + j);
    }

    @bq7
    /* JADX INFO: renamed from: plus-WZ4Q5Ns, reason: not valid java name */
    private static final int m4055plusWZ4Q5Ns(int i, int i2) {
        return m4029constructorimpl(i + i2);
    }

    @bq7
    /* JADX INFO: renamed from: plus-xj2QHRw, reason: not valid java name */
    private static final int m4056plusxj2QHRw(int i, short s) {
        return m4029constructorimpl(i + m4029constructorimpl(s & czg.d));
    }

    @bq7
    /* JADX INFO: renamed from: rangeTo-WZ4Q5Ns, reason: not valid java name */
    private static final gyg m4057rangeToWZ4Q5Ns(int i, int i2) {
        return new gyg(i, i2, null);
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    /* JADX INFO: renamed from: rangeUntil-WZ4Q5Ns, reason: not valid java name */
    private static final gyg m4058rangeUntilWZ4Q5Ns(int i, int i2) {
        return zyg.m6384untilJ1ME1BU(i, i2);
    }

    @bq7
    /* JADX INFO: renamed from: rem-7apg3OU, reason: not valid java name */
    private static final int m4059rem7apg3OU(int i, byte b2) {
        return Integer.remainderUnsigned(i, m4029constructorimpl(b2 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: rem-VKZWuLQ, reason: not valid java name */
    private static final long m4060remVKZWuLQ(int i, long j) {
        return Long.remainderUnsigned(iyg.m2347constructorimpl(((long) i) & 4294967295L), j);
    }

    @bq7
    /* JADX INFO: renamed from: rem-WZ4Q5Ns, reason: not valid java name */
    private static final int m4061remWZ4Q5Ns(int i, int i2) {
        return b4h.m869uintRemainderJ1ME1BU(i, i2);
    }

    @bq7
    /* JADX INFO: renamed from: rem-xj2QHRw, reason: not valid java name */
    private static final int m4062remxj2QHRw(int i, short s) {
        return Integer.remainderUnsigned(i, m4029constructorimpl(s & czg.d));
    }

    @bq7
    /* JADX INFO: renamed from: shl-pVg5ArA, reason: not valid java name */
    private static final int m4063shlpVg5ArA(int i, int i2) {
        return m4029constructorimpl(i << i2);
    }

    @bq7
    /* JADX INFO: renamed from: shr-pVg5ArA, reason: not valid java name */
    private static final int m4064shrpVg5ArA(int i, int i2) {
        return m4029constructorimpl(i >>> i2);
    }

    @bq7
    /* JADX INFO: renamed from: times-7apg3OU, reason: not valid java name */
    private static final int m4065times7apg3OU(int i, byte b2) {
        return m4029constructorimpl(i * m4029constructorimpl(b2 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: times-VKZWuLQ, reason: not valid java name */
    private static final long m4066timesVKZWuLQ(int i, long j) {
        return iyg.m2347constructorimpl(iyg.m2347constructorimpl(((long) i) & 4294967295L) * j);
    }

    @bq7
    /* JADX INFO: renamed from: times-WZ4Q5Ns, reason: not valid java name */
    private static final int m4067timesWZ4Q5Ns(int i, int i2) {
        return m4029constructorimpl(i * i2);
    }

    @bq7
    /* JADX INFO: renamed from: times-xj2QHRw, reason: not valid java name */
    private static final int m4068timesxj2QHRw(int i, short s) {
        return m4029constructorimpl(i * m4029constructorimpl(s & czg.d));
    }

    @bq7
    /* JADX INFO: renamed from: toByte-impl, reason: not valid java name */
    private static final byte m4069toByteimpl(int i) {
        return (byte) i;
    }

    @bq7
    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    private static final double m4070toDoubleimpl(int i) {
        return b4h.uintToDouble(i);
    }

    @bq7
    /* JADX INFO: renamed from: toFloat-impl, reason: not valid java name */
    private static final float m4071toFloatimpl(int i) {
        return (float) b4h.uintToDouble(i);
    }

    @bq7
    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    private static final int m4072toIntimpl(int i) {
        return i;
    }

    @bq7
    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    private static final long m4073toLongimpl(int i) {
        return ((long) i) & 4294967295L;
    }

    @bq7
    /* JADX INFO: renamed from: toShort-impl, reason: not valid java name */
    private static final short m4074toShortimpl(int i) {
        return (short) i;
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4075toStringimpl(int i) {
        return String.valueOf(((long) i) & 4294967295L);
    }

    @bq7
    /* JADX INFO: renamed from: toUByte-w2LRezQ, reason: not valid java name */
    private static final byte m4076toUBytew2LRezQ(int i) {
        return axg.m802constructorimpl((byte) i);
    }

    @bq7
    /* JADX INFO: renamed from: toUInt-pVg5ArA, reason: not valid java name */
    private static final int m4077toUIntpVg5ArA(int i) {
        return i;
    }

    @bq7
    /* JADX INFO: renamed from: toULong-s-VKNKU, reason: not valid java name */
    private static final long m4078toULongsVKNKU(int i) {
        return iyg.m2347constructorimpl(((long) i) & 4294967295L);
    }

    @bq7
    /* JADX INFO: renamed from: toUShort-Mh2AYeg, reason: not valid java name */
    private static final short m4079toUShortMh2AYeg(int i) {
        return czg.m1154constructorimpl((short) i);
    }

    @bq7
    /* JADX INFO: renamed from: xor-WZ4Q5Ns, reason: not valid java name */
    private static final int m4080xorWZ4Q5Ns(int i, int i2) {
        return m4029constructorimpl(i ^ i2);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(qxg qxgVar) {
        return b4h.uintCompare(m4081unboximpl(), qxgVar.m4081unboximpl());
    }

    public boolean equals(Object obj) {
        return m4035equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m4041hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m4075toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m4081unboximpl() {
        return this.a;
    }

    @bq7
    /* JADX INFO: renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    private static int m4027compareToWZ4Q5Ns(int i, int i2) {
        return b4h.uintCompare(i, i2);
    }
}
