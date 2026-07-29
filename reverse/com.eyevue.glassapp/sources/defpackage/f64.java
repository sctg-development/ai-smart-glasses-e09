package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class f64 {
    public static final boolean a = false;
    public static final boolean b = false;
    public static final boolean d = true;
    public static wt0.a c = new wt0.a();
    public static int e = 0;
    public static int f = 0;

    private static boolean canMeasure(int i, iu2 iu2Var) {
        iu2.b bVar;
        iu2.b bVar2;
        iu2.b horizontalDimensionBehaviour = iu2Var.getHorizontalDimensionBehaviour();
        iu2.b verticalDimensionBehaviour = iu2Var.getVerticalDimensionBehaviour();
        ju2 ju2Var = iu2Var.getParent() != null ? (ju2) iu2Var.getParent() : null;
        if (ju2Var != null) {
            ju2Var.getHorizontalDimensionBehaviour();
            iu2.b bVar3 = iu2.b.FIXED;
        }
        if (ju2Var != null) {
            ju2Var.getVerticalDimensionBehaviour();
            iu2.b bVar4 = iu2.b.FIXED;
        }
        iu2.b bVar5 = iu2.b.FIXED;
        boolean z = horizontalDimensionBehaviour == bVar5 || iu2Var.isResolvedHorizontally() || horizontalDimensionBehaviour == iu2.b.WRAP_CONTENT || (horizontalDimensionBehaviour == (bVar2 = iu2.b.MATCH_CONSTRAINT) && iu2Var.w == 0 && iu2Var.f0 == 0.0f && iu2Var.hasDanglingDimension(0)) || (horizontalDimensionBehaviour == bVar2 && iu2Var.w == 1 && iu2Var.hasResolvedTargets(0, iu2Var.getWidth()));
        boolean z2 = verticalDimensionBehaviour == bVar5 || iu2Var.isResolvedVertically() || verticalDimensionBehaviour == iu2.b.WRAP_CONTENT || (verticalDimensionBehaviour == (bVar = iu2.b.MATCH_CONSTRAINT) && iu2Var.x == 0 && iu2Var.f0 == 0.0f && iu2Var.hasDanglingDimension(1)) || (verticalDimensionBehaviour == bVar && iu2Var.x == 1 && iu2Var.hasResolvedTargets(1, iu2Var.getHeight()));
        if (iu2Var.f0 <= 0.0f || !(z || z2)) {
            return z && z2;
        }
        return true;
    }

    private static void horizontalSolvingPass(int i, iu2 iu2Var, wt0.b bVar, boolean z) {
        cu2 cu2Var;
        cu2 cu2Var2;
        cu2 cu2Var3;
        cu2 cu2Var4;
        if (iu2Var.isHorizontalSolvingPassDone()) {
            return;
        }
        boolean z2 = true;
        e++;
        if (!(iu2Var instanceof ju2) && iu2Var.isMeasureRequested()) {
            int i2 = i + 1;
            if (canMeasure(i2, iu2Var)) {
                ju2.measure(i2, iu2Var, bVar, new wt0.a(), wt0.a.k);
            }
        }
        cu2 anchor = iu2Var.getAnchor(cu2.b.LEFT);
        cu2 anchor2 = iu2Var.getAnchor(cu2.b.RIGHT);
        int finalValue = anchor.getFinalValue();
        int finalValue2 = anchor2.getFinalValue();
        if (anchor.getDependents() != null && anchor.hasFinalValue()) {
            Iterator<cu2> it = anchor.getDependents().iterator();
            while (it.hasNext()) {
                cu2 next = it.next();
                iu2 iu2Var2 = next.d;
                int i3 = i + 1;
                boolean zCanMeasure = canMeasure(i3, iu2Var2);
                if (iu2Var2.isMeasureRequested() && zCanMeasure) {
                    ju2.measure(i3, iu2Var2, bVar, new wt0.a(), wt0.a.k);
                }
                boolean z3 = ((next == iu2Var2.Q && (cu2Var4 = iu2Var2.S.f) != null && cu2Var4.hasFinalValue()) || (next == iu2Var2.S && (cu2Var3 = iu2Var2.Q.f) != null && cu2Var3.hasFinalValue())) ? z2 : false;
                iu2.b horizontalDimensionBehaviour = iu2Var2.getHorizontalDimensionBehaviour();
                iu2.b bVar2 = iu2.b.MATCH_CONSTRAINT;
                if (horizontalDimensionBehaviour != bVar2 || zCanMeasure) {
                    if (!iu2Var2.isMeasureRequested()) {
                        cu2 cu2Var5 = iu2Var2.Q;
                        if (next == cu2Var5 && iu2Var2.S.f == null) {
                            int margin = cu2Var5.getMargin() + finalValue;
                            iu2Var2.setFinalHorizontal(margin, iu2Var2.getWidth() + margin);
                            horizontalSolvingPass(i3, iu2Var2, bVar, z);
                        } else {
                            cu2 cu2Var6 = iu2Var2.S;
                            if (next == cu2Var6 && cu2Var5.f == null) {
                                int margin2 = finalValue - cu2Var6.getMargin();
                                iu2Var2.setFinalHorizontal(margin2 - iu2Var2.getWidth(), margin2);
                                horizontalSolvingPass(i3, iu2Var2, bVar, z);
                            } else if (z3 && !iu2Var2.isInHorizontalChain()) {
                                solveHorizontalCenterConstraints(i3, bVar, iu2Var2, z);
                            }
                        }
                    }
                } else if (iu2Var2.getHorizontalDimensionBehaviour() == bVar2 && iu2Var2.A >= 0 && iu2Var2.z >= 0 && ((iu2Var2.getVisibility() == 8 || (iu2Var2.w == 0 && iu2Var2.getDimensionRatio() == 0.0f)) && !iu2Var2.isInHorizontalChain() && !iu2Var2.isInVirtualLayout() && z3 && !iu2Var2.isInHorizontalChain())) {
                    solveHorizontalMatchConstraint(i3, iu2Var, bVar, iu2Var2, z);
                }
                z2 = true;
            }
        }
        if (iu2Var instanceof a17) {
            return;
        }
        if (anchor2.getDependents() != null && anchor2.hasFinalValue()) {
            Iterator<cu2> it2 = anchor2.getDependents().iterator();
            while (it2.hasNext()) {
                cu2 next2 = it2.next();
                iu2 iu2Var3 = next2.d;
                int i4 = i + 1;
                boolean zCanMeasure2 = canMeasure(i4, iu2Var3);
                if (iu2Var3.isMeasureRequested() && zCanMeasure2) {
                    ju2.measure(i4, iu2Var3, bVar, new wt0.a(), wt0.a.k);
                }
                boolean z4 = (next2 == iu2Var3.Q && (cu2Var2 = iu2Var3.S.f) != null && cu2Var2.hasFinalValue()) || (next2 == iu2Var3.S && (cu2Var = iu2Var3.Q.f) != null && cu2Var.hasFinalValue());
                iu2.b horizontalDimensionBehaviour2 = iu2Var3.getHorizontalDimensionBehaviour();
                iu2.b bVar3 = iu2.b.MATCH_CONSTRAINT;
                if (horizontalDimensionBehaviour2 != bVar3 || zCanMeasure2) {
                    if (!iu2Var3.isMeasureRequested()) {
                        cu2 cu2Var7 = iu2Var3.Q;
                        if (next2 == cu2Var7 && iu2Var3.S.f == null) {
                            int margin3 = cu2Var7.getMargin() + finalValue2;
                            iu2Var3.setFinalHorizontal(margin3, iu2Var3.getWidth() + margin3);
                            horizontalSolvingPass(i4, iu2Var3, bVar, z);
                        } else {
                            cu2 cu2Var8 = iu2Var3.S;
                            if (next2 == cu2Var8 && cu2Var7.f == null) {
                                int margin4 = finalValue2 - cu2Var8.getMargin();
                                iu2Var3.setFinalHorizontal(margin4 - iu2Var3.getWidth(), margin4);
                                horizontalSolvingPass(i4, iu2Var3, bVar, z);
                            } else if (z4 && !iu2Var3.isInHorizontalChain()) {
                                solveHorizontalCenterConstraints(i4, bVar, iu2Var3, z);
                            }
                        }
                    }
                } else if (iu2Var3.getHorizontalDimensionBehaviour() == bVar3 && iu2Var3.A >= 0 && iu2Var3.z >= 0 && (iu2Var3.getVisibility() == 8 || (iu2Var3.w == 0 && iu2Var3.getDimensionRatio() == 0.0f))) {
                    if (!iu2Var3.isInHorizontalChain() && !iu2Var3.isInVirtualLayout() && z4 && !iu2Var3.isInHorizontalChain()) {
                        solveHorizontalMatchConstraint(i4, iu2Var, bVar, iu2Var3, z);
                    }
                }
            }
        }
        iu2Var.markHorizontalSolvingPassDone();
    }

    public static String ls(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(ou6.a.d);
        }
        sb.append("+-(" + i + ") ");
        return sb.toString();
    }

    private static void solveBarrier(int i, ao0 ao0Var, wt0.b bVar, int i2, boolean z) {
        if (ao0Var.allSolved()) {
            if (i2 == 0) {
                horizontalSolvingPass(i + 1, ao0Var, bVar, z);
            } else {
                verticalSolvingPass(i + 1, ao0Var, bVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019c  */
    /* JADX WARN: Code duplicated, block: B:105:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:112:0x01db  */
    /* JADX WARN: Code duplicated, block: B:114:0x01df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x01e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x01e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:118:0x0206  */
    /* JADX WARN: Code duplicated, block: B:120:0x0227 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:122:0x0229 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0123  */
    /* JADX WARN: Code duplicated, block: B:81:0x0128  */
    /* JADX WARN: Code duplicated, block: B:84:0x0136  */
    /* JADX WARN: Code duplicated, block: B:85:0x013f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0150 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0152  */
    /* JADX WARN: Code duplicated, block: B:91:0x0158  */
    /* JADX WARN: Code duplicated, block: B:93:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0162  */
    /* JADX WARN: Code duplicated, block: B:95:0x016d  */
    /* JADX WARN: Code duplicated, block: B:97:0x017b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0186  */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v7, types: [boolean, int] */
    public static boolean solveChain(ju2 ju2Var, yt8 yt8Var, int i, int i2, qr1 qr1Var, boolean z, boolean z2, boolean z3) {
        int finalValue;
        int finalValue2;
        int finalValue3;
        int i3;
        int margin;
        iu2 iu2Var;
        boolean z4;
        ?? r2;
        int margin2;
        int height;
        cu2 cu2Var;
        iu2 iu2Var2;
        cu2 cu2Var2;
        float verticalBiasPercent;
        int i4;
        if (z3) {
            return false;
        }
        if (i == 0) {
            if (!ju2Var.isResolvedHorizontally()) {
                return false;
            }
        } else if (!ju2Var.isResolvedVertically()) {
            return false;
        }
        boolean zIsRtl = ju2Var.isRtl();
        iu2 first = qr1Var.getFirst();
        iu2 last = qr1Var.getLast();
        iu2 firstVisibleWidget = qr1Var.getFirstVisibleWidget();
        iu2 lastVisibleWidget = qr1Var.getLastVisibleWidget();
        iu2 head = qr1Var.getHead();
        cu2 cu2Var3 = first.Y[i2];
        int i5 = i2 + 1;
        cu2 cu2Var4 = last.Y[i5];
        cu2 cu2Var5 = cu2Var3.f;
        if (cu2Var5 == null || cu2Var4.f == null || !cu2Var5.hasFinalValue() || !cu2Var4.f.hasFinalValue() || firstVisibleWidget == null || lastVisibleWidget == null || (finalValue3 = (finalValue2 = cu2Var4.f.getFinalValue() - lastVisibleWidget.Y[i5].getMargin()) - (finalValue = cu2Var3.f.getFinalValue() + firstVisibleWidget.Y[i2].getMargin())) <= 0) {
            return false;
        }
        wt0.a aVar = new wt0.a();
        boolean z5 = false;
        int i6 = 0;
        int i7 = 0;
        int margin3 = 0;
        iu2 iu2Var3 = first;
        while (true) {
            iu2 iu2Var4 = null;
            if (z5) {
                iu2 iu2Var5 = first;
                if (i6 == 0 || i6 != i7 || finalValue3 < margin3) {
                    return false;
                }
                int i8 = finalValue3 - margin3;
                if (!z) {
                    if (z2 && i6 > 2) {
                        i3 = 1;
                        i8 = (i8 / i6) - 1;
                    }
                    if (i6 == i3) {
                        if (i == 0) {
                            verticalBiasPercent = head.getHorizontalBiasPercent();
                        } else {
                            verticalBiasPercent = head.getVerticalBiasPercent();
                        }
                        i4 = (int) (finalValue + 0.5f + (i8 * verticalBiasPercent));
                        if (i == 0) {
                            firstVisibleWidget.setFinalHorizontal(i4, firstVisibleWidget.getWidth() + i4);
                        } else {
                            firstVisibleWidget.setFinalVertical(i4, firstVisibleWidget.getHeight() + i4);
                        }
                        horizontalSolvingPass(1, firstVisibleWidget, ju2Var.getMeasurer(), zIsRtl);
                        return true;
                    }
                    if (z) {
                        if (z2) {
                            return true;
                        }
                        if (i6 == 2) {
                            return false;
                        }
                        if (i == 0) {
                            firstVisibleWidget.setFinalHorizontal(finalValue, firstVisibleWidget.getWidth() + finalValue);
                            lastVisibleWidget.setFinalHorizontal(finalValue2 - lastVisibleWidget.getWidth(), finalValue2);
                            horizontalSolvingPass(1, firstVisibleWidget, ju2Var.getMeasurer(), zIsRtl);
                            horizontalSolvingPass(1, lastVisibleWidget, ju2Var.getMeasurer(), zIsRtl);
                            return true;
                        }
                        firstVisibleWidget.setFinalVertical(finalValue, firstVisibleWidget.getHeight() + finalValue);
                        lastVisibleWidget.setFinalVertical(finalValue2 - lastVisibleWidget.getHeight(), finalValue2);
                        verticalSolvingPass(1, firstVisibleWidget, ju2Var.getMeasurer());
                        verticalSolvingPass(1, lastVisibleWidget, ju2Var.getMeasurer());
                        return true;
                    }
                    margin = finalValue + i8;
                    iu2Var = iu2Var5;
                    z4 = false;
                    while (!z4) {
                        if (iu2Var.getVisibility() == 8) {
                            margin2 = margin + iu2Var.Y[i2].getMargin();
                            if (i == 0) {
                                r2 = i3;
                                iu2Var.setFinalHorizontal(margin2, iu2Var.getWidth() + margin2);
                                horizontalSolvingPass(1, iu2Var, ju2Var.getMeasurer(), zIsRtl);
                                height = iu2Var.getWidth();
                            } else {
                                r2 = i3;
                                iu2Var.setFinalVertical(margin2, iu2Var.getHeight() + margin2);
                                verticalSolvingPass(1, iu2Var, ju2Var.getMeasurer());
                                height = iu2Var.getHeight();
                            }
                            margin = margin2 + height + iu2Var.Y[i5].getMargin() + i8;
                        } else if (i == 0) {
                            iu2Var.setFinalHorizontal(margin, margin);
                            horizontalSolvingPass(r2, iu2Var, ju2Var.getMeasurer(), zIsRtl);
                        } else {
                            iu2Var.setFinalVertical(margin, margin);
                            verticalSolvingPass(r2, iu2Var, ju2Var.getMeasurer());
                        }
                        iu2Var.addToSolver(yt8Var, false);
                        cu2Var = iu2Var.Y[i5].f;
                        if (cu2Var != null) {
                            iu2Var2 = cu2Var.d;
                            cu2Var2 = iu2Var2.Y[i2].f;
                            if (cu2Var2 != null || cu2Var2.d != iu2Var) {
                                iu2Var2 = null;
                            }
                        } else {
                            iu2Var2 = null;
                        }
                        if (iu2Var2 != null) {
                            iu2Var = iu2Var2;
                        } else {
                            z4 = true;
                        }
                        r2 = 1;
                    }
                    r2 = i3;
                    return r2;
                }
                i8 /= i6 + 1;
                i3 = 1;
                if (i6 == i3) {
                    if (i == 0) {
                        verticalBiasPercent = head.getHorizontalBiasPercent();
                    } else {
                        verticalBiasPercent = head.getVerticalBiasPercent();
                    }
                    i4 = (int) (finalValue + 0.5f + (i8 * verticalBiasPercent));
                    if (i == 0) {
                        firstVisibleWidget.setFinalHorizontal(i4, firstVisibleWidget.getWidth() + i4);
                    } else {
                        firstVisibleWidget.setFinalVertical(i4, firstVisibleWidget.getHeight() + i4);
                    }
                    horizontalSolvingPass(1, firstVisibleWidget, ju2Var.getMeasurer(), zIsRtl);
                    return true;
                }
                if (z) {
                    if (z2) {
                        return true;
                    }
                    if (i6 == 2) {
                        return false;
                    }
                    if (i == 0) {
                        firstVisibleWidget.setFinalHorizontal(finalValue, firstVisibleWidget.getWidth() + finalValue);
                        lastVisibleWidget.setFinalHorizontal(finalValue2 - lastVisibleWidget.getWidth(), finalValue2);
                        horizontalSolvingPass(1, firstVisibleWidget, ju2Var.getMeasurer(), zIsRtl);
                        horizontalSolvingPass(1, lastVisibleWidget, ju2Var.getMeasurer(), zIsRtl);
                        return true;
                    }
                    firstVisibleWidget.setFinalVertical(finalValue, firstVisibleWidget.getHeight() + finalValue);
                    lastVisibleWidget.setFinalVertical(finalValue2 - lastVisibleWidget.getHeight(), finalValue2);
                    verticalSolvingPass(1, firstVisibleWidget, ju2Var.getMeasurer());
                    verticalSolvingPass(1, lastVisibleWidget, ju2Var.getMeasurer());
                    return true;
                }
                margin = finalValue + i8;
                iu2Var = iu2Var5;
                z4 = false;
                while (!z4) {
                    if (iu2Var.getVisibility() == 8) {
                        margin2 = margin + iu2Var.Y[i2].getMargin();
                        if (i == 0) {
                            r2 = i3;
                            iu2Var.setFinalHorizontal(margin2, iu2Var.getWidth() + margin2);
                            horizontalSolvingPass(1, iu2Var, ju2Var.getMeasurer(), zIsRtl);
                            height = iu2Var.getWidth();
                        } else {
                            r2 = i3;
                            iu2Var.setFinalVertical(margin2, iu2Var.getHeight() + margin2);
                            verticalSolvingPass(1, iu2Var, ju2Var.getMeasurer());
                            height = iu2Var.getHeight();
                        }
                        margin = margin2 + height + iu2Var.Y[i5].getMargin() + i8;
                    } else if (i == 0) {
                        iu2Var.setFinalHorizontal(margin, margin);
                        horizontalSolvingPass(r2, iu2Var, ju2Var.getMeasurer(), zIsRtl);
                    } else {
                        iu2Var.setFinalVertical(margin, margin);
                        verticalSolvingPass(r2, iu2Var, ju2Var.getMeasurer());
                    }
                    iu2Var.addToSolver(yt8Var, false);
                    cu2Var = iu2Var.Y[i5].f;
                    if (cu2Var != null) {
                        iu2Var2 = cu2Var.d;
                        cu2Var2 = iu2Var2.Y[i2].f;
                        if (cu2Var2 != null) {
                            iu2Var2 = null;
                        } else {
                            iu2Var2 = null;
                        }
                    } else {
                        iu2Var2 = null;
                    }
                    if (iu2Var2 != null) {
                        iu2Var = iu2Var2;
                    } else {
                        z4 = true;
                    }
                    r2 = 1;
                }
                r2 = i3;
                return r2;
            }
            if (!canMeasure(1, iu2Var3)) {
                return false;
            }
            iu2 iu2Var6 = first;
            if (iu2Var3.b0[i] == iu2.b.MATCH_CONSTRAINT) {
                return false;
            }
            if (iu2Var3.isMeasureRequested()) {
                ju2.measure(1, iu2Var3, ju2Var.getMeasurer(), aVar, wt0.a.k);
            }
            margin3 = margin3 + iu2Var3.Y[i2].getMargin() + (i == 0 ? iu2Var3.getWidth() : iu2Var3.getHeight()) + iu2Var3.Y[i5].getMargin();
            i7++;
            if (iu2Var3.getVisibility() != 8) {
                i6++;
            }
            cu2 cu2Var6 = iu2Var3.Y[i5].f;
            if (cu2Var6 != null) {
                iu2 iu2Var7 = cu2Var6.d;
                cu2 cu2Var7 = iu2Var7.Y[i2].f;
                if (cu2Var7 != null && cu2Var7.d == iu2Var3) {
                    iu2Var4 = iu2Var7;
                }
            }
            if (iu2Var4 != null) {
                iu2Var3 = iu2Var4;
                z5 = z5;
            } else {
                z5 = true;
            }
            first = iu2Var6;
        }
    }

    private static void solveHorizontalCenterConstraints(int i, wt0.b bVar, iu2 iu2Var, boolean z) {
        float horizontalBiasPercent = iu2Var.getHorizontalBiasPercent();
        int finalValue = iu2Var.Q.f.getFinalValue();
        int finalValue2 = iu2Var.S.f.getFinalValue();
        int margin = iu2Var.Q.getMargin() + finalValue;
        int margin2 = finalValue2 - iu2Var.S.getMargin();
        if (finalValue == finalValue2) {
            horizontalBiasPercent = 0.5f;
        } else {
            finalValue = margin;
            finalValue2 = margin2;
        }
        int width = iu2Var.getWidth();
        int i2 = (finalValue2 - finalValue) - width;
        if (finalValue > finalValue2) {
            i2 = (finalValue - finalValue2) - width;
        }
        int i3 = ((int) (i2 > 0 ? (horizontalBiasPercent * i2) + 0.5f : horizontalBiasPercent * i2)) + finalValue;
        int i4 = i3 + width;
        if (finalValue > finalValue2) {
            i4 = i3 - width;
        }
        iu2Var.setFinalHorizontal(i3, i4);
        horizontalSolvingPass(i + 1, iu2Var, bVar, z);
    }

    private static void solveHorizontalMatchConstraint(int i, iu2 iu2Var, wt0.b bVar, iu2 iu2Var2, boolean z) {
        float horizontalBiasPercent = iu2Var2.getHorizontalBiasPercent();
        int finalValue = iu2Var2.Q.f.getFinalValue() + iu2Var2.Q.getMargin();
        int finalValue2 = iu2Var2.S.f.getFinalValue() - iu2Var2.S.getMargin();
        if (finalValue2 >= finalValue) {
            int width = iu2Var2.getWidth();
            if (iu2Var2.getVisibility() != 8) {
                int i2 = iu2Var2.w;
                if (i2 == 2) {
                    width = (int) (iu2Var2.getHorizontalBiasPercent() * 0.5f * (iu2Var instanceof ju2 ? iu2Var.getWidth() : iu2Var.getParent().getWidth()));
                } else if (i2 == 0) {
                    width = finalValue2 - finalValue;
                }
                width = Math.max(iu2Var2.z, width);
                int i3 = iu2Var2.A;
                if (i3 > 0) {
                    width = Math.min(i3, width);
                }
            }
            int i4 = finalValue + ((int) ((horizontalBiasPercent * ((finalValue2 - finalValue) - width)) + 0.5f));
            iu2Var2.setFinalHorizontal(i4, width + i4);
            horizontalSolvingPass(i + 1, iu2Var2, bVar, z);
        }
    }

    private static void solveVerticalCenterConstraints(int i, wt0.b bVar, iu2 iu2Var) {
        float verticalBiasPercent = iu2Var.getVerticalBiasPercent();
        int finalValue = iu2Var.R.f.getFinalValue();
        int finalValue2 = iu2Var.T.f.getFinalValue();
        int margin = iu2Var.R.getMargin() + finalValue;
        int margin2 = finalValue2 - iu2Var.T.getMargin();
        if (finalValue == finalValue2) {
            verticalBiasPercent = 0.5f;
        } else {
            finalValue = margin;
            finalValue2 = margin2;
        }
        int height = iu2Var.getHeight();
        int i2 = (finalValue2 - finalValue) - height;
        if (finalValue > finalValue2) {
            i2 = (finalValue - finalValue2) - height;
        }
        int i3 = (int) (i2 > 0 ? (verticalBiasPercent * i2) + 0.5f : verticalBiasPercent * i2);
        int i4 = finalValue + i3;
        int i5 = i4 + height;
        if (finalValue > finalValue2) {
            i4 = finalValue - i3;
            i5 = i4 - height;
        }
        iu2Var.setFinalVertical(i4, i5);
        verticalSolvingPass(i + 1, iu2Var, bVar);
    }

    private static void solveVerticalMatchConstraint(int i, iu2 iu2Var, wt0.b bVar, iu2 iu2Var2) {
        float verticalBiasPercent = iu2Var2.getVerticalBiasPercent();
        int finalValue = iu2Var2.R.f.getFinalValue() + iu2Var2.R.getMargin();
        int finalValue2 = iu2Var2.T.f.getFinalValue() - iu2Var2.T.getMargin();
        if (finalValue2 >= finalValue) {
            int height = iu2Var2.getHeight();
            if (iu2Var2.getVisibility() != 8) {
                int i2 = iu2Var2.x;
                if (i2 == 2) {
                    height = (int) (verticalBiasPercent * 0.5f * (iu2Var instanceof ju2 ? iu2Var.getHeight() : iu2Var.getParent().getHeight()));
                } else if (i2 == 0) {
                    height = finalValue2 - finalValue;
                }
                height = Math.max(iu2Var2.C, height);
                int i3 = iu2Var2.D;
                if (i3 > 0) {
                    height = Math.min(i3, height);
                }
            }
            int i4 = finalValue + ((int) ((verticalBiasPercent * ((finalValue2 - finalValue) - height)) + 0.5f));
            iu2Var2.setFinalVertical(i4, height + i4);
            verticalSolvingPass(i + 1, iu2Var2, bVar);
        }
    }

    public static void solvingPass(ju2 ju2Var, wt0.b bVar) {
        iu2.b horizontalDimensionBehaviour = ju2Var.getHorizontalDimensionBehaviour();
        iu2.b verticalDimensionBehaviour = ju2Var.getVerticalDimensionBehaviour();
        e = 0;
        f = 0;
        ju2Var.resetFinalResolution();
        ArrayList<iu2> children = ju2Var.getChildren();
        int size = children.size();
        for (int i = 0; i < size; i++) {
            children.get(i).resetFinalResolution();
        }
        boolean zIsRtl = ju2Var.isRtl();
        if (horizontalDimensionBehaviour == iu2.b.FIXED) {
            ju2Var.setFinalHorizontal(0, ju2Var.getWidth());
        } else {
            ju2Var.setFinalLeft(0);
        }
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            iu2 iu2Var = children.get(i2);
            if (iu2Var instanceof a17) {
                a17 a17Var = (a17) iu2Var;
                if (a17Var.getOrientation() == 1) {
                    if (a17Var.getRelativeBegin() != -1) {
                        a17Var.setFinalValue(a17Var.getRelativeBegin());
                    } else if (a17Var.getRelativeEnd() != -1 && ju2Var.isResolvedHorizontally()) {
                        a17Var.setFinalValue(ju2Var.getWidth() - a17Var.getRelativeEnd());
                    } else if (ju2Var.isResolvedHorizontally()) {
                        a17Var.setFinalValue((int) ((a17Var.getRelativePercent() * ju2Var.getWidth()) + 0.5f));
                    }
                    z = true;
                }
            } else if ((iu2Var instanceof ao0) && ((ao0) iu2Var).getOrientation() == 0) {
                z2 = true;
            }
        }
        if (z) {
            for (int i3 = 0; i3 < size; i3++) {
                iu2 iu2Var2 = children.get(i3);
                if (iu2Var2 instanceof a17) {
                    a17 a17Var2 = (a17) iu2Var2;
                    if (a17Var2.getOrientation() == 1) {
                        horizontalSolvingPass(0, a17Var2, bVar, zIsRtl);
                    }
                }
            }
        }
        horizontalSolvingPass(0, ju2Var, bVar, zIsRtl);
        if (z2) {
            for (int i4 = 0; i4 < size; i4++) {
                iu2 iu2Var3 = children.get(i4);
                if (iu2Var3 instanceof ao0) {
                    ao0 ao0Var = (ao0) iu2Var3;
                    if (ao0Var.getOrientation() == 0) {
                        solveBarrier(0, ao0Var, bVar, 0, zIsRtl);
                    }
                }
            }
        }
        if (verticalDimensionBehaviour == iu2.b.FIXED) {
            ju2Var.setFinalVertical(0, ju2Var.getHeight());
        } else {
            ju2Var.setFinalTop(0);
        }
        boolean z3 = false;
        boolean z4 = false;
        for (int i5 = 0; i5 < size; i5++) {
            iu2 iu2Var4 = children.get(i5);
            if (iu2Var4 instanceof a17) {
                a17 a17Var3 = (a17) iu2Var4;
                if (a17Var3.getOrientation() == 0) {
                    if (a17Var3.getRelativeBegin() != -1) {
                        a17Var3.setFinalValue(a17Var3.getRelativeBegin());
                    } else if (a17Var3.getRelativeEnd() != -1 && ju2Var.isResolvedVertically()) {
                        a17Var3.setFinalValue(ju2Var.getHeight() - a17Var3.getRelativeEnd());
                    } else if (ju2Var.isResolvedVertically()) {
                        a17Var3.setFinalValue((int) ((a17Var3.getRelativePercent() * ju2Var.getHeight()) + 0.5f));
                    }
                    z3 = true;
                }
            } else if ((iu2Var4 instanceof ao0) && ((ao0) iu2Var4).getOrientation() == 1) {
                z4 = true;
            }
        }
        if (z3) {
            for (int i6 = 0; i6 < size; i6++) {
                iu2 iu2Var5 = children.get(i6);
                if (iu2Var5 instanceof a17) {
                    a17 a17Var4 = (a17) iu2Var5;
                    if (a17Var4.getOrientation() == 0) {
                        verticalSolvingPass(1, a17Var4, bVar);
                    }
                }
            }
        }
        verticalSolvingPass(0, ju2Var, bVar);
        if (z4) {
            for (int i7 = 0; i7 < size; i7++) {
                iu2 iu2Var6 = children.get(i7);
                if (iu2Var6 instanceof ao0) {
                    ao0 ao0Var2 = (ao0) iu2Var6;
                    if (ao0Var2.getOrientation() == 1) {
                        solveBarrier(0, ao0Var2, bVar, 1, zIsRtl);
                    }
                }
            }
        }
        for (int i8 = 0; i8 < size; i8++) {
            iu2 iu2Var7 = children.get(i8);
            if (iu2Var7.isMeasureRequested() && canMeasure(0, iu2Var7)) {
                ju2.measure(0, iu2Var7, bVar, c, wt0.a.k);
                if (!(iu2Var7 instanceof a17)) {
                    horizontalSolvingPass(0, iu2Var7, bVar, zIsRtl);
                    verticalSolvingPass(0, iu2Var7, bVar);
                } else if (((a17) iu2Var7).getOrientation() == 0) {
                    verticalSolvingPass(0, iu2Var7, bVar);
                } else {
                    horizontalSolvingPass(0, iu2Var7, bVar, zIsRtl);
                }
            }
        }
    }

    private static void verticalSolvingPass(int i, iu2 iu2Var, wt0.b bVar) {
        cu2 cu2Var;
        cu2 cu2Var2;
        cu2 cu2Var3;
        cu2 cu2Var4;
        if (iu2Var.isVerticalSolvingPassDone()) {
            return;
        }
        f++;
        if (!(iu2Var instanceof ju2) && iu2Var.isMeasureRequested()) {
            int i2 = i + 1;
            if (canMeasure(i2, iu2Var)) {
                ju2.measure(i2, iu2Var, bVar, new wt0.a(), wt0.a.k);
            }
        }
        cu2 anchor = iu2Var.getAnchor(cu2.b.TOP);
        cu2 anchor2 = iu2Var.getAnchor(cu2.b.BOTTOM);
        int finalValue = anchor.getFinalValue();
        int finalValue2 = anchor2.getFinalValue();
        if (anchor.getDependents() != null && anchor.hasFinalValue()) {
            Iterator<cu2> it = anchor.getDependents().iterator();
            while (it.hasNext()) {
                cu2 next = it.next();
                iu2 iu2Var2 = next.d;
                int i3 = i + 1;
                boolean zCanMeasure = canMeasure(i3, iu2Var2);
                if (iu2Var2.isMeasureRequested() && zCanMeasure) {
                    ju2.measure(i3, iu2Var2, bVar, new wt0.a(), wt0.a.k);
                }
                boolean z = (next == iu2Var2.R && (cu2Var4 = iu2Var2.T.f) != null && cu2Var4.hasFinalValue()) || (next == iu2Var2.T && (cu2Var3 = iu2Var2.R.f) != null && cu2Var3.hasFinalValue());
                iu2.b verticalDimensionBehaviour = iu2Var2.getVerticalDimensionBehaviour();
                iu2.b bVar2 = iu2.b.MATCH_CONSTRAINT;
                if (verticalDimensionBehaviour != bVar2 || zCanMeasure) {
                    if (!iu2Var2.isMeasureRequested()) {
                        cu2 cu2Var5 = iu2Var2.R;
                        if (next == cu2Var5 && iu2Var2.T.f == null) {
                            int margin = cu2Var5.getMargin() + finalValue;
                            iu2Var2.setFinalVertical(margin, iu2Var2.getHeight() + margin);
                            verticalSolvingPass(i3, iu2Var2, bVar);
                        } else {
                            cu2 cu2Var6 = iu2Var2.T;
                            if (next == cu2Var6 && cu2Var5.f == null) {
                                int margin2 = finalValue - cu2Var6.getMargin();
                                iu2Var2.setFinalVertical(margin2 - iu2Var2.getHeight(), margin2);
                                verticalSolvingPass(i3, iu2Var2, bVar);
                            } else if (z && !iu2Var2.isInVerticalChain()) {
                                solveVerticalCenterConstraints(i3, bVar, iu2Var2);
                            }
                        }
                    }
                } else if (iu2Var2.getVerticalDimensionBehaviour() == bVar2 && iu2Var2.D >= 0 && iu2Var2.C >= 0 && (iu2Var2.getVisibility() == 8 || (iu2Var2.x == 0 && iu2Var2.getDimensionRatio() == 0.0f))) {
                    if (!iu2Var2.isInVerticalChain() && !iu2Var2.isInVirtualLayout() && z && !iu2Var2.isInVerticalChain()) {
                        solveVerticalMatchConstraint(i3, iu2Var, bVar, iu2Var2);
                    }
                }
            }
        }
        if (iu2Var instanceof a17) {
            return;
        }
        if (anchor2.getDependents() != null && anchor2.hasFinalValue()) {
            Iterator<cu2> it2 = anchor2.getDependents().iterator();
            while (it2.hasNext()) {
                cu2 next2 = it2.next();
                iu2 iu2Var3 = next2.d;
                int i4 = i + 1;
                boolean zCanMeasure2 = canMeasure(i4, iu2Var3);
                if (iu2Var3.isMeasureRequested() && zCanMeasure2) {
                    ju2.measure(i4, iu2Var3, bVar, new wt0.a(), wt0.a.k);
                }
                boolean z2 = (next2 == iu2Var3.R && (cu2Var2 = iu2Var3.T.f) != null && cu2Var2.hasFinalValue()) || (next2 == iu2Var3.T && (cu2Var = iu2Var3.R.f) != null && cu2Var.hasFinalValue());
                iu2.b verticalDimensionBehaviour2 = iu2Var3.getVerticalDimensionBehaviour();
                iu2.b bVar3 = iu2.b.MATCH_CONSTRAINT;
                if (verticalDimensionBehaviour2 != bVar3 || zCanMeasure2) {
                    if (!iu2Var3.isMeasureRequested()) {
                        cu2 cu2Var7 = iu2Var3.R;
                        if (next2 == cu2Var7 && iu2Var3.T.f == null) {
                            int margin3 = cu2Var7.getMargin() + finalValue2;
                            iu2Var3.setFinalVertical(margin3, iu2Var3.getHeight() + margin3);
                            verticalSolvingPass(i4, iu2Var3, bVar);
                        } else {
                            cu2 cu2Var8 = iu2Var3.T;
                            if (next2 == cu2Var8 && cu2Var7.f == null) {
                                int margin4 = finalValue2 - cu2Var8.getMargin();
                                iu2Var3.setFinalVertical(margin4 - iu2Var3.getHeight(), margin4);
                                verticalSolvingPass(i4, iu2Var3, bVar);
                            } else if (z2 && !iu2Var3.isInVerticalChain()) {
                                solveVerticalCenterConstraints(i4, bVar, iu2Var3);
                            }
                        }
                    }
                } else if (iu2Var3.getVerticalDimensionBehaviour() == bVar3 && iu2Var3.D >= 0 && iu2Var3.C >= 0 && (iu2Var3.getVisibility() == 8 || (iu2Var3.x == 0 && iu2Var3.getDimensionRatio() == 0.0f))) {
                    if (!iu2Var3.isInVerticalChain() && !iu2Var3.isInVirtualLayout() && z2 && !iu2Var3.isInVerticalChain()) {
                        solveVerticalMatchConstraint(i4, iu2Var, bVar, iu2Var3);
                    }
                }
            }
        }
        cu2 anchor3 = iu2Var.getAnchor(cu2.b.BASELINE);
        if (anchor3.getDependents() != null && anchor3.hasFinalValue()) {
            int finalValue3 = anchor3.getFinalValue();
            for (cu2 cu2Var9 : anchor3.getDependents()) {
                iu2 iu2Var4 = cu2Var9.d;
                int i5 = i + 1;
                boolean zCanMeasure3 = canMeasure(i5, iu2Var4);
                if (iu2Var4.isMeasureRequested() && zCanMeasure3) {
                    ju2.measure(i5, iu2Var4, bVar, new wt0.a(), wt0.a.k);
                }
                if (iu2Var4.getVerticalDimensionBehaviour() != iu2.b.MATCH_CONSTRAINT || zCanMeasure3) {
                    if (!iu2Var4.isMeasureRequested() && cu2Var9 == iu2Var4.U) {
                        iu2Var4.setFinalBaseline(cu2Var9.getMargin() + finalValue3);
                        verticalSolvingPass(i5, iu2Var4, bVar);
                    }
                }
            }
        }
        iu2Var.markVerticalSolvingPassDone();
    }
}
