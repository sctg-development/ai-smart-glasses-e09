package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class nrh implements jz3 {
    public int a;
    public iu2 b;
    public pud c;
    public iu2.b d;
    public c64 e = new c64(this);
    public int f = 0;
    public boolean g = false;
    public pz3 h = new pz3(this);
    public pz3 i = new pz3(this);
    public b j = b.NONE;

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
                a[cu2.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[cu2.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public nrh(iu2 iu2Var) {
        this.b = iu2Var;
    }

    private void resolveDimension(int i, int i2) {
        int i3 = this.a;
        if (i3 == 0) {
            this.e.resolve(e(i2, i));
            return;
        }
        if (i3 == 1) {
            this.e.resolve(Math.min(e(this.e.m, i), i2));
            return;
        }
        if (i3 == 2) {
            iu2 parent = this.b.getParent();
            if (parent != null) {
                c64 c64Var = (i == 0 ? parent.e : parent.f).e;
                if (c64Var.j) {
                    iu2 iu2Var = this.b;
                    this.e.resolve(e((int) ((c64Var.g * (i == 0 ? iu2Var.B : iu2Var.E)) + 0.5f), i));
                    return;
                }
                return;
            }
            return;
        }
        if (i3 != 3) {
            return;
        }
        iu2 iu2Var2 = this.b;
        nrh nrhVar = iu2Var2.e;
        iu2.b bVar = nrhVar.d;
        iu2.b bVar2 = iu2.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && nrhVar.a == 3) {
            mdh mdhVar = iu2Var2.f;
            if (mdhVar.d == bVar2 && mdhVar.a == 3) {
                return;
            }
        }
        if (i == 0) {
            nrhVar = iu2Var2.f;
        }
        if (nrhVar.e.j) {
            float dimensionRatio = iu2Var2.getDimensionRatio();
            this.e.resolve(i == 1 ? (int) ((nrhVar.e.g / dimensionRatio) + 0.5f) : (int) ((dimensionRatio * nrhVar.e.g) + 0.5f));
        }
    }

    public final void a(pz3 pz3Var, pz3 pz3Var2, int i) {
        pz3Var.l.add(pz3Var2);
        pz3Var.f = i;
        pz3Var2.k.add(pz3Var);
    }

    public abstract void applyToWidget();

    public final void b(pz3 pz3Var, pz3 pz3Var2, int i, c64 c64Var) {
        pz3Var.l.add(pz3Var2);
        pz3Var.l.add(this.e);
        pz3Var.h = i;
        pz3Var.i = c64Var;
        pz3Var2.k.add(pz3Var);
        c64Var.k.add(pz3Var);
    }

    public abstract void c();

    public abstract void d();

    public final int e(int i, int i2) {
        int iMax;
        if (i2 == 0) {
            iu2 iu2Var = this.b;
            int i3 = iu2Var.A;
            iMax = Math.max(iu2Var.z, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax == i) {
                return i;
            }
        } else {
            iu2 iu2Var2 = this.b;
            int i4 = iu2Var2.D;
            iMax = Math.max(iu2Var2.C, i);
            if (i4 > 0) {
                iMax = Math.min(i4, i);
            }
            if (iMax == i) {
                return i;
            }
        }
        return iMax;
    }

    public final pz3 f(cu2 cu2Var) {
        cu2 cu2Var2 = cu2Var.f;
        if (cu2Var2 == null) {
            return null;
        }
        iu2 iu2Var = cu2Var2.d;
        int i = a.a[cu2Var2.e.ordinal()];
        if (i == 1) {
            return iu2Var.e.h;
        }
        if (i == 2) {
            return iu2Var.e.i;
        }
        if (i == 3) {
            return iu2Var.f.h;
        }
        if (i == 4) {
            return iu2Var.f.k;
        }
        if (i != 5) {
            return null;
        }
        return iu2Var.f.i;
    }

    public final pz3 g(cu2 cu2Var, int i) {
        cu2 cu2Var2 = cu2Var.f;
        if (cu2Var2 == null) {
            return null;
        }
        iu2 iu2Var = cu2Var2.d;
        nrh nrhVar = i == 0 ? iu2Var.e : iu2Var.f;
        int i2 = a.a[cu2Var2.e.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        return null;
                    }
                }
            }
            return nrhVar.i;
        }
        return nrhVar.h;
    }

    public long getWrapDimension() {
        c64 c64Var = this.e;
        if (c64Var.j) {
            return c64Var.g;
        }
        return 0L;
    }

    public abstract void h();

    public abstract boolean i();

    public boolean isCenterConnection() {
        int size = this.h.l.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            if (this.h.l.get(i2).d != this) {
                i++;
            }
        }
        int size2 = this.i.l.size();
        for (int i3 = 0; i3 < size2; i3++) {
            if (this.i.l.get(i3).d != this) {
                i++;
            }
        }
        return i >= 2;
    }

    public boolean isDimensionResolved() {
        return this.e.j;
    }

    public boolean isResolved() {
        return this.g;
    }

    public void j(jz3 jz3Var, cu2 cu2Var, cu2 cu2Var2, int i) {
        pz3 pz3VarF = f(cu2Var);
        pz3 pz3VarF2 = f(cu2Var2);
        if (pz3VarF.j && pz3VarF2.j) {
            int margin = pz3VarF.g + cu2Var.getMargin();
            int margin2 = pz3VarF2.g - cu2Var2.getMargin();
            int i2 = margin2 - margin;
            if (!this.e.j && this.d == iu2.b.MATCH_CONSTRAINT) {
                resolveDimension(i, i2);
            }
            c64 c64Var = this.e;
            if (c64Var.j) {
                if (c64Var.g == i2) {
                    this.h.resolve(margin);
                    this.i.resolve(margin2);
                    return;
                }
                iu2 iu2Var = this.b;
                float horizontalBiasPercent = i == 0 ? iu2Var.getHorizontalBiasPercent() : iu2Var.getVerticalBiasPercent();
                if (pz3VarF == pz3VarF2) {
                    margin = pz3VarF.g;
                    margin2 = pz3VarF2.g;
                    horizontalBiasPercent = 0.5f;
                }
                this.h.resolve((int) (margin + 0.5f + (((margin2 - margin) - this.e.g) * horizontalBiasPercent)));
                this.i.resolve(this.h.g + this.e.g);
            }
        }
    }

    public void k(jz3 jz3Var) {
    }

    public void l(jz3 jz3Var) {
    }

    @Override // defpackage.jz3
    public void update(jz3 jz3Var) {
    }

    public long wrapSize(int i) {
        int i2;
        c64 c64Var = this.e;
        if (!c64Var.j) {
            return 0L;
        }
        long j = c64Var.g;
        if (isCenterConnection()) {
            i2 = this.h.f - this.i.f;
        } else {
            if (i != 0) {
                return j - ((long) this.i.f);
            }
            i2 = this.h.f;
        }
        return j + ((long) i2);
    }
}
