package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nURandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 URandom.kt\nkotlin/random/URandomKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n1#2:156\n*E\n"})
public final class xyg {
    /* JADX INFO: renamed from: checkUIntRangeBounds-J1ME1BU, reason: not valid java name */
    public static final void m5340checkUIntRangeBoundsJ1ME1BU(int i, int i2) {
        if (Integer.compareUnsigned(i2, i) <= 0) {
            throw new IllegalArgumentException(l6d.boundsErrorMessage(qxg.m4023boximpl(i), qxg.m4023boximpl(i2)).toString());
        }
    }

    /* JADX INFO: renamed from: checkULongRangeBounds-eb3DHEI, reason: not valid java name */
    public static final void m5341checkULongRangeBoundseb3DHEI(long j, long j2) {
        if (Long.compareUnsigned(j2, j) <= 0) {
            throw new IllegalArgumentException(l6d.boundsErrorMessage(iyg.m2341boximpl(j), iyg.m2341boximpl(j2)).toString());
        }
    }

    @s65
    @dza
    @nxe(version = "1.3")
    public static final byte[] nextUBytes(@dza j6d j6dVar, int i) {
        t08.checkNotNullParameter(j6dVar, "<this>");
        return bxg.m954constructorimpl(j6dVar.nextBytes(i));
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: nextUBytes-EVgfTAA, reason: not valid java name */
    public static final byte[] m5342nextUBytesEVgfTAA(@dza j6d j6dVar, @dza byte[] bArr) {
        t08.checkNotNullParameter(j6dVar, "$this$nextUBytes");
        t08.checkNotNullParameter(bArr, "array");
        j6dVar.nextBytes(bArr);
        return bArr;
    }

    @s65
    @dza
    @nxe(version = "1.3")
    /* JADX INFO: renamed from: nextUBytes-Wvrt4B4, reason: not valid java name */
    public static final byte[] m5343nextUBytesWvrt4B4(@dza j6d j6dVar, @dza byte[] bArr, int i, int i2) {
        t08.checkNotNullParameter(j6dVar, "$this$nextUBytes");
        t08.checkNotNullParameter(bArr, "array");
        j6dVar.nextBytes(bArr, i, i2);
        return bArr;
    }

    /* JADX INFO: renamed from: nextUBytes-Wvrt4B4$default, reason: not valid java name */
    public static /* synthetic */ byte[] m5344nextUBytesWvrt4B4$default(j6d j6dVar, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bxg.m960getSizeimpl(bArr);
        }
        return m5343nextUBytesWvrt4B4(j6dVar, bArr, i, i2);
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final int nextUInt(@dza j6d j6dVar) {
        t08.checkNotNullParameter(j6dVar, "<this>");
        return qxg.m4029constructorimpl(j6dVar.nextInt());
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: nextUInt-a8DCA5k, reason: not valid java name */
    public static final int m5345nextUInta8DCA5k(@dza j6d j6dVar, int i, int i2) {
        t08.checkNotNullParameter(j6dVar, "$this$nextUInt");
        m5340checkUIntRangeBoundsJ1ME1BU(i, i2);
        return qxg.m4029constructorimpl(j6dVar.nextInt(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE) ^ Integer.MIN_VALUE);
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: nextUInt-qCasIEU, reason: not valid java name */
    public static final int m5346nextUIntqCasIEU(@dza j6d j6dVar, int i) {
        t08.checkNotNullParameter(j6dVar, "$this$nextUInt");
        return m5345nextUInta8DCA5k(j6dVar, 0, i);
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final long nextULong(@dza j6d j6dVar) {
        t08.checkNotNullParameter(j6dVar, "<this>");
        return iyg.m2347constructorimpl(j6dVar.nextLong());
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: nextULong-V1Xi4fY, reason: not valid java name */
    public static final long m5347nextULongV1Xi4fY(@dza j6d j6dVar, long j) {
        t08.checkNotNullParameter(j6dVar, "$this$nextULong");
        return m5348nextULongjmpaWc(j6dVar, 0L, j);
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: nextULong-jmpaW-c, reason: not valid java name */
    public static final long m5348nextULongjmpaWc(@dza j6d j6dVar, long j, long j2) {
        t08.checkNotNullParameter(j6dVar, "$this$nextULong");
        m5341checkULongRangeBoundseb3DHEI(j, j2);
        return iyg.m2347constructorimpl(j6dVar.nextLong(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) ^ Long.MIN_VALUE);
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final int nextUInt(@dza j6d j6dVar, @dza gyg gygVar) {
        t08.checkNotNullParameter(j6dVar, "<this>");
        t08.checkNotNullParameter(gygVar, "range");
        if (!gygVar.isEmpty()) {
            if (Integer.compareUnsigned(gygVar.m1751getLastpVg5ArA(), -1) < 0) {
                return m5345nextUInta8DCA5k(j6dVar, gygVar.m1750getFirstpVg5ArA(), qxg.m4029constructorimpl(gygVar.m1751getLastpVg5ArA() + 1));
            }
            return Integer.compareUnsigned(gygVar.m1750getFirstpVg5ArA(), 0) > 0 ? qxg.m4029constructorimpl(m5345nextUInta8DCA5k(j6dVar, qxg.m4029constructorimpl(gygVar.m1750getFirstpVg5ArA() - 1), gygVar.m1751getLastpVg5ArA()) + 1) : nextUInt(j6dVar);
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + gygVar);
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final long nextULong(@dza j6d j6dVar, @dza qyg qygVar) {
        t08.checkNotNullParameter(j6dVar, "<this>");
        t08.checkNotNullParameter(qygVar, "range");
        if (qygVar.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + qygVar);
        }
        if (Long.compareUnsigned(qygVar.m3822getLastsVKNKU(), -1L) < 0) {
            return m5348nextULongjmpaWc(j6dVar, qygVar.m3821getFirstsVKNKU(), iyg.m2347constructorimpl(qygVar.m3822getLastsVKNKU() + iyg.m2347constructorimpl(((long) 1) & 4294967295L)));
        }
        if (Long.compareUnsigned(qygVar.m3821getFirstsVKNKU(), 0L) <= 0) {
            return nextULong(j6dVar);
        }
        long j = ((long) 1) & 4294967295L;
        return iyg.m2347constructorimpl(m5348nextULongjmpaWc(j6dVar, iyg.m2347constructorimpl(qygVar.m3821getFirstsVKNKU() - iyg.m2347constructorimpl(j)), qygVar.m3822getLastsVKNKU()) + iyg.m2347constructorimpl(j));
    }
}
