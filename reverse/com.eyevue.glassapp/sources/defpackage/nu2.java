package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nConstraints.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Constraints.kt\nandroidx/compose/ui/unit/ConstraintsKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/unit/InlineClassHelperKt\n*L\n1#1,706:1\n685#1,9:707\n37#2,7:716\n37#2,7:723\n37#2,7:730\n*S KotlinDebug\n*F\n+ 1 Constraints.kt\nandroidx/compose/ui/unit/ConstraintsKt\n*L\n505#1:707,9\n548#1:716,7\n551#1:723,7\n554#1:730,7\n*E\n"})
public final class nu2 {
    public static final int a = Integer.MAX_VALUE;
    public static final int b = 2;
    public static final int c = 3;
    public static final int d = 1;
    public static final int e = 0;
    public static final long f = 3;
    public static final int g = 16;
    public static final int h = 32766;
    public static final int i = 65535;
    public static final int j = 15;
    public static final int k = 65534;
    public static final int l = 32767;
    public static final int m = 18;
    public static final int n = 8190;
    public static final int o = 262143;
    public static final int p = 13;
    public static final int q = 262142;
    public static final int r = 8191;

    @edf
    public static final long Constraints(int i2, int i3, int i4, int i5) {
        boolean z = false;
        if (!(i3 >= i2)) {
            pp7.throwIllegalArgumentException("maxWidth(" + i3 + ") must be >= than minWidth(" + i2 + ')');
        }
        if (!(i5 >= i4)) {
            pp7.throwIllegalArgumentException("maxHeight(" + i5 + ") must be >= than minHeight(" + i4 + ')');
        }
        if (i2 >= 0 && i4 >= 0) {
            z = true;
        }
        if (!z) {
            pp7.throwIllegalArgumentException("minWidth(" + i2 + ") and minHeight(" + i4 + ") must be >= 0");
        }
        return createConstraints(i2, i3, i4, i5);
    }

    public static /* synthetic */ long Constraints$default(int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = 0;
        }
        if ((i6 & 2) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        if ((i6 & 4) != 0) {
            i4 = 0;
        }
        if ((i6 & 8) != 0) {
            i5 = Integer.MAX_VALUE;
        }
        return Constraints(i2, i3, i4, i5);
    }

    private static final int addMaxWithMinimum(int i2, int i3) {
        return i2 == Integer.MAX_VALUE ? i2 : y6d.coerceAtLeast(i2 + i3, 0);
    }

    private static final int bitsNeedForSizeUnchecked(int i2) {
        if (i2 < 8191) {
            return 13;
        }
        if (i2 < 32767) {
            return 15;
        }
        if (i2 < 65535) {
            return 16;
        }
        return i2 < 262143 ? 18 : 255;
    }

    @edf
    /* JADX INFO: renamed from: constrain-4WqzIAM, reason: not valid java name */
    public static final long m3480constrain4WqzIAM(long j2, long j3) {
        return yu7.IntSize(y6d.coerceIn(xu7.m5248getWidthimpl(j3), ku2.m2964getMinWidthimpl(j2), ku2.m2962getMaxWidthimpl(j2)), y6d.coerceIn(xu7.m5247getHeightimpl(j3), ku2.m2963getMinHeightimpl(j2), ku2.m2961getMaxHeightimpl(j2)));
    }

    /* JADX INFO: renamed from: constrain-N9IONVI, reason: not valid java name */
    public static final long m3481constrainN9IONVI(long j2, long j3) {
        return Constraints(y6d.coerceIn(ku2.m2964getMinWidthimpl(j3), ku2.m2964getMinWidthimpl(j2), ku2.m2962getMaxWidthimpl(j2)), y6d.coerceIn(ku2.m2962getMaxWidthimpl(j3), ku2.m2964getMinWidthimpl(j2), ku2.m2962getMaxWidthimpl(j2)), y6d.coerceIn(ku2.m2963getMinHeightimpl(j3), ku2.m2963getMinHeightimpl(j2), ku2.m2961getMaxHeightimpl(j2)), y6d.coerceIn(ku2.m2961getMaxHeightimpl(j3), ku2.m2963getMinHeightimpl(j2), ku2.m2961getMaxHeightimpl(j2)));
    }

    @edf
    /* JADX INFO: renamed from: constrainHeight-K40F9xA, reason: not valid java name */
    public static final int m3482constrainHeightK40F9xA(long j2, int i2) {
        return y6d.coerceIn(i2, ku2.m2963getMinHeightimpl(j2), ku2.m2961getMaxHeightimpl(j2));
    }

    @edf
    /* JADX INFO: renamed from: constrainWidth-K40F9xA, reason: not valid java name */
    public static final int m3483constrainWidthK40F9xA(long j2, int i2) {
        return y6d.coerceIn(i2, ku2.m2964getMinWidthimpl(j2), ku2.m2962getMaxWidthimpl(j2));
    }

    public static final long createConstraints(int i2, int i3, int i4, int i5) {
        int i6 = i5 == Integer.MAX_VALUE ? i4 : i5;
        int iBitsNeedForSizeUnchecked = bitsNeedForSizeUnchecked(i6);
        int i7 = i3 == Integer.MAX_VALUE ? i2 : i3;
        int iBitsNeedForSizeUnchecked2 = bitsNeedForSizeUnchecked(i7);
        if (iBitsNeedForSizeUnchecked + iBitsNeedForSizeUnchecked2 > 31) {
            invalidConstraint(i7, i6);
        }
        int i8 = i3 + 1;
        int i9 = i8 & (~(i8 >> 31));
        int i10 = i5 + 1;
        int i11 = i10 & (~(i10 >> 31));
        int i12 = 0;
        if (iBitsNeedForSizeUnchecked2 != 13) {
            if (iBitsNeedForSizeUnchecked2 == 18) {
                i12 = 3;
            } else if (iBitsNeedForSizeUnchecked2 == 15) {
                i12 = 1;
            } else if (iBitsNeedForSizeUnchecked2 == 16) {
                i12 = 2;
            }
        }
        int i13 = ((i12 & 1) << 1) + (((i12 & 2) >> 1) * 3);
        return ku2.m2951constructorimpl((((long) i9) << 33) | ((long) i12) | (((long) i2) << 2) | (((long) i4) << (i13 + 15)) | (((long) i11) << (i13 + 46)));
    }

    private static final int heightMask(int i2) {
        return (1 << (18 - i2)) - 1;
    }

    private static final int indexToBitOffset(int i2) {
        return ((i2 & 1) << 1) + (((i2 & 2) >> 1) * 3);
    }

    private static final void invalidConstraint(int i2, int i3) {
        throw new IllegalArgumentException("Can't represent a width of " + i2 + " and height of " + i3 + " in Constraints");
    }

    private static final Void invalidSize(int i2) {
        throw new IllegalArgumentException("Can't represent a size of " + i2 + " in Constraints");
    }

    @edf
    /* JADX INFO: renamed from: isSatisfiedBy-4WqzIAM, reason: not valid java name */
    public static final boolean m3484isSatisfiedBy4WqzIAM(long j2, long j3) {
        int iM2964getMinWidthimpl = ku2.m2964getMinWidthimpl(j2);
        int iM2962getMaxWidthimpl = ku2.m2962getMaxWidthimpl(j2);
        int iM5248getWidthimpl = xu7.m5248getWidthimpl(j3);
        if (iM2964getMinWidthimpl <= iM5248getWidthimpl && iM5248getWidthimpl <= iM2962getMaxWidthimpl) {
            int iM2963getMinHeightimpl = ku2.m2963getMinHeightimpl(j2);
            int iM2961getMaxHeightimpl = ku2.m2961getMaxHeightimpl(j2);
            int iM5247getHeightimpl = xu7.m5247getHeightimpl(j3);
            if (iM2963getMinHeightimpl <= iM5247getHeightimpl && iM5247getHeightimpl <= iM2961getMaxHeightimpl) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int maxAllowedForSize(int i2) {
        if (i2 < 8191) {
            return q;
        }
        if (i2 < 32767) {
            return 65534;
        }
        if (i2 < 65535) {
            return h;
        }
        if (i2 < 262143) {
            return n;
        }
        invalidSize(i2);
        throw new bg8();
    }

    private static final int minHeightOffsets(int i2) {
        return i2 + 15;
    }

    @edf
    /* JADX INFO: renamed from: offset-NN6Ew-U, reason: not valid java name */
    public static final long m3485offsetNN6EwU(long j2, int i2, int i3) {
        return Constraints(y6d.coerceAtLeast(ku2.m2964getMinWidthimpl(j2) + i2, 0), addMaxWithMinimum(ku2.m2962getMaxWidthimpl(j2), i2), y6d.coerceAtLeast(ku2.m2963getMinHeightimpl(j2) + i3, 0), addMaxWithMinimum(ku2.m2961getMaxHeightimpl(j2), i3));
    }

    /* JADX INFO: renamed from: offset-NN6Ew-U$default, reason: not valid java name */
    public static /* synthetic */ long m3486offsetNN6EwU$default(long j2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        return m3485offsetNN6EwU(j2, i2, i3);
    }

    private static final int widthMask(int i2) {
        return (1 << (i2 + 13)) - 1;
    }
}
