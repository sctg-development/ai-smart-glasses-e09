package defpackage;

import java.util.NoSuchElementException;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes7.dex */
public class zyg {
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: coerceAtLeast-5PvTz6A, reason: not valid java name */
    public static final short m6357coerceAtLeast5PvTz6A(short s, short s2) {
        return t08.compare(s & czg.d, 65535 & s2) < 0 ? s2 : s;
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: coerceAtLeast-J1ME1BU, reason: not valid java name */
    public static final int m6358coerceAtLeastJ1ME1BU(int i, int i2) {
        return Integer.compareUnsigned(i, i2) < 0 ? i2 : i;
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: coerceAtLeast-Kr8caGY, reason: not valid java name */
    public static final byte m6359coerceAtLeastKr8caGY(byte b, byte b2) {
        return t08.compare(b & 255, b2 & 255) < 0 ? b2 : b;
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: coerceAtLeast-eb3DHEI, reason: not valid java name */
    public static final long m6360coerceAtLeasteb3DHEI(long j, long j2) {
        return Long.compareUnsigned(j, j2) < 0 ? j2 : j;
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: coerceAtMost-5PvTz6A, reason: not valid java name */
    public static final short m6361coerceAtMost5PvTz6A(short s, short s2) {
        return t08.compare(s & czg.d, 65535 & s2) > 0 ? s2 : s;
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: coerceAtMost-J1ME1BU, reason: not valid java name */
    public static final int m6362coerceAtMostJ1ME1BU(int i, int i2) {
        return Integer.compareUnsigned(i, i2) > 0 ? i2 : i;
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: coerceAtMost-Kr8caGY, reason: not valid java name */
    public static final byte m6363coerceAtMostKr8caGY(byte b, byte b2) {
        return t08.compare(b & 255, b2 & 255) > 0 ? b2 : b;
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: coerceAtMost-eb3DHEI, reason: not valid java name */
    public static final long m6364coerceAtMosteb3DHEI(long j, long j2) {
        return Long.compareUnsigned(j, j2) > 0 ? j2 : j;
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: coerceIn-JPwROB0, reason: not valid java name */
    public static final long m6365coerceInJPwROB0(long j, @dza m32<iyg> m32Var) {
        t08.checkNotNullParameter(m32Var, "range");
        if (m32Var instanceof l32) {
            return ((iyg) y6d.coerceIn(iyg.m2341boximpl(j), (l32<iyg>) m32Var)).m2399unboximpl();
        }
        if (!m32Var.isEmpty()) {
            if (Long.compareUnsigned(j, ((iyg) m32Var.getStart()).m2399unboximpl()) < 0) {
                return ((iyg) m32Var.getStart()).m2399unboximpl();
            }
            return Long.compareUnsigned(j, ((iyg) m32Var.getEndInclusive()).m2399unboximpl()) > 0 ? ((iyg) m32Var.getEndInclusive()).m2399unboximpl() : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + m32Var + jo7.c);
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: coerceIn-VKSA0NQ, reason: not valid java name */
    public static final short m6366coerceInVKSA0NQ(short s, short s2, short s3) {
        int i = s2 & czg.d;
        int i2 = s3 & czg.d;
        if (t08.compare(i, i2) <= 0) {
            int i3 = 65535 & s;
            if (t08.compare(i3, i) < 0) {
                return s2;
            }
            return t08.compare(i3, i2) > 0 ? s3 : s;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) czg.m1198toStringimpl(s3)) + " is less than minimum " + ((Object) czg.m1198toStringimpl(s2)) + jo7.c);
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: coerceIn-WZ9TVnA, reason: not valid java name */
    public static final int m6367coerceInWZ9TVnA(int i, int i2, int i3) {
        if (Integer.compareUnsigned(i2, i3) <= 0) {
            if (Integer.compareUnsigned(i, i2) < 0) {
                return i2;
            }
            return Integer.compareUnsigned(i, i3) > 0 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) qxg.m4075toStringimpl(i3)) + " is less than minimum " + ((Object) qxg.m4075toStringimpl(i2)) + jo7.c);
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: coerceIn-b33U2AM, reason: not valid java name */
    public static final byte m6368coerceInb33U2AM(byte b, byte b2, byte b3) {
        int i = b2 & 255;
        int i2 = b3 & 255;
        if (t08.compare(i, i2) <= 0) {
            int i3 = b & 255;
            if (t08.compare(i3, i) < 0) {
                return b2;
            }
            return t08.compare(i3, i2) > 0 ? b3 : b;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) axg.m846toStringimpl(b3)) + " is less than minimum " + ((Object) axg.m846toStringimpl(b2)) + jo7.c);
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: coerceIn-sambcqE, reason: not valid java name */
    public static final long m6369coerceInsambcqE(long j, long j2, long j3) {
        if (Long.compareUnsigned(j2, j3) <= 0) {
            if (Long.compareUnsigned(j, j2) < 0) {
                return j2;
            }
            return Long.compareUnsigned(j, j3) > 0 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) iyg.m2393toStringimpl(j3)) + " is less than minimum " + ((Object) iyg.m2393toStringimpl(j2)) + jo7.c);
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: coerceIn-wuiCnnA, reason: not valid java name */
    public static final int m6370coerceInwuiCnnA(int i, @dza m32<qxg> m32Var) {
        t08.checkNotNullParameter(m32Var, "range");
        if (m32Var instanceof l32) {
            return ((qxg) y6d.coerceIn(qxg.m4023boximpl(i), (l32<qxg>) m32Var)).m4081unboximpl();
        }
        if (!m32Var.isEmpty()) {
            if (Integer.compareUnsigned(i, ((qxg) m32Var.getStart()).m4081unboximpl()) < 0) {
                return ((qxg) m32Var.getStart()).m4081unboximpl();
            }
            return Integer.compareUnsigned(i, ((qxg) m32Var.getEndInclusive()).m4081unboximpl()) > 0 ? ((qxg) m32Var.getEndInclusive()).m4081unboximpl() : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + m32Var + jo7.c);
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: contains-68kG9v0, reason: not valid java name */
    public static final boolean m6371contains68kG9v0(@dza gyg gygVar, byte b) {
        t08.checkNotNullParameter(gygVar, "$this$contains");
        return gygVar.m2117containsWZ4Q5Ns(qxg.m4029constructorimpl(b & 255));
    }

    @bq7
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: contains-GYNo2lE, reason: not valid java name */
    private static final boolean m6372containsGYNo2lE(qyg qygVar, iyg iygVar) {
        t08.checkNotNullParameter(qygVar, "$this$contains");
        return iygVar != null && qygVar.m4083containsVKZWuLQ(iygVar.m2399unboximpl());
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: contains-Gab390E, reason: not valid java name */
    public static final boolean m6373containsGab390E(@dza qyg qygVar, int i) {
        t08.checkNotNullParameter(qygVar, "$this$contains");
        return qygVar.m4083containsVKZWuLQ(iyg.m2347constructorimpl(((long) i) & 4294967295L));
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: contains-ULb-yJY, reason: not valid java name */
    public static final boolean m6374containsULbyJY(@dza qyg qygVar, byte b) {
        t08.checkNotNullParameter(qygVar, "$this$contains");
        return qygVar.m4083containsVKZWuLQ(iyg.m2347constructorimpl(((long) b) & 255));
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: contains-ZsK3CEQ, reason: not valid java name */
    public static final boolean m6375containsZsK3CEQ(@dza gyg gygVar, short s) {
        t08.checkNotNullParameter(gygVar, "$this$contains");
        return gygVar.m2117containsWZ4Q5Ns(qxg.m4029constructorimpl(s & czg.d));
    }

    @bq7
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: contains-biwQdVI, reason: not valid java name */
    private static final boolean m6376containsbiwQdVI(gyg gygVar, qxg qxgVar) {
        t08.checkNotNullParameter(gygVar, "$this$contains");
        return qxgVar != null && gygVar.m2117containsWZ4Q5Ns(qxgVar.m4081unboximpl());
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: contains-fz5IDCE, reason: not valid java name */
    public static final boolean m6377containsfz5IDCE(@dza gyg gygVar, long j) {
        t08.checkNotNullParameter(gygVar, "$this$contains");
        return iyg.m2347constructorimpl(j >>> 32) == 0 && gygVar.m2117containsWZ4Q5Ns(qxg.m4029constructorimpl((int) j));
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: contains-uhHAxoY, reason: not valid java name */
    public static final boolean m6378containsuhHAxoY(@dza qyg qygVar, short s) {
        t08.checkNotNullParameter(qygVar, "$this$contains");
        return qygVar.m4083containsVKZWuLQ(iyg.m2347constructorimpl(((long) s) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
    }

    @dza
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: downTo-5PvTz6A, reason: not valid java name */
    public static final eyg m6379downTo5PvTz6A(short s, short s2) {
        return eyg.d.m1752fromClosedRangeNkh28Cs(qxg.m4029constructorimpl(s & czg.d), qxg.m4029constructorimpl(s2 & czg.d), -1);
    }

    @dza
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: downTo-J1ME1BU, reason: not valid java name */
    public static final eyg m6380downToJ1ME1BU(int i, int i2) {
        return eyg.d.m1752fromClosedRangeNkh28Cs(i, i2, -1);
    }

    @dza
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: downTo-Kr8caGY, reason: not valid java name */
    public static final eyg m6381downToKr8caGY(byte b, byte b2) {
        return eyg.d.m1752fromClosedRangeNkh28Cs(qxg.m4029constructorimpl(b & 255), qxg.m4029constructorimpl(b2 & 255), -1);
    }

    @dza
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: downTo-eb3DHEI, reason: not valid java name */
    public static final oyg m6382downToeb3DHEI(long j, long j2) {
        return oyg.d.m3823fromClosedRange7ftBX0g(j, j2, -1L);
    }

    @nxe(version = "1.7")
    public static final int first(@dza eyg eygVar) {
        t08.checkNotNullParameter(eygVar, "<this>");
        if (!eygVar.isEmpty()) {
            return eygVar.m1750getFirstpVg5ArA();
        }
        throw new NoSuchElementException("Progression " + eygVar + " is empty.");
    }

    @nxe(version = "1.7")
    @k1b
    public static final qxg firstOrNull(@dza eyg eygVar) {
        t08.checkNotNullParameter(eygVar, "<this>");
        if (eygVar.isEmpty()) {
            return null;
        }
        return qxg.m4023boximpl(eygVar.m1750getFirstpVg5ArA());
    }

    @nxe(version = "1.7")
    public static final int last(@dza eyg eygVar) {
        t08.checkNotNullParameter(eygVar, "<this>");
        if (!eygVar.isEmpty()) {
            return eygVar.m1751getLastpVg5ArA();
        }
        throw new NoSuchElementException("Progression " + eygVar + " is empty.");
    }

    @nxe(version = "1.7")
    @k1b
    public static final qxg lastOrNull(@dza eyg eygVar) {
        t08.checkNotNullParameter(eygVar, "<this>");
        if (eygVar.isEmpty()) {
            return null;
        }
        return qxg.m4023boximpl(eygVar.m1751getLastpVg5ArA());
    }

    @bq7
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    private static final int random(gyg gygVar) {
        t08.checkNotNullParameter(gygVar, "<this>");
        return random(gygVar, j6d.a);
    }

    @bq7
    @noh(markerClass = {l65.class, s65.class})
    @nxe(version = "1.5")
    private static final qxg randomOrNull(gyg gygVar) {
        t08.checkNotNullParameter(gygVar, "<this>");
        return randomOrNull(gygVar, j6d.a);
    }

    @dza
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final eyg reversed(@dza eyg eygVar) {
        t08.checkNotNullParameter(eygVar, "<this>");
        return eyg.d.m1752fromClosedRangeNkh28Cs(eygVar.m1751getLastpVg5ArA(), eygVar.m1750getFirstpVg5ArA(), -eygVar.getStep());
    }

    @dza
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final eyg step(@dza eyg eygVar, int i) {
        t08.checkNotNullParameter(eygVar, "<this>");
        x6d.checkStepIsPositive(i > 0, Integer.valueOf(i));
        eyg.a aVar = eyg.d;
        int iM1750getFirstpVg5ArA = eygVar.m1750getFirstpVg5ArA();
        int iM1751getLastpVg5ArA = eygVar.m1751getLastpVg5ArA();
        if (eygVar.getStep() <= 0) {
            i = -i;
        }
        return aVar.m1752fromClosedRangeNkh28Cs(iM1750getFirstpVg5ArA, iM1751getLastpVg5ArA, i);
    }

    @dza
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: until-5PvTz6A, reason: not valid java name */
    public static final gyg m6383until5PvTz6A(short s, short s2) {
        int i = s2 & czg.d;
        return t08.compare(i, 0) <= 0 ? gyg.e.getEMPTY() : new gyg(qxg.m4029constructorimpl(s & czg.d), qxg.m4029constructorimpl(qxg.m4029constructorimpl(i) - 1), null);
    }

    @dza
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: until-J1ME1BU, reason: not valid java name */
    public static gyg m6384untilJ1ME1BU(int i, int i2) {
        return Integer.compareUnsigned(i2, 0) <= 0 ? gyg.e.getEMPTY() : new gyg(i, qxg.m4029constructorimpl(i2 - 1), null);
    }

    @dza
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: until-Kr8caGY, reason: not valid java name */
    public static final gyg m6385untilKr8caGY(byte b, byte b2) {
        int i = b2 & 255;
        return t08.compare(i, 0) <= 0 ? gyg.e.getEMPTY() : new gyg(qxg.m4029constructorimpl(b & 255), qxg.m4029constructorimpl(qxg.m4029constructorimpl(i) - 1), null);
    }

    @dza
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    /* JADX INFO: renamed from: until-eb3DHEI, reason: not valid java name */
    public static qyg m6386untileb3DHEI(long j, long j2) {
        return Long.compareUnsigned(j2, 0L) <= 0 ? qyg.e.getEMPTY() : new qyg(j, iyg.m2347constructorimpl(j2 - iyg.m2347constructorimpl(((long) 1) & 4294967295L)), null);
    }

    @nxe(version = "1.7")
    @k1b
    public static final iyg firstOrNull(@dza oyg oygVar) {
        t08.checkNotNullParameter(oygVar, "<this>");
        if (oygVar.isEmpty()) {
            return null;
        }
        return iyg.m2341boximpl(oygVar.m3821getFirstsVKNKU());
    }

    @nxe(version = "1.7")
    @k1b
    public static final iyg lastOrNull(@dza oyg oygVar) {
        t08.checkNotNullParameter(oygVar, "<this>");
        if (oygVar.isEmpty()) {
            return null;
        }
        return iyg.m2341boximpl(oygVar.m3822getLastsVKNKU());
    }

    @bq7
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    private static final long random(qyg qygVar) {
        t08.checkNotNullParameter(qygVar, "<this>");
        return random(qygVar, j6d.a);
    }

    @bq7
    @noh(markerClass = {l65.class, s65.class})
    @nxe(version = "1.5")
    private static final iyg randomOrNull(qyg qygVar) {
        t08.checkNotNullParameter(qygVar, "<this>");
        return randomOrNull(qygVar, j6d.a);
    }

    @dza
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final oyg reversed(@dza oyg oygVar) {
        t08.checkNotNullParameter(oygVar, "<this>");
        return oyg.d.m3823fromClosedRange7ftBX0g(oygVar.m3822getLastsVKNKU(), oygVar.m3821getFirstsVKNKU(), -oygVar.getStep());
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final int random(@dza gyg gygVar, @dza j6d j6dVar) {
        t08.checkNotNullParameter(gygVar, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        try {
            return xyg.nextUInt(j6dVar, gygVar);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @noh(markerClass = {l65.class, s65.class})
    @nxe(version = "1.5")
    @k1b
    public static final qxg randomOrNull(@dza gyg gygVar, @dza j6d j6dVar) {
        t08.checkNotNullParameter(gygVar, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (gygVar.isEmpty()) {
            return null;
        }
        return qxg.m4023boximpl(xyg.nextUInt(j6dVar, gygVar));
    }

    @dza
    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final oyg step(@dza oyg oygVar, long j) {
        t08.checkNotNullParameter(oygVar, "<this>");
        x6d.checkStepIsPositive(j > 0, Long.valueOf(j));
        oyg.a aVar = oyg.d;
        long jM3821getFirstsVKNKU = oygVar.m3821getFirstsVKNKU();
        long jM3822getLastsVKNKU = oygVar.m3822getLastsVKNKU();
        if (oygVar.getStep() <= 0) {
            j = -j;
        }
        return aVar.m3823fromClosedRange7ftBX0g(jM3821getFirstsVKNKU, jM3822getLastsVKNKU, j);
    }

    @nxe(version = "1.7")
    public static final long first(@dza oyg oygVar) {
        t08.checkNotNullParameter(oygVar, "<this>");
        if (!oygVar.isEmpty()) {
            return oygVar.m3821getFirstsVKNKU();
        }
        throw new NoSuchElementException("Progression " + oygVar + " is empty.");
    }

    @nxe(version = "1.7")
    public static final long last(@dza oyg oygVar) {
        t08.checkNotNullParameter(oygVar, "<this>");
        if (!oygVar.isEmpty()) {
            return oygVar.m3822getLastsVKNKU();
        }
        throw new NoSuchElementException("Progression " + oygVar + " is empty.");
    }

    @noh(markerClass = {s65.class})
    @nxe(version = "1.5")
    public static final long random(@dza qyg qygVar, @dza j6d j6dVar) {
        t08.checkNotNullParameter(qygVar, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        try {
            return xyg.nextULong(j6dVar, qygVar);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @noh(markerClass = {l65.class, s65.class})
    @nxe(version = "1.5")
    @k1b
    public static final iyg randomOrNull(@dza qyg qygVar, @dza j6d j6dVar) {
        t08.checkNotNullParameter(qygVar, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (qygVar.isEmpty()) {
            return null;
        }
        return iyg.m2341boximpl(xyg.nextULong(j6dVar, qygVar));
    }
}
