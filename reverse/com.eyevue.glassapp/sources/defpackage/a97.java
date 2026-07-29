package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class a97 extends nrh {
    public static int[] k = new int[2];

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

    public a97(iu2 iu2Var) {
        super(iu2Var);
        this.h.e = pz3.a.LEFT;
        this.i.e = pz3.a.RIGHT;
        this.f = 0;
    }

    private void computeInsetRatio(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    @Override // defpackage.nrh
    public void applyToWidget() {
        pz3 pz3Var = this.h;
        if (pz3Var.j) {
            this.b.setX(pz3Var.g);
        }
    }

    @Override // defpackage.nrh
    public void c() {
        iu2 parent;
        iu2 parent2;
        iu2 iu2Var = this.b;
        if (iu2Var.a) {
            this.e.resolve(iu2Var.getWidth());
        }
        if (this.e.j) {
            iu2.b bVar = this.d;
            iu2.b bVar2 = iu2.b.MATCH_PARENT;
            if (bVar == bVar2 && (parent = this.b.getParent()) != null && (parent.getHorizontalDimensionBehaviour() == iu2.b.FIXED || parent.getHorizontalDimensionBehaviour() == bVar2)) {
                a(this.h, parent.e.h, this.b.Q.getMargin());
                a(this.i, parent.e.i, -this.b.S.getMargin());
                return;
            }
        } else {
            iu2.b horizontalDimensionBehaviour = this.b.getHorizontalDimensionBehaviour();
            this.d = horizontalDimensionBehaviour;
            if (horizontalDimensionBehaviour != iu2.b.MATCH_CONSTRAINT) {
                iu2.b bVar3 = iu2.b.MATCH_PARENT;
                if (horizontalDimensionBehaviour == bVar3 && (parent2 = this.b.getParent()) != null && (parent2.getHorizontalDimensionBehaviour() == iu2.b.FIXED || parent2.getHorizontalDimensionBehaviour() == bVar3)) {
                    int width = (parent2.getWidth() - this.b.Q.getMargin()) - this.b.S.getMargin();
                    a(this.h, parent2.e.h, this.b.Q.getMargin());
                    a(this.i, parent2.e.i, -this.b.S.getMargin());
                    this.e.resolve(width);
                    return;
                }
                if (this.d == iu2.b.FIXED) {
                    this.e.resolve(this.b.getWidth());
                }
            }
        }
        c64 c64Var = this.e;
        if (c64Var.j) {
            iu2 iu2Var2 = this.b;
            if (iu2Var2.a) {
                cu2[] cu2VarArr = iu2Var2.Y;
                cu2 cu2Var = cu2VarArr[0];
                cu2 cu2Var2 = cu2Var.f;
                if (cu2Var2 != null && cu2VarArr[1].f != null) {
                    if (iu2Var2.isInHorizontalChain()) {
                        this.h.f = this.b.Y[0].getMargin();
                        this.i.f = -this.b.Y[1].getMargin();
                        return;
                    }
                    pz3 pz3VarF = f(this.b.Y[0]);
                    if (pz3VarF != null) {
                        a(this.h, pz3VarF, this.b.Y[0].getMargin());
                    }
                    pz3 pz3VarF2 = f(this.b.Y[1]);
                    if (pz3VarF2 != null) {
                        a(this.i, pz3VarF2, -this.b.Y[1].getMargin());
                    }
                    this.h.b = true;
                    this.i.b = true;
                    return;
                }
                if (cu2Var2 != null) {
                    pz3 pz3VarF3 = f(cu2Var);
                    if (pz3VarF3 != null) {
                        a(this.h, pz3VarF3, this.b.Y[0].getMargin());
                        a(this.i, this.h, this.e.g);
                        return;
                    }
                    return;
                }
                cu2 cu2Var3 = cu2VarArr[1];
                if (cu2Var3.f != null) {
                    pz3 pz3VarF4 = f(cu2Var3);
                    if (pz3VarF4 != null) {
                        a(this.i, pz3VarF4, -this.b.Y[1].getMargin());
                        a(this.h, this.i, -this.e.g);
                        return;
                    }
                    return;
                }
                if ((iu2Var2 instanceof d77) || iu2Var2.getParent() == null || this.b.getAnchor(cu2.b.CENTER).f != null) {
                    return;
                }
                a(this.h, this.b.getParent().e.h, this.b.getX());
                a(this.i, this.h, this.e.g);
                return;
            }
        }
        if (this.d == iu2.b.MATCH_CONSTRAINT) {
            iu2 iu2Var3 = this.b;
            int i = iu2Var3.w;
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
            } else if (i == 3) {
                if (iu2Var3.x == 3) {
                    this.h.a = this;
                    this.i.a = this;
                    mdh mdhVar = iu2Var3.f;
                    mdhVar.h.a = this;
                    mdhVar.i.a = this;
                    c64Var.a = this;
                    if (iu2Var3.isInVerticalChain()) {
                        this.e.l.add(this.b.f.e);
                        this.b.f.e.k.add(this.e);
                        mdh mdhVar2 = this.b.f;
                        mdhVar2.e.a = this;
                        this.e.l.add(mdhVar2.h);
                        this.e.l.add(this.b.f.i);
                        this.b.f.h.k.add(this.e);
                        this.b.f.i.k.add(this.e);
                    } else if (this.b.isInHorizontalChain()) {
                        this.b.f.e.l.add(this.e);
                        this.e.k.add(this.b.f.e);
                    } else {
                        this.b.f.e.l.add(this.e);
                    }
                } else {
                    c64 c64Var4 = iu2Var3.f.e;
                    c64Var.l.add(c64Var4);
                    c64Var4.k.add(this.e);
                    this.b.f.h.k.add(this.e);
                    this.b.f.i.k.add(this.e);
                    c64 c64Var5 = this.e;
                    c64Var5.b = true;
                    c64Var5.k.add(this.h);
                    this.e.k.add(this.i);
                    this.h.l.add(this.e);
                    this.i.l.add(this.e);
                }
            }
        }
        iu2 iu2Var4 = this.b;
        cu2[] cu2VarArr2 = iu2Var4.Y;
        cu2 cu2Var4 = cu2VarArr2[0];
        cu2 cu2Var5 = cu2Var4.f;
        if (cu2Var5 != null && cu2VarArr2[1].f != null) {
            if (iu2Var4.isInHorizontalChain()) {
                this.h.f = this.b.Y[0].getMargin();
                this.i.f = -this.b.Y[1].getMargin();
                return;
            }
            pz3 pz3VarF5 = f(this.b.Y[0]);
            pz3 pz3VarF6 = f(this.b.Y[1]);
            if (pz3VarF5 != null) {
                pz3VarF5.addDependency(this);
            }
            if (pz3VarF6 != null) {
                pz3VarF6.addDependency(this);
            }
            this.j = nrh.b.CENTER;
            return;
        }
        if (cu2Var5 != null) {
            pz3 pz3VarF7 = f(cu2Var4);
            if (pz3VarF7 != null) {
                a(this.h, pz3VarF7, this.b.Y[0].getMargin());
                b(this.i, this.h, 1, this.e);
                return;
            }
            return;
        }
        cu2 cu2Var6 = cu2VarArr2[1];
        if (cu2Var6.f != null) {
            pz3 pz3VarF8 = f(cu2Var6);
            if (pz3VarF8 != null) {
                a(this.i, pz3VarF8, -this.b.Y[1].getMargin());
                b(this.h, this.i, -1, this.e);
                return;
            }
            return;
        }
        if ((iu2Var4 instanceof d77) || iu2Var4.getParent() == null) {
            return;
        }
        a(this.h, this.b.getParent().e.h, this.b.getX());
        b(this.i, this.h, 1, this.e);
    }

    @Override // defpackage.nrh
    public void d() {
        this.c = null;
        this.h.clear();
        this.i.clear();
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
        this.e.j = false;
    }

    @Override // defpackage.nrh
    public boolean i() {
        return this.d != iu2.b.MATCH_CONSTRAINT || this.b.w == 0;
    }

    public String toString() {
        return "HorizontalRun " + this.b.getDebugName();
    }

    /* JADX WARN: Code duplicated, block: B:125:0x02df  */
    /* JADX WARN: Code duplicated, block: B:127:0x02ee  */
    @Override // defpackage.nrh, defpackage.jz3
    public void update(jz3 jz3Var) {
        int iE;
        int i;
        int iE2;
        float f;
        float dimensionRatio;
        float dimensionRatio2;
        int i2;
        int i3 = a.a[this.j.ordinal()];
        if (i3 == 1) {
            l(jz3Var);
        } else if (i3 == 2) {
            k(jz3Var);
        } else if (i3 == 3) {
            iu2 iu2Var = this.b;
            j(jz3Var, iu2Var.Q, iu2Var.S, 0);
            return;
        }
        if (!this.e.j && this.d == iu2.b.MATCH_CONSTRAINT) {
            iu2 iu2Var2 = this.b;
            int i4 = iu2Var2.w;
            if (i4 == 2) {
                iu2 parent = iu2Var2.getParent();
                if (parent != null) {
                    c64 c64Var = parent.e.e;
                    if (c64Var.j) {
                        this.e.resolve((int) ((c64Var.g * this.b.B) + 0.5f));
                    }
                }
            } else if (i4 == 3) {
                int i5 = iu2Var2.x;
                if (i5 == 0 || i5 == 3) {
                    mdh mdhVar = iu2Var2.f;
                    pz3 pz3Var = mdhVar.h;
                    pz3 pz3Var2 = mdhVar.i;
                    boolean z = iu2Var2.Q.f != null;
                    boolean z2 = iu2Var2.R.f != null;
                    boolean z3 = iu2Var2.S.f != null;
                    boolean z4 = iu2Var2.T.f != null;
                    int dimensionRatioSide = iu2Var2.getDimensionRatioSide();
                    if (z && z2 && z3 && z4) {
                        float dimensionRatio3 = this.b.getDimensionRatio();
                        if (pz3Var.j && pz3Var2.j) {
                            pz3 pz3Var3 = this.h;
                            if (pz3Var3.c && this.i.c) {
                                computeInsetRatio(k, pz3Var3.l.get(0).g + this.h.f, this.i.l.get(0).g - this.i.f, pz3Var.g + pz3Var.f, pz3Var2.g - pz3Var2.f, dimensionRatio3, dimensionRatioSide);
                                this.e.resolve(k[0]);
                                this.b.f.e.resolve(k[1]);
                                return;
                            }
                            return;
                        }
                        pz3 pz3Var4 = this.h;
                        if (pz3Var4.j) {
                            pz3 pz3Var5 = this.i;
                            if (pz3Var5.j) {
                                if (!pz3Var.c || !pz3Var2.c) {
                                    return;
                                }
                                computeInsetRatio(k, pz3Var4.g + pz3Var4.f, pz3Var5.g - pz3Var5.f, pz3Var.l.get(0).g + pz3Var.f, pz3Var2.l.get(0).g - pz3Var2.f, dimensionRatio3, dimensionRatioSide);
                                this.e.resolve(k[0]);
                                this.b.f.e.resolve(k[1]);
                            }
                        }
                        pz3 pz3Var6 = this.h;
                        if (!pz3Var6.c || !this.i.c || !pz3Var.c || !pz3Var2.c) {
                            return;
                        }
                        computeInsetRatio(k, pz3Var6.l.get(0).g + this.h.f, this.i.l.get(0).g - this.i.f, pz3Var.l.get(0).g + pz3Var.f, pz3Var2.l.get(0).g - pz3Var2.f, dimensionRatio3, dimensionRatioSide);
                        this.e.resolve(k[0]);
                        this.b.f.e.resolve(k[1]);
                    } else if (z && z3) {
                        if (!this.h.c || !this.i.c) {
                            return;
                        }
                        float dimensionRatio4 = this.b.getDimensionRatio();
                        int i6 = this.h.l.get(0).g + this.h.f;
                        int i7 = this.i.l.get(0).g - this.i.f;
                        if (dimensionRatioSide == -1 || dimensionRatioSide == 0) {
                            int iE3 = e(i7 - i6, 0);
                            int i8 = (int) ((iE3 * dimensionRatio4) + 0.5f);
                            int iE4 = e(i8, 1);
                            if (i8 != iE4) {
                                iE3 = (int) ((iE4 / dimensionRatio4) + 0.5f);
                            }
                            this.e.resolve(iE3);
                            this.b.f.e.resolve(iE4);
                        } else if (dimensionRatioSide == 1) {
                            int iE5 = e(i7 - i6, 0);
                            int i9 = (int) ((iE5 / dimensionRatio4) + 0.5f);
                            int iE6 = e(i9, 1);
                            if (i9 != iE6) {
                                iE5 = (int) ((iE6 * dimensionRatio4) + 0.5f);
                            }
                            this.e.resolve(iE5);
                            this.b.f.e.resolve(iE6);
                        }
                    } else if (z2 && z4) {
                        if (!pz3Var.c || !pz3Var2.c) {
                            return;
                        }
                        float dimensionRatio5 = this.b.getDimensionRatio();
                        int i10 = pz3Var.l.get(0).g + pz3Var.f;
                        int i11 = pz3Var2.l.get(0).g - pz3Var2.f;
                        if (dimensionRatioSide == -1) {
                            iE = e(i11 - i10, 1);
                            i = (int) ((iE / dimensionRatio5) + 0.5f);
                            iE2 = e(i, 0);
                            if (i != iE2) {
                                iE = (int) ((iE2 * dimensionRatio5) + 0.5f);
                            }
                            this.e.resolve(iE2);
                            this.b.f.e.resolve(iE);
                        } else if (dimensionRatioSide == 0) {
                            int iE7 = e(i11 - i10, 1);
                            int i12 = (int) ((iE7 * dimensionRatio5) + 0.5f);
                            int iE8 = e(i12, 0);
                            if (i12 != iE8) {
                                iE7 = (int) ((iE8 / dimensionRatio5) + 0.5f);
                            }
                            this.e.resolve(iE8);
                            this.b.f.e.resolve(iE7);
                        } else if (dimensionRatioSide == 1) {
                            iE = e(i11 - i10, 1);
                            i = (int) ((iE / dimensionRatio5) + 0.5f);
                            iE2 = e(i, 0);
                            if (i != iE2) {
                                iE = (int) ((iE2 * dimensionRatio5) + 0.5f);
                            }
                            this.e.resolve(iE2);
                            this.b.f.e.resolve(iE);
                        }
                    }
                } else {
                    int dimensionRatioSide2 = iu2Var2.getDimensionRatioSide();
                    if (dimensionRatioSide2 != -1) {
                        if (dimensionRatioSide2 == 0) {
                            iu2 iu2Var3 = this.b;
                            dimensionRatio2 = iu2Var3.f.e.g / iu2Var3.getDimensionRatio();
                            i2 = (int) (dimensionRatio2 + 0.5f);
                        } else if (dimensionRatioSide2 != 1) {
                            i2 = 0;
                        } else {
                            iu2 iu2Var4 = this.b;
                            f = iu2Var4.f.e.g;
                            dimensionRatio = iu2Var4.getDimensionRatio();
                        }
                        this.e.resolve(i2);
                    } else {
                        iu2 iu2Var5 = this.b;
                        f = iu2Var5.f.e.g;
                        dimensionRatio = iu2Var5.getDimensionRatio();
                    }
                    dimensionRatio2 = f * dimensionRatio;
                    i2 = (int) (dimensionRatio2 + 0.5f);
                    this.e.resolve(i2);
                }
            }
        }
        pz3 pz3Var7 = this.h;
        if (pz3Var7.c) {
            pz3 pz3Var8 = this.i;
            if (pz3Var8.c) {
                if (pz3Var7.j && pz3Var8.j && this.e.j) {
                    return;
                }
                if (!this.e.j && this.d == iu2.b.MATCH_CONSTRAINT) {
                    iu2 iu2Var6 = this.b;
                    if (iu2Var6.w == 0 && !iu2Var6.isInHorizontalChain()) {
                        pz3 pz3Var9 = this.h.l.get(0);
                        pz3 pz3Var10 = this.i.l.get(0);
                        int i13 = pz3Var9.g;
                        pz3 pz3Var11 = this.h;
                        int i14 = i13 + pz3Var11.f;
                        int i15 = pz3Var10.g + this.i.f;
                        pz3Var11.resolve(i14);
                        this.i.resolve(i15);
                        this.e.resolve(i15 - i14);
                        return;
                    }
                }
                if (!this.e.j && this.d == iu2.b.MATCH_CONSTRAINT && this.a == 1 && this.h.l.size() > 0 && this.i.l.size() > 0) {
                    int iMin = Math.min((this.i.l.get(0).g + this.i.f) - (this.h.l.get(0).g + this.h.f), this.e.m);
                    iu2 iu2Var7 = this.b;
                    int i16 = iu2Var7.A;
                    int iMax = Math.max(iu2Var7.z, iMin);
                    if (i16 > 0) {
                        iMax = Math.min(i16, iMax);
                    }
                    this.e.resolve(iMax);
                }
                if (this.e.j) {
                    pz3 pz3Var12 = this.h.l.get(0);
                    pz3 pz3Var13 = this.i.l.get(0);
                    int i17 = pz3Var12.g + this.h.f;
                    int i18 = pz3Var13.g + this.i.f;
                    float horizontalBiasPercent = this.b.getHorizontalBiasPercent();
                    if (pz3Var12 == pz3Var13) {
                        i17 = pz3Var12.g;
                        i18 = pz3Var13.g;
                        horizontalBiasPercent = 0.5f;
                    }
                    this.h.resolve((int) (i17 + 0.5f + (((i18 - i17) - this.e.g) * horizontalBiasPercent)));
                    this.i.resolve(this.h.g + this.e.g);
                }
            }
        }
    }
}
