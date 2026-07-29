package defpackage;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ao0 extends g77 {
    public static final int G1 = 0;
    public static final int H1 = 1;
    public static final int I1 = 2;
    public static final int J1 = 3;
    public static final boolean K1 = true;
    public static final boolean L1 = false;
    public int C1 = 0;
    public boolean D1 = true;
    public int E1 = 0;
    public boolean F1 = false;

    public ao0() {
    }

    @Override // defpackage.iu2
    public void addToSolver(yt8 yt8Var, boolean z) {
        cu2[] cu2VarArr;
        boolean z2;
        int i;
        int i2;
        int i3;
        cu2[] cu2VarArr2 = this.Y;
        cu2VarArr2[0] = this.Q;
        cu2VarArr2[2] = this.R;
        cu2VarArr2[1] = this.S;
        cu2VarArr2[3] = this.T;
        int i4 = 0;
        while (true) {
            cu2VarArr = this.Y;
            if (i4 >= cu2VarArr.length) {
                break;
            }
            cu2 cu2Var = cu2VarArr[i4];
            cu2Var.i = yt8Var.createObjectVariable(cu2Var);
            i4++;
        }
        int i5 = this.C1;
        if (i5 < 0 || i5 >= 4) {
            return;
        }
        cu2 cu2Var2 = cu2VarArr[i5];
        if (!this.F1) {
            allSolved();
        }
        if (this.F1) {
            this.F1 = false;
            int i6 = this.C1;
            if (i6 == 0 || i6 == 1) {
                yt8Var.addEquality(this.Q.i, this.h0);
                yt8Var.addEquality(this.S.i, this.h0);
                return;
            } else {
                if (i6 == 2 || i6 == 3) {
                    yt8Var.addEquality(this.R.i, this.i0);
                    yt8Var.addEquality(this.T.i, this.i0);
                    return;
                }
                return;
            }
        }
        int i7 = 0;
        while (true) {
            if (i7 >= this.B1) {
                z2 = false;
                break;
            }
            iu2 iu2Var = this.A1[i7];
            if ((this.D1 || iu2Var.allowedInBarrier()) && ((((i2 = this.C1) == 0 || i2 == 1) && iu2Var.getHorizontalDimensionBehaviour() == iu2.b.MATCH_CONSTRAINT && iu2Var.Q.f != null && iu2Var.S.f != null) || (((i3 = this.C1) == 2 || i3 == 3) && iu2Var.getVerticalDimensionBehaviour() == iu2.b.MATCH_CONSTRAINT && iu2Var.R.f != null && iu2Var.T.f != null))) {
                z2 = true;
                break;
            }
            i7++;
        }
        boolean z3 = this.Q.hasCenteredDependents() || this.S.hasCenteredDependents();
        boolean z4 = this.R.hasCenteredDependents() || this.T.hasCenteredDependents();
        int i8 = !(!z2 && (((i = this.C1) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        for (int i9 = 0; i9 < this.B1; i9++) {
            iu2 iu2Var2 = this.A1[i9];
            if (this.D1 || iu2Var2.allowedInBarrier()) {
                r8f r8fVarCreateObjectVariable = yt8Var.createObjectVariable(iu2Var2.Y[this.C1]);
                cu2[] cu2VarArr3 = iu2Var2.Y;
                int i10 = this.C1;
                cu2 cu2Var3 = cu2VarArr3[i10];
                cu2Var3.i = r8fVarCreateObjectVariable;
                cu2 cu2Var4 = cu2Var3.f;
                int i11 = (cu2Var4 == null || cu2Var4.d != this) ? 0 : cu2Var3.g;
                if (i10 == 0 || i10 == 2) {
                    yt8Var.addLowerBarrier(cu2Var2.i, r8fVarCreateObjectVariable, this.E1 - i11, z2);
                } else {
                    yt8Var.addGreaterBarrier(cu2Var2.i, r8fVarCreateObjectVariable, this.E1 + i11, z2);
                }
                yt8Var.addEquality(cu2Var2.i, r8fVarCreateObjectVariable, this.E1 + i11, i8);
            }
        }
        int i12 = this.C1;
        if (i12 == 0) {
            yt8Var.addEquality(this.S.i, this.Q.i, 0, 8);
            yt8Var.addEquality(this.Q.i, this.c0.S.i, 0, 4);
            yt8Var.addEquality(this.Q.i, this.c0.Q.i, 0, 0);
            return;
        }
        if (i12 == 1) {
            yt8Var.addEquality(this.Q.i, this.S.i, 0, 8);
            yt8Var.addEquality(this.Q.i, this.c0.Q.i, 0, 4);
            yt8Var.addEquality(this.Q.i, this.c0.S.i, 0, 0);
        } else if (i12 == 2) {
            yt8Var.addEquality(this.T.i, this.R.i, 0, 8);
            yt8Var.addEquality(this.R.i, this.c0.T.i, 0, 4);
            yt8Var.addEquality(this.R.i, this.c0.R.i, 0, 0);
        } else if (i12 == 3) {
            yt8Var.addEquality(this.R.i, this.T.i, 0, 8);
            yt8Var.addEquality(this.R.i, this.c0.R.i, 0, 4);
            yt8Var.addEquality(this.R.i, this.c0.T.i, 0, 0);
        }
    }

    public boolean allSolved() {
        int i;
        int i2;
        int i3;
        boolean z = true;
        int i4 = 0;
        while (true) {
            i = this.B1;
            if (i4 >= i) {
                break;
            }
            iu2 iu2Var = this.A1[i4];
            if ((this.D1 || iu2Var.allowedInBarrier()) && ((((i2 = this.C1) == 0 || i2 == 1) && !iu2Var.isResolvedHorizontally()) || (((i3 = this.C1) == 2 || i3 == 3) && !iu2Var.isResolvedVertically()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.B1; i5++) {
            iu2 iu2Var2 = this.A1[i5];
            if (this.D1 || iu2Var2.allowedInBarrier()) {
                if (!z2) {
                    int i6 = this.C1;
                    if (i6 == 0) {
                        iMax = iu2Var2.getAnchor(cu2.b.LEFT).getFinalValue();
                    } else if (i6 == 1) {
                        iMax = iu2Var2.getAnchor(cu2.b.RIGHT).getFinalValue();
                    } else if (i6 == 2) {
                        iMax = iu2Var2.getAnchor(cu2.b.TOP).getFinalValue();
                    } else if (i6 == 3) {
                        iMax = iu2Var2.getAnchor(cu2.b.BOTTOM).getFinalValue();
                    }
                    z2 = true;
                }
                int i7 = this.C1;
                if (i7 == 0) {
                    iMax = Math.min(iMax, iu2Var2.getAnchor(cu2.b.LEFT).getFinalValue());
                } else if (i7 == 1) {
                    iMax = Math.max(iMax, iu2Var2.getAnchor(cu2.b.RIGHT).getFinalValue());
                } else if (i7 == 2) {
                    iMax = Math.min(iMax, iu2Var2.getAnchor(cu2.b.TOP).getFinalValue());
                } else if (i7 == 3) {
                    iMax = Math.max(iMax, iu2Var2.getAnchor(cu2.b.BOTTOM).getFinalValue());
                }
            }
        }
        int i8 = iMax + this.E1;
        int i9 = this.C1;
        if (i9 == 0 || i9 == 1) {
            setFinalHorizontal(i8, i8);
        } else {
            setFinalVertical(i8, i8);
        }
        this.F1 = true;
        return true;
    }

    @Override // defpackage.iu2
    public boolean allowedInBarrier() {
        return true;
    }

    @Deprecated
    public boolean allowsGoneWidget() {
        return this.D1;
    }

    @Override // defpackage.g77, defpackage.iu2
    public void copy(iu2 iu2Var, HashMap<iu2, iu2> map) {
        super.copy(iu2Var, map);
        ao0 ao0Var = (ao0) iu2Var;
        this.C1 = ao0Var.C1;
        this.D1 = ao0Var.D1;
        this.E1 = ao0Var.E1;
    }

    public void g() {
        for (int i = 0; i < this.B1; i++) {
            iu2 iu2Var = this.A1[i];
            if (this.D1 || iu2Var.allowedInBarrier()) {
                int i2 = this.C1;
                if (i2 == 0 || i2 == 1) {
                    iu2Var.e(0, true);
                } else if (i2 == 2 || i2 == 3) {
                    iu2Var.e(1, true);
                }
            }
        }
    }

    public boolean getAllowsGoneWidget() {
        return this.D1;
    }

    public int getBarrierType() {
        return this.C1;
    }

    public int getMargin() {
        return this.E1;
    }

    public int getOrientation() {
        int i = this.C1;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    @Override // defpackage.iu2
    public boolean isResolvedHorizontally() {
        return this.F1;
    }

    @Override // defpackage.iu2
    public boolean isResolvedVertically() {
        return this.F1;
    }

    public void setAllowsGoneWidget(boolean z) {
        this.D1 = z;
    }

    public void setBarrierType(int i) {
        this.C1 = i;
    }

    public void setMargin(int i) {
        this.E1 = i;
    }

    @Override // defpackage.iu2
    public String toString() {
        String str = "[Barrier] " + getDebugName() + " {";
        for (int i = 0; i < this.B1; i++) {
            iu2 iu2Var = this.A1[i];
            if (i > 0) {
                str = str + ", ";
            }
            str = str + iu2Var.getDebugName();
        }
        return str + qqh.e;
    }

    public ao0(String str) {
        setDebugName(str);
    }
}
