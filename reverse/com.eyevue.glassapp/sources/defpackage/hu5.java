package defpackage;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class hu5 extends hkh {
    public static final int o2 = 0;
    public static final int p2 = 1;
    public static final int q2 = 2;
    public static final int r2 = 0;
    public static final int s2 = 1;
    public static final int t2 = 2;
    public static final int u2 = 3;
    public static final int v2 = 0;
    public static final int w2 = 1;
    public static final int x2 = 2;
    public static final int y2 = 3;
    public iu2[] m2;
    public int P1 = -1;
    public int Q1 = -1;
    public int R1 = -1;
    public int S1 = -1;
    public int T1 = -1;
    public int U1 = -1;
    public float V1 = 0.5f;
    public float W1 = 0.5f;
    public float X1 = 0.5f;
    public float Y1 = 0.5f;
    public float Z1 = 0.5f;
    public float a2 = 0.5f;
    public int b2 = 0;
    public int c2 = 0;
    public int d2 = 2;
    public int e2 = 2;
    public int f2 = 0;
    public int g2 = -1;
    public int h2 = 0;
    public ArrayList<a> i2 = new ArrayList<>();
    public iu2[] j2 = null;
    public iu2[] k2 = null;
    public int[] l2 = null;
    public int n2 = 0;

    public class a {
        public int a;
        public cu2 d;
        public cu2 e;
        public cu2 f;
        public cu2 g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int q;
        public iu2 b = null;
        public int c = 0;
        public int l = 0;
        public int m = 0;
        public int n = 0;
        public int o = 0;
        public int p = 0;

        public a(int i, cu2 cu2Var, cu2 cu2Var2, cu2 cu2Var3, cu2 cu2Var4, int i2) {
            this.h = 0;
            this.i = 0;
            this.j = 0;
            this.k = 0;
            this.q = 0;
            this.a = i;
            this.d = cu2Var;
            this.e = cu2Var2;
            this.f = cu2Var3;
            this.g = cu2Var4;
            this.h = hu5.this.getPaddingLeft();
            this.i = hu5.this.getPaddingTop();
            this.j = hu5.this.getPaddingRight();
            this.k = hu5.this.getPaddingBottom();
            this.q = i2;
        }

        private void recomputeDimensions() {
            this.l = 0;
            this.m = 0;
            this.b = null;
            this.c = 0;
            int i = this.o;
            for (int i2 = 0; i2 < i && this.n + i2 < hu5.this.n2; i2++) {
                iu2 iu2Var = hu5.this.m2[this.n + i2];
                if (this.a == 0) {
                    int width = iu2Var.getWidth();
                    int i3 = hu5.this.b2;
                    if (iu2Var.getVisibility() == 8) {
                        i3 = 0;
                    }
                    this.l += width + i3;
                    int widgetHeight = hu5.this.getWidgetHeight(iu2Var, this.q);
                    if (this.b == null || this.c < widgetHeight) {
                        this.b = iu2Var;
                        this.c = widgetHeight;
                        this.m = widgetHeight;
                    }
                } else {
                    int widgetWidth = hu5.this.getWidgetWidth(iu2Var, this.q);
                    int widgetHeight2 = hu5.this.getWidgetHeight(iu2Var, this.q);
                    int i4 = hu5.this.c2;
                    if (iu2Var.getVisibility() == 8) {
                        i4 = 0;
                    }
                    this.m += widgetHeight2 + i4;
                    if (this.b == null || this.c < widgetWidth) {
                        this.b = iu2Var;
                        this.c = widgetWidth;
                        this.l = widgetWidth;
                    }
                }
            }
        }

        public void add(iu2 iu2Var) {
            if (this.a == 0) {
                int widgetWidth = hu5.this.getWidgetWidth(iu2Var, this.q);
                if (iu2Var.getHorizontalDimensionBehaviour() == iu2.b.MATCH_CONSTRAINT) {
                    this.p++;
                    widgetWidth = 0;
                }
                this.l += widgetWidth + (iu2Var.getVisibility() != 8 ? hu5.this.b2 : 0);
                int widgetHeight = hu5.this.getWidgetHeight(iu2Var, this.q);
                if (this.b == null || this.c < widgetHeight) {
                    this.b = iu2Var;
                    this.c = widgetHeight;
                    this.m = widgetHeight;
                }
            } else {
                int widgetWidth2 = hu5.this.getWidgetWidth(iu2Var, this.q);
                int widgetHeight2 = hu5.this.getWidgetHeight(iu2Var, this.q);
                if (iu2Var.getVerticalDimensionBehaviour() == iu2.b.MATCH_CONSTRAINT) {
                    this.p++;
                    widgetHeight2 = 0;
                }
                this.m += widgetHeight2 + (iu2Var.getVisibility() != 8 ? hu5.this.c2 : 0);
                if (this.b == null || this.c < widgetWidth2) {
                    this.b = iu2Var;
                    this.c = widgetWidth2;
                    this.l = widgetWidth2;
                }
            }
            this.o++;
        }

        public void clear() {
            this.c = 0;
            this.b = null;
            this.l = 0;
            this.m = 0;
            this.n = 0;
            this.o = 0;
            this.p = 0;
        }

        public void createConstraints(boolean z, int i, boolean z2) {
            iu2 iu2Var;
            char c;
            float f;
            float f2;
            int i2 = this.o;
            for (int i3 = 0; i3 < i2 && this.n + i3 < hu5.this.n2; i3++) {
                iu2 iu2Var2 = hu5.this.m2[this.n + i3];
                if (iu2Var2 != null) {
                    iu2Var2.resetAnchors();
                }
            }
            if (i2 == 0 || this.b == null) {
                return;
            }
            boolean z3 = z2 && i == 0;
            int i4 = -1;
            int i5 = -1;
            for (int i6 = 0; i6 < i2; i6++) {
                int i7 = z ? (i2 - 1) - i6 : i6;
                if (this.n + i7 >= hu5.this.n2) {
                    break;
                }
                iu2 iu2Var3 = hu5.this.m2[this.n + i7];
                if (iu2Var3 != null && iu2Var3.getVisibility() == 0) {
                    if (i4 == -1) {
                        i4 = i6;
                    }
                    i5 = i6;
                }
            }
            iu2 iu2Var4 = null;
            if (this.a != 0) {
                iu2 iu2Var5 = this.b;
                iu2Var5.setHorizontalChainStyle(hu5.this.P1);
                int i8 = this.h;
                if (i > 0) {
                    i8 += hu5.this.b2;
                }
                if (z) {
                    iu2Var5.S.connect(this.f, i8);
                    if (z2) {
                        iu2Var5.Q.connect(this.d, this.j);
                    }
                    if (i > 0) {
                        this.f.d.Q.connect(iu2Var5.S, 0);
                    }
                } else {
                    iu2Var5.Q.connect(this.d, i8);
                    if (z2) {
                        iu2Var5.S.connect(this.f, this.j);
                    }
                    if (i > 0) {
                        this.d.d.S.connect(iu2Var5.Q, 0);
                    }
                }
                for (int i9 = 0; i9 < i2 && this.n + i9 < hu5.this.n2; i9++) {
                    iu2 iu2Var6 = hu5.this.m2[this.n + i9];
                    if (iu2Var6 != null) {
                        if (i9 == 0) {
                            iu2Var6.connect(iu2Var6.R, this.e, this.i);
                            int i10 = hu5.this.Q1;
                            float f3 = hu5.this.W1;
                            if (this.n == 0 && hu5.this.S1 != -1) {
                                i10 = hu5.this.S1;
                                f3 = hu5.this.Y1;
                            } else if (z2 && hu5.this.U1 != -1) {
                                i10 = hu5.this.U1;
                                f3 = hu5.this.a2;
                            }
                            iu2Var6.setVerticalChainStyle(i10);
                            iu2Var6.setVerticalBiasPercent(f3);
                        }
                        if (i9 == i2 - 1) {
                            iu2Var6.connect(iu2Var6.T, this.g, this.k);
                        }
                        if (iu2Var4 != null) {
                            iu2Var6.R.connect(iu2Var4.T, hu5.this.c2);
                            if (i9 == i4) {
                                iu2Var6.R.setGoneMargin(this.i);
                            }
                            iu2Var4.T.connect(iu2Var6.R, 0);
                            if (i9 == i5 + 1) {
                                iu2Var4.T.setGoneMargin(this.k);
                            }
                        }
                        if (iu2Var6 != iu2Var5) {
                            if (z) {
                                int i11 = hu5.this.d2;
                                if (i11 == 0) {
                                    iu2Var6.S.connect(iu2Var5.S, 0);
                                } else if (i11 == 1) {
                                    iu2Var6.Q.connect(iu2Var5.Q, 0);
                                } else if (i11 == 2) {
                                    iu2Var6.Q.connect(iu2Var5.Q, 0);
                                    iu2Var6.S.connect(iu2Var5.S, 0);
                                }
                            } else {
                                int i12 = hu5.this.d2;
                                if (i12 == 0) {
                                    iu2Var6.Q.connect(iu2Var5.Q, 0);
                                } else if (i12 == 1) {
                                    iu2Var6.S.connect(iu2Var5.S, 0);
                                } else if (i12 == 2) {
                                    if (z3) {
                                        iu2Var6.Q.connect(this.d, this.h);
                                        iu2Var6.S.connect(this.f, this.j);
                                    } else {
                                        iu2Var6.Q.connect(iu2Var5.Q, 0);
                                        iu2Var6.S.connect(iu2Var5.S, 0);
                                    }
                                }
                            }
                        }
                        iu2Var4 = iu2Var6;
                    }
                }
                return;
            }
            iu2 iu2Var7 = this.b;
            iu2Var7.setVerticalChainStyle(hu5.this.Q1);
            int i13 = this.i;
            if (i > 0) {
                i13 += hu5.this.c2;
            }
            iu2Var7.R.connect(this.e, i13);
            if (z2) {
                iu2Var7.T.connect(this.g, this.k);
            }
            if (i > 0) {
                this.e.d.T.connect(iu2Var7.R, 0);
            }
            char c2 = 3;
            if (hu5.this.e2 != 3 || iu2Var7.hasBaseline()) {
                iu2Var = iu2Var7;
                break;
            }
            int i14 = 0;
            while (true) {
                if (i14 < i2) {
                    int i15 = z ? (i2 - 1) - i14 : i14;
                    if (this.n + i15 < hu5.this.n2) {
                        iu2Var = hu5.this.m2[this.n + i15];
                        if (iu2Var.hasBaseline()) {
                            break;
                        } else {
                            i14++;
                        }
                    }
                }
                iu2Var = iu2Var7;
                break;
            }
            int i16 = 0;
            while (i16 < i2) {
                int i17 = z ? (i2 - 1) - i16 : i16;
                if (this.n + i17 >= hu5.this.n2) {
                    return;
                }
                iu2 iu2Var8 = hu5.this.m2[this.n + i17];
                if (iu2Var8 == null) {
                    iu2Var8 = iu2Var4;
                    c = c2;
                } else {
                    if (i16 == 0) {
                        iu2Var8.connect(iu2Var8.Q, this.d, this.h);
                    }
                    if (i17 == 0) {
                        int i18 = hu5.this.P1;
                        float f4 = hu5.this.V1;
                        if (z) {
                            f4 = 1.0f - f4;
                        }
                        if (this.n == 0 && hu5.this.R1 != -1) {
                            i18 = hu5.this.R1;
                            if (z) {
                                f2 = hu5.this.X1;
                                f = 1.0f - f2;
                            } else {
                                f = hu5.this.X1;
                            }
                            f4 = f;
                        } else if (z2 && hu5.this.T1 != -1) {
                            i18 = hu5.this.T1;
                            if (z) {
                                f2 = hu5.this.Z1;
                                f = 1.0f - f2;
                            } else {
                                f = hu5.this.Z1;
                            }
                            f4 = f;
                        }
                        iu2Var8.setHorizontalChainStyle(i18);
                        iu2Var8.setHorizontalBiasPercent(f4);
                    }
                    if (i16 == i2 - 1) {
                        iu2Var8.connect(iu2Var8.S, this.f, this.j);
                    }
                    if (iu2Var4 != null) {
                        iu2Var8.Q.connect(iu2Var4.S, hu5.this.b2);
                        if (i16 == i4) {
                            iu2Var8.Q.setGoneMargin(this.h);
                        }
                        iu2Var4.S.connect(iu2Var8.Q, 0);
                        if (i16 == i5 + 1) {
                            iu2Var4.S.setGoneMargin(this.j);
                        }
                    }
                    if (iu2Var8 != iu2Var7) {
                        c = 3;
                        if (hu5.this.e2 == 3 && iu2Var.hasBaseline() && iu2Var8 != iu2Var && iu2Var8.hasBaseline()) {
                            iu2Var8.U.connect(iu2Var.U, 0);
                        } else {
                            int i19 = hu5.this.e2;
                            if (i19 == 0) {
                                iu2Var8.R.connect(iu2Var7.R, 0);
                            } else if (i19 == 1) {
                                iu2Var8.T.connect(iu2Var7.T, 0);
                            } else if (z3) {
                                iu2Var8.R.connect(this.e, this.i);
                                iu2Var8.T.connect(this.g, this.k);
                            } else {
                                iu2Var8.R.connect(iu2Var7.R, 0);
                                iu2Var8.T.connect(iu2Var7.T, 0);
                            }
                        }
                    } else {
                        c = 3;
                    }
                }
                i16++;
                c2 = c;
                iu2Var4 = iu2Var8;
            }
        }

        public int getHeight() {
            return this.a == 1 ? this.m - hu5.this.c2 : this.m;
        }

        public int getWidth() {
            return this.a == 0 ? this.l - hu5.this.b2 : this.l;
        }

        public void measureMatchConstraints(int i) {
            int i2 = this.p;
            if (i2 == 0) {
                return;
            }
            int i3 = this.o;
            int i4 = i / i2;
            for (int i5 = 0; i5 < i3 && this.n + i5 < hu5.this.n2; i5++) {
                iu2 iu2Var = hu5.this.m2[this.n + i5];
                if (this.a == 0) {
                    if (iu2Var != null && iu2Var.getHorizontalDimensionBehaviour() == iu2.b.MATCH_CONSTRAINT && iu2Var.w == 0) {
                        hu5.this.g(iu2Var, iu2.b.FIXED, i4, iu2Var.getVerticalDimensionBehaviour(), iu2Var.getHeight());
                    }
                } else if (iu2Var != null && iu2Var.getVerticalDimensionBehaviour() == iu2.b.MATCH_CONSTRAINT && iu2Var.x == 0) {
                    hu5.this.g(iu2Var, iu2Var.getHorizontalDimensionBehaviour(), iu2Var.getWidth(), iu2.b.FIXED, i4);
                }
            }
            recomputeDimensions();
        }

        public void setStartIndex(int i) {
            this.n = i;
        }

        public void setup(int i, cu2 cu2Var, cu2 cu2Var2, cu2 cu2Var3, cu2 cu2Var4, int i2, int i3, int i4, int i5, int i6) {
            this.a = i;
            this.d = cu2Var;
            this.e = cu2Var2;
            this.f = cu2Var3;
            this.g = cu2Var4;
            this.h = i2;
            this.i = i3;
            this.j = i4;
            this.k = i5;
            this.q = i6;
        }
    }

    private void createAlignedConstraints(boolean z) {
        iu2 iu2Var;
        float f;
        int i;
        if (this.l2 == null || this.k2 == null || this.j2 == null) {
            return;
        }
        for (int i2 = 0; i2 < this.n2; i2++) {
            this.m2[i2].resetAnchors();
        }
        int[] iArr = this.l2;
        int i3 = iArr[0];
        int i4 = iArr[1];
        float f2 = this.V1;
        iu2 iu2Var2 = null;
        int i5 = 0;
        while (i5 < i3) {
            if (z) {
                i = (i3 - i5) - 1;
                f = 1.0f - this.V1;
            } else {
                f = f2;
                i = i5;
            }
            iu2 iu2Var3 = this.k2[i];
            if (iu2Var3 != null && iu2Var3.getVisibility() != 8) {
                if (i5 == 0) {
                    iu2Var3.connect(iu2Var3.Q, this.Q, getPaddingLeft());
                    iu2Var3.setHorizontalChainStyle(this.P1);
                    iu2Var3.setHorizontalBiasPercent(f);
                }
                if (i5 == i3 - 1) {
                    iu2Var3.connect(iu2Var3.S, this.S, getPaddingRight());
                }
                if (i5 > 0 && iu2Var2 != null) {
                    iu2Var3.connect(iu2Var3.Q, iu2Var2.S, this.b2);
                    iu2Var2.connect(iu2Var2.S, iu2Var3.Q, 0);
                }
                iu2Var2 = iu2Var3;
            }
            i5++;
            f2 = f;
        }
        for (int i6 = 0; i6 < i4; i6++) {
            iu2 iu2Var4 = this.j2[i6];
            if (iu2Var4 != null && iu2Var4.getVisibility() != 8) {
                if (i6 == 0) {
                    iu2Var4.connect(iu2Var4.R, this.R, getPaddingTop());
                    iu2Var4.setVerticalChainStyle(this.Q1);
                    iu2Var4.setVerticalBiasPercent(this.W1);
                }
                if (i6 == i4 - 1) {
                    iu2Var4.connect(iu2Var4.T, this.T, getPaddingBottom());
                }
                if (i6 > 0 && iu2Var2 != null) {
                    iu2Var4.connect(iu2Var4.R, iu2Var2.T, this.c2);
                    iu2Var2.connect(iu2Var2.T, iu2Var4.R, 0);
                }
                iu2Var2 = iu2Var4;
            }
        }
        for (int i7 = 0; i7 < i3; i7++) {
            for (int i8 = 0; i8 < i4; i8++) {
                int i9 = (i8 * i3) + i7;
                if (this.h2 == 1) {
                    i9 = (i7 * i4) + i8;
                }
                iu2[] iu2VarArr = this.m2;
                if (i9 < iu2VarArr.length && (iu2Var = iu2VarArr[i9]) != null && iu2Var.getVisibility() != 8) {
                    iu2 iu2Var5 = this.k2[i7];
                    iu2 iu2Var6 = this.j2[i8];
                    if (iu2Var != iu2Var5) {
                        iu2Var.connect(iu2Var.Q, iu2Var5.Q, 0);
                        iu2Var.connect(iu2Var.S, iu2Var5.S, 0);
                    }
                    if (iu2Var != iu2Var6) {
                        iu2Var.connect(iu2Var.R, iu2Var6.R, 0);
                        iu2Var.connect(iu2Var.T, iu2Var6.T, 0);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getWidgetHeight(iu2 iu2Var, int i) {
        if (iu2Var == null) {
            return 0;
        }
        if (iu2Var.getVerticalDimensionBehaviour() == iu2.b.MATCH_CONSTRAINT) {
            int i2 = iu2Var.x;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (iu2Var.E * i);
                if (i3 != iu2Var.getHeight()) {
                    iu2Var.setMeasureRequested(true);
                    g(iu2Var, iu2Var.getHorizontalDimensionBehaviour(), iu2Var.getWidth(), iu2.b.FIXED, i3);
                }
                return i3;
            }
            if (i2 == 1) {
                return iu2Var.getHeight();
            }
            if (i2 == 3) {
                return (int) ((iu2Var.getWidth() * iu2Var.f0) + 0.5f);
            }
        }
        return iu2Var.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getWidgetWidth(iu2 iu2Var, int i) {
        if (iu2Var == null) {
            return 0;
        }
        if (iu2Var.getHorizontalDimensionBehaviour() == iu2.b.MATCH_CONSTRAINT) {
            int i2 = iu2Var.w;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (iu2Var.B * i);
                if (i3 != iu2Var.getWidth()) {
                    iu2Var.setMeasureRequested(true);
                    g(iu2Var, iu2.b.FIXED, i3, iu2Var.getVerticalDimensionBehaviour(), iu2Var.getHeight());
                }
                return i3;
            }
            if (i2 == 1) {
                return iu2Var.getWidth();
            }
            if (i2 == 3) {
                return (int) ((iu2Var.getHeight() * iu2Var.f0) + 0.5f);
            }
        }
        return iu2Var.getWidth();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:106:0x010f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:119:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:122:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x00d3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0060  */
    /* JADX WARN: Code duplicated, block: B:47:0x006a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0078  */
    /* JADX WARN: Code duplicated, block: B:54:0x0080  */
    /* JADX WARN: Code duplicated, block: B:57:0x0088  */
    /* JADX WARN: Code duplicated, block: B:61:0x0090  */
    /* JADX WARN: Code duplicated, block: B:64:0x0097  */
    /* JADX WARN: Code duplicated, block: B:66:0x009a  */
    /* JADX WARN: Code duplicated, block: B:68:0x009f  */
    /* JADX WARN: Code duplicated, block: B:72:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:82:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:89:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:97:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:99:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x010d -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x010f -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0115 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0117 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:45:0x005e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private void measureAligned(defpackage.iu2[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hu5.measureAligned(iu2[], int, int, int, int[]):void");
    }

    private void measureChainWrap(iu2[] iu2VarArr, int i, int i2, int i3, int[] iArr) {
        int i4;
        int i5;
        int i6;
        cu2 cu2Var;
        int paddingRight;
        cu2 cu2Var2;
        int paddingBottom;
        int i7;
        if (i == 0) {
            return;
        }
        this.i2.clear();
        a aVar = new a(i2, this.Q, this.R, this.S, this.T, i3);
        this.i2.add(aVar);
        if (i2 == 0) {
            i4 = 0;
            int i8 = 0;
            int i9 = 0;
            while (i9 < i) {
                iu2 iu2Var = iu2VarArr[i9];
                int widgetWidth = getWidgetWidth(iu2Var, i3);
                if (iu2Var.getHorizontalDimensionBehaviour() == iu2.b.MATCH_CONSTRAINT) {
                    i4++;
                }
                int i10 = i4;
                boolean z = (i8 == i3 || (this.b2 + i8) + widgetWidth > i3) && aVar.b != null;
                if (!z && i9 > 0 && (i7 = this.g2) > 0 && i9 % i7 == 0) {
                    z = true;
                }
                if (z) {
                    aVar = new a(i2, this.Q, this.R, this.S, this.T, i3);
                    aVar.setStartIndex(i9);
                    this.i2.add(aVar);
                } else {
                    if (i9 > 0) {
                        i8 += this.b2 + widgetWidth;
                    }
                    aVar.add(iu2Var);
                    i9++;
                    i4 = i10;
                }
                i8 = widgetWidth;
                aVar.add(iu2Var);
                i9++;
                i4 = i10;
            }
        } else {
            i4 = 0;
            int i11 = 0;
            int i12 = 0;
            while (i12 < i) {
                iu2 iu2Var2 = iu2VarArr[i12];
                int widgetHeight = getWidgetHeight(iu2Var2, i3);
                if (iu2Var2.getVerticalDimensionBehaviour() == iu2.b.MATCH_CONSTRAINT) {
                    i4++;
                }
                int i13 = i4;
                boolean z2 = (i11 == i3 || (this.c2 + i11) + widgetHeight > i3) && aVar.b != null;
                if (!z2 && i12 > 0 && (i5 = this.g2) > 0 && i12 % i5 == 0) {
                    z2 = true;
                }
                if (z2) {
                    aVar = new a(i2, this.Q, this.R, this.S, this.T, i3);
                    aVar.setStartIndex(i12);
                    this.i2.add(aVar);
                } else {
                    if (i12 > 0) {
                        i11 += this.c2 + widgetHeight;
                    }
                    aVar.add(iu2Var2);
                    i12++;
                    i4 = i13;
                }
                i11 = widgetHeight;
                aVar.add(iu2Var2);
                i12++;
                i4 = i13;
            }
        }
        int size = this.i2.size();
        cu2 cu2Var3 = this.Q;
        cu2 cu2Var4 = this.R;
        cu2 cu2Var5 = this.S;
        cu2 cu2Var6 = this.T;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight2 = getPaddingRight();
        int paddingBottom2 = getPaddingBottom();
        iu2.b horizontalDimensionBehaviour = getHorizontalDimensionBehaviour();
        iu2.b bVar = iu2.b.WRAP_CONTENT;
        boolean z3 = horizontalDimensionBehaviour == bVar || getVerticalDimensionBehaviour() == bVar;
        if (i4 > 0 && z3) {
            for (int i14 = 0; i14 < size; i14++) {
                a aVar2 = this.i2.get(i14);
                if (i2 == 0) {
                    aVar2.measureMatchConstraints(i3 - aVar2.getWidth());
                } else {
                    aVar2.measureMatchConstraints(i3 - aVar2.getHeight());
                }
            }
        }
        int i15 = paddingTop;
        int i16 = paddingRight2;
        int height = 0;
        int width = 0;
        int i17 = 0;
        int i18 = paddingLeft;
        cu2 cu2Var7 = cu2Var4;
        cu2 cu2Var8 = cu2Var3;
        int i19 = paddingBottom2;
        while (i17 < size) {
            a aVar3 = this.i2.get(i17);
            if (i2 == 0) {
                if (i17 < size - 1) {
                    cu2Var2 = this.i2.get(i17 + 1).b.R;
                    paddingBottom = 0;
                } else {
                    cu2Var2 = this.T;
                    paddingBottom = getPaddingBottom();
                }
                cu2 cu2Var9 = aVar3.b.T;
                cu2 cu2Var10 = cu2Var8;
                cu2 cu2Var11 = cu2Var8;
                int i20 = height;
                cu2 cu2Var12 = cu2Var7;
                int i21 = width;
                cu2 cu2Var13 = cu2Var5;
                cu2 cu2Var14 = cu2Var5;
                i6 = i17;
                aVar3.setup(i2, cu2Var10, cu2Var12, cu2Var13, cu2Var2, i18, i15, i16, paddingBottom, i3);
                int iMax = Math.max(i21, aVar3.getWidth());
                height = i20 + aVar3.getHeight();
                if (i6 > 0) {
                    height += this.c2;
                }
                cu2Var8 = cu2Var11;
                width = iMax;
                i15 = 0;
                cu2Var7 = cu2Var9;
                cu2Var = cu2Var14;
                int i22 = paddingBottom;
                cu2Var6 = cu2Var2;
                i19 = i22;
            } else {
                cu2 cu2Var15 = cu2Var8;
                int i23 = height;
                int i24 = width;
                i6 = i17;
                if (i6 < size - 1) {
                    cu2Var = this.i2.get(i6 + 1).b.Q;
                    paddingRight = 0;
                } else {
                    cu2Var = this.S;
                    paddingRight = getPaddingRight();
                }
                cu2 cu2Var16 = aVar3.b.S;
                aVar3.setup(i2, cu2Var15, cu2Var7, cu2Var, cu2Var6, i18, i15, paddingRight, i19, i3);
                width = i24 + aVar3.getWidth();
                int iMax2 = Math.max(i23, aVar3.getHeight());
                if (i6 > 0) {
                    width += this.b2;
                }
                height = iMax2;
                i18 = 0;
                i16 = paddingRight;
                cu2Var8 = cu2Var16;
            }
            i17 = i6 + 1;
            cu2Var5 = cu2Var;
        }
        iArr[0] = width;
        iArr[1] = height;
    }

    private void measureChainWrap_new(iu2[] iu2VarArr, int i, int i2, int i3, int[] iArr) {
        int i4;
        int i5;
        int i6;
        cu2 cu2Var;
        int paddingRight;
        cu2 cu2Var2;
        int paddingBottom;
        int i7;
        if (i == 0) {
            return;
        }
        this.i2.clear();
        a aVar = new a(i2, this.Q, this.R, this.S, this.T, i3);
        this.i2.add(aVar);
        if (i2 == 0) {
            int i8 = 0;
            i4 = 0;
            int i9 = 0;
            int i10 = 0;
            while (i10 < i) {
                int i11 = i8 + 1;
                iu2 iu2Var = iu2VarArr[i10];
                int widgetWidth = getWidgetWidth(iu2Var, i3);
                if (iu2Var.getHorizontalDimensionBehaviour() == iu2.b.MATCH_CONSTRAINT) {
                    i4++;
                }
                int i12 = i4;
                boolean z = (i9 == i3 || (this.b2 + i9) + widgetWidth > i3) && aVar.b != null;
                if (!z && i10 > 0 && (i7 = this.g2) > 0 && i11 > i7) {
                    z = true;
                }
                if (z) {
                    aVar = new a(i2, this.Q, this.R, this.S, this.T, i3);
                    aVar.setStartIndex(i10);
                    this.i2.add(aVar);
                    i8 = i11;
                    i9 = widgetWidth;
                } else {
                    i9 = i10 > 0 ? i9 + this.b2 + widgetWidth : widgetWidth;
                    i8 = 0;
                }
                aVar.add(iu2Var);
                i10++;
                i4 = i12;
            }
        } else {
            int i13 = 0;
            i4 = 0;
            int i14 = 0;
            while (i14 < i) {
                iu2 iu2Var2 = iu2VarArr[i14];
                int widgetHeight = getWidgetHeight(iu2Var2, i3);
                if (iu2Var2.getVerticalDimensionBehaviour() == iu2.b.MATCH_CONSTRAINT) {
                    i4++;
                }
                int i15 = i4;
                boolean z2 = (i13 == i3 || (this.c2 + i13) + widgetHeight > i3) && aVar.b != null;
                if (!z2 && i14 > 0 && (i5 = this.g2) > 0 && i5 < 0) {
                    z2 = true;
                }
                if (z2) {
                    aVar = new a(i2, this.Q, this.R, this.S, this.T, i3);
                    aVar.setStartIndex(i14);
                    this.i2.add(aVar);
                } else {
                    if (i14 > 0) {
                        i13 += this.c2 + widgetHeight;
                    }
                    aVar.add(iu2Var2);
                    i14++;
                    i4 = i15;
                }
                i13 = widgetHeight;
                aVar.add(iu2Var2);
                i14++;
                i4 = i15;
            }
        }
        int size = this.i2.size();
        cu2 cu2Var3 = this.Q;
        cu2 cu2Var4 = this.R;
        cu2 cu2Var5 = this.S;
        cu2 cu2Var6 = this.T;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight2 = getPaddingRight();
        int paddingBottom2 = getPaddingBottom();
        iu2.b horizontalDimensionBehaviour = getHorizontalDimensionBehaviour();
        iu2.b bVar = iu2.b.WRAP_CONTENT;
        boolean z3 = horizontalDimensionBehaviour == bVar || getVerticalDimensionBehaviour() == bVar;
        if (i4 > 0 && z3) {
            for (int i16 = 0; i16 < size; i16++) {
                a aVar2 = this.i2.get(i16);
                if (i2 == 0) {
                    aVar2.measureMatchConstraints(i3 - aVar2.getWidth());
                } else {
                    aVar2.measureMatchConstraints(i3 - aVar2.getHeight());
                }
            }
        }
        int i17 = paddingTop;
        int i18 = paddingRight2;
        int height = 0;
        int width = 0;
        int i19 = 0;
        int i20 = paddingLeft;
        cu2 cu2Var7 = cu2Var4;
        cu2 cu2Var8 = cu2Var3;
        int i21 = paddingBottom2;
        while (i19 < size) {
            a aVar3 = this.i2.get(i19);
            if (i2 == 0) {
                if (i19 < size - 1) {
                    cu2Var2 = this.i2.get(i19 + 1).b.R;
                    paddingBottom = 0;
                } else {
                    cu2Var2 = this.T;
                    paddingBottom = getPaddingBottom();
                }
                cu2 cu2Var9 = aVar3.b.T;
                cu2 cu2Var10 = cu2Var8;
                cu2 cu2Var11 = cu2Var8;
                int i22 = height;
                cu2 cu2Var12 = cu2Var7;
                int i23 = width;
                cu2 cu2Var13 = cu2Var5;
                cu2 cu2Var14 = cu2Var5;
                i6 = i19;
                aVar3.setup(i2, cu2Var10, cu2Var12, cu2Var13, cu2Var2, i20, i17, i18, paddingBottom, i3);
                int iMax = Math.max(i23, aVar3.getWidth());
                height = i22 + aVar3.getHeight();
                if (i6 > 0) {
                    height += this.c2;
                }
                cu2Var8 = cu2Var11;
                width = iMax;
                i17 = 0;
                cu2Var7 = cu2Var9;
                cu2Var = cu2Var14;
                int i24 = paddingBottom;
                cu2Var6 = cu2Var2;
                i21 = i24;
            } else {
                cu2 cu2Var15 = cu2Var8;
                int i25 = height;
                int i26 = width;
                i6 = i19;
                if (i6 < size - 1) {
                    cu2Var = this.i2.get(i6 + 1).b.Q;
                    paddingRight = 0;
                } else {
                    cu2Var = this.S;
                    paddingRight = getPaddingRight();
                }
                cu2 cu2Var16 = aVar3.b.S;
                aVar3.setup(i2, cu2Var15, cu2Var7, cu2Var, cu2Var6, i20, i17, paddingRight, i21, i3);
                width = i26 + aVar3.getWidth();
                int iMax2 = Math.max(i25, aVar3.getHeight());
                if (i6 > 0) {
                    width += this.b2;
                }
                height = iMax2;
                i20 = 0;
                i18 = paddingRight;
                cu2Var8 = cu2Var16;
            }
            i19 = i6 + 1;
            cu2Var5 = cu2Var;
        }
        iArr[0] = width;
        iArr[1] = height;
    }

    private void measureNoWrap(iu2[] iu2VarArr, int i, int i2, int i3, int[] iArr) {
        a aVar;
        if (i == 0) {
            return;
        }
        if (this.i2.size() == 0) {
            aVar = new a(i2, this.Q, this.R, this.S, this.T, i3);
            this.i2.add(aVar);
        } else {
            a aVar2 = this.i2.get(0);
            aVar2.clear();
            aVar = aVar2;
            aVar.setup(i2, this.Q, this.R, this.S, this.T, getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom(), i3);
        }
        for (int i4 = 0; i4 < i; i4++) {
            aVar.add(iu2VarArr[i4]);
        }
        iArr[0] = aVar.getWidth();
        iArr[1] = aVar.getHeight();
    }

    @Override // defpackage.iu2
    public void addToSolver(yt8 yt8Var, boolean z) {
        super.addToSolver(yt8Var, z);
        boolean z2 = getParent() != null && ((ju2) getParent()).isRtl();
        int i = this.f2;
        if (i != 0) {
            if (i == 1) {
                int size = this.i2.size();
                int i2 = 0;
                while (i2 < size) {
                    this.i2.get(i2).createConstraints(z2, i2, i2 == size + (-1));
                    i2++;
                }
            } else if (i == 2) {
                createAlignedConstraints(z2);
            } else if (i == 3) {
                int size2 = this.i2.size();
                int i3 = 0;
                while (i3 < size2) {
                    this.i2.get(i3).createConstraints(z2, i3, i3 == size2 + (-1));
                    i3++;
                }
            }
        } else if (this.i2.size() > 0) {
            this.i2.get(0).createConstraints(z2, 0, true);
        }
        i(false);
    }

    @Override // defpackage.g77, defpackage.iu2
    public void copy(iu2 iu2Var, HashMap<iu2, iu2> map) {
        super.copy(iu2Var, map);
        hu5 hu5Var = (hu5) iu2Var;
        this.P1 = hu5Var.P1;
        this.Q1 = hu5Var.Q1;
        this.R1 = hu5Var.R1;
        this.S1 = hu5Var.S1;
        this.T1 = hu5Var.T1;
        this.U1 = hu5Var.U1;
        this.V1 = hu5Var.V1;
        this.W1 = hu5Var.W1;
        this.X1 = hu5Var.X1;
        this.Y1 = hu5Var.Y1;
        this.Z1 = hu5Var.Z1;
        this.a2 = hu5Var.a2;
        this.b2 = hu5Var.b2;
        this.c2 = hu5Var.c2;
        this.d2 = hu5Var.d2;
        this.e2 = hu5Var.e2;
        this.f2 = hu5Var.f2;
        this.g2 = hu5Var.g2;
        this.h2 = hu5Var.h2;
    }

    public float getMaxElementsWrap() {
        return this.g2;
    }

    @Override // defpackage.hkh
    public void measure(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        boolean z;
        if (this.B1 > 0 && !h()) {
            setMeasure(0, 0);
            i(false);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int[] iArr = new int[2];
        int i7 = (i2 - paddingLeft) - paddingRight;
        int i8 = this.h2;
        if (i8 == 1) {
            i7 = (i4 - paddingTop) - paddingBottom;
        }
        int i9 = i7;
        if (i8 == 0) {
            if (this.P1 == -1) {
                this.P1 = 0;
            }
            if (this.Q1 == -1) {
                this.Q1 = 0;
            }
        } else {
            if (this.P1 == -1) {
                this.P1 = 0;
            }
            if (this.Q1 == -1) {
                this.Q1 = 0;
            }
        }
        iu2[] iu2VarArr = this.A1;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i5 = this.B1;
            if (i10 >= i5) {
                break;
            }
            if (this.A1[i10].getVisibility() == 8) {
                i11++;
            }
            i10++;
        }
        if (i11 > 0) {
            iu2VarArr = new iu2[i5 - i11];
            int i12 = 0;
            for (int i13 = 0; i13 < this.B1; i13++) {
                iu2 iu2Var = this.A1[i13];
                if (iu2Var.getVisibility() != 8) {
                    iu2VarArr[i12] = iu2Var;
                    i12++;
                }
            }
            i6 = i12;
        } else {
            i6 = i5;
        }
        this.m2 = iu2VarArr;
        this.n2 = i6;
        int i14 = this.f2;
        if (i14 == 0) {
            z = true;
            measureNoWrap(iu2VarArr, i6, this.h2, i9, iArr);
        } else if (i14 == 1) {
            z = true;
            measureChainWrap(iu2VarArr, i6, this.h2, i9, iArr);
        } else if (i14 == 2) {
            z = true;
            measureAligned(iu2VarArr, i6, this.h2, i9, iArr);
        } else if (i14 != 3) {
            z = true;
        } else {
            z = true;
            measureChainWrap_new(iu2VarArr, i6, this.h2, i9, iArr);
        }
        int iMin = iArr[0] + paddingLeft + paddingRight;
        int iMin2 = iArr[z ? 1 : 0] + paddingTop + paddingBottom;
        if (i == 1073741824) {
            iMin = i2;
        } else if (i == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i2);
        } else if (i != 0) {
            iMin = 0;
        }
        if (i3 == 1073741824) {
            iMin2 = i4;
        } else if (i3 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i4);
        } else if (i3 != 0) {
            iMin2 = 0;
        }
        setMeasure(iMin, iMin2);
        setWidth(iMin);
        setHeight(iMin2);
        if (this.B1 <= 0) {
            z = false;
        }
        i(z);
    }

    public void setFirstHorizontalBias(float f) {
        this.X1 = f;
    }

    public void setFirstHorizontalStyle(int i) {
        this.R1 = i;
    }

    public void setFirstVerticalBias(float f) {
        this.Y1 = f;
    }

    public void setFirstVerticalStyle(int i) {
        this.S1 = i;
    }

    public void setHorizontalAlign(int i) {
        this.d2 = i;
    }

    public void setHorizontalBias(float f) {
        this.V1 = f;
    }

    public void setHorizontalGap(int i) {
        this.b2 = i;
    }

    public void setHorizontalStyle(int i) {
        this.P1 = i;
    }

    public void setLastHorizontalBias(float f) {
        this.Z1 = f;
    }

    public void setLastHorizontalStyle(int i) {
        this.T1 = i;
    }

    public void setLastVerticalBias(float f) {
        this.a2 = f;
    }

    public void setLastVerticalStyle(int i) {
        this.U1 = i;
    }

    public void setMaxElementsWrap(int i) {
        this.g2 = i;
    }

    public void setOrientation(int i) {
        this.h2 = i;
    }

    public void setVerticalAlign(int i) {
        this.e2 = i;
    }

    public void setVerticalBias(float f) {
        this.W1 = f;
    }

    public void setVerticalGap(int i) {
        this.c2 = i;
    }

    public void setVerticalStyle(int i) {
        this.Q1 = i;
    }

    public void setWrapMode(int i) {
        this.f2 = i;
    }
}
