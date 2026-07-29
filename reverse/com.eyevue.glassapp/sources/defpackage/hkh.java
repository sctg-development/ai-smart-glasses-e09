package defpackage;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class hkh extends g77 {
    public int C1 = 0;
    public int D1 = 0;
    public int E1 = 0;
    public int F1 = 0;
    public int G1 = 0;
    public int H1 = 0;
    public int I1 = 0;
    public int J1 = 0;
    public boolean K1 = false;
    public int L1 = 0;
    public int M1 = 0;
    public wt0.a N1 = new wt0.a();
    public wt0.b O1 = null;

    public void applyRtl(boolean z) {
        int i = this.G1;
        if (i > 0 || this.H1 > 0) {
            if (z) {
                this.I1 = this.H1;
                this.J1 = i;
            } else {
                this.I1 = i;
                this.J1 = this.H1;
            }
        }
    }

    public void captureWidgets() {
        for (int i = 0; i < this.B1; i++) {
            iu2 iu2Var = this.A1[i];
            if (iu2Var != null) {
                iu2Var.setInVirtualLayout(true);
            }
        }
    }

    public boolean contains(HashSet<iu2> hashSet) {
        for (int i = 0; i < this.B1; i++) {
            if (hashSet.contains(this.A1[i])) {
                return true;
            }
        }
        return false;
    }

    public void g(iu2 iu2Var, iu2.b bVar, int i, iu2.b bVar2, int i2) {
        while (this.O1 == null && getParent() != null) {
            this.O1 = ((ju2) getParent()).getMeasurer();
        }
        wt0.a aVar = this.N1;
        aVar.a = bVar;
        aVar.b = bVar2;
        aVar.c = i;
        aVar.d = i2;
        this.O1.measure(iu2Var, aVar);
        iu2Var.setWidth(this.N1.e);
        iu2Var.setHeight(this.N1.f);
        iu2Var.setHasBaseline(this.N1.h);
        iu2Var.setBaselineDistance(this.N1.g);
    }

    public int getMeasuredHeight() {
        return this.M1;
    }

    public int getMeasuredWidth() {
        return this.L1;
    }

    public int getPaddingBottom() {
        return this.D1;
    }

    public int getPaddingLeft() {
        return this.I1;
    }

    public int getPaddingRight() {
        return this.J1;
    }

    public int getPaddingTop() {
        return this.C1;
    }

    public boolean h() {
        iu2 iu2Var = this.c0;
        wt0.b measurer = iu2Var != null ? ((ju2) iu2Var).getMeasurer() : null;
        if (measurer == null) {
            return false;
        }
        for (int i = 0; i < this.B1; i++) {
            iu2 iu2Var2 = this.A1[i];
            if (iu2Var2 != null && !(iu2Var2 instanceof a17)) {
                iu2.b dimensionBehaviour = iu2Var2.getDimensionBehaviour(0);
                iu2.b dimensionBehaviour2 = iu2Var2.getDimensionBehaviour(1);
                iu2.b bVar = iu2.b.MATCH_CONSTRAINT;
                if (dimensionBehaviour != bVar || iu2Var2.w == 1 || dimensionBehaviour2 != bVar || iu2Var2.x == 1) {
                    if (dimensionBehaviour == bVar) {
                        dimensionBehaviour = iu2.b.WRAP_CONTENT;
                    }
                    if (dimensionBehaviour2 == bVar) {
                        dimensionBehaviour2 = iu2.b.WRAP_CONTENT;
                    }
                    wt0.a aVar = this.N1;
                    aVar.a = dimensionBehaviour;
                    aVar.b = dimensionBehaviour2;
                    aVar.c = iu2Var2.getWidth();
                    this.N1.d = iu2Var2.getHeight();
                    measurer.measure(iu2Var2, this.N1);
                    iu2Var2.setWidth(this.N1.e);
                    iu2Var2.setHeight(this.N1.f);
                    iu2Var2.setBaselineDistance(this.N1.g);
                }
            }
        }
        return true;
    }

    public void i(boolean z) {
        this.K1 = z;
    }

    public void measure(int i, int i2, int i3, int i4) {
    }

    public boolean needSolverPass() {
        return this.K1;
    }

    public void setMeasure(int i, int i2) {
        this.L1 = i;
        this.M1 = i2;
    }

    public void setPadding(int i) {
        this.E1 = i;
        this.C1 = i;
        this.F1 = i;
        this.D1 = i;
        this.G1 = i;
        this.H1 = i;
    }

    public void setPaddingBottom(int i) {
        this.D1 = i;
    }

    public void setPaddingEnd(int i) {
        this.H1 = i;
    }

    public void setPaddingLeft(int i) {
        this.E1 = i;
        this.I1 = i;
    }

    public void setPaddingRight(int i) {
        this.F1 = i;
        this.J1 = i;
    }

    public void setPaddingStart(int i) {
        this.G1 = i;
        this.I1 = i;
        this.J1 = i;
    }

    public void setPaddingTop(int i) {
        this.C1 = i;
    }

    @Override // defpackage.g77, defpackage.d77
    public void updateConstraints(ju2 ju2Var) {
        captureWidgets();
    }
}
