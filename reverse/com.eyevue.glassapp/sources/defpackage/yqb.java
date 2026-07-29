package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
@p9f({"SMAP\nRowColumnImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n*L\n1#1,722:1\n228#1:723\n229#1:724\n231#1:725\n230#1:726\n231#1:727\n228#1,4:728\n230#1,2:732\n228#1,2:734\n229#1:736\n231#1:737\n231#1:738\n229#1:739\n228#1:740\n229#1:741\n230#1:742\n231#1:743\n*S KotlinDebug\n*F\n+ 1 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n*L\n256#1:723\n257#1:724\n258#1:725\n258#1:726\n259#1:727\n265#1:728,4\n267#1:732,2\n267#1:734,2\n273#1:736\n275#1:737\n281#1:738\n283#1:739\n287#1:740\n288#1:741\n289#1:742\n290#1:743\n*E\n"})
public final class yqb {
    public final long a;

    private /* synthetic */ yqb(long j) {
        this.a = j;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ yqb m5529boximpl(long j) {
        return new yqb(j);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static long m5531constructorimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: copy-yUG9Ft0, reason: not valid java name */
    public static final long m5533copyyUG9Ft0(long j, int i, int i2, int i3, int i4) {
        return m5530constructorimpl(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: copy-yUG9Ft0$default, reason: not valid java name */
    public static /* synthetic */ long m5534copyyUG9Ft0$default(long j, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = ku2.m2964getMinWidthimpl(j);
        }
        int i6 = i;
        if ((i5 & 2) != 0) {
            i2 = ku2.m2962getMaxWidthimpl(j);
        }
        int i7 = i2;
        if ((i5 & 4) != 0) {
            i3 = ku2.m2963getMinHeightimpl(j);
        }
        int i8 = i3;
        if ((i5 & 8) != 0) {
            i4 = ku2.m2961getMaxHeightimpl(j);
        }
        return m5533copyyUG9Ft0(j, i6, i7, i8, i4);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5535equalsimpl(long j, Object obj) {
        return (obj instanceof yqb) && ku2.m2955equalsimpl0(j, ((yqb) obj).m5547unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5536equalsimpl0(long j, long j2) {
        return ku2.m2955equalsimpl0(j, j2);
    }

    /* JADX INFO: renamed from: getCrossAxisMax-impl, reason: not valid java name */
    public static final int m5537getCrossAxisMaximpl(long j) {
        return ku2.m2961getMaxHeightimpl(j);
    }

    /* JADX INFO: renamed from: getCrossAxisMin-impl, reason: not valid java name */
    public static final int m5538getCrossAxisMinimpl(long j) {
        return ku2.m2963getMinHeightimpl(j);
    }

    /* JADX INFO: renamed from: getMainAxisMax-impl, reason: not valid java name */
    public static final int m5539getMainAxisMaximpl(long j) {
        return ku2.m2962getMaxWidthimpl(j);
    }

    /* JADX INFO: renamed from: getMainAxisMin-impl, reason: not valid java name */
    public static final int m5540getMainAxisMinimpl(long j) {
        return ku2.m2964getMinWidthimpl(j);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5541hashCodeimpl(long j) {
        return ku2.m2965hashCodeimpl(j);
    }

    /* JADX INFO: renamed from: maxHeight-impl, reason: not valid java name */
    public static final int m5542maxHeightimpl(long j, @dza xj8 xj8Var) {
        return xj8Var == xj8.Horizontal ? ku2.m2961getMaxHeightimpl(j) : ku2.m2962getMaxWidthimpl(j);
    }

    /* JADX INFO: renamed from: maxWidth-impl, reason: not valid java name */
    public static final int m5543maxWidthimpl(long j, @dza xj8 xj8Var) {
        return xj8Var == xj8.Horizontal ? ku2.m2962getMaxWidthimpl(j) : ku2.m2961getMaxHeightimpl(j);
    }

    /* JADX INFO: renamed from: stretchCrossAxis-q4ezo7Y, reason: not valid java name */
    public static final long m5544stretchCrossAxisq4ezo7Y(long j) {
        return m5530constructorimpl(ku2.m2964getMinWidthimpl(j), ku2.m2962getMaxWidthimpl(j), ku2.m2961getMaxHeightimpl(j) != Integer.MAX_VALUE ? ku2.m2961getMaxHeightimpl(j) : ku2.m2963getMinHeightimpl(j), ku2.m2961getMaxHeightimpl(j));
    }

    /* JADX INFO: renamed from: toBoxConstraints-OenEA2s, reason: not valid java name */
    public static final long m5545toBoxConstraintsOenEA2s(long j, @dza xj8 xj8Var) {
        return xj8Var == xj8.Horizontal ? nu2.Constraints(ku2.m2964getMinWidthimpl(j), ku2.m2962getMaxWidthimpl(j), ku2.m2963getMinHeightimpl(j), ku2.m2961getMaxHeightimpl(j)) : nu2.Constraints(ku2.m2963getMinHeightimpl(j), ku2.m2961getMaxHeightimpl(j), ku2.m2964getMinWidthimpl(j), ku2.m2962getMaxWidthimpl(j));
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5546toStringimpl(long j) {
        return "OrientationIndependentConstraints(value=" + ((Object) ku2.m2967toStringimpl(j)) + ')';
    }

    public boolean equals(Object obj) {
        return m5535equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m5541hashCodeimpl(this.a);
    }

    public String toString() {
        return m5546toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m5547unboximpl() {
        return this.a;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m5530constructorimpl(int i, int i2, int i3, int i4) {
        return m5531constructorimpl(nu2.Constraints(i, i2, i3, i4));
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m5532constructorimpl(long j, @dza xj8 xj8Var) {
        xj8 xj8Var2 = xj8.Horizontal;
        return m5530constructorimpl(xj8Var == xj8Var2 ? ku2.m2964getMinWidthimpl(j) : ku2.m2963getMinHeightimpl(j), xj8Var == xj8Var2 ? ku2.m2962getMaxWidthimpl(j) : ku2.m2961getMaxHeightimpl(j), xj8Var == xj8Var2 ? ku2.m2963getMinHeightimpl(j) : ku2.m2964getMinWidthimpl(j), xj8Var == xj8Var2 ? ku2.m2961getMaxHeightimpl(j) : ku2.m2962getMaxWidthimpl(j));
    }
}
