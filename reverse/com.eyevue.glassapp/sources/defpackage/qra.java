package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qra {
    private static final void applyDiff(av7 av7Var, s54 s54Var) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < av7Var.getSize()) {
            int i4 = i + 2;
            int i5 = av7Var.get(i) - av7Var.get(i4);
            int i6 = av7Var.get(i + 1) - av7Var.get(i4);
            int i7 = av7Var.get(i4);
            i += 3;
            while (i2 < i5) {
                s54Var.remove(i3, i2);
                i2++;
            }
            while (i3 < i6) {
                s54Var.insert(i3);
                i3++;
            }
            while (true) {
                int i8 = i7 - 1;
                if (i7 > 0) {
                    s54Var.same(i2, i3);
                    i2++;
                    i3++;
                    i7 = i8;
                }
            }
        }
    }

    /* JADX INFO: renamed from: backward-4l5_RBY, reason: not valid java name */
    private static final boolean m4005backward4l5_RBY(int i, int i2, int i3, int i4, s54 s54Var, int[] iArr, int[] iArr2, int i5, int[] iArr3) {
        int iM3465getimpl;
        int i6;
        int i7;
        int i8 = (i2 - i) - (i4 - i3);
        boolean z = i8 % 2 == 0;
        int i9 = -i5;
        for (int i10 = i9; i10 <= i5; i10 += 2) {
            if (i10 == i9 || (i10 != i5 && nr1.m3465getimpl(iArr2, i10 + 1) < nr1.m3465getimpl(iArr2, i10 - 1))) {
                iM3465getimpl = nr1.m3465getimpl(iArr2, i10 + 1);
                i6 = iM3465getimpl;
            } else {
                iM3465getimpl = nr1.m3465getimpl(iArr2, i10 - 1);
                i6 = iM3465getimpl - 1;
            }
            int i11 = i4 - ((i2 - i6) - i10);
            int i12 = (i5 == 0 || i6 != iM3465getimpl) ? i11 : i11 + 1;
            while (true) {
                if (i6 <= i || i11 <= i3) {
                    break;
                }
                if (!s54Var.areItemsTheSame(i6 - 1, i11 - 1)) {
                    break;
                }
                i6--;
                i11--;
            }
            nr1.m3468setimpl(iArr2, i10, i6);
            if (z && (i7 = i8 - i10) >= i9 && i7 <= i5) {
                if (nr1.m3465getimpl(iArr, i7) >= i6) {
                    fillSnake(i6, i11, iM3465getimpl, i12, true, iArr3);
                    return true;
                }
            }
        }
        return false;
    }

    private static final av7 calculateDiff(int i, int i2, s54 s54Var) {
        int i3 = ((i + i2) + 1) / 2;
        av7 av7Var = new av7(i3 * 3);
        av7 av7Var2 = new av7(i3 * 4);
        av7Var2.pushRange(0, i, 0, i2);
        int i4 = (i3 * 2) + 1;
        int[] iArrM3462constructorimpl = nr1.m3462constructorimpl(new int[i4]);
        int[] iArrM3462constructorimpl2 = nr1.m3462constructorimpl(new int[i4]);
        int[] iArrM5583constructorimpl = z5f.m5583constructorimpl(new int[5]);
        while (av7Var2.isNotEmpty()) {
            int iPop = av7Var2.pop();
            int iPop2 = av7Var2.pop();
            int iPop3 = av7Var2.pop();
            int iPop4 = av7Var2.pop();
            int[] iArr = iArrM3462constructorimpl;
            int[] iArr2 = iArrM3462constructorimpl2;
            if (m4007midPointq5eDKzI(iPop4, iPop3, iPop2, iPop, s54Var, iArrM3462constructorimpl, iArrM3462constructorimpl2, iArrM5583constructorimpl)) {
                if (z5f.m5586getDiagonalSizeimpl(iArrM5583constructorimpl) > 0) {
                    z5f.m5581addDiagonalToStackimpl(iArrM5583constructorimpl, av7Var);
                }
                av7Var2.pushRange(iPop4, z5f.m5591getStartXimpl(iArrM5583constructorimpl), iPop2, z5f.m5592getStartYimpl(iArrM5583constructorimpl));
                av7Var2.pushRange(z5f.m5587getEndXimpl(iArrM5583constructorimpl), iPop3, z5f.m5588getEndYimpl(iArrM5583constructorimpl), iPop);
            }
            iArrM3462constructorimpl = iArr;
            iArrM3462constructorimpl2 = iArr2;
        }
        av7Var.sortDiagonals();
        av7Var.pushDiagonal(i, i2, 0);
        return av7Var;
    }

    public static final void executeDiff(int i, int i2, @dza s54 s54Var) {
        applyDiff(calculateDiff(i, i2, s54Var), s54Var);
    }

    public static final void fillSnake(int i, int i2, int i3, int i4, boolean z, @dza int[] iArr) {
        iArr[0] = i;
        iArr[1] = i2;
        iArr[2] = i3;
        iArr[3] = i4;
        iArr[4] = z ? 1 : 0;
    }

    /* JADX INFO: renamed from: forward-4l5_RBY, reason: not valid java name */
    private static final boolean m4006forward4l5_RBY(int i, int i2, int i3, int i4, s54 s54Var, int[] iArr, int[] iArr2, int i5, int[] iArr3) {
        int iM3465getimpl;
        int i6;
        int i7;
        int i8 = (i2 - i) - (i4 - i3);
        boolean z = Math.abs(i8) % 2 == 1;
        int i9 = -i5;
        for (int i10 = i9; i10 <= i5; i10 += 2) {
            if (i10 == i9 || (i10 != i5 && nr1.m3465getimpl(iArr, i10 + 1) > nr1.m3465getimpl(iArr, i10 - 1))) {
                iM3465getimpl = nr1.m3465getimpl(iArr, i10 + 1);
                i6 = iM3465getimpl;
            } else {
                iM3465getimpl = nr1.m3465getimpl(iArr, i10 - 1);
                i6 = iM3465getimpl + 1;
            }
            int i11 = (i3 + (i6 - i)) - i10;
            int i12 = (i5 == 0 || i6 != iM3465getimpl) ? i11 : i11 - 1;
            while (true) {
                if (i6 >= i2 || i11 >= i4) {
                    break;
                }
                if (!s54Var.areItemsTheSame(i6, i11)) {
                    break;
                }
                i6++;
                i11++;
            }
            nr1.m3468setimpl(iArr, i10, i6);
            if (z && (i7 = i8 - i10) >= i9 + 1 && i7 <= i5 - 1) {
                if (nr1.m3465getimpl(iArr2, i7) <= i6) {
                    fillSnake(iM3465getimpl, i12, i6, i11, false, iArr3);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: midPoint-q5eDKzI, reason: not valid java name */
    private static final boolean m4007midPointq5eDKzI(int i, int i2, int i3, int i4, s54 s54Var, int[] iArr, int[] iArr2, int[] iArr3) {
        int i5 = i2 - i;
        int i6 = i4 - i3;
        if (i5 >= 1 && i6 >= 1) {
            int i7 = ((i5 + i6) + 1) / 2;
            nr1.m3468setimpl(iArr, 1, i);
            nr1.m3468setimpl(iArr2, 1, i2);
            int i8 = 0;
            while (i8 < i7) {
                int i9 = i8;
                if (m4006forward4l5_RBY(i, i2, i3, i4, s54Var, iArr, iArr2, i8, iArr3) || m4005backward4l5_RBY(i, i2, i3, i4, s54Var, iArr, iArr2, i9, iArr3)) {
                    return true;
                }
                i8 = i9 + 1;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void swap(int[] iArr, int i, int i2) {
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
    }
}
