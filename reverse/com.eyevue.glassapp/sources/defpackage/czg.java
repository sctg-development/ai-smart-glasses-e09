package defpackage;

import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes7.dex */
@db8
@noh(markerClass = {s65.class})
@nxe(version = "1.5")
public final class czg implements Comparable<czg> {

    @dza
    public static final a b = new a(null);
    public static final short c = 0;
    public static final short d = -1;
    public static final int e = 2;
    public static final int f = 16;
    public final short a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    @j08
    @o1d
    private /* synthetic */ czg(short s) {
        this.a = s;
    }

    @bq7
    /* JADX INFO: renamed from: and-xj2QHRw, reason: not valid java name */
    private static final short m1147andxj2QHRw(short s, short s2) {
        return m1154constructorimpl((short) (s & s2));
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ czg m1148boximpl(short s) {
        return new czg(s);
    }

    @bq7
    /* JADX INFO: renamed from: compareTo-7apg3OU, reason: not valid java name */
    private static final int m1149compareTo7apg3OU(short s, byte b2) {
        return t08.compare(s & d, b2 & 255);
    }

    @bq7
    /* JADX INFO: renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    private static final int m1150compareToVKZWuLQ(short s, long j) {
        return Long.compareUnsigned(iyg.m2347constructorimpl(((long) s) & WebSocketProtocol.PAYLOAD_SHORT_MAX), j);
    }

    @bq7
    /* JADX INFO: renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    private static final int m1151compareToWZ4Q5Ns(short s, int i) {
        return Integer.compareUnsigned(qxg.m4029constructorimpl(s & d), i);
    }

    @bq7
    /* JADX INFO: renamed from: compareTo-xj2QHRw, reason: not valid java name */
    private int m1152compareToxj2QHRw(short s) {
        return t08.compare(m1204unboximpl() & d, s & d);
    }

    @j08
    @o1d
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static short m1154constructorimpl(short s) {
        return s;
    }

    @bq7
    /* JADX INFO: renamed from: dec-Mh2AYeg, reason: not valid java name */
    private static final short m1155decMh2AYeg(short s) {
        return m1154constructorimpl((short) (s - 1));
    }

    @bq7
    /* JADX INFO: renamed from: div-7apg3OU, reason: not valid java name */
    private static final int m1156div7apg3OU(short s, byte b2) {
        return Integer.divideUnsigned(qxg.m4029constructorimpl(s & d), qxg.m4029constructorimpl(b2 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: div-VKZWuLQ, reason: not valid java name */
    private static final long m1157divVKZWuLQ(short s, long j) {
        return Long.divideUnsigned(iyg.m2347constructorimpl(((long) s) & WebSocketProtocol.PAYLOAD_SHORT_MAX), j);
    }

    @bq7
    /* JADX INFO: renamed from: div-WZ4Q5Ns, reason: not valid java name */
    private static final int m1158divWZ4Q5Ns(short s, int i) {
        return Integer.divideUnsigned(qxg.m4029constructorimpl(s & d), i);
    }

    @bq7
    /* JADX INFO: renamed from: div-xj2QHRw, reason: not valid java name */
    private static final int m1159divxj2QHRw(short s, short s2) {
        return Integer.divideUnsigned(qxg.m4029constructorimpl(s & d), qxg.m4029constructorimpl(s2 & d));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1160equalsimpl(short s, Object obj) {
        return (obj instanceof czg) && s == ((czg) obj).m1204unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1161equalsimpl0(short s, short s2) {
        return s == s2;
    }

    @bq7
    /* JADX INFO: renamed from: floorDiv-7apg3OU, reason: not valid java name */
    private static final int m1162floorDiv7apg3OU(short s, byte b2) {
        return Integer.divideUnsigned(qxg.m4029constructorimpl(s & d), qxg.m4029constructorimpl(b2 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: floorDiv-VKZWuLQ, reason: not valid java name */
    private static final long m1163floorDivVKZWuLQ(short s, long j) {
        return Long.divideUnsigned(iyg.m2347constructorimpl(((long) s) & WebSocketProtocol.PAYLOAD_SHORT_MAX), j);
    }

    @bq7
    /* JADX INFO: renamed from: floorDiv-WZ4Q5Ns, reason: not valid java name */
    private static final int m1164floorDivWZ4Q5Ns(short s, int i) {
        return Integer.divideUnsigned(qxg.m4029constructorimpl(s & d), i);
    }

    @bq7
    /* JADX INFO: renamed from: floorDiv-xj2QHRw, reason: not valid java name */
    private static final int m1165floorDivxj2QHRw(short s, short s2) {
        return Integer.divideUnsigned(qxg.m4029constructorimpl(s & d), qxg.m4029constructorimpl(s2 & d));
    }

    @o1d
    public static /* synthetic */ void getData$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1166hashCodeimpl(short s) {
        return Short.hashCode(s);
    }

    @bq7
    /* JADX INFO: renamed from: inc-Mh2AYeg, reason: not valid java name */
    private static final short m1167incMh2AYeg(short s) {
        return m1154constructorimpl((short) (s + 1));
    }

    @bq7
    /* JADX INFO: renamed from: inv-Mh2AYeg, reason: not valid java name */
    private static final short m1168invMh2AYeg(short s) {
        return m1154constructorimpl((short) (~s));
    }

    @bq7
    /* JADX INFO: renamed from: minus-7apg3OU, reason: not valid java name */
    private static final int m1169minus7apg3OU(short s, byte b2) {
        return qxg.m4029constructorimpl(qxg.m4029constructorimpl(s & d) - qxg.m4029constructorimpl(b2 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: minus-VKZWuLQ, reason: not valid java name */
    private static final long m1170minusVKZWuLQ(short s, long j) {
        return iyg.m2347constructorimpl(iyg.m2347constructorimpl(((long) s) & WebSocketProtocol.PAYLOAD_SHORT_MAX) - j);
    }

    @bq7
    /* JADX INFO: renamed from: minus-WZ4Q5Ns, reason: not valid java name */
    private static final int m1171minusWZ4Q5Ns(short s, int i) {
        return qxg.m4029constructorimpl(qxg.m4029constructorimpl(s & d) - i);
    }

    @bq7
    /* JADX INFO: renamed from: minus-xj2QHRw, reason: not valid java name */
    private static final int m1172minusxj2QHRw(short s, short s2) {
        return qxg.m4029constructorimpl(qxg.m4029constructorimpl(s & d) - qxg.m4029constructorimpl(s2 & d));
    }

    @bq7
    /* JADX INFO: renamed from: mod-7apg3OU, reason: not valid java name */
    private static final byte m1173mod7apg3OU(short s, byte b2) {
        return axg.m802constructorimpl((byte) Integer.remainderUnsigned(qxg.m4029constructorimpl(s & d), qxg.m4029constructorimpl(b2 & 255)));
    }

    @bq7
    /* JADX INFO: renamed from: mod-VKZWuLQ, reason: not valid java name */
    private static final long m1174modVKZWuLQ(short s, long j) {
        return Long.remainderUnsigned(iyg.m2347constructorimpl(((long) s) & WebSocketProtocol.PAYLOAD_SHORT_MAX), j);
    }

    @bq7
    /* JADX INFO: renamed from: mod-WZ4Q5Ns, reason: not valid java name */
    private static final int m1175modWZ4Q5Ns(short s, int i) {
        return Integer.remainderUnsigned(qxg.m4029constructorimpl(s & d), i);
    }

    @bq7
    /* JADX INFO: renamed from: mod-xj2QHRw, reason: not valid java name */
    private static final short m1176modxj2QHRw(short s, short s2) {
        return m1154constructorimpl((short) Integer.remainderUnsigned(qxg.m4029constructorimpl(s & d), qxg.m4029constructorimpl(s2 & d)));
    }

    @bq7
    /* JADX INFO: renamed from: or-xj2QHRw, reason: not valid java name */
    private static final short m1177orxj2QHRw(short s, short s2) {
        return m1154constructorimpl((short) (s | s2));
    }

    @bq7
    /* JADX INFO: renamed from: plus-7apg3OU, reason: not valid java name */
    private static final int m1178plus7apg3OU(short s, byte b2) {
        return qxg.m4029constructorimpl(qxg.m4029constructorimpl(s & d) + qxg.m4029constructorimpl(b2 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: plus-VKZWuLQ, reason: not valid java name */
    private static final long m1179plusVKZWuLQ(short s, long j) {
        return iyg.m2347constructorimpl(iyg.m2347constructorimpl(((long) s) & WebSocketProtocol.PAYLOAD_SHORT_MAX) + j);
    }

    @bq7
    /* JADX INFO: renamed from: plus-WZ4Q5Ns, reason: not valid java name */
    private static final int m1180plusWZ4Q5Ns(short s, int i) {
        return qxg.m4029constructorimpl(qxg.m4029constructorimpl(s & d) + i);
    }

    @bq7
    /* JADX INFO: renamed from: plus-xj2QHRw, reason: not valid java name */
    private static final int m1181plusxj2QHRw(short s, short s2) {
        return qxg.m4029constructorimpl(qxg.m4029constructorimpl(s & d) + qxg.m4029constructorimpl(s2 & d));
    }

    @bq7
    /* JADX INFO: renamed from: rangeTo-xj2QHRw, reason: not valid java name */
    private static final gyg m1182rangeToxj2QHRw(short s, short s2) {
        return new gyg(qxg.m4029constructorimpl(s & d), qxg.m4029constructorimpl(s2 & d), null);
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    /* JADX INFO: renamed from: rangeUntil-xj2QHRw, reason: not valid java name */
    private static final gyg m1183rangeUntilxj2QHRw(short s, short s2) {
        return zyg.m6384untilJ1ME1BU(qxg.m4029constructorimpl(s & d), qxg.m4029constructorimpl(s2 & d));
    }

    @bq7
    /* JADX INFO: renamed from: rem-7apg3OU, reason: not valid java name */
    private static final int m1184rem7apg3OU(short s, byte b2) {
        return Integer.remainderUnsigned(qxg.m4029constructorimpl(s & d), qxg.m4029constructorimpl(b2 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: rem-VKZWuLQ, reason: not valid java name */
    private static final long m1185remVKZWuLQ(short s, long j) {
        return Long.remainderUnsigned(iyg.m2347constructorimpl(((long) s) & WebSocketProtocol.PAYLOAD_SHORT_MAX), j);
    }

    @bq7
    /* JADX INFO: renamed from: rem-WZ4Q5Ns, reason: not valid java name */
    private static final int m1186remWZ4Q5Ns(short s, int i) {
        return Integer.remainderUnsigned(qxg.m4029constructorimpl(s & d), i);
    }

    @bq7
    /* JADX INFO: renamed from: rem-xj2QHRw, reason: not valid java name */
    private static final int m1187remxj2QHRw(short s, short s2) {
        return Integer.remainderUnsigned(qxg.m4029constructorimpl(s & d), qxg.m4029constructorimpl(s2 & d));
    }

    @bq7
    /* JADX INFO: renamed from: times-7apg3OU, reason: not valid java name */
    private static final int m1188times7apg3OU(short s, byte b2) {
        return qxg.m4029constructorimpl(qxg.m4029constructorimpl(s & d) * qxg.m4029constructorimpl(b2 & 255));
    }

    @bq7
    /* JADX INFO: renamed from: times-VKZWuLQ, reason: not valid java name */
    private static final long m1189timesVKZWuLQ(short s, long j) {
        return iyg.m2347constructorimpl(iyg.m2347constructorimpl(((long) s) & WebSocketProtocol.PAYLOAD_SHORT_MAX) * j);
    }

    @bq7
    /* JADX INFO: renamed from: times-WZ4Q5Ns, reason: not valid java name */
    private static final int m1190timesWZ4Q5Ns(short s, int i) {
        return qxg.m4029constructorimpl(qxg.m4029constructorimpl(s & d) * i);
    }

    @bq7
    /* JADX INFO: renamed from: times-xj2QHRw, reason: not valid java name */
    private static final int m1191timesxj2QHRw(short s, short s2) {
        return qxg.m4029constructorimpl(qxg.m4029constructorimpl(s & d) * qxg.m4029constructorimpl(s2 & d));
    }

    @bq7
    /* JADX INFO: renamed from: toByte-impl, reason: not valid java name */
    private static final byte m1192toByteimpl(short s) {
        return (byte) s;
    }

    @bq7
    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    private static final double m1193toDoubleimpl(short s) {
        return b4h.uintToDouble(s & d);
    }

    @bq7
    /* JADX INFO: renamed from: toFloat-impl, reason: not valid java name */
    private static final float m1194toFloatimpl(short s) {
        return (float) b4h.uintToDouble(s & d);
    }

    @bq7
    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    private static final int m1195toIntimpl(short s) {
        return s & d;
    }

    @bq7
    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    private static final long m1196toLongimpl(short s) {
        return ((long) s) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
    }

    @bq7
    /* JADX INFO: renamed from: toShort-impl, reason: not valid java name */
    private static final short m1197toShortimpl(short s) {
        return s;
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1198toStringimpl(short s) {
        return String.valueOf(s & d);
    }

    @bq7
    /* JADX INFO: renamed from: toUByte-w2LRezQ, reason: not valid java name */
    private static final byte m1199toUBytew2LRezQ(short s) {
        return axg.m802constructorimpl((byte) s);
    }

    @bq7
    /* JADX INFO: renamed from: toUInt-pVg5ArA, reason: not valid java name */
    private static final int m1200toUIntpVg5ArA(short s) {
        return qxg.m4029constructorimpl(s & d);
    }

    @bq7
    /* JADX INFO: renamed from: toULong-s-VKNKU, reason: not valid java name */
    private static final long m1201toULongsVKNKU(short s) {
        return iyg.m2347constructorimpl(((long) s) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
    }

    @bq7
    /* JADX INFO: renamed from: toUShort-Mh2AYeg, reason: not valid java name */
    private static final short m1202toUShortMh2AYeg(short s) {
        return s;
    }

    @bq7
    /* JADX INFO: renamed from: xor-xj2QHRw, reason: not valid java name */
    private static final short m1203xorxj2QHRw(short s, short s2) {
        return m1154constructorimpl((short) (s ^ s2));
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(czg czgVar) {
        return t08.compare(m1204unboximpl() & d, czgVar.m1204unboximpl() & d);
    }

    public boolean equals(Object obj) {
        return m1160equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m1166hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m1198toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ short m1204unboximpl() {
        return this.a;
    }

    @bq7
    /* JADX INFO: renamed from: compareTo-xj2QHRw, reason: not valid java name */
    private static int m1153compareToxj2QHRw(short s, short s2) {
        return t08.compare(s & d, s2 & d);
    }
}
