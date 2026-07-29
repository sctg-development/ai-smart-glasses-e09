package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class wt0 {
    public static final boolean d = false;
    public static final int e = 30;
    public static final int f = 0;
    public static final int g = 1073741824;
    public static final int h = Integer.MIN_VALUE;
    public static final int i = -1;
    public static final int j = -2;
    public static final int k = -3;
    public final ArrayList<iu2> a = new ArrayList<>();
    public a b = new a();
    public ju2 c;

    public static class a {
        public static int k = 0;
        public static int l = 1;
        public static int m = 2;
        public iu2.b a;
        public iu2.b b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public boolean h;
        public boolean i;
        public int j;
    }

    public interface b {
        void didMeasures();

        void measure(iu2 iu2Var, a aVar);
    }

    public wt0(ju2 ju2Var) {
        this.c = ju2Var;
    }

    private boolean measure(b bVar, iu2 iu2Var, int i2) {
        this.b.a = iu2Var.getHorizontalDimensionBehaviour();
        this.b.b = iu2Var.getVerticalDimensionBehaviour();
        this.b.c = iu2Var.getWidth();
        this.b.d = iu2Var.getHeight();
        a aVar = this.b;
        aVar.i = false;
        aVar.j = i2;
        iu2.b bVar2 = aVar.a;
        iu2.b bVar3 = iu2.b.MATCH_CONSTRAINT;
        boolean z = bVar2 == bVar3;
        boolean z2 = aVar.b == bVar3;
        boolean z3 = z && iu2Var.f0 > 0.0f;
        boolean z4 = z2 && iu2Var.f0 > 0.0f;
        if (z3 && iu2Var.y[0] == 4) {
            aVar.a = iu2.b.FIXED;
        }
        if (z4 && iu2Var.y[1] == 4) {
            aVar.b = iu2.b.FIXED;
        }
        bVar.measure(iu2Var, aVar);
        iu2Var.setWidth(this.b.e);
        iu2Var.setHeight(this.b.f);
        iu2Var.setHasBaseline(this.b.h);
        iu2Var.setBaselineDistance(this.b.g);
        a aVar2 = this.b;
        aVar2.j = a.k;
        return aVar2.i;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0098 A[PHI: r10
      0x0098: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:32:0x0062, B:34:0x0068, B:36:0x006c, B:54:0x0095, B:52:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    private void measureChildren(ju2 ju2Var) {
        boolean z;
        a97 a97Var;
        mdh mdhVar;
        int size = ju2Var.A1.size();
        boolean zOptimizeFor = ju2Var.optimizeFor(64);
        b measurer = ju2Var.getMeasurer();
        for (int i2 = 0; i2 < size; i2++) {
            iu2 iu2Var = ju2Var.A1.get(i2);
            if (!(iu2Var instanceof a17) && !(iu2Var instanceof ao0) && !iu2Var.isInVirtualLayout() && (!zOptimizeFor || (a97Var = iu2Var.e) == null || (mdhVar = iu2Var.f) == null || !a97Var.e.j || !mdhVar.e.j)) {
                iu2.b dimensionBehaviour = iu2Var.getDimensionBehaviour(0);
                iu2.b dimensionBehaviour2 = iu2Var.getDimensionBehaviour(1);
                iu2.b bVar = iu2.b.MATCH_CONSTRAINT;
                boolean z2 = dimensionBehaviour == bVar && iu2Var.w != 1 && dimensionBehaviour2 == bVar && iu2Var.x != 1;
                if (!z2 && ju2Var.optimizeFor(1) && !(iu2Var instanceof hkh)) {
                    if (dimensionBehaviour == bVar && iu2Var.w == 0 && dimensionBehaviour2 != bVar && !iu2Var.isInHorizontalChain()) {
                        z2 = true;
                    }
                    if (dimensionBehaviour2 == bVar && iu2Var.x == 0 && dimensionBehaviour != bVar && !iu2Var.isInHorizontalChain()) {
                        z2 = true;
                    }
                    z = (!(dimensionBehaviour == bVar || dimensionBehaviour2 == bVar) || iu2Var.f0 <= 0.0f) ? z2 : true;
                }
                if (!z) {
                    measure(measurer, iu2Var, a.k);
                    zea zeaVar = ju2Var.G1;
                    if (zeaVar != null) {
                        zeaVar.c++;
                    }
                }
            }
        }
        measurer.didMeasures();
    }

    private void solveLinearSystem(ju2 ju2Var, String str, int i2, int i3, int i4) {
        int minWidth = ju2Var.getMinWidth();
        int minHeight = ju2Var.getMinHeight();
        ju2Var.setMinWidth(0);
        ju2Var.setMinHeight(0);
        ju2Var.setWidth(i3);
        ju2Var.setHeight(i4);
        ju2Var.setMinWidth(minWidth);
        ju2Var.setMinHeight(minHeight);
        this.c.setPass(i2);
        this.c.layout();
    }

    public long solverMeasure(ju2 ju2Var, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        boolean zDirectMeasureWithOrientation;
        int i11;
        int i12;
        boolean z;
        int i13;
        b bVar;
        boolean z2;
        zea zeaVar;
        b measurer = ju2Var.getMeasurer();
        int size = ju2Var.A1.size();
        int width = ju2Var.getWidth();
        int height = ju2Var.getHeight();
        boolean zEnabled = wpb.enabled(i2, 128);
        boolean z3 = zEnabled || wpb.enabled(i2, 64);
        if (z3) {
            for (int i14 = 0; i14 < size; i14++) {
                iu2 iu2Var = ju2Var.A1.get(i14);
                iu2.b horizontalDimensionBehaviour = iu2Var.getHorizontalDimensionBehaviour();
                iu2.b bVar2 = iu2.b.MATCH_CONSTRAINT;
                boolean z4 = (horizontalDimensionBehaviour == bVar2) && (iu2Var.getVerticalDimensionBehaviour() == bVar2) && iu2Var.getDimensionRatio() > 0.0f;
                if ((iu2Var.isInHorizontalChain() && z4) || ((iu2Var.isInVerticalChain() && z4) || (iu2Var instanceof hkh) || iu2Var.isInHorizontalChain() || iu2Var.isInVerticalChain())) {
                    z3 = false;
                    break;
                }
            }
        }
        if (z3 && (zeaVar = yt8.C) != null) {
            zeaVar.e++;
        }
        boolean z5 = z3 & ((i5 == 1073741824 && i7 == 1073741824) || zEnabled);
        int i15 = 2;
        if (z5) {
            int iMin = Math.min(ju2Var.getMaxWidth(), i6);
            int iMin2 = Math.min(ju2Var.getMaxHeight(), i8);
            if (i5 == 1073741824 && ju2Var.getWidth() != iMin) {
                ju2Var.setWidth(iMin);
                ju2Var.invalidateGraph();
            }
            if (i7 == 1073741824 && ju2Var.getHeight() != iMin2) {
                ju2Var.setHeight(iMin2);
                ju2Var.invalidateGraph();
            }
            if (i5 == 1073741824 && i7 == 1073741824) {
                zDirectMeasureWithOrientation = ju2Var.directMeasure(zEnabled);
                i11 = 2;
            } else {
                boolean zDirectMeasureSetup = ju2Var.directMeasureSetup(zEnabled);
                if (i5 == 1073741824) {
                    zDirectMeasureSetup &= ju2Var.directMeasureWithOrientation(zEnabled, 0);
                    i11 = 1;
                } else {
                    i11 = 0;
                }
                if (i7 == 1073741824) {
                    zDirectMeasureWithOrientation = ju2Var.directMeasureWithOrientation(zEnabled, 1) & zDirectMeasureSetup;
                    i11++;
                } else {
                    zDirectMeasureWithOrientation = zDirectMeasureSetup;
                }
            }
            if (zDirectMeasureWithOrientation) {
                ju2Var.updateFromRuns(i5 == 1073741824, i7 == 1073741824);
            }
        } else {
            zDirectMeasureWithOrientation = false;
            i11 = 0;
        }
        if (zDirectMeasureWithOrientation && i11 == 2) {
            return 0L;
        }
        int optimizationLevel = ju2Var.getOptimizationLevel();
        if (size > 0) {
            measureChildren(ju2Var);
        }
        updateHierarchy(ju2Var);
        int size2 = this.a.size();
        if (size > 0) {
            solveLinearSystem(ju2Var, "First pass", 0, width, height);
        }
        if (size2 > 0) {
            iu2.b horizontalDimensionBehaviour2 = ju2Var.getHorizontalDimensionBehaviour();
            iu2.b bVar3 = iu2.b.WRAP_CONTENT;
            boolean z6 = horizontalDimensionBehaviour2 == bVar3;
            boolean z7 = ju2Var.getVerticalDimensionBehaviour() == bVar3;
            int iMax = Math.max(ju2Var.getWidth(), this.c.getMinWidth());
            int iMax2 = Math.max(ju2Var.getHeight(), this.c.getMinHeight());
            int i16 = 0;
            boolean zNeedSolverPass = false;
            while (i16 < size2) {
                iu2 iu2Var2 = this.a.get(i16);
                if (iu2Var2 instanceof hkh) {
                    int width2 = iu2Var2.getWidth();
                    int height2 = iu2Var2.getHeight();
                    boolean zMeasure = measure(measurer, iu2Var2, a.l) | zNeedSolverPass;
                    zea zeaVar2 = ju2Var.G1;
                    if (zeaVar2 != null) {
                        zeaVar2.d++;
                    }
                    int width3 = iu2Var2.getWidth();
                    int height3 = iu2Var2.getHeight();
                    if (width3 != width2) {
                        iu2Var2.setWidth(width3);
                        if (z6 && iu2Var2.getRight() > iMax) {
                            iMax = Math.max(iMax, iu2Var2.getRight() + iu2Var2.getAnchor(cu2.b.RIGHT).getMargin());
                        }
                        z2 = true;
                    } else {
                        z2 = zMeasure;
                    }
                    if (height3 != height2) {
                        iu2Var2.setHeight(height3);
                        if (z7 && iu2Var2.getBottom() > iMax2) {
                            iMax2 = Math.max(iMax2, iu2Var2.getBottom() + iu2Var2.getAnchor(cu2.b.BOTTOM).getMargin());
                        }
                        z2 = true;
                    }
                    zNeedSolverPass = z2 | ((hkh) iu2Var2).needSolverPass();
                }
                i16++;
                optimizationLevel = optimizationLevel;
                height = height;
                width = width;
                i15 = 2;
            }
            int i17 = optimizationLevel;
            int i18 = width;
            int i19 = height;
            int i20 = i15;
            int i21 = 0;
            while (i21 < i20) {
                int i22 = 0;
                while (i22 < size2) {
                    iu2 iu2Var3 = this.a.get(i22);
                    if (((iu2Var3 instanceof d77) && !(iu2Var3 instanceof hkh)) || (iu2Var3 instanceof a17) || iu2Var3.getVisibility() == 8 || ((z5 && iu2Var3.e.e.j && iu2Var3.f.e.j) || (iu2Var3 instanceof hkh))) {
                        z = z5;
                        i13 = size2;
                        bVar = measurer;
                    } else {
                        int width4 = iu2Var3.getWidth();
                        int height4 = iu2Var3.getHeight();
                        int baselineDistance = iu2Var3.getBaselineDistance();
                        int i23 = a.l;
                        z = z5;
                        if (i21 == 1) {
                            i23 = a.m;
                        }
                        boolean zMeasure2 = measure(measurer, iu2Var3, i23) | zNeedSolverPass;
                        zea zeaVar3 = ju2Var.G1;
                        i13 = size2;
                        bVar = measurer;
                        if (zeaVar3 != null) {
                            zeaVar3.d++;
                        }
                        int width5 = iu2Var3.getWidth();
                        int height5 = iu2Var3.getHeight();
                        if (width5 != width4) {
                            iu2Var3.setWidth(width5);
                            if (z6 && iu2Var3.getRight() > iMax) {
                                iMax = Math.max(iMax, iu2Var3.getRight() + iu2Var3.getAnchor(cu2.b.RIGHT).getMargin());
                            }
                            zMeasure2 = true;
                        }
                        if (height5 != height4) {
                            iu2Var3.setHeight(height5);
                            if (z7 && iu2Var3.getBottom() > iMax2) {
                                iMax2 = Math.max(iMax2, iu2Var3.getBottom() + iu2Var3.getAnchor(cu2.b.BOTTOM).getMargin());
                            }
                            zMeasure2 = true;
                        }
                        zNeedSolverPass = (!iu2Var3.hasBaseline() || baselineDistance == iu2Var3.getBaselineDistance()) ? zMeasure2 : true;
                    }
                    i22++;
                    measurer = bVar;
                    z5 = z;
                    size2 = i13;
                }
                boolean z8 = z5;
                int i24 = size2;
                b bVar4 = measurer;
                if (!zNeedSolverPass) {
                    break;
                }
                i21++;
                solveLinearSystem(ju2Var, "intermediate pass", i21, i18, i19);
                measurer = bVar4;
                z5 = z8;
                size2 = i24;
                i20 = 2;
                zNeedSolverPass = false;
            }
            i12 = i17;
        } else {
            i12 = optimizationLevel;
        }
        ju2Var.setOptimizationLevel(i12);
        return 0L;
    }

    public void updateHierarchy(ju2 ju2Var) {
        this.a.clear();
        int size = ju2Var.A1.size();
        for (int i2 = 0; i2 < size; i2++) {
            iu2 iu2Var = ju2Var.A1.get(i2);
            iu2.b horizontalDimensionBehaviour = iu2Var.getHorizontalDimensionBehaviour();
            iu2.b bVar = iu2.b.MATCH_CONSTRAINT;
            if (horizontalDimensionBehaviour == bVar || iu2Var.getVerticalDimensionBehaviour() == bVar) {
                this.a.add(iu2Var);
            }
        }
        ju2Var.invalidateGraph();
    }
}
