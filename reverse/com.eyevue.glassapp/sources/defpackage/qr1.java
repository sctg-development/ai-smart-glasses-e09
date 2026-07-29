package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class qr1 {
    public iu2 a;
    public iu2 b;
    public iu2 c;
    public iu2 d;
    public iu2 e;
    public iu2 f;
    public iu2 g;
    public ArrayList<iu2> h;
    public int i;
    public int j;
    public float k = 0.0f;
    public int l;
    public int m;
    public int n;
    public boolean o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;

    public qr1(iu2 iu2Var, int i, boolean z) {
        this.a = iu2Var;
        this.p = i;
        this.q = z;
    }

    private void defineChainProperties() {
        int i = this.p * 2;
        iu2 iu2Var = this.a;
        this.o = true;
        iu2 iu2Var2 = iu2Var;
        boolean z = false;
        while (!z) {
            this.i++;
            iu2[] iu2VarArr = iu2Var.P0;
            int i2 = this.p;
            iu2 iu2Var3 = null;
            iu2VarArr[i2] = null;
            iu2Var.O0[i2] = null;
            if (iu2Var.getVisibility() != 8) {
                this.l++;
                iu2.b dimensionBehaviour = iu2Var.getDimensionBehaviour(this.p);
                iu2.b bVar = iu2.b.MATCH_CONSTRAINT;
                if (dimensionBehaviour != bVar) {
                    this.m += iu2Var.getLength(this.p);
                }
                int margin = this.m + iu2Var.Y[i].getMargin();
                this.m = margin;
                int i3 = i + 1;
                this.m = margin + iu2Var.Y[i3].getMargin();
                int margin2 = this.n + iu2Var.Y[i].getMargin();
                this.n = margin2;
                this.n = margin2 + iu2Var.Y[i3].getMargin();
                if (this.b == null) {
                    this.b = iu2Var;
                }
                this.d = iu2Var;
                iu2.b[] bVarArr = iu2Var.b0;
                int i4 = this.p;
                if (bVarArr[i4] == bVar) {
                    int i5 = iu2Var.y[i4];
                    if (i5 == 0 || i5 == 3 || i5 == 2) {
                        this.j++;
                        float f = iu2Var.N0[i4];
                        if (f > 0.0f) {
                            this.k += f;
                        }
                        if (isMatchConstraintEqualityCandidate(iu2Var, i4)) {
                            if (f < 0.0f) {
                                this.r = true;
                            } else {
                                this.s = true;
                            }
                            if (this.h == null) {
                                this.h = new ArrayList<>();
                            }
                            this.h.add(iu2Var);
                        }
                        if (this.f == null) {
                            this.f = iu2Var;
                        }
                        iu2 iu2Var4 = this.g;
                        if (iu2Var4 != null) {
                            iu2Var4.O0[this.p] = iu2Var;
                        }
                        this.g = iu2Var;
                    }
                    if (this.p == 0) {
                        if (iu2Var.w != 0 || iu2Var.z != 0 || iu2Var.A != 0) {
                            this.o = false;
                        }
                    } else if (iu2Var.x != 0 || iu2Var.C != 0 || iu2Var.D != 0) {
                        this.o = false;
                    }
                    if (iu2Var.f0 != 0.0f) {
                        this.o = false;
                        this.u = true;
                    }
                }
            }
            if (iu2Var2 != iu2Var) {
                iu2Var2.P0[this.p] = iu2Var;
            }
            cu2 cu2Var = iu2Var.Y[i + 1].f;
            if (cu2Var != null) {
                iu2 iu2Var5 = cu2Var.d;
                cu2 cu2Var2 = iu2Var5.Y[i].f;
                if (cu2Var2 != null && cu2Var2.d == iu2Var) {
                    iu2Var3 = iu2Var5;
                }
            }
            if (iu2Var3 == null) {
                iu2Var3 = iu2Var;
                z = true;
            }
            iu2Var2 = iu2Var;
            iu2Var = iu2Var3;
        }
        iu2 iu2Var6 = this.b;
        if (iu2Var6 != null) {
            this.m -= iu2Var6.Y[i].getMargin();
        }
        iu2 iu2Var7 = this.d;
        if (iu2Var7 != null) {
            this.m -= iu2Var7.Y[i + 1].getMargin();
        }
        this.c = iu2Var;
        if (this.p == 0 && this.q) {
            this.e = iu2Var;
        } else {
            this.e = this.a;
        }
        this.t = this.s && this.r;
    }

    private static boolean isMatchConstraintEqualityCandidate(iu2 iu2Var, int i) {
        int i2;
        return iu2Var.getVisibility() != 8 && iu2Var.b0[i] == iu2.b.MATCH_CONSTRAINT && ((i2 = iu2Var.y[i]) == 0 || i2 == 3);
    }

    public void define() {
        if (!this.v) {
            defineChainProperties();
        }
        this.v = true;
    }

    public iu2 getFirst() {
        return this.a;
    }

    public iu2 getFirstMatchConstraintWidget() {
        return this.f;
    }

    public iu2 getFirstVisibleWidget() {
        return this.b;
    }

    public iu2 getHead() {
        return this.e;
    }

    public iu2 getLast() {
        return this.c;
    }

    public iu2 getLastMatchConstraintWidget() {
        return this.g;
    }

    public iu2 getLastVisibleWidget() {
        return this.d;
    }

    public float getTotalWeight() {
        return this.k;
    }
}
