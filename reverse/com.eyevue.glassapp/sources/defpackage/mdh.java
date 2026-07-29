package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class mdh extends nrh {
    public pz3 k;
    public c64 l;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[nrh.b.values().length];
            a = iArr;
            try {
                iArr[nrh.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[nrh.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[nrh.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public mdh(iu2 iu2Var) {
        super(iu2Var);
        pz3 pz3Var = new pz3(this);
        this.k = pz3Var;
        this.l = null;
        this.h.e = pz3.a.TOP;
        this.i.e = pz3.a.BOTTOM;
        pz3Var.e = pz3.a.BASELINE;
        this.f = 1;
    }

    @Override // defpackage.nrh
    public void applyToWidget() {
        pz3 pz3Var = this.h;
        if (pz3Var.j) {
            this.b.setY(pz3Var.g);
        }
    }

    @Override // defpackage.nrh
    public void c() {
        iu2 parent;
        iu2 parent2;
        iu2 iu2Var = this.b;
        if (iu2Var.a) {
            this.e.resolve(iu2Var.getHeight());
        }
        if (!this.e.j) {
            this.d = this.b.getVerticalDimensionBehaviour();
            if (this.b.hasBaseline()) {
                this.l = new dt0(this);
            }
            iu2.b bVar = this.d;
            if (bVar != iu2.b.MATCH_CONSTRAINT) {
                if (bVar == iu2.b.MATCH_PARENT && (parent2 = this.b.getParent()) != null && parent2.getVerticalDimensionBehaviour() == iu2.b.FIXED) {
                    int height = (parent2.getHeight() - this.b.R.getMargin()) - this.b.T.getMargin();
                    a(this.h, parent2.f.h, this.b.R.getMargin());
                    a(this.i, parent2.f.i, -this.b.T.getMargin());
                    this.e.resolve(height);
                    return;
                }
                if (this.d == iu2.b.FIXED) {
                    this.e.resolve(this.b.getHeight());
                }
            }
        } else if (this.d == iu2.b.MATCH_PARENT && (parent = this.b.getParent()) != null && parent.getVerticalDimensionBehaviour() == iu2.b.FIXED) {
            a(this.h, parent.f.h, this.b.R.getMargin());
            a(this.i, parent.f.i, -this.b.T.getMargin());
            return;
        }
        c64 c64Var = this.e;
        boolean z = c64Var.j;
        if (z) {
            iu2 iu2Var2 = this.b;
            if (iu2Var2.a) {
                cu2[] cu2VarArr = iu2Var2.Y;
                cu2 cu2Var = cu2VarArr[2];
                cu2 cu2Var2 = cu2Var.f;
                if (cu2Var2 != null && cu2VarArr[3].f != null) {
                    if (iu2Var2.isInVerticalChain()) {
                        this.h.f = this.b.Y[2].getMargin();
                        this.i.f = -this.b.Y[3].getMargin();
                    } else {
                        pz3 pz3VarF = f(this.b.Y[2]);
                        if (pz3VarF != null) {
                            a(this.h, pz3VarF, this.b.Y[2].getMargin());
                        }
                        pz3 pz3VarF2 = f(this.b.Y[3]);
                        if (pz3VarF2 != null) {
                            a(this.i, pz3VarF2, -this.b.Y[3].getMargin());
                        }
                        this.h.b = true;
                        this.i.b = true;
                    }
                    if (this.b.hasBaseline()) {
                        a(this.k, this.h, this.b.getBaselineDistance());
                        return;
                    }
                    return;
                }
                if (cu2Var2 != null) {
                    pz3 pz3VarF3 = f(cu2Var);
                    if (pz3VarF3 != null) {
                        a(this.h, pz3VarF3, this.b.Y[2].getMargin());
                        a(this.i, this.h, this.e.g);
                        if (this.b.hasBaseline()) {
                            a(this.k, this.h, this.b.getBaselineDistance());
                            return;
                        }
                        return;
                    }
                    return;
                }
                cu2 cu2Var3 = cu2VarArr[3];
                if (cu2Var3.f != null) {
                    pz3 pz3VarF4 = f(cu2Var3);
                    if (pz3VarF4 != null) {
                        a(this.i, pz3VarF4, -this.b.Y[3].getMargin());
                        a(this.h, this.i, -this.e.g);
                    }
                    if (this.b.hasBaseline()) {
                        a(this.k, this.h, this.b.getBaselineDistance());
                        return;
                    }
                    return;
                }
                cu2 cu2Var4 = cu2VarArr[4];
                if (cu2Var4.f != null) {
                    pz3 pz3VarF5 = f(cu2Var4);
                    if (pz3VarF5 != null) {
                        a(this.k, pz3VarF5, 0);
                        a(this.h, this.k, -this.b.getBaselineDistance());
                        a(this.i, this.h, this.e.g);
                        return;
                    }
                    return;
                }
                if ((iu2Var2 instanceof d77) || iu2Var2.getParent() == null || this.b.getAnchor(cu2.b.CENTER).f != null) {
                    return;
                }
                a(this.h, this.b.getParent().f.h, this.b.getY());
                a(this.i, this.h, this.e.g);
                if (this.b.hasBaseline()) {
                    a(this.k, this.h, this.b.getBaselineDistance());
                    return;
                }
                return;
            }
        }
        if (z || this.d != iu2.b.MATCH_CONSTRAINT) {
            c64Var.addDependency(this);
        } else {
            iu2 iu2Var3 = this.b;
            int i = iu2Var3.x;
            if (i == 2) {
                iu2 parent3 = iu2Var3.getParent();
                if (parent3 != null) {
                    c64 c64Var2 = parent3.f.e;
                    this.e.l.add(c64Var2);
                    c64Var2.k.add(this.e);
                    c64 c64Var3 = this.e;
                    c64Var3.b = true;
                    c64Var3.k.add(this.h);
                    this.e.k.add(this.i);
                }
            } else if (i == 3 && !iu2Var3.isInVerticalChain()) {
                iu2 iu2Var4 = this.b;
                if (iu2Var4.w != 3) {
                    c64 c64Var4 = iu2Var4.e.e;
                    this.e.l.add(c64Var4);
                    c64Var4.k.add(this.e);
                    c64 c64Var5 = this.e;
                    c64Var5.b = true;
                    c64Var5.k.add(this.h);
                    this.e.k.add(this.i);
                }
            }
        }
        iu2 iu2Var5 = this.b;
        cu2[] cu2VarArr2 = iu2Var5.Y;
        cu2 cu2Var5 = cu2VarArr2[2];
        cu2 cu2Var6 = cu2Var5.f;
        if (cu2Var6 != null && cu2VarArr2[3].f != null) {
            if (iu2Var5.isInVerticalChain()) {
                this.h.f = this.b.Y[2].getMargin();
                this.i.f = -this.b.Y[3].getMargin();
            } else {
                pz3 pz3VarF6 = f(this.b.Y[2]);
                pz3 pz3VarF7 = f(this.b.Y[3]);
                if (pz3VarF6 != null) {
                    pz3VarF6.addDependency(this);
                }
                if (pz3VarF7 != null) {
                    pz3VarF7.addDependency(this);
                }
                this.j = nrh.b.CENTER;
            }
            if (this.b.hasBaseline()) {
                b(this.k, this.h, 1, this.l);
            }
        } else if (cu2Var6 != null) {
            pz3 pz3VarF8 = f(cu2Var5);
            if (pz3VarF8 != null) {
                a(this.h, pz3VarF8, this.b.Y[2].getMargin());
                b(this.i, this.h, 1, this.e);
                if (this.b.hasBaseline()) {
                    b(this.k, this.h, 1, this.l);
                }
                iu2.b bVar2 = this.d;
                iu2.b bVar3 = iu2.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.b.getDimensionRatio() > 0.0f) {
                    a97 a97Var = this.b.e;
                    if (a97Var.d == bVar3) {
                        a97Var.e.k.add(this.e);
                        this.e.l.add(this.b.e.e);
                        this.e.a = this;
                    }
                }
            }
        } else {
            cu2 cu2Var7 = cu2VarArr2[3];
            if (cu2Var7.f != null) {
                pz3 pz3VarF9 = f(cu2Var7);
                if (pz3VarF9 != null) {
                    a(this.i, pz3VarF9, -this.b.Y[3].getMargin());
                    b(this.h, this.i, -1, this.e);
                    if (this.b.hasBaseline()) {
                        b(this.k, this.h, 1, this.l);
                    }
                }
            } else {
                cu2 cu2Var8 = cu2VarArr2[4];
                if (cu2Var8.f != null) {
                    pz3 pz3VarF10 = f(cu2Var8);
                    if (pz3VarF10 != null) {
                        a(this.k, pz3VarF10, 0);
                        b(this.h, this.k, -1, this.l);
                        b(this.i, this.h, 1, this.e);
                    }
                } else if (!(iu2Var5 instanceof d77) && iu2Var5.getParent() != null) {
                    a(this.h, this.b.getParent().f.h, this.b.getY());
                    b(this.i, this.h, 1, this.e);
                    if (this.b.hasBaseline()) {
                        b(this.k, this.h, 1, this.l);
                    }
                    iu2.b bVar4 = this.d;
                    iu2.b bVar5 = iu2.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.b.getDimensionRatio() > 0.0f) {
                        a97 a97Var2 = this.b.e;
                        if (a97Var2.d == bVar5) {
                            a97Var2.e.k.add(this.e);
                            this.e.l.add(this.b.e.e);
                            this.e.a = this;
                        }
                    }
                }
            }
        }
        if (this.e.l.size() == 0) {
            this.e.c = true;
        }
    }

    @Override // defpackage.nrh
    public void d() {
        this.c = null;
        this.h.clear();
        this.i.clear();
        this.k.clear();
        this.e.clear();
        this.g = false;
    }

    @Override // defpackage.nrh
    public void h() {
        this.g = false;
        this.h.clear();
        this.h.j = false;
        this.i.clear();
        this.i.j = false;
        this.k.clear();
        this.k.j = false;
        this.e.j = false;
    }

    @Override // defpackage.nrh
    public boolean i() {
        return this.d != iu2.b.MATCH_CONSTRAINT || this.b.x == 0;
    }

    public String toString() {
        return "VerticalRun " + this.b.getDebugName();
    }

    @Override // defpackage.nrh, defpackage.jz3
    public void update(jz3 jz3Var) {
        float f;
        float dimensionRatio;
        float dimensionRatio2;
        int i;
        int i2 = a.a[this.j.ordinal()];
        if (i2 == 1) {
            l(jz3Var);
        } else if (i2 == 2) {
            k(jz3Var);
        } else if (i2 == 3) {
            iu2 iu2Var = this.b;
            j(jz3Var, iu2Var.R, iu2Var.T, 1);
            return;
        }
        c64 c64Var = this.e;
        if (c64Var.c && !c64Var.j && this.d == iu2.b.MATCH_CONSTRAINT) {
            iu2 iu2Var2 = this.b;
            int i3 = iu2Var2.x;
            if (i3 == 2) {
                iu2 parent = iu2Var2.getParent();
                if (parent != null) {
                    c64 c64Var2 = parent.f.e;
                    if (c64Var2.j) {
                        this.e.resolve((int) ((c64Var2.g * this.b.E) + 0.5f));
                    }
                }
            } else if (i3 == 3 && iu2Var2.e.e.j) {
                int dimensionRatioSide = iu2Var2.getDimensionRatioSide();
                if (dimensionRatioSide != -1) {
                    if (dimensionRatioSide == 0) {
                        iu2 iu2Var3 = this.b;
                        dimensionRatio2 = iu2Var3.e.e.g * iu2Var3.getDimensionRatio();
                        i = (int) (dimensionRatio2 + 0.5f);
                    } else if (dimensionRatioSide != 1) {
                        i = 0;
                    } else {
                        iu2 iu2Var4 = this.b;
                        f = iu2Var4.e.e.g;
                        dimensionRatio = iu2Var4.getDimensionRatio();
                    }
                    this.e.resolve(i);
                } else {
                    iu2 iu2Var5 = this.b;
                    f = iu2Var5.e.e.g;
                    dimensionRatio = iu2Var5.getDimensionRatio();
                }
                dimensionRatio2 = f / dimensionRatio;
                i = (int) (dimensionRatio2 + 0.5f);
                this.e.resolve(i);
            }
        }
        pz3 pz3Var = this.h;
        if (pz3Var.c) {
            pz3 pz3Var2 = this.i;
            if (pz3Var2.c) {
                if (pz3Var.j && pz3Var2.j && this.e.j) {
                    return;
                }
                if (!this.e.j && this.d == iu2.b.MATCH_CONSTRAINT) {
                    iu2 iu2Var6 = this.b;
                    if (iu2Var6.w == 0 && !iu2Var6.isInVerticalChain()) {
                        pz3 pz3Var3 = this.h.l.get(0);
                        pz3 pz3Var4 = this.i.l.get(0);
                        int i4 = pz3Var3.g;
                        pz3 pz3Var5 = this.h;
                        int i5 = i4 + pz3Var5.f;
                        int i6 = pz3Var4.g + this.i.f;
                        pz3Var5.resolve(i5);
                        this.i.resolve(i6);
                        this.e.resolve(i6 - i5);
                        return;
                    }
                }
                if (!this.e.j && this.d == iu2.b.MATCH_CONSTRAINT && this.a == 1 && this.h.l.size() > 0 && this.i.l.size() > 0) {
                    pz3 pz3Var6 = this.h.l.get(0);
                    int i7 = (this.i.l.get(0).g + this.i.f) - (pz3Var6.g + this.h.f);
                    c64 c64Var3 = this.e;
                    int i8 = c64Var3.m;
                    if (i7 < i8) {
                        c64Var3.resolve(i7);
                    } else {
                        c64Var3.resolve(i8);
                    }
                }
                if (this.e.j && this.h.l.size() > 0 && this.i.l.size() > 0) {
                    pz3 pz3Var7 = this.h.l.get(0);
                    pz3 pz3Var8 = this.i.l.get(0);
                    int i9 = pz3Var7.g + this.h.f;
                    int i10 = pz3Var8.g + this.i.f;
                    float verticalBiasPercent = this.b.getVerticalBiasPercent();
                    if (pz3Var7 == pz3Var8) {
                        i9 = pz3Var7.g;
                        i10 = pz3Var8.g;
                        verticalBiasPercent = 0.5f;
                    }
                    this.h.resolve((int) (i9 + 0.5f + (((i10 - i9) - this.e.g) * verticalBiasPercent)));
                    this.i.resolve(this.h.g + this.e.g);
                }
            }
        }
    }
}
