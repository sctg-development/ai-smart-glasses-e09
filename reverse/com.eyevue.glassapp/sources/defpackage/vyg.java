package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class vyg {
    /* JADX INFO: renamed from: differenceModulo-WZ9TVnA, reason: not valid java name */
    private static final int m4983differenceModuloWZ9TVnA(int i, int i2, int i3) {
        int iRemainderUnsigned = Integer.remainderUnsigned(i, i3);
        int iRemainderUnsigned2 = Integer.remainderUnsigned(i2, i3);
        int iCompareUnsigned = Integer.compareUnsigned(iRemainderUnsigned, iRemainderUnsigned2);
        int iM4029constructorimpl = qxg.m4029constructorimpl(iRemainderUnsigned - iRemainderUnsigned2);
        return iCompareUnsigned >= 0 ? iM4029constructorimpl : qxg.m4029constructorimpl(iM4029constructorimpl + i3);
    }

    /* JADX INFO: renamed from: differenceModulo-sambcqE, reason: not valid java name */
    private static final long m4984differenceModulosambcqE(long j, long j2, long j3) {
        long jRemainderUnsigned = Long.remainderUnsigned(j, j3);
        long jRemainderUnsigned2 = Long.remainderUnsigned(j2, j3);
        int iCompareUnsigned = Long.compareUnsigned(jRemainderUnsigned, jRemainderUnsigned2);
        long jM2347constructorimpl = iyg.m2347constructorimpl(jRemainderUnsigned - jRemainderUnsigned2);
        return iCompareUnsigned >= 0 ? jM2347constructorimpl : iyg.m2347constructorimpl(jM2347constructorimpl + j3);
    }

    @nxe(version = "1.3")
    @o1d
    /* JADX INFO: renamed from: getProgressionLastElement-7ftBX0g, reason: not valid java name */
    public static final long m4985getProgressionLastElement7ftBX0g(long j, long j2, long j3) {
        if (j3 > 0) {
            return Long.compareUnsigned(j, j2) >= 0 ? j2 : iyg.m2347constructorimpl(j2 - m4984differenceModulosambcqE(j2, j, iyg.m2347constructorimpl(j3)));
        }
        if (j3 < 0) {
            return Long.compareUnsigned(j, j2) <= 0 ? j2 : iyg.m2347constructorimpl(j2 + m4984differenceModulosambcqE(j, j2, iyg.m2347constructorimpl(-j3)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    @nxe(version = "1.3")
    @o1d
    /* JADX INFO: renamed from: getProgressionLastElement-Nkh28Cs, reason: not valid java name */
    public static final int m4986getProgressionLastElementNkh28Cs(int i, int i2, int i3) {
        if (i3 > 0) {
            return Integer.compareUnsigned(i, i2) >= 0 ? i2 : qxg.m4029constructorimpl(i2 - m4983differenceModuloWZ9TVnA(i2, i, qxg.m4029constructorimpl(i3)));
        }
        if (i3 < 0) {
            return Integer.compareUnsigned(i, i2) <= 0 ? i2 : qxg.m4029constructorimpl(i2 + m4983differenceModuloWZ9TVnA(i, i2, qxg.m4029constructorimpl(-i3)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }
}
