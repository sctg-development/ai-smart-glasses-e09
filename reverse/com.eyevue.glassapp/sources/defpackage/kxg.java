package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class kxg {
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: maxOf-5PvTz6A, reason: not valid java name */
    public static final short m3014maxOf5PvTz6A(short s, short s2) {
        return t08.compare(s & czg.d, 65535 & s2) >= 0 ? s : s2;
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: maxOf-J1ME1BU, reason: not valid java name */
    public static int m3015maxOfJ1ME1BU(int i, int i2) {
        return Integer.compareUnsigned(i, i2) >= 0 ? i : i2;
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: maxOf-Kr8caGY, reason: not valid java name */
    public static final byte m3016maxOfKr8caGY(byte b, byte b2) {
        return t08.compare(b & 255, b2 & 255) >= 0 ? b : b2;
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf-Md2H83M, reason: not valid java name */
    public static final int m3017maxOfMd2H83M(int i, @dza int... iArr) {
        t08.checkNotNullParameter(iArr, "other");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i2 = 0; i2 < iM6345getSizeimpl; i2++) {
            i = m3015maxOfJ1ME1BU(i, zxg.m6344getpVg5ArA(iArr, i2));
        }
        return i;
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf-R03FKyM, reason: not valid java name */
    public static final long m3018maxOfR03FKyM(long j, @dza long... jArr) {
        t08.checkNotNullParameter(jArr, "other");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            j = m3023maxOfeb3DHEI(j, jyg.m2515getsVKNKU(jArr, i));
        }
        return j;
    }

    @bq7
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: maxOf-VKSA0NQ, reason: not valid java name */
    private static final short m3019maxOfVKSA0NQ(short s, short s2, short s3) {
        return m3014maxOf5PvTz6A(s, m3014maxOf5PvTz6A(s2, s3));
    }

    @bq7
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: maxOf-WZ9TVnA, reason: not valid java name */
    private static final int m3020maxOfWZ9TVnA(int i, int i2, int i3) {
        return m3015maxOfJ1ME1BU(i, m3015maxOfJ1ME1BU(i2, i3));
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf-Wr6uiD8, reason: not valid java name */
    public static final byte m3021maxOfWr6uiD8(byte b, @dza byte... bArr) {
        t08.checkNotNullParameter(bArr, "other");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            b = m3016maxOfKr8caGY(b, bxg.m959getw2LRezQ(bArr, i));
        }
        return b;
    }

    @bq7
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: maxOf-b33U2AM, reason: not valid java name */
    private static final byte m3022maxOfb33U2AM(byte b, byte b2, byte b3) {
        return m3016maxOfKr8caGY(b, m3016maxOfKr8caGY(b2, b3));
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: maxOf-eb3DHEI, reason: not valid java name */
    public static long m3023maxOfeb3DHEI(long j, long j2) {
        return Long.compareUnsigned(j, j2) >= 0 ? j : j2;
    }

    @bq7
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: maxOf-sambcqE, reason: not valid java name */
    private static final long m3024maxOfsambcqE(long j, long j2, long j3) {
        return m3023maxOfeb3DHEI(j, m3023maxOfeb3DHEI(j2, j3));
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf-t1qELG4, reason: not valid java name */
    public static final short m3025maxOft1qELG4(short s, @dza short... sArr) {
        t08.checkNotNullParameter(sArr, "other");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            s = m3014maxOf5PvTz6A(s, dzg.m1506getMh2AYeg(sArr, i));
        }
        return s;
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: minOf-5PvTz6A, reason: not valid java name */
    public static final short m3026minOf5PvTz6A(short s, short s2) {
        return t08.compare(s & czg.d, 65535 & s2) <= 0 ? s : s2;
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: minOf-J1ME1BU, reason: not valid java name */
    public static int m3027minOfJ1ME1BU(int i, int i2) {
        return Integer.compareUnsigned(i, i2) <= 0 ? i : i2;
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: minOf-Kr8caGY, reason: not valid java name */
    public static final byte m3028minOfKr8caGY(byte b, byte b2) {
        return t08.compare(b & 255, b2 & 255) <= 0 ? b : b2;
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf-Md2H83M, reason: not valid java name */
    public static final int m3029minOfMd2H83M(int i, @dza int... iArr) {
        t08.checkNotNullParameter(iArr, "other");
        int iM6345getSizeimpl = zxg.m6345getSizeimpl(iArr);
        for (int i2 = 0; i2 < iM6345getSizeimpl; i2++) {
            i = m3027minOfJ1ME1BU(i, zxg.m6344getpVg5ArA(iArr, i2));
        }
        return i;
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf-R03FKyM, reason: not valid java name */
    public static final long m3030minOfR03FKyM(long j, @dza long... jArr) {
        t08.checkNotNullParameter(jArr, "other");
        int iM2516getSizeimpl = jyg.m2516getSizeimpl(jArr);
        for (int i = 0; i < iM2516getSizeimpl; i++) {
            j = m3035minOfeb3DHEI(j, jyg.m2515getsVKNKU(jArr, i));
        }
        return j;
    }

    @bq7
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: minOf-VKSA0NQ, reason: not valid java name */
    private static final short m3031minOfVKSA0NQ(short s, short s2, short s3) {
        return m3026minOf5PvTz6A(s, m3026minOf5PvTz6A(s2, s3));
    }

    @bq7
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: minOf-WZ9TVnA, reason: not valid java name */
    private static final int m3032minOfWZ9TVnA(int i, int i2, int i3) {
        return m3027minOfJ1ME1BU(i, m3027minOfJ1ME1BU(i2, i3));
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf-Wr6uiD8, reason: not valid java name */
    public static final byte m3033minOfWr6uiD8(byte b, @dza byte... bArr) {
        t08.checkNotNullParameter(bArr, "other");
        int iM960getSizeimpl = bxg.m960getSizeimpl(bArr);
        for (int i = 0; i < iM960getSizeimpl; i++) {
            b = m3028minOfKr8caGY(b, bxg.m959getw2LRezQ(bArr, i));
        }
        return b;
    }

    @bq7
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: minOf-b33U2AM, reason: not valid java name */
    private static final byte m3034minOfb33U2AM(byte b, byte b2, byte b3) {
        return m3028minOfKr8caGY(b, m3028minOfKr8caGY(b2, b3));
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: minOf-eb3DHEI, reason: not valid java name */
    public static long m3035minOfeb3DHEI(long j, long j2) {
        return Long.compareUnsigned(j, j2) <= 0 ? j : j2;
    }

    @bq7
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: minOf-sambcqE, reason: not valid java name */
    private static final long m3036minOfsambcqE(long j, long j2, long j3) {
        return m3035minOfeb3DHEI(j, m3035minOfeb3DHEI(j2, j3));
    }

    @s65
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf-t1qELG4, reason: not valid java name */
    public static final short m3037minOft1qELG4(short s, @dza short... sArr) {
        t08.checkNotNullParameter(sArr, "other");
        int iM1507getSizeimpl = dzg.m1507getSizeimpl(sArr);
        for (int i = 0; i < iM1507getSizeimpl; i++) {
            s = m3026minOf5PvTz6A(s, dzg.m1506getMh2AYeg(sArr, i));
        }
        return s;
    }
}
