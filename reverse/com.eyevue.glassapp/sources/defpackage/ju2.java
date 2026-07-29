package defpackage;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ju2 extends krh {
    public static final int g2 = 8;
    public static final boolean h2 = false;
    public static final boolean i2 = false;
    public static final boolean j2 = false;
    public static int k2;
    public wt0 B1;
    public oz3 C1;
    public int D1;
    public wt0.b E1;
    public boolean F1;
    public zea G1;
    public yt8 H1;
    public int I1;
    public int J1;
    public int K1;
    public int L1;
    public int M1;
    public int N1;
    public qr1[] O1;
    public qr1[] P1;
    public boolean Q1;
    public boolean R1;
    public boolean S1;
    public int T1;
    public int U1;
    public int V1;
    public boolean W1;
    public boolean X1;
    public boolean Y1;
    public int Z1;
    public WeakReference<cu2> a2;
    public WeakReference<cu2> b2;
    public WeakReference<cu2> c2;
    public WeakReference<cu2> d2;
    public HashSet<iu2> e2;
    public wt0.a f2;

    public ju2() {
        this.B1 = new wt0(this);
        this.C1 = new oz3(this);
        this.E1 = null;
        this.F1 = false;
        this.H1 = new yt8();
        this.M1 = 0;
        this.N1 = 0;
        this.O1 = new qr1[4];
        this.P1 = new qr1[4];
        this.Q1 = false;
        this.R1 = false;
        this.S1 = false;
        this.T1 = 0;
        this.U1 = 0;
        this.V1 = 257;
        this.W1 = false;
        this.X1 = false;
        this.Y1 = false;
        this.Z1 = 0;
        this.a2 = null;
        this.b2 = null;
        this.c2 = null;
        this.d2 = null;
        this.e2 = new HashSet<>();
        this.f2 = new wt0.a();
    }

    private void addHorizontalChain(iu2 iu2Var) {
        int i = this.M1 + 1;
        qr1[] qr1VarArr = this.P1;
        if (i >= qr1VarArr.length) {
            this.P1 = (qr1[]) Arrays.copyOf(qr1VarArr, qr1VarArr.length * 2);
        }
        this.P1[this.M1] = new qr1(iu2Var, 0, isRtl());
        this.M1++;
    }

    private void addMaxWrap(cu2 cu2Var, r8f r8fVar) {
        this.H1.addGreaterThan(r8fVar, this.H1.createObjectVariable(cu2Var), 0, 5);
    }

    private void addMinWrap(cu2 cu2Var, r8f r8fVar) {
        this.H1.addGreaterThan(this.H1.createObjectVariable(cu2Var), r8fVar, 0, 5);
    }

    private void addVerticalChain(iu2 iu2Var) {
        int i = this.N1 + 1;
        qr1[] qr1VarArr = this.O1;
        if (i >= qr1VarArr.length) {
            this.O1 = (qr1[]) Arrays.copyOf(qr1VarArr, qr1VarArr.length * 2);
        }
        this.O1[this.N1] = new qr1(iu2Var, 1, isRtl());
        this.N1++;
    }

    private void resetChains() {
        this.M1 = 0;
        this.N1 = 0;
    }

    public boolean addChildrenToSolver(yt8 yt8Var) {
        boolean zOptimizeFor = optimizeFor(64);
        addToSolver(yt8Var, zOptimizeFor);
        int size = this.A1.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            iu2 iu2Var = this.A1.get(i);
            iu2Var.e(0, false);
            iu2Var.e(1, false);
            if (iu2Var instanceof ao0) {
                z = true;
            }
        }
        if (z) {
            for (int i3 = 0; i3 < size; i3++) {
                iu2 iu2Var2 = this.A1.get(i3);
                if (iu2Var2 instanceof ao0) {
                    ((ao0) iu2Var2).g();
                }
            }
        }
        this.e2.clear();
        for (int i4 = 0; i4 < size; i4++) {
            iu2 iu2Var3 = this.A1.get(i4);
            if (iu2Var3.a()) {
                if (iu2Var3 instanceof hkh) {
                    this.e2.add(iu2Var3);
                } else {
                    iu2Var3.addToSolver(yt8Var, zOptimizeFor);
                }
            }
        }
        while (this.e2.size() > 0) {
            int size2 = this.e2.size();
            Iterator<iu2> it = this.e2.iterator();
            while (it.hasNext()) {
                hkh hkhVar = (hkh) it.next();
                if (hkhVar.contains(this.e2)) {
                    hkhVar.addToSolver(yt8Var, zOptimizeFor);
                    this.e2.remove(hkhVar);
                    break;
                }
            }
            if (size2 == this.e2.size()) {
                Iterator<iu2> it2 = this.e2.iterator();
                while (it2.hasNext()) {
                    it2.next().addToSolver(yt8Var, zOptimizeFor);
                }
                this.e2.clear();
            }
        }
        if (yt8.v) {
            HashSet<iu2> hashSet = new HashSet<>();
            for (int i5 = 0; i5 < size; i5++) {
                iu2 iu2Var4 = this.A1.get(i5);
                if (!iu2Var4.a()) {
                    hashSet.add(iu2Var4);
                }
            }
            addChildrenToSolverByDependency(this, yt8Var, hashSet, getHorizontalDimensionBehaviour() == iu2.b.WRAP_CONTENT ? 0 : 1, false);
            for (iu2 iu2Var5 : hashSet) {
                wpb.a(this, yt8Var, iu2Var5);
                iu2Var5.addToSolver(yt8Var, zOptimizeFor);
            }
        } else {
            for (int i6 = 0; i6 < size; i6++) {
                iu2 iu2Var6 = this.A1.get(i6);
                if (iu2Var6 instanceof ju2) {
                    iu2.b[] bVarArr = iu2Var6.b0;
                    iu2.b bVar = bVarArr[0];
                    iu2.b bVar2 = bVarArr[1];
                    iu2.b bVar3 = iu2.b.WRAP_CONTENT;
                    if (bVar == bVar3) {
                        iu2Var6.setHorizontalDimensionBehaviour(iu2.b.FIXED);
                    }
                    if (bVar2 == bVar3) {
                        iu2Var6.setVerticalDimensionBehaviour(iu2.b.FIXED);
                    }
                    iu2Var6.addToSolver(yt8Var, zOptimizeFor);
                    if (bVar == bVar3) {
                        iu2Var6.setHorizontalDimensionBehaviour(bVar);
                    }
                    if (bVar2 == bVar3) {
                        iu2Var6.setVerticalDimensionBehaviour(bVar2);
                    }
                } else {
                    wpb.a(this, yt8Var, iu2Var6);
                    if (!iu2Var6.a()) {
                        iu2Var6.addToSolver(yt8Var, zOptimizeFor);
                    }
                }
            }
        }
        if (this.M1 > 0) {
            pr1.applyChainConstraints(this, yt8Var, null, 0);
        }
        if (this.N1 > 0) {
            pr1.applyChainConstraints(this, yt8Var, null, 1);
        }
        return true;
    }

    public void addHorizontalWrapMaxVariable(cu2 cu2Var) {
        WeakReference<cu2> weakReference = this.d2;
        if (weakReference == null || weakReference.get() == null || cu2Var.getFinalValue() > this.d2.get().getFinalValue()) {
            this.d2 = new WeakReference<>(cu2Var);
        }
    }

    public void addHorizontalWrapMinVariable(cu2 cu2Var) {
        WeakReference<cu2> weakReference = this.b2;
        if (weakReference == null || weakReference.get() == null || cu2Var.getFinalValue() > this.b2.get().getFinalValue()) {
            this.b2 = new WeakReference<>(cu2Var);
        }
    }

    public void defineTerminalWidgets() {
        this.C1.defineTerminalWidgets(getHorizontalDimensionBehaviour(), getVerticalDimensionBehaviour());
    }

    public boolean directMeasure(boolean z) {
        return this.C1.directMeasure(z);
    }

    public boolean directMeasureSetup(boolean z) {
        return this.C1.directMeasureSetup(z);
    }

    public boolean directMeasureWithOrientation(boolean z, int i) {
        return this.C1.directMeasureWithOrientation(z, i);
    }

    public void fillMetrics(zea zeaVar) {
        this.G1 = zeaVar;
        this.H1.fillMetrics(zeaVar);
    }

    public void g(iu2 iu2Var, int i) {
        if (i == 0) {
            addHorizontalChain(iu2Var);
        } else if (i == 1) {
            addVerticalChain(iu2Var);
        }
    }

    public ArrayList<a17> getHorizontalGuidelines() {
        ArrayList<a17> arrayList = new ArrayList<>();
        int size = this.A1.size();
        for (int i = 0; i < size; i++) {
            iu2 iu2Var = this.A1.get(i);
            if (iu2Var instanceof a17) {
                a17 a17Var = (a17) iu2Var;
                if (a17Var.getOrientation() == 0) {
                    arrayList.add(a17Var);
                }
            }
        }
        return arrayList;
    }

    public wt0.b getMeasurer() {
        return this.E1;
    }

    public int getOptimizationLevel() {
        return this.V1;
    }

    @Override // defpackage.iu2
    public void getSceneString(StringBuilder sb) {
        sb.append(this.o + ":{\n");
        sb.append("  actualWidth:" + this.d0);
        sb.append("\n");
        sb.append("  actualHeight:" + this.e0);
        sb.append("\n");
        Iterator<iu2> it = getChildren().iterator();
        while (it.hasNext()) {
            it.next().getSceneString(sb);
            sb.append(",\n");
        }
        sb.append(qqh.e);
    }

    public yt8 getSystem() {
        return this.H1;
    }

    @Override // defpackage.iu2
    public String getType() {
        return ConstraintLayout.s1;
    }

    public ArrayList<a17> getVerticalGuidelines() {
        ArrayList<a17> arrayList = new ArrayList<>();
        int size = this.A1.size();
        for (int i = 0; i < size; i++) {
            iu2 iu2Var = this.A1.get(i);
            if (iu2Var instanceof a17) {
                a17 a17Var = (a17) iu2Var;
                if (a17Var.getOrientation() == 1) {
                    arrayList.add(a17Var);
                }
            }
        }
        return arrayList;
    }

    public void h(cu2 cu2Var) {
        WeakReference<cu2> weakReference = this.c2;
        if (weakReference == null || weakReference.get() == null || cu2Var.getFinalValue() > this.c2.get().getFinalValue()) {
            this.c2 = new WeakReference<>(cu2Var);
        }
    }

    public boolean handlesInternalConstraints() {
        return false;
    }

    public void i(cu2 cu2Var) {
        WeakReference<cu2> weakReference = this.a2;
        if (weakReference == null || weakReference.get() == null || cu2Var.getFinalValue() > this.a2.get().getFinalValue()) {
            this.a2 = new WeakReference<>(cu2Var);
        }
    }

    public void invalidateGraph() {
        this.C1.invalidateGraph();
    }

    public void invalidateMeasures() {
        this.C1.invalidateMeasures();
    }

    public boolean isHeightMeasuredTooSmall() {
        return this.Y1;
    }

    public boolean isRtl() {
        return this.F1;
    }

    public boolean isWidthMeasuredTooSmall() {
        return this.X1;
    }

    /* JADX WARN: Code duplicated, block: B:154:0x0312 A[PHI: r2 r16
      0x0312: PHI (r2v15 ??) = (r2v14 ??), (r2v19 ??), (r2v19 ??), (r2v19 ??) binds: [B:141:0x02d3, B:149:0x02f8, B:150:0x02fa, B:152:0x0300] A[DONT_GENERATE, DONT_INLINE]
      0x0312: PHI (r16v4 boolean) = (r16v3 boolean), (r16v5 boolean), (r16v5 boolean), (r16v5 boolean) binds: [B:141:0x02d3, B:149:0x02f8, B:150:0x02fa, B:152:0x0300] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // defpackage.krh
    public void layout() {
        int i;
        int i3;
        boolean z;
        boolean zUpdateChildrenFromSolver;
        boolean z2;
        ?? r6;
        ?? r2;
        ?? r13;
        boolean z3;
        int i4;
        iu2.b bVar;
        int i5 = 0;
        this.h0 = 0;
        this.i0 = 0;
        this.X1 = false;
        this.Y1 = false;
        int size = this.A1.size();
        int iMax = Math.max(0, getWidth());
        int iMax2 = Math.max(0, getHeight());
        iu2.b[] bVarArr = this.b0;
        iu2.b bVar2 = bVarArr[1];
        iu2.b bVar3 = bVarArr[0];
        zea zeaVar = this.G1;
        if (zeaVar != null) {
            zeaVar.P++;
        }
        if (this.D1 == 0 && wpb.enabled(this.V1, 1)) {
            f64.solvingPass(this, getMeasurer());
            for (int i6 = 0; i6 < size; i6++) {
                iu2 iu2Var = this.A1.get(i6);
                if (iu2Var.isMeasureRequested() && !(iu2Var instanceof a17) && !(iu2Var instanceof ao0) && !(iu2Var instanceof hkh) && !iu2Var.isInVirtualLayout()) {
                    iu2.b dimensionBehaviour = iu2Var.getDimensionBehaviour(0);
                    iu2.b dimensionBehaviour2 = iu2Var.getDimensionBehaviour(1);
                    iu2.b bVar4 = iu2.b.MATCH_CONSTRAINT;
                    if (dimensionBehaviour != bVar4 || iu2Var.w == 1 || dimensionBehaviour2 != bVar4 || iu2Var.x == 1) {
                        measure(0, iu2Var, this.E1, new wt0.a(), wt0.a.k);
                    }
                }
            }
        }
        if (size <= 2 || !((bVar3 == (bVar = iu2.b.WRAP_CONTENT) || bVar2 == bVar) && wpb.enabled(this.V1, 1024) && kz6.simpleSolvingPass(this, getMeasurer()))) {
            i = iMax2;
            i3 = iMax;
            z = false;
        } else {
            if (bVar3 == bVar) {
                if (iMax >= getWidth() || iMax <= 0) {
                    iMax = getWidth();
                } else {
                    setWidth(iMax);
                    this.X1 = true;
                }
            }
            if (bVar2 == bVar) {
                if (iMax2 >= getHeight() || iMax2 <= 0) {
                    iMax2 = getHeight();
                } else {
                    setHeight(iMax2);
                    this.Y1 = true;
                }
            }
            i = iMax2;
            i3 = iMax;
            z = true;
        }
        boolean z4 = optimizeFor(64) || optimizeFor(128);
        yt8 yt8Var = this.H1;
        yt8Var.h = false;
        yt8Var.i = false;
        if (this.V1 != 0 && z4) {
            yt8Var.i = true;
        }
        ArrayList<iu2> arrayList = this.A1;
        iu2.b horizontalDimensionBehaviour = getHorizontalDimensionBehaviour();
        iu2.b bVar5 = iu2.b.WRAP_CONTENT;
        boolean z5 = horizontalDimensionBehaviour == bVar5 || getVerticalDimensionBehaviour() == bVar5;
        resetChains();
        for (int i7 = 0; i7 < size; i7++) {
            iu2 iu2Var2 = this.A1.get(i7);
            if (iu2Var2 instanceof krh) {
                ((krh) iu2Var2).layout();
            }
        }
        boolean zOptimizeFor = optimizeFor(64);
        ?? r14 = z;
        int i8 = 0;
        boolean zAddChildrenToSolver = true;
        while (zAddChildrenToSolver) {
            int i9 = i8 + 1;
            try {
                this.H1.reset();
                resetChains();
                createObjectVariables(this.H1);
                for (int i10 = i5; i10 < size; i10++) {
                    this.A1.get(i10).createObjectVariables(this.H1);
                }
                zAddChildrenToSolver = addChildrenToSolver(this.H1);
                WeakReference<cu2> weakReference = this.a2;
                if (weakReference != null && weakReference.get() != null) {
                    addMinWrap(this.a2.get(), this.H1.createObjectVariable(this.R));
                    this.a2 = null;
                }
                WeakReference<cu2> weakReference2 = this.c2;
                if (weakReference2 != null && weakReference2.get() != null) {
                    addMaxWrap(this.c2.get(), this.H1.createObjectVariable(this.T));
                    this.c2 = null;
                }
                WeakReference<cu2> weakReference3 = this.b2;
                if (weakReference3 != null && weakReference3.get() != null) {
                    addMinWrap(this.b2.get(), this.H1.createObjectVariable(this.Q));
                    this.b2 = null;
                }
                WeakReference<cu2> weakReference4 = this.d2;
                if (weakReference4 != null && weakReference4.get() != null) {
                    addMaxWrap(this.d2.get(), this.H1.createObjectVariable(this.S));
                    this.d2 = null;
                }
                if (zAddChildrenToSolver) {
                    this.H1.minimize();
                }
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("EXCEPTION : " + e);
            }
            if (zAddChildrenToSolver) {
                zUpdateChildrenFromSolver = updateChildrenFromSolver(this.H1, wpb.n);
            } else {
                updateFromSolver(this.H1, zOptimizeFor);
                for (int i11 = 0; i11 < size; i11++) {
                    this.A1.get(i11).updateFromSolver(this.H1, zOptimizeFor);
                }
                zUpdateChildrenFromSolver = false;
            }
            if (z5 && i9 < 8 && wpb.n[2]) {
                int i12 = 0;
                int iMax3 = 0;
                int iMax4 = 0;
                while (i12 < size) {
                    iu2 iu2Var3 = this.A1.get(i12);
                    iMax4 = Math.max(iMax4, iu2Var3.h0 + iu2Var3.getWidth());
                    iMax3 = Math.max(iMax3, iu2Var3.i0 + iu2Var3.getHeight());
                    i12++;
                    zUpdateChildrenFromSolver = zUpdateChildrenFromSolver;
                }
                z2 = zUpdateChildrenFromSolver;
                int iMax5 = Math.max(this.o0, iMax4);
                int iMax6 = Math.max(this.p0, iMax3);
                iu2.b bVar6 = iu2.b.WRAP_CONTENT;
                r14 = r14;
                if (bVar3 == bVar6 && getWidth() < iMax5) {
                    r14 = r14;
                    setWidth(iMax5);
                    this.b0[0] = bVar6;
                    r14 = 1;
                    z2 = true;
                }
                if (bVar2 == bVar6 && getHeight() < iMax6) {
                    setHeight(iMax6);
                    this.b0[1] = bVar6;
                    r14 = 1;
                    z2 = true;
                }
            } else {
                z2 = zUpdateChildrenFromSolver;
            }
            int iMax7 = Math.max(this.o0, getWidth());
            ?? r15 = r14;
            if (iMax7 > getWidth()) {
                setWidth(iMax7);
                this.b0[0] = iu2.b.FIXED;
                r15 = 1;
                z2 = true;
            }
            int iMax8 = Math.max(this.p0, getHeight());
            if (iMax8 > getHeight()) {
                setHeight(iMax8);
                r6 = 1;
                this.b0[1] = iu2.b.FIXED;
                r2 = 1;
                z2 = true;
            } else {
                r6 = 1;
                r2 = r15;
            }
            if (r2 == 0) {
                iu2.b bVar7 = this.b0[0];
                iu2.b bVar8 = iu2.b.WRAP_CONTENT;
                if (bVar7 == bVar8 && i3 > 0) {
                    r2 = r2;
                    if (getWidth() > i3) {
                        this.X1 = r6;
                        this.b0[0] = iu2.b.FIXED;
                        setWidth(i3);
                        ?? r3 = r6;
                        z2 = r3 == true ? 1 : 0;
                        r2 = r3;
                    }
                }
                r2 = r2;
                r2 = r2;
                if (this.b0[r6] != bVar8 || i <= 0 || getHeight() <= i) {
                    r13 = r2;
                    z3 = z2;
                    i4 = 8;
                } else {
                    this.Y1 = r6;
                    this.b0[r6] = iu2.b.FIXED;
                    setHeight(i);
                    i4 = 8;
                    z3 = true;
                    r13 = 1;
                }
            } else {
                r13 = r2;
                z3 = z2;
                i4 = 8;
            }
            zAddChildrenToSolver = i9 > i4 ? false : z3;
            i8 = i9;
            i5 = 0;
            r14 = r13;
        }
        this.A1 = arrayList;
        if (r14 != 0) {
            iu2.b[] bVarArr2 = this.b0;
            bVarArr2[0] = bVar3;
            bVarArr2[1] = bVar2;
        }
        resetSolverVariables(this.H1.getCache());
    }

    public long measure(int i, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.I1 = i9;
        this.J1 = i10;
        return this.B1.solverMeasure(this, i, i9, i10, i3, i4, i5, i6, i7, i8);
    }

    public boolean optimizeFor(int i) {
        return (this.V1 & i) == i;
    }

    @Override // defpackage.krh, defpackage.iu2
    public void reset() {
        this.H1.reset();
        this.I1 = 0;
        this.K1 = 0;
        this.J1 = 0;
        this.L1 = 0;
        this.W1 = false;
        super.reset();
    }

    public void setMeasurer(wt0.b bVar) {
        this.E1 = bVar;
        this.C1.setMeasurer(bVar);
    }

    public void setOptimizationLevel(int i) {
        this.V1 = i;
        yt8.v = optimizeFor(512);
    }

    public void setPadding(int i, int i3, int i4, int i5) {
        this.I1 = i;
        this.J1 = i3;
        this.K1 = i4;
        this.L1 = i5;
    }

    public void setPass(int i) {
        this.D1 = i;
    }

    public void setRtl(boolean z) {
        this.F1 = z;
    }

    public boolean updateChildrenFromSolver(yt8 yt8Var, boolean[] zArr) {
        zArr[2] = false;
        boolean zOptimizeFor = optimizeFor(64);
        updateFromSolver(yt8Var, zOptimizeFor);
        int size = this.A1.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            iu2 iu2Var = this.A1.get(i);
            iu2Var.updateFromSolver(yt8Var, zOptimizeFor);
            if (iu2Var.hasDimensionOverride()) {
                z = true;
            }
        }
        return z;
    }

    @Override // defpackage.iu2
    public void updateFromRuns(boolean z, boolean z2) {
        super.updateFromRuns(z, z2);
        int size = this.A1.size();
        for (int i = 0; i < size; i++) {
            this.A1.get(i).updateFromRuns(z, z2);
        }
    }

    public void updateHierarchy() {
        this.B1.updateHierarchy(this);
    }

    public static boolean measure(int i, iu2 iu2Var, wt0.b bVar, wt0.a aVar, int i3) {
        int i4;
        int i5;
        if (bVar == null) {
            return false;
        }
        if (iu2Var.getVisibility() != 8 && !(iu2Var instanceof a17) && !(iu2Var instanceof ao0)) {
            aVar.a = iu2Var.getHorizontalDimensionBehaviour();
            aVar.b = iu2Var.getVerticalDimensionBehaviour();
            aVar.c = iu2Var.getWidth();
            aVar.d = iu2Var.getHeight();
            aVar.i = false;
            aVar.j = i3;
            iu2.b bVar2 = aVar.a;
            iu2.b bVar3 = iu2.b.MATCH_CONSTRAINT;
            boolean z = bVar2 == bVar3;
            boolean z2 = aVar.b == bVar3;
            boolean z3 = z && iu2Var.f0 > 0.0f;
            boolean z4 = z2 && iu2Var.f0 > 0.0f;
            if (z && iu2Var.hasDanglingDimension(0) && iu2Var.w == 0 && !z3) {
                aVar.a = iu2.b.WRAP_CONTENT;
                if (z2 && iu2Var.x == 0) {
                    aVar.a = iu2.b.FIXED;
                }
                z = false;
            }
            if (z2 && iu2Var.hasDanglingDimension(1) && iu2Var.x == 0 && !z4) {
                aVar.b = iu2.b.WRAP_CONTENT;
                if (z && iu2Var.w == 0) {
                    aVar.b = iu2.b.FIXED;
                }
                z2 = false;
            }
            if (iu2Var.isResolvedHorizontally()) {
                aVar.a = iu2.b.FIXED;
                z = false;
            }
            if (iu2Var.isResolvedVertically()) {
                aVar.b = iu2.b.FIXED;
                z2 = false;
            }
            if (z3) {
                if (iu2Var.y[0] == 4) {
                    aVar.a = iu2.b.FIXED;
                } else if (!z2) {
                    iu2.b bVar4 = aVar.b;
                    iu2.b bVar5 = iu2.b.FIXED;
                    if (bVar4 == bVar5) {
                        i5 = aVar.d;
                    } else {
                        aVar.a = iu2.b.WRAP_CONTENT;
                        bVar.measure(iu2Var, aVar);
                        i5 = aVar.f;
                    }
                    aVar.a = bVar5;
                    aVar.c = (int) (iu2Var.getDimensionRatio() * i5);
                }
            }
            if (z4) {
                if (iu2Var.y[1] == 4) {
                    aVar.b = iu2.b.FIXED;
                } else if (!z) {
                    iu2.b bVar6 = aVar.a;
                    iu2.b bVar7 = iu2.b.FIXED;
                    if (bVar6 == bVar7) {
                        i4 = aVar.c;
                    } else {
                        aVar.b = iu2.b.WRAP_CONTENT;
                        bVar.measure(iu2Var, aVar);
                        i4 = aVar.e;
                    }
                    aVar.b = bVar7;
                    if (iu2Var.getDimensionRatioSide() == -1) {
                        aVar.d = (int) (i4 / iu2Var.getDimensionRatio());
                    } else {
                        aVar.d = (int) (iu2Var.getDimensionRatio() * i4);
                    }
                }
            }
            bVar.measure(iu2Var, aVar);
            iu2Var.setWidth(aVar.e);
            iu2Var.setHeight(aVar.f);
            iu2Var.setHasBaseline(aVar.h);
            iu2Var.setBaselineDistance(aVar.g);
            aVar.j = wt0.a.k;
            return aVar.i;
        }
        aVar.e = 0;
        aVar.f = 0;
        return false;
    }

    public ju2(int i, int i3, int i4, int i5) {
        super(i, i3, i4, i5);
        this.B1 = new wt0(this);
        this.C1 = new oz3(this);
        this.E1 = null;
        this.F1 = false;
        this.H1 = new yt8();
        this.M1 = 0;
        this.N1 = 0;
        this.O1 = new qr1[4];
        this.P1 = new qr1[4];
        this.Q1 = false;
        this.R1 = false;
        this.S1 = false;
        this.T1 = 0;
        this.U1 = 0;
        this.V1 = 257;
        this.W1 = false;
        this.X1 = false;
        this.Y1 = false;
        this.Z1 = 0;
        this.a2 = null;
        this.b2 = null;
        this.c2 = null;
        this.d2 = null;
        this.e2 = new HashSet<>();
        this.f2 = new wt0.a();
    }

    public ju2(int i, int i3) {
        super(i, i3);
        this.B1 = new wt0(this);
        this.C1 = new oz3(this);
        this.E1 = null;
        this.F1 = false;
        this.H1 = new yt8();
        this.M1 = 0;
        this.N1 = 0;
        this.O1 = new qr1[4];
        this.P1 = new qr1[4];
        this.Q1 = false;
        this.R1 = false;
        this.S1 = false;
        this.T1 = 0;
        this.U1 = 0;
        this.V1 = 257;
        this.W1 = false;
        this.X1 = false;
        this.Y1 = false;
        this.Z1 = 0;
        this.a2 = null;
        this.b2 = null;
        this.c2 = null;
        this.d2 = null;
        this.e2 = new HashSet<>();
        this.f2 = new wt0.a();
    }

    public ju2(String str, int i, int i3) {
        super(i, i3);
        this.B1 = new wt0(this);
        this.C1 = new oz3(this);
        this.E1 = null;
        this.F1 = false;
        this.H1 = new yt8();
        this.M1 = 0;
        this.N1 = 0;
        this.O1 = new qr1[4];
        this.P1 = new qr1[4];
        this.Q1 = false;
        this.R1 = false;
        this.S1 = false;
        this.T1 = 0;
        this.U1 = 0;
        this.V1 = 257;
        this.W1 = false;
        this.X1 = false;
        this.Y1 = false;
        this.Z1 = 0;
        this.a2 = null;
        this.b2 = null;
        this.c2 = null;
        this.d2 = null;
        this.e2 = new HashSet<>();
        this.f2 = new wt0.a();
        setDebugName(str);
    }
}
