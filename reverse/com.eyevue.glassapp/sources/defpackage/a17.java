package defpackage;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class a17 extends iu2 {
    public static final int I1 = 0;
    public static final int J1 = 1;
    public static final int K1 = 0;
    public static final int L1 = 1;
    public static final int M1 = 2;
    public static final int N1 = -1;
    public float A1 = -1.0f;
    public int B1 = -1;
    public int C1 = -1;
    public boolean D1 = true;
    public cu2 E1 = this.R;
    public int F1 = 0;
    public int G1 = 0;
    public boolean H1;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[cu2.b.values().length];
            a = iArr;
            try {
                iArr[cu2.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[cu2.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[cu2.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[cu2.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[cu2.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[cu2.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[cu2.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[cu2.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[cu2.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public a17() {
        this.Z.clear();
        this.Z.add(this.E1);
        int length = this.Y.length;
        for (int i = 0; i < length; i++) {
            this.Y[i] = this.E1;
        }
    }

    @Override // defpackage.iu2
    public void addToSolver(yt8 yt8Var, boolean z) {
        ju2 ju2Var = (ju2) getParent();
        if (ju2Var == null) {
            return;
        }
        cu2 anchor = ju2Var.getAnchor(cu2.b.LEFT);
        cu2 anchor2 = ju2Var.getAnchor(cu2.b.RIGHT);
        iu2 iu2Var = this.c0;
        boolean z2 = iu2Var != null && iu2Var.b0[0] == iu2.b.WRAP_CONTENT;
        if (this.F1 == 0) {
            anchor = ju2Var.getAnchor(cu2.b.TOP);
            anchor2 = ju2Var.getAnchor(cu2.b.BOTTOM);
            iu2 iu2Var2 = this.c0;
            z2 = iu2Var2 != null && iu2Var2.b0[1] == iu2.b.WRAP_CONTENT;
        }
        if (this.H1 && this.E1.hasFinalValue()) {
            r8f r8fVarCreateObjectVariable = yt8Var.createObjectVariable(this.E1);
            yt8Var.addEquality(r8fVarCreateObjectVariable, this.E1.getFinalValue());
            if (this.B1 != -1) {
                if (z2) {
                    yt8Var.addGreaterThan(yt8Var.createObjectVariable(anchor2), r8fVarCreateObjectVariable, 0, 5);
                }
            } else if (this.C1 != -1 && z2) {
                r8f r8fVarCreateObjectVariable2 = yt8Var.createObjectVariable(anchor2);
                yt8Var.addGreaterThan(r8fVarCreateObjectVariable, yt8Var.createObjectVariable(anchor), 0, 5);
                yt8Var.addGreaterThan(r8fVarCreateObjectVariable2, r8fVarCreateObjectVariable, 0, 5);
            }
            this.H1 = false;
            return;
        }
        if (this.B1 != -1) {
            r8f r8fVarCreateObjectVariable3 = yt8Var.createObjectVariable(this.E1);
            yt8Var.addEquality(r8fVarCreateObjectVariable3, yt8Var.createObjectVariable(anchor), this.B1, 8);
            if (z2) {
                yt8Var.addGreaterThan(yt8Var.createObjectVariable(anchor2), r8fVarCreateObjectVariable3, 0, 5);
                return;
            }
            return;
        }
        if (this.C1 == -1) {
            if (this.A1 != -1.0f) {
                yt8Var.addConstraint(yt8.createRowDimensionPercent(yt8Var, yt8Var.createObjectVariable(this.E1), yt8Var.createObjectVariable(anchor2), this.A1));
                return;
            }
            return;
        }
        r8f r8fVarCreateObjectVariable4 = yt8Var.createObjectVariable(this.E1);
        r8f r8fVarCreateObjectVariable5 = yt8Var.createObjectVariable(anchor2);
        yt8Var.addEquality(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable5, -this.C1, 8);
        if (z2) {
            yt8Var.addGreaterThan(r8fVarCreateObjectVariable4, yt8Var.createObjectVariable(anchor), 0, 5);
            yt8Var.addGreaterThan(r8fVarCreateObjectVariable5, r8fVarCreateObjectVariable4, 0, 5);
        }
    }

    @Override // defpackage.iu2
    public boolean allowedInBarrier() {
        return true;
    }

    @Override // defpackage.iu2
    public void copy(iu2 iu2Var, HashMap<iu2, iu2> map) {
        super.copy(iu2Var, map);
        a17 a17Var = (a17) iu2Var;
        this.A1 = a17Var.A1;
        this.B1 = a17Var.B1;
        this.C1 = a17Var.C1;
        this.D1 = a17Var.D1;
        setOrientation(a17Var.F1);
    }

    public void cyclePosition() {
        if (this.B1 != -1) {
            i();
        } else if (this.A1 != -1.0f) {
            h();
        } else if (this.C1 != -1) {
            g();
        }
    }

    public void g() {
        int x = getX();
        if (this.F1 == 0) {
            x = getY();
        }
        setGuideBegin(x);
    }

    public cu2 getAnchor() {
        return this.E1;
    }

    public int getOrientation() {
        return this.F1;
    }

    public int getRelativeBegin() {
        return this.B1;
    }

    public int getRelativeBehaviour() {
        if (this.A1 != -1.0f) {
            return 0;
        }
        if (this.B1 != -1) {
            return 1;
        }
        return this.C1 != -1 ? 2 : -1;
    }

    public int getRelativeEnd() {
        return this.C1;
    }

    public float getRelativePercent() {
        return this.A1;
    }

    @Override // defpackage.iu2
    public String getType() {
        return "Guideline";
    }

    public void h() {
        int width = getParent().getWidth() - getX();
        if (this.F1 == 0) {
            width = getParent().getHeight() - getY();
        }
        setGuideEnd(width);
    }

    public void i() {
        float x = getX() / getParent().getWidth();
        if (this.F1 == 0) {
            x = getY() / getParent().getHeight();
        }
        setGuidePercent(x);
    }

    public boolean isPercent() {
        return this.A1 != -1.0f && this.B1 == -1 && this.C1 == -1;
    }

    @Override // defpackage.iu2
    public boolean isResolvedHorizontally() {
        return this.H1;
    }

    @Override // defpackage.iu2
    public boolean isResolvedVertically() {
        return this.H1;
    }

    public void setFinalValue(int i) {
        this.E1.setFinalValue(i);
        this.H1 = true;
    }

    public void setGuideBegin(int i) {
        if (i > -1) {
            this.A1 = -1.0f;
            this.B1 = i;
            this.C1 = -1;
        }
    }

    public void setGuideEnd(int i) {
        if (i > -1) {
            this.A1 = -1.0f;
            this.B1 = -1;
            this.C1 = i;
        }
    }

    public void setGuidePercent(int i) {
        setGuidePercent(i / 100.0f);
    }

    public void setMinimumPosition(int i) {
        this.G1 = i;
    }

    public void setOrientation(int i) {
        if (this.F1 == i) {
            return;
        }
        this.F1 = i;
        this.Z.clear();
        if (this.F1 == 1) {
            this.E1 = this.Q;
        } else {
            this.E1 = this.R;
        }
        this.Z.add(this.E1);
        int length = this.Y.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.Y[i2] = this.E1;
        }
    }

    @Override // defpackage.iu2
    public void updateFromSolver(yt8 yt8Var, boolean z) {
        if (getParent() == null) {
            return;
        }
        int objectVariableValue = yt8Var.getObjectVariableValue(this.E1);
        if (this.F1 == 1) {
            setX(objectVariableValue);
            setY(0);
            setHeight(getParent().getHeight());
            setWidth(0);
            return;
        }
        setX(0);
        setY(objectVariableValue);
        setWidth(getParent().getWidth());
        setHeight(0);
    }

    @Override // defpackage.iu2
    public cu2 getAnchor(cu2.b bVar) {
        int i = a.a[bVar.ordinal()];
        if (i == 1 || i == 2) {
            if (this.F1 == 1) {
                return this.E1;
            }
            return null;
        }
        if ((i == 3 || i == 4) && this.F1 == 0) {
            return this.E1;
        }
        return null;
    }

    public void setGuidePercent(float f) {
        if (f > -1.0f) {
            this.A1 = f;
            this.B1 = -1;
            this.C1 = -1;
        }
    }
}
