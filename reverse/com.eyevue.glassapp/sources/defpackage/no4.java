package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class no4 {
    /* JADX INFO: renamed from: updateRangeAfterDelete-pWDy79M, reason: not valid java name */
    public static final long m3435updateRangeAfterDeletepWDy79M(long j, long j2) {
        int iM1549getLengthimpl;
        int iM1551getMinimpl = e6g.m1551getMinimpl(j);
        int iM1550getMaximpl = e6g.m1550getMaximpl(j);
        if (e6g.m1555intersects5zctL8(j2, j)) {
            if (e6g.m1543contains5zctL8(j2, j)) {
                iM1551getMinimpl = e6g.m1551getMinimpl(j2);
                iM1550getMaximpl = iM1551getMinimpl;
            } else {
                if (e6g.m1543contains5zctL8(j, j2)) {
                    iM1549getLengthimpl = e6g.m1549getLengthimpl(j2);
                } else if (e6g.m1544containsimpl(j2, iM1551getMinimpl)) {
                    iM1551getMinimpl = e6g.m1551getMinimpl(j2);
                    iM1549getLengthimpl = e6g.m1549getLengthimpl(j2);
                } else {
                    iM1550getMaximpl = e6g.m1551getMinimpl(j2);
                }
                iM1550getMaximpl -= iM1549getLengthimpl;
            }
        } else if (iM1550getMaximpl > e6g.m1551getMinimpl(j2)) {
            iM1551getMinimpl -= e6g.m1549getLengthimpl(j2);
            iM1549getLengthimpl = e6g.m1549getLengthimpl(j2);
            iM1550getMaximpl -= iM1549getLengthimpl;
        }
        return f6g.TextRange(iM1551getMinimpl, iM1550getMaximpl);
    }
}
