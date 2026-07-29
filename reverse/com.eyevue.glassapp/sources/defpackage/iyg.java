package defpackage;

import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes7.dex */
@db8
@noh(markerClass = {s65.class})
@nxe(version = "1.5")
public final class iyg implements Comparable<iyg> {

    @dza
    public static final a b = new a(null);
    public static final long c = 0;
    public static final long d = -1;
    public static final int e = 8;
    public static final int f = 64;
    public final long a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    @j08
    @o1d
    private /* synthetic */ iyg(long j) {
        this.a = j;
    }

    @bq7
    /* JADX INFO: renamed from: and-VKZWuLQ, reason: not valid java name */
    private static final long m2340andVKZWuLQ(long j, long j2) {
        return m2347constructorimpl(j & j2);
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ iyg m2341boximpl(long j) {
        return new iyg(j);
    }

    @bq7
    /* JADX INFO: renamed from: compareTo-7apg3OU, reason: not valid java name */
    private static final int m2342compareTo7apg3OU(long j, byte b2) {
        return Long.compareUnsigned(j, m2347constructorimpl(((long) b2) & 255));
    }

    @bq7
    /* JADX INFO: renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    private int m2343compareToVKZWuLQ(long j) {
        return b4h.ulongCompare(m2399unboximpl(), j);
    }

    @bq7
    /* JADX INFO: renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    private static final int m2345compareToWZ4Q5Ns(long j, int i) {
        return Long.compareUnsigned(j, m2347constructorimpl(((long) i) & 4294967295L));
    }

    @bq7
    /* JADX INFO: renamed from: compareTo-xj2QHRw, reason: not valid java name */
    private static final int m2346compareToxj2QHRw(long j, short s) {
        return Long.compareUnsigned(j, m2347constructorimpl(((long) s) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    @j08
    @o1d
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2347constructorimpl(long j) {
        return j;
    }

    @bq7
    /* JADX INFO: renamed from: dec-s-VKNKU, reason: not valid java name */
    private static final long m2348decsVKNKU(long j) {
        return m2347constructorimpl(j - 1);
    }

    @bq7
    /* JADX INFO: renamed from: div-7apg3OU, reason: not valid java name */
    private static final long m2349div7apg3OU(long j, byte b2) {
        return Long.divideUnsigned(j, m2347constructorimpl(((long) b2) & 255));
    }

    @bq7
    /* JADX INFO: renamed from: div-VKZWuLQ, reason: not valid java name */
    private static final long m2350divVKZWuLQ(long j, long j2) {
        return b4h.m870ulongDivideeb3DHEI(j, j2);
    }

    @bq7
    /* JADX INFO: renamed from: div-WZ4Q5Ns, reason: not valid java name */
    private static final long m2351divWZ4Q5Ns(long j, int i) {
        return Long.divideUnsigned(j, m2347constructorimpl(((long) i) & 4294967295L));
    }

    @bq7
    /* JADX INFO: renamed from: div-xj2QHRw, reason: not valid java name */
    private static final long m2352divxj2QHRw(long j, short s) {
        return Long.divideUnsigned(j, m2347constructorimpl(((long) s) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2353equalsimpl(long j, Object obj) {
        return (obj instanceof iyg) && j == ((iyg) obj).m2399unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2354equalsimpl0(long j, long j2) {
        return j == j2;
    }

    @bq7
    /* JADX INFO: renamed from: floorDiv-7apg3OU, reason: not valid java name */
    private static final long m2355floorDiv7apg3OU(long j, byte b2) {
        return Long.divideUnsigned(j, m2347constructorimpl(((long) b2) & 255));
    }

    @bq7
    /* JADX INFO: renamed from: floorDiv-VKZWuLQ, reason: not valid java name */
    private static final long m2356floorDivVKZWuLQ(long j, long j2) {
        return Long.divideUnsigned(j, j2);
    }

    @bq7
    /* JADX INFO: renamed from: floorDiv-WZ4Q5Ns, reason: not valid java name */
    private static final long m2357floorDivWZ4Q5Ns(long j, int i) {
        return Long.divideUnsigned(j, m2347constructorimpl(((long) i) & 4294967295L));
    }

    @bq7
    /* JADX INFO: renamed from: floorDiv-xj2QHRw, reason: not valid java name */
    private static final long m2358floorDivxj2QHRw(long j, short s) {
        return Long.divideUnsigned(j, m2347constructorimpl(((long) s) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    @o1d
    public static /* synthetic */ void getData$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2359hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    @bq7
    /* JADX INFO: renamed from: inc-s-VKNKU, reason: not valid java name */
    private static final long m2360incsVKNKU(long j) {
        return m2347constructorimpl(j + 1);
    }

    @bq7
    /* JADX INFO: renamed from: inv-s-VKNKU, reason: not valid java name */
    private static final long m2361invsVKNKU(long j) {
        return m2347constructorimpl(~j);
    }

    @bq7
    /* JADX INFO: renamed from: minus-7apg3OU, reason: not valid java name */
    private static final long m2362minus7apg3OU(long j, byte b2) {
        return m2347constructorimpl(j - m2347constructorimpl(((long) b2) & 255));
    }

    @bq7
    /* JADX INFO: renamed from: minus-VKZWuLQ, reason: not valid java name */
    private static final long m2363minusVKZWuLQ(long j, long j2) {
        return m2347constructorimpl(j - j2);
    }

    @bq7
    /* JADX INFO: renamed from: minus-WZ4Q5Ns, reason: not valid java name */
    private static final long m2364minusWZ4Q5Ns(long j, int i) {
        return m2347constructorimpl(j - m2347constructorimpl(((long) i) & 4294967295L));
    }

    @bq7
    /* JADX INFO: renamed from: minus-xj2QHRw, reason: not valid java name */
    private static final long m2365minusxj2QHRw(long j, short s) {
        return m2347constructorimpl(j - m2347constructorimpl(((long) s) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    @bq7
    /* JADX INFO: renamed from: mod-7apg3OU, reason: not valid java name */
    private static final byte m2366mod7apg3OU(long j, byte b2) {
        return axg.m802constructorimpl((byte) Long.remainderUnsigned(j, m2347constructorimpl(((long) b2) & 255)));
    }

    @bq7
    /* JADX INFO: renamed from: mod-VKZWuLQ, reason: not valid java name */
    private static final long m2367modVKZWuLQ(long j, long j2) {
        return Long.remainderUnsigned(j, j2);
    }

    @bq7
    /* JADX INFO: renamed from: mod-WZ4Q5Ns, reason: not valid java name */
    private static final int m2368modWZ4Q5Ns(long j, int i) {
        return qxg.m4029constructorimpl((int) Long.remainderUnsigned(j, m2347constructorimpl(((long) i) & 4294967295L)));
    }

    @bq7
    /* JADX INFO: renamed from: mod-xj2QHRw, reason: not valid java name */
    private static final short m2369modxj2QHRw(long j, short s) {
        return czg.m1154constructorimpl((short) Long.remainderUnsigned(j, m2347constructorimpl(((long) s) & WebSocketProtocol.PAYLOAD_SHORT_MAX)));
    }

    @bq7
    /* JADX INFO: renamed from: or-VKZWuLQ, reason: not valid java name */
    private static final long m2370orVKZWuLQ(long j, long j2) {
        return m2347constructorimpl(j | j2);
    }

    @bq7
    /* JADX INFO: renamed from: plus-7apg3OU, reason: not valid java name */
    private static final long m2371plus7apg3OU(long j, byte b2) {
        return m2347constructorimpl(j + m2347constructorimpl(((long) b2) & 255));
    }

    @bq7
    /* JADX INFO: renamed from: plus-VKZWuLQ, reason: not valid java name */
    private static final long m2372plusVKZWuLQ(long j, long j2) {
        return m2347constructorimpl(j + j2);
    }

    @bq7
    /* JADX INFO: renamed from: plus-WZ4Q5Ns, reason: not valid java name */
    private static final long m2373plusWZ4Q5Ns(long j, int i) {
        return m2347constructorimpl(j + m2347constructorimpl(((long) i) & 4294967295L));
    }

    @bq7
    /* JADX INFO: renamed from: plus-xj2QHRw, reason: not valid java name */
    private static final long m2374plusxj2QHRw(long j, short s) {
        return m2347constructorimpl(j + m2347constructorimpl(((long) s) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    @bq7
    /* JADX INFO: renamed from: rangeTo-VKZWuLQ, reason: not valid java name */
    private static final qyg m2375rangeToVKZWuLQ(long j, long j2) {
        return new qyg(j, j2, null);
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    /* JADX INFO: renamed from: rangeUntil-VKZWuLQ, reason: not valid java name */
    private static final qyg m2376rangeUntilVKZWuLQ(long j, long j2) {
        return zyg.m6386untileb3DHEI(j, j2);
    }

    @bq7
    /* JADX INFO: renamed from: rem-7apg3OU, reason: not valid java name */
    private static final long m2377rem7apg3OU(long j, byte b2) {
        return Long.remainderUnsigned(j, m2347constructorimpl(((long) b2) & 255));
    }

    @bq7
    /* JADX INFO: renamed from: rem-VKZWuLQ, reason: not valid java name */
    private static final long m2378remVKZWuLQ(long j, long j2) {
        return b4h.m871ulongRemaindereb3DHEI(j, j2);
    }

    @bq7
    /* JADX INFO: renamed from: rem-WZ4Q5Ns, reason: not valid java name */
    private static final long m2379remWZ4Q5Ns(long j, int i) {
        return Long.remainderUnsigned(j, m2347constructorimpl(((long) i) & 4294967295L));
    }

    @bq7
    /* JADX INFO: renamed from: rem-xj2QHRw, reason: not valid java name */
    private static final long m2380remxj2QHRw(long j, short s) {
        return Long.remainderUnsigned(j, m2347constructorimpl(((long) s) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    @bq7
    /* JADX INFO: renamed from: shl-s-VKNKU, reason: not valid java name */
    private static final long m2381shlsVKNKU(long j, int i) {
        return m2347constructorimpl(j << i);
    }

    @bq7
    /* JADX INFO: renamed from: shr-s-VKNKU, reason: not valid java name */
    private static final long m2382shrsVKNKU(long j, int i) {
        return m2347constructorimpl(j >>> i);
    }

    @bq7
    /* JADX INFO: renamed from: times-7apg3OU, reason: not valid java name */
    private static final long m2383times7apg3OU(long j, byte b2) {
        return m2347constructorimpl(j * m2347constructorimpl(((long) b2) & 255));
    }

    @bq7
    /* JADX INFO: renamed from: times-VKZWuLQ, reason: not valid java name */
    private static final long m2384timesVKZWuLQ(long j, long j2) {
        return m2347constructorimpl(j * j2);
    }

    @bq7
    /* JADX INFO: renamed from: times-WZ4Q5Ns, reason: not valid java name */
    private static final long m2385timesWZ4Q5Ns(long j, int i) {
        return m2347constructorimpl(j * m2347constructorimpl(((long) i) & 4294967295L));
    }

    @bq7
    /* JADX INFO: renamed from: times-xj2QHRw, reason: not valid java name */
    private static final long m2386timesxj2QHRw(long j, short s) {
        return m2347constructorimpl(j * m2347constructorimpl(((long) s) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    @bq7
    /* JADX INFO: renamed from: toByte-impl, reason: not valid java name */
    private static final byte m2387toByteimpl(long j) {
        return (byte) j;
    }

    @bq7
    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    private static final double m2388toDoubleimpl(long j) {
        return b4h.ulongToDouble(j);
    }

    @bq7
    /* JADX INFO: renamed from: toFloat-impl, reason: not valid java name */
    private static final float m2389toFloatimpl(long j) {
        return (float) b4h.ulongToDouble(j);
    }

    @bq7
    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    private static final int m2390toIntimpl(long j) {
        return (int) j;
    }

    @bq7
    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    private static final long m2391toLongimpl(long j) {
        return j;
    }

    @bq7
    /* JADX INFO: renamed from: toShort-impl, reason: not valid java name */
    private static final short m2392toShortimpl(long j) {
        return (short) j;
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2393toStringimpl(long j) {
        return b4h.ulongToString(j, 10);
    }

    @bq7
    /* JADX INFO: renamed from: toUByte-w2LRezQ, reason: not valid java name */
    private static final byte m2394toUBytew2LRezQ(long j) {
        return axg.m802constructorimpl((byte) j);
    }

    @bq7
    /* JADX INFO: renamed from: toUInt-pVg5ArA, reason: not valid java name */
    private static final int m2395toUIntpVg5ArA(long j) {
        return qxg.m4029constructorimpl((int) j);
    }

    @bq7
    /* JADX INFO: renamed from: toULong-s-VKNKU, reason: not valid java name */
    private static final long m2396toULongsVKNKU(long j) {
        return j;
    }

    @bq7
    /* JADX INFO: renamed from: toUShort-Mh2AYeg, reason: not valid java name */
    private static final short m2397toUShortMh2AYeg(long j) {
        return czg.m1154constructorimpl((short) j);
    }

    @bq7
    /* JADX INFO: renamed from: xor-VKZWuLQ, reason: not valid java name */
    private static final long m2398xorVKZWuLQ(long j, long j2) {
        return m2347constructorimpl(j ^ j2);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(iyg iygVar) {
        return b4h.ulongCompare(m2399unboximpl(), iygVar.m2399unboximpl());
    }

    public boolean equals(Object obj) {
        return m2353equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m2359hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m2393toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m2399unboximpl() {
        return this.a;
    }

    @bq7
    /* JADX INFO: renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    private static int m2344compareToVKZWuLQ(long j, long j2) {
        return b4h.ulongCompare(j, j2);
    }
}
