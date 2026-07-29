package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dk8 {
    /* JADX INFO: renamed from: finalConstraints-tfFHcEY, reason: not valid java name */
    public static final long m1351finalConstraintstfFHcEY(long j, boolean z, int i, float f) {
        return ku2.b.m2971fitPrioritizingWidthZbe2FdA(0, m1353finalMaxWidthtfFHcEY(j, z, i, f), 0, ku2.m2961getMaxHeightimpl(j));
    }

    /* JADX INFO: renamed from: finalMaxLines-xdlQI24, reason: not valid java name */
    public static final int m1352finalMaxLinesxdlQI24(boolean z, int i, int i2) {
        if (z || !w5g.m5003equalsimpl0(i, w5g.b.m5011getEllipsisgIe3tQ8())) {
            return y6d.coerceAtLeast(i2, 1);
        }
        return 1;
    }

    /* JADX INFO: renamed from: finalMaxWidth-tfFHcEY, reason: not valid java name */
    public static final int m1353finalMaxWidthtfFHcEY(long j, boolean z, int i, float f) {
        int iM2962getMaxWidthimpl = ((z || w5g.m5003equalsimpl0(i, w5g.b.m5011getEllipsisgIe3tQ8())) && ku2.m2958getHasBoundedWidthimpl(j)) ? ku2.m2962getMaxWidthimpl(j) : Integer.MAX_VALUE;
        return ku2.m2964getMinWidthimpl(j) == iM2962getMaxWidthimpl ? iM2962getMaxWidthimpl : y6d.coerceIn(s1g.ceilToIntPx(f), ku2.m2964getMinWidthimpl(j), iM2962getMaxWidthimpl);
    }
}
