package defpackage;

import com.arthenica.ffmpegkit.MediaInformation;
import com.arthenica.ffmpegkit.StreamInformation;
import com.blankj.utilcode.util.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class iu2 {
    public static final boolean U0 = false;
    public static final int V0 = 1;
    public static final int W0 = 2;
    public static final boolean X0 = false;
    public static final int Y0 = 0;
    public static final int Z0 = 1;
    public static final int a1 = 2;
    public static final int b1 = 3;
    public static final int c1 = 4;
    public static final int d1 = -1;
    public static final int e1 = 0;
    public static final int f1 = 1;
    public static final int g1 = 2;
    public static final int h1 = 0;
    public static final int i1 = 4;
    public static final int j1 = 8;
    public static final int k1 = 0;
    public static final int l1 = 1;
    public static final int m1 = 2;
    public static final int n1 = 0;
    public static final int o1 = 1;
    public static final int p1 = 2;
    public static final int q1 = 3;
    public static final int r1 = -2;
    public static final int s1 = 0;
    public static final int t1 = 1;
    public static final int u1 = 2;
    public static final int v1 = 3;
    public static final int w1 = 4;
    public static final int x1 = 0;
    public static final int y1 = 1;
    public static float z1 = 0.5f;
    public int A;
    public int A0;
    public float B;
    public int B0;
    public int C;
    public boolean C0;
    public int D;
    public boolean D0;
    public float E;
    public boolean E0;
    public boolean F;
    public boolean F0;
    public boolean G;
    public boolean G0;
    public int H;
    public boolean H0;
    public float I;
    public boolean I0;
    public int[] J;
    public int J0;
    public float K;
    public int K0;
    public boolean L;
    public boolean L0;
    public boolean M;
    public boolean M0;
    public boolean N;
    public float[] N0;
    public int O;
    public iu2[] O0;
    public int P;
    public iu2[] P0;
    public cu2 Q;
    public iu2 Q0;
    public cu2 R;
    public iu2 R0;
    public cu2 S;
    public int S0;
    public cu2 T;
    public int T0;
    public cu2 U;
    public cu2 V;
    public cu2 W;
    public cu2 X;
    public cu2[] Y;
    public ArrayList<cu2> Z;
    public boolean a;
    public boolean[] a0;
    public nrh[] b;
    public b[] b0;
    public sr1 c;
    public iu2 c0;
    public sr1 d;
    public int d0;
    public a97 e;
    public int e0;
    public mdh f;
    public float f0;
    public boolean[] g;
    public int g0;
    public boolean h;
    public int h0;
    public boolean i;
    public int i0;
    public boolean j;
    public int j0;
    public boolean k;
    public int k0;
    public int l;
    public int l0;
    public int m;
    public int m0;
    public lrh n;
    public int n0;
    public String o;
    public int o0;
    public boolean p;
    public int p0;
    public boolean q;
    public float q0;
    public boolean r;
    public float r0;
    public boolean s;
    public Object s0;
    public int t;
    public int t0;
    public int u;
    public int u0;
    public int v;
    public boolean v0;
    public int w;
    public String w0;
    public int x;
    public String x0;
    public int[] y;
    public int y0;
    public int z;
    public int z0;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[b.values().length];
            b = iArr;
            try {
                iArr[b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[cu2.b.values().length];
            a = iArr2;
            try {
                iArr2[cu2.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[cu2.b.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[cu2.b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[cu2.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[cu2.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[cu2.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[cu2.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[cu2.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[cu2.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public enum b {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public iu2() {
        this.a = false;
        this.b = new nrh[2];
        this.e = null;
        this.f = null;
        this.g = new boolean[]{true, true};
        this.h = false;
        this.i = true;
        this.j = false;
        this.k = true;
        this.l = -1;
        this.m = -1;
        this.n = new lrh(this);
        this.p = false;
        this.q = false;
        this.r = false;
        this.s = false;
        this.t = -1;
        this.u = -1;
        this.v = 0;
        this.w = 0;
        this.x = 0;
        this.y = new int[2];
        this.z = 0;
        this.A = 0;
        this.B = 1.0f;
        this.C = 0;
        this.D = 0;
        this.E = 1.0f;
        this.H = -1;
        this.I = 1.0f;
        this.J = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.K = 0.0f;
        this.L = false;
        this.N = false;
        this.O = 0;
        this.P = 0;
        this.Q = new cu2(this, cu2.b.LEFT);
        this.R = new cu2(this, cu2.b.TOP);
        this.S = new cu2(this, cu2.b.RIGHT);
        this.T = new cu2(this, cu2.b.BOTTOM);
        this.U = new cu2(this, cu2.b.BASELINE);
        this.V = new cu2(this, cu2.b.CENTER_X);
        this.W = new cu2(this, cu2.b.CENTER_Y);
        cu2 cu2Var = new cu2(this, cu2.b.CENTER);
        this.X = cu2Var;
        this.Y = new cu2[]{this.Q, this.S, this.R, this.T, this.U, cu2Var};
        this.Z = new ArrayList<>();
        this.a0 = new boolean[2];
        b bVar = b.FIXED;
        this.b0 = new b[]{bVar, bVar};
        this.c0 = null;
        this.d0 = 0;
        this.e0 = 0;
        this.f0 = 0.0f;
        this.g0 = -1;
        this.h0 = 0;
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = 0;
        this.l0 = 0;
        this.m0 = 0;
        this.n0 = 0;
        float f = z1;
        this.q0 = f;
        this.r0 = f;
        this.t0 = 0;
        this.u0 = 0;
        this.v0 = false;
        this.w0 = null;
        this.x0 = null;
        this.I0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.N0 = new float[]{-1.0f, -1.0f};
        this.O0 = new iu2[]{null, null};
        this.P0 = new iu2[]{null, null};
        this.Q0 = null;
        this.R0 = null;
        this.S0 = -1;
        this.T0 = -1;
        addAnchors();
    }

    private void addAnchors() {
        this.Z.add(this.Q);
        this.Z.add(this.R);
        this.Z.add(this.S);
        this.Z.add(this.T);
        this.Z.add(this.V);
        this.Z.add(this.W);
        this.Z.add(this.X);
        this.Z.add(this.U);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0197  */
    /* JADX WARN: Code duplicated, block: B:107:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:235:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:237:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:243:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:245:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:252:0x040d  */
    /* JADX WARN: Code duplicated, block: B:261:0x042f  */
    /* JADX WARN: Code duplicated, block: B:271:0x0447  */
    /* JADX WARN: Code duplicated, block: B:274:0x044d  */
    /* JADX WARN: Code duplicated, block: B:275:0x044f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:278:0x0455 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:281:0x045a  */
    /* JADX WARN: Code duplicated, block: B:284:0x0460  */
    /* JADX WARN: Code duplicated, block: B:286:0x0464  */
    /* JADX WARN: Code duplicated, block: B:289:0x0469  */
    /* JADX WARN: Code duplicated, block: B:291:0x046d  */
    /* JADX WARN: Code duplicated, block: B:293:0x0470  */
    /* JADX WARN: Code duplicated, block: B:296:0x0477  */
    /* JADX WARN: Code duplicated, block: B:298:0x047d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:302:0x0485  */
    /* JADX WARN: Code duplicated, block: B:305:0x0497  */
    /* JADX WARN: Code duplicated, block: B:307:0x049b  */
    /* JADX WARN: Code duplicated, block: B:308:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:310:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:312:0x04a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:320:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:364:0x053e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:67:0x0113  */
    /* JADX WARN: Code duplicated, block: B:69:0x0116  */
    /* JADX WARN: Code duplicated, block: B:70:0x0118  */
    /* JADX WARN: Code duplicated, block: B:72:0x011b  */
    /* JADX WARN: Code duplicated, block: B:73:0x011d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0120  */
    /* JADX WARN: Code duplicated, block: B:80:0x0128  */
    /* JADX WARN: Code duplicated, block: B:83:0x0132  */
    /* JADX WARN: Code duplicated, block: B:84:0x0134 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x0137  */
    /* JADX WARN: Code duplicated, block: B:89:0x0140 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0142  */
    /* JADX WARN: Code duplicated, block: B:91:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0149  */
    /* JADX WARN: Code duplicated, block: B:93:0x0151  */
    /* JADX WARN: Code duplicated, block: B:95:0x0166  */
    /* JADX WARN: Code duplicated, block: B:97:0x016a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0172  */
    private void applyConstraints(yt8 yt8Var, boolean z, boolean z2, boolean z3, boolean z4, r8f r8fVar, r8f r8fVar2, b bVar, boolean z5, cu2 cu2Var, cu2 cu2Var2, int i, int i2, int i3, int i4, float f, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i5, int i6, int i7, int i8, float f2, boolean z11) {
        int i9;
        boolean z12;
        int iMin;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z13;
        boolean z14;
        cu2.b type;
        cu2.b bVar2;
        r8f r8fVarCreateObjectVariable;
        r8f r8fVarCreateObjectVariable2;
        int i15;
        char c;
        int i16;
        cu2 cu2Var3;
        int i17;
        int i18;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        int i19;
        iu2 iu2Var;
        boolean z19;
        iu2 iu2Var2;
        int iMax;
        int i20;
        int i21;
        int margin;
        int iMin2;
        int i22;
        int i23;
        boolean z20;
        int i24;
        int i25;
        int i26;
        boolean z21;
        int i27;
        boolean z22;
        iu2 iu2Var3;
        int i28;
        iu2 iu2Var4;
        r8f r8fVarCreateObjectVariable3 = yt8Var.createObjectVariable(cu2Var);
        r8f r8fVarCreateObjectVariable4 = yt8Var.createObjectVariable(cu2Var2);
        r8f r8fVarCreateObjectVariable5 = yt8Var.createObjectVariable(cu2Var.getTarget());
        r8f r8fVarCreateObjectVariable6 = yt8Var.createObjectVariable(cu2Var2.getTarget());
        if (yt8.getMetrics() != null) {
            yt8.getMetrics().H++;
        }
        boolean zIsConnected = cu2Var.isConnected();
        boolean zIsConnected2 = cu2Var2.isConnected();
        boolean zIsConnected3 = this.X.isConnected();
        int i29 = zIsConnected2 ? (zIsConnected ? 1 : 0) + 1 : zIsConnected ? 1 : 0;
        if (zIsConnected3) {
            i29++;
        }
        int i30 = z6 ? 3 : i5;
        int i31 = a.b[bVar.ordinal()];
        if (i31 != 1 && i31 != 2 && i31 != 3 && i31 == 4) {
            i9 = i30;
            z12 = i9 != 4;
            iMin = this.l;
            if (iMin == -1 && z) {
                this.l = -1;
                z12 = false;
            } else {
                iMin = i2;
            }
            i10 = this.m;
            if (i10 != -1 && !z) {
                this.m = -1;
                iMin = i10;
                z12 = false;
            }
            if (this.u0 == 8) {
                iMin = 0;
                z12 = false;
            }
            if (z11) {
                if (zIsConnected && !zIsConnected2 && !zIsConnected3) {
                    yt8Var.addEquality(r8fVarCreateObjectVariable3, i);
                } else if (zIsConnected && !zIsConnected2) {
                    yt8Var.addEquality(r8fVarCreateObjectVariable3, r8fVarCreateObjectVariable5, cu2Var.getMargin(), 8);
                }
            }
            if (!z12) {
                if (z5) {
                    yt8Var.addEquality(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, 0, 3);
                    if (i3 > 0) {
                        yt8Var.addGreaterThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, i3, 8);
                    }
                    if (i4 < Integer.MAX_VALUE) {
                        yt8Var.addLowerThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, i4, 8);
                    }
                } else {
                    yt8Var.addEquality(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, iMin, 8);
                }
                i12 = i8;
                i13 = i29;
                z13 = z12;
                z14 = z4;
                i14 = i7;
            } else if (i29 == 2 && !z6 && (i9 == 1 || i9 == 0)) {
                int iMax2 = Math.max(i7, iMin);
                if (i8 > 0) {
                    iMax2 = Math.min(i8, iMax2);
                }
                yt8Var.addEquality(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, iMax2, 8);
                z14 = z4;
                i12 = i8;
                i13 = i29;
                z13 = false;
                i14 = i7;
            } else {
                if (i7 == -2) {
                    i11 = iMin;
                } else {
                    i11 = i7;
                }
                if (i8 == -2) {
                    i12 = iMin;
                } else {
                    i12 = i8;
                }
                if (iMin > 0 && i9 != 1) {
                    iMin = 0;
                }
                if (i11 > 0) {
                    yt8Var.addGreaterThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, i11, 8);
                    iMin = Math.max(iMin, i11);
                }
                if (i12 > 0) {
                    if (z2 || i9 != 1) {
                        yt8Var.addLowerThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, i12, 8);
                    }
                    iMin = Math.min(iMin, i12);
                }
                if (i9 == 1) {
                    if (z2) {
                        yt8Var.addEquality(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, iMin, 8);
                    } else if (z8) {
                        yt8Var.addEquality(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, iMin, 5);
                        yt8Var.addLowerThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, iMin, 8);
                    } else {
                        yt8Var.addEquality(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, iMin, 5);
                        yt8Var.addLowerThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, iMin, 8);
                    }
                    i13 = i29;
                    z13 = z12;
                    z14 = z4;
                    i14 = i11;
                } else if (i9 == 2) {
                    type = cu2Var.getType();
                    bVar2 = cu2.b.TOP;
                    if (type != bVar2 || cu2Var.getType() == cu2.b.BOTTOM) {
                        r8fVarCreateObjectVariable = yt8Var.createObjectVariable(this.c0.getAnchor(bVar2));
                        r8fVarCreateObjectVariable2 = yt8Var.createObjectVariable(this.c0.getAnchor(cu2.b.BOTTOM));
                    } else {
                        r8fVarCreateObjectVariable = yt8Var.createObjectVariable(this.c0.getAnchor(cu2.b.LEFT));
                        r8fVarCreateObjectVariable2 = yt8Var.createObjectVariable(this.c0.getAnchor(cu2.b.RIGHT));
                    }
                    r8f r8fVar3 = r8fVarCreateObjectVariable;
                    r8f r8fVar4 = r8fVarCreateObjectVariable2;
                    a70 a70VarCreateRow = yt8Var.createRow();
                    i13 = i29 == true ? 1 : 0;
                    i14 = i11;
                    yt8Var.addConstraint(a70VarCreateRow.createRowDimensionRatio(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, r8fVar4, r8fVar3, f2));
                    if (z2) {
                        z12 = false;
                    }
                    z13 = z12;
                    z14 = z4;
                } else {
                    i13 = i29;
                    i14 = i11;
                    z13 = z12;
                    z14 = true;
                }
            }
            if (z11 || z8) {
                i15 = 0;
                c = 2;
                if (i13 >= c && z2 && z14) {
                    yt8Var.addGreaterThan(r8fVarCreateObjectVariable3, r8fVar, i15, 8);
                    int i32 = (z || this.U.f == null) ? 1 : i15;
                    if (z || (cu2Var3 = this.U.f) == null) {
                        i16 = i32;
                    } else {
                        iu2 iu2Var5 = cu2Var3.d;
                        if (iu2Var5.f0 != 0.0f) {
                            b[] bVarArr = iu2Var5.b0;
                            b bVar3 = bVarArr[i15];
                            b bVar4 = b.MATCH_CONSTRAINT;
                            if (bVar3 == bVar4 && bVarArr[1] == bVar4) {
                                i16 = 1;
                            } else {
                                i16 = i15;
                            }
                        } else {
                            i16 = i15;
                        }
                    }
                    if (i16 != 0) {
                        yt8Var.addGreaterThan(r8fVar2, r8fVarCreateObjectVariable4, i15, 8);
                        return;
                    }
                    return;
                }
                return;
            }
            if (zIsConnected || zIsConnected2 || zIsConnected3) {
                if (!zIsConnected || zIsConnected2) {
                    if (zIsConnected || !zIsConnected2) {
                        if (zIsConnected && zIsConnected2) {
                            iu2 iu2Var6 = cu2Var.f.d;
                            iu2 iu2Var7 = cu2Var2.f.d;
                            iu2 parent = getParent();
                            int i33 = 6;
                            if (z13) {
                                if (i9 == 0) {
                                    if (i12 != 0 || i14 != 0) {
                                        z21 = false;
                                        i25 = 5;
                                        i27 = 5;
                                        z22 = true;
                                        z15 = true;
                                    } else if (r8fVarCreateObjectVariable5.m && r8fVarCreateObjectVariable6.m) {
                                        yt8Var.addEquality(r8fVarCreateObjectVariable3, r8fVarCreateObjectVariable5, cu2Var.getMargin(), 8);
                                        yt8Var.addEquality(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable6, -cu2Var2.getMargin(), 8);
                                        return;
                                    } else {
                                        z22 = false;
                                        z15 = false;
                                        i25 = 8;
                                        i27 = 8;
                                        z21 = true;
                                    }
                                    if ((iu2Var6 instanceof ao0) || (iu2Var7 instanceof ao0)) {
                                        r8fVar2 = r8fVar2;
                                        i17 = i25;
                                        i33 = 6;
                                        z17 = z21;
                                        z16 = z22;
                                        i18 = 4;
                                    } else {
                                        z17 = z21;
                                        z16 = z22;
                                        i18 = i27;
                                        i17 = i25;
                                        i33 = 6;
                                    }
                                } else if (i9 == 2) {
                                    if (!(iu2Var6 instanceof ao0) && !(iu2Var7 instanceof ao0)) {
                                        r8fVar2 = r8fVar2;
                                        i33 = 6;
                                        i17 = 5;
                                        i18 = 5;
                                    }
                                    z16 = true;
                                    z15 = true;
                                    z17 = false;
                                } else if (i9 == 1) {
                                    i17 = 8;
                                    i18 = 4;
                                    z16 = true;
                                    z15 = true;
                                    z17 = false;
                                } else if (i9 == 3) {
                                    if (this.H == -1) {
                                        if (z9) {
                                            r8fVar2 = r8fVar2;
                                            i33 = z2 ? 5 : 4;
                                        } else {
                                            r8fVar2 = r8fVar2;
                                            i33 = 8;
                                        }
                                        i17 = 8;
                                    } else if (z6) {
                                        if (i6 == 2 || i6 == 1) {
                                            i25 = 5;
                                            i26 = 4;
                                        } else {
                                            i25 = 8;
                                            i26 = 5;
                                        }
                                        i18 = i26;
                                        z16 = true;
                                        z15 = true;
                                        z17 = true;
                                        i17 = i25;
                                        i33 = 6;
                                    } else {
                                        if (i12 > 0) {
                                            r8fVar2 = r8fVar2;
                                            i33 = 6;
                                            i17 = 5;
                                        } else {
                                            if (i12 != 0 || i14 != 0) {
                                                i17 = 5;
                                            } else if (z9) {
                                                i17 = (iu2Var6 == parent || iu2Var7 == parent) ? 5 : 4;
                                            } else {
                                                r8fVar2 = r8fVar2;
                                                i33 = 6;
                                                i17 = 5;
                                                i18 = 8;
                                            }
                                            i18 = 4;
                                        }
                                        z16 = true;
                                        z15 = true;
                                        z17 = true;
                                    }
                                    i18 = 5;
                                    z16 = true;
                                    z15 = true;
                                    z17 = true;
                                } else {
                                    r8fVar2 = r8fVar2;
                                    i33 = 6;
                                    i17 = 5;
                                    i18 = 4;
                                    z16 = false;
                                    z15 = false;
                                    z17 = false;
                                }
                                if (z15 || r8fVarCreateObjectVariable5 != r8fVarCreateObjectVariable6 || iu2Var6 == parent) {
                                    z18 = true;
                                } else {
                                    z15 = false;
                                    z18 = false;
                                }
                                if (z16) {
                                    if (z13 && !z7 && !z9 && r8fVarCreateObjectVariable5 == r8fVar && r8fVarCreateObjectVariable6 == r8fVar2) {
                                        z19 = false;
                                        i24 = 8;
                                        i23 = 8;
                                        z20 = false;
                                    } else {
                                        z19 = z2;
                                        i23 = i33;
                                        z20 = z18;
                                        i24 = i17;
                                    }
                                    i19 = i9;
                                    iu2Var = parent;
                                    yt8Var.addCentering(r8fVarCreateObjectVariable3, r8fVarCreateObjectVariable5, cu2Var.getMargin(), f, r8fVarCreateObjectVariable6, r8fVarCreateObjectVariable4, cu2Var2.getMargin(), i23);
                                    i17 = i24;
                                    z18 = z20;
                                } else {
                                    i19 = i9;
                                    iu2Var = parent;
                                    z19 = z2;
                                }
                                if (this.u0 != 8 && !cu2Var2.hasDependents()) {
                                    return;
                                }
                                if (z15) {
                                    if (z19 && r8fVarCreateObjectVariable5 != r8fVarCreateObjectVariable6 && !z13 && ((iu2Var6 instanceof ao0) || (iu2Var7 instanceof ao0))) {
                                        i17 = 6;
                                    }
                                    yt8Var.addGreaterThan(r8fVarCreateObjectVariable3, r8fVarCreateObjectVariable5, cu2Var.getMargin(), i17);
                                    r8fVarCreateObjectVariable4 = r8fVarCreateObjectVariable4;
                                    yt8Var.addLowerThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable6, -cu2Var2.getMargin(), i17);
                                } else {
                                    r8fVarCreateObjectVariable4 = r8fVarCreateObjectVariable4;
                                }
                                if (z19 || !z10 || (iu2Var6 instanceof ao0) || (iu2Var7 instanceof ao0)) {
                                    iu2Var2 = iu2Var;
                                } else {
                                    iu2Var2 = iu2Var;
                                    if (iu2Var7 != iu2Var2) {
                                        i17 = 6;
                                        iMax = 6;
                                        z18 = true;
                                    }
                                    if (z18) {
                                        if (z17 && (!z9 || z3)) {
                                            if (iu2Var6 != iu2Var2 || iu2Var7 == iu2Var2) {
                                                i22 = 6;
                                            } else {
                                                i22 = iMax;
                                            }
                                            if ((iu2Var6 instanceof a17) || (iu2Var7 instanceof a17)) {
                                                i22 = 5;
                                            }
                                            if ((iu2Var6 instanceof ao0) || (iu2Var7 instanceof ao0)) {
                                                i22 = 5;
                                            }
                                            if (z9) {
                                                i22 = 5;
                                            }
                                            iMax = Math.max(i22, iMax);
                                        }
                                        if (z19) {
                                            iMin2 = Math.min(i17, iMax);
                                            if (z6 || z9 || !(iu2Var6 == iu2Var2 || iu2Var7 == iu2Var2)) {
                                                iMax = iMin2;
                                            } else {
                                                iMax = 4;
                                            }
                                        }
                                        yt8Var.addEquality(r8fVarCreateObjectVariable3, r8fVarCreateObjectVariable5, cu2Var.getMargin(), iMax);
                                        yt8Var.addEquality(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable6, -cu2Var2.getMargin(), iMax);
                                    }
                                    if (z19) {
                                        if (r8fVar == r8fVarCreateObjectVariable5) {
                                            margin = cu2Var.getMargin();
                                        } else {
                                            margin = 0;
                                        }
                                        if (r8fVarCreateObjectVariable5 != r8fVar) {
                                            yt8Var.addGreaterThan(r8fVarCreateObjectVariable3, r8fVar, margin, 5);
                                        }
                                    }
                                    if (z19 || !z13 || i3 != 0 || i14 != 0) {
                                        i20 = 5;
                                        i21 = 0;
                                    } else if (z13 && i19 == 3) {
                                        i21 = 0;
                                        yt8Var.addGreaterThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, 0, 8);
                                        i20 = 5;
                                    } else {
                                        i21 = 0;
                                        i20 = 5;
                                        yt8Var.addGreaterThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, 0, 5);
                                    }
                                }
                                iMax = i18;
                                if (z18) {
                                    if (z17) {
                                        if (iu2Var6 != iu2Var2) {
                                            i22 = 6;
                                        } else {
                                            i22 = 6;
                                        }
                                        if (iu2Var6 instanceof a17) {
                                            i22 = 5;
                                        } else {
                                            i22 = 5;
                                        }
                                        if (iu2Var6 instanceof ao0) {
                                            i22 = 5;
                                        } else {
                                            i22 = 5;
                                        }
                                        if (z9) {
                                            i22 = 5;
                                        }
                                        iMax = Math.max(i22, iMax);
                                    }
                                    if (z19) {
                                        iMin2 = Math.min(i17, iMax);
                                        if (z6) {
                                            iMax = iMin2;
                                        } else {
                                            iMax = iMin2;
                                        }
                                    }
                                    yt8Var.addEquality(r8fVarCreateObjectVariable3, r8fVarCreateObjectVariable5, cu2Var.getMargin(), iMax);
                                    yt8Var.addEquality(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable6, -cu2Var2.getMargin(), iMax);
                                }
                                if (z19) {
                                    if (r8fVar == r8fVarCreateObjectVariable5) {
                                        margin = cu2Var.getMargin();
                                    } else {
                                        margin = 0;
                                    }
                                    if (r8fVarCreateObjectVariable5 != r8fVar) {
                                        yt8Var.addGreaterThan(r8fVarCreateObjectVariable3, r8fVar, margin, 5);
                                    }
                                }
                                if (z19) {
                                    i20 = 5;
                                    i21 = 0;
                                } else {
                                    i20 = 5;
                                    i21 = 0;
                                }
                            } else if (r8fVarCreateObjectVariable5.m && r8fVarCreateObjectVariable6.m) {
                                yt8Var.addCentering(r8fVarCreateObjectVariable3, r8fVarCreateObjectVariable5, cu2Var.getMargin(), f, r8fVarCreateObjectVariable6, r8fVarCreateObjectVariable4, cu2Var2.getMargin(), 8);
                                if (z2 && z14) {
                                    int margin2 = cu2Var2.f != null ? cu2Var2.getMargin() : 0;
                                    if (r8fVarCreateObjectVariable6 != r8fVar2) {
                                        yt8Var.addGreaterThan(r8fVar2, r8fVarCreateObjectVariable4, margin2, 5);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            i17 = 5;
                            i18 = 4;
                            z16 = true;
                            z15 = true;
                            z17 = false;
                            if (z15) {
                                z18 = true;
                            } else {
                                z18 = true;
                            }
                            if (z16) {
                                if (z13) {
                                    z19 = z2;
                                    i23 = i33;
                                    z20 = z18;
                                    i24 = i17;
                                } else {
                                    z19 = z2;
                                    i23 = i33;
                                    z20 = z18;
                                    i24 = i17;
                                }
                                i19 = i9;
                                iu2Var = parent;
                                yt8Var.addCentering(r8fVarCreateObjectVariable3, r8fVarCreateObjectVariable5, cu2Var.getMargin(), f, r8fVarCreateObjectVariable6, r8fVarCreateObjectVariable4, cu2Var2.getMargin(), i23);
                                i17 = i24;
                                z18 = z20;
                            } else {
                                i19 = i9;
                                iu2Var = parent;
                                z19 = z2;
                            }
                            if (this.u0 != 8) {
                            }
                            if (z15) {
                                if (z19) {
                                    i17 = 6;
                                }
                                yt8Var.addGreaterThan(r8fVarCreateObjectVariable3, r8fVarCreateObjectVariable5, cu2Var.getMargin(), i17);
                                r8fVarCreateObjectVariable4 = r8fVarCreateObjectVariable4;
                                yt8Var.addLowerThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable6, -cu2Var2.getMargin(), i17);
                            } else {
                                r8fVarCreateObjectVariable4 = r8fVarCreateObjectVariable4;
                            }
                            if (z19) {
                                iu2Var2 = iu2Var;
                                iMax = i18;
                            } else {
                                iu2Var2 = iu2Var;
                                iMax = i18;
                            }
                            if (z18) {
                                if (z17) {
                                    if (iu2Var6 != iu2Var2) {
                                        i22 = 6;
                                    } else {
                                        i22 = 6;
                                    }
                                    if (iu2Var6 instanceof a17) {
                                        i22 = 5;
                                    } else {
                                        i22 = 5;
                                    }
                                    if (iu2Var6 instanceof ao0) {
                                        i22 = 5;
                                    } else {
                                        i22 = 5;
                                    }
                                    if (z9) {
                                        i22 = 5;
                                    }
                                    iMax = Math.max(i22, iMax);
                                }
                                if (z19) {
                                    iMin2 = Math.min(i17, iMax);
                                    if (z6) {
                                        iMax = iMin2;
                                    } else {
                                        iMax = iMin2;
                                    }
                                }
                                yt8Var.addEquality(r8fVarCreateObjectVariable3, r8fVarCreateObjectVariable5, cu2Var.getMargin(), iMax);
                                yt8Var.addEquality(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable6, -cu2Var2.getMargin(), iMax);
                            }
                            if (z19) {
                                if (r8fVar == r8fVarCreateObjectVariable5) {
                                    margin = cu2Var.getMargin();
                                } else {
                                    margin = 0;
                                }
                                if (r8fVarCreateObjectVariable5 != r8fVar) {
                                    yt8Var.addGreaterThan(r8fVarCreateObjectVariable3, r8fVar, margin, 5);
                                }
                            }
                            if (z19) {
                                i20 = 5;
                                i21 = 0;
                            } else {
                                i20 = 5;
                                i21 = 0;
                            }
                        }
                        i28 = i20;
                    } else {
                        yt8Var.addEquality(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable6, -cu2Var2.getMargin(), 8);
                        if (z2) {
                            if (this.j && r8fVarCreateObjectVariable3.m && (iu2Var3 = this.c0) != null) {
                                ju2 ju2Var = (ju2) iu2Var3;
                                if (z) {
                                    ju2Var.addHorizontalWrapMinVariable(cu2Var);
                                } else {
                                    ju2Var.i(cu2Var);
                                }
                            } else {
                                i20 = 5;
                                yt8Var.addGreaterThan(r8fVarCreateObjectVariable3, r8fVar, 0, 5);
                                i21 = 0;
                            }
                        }
                    }
                    i21 = 0;
                    i20 = 5;
                } else {
                    z19 = z2;
                    i21 = 0;
                    i28 = (z2 && (cu2Var.f.d instanceof ao0)) ? 8 : 5;
                    r8fVarCreateObjectVariable4 = r8fVarCreateObjectVariable4;
                }
                if (z19 || !z14) {
                    return;
                }
                int margin3 = cu2Var2.f != null ? cu2Var2.getMargin() : i21;
                if (r8fVarCreateObjectVariable6 != r8fVar2) {
                    if (!this.j || !r8fVarCreateObjectVariable4.m || (iu2Var4 = this.c0) == null) {
                        yt8Var.addGreaterThan(r8fVar2, r8fVarCreateObjectVariable4, margin3, i28);
                        return;
                    }
                    ju2 ju2Var2 = (ju2) iu2Var4;
                    if (z) {
                        ju2Var2.addHorizontalWrapMaxVariable(cu2Var2);
                        return;
                    } else {
                        ju2Var2.h(cu2Var2);
                        return;
                    }
                }
                return;
            }
            i20 = 5;
            i21 = 0;
            z19 = z2;
            i28 = i20;
            if (z19) {
                return;
            } else {
                return;
            }
        }
        i9 = i30;
        iMin = this.l;
        if (iMin == -1) {
            iMin = i2;
        } else {
            iMin = i2;
        }
        i10 = this.m;
        if (i10 != -1) {
            this.m = -1;
            iMin = i10;
            z12 = false;
        }
        if (this.u0 == 8) {
            iMin = 0;
            z12 = false;
        }
        if (z11) {
            if (zIsConnected) {
                if (zIsConnected) {
                    yt8Var.addEquality(r8fVarCreateObjectVariable3, r8fVarCreateObjectVariable5, cu2Var.getMargin(), 8);
                }
            } else if (zIsConnected) {
                yt8Var.addEquality(r8fVarCreateObjectVariable3, r8fVarCreateObjectVariable5, cu2Var.getMargin(), 8);
            }
        }
        if (!z12) {
            if (z5) {
                yt8Var.addEquality(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, 0, 3);
                if (i3 > 0) {
                    yt8Var.addGreaterThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, i3, 8);
                }
                if (i4 < Integer.MAX_VALUE) {
                    yt8Var.addLowerThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, i4, 8);
                }
            } else {
                yt8Var.addEquality(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, iMin, 8);
            }
            i12 = i8;
            i13 = i29;
            z13 = z12;
            z14 = z4;
            i14 = i7;
        } else if (i29 == 2) {
            if (i7 == -2) {
                i11 = iMin;
            } else {
                i11 = i7;
            }
            if (i8 == -2) {
                i12 = iMin;
            } else {
                i12 = i8;
            }
            if (iMin > 0) {
                iMin = 0;
            }
            if (i11 > 0) {
                yt8Var.addGreaterThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, i11, 8);
                iMin = Math.max(iMin, i11);
            }
            if (i12 > 0) {
                if (z2) {
                    yt8Var.addLowerThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, i12, 8);
                } else {
                    yt8Var.addLowerThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, i12, 8);
                }
                iMin = Math.min(iMin, i12);
            }
            if (i9 == 1) {
                if (z2) {
                    yt8Var.addEquality(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, iMin, 8);
                } else if (z8) {
                    yt8Var.addEquality(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, iMin, 5);
                    yt8Var.addLowerThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, iMin, 8);
                } else {
                    yt8Var.addEquality(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, iMin, 5);
                    yt8Var.addLowerThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, iMin, 8);
                }
                i13 = i29;
                z13 = z12;
                z14 = z4;
                i14 = i11;
            } else if (i9 == 2) {
                type = cu2Var.getType();
                bVar2 = cu2.b.TOP;
                if (type != bVar2) {
                    r8fVarCreateObjectVariable = yt8Var.createObjectVariable(this.c0.getAnchor(bVar2));
                    r8fVarCreateObjectVariable2 = yt8Var.createObjectVariable(this.c0.getAnchor(cu2.b.BOTTOM));
                } else {
                    r8fVarCreateObjectVariable = yt8Var.createObjectVariable(this.c0.getAnchor(bVar2));
                    r8fVarCreateObjectVariable2 = yt8Var.createObjectVariable(this.c0.getAnchor(cu2.b.BOTTOM));
                }
                r8f r8fVar5 = r8fVarCreateObjectVariable;
                r8f r8fVar6 = r8fVarCreateObjectVariable2;
                a70 a70VarCreateRow2 = yt8Var.createRow();
                i13 = i29 == true ? 1 : 0;
                i14 = i11;
                yt8Var.addConstraint(a70VarCreateRow2.createRowDimensionRatio(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, r8fVar6, r8fVar5, f2));
                if (z2) {
                    z12 = false;
                }
                z13 = z12;
                z14 = z4;
            } else {
                i13 = i29;
                i14 = i11;
                z13 = z12;
                z14 = true;
            }
        } else {
            if (i7 == -2) {
                i11 = iMin;
            } else {
                i11 = i7;
            }
            if (i8 == -2) {
                i12 = iMin;
            } else {
                i12 = i8;
            }
            if (iMin > 0) {
                iMin = 0;
            }
            if (i11 > 0) {
                yt8Var.addGreaterThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, i11, 8);
                iMin = Math.max(iMin, i11);
            }
            if (i12 > 0) {
                if (z2) {
                    yt8Var.addLowerThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, i12, 8);
                } else {
                    yt8Var.addLowerThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, i12, 8);
                }
                iMin = Math.min(iMin, i12);
            }
            if (i9 == 1) {
                if (z2) {
                    yt8Var.addEquality(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, iMin, 8);
                } else if (z8) {
                    yt8Var.addEquality(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, iMin, 5);
                    yt8Var.addLowerThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, iMin, 8);
                } else {
                    yt8Var.addEquality(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, iMin, 5);
                    yt8Var.addLowerThan(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, iMin, 8);
                }
                i13 = i29;
                z13 = z12;
                z14 = z4;
                i14 = i11;
            } else if (i9 == 2) {
                type = cu2Var.getType();
                bVar2 = cu2.b.TOP;
                if (type != bVar2) {
                    r8fVarCreateObjectVariable = yt8Var.createObjectVariable(this.c0.getAnchor(bVar2));
                    r8fVarCreateObjectVariable2 = yt8Var.createObjectVariable(this.c0.getAnchor(cu2.b.BOTTOM));
                } else {
                    r8fVarCreateObjectVariable = yt8Var.createObjectVariable(this.c0.getAnchor(bVar2));
                    r8fVarCreateObjectVariable2 = yt8Var.createObjectVariable(this.c0.getAnchor(cu2.b.BOTTOM));
                }
                r8f r8fVar7 = r8fVarCreateObjectVariable;
                r8f r8fVar8 = r8fVarCreateObjectVariable2;
                a70 a70VarCreateRow3 = yt8Var.createRow();
                i13 = i29 == true ? 1 : 0;
                i14 = i11;
                yt8Var.addConstraint(a70VarCreateRow3.createRowDimensionRatio(r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable3, r8fVar8, r8fVar7, f2));
                if (z2) {
                    z12 = false;
                }
                z13 = z12;
                z14 = z4;
            } else {
                i13 = i29;
                i14 = i11;
                z13 = z12;
                z14 = true;
            }
        }
        if (z11) {
            i15 = 0;
            c = 2;
        } else {
            i15 = 0;
            c = 2;
        }
        if (i13 >= c) {
        }
    }

    private boolean isChainHead(int i) {
        cu2 cu2Var;
        cu2 cu2Var2;
        int i2 = i * 2;
        cu2[] cu2VarArr = this.Y;
        cu2 cu2Var3 = cu2VarArr[i2];
        cu2 cu2Var4 = cu2Var3.f;
        return (cu2Var4 == null || cu2Var4.f == cu2Var3 || (cu2Var2 = (cu2Var = cu2VarArr[i2 + 1]).f) == null || cu2Var2.f != cu2Var) ? false : true;
    }

    private void serializeAnchor(StringBuilder sb, String str, cu2 cu2Var) {
        if (cu2Var.f == null) {
            return;
        }
        sb.append(str);
        sb.append(" : [ '");
        sb.append(cu2Var.f);
        sb.append("',");
        sb.append(cu2Var.g);
        sb.append(",");
        sb.append(cu2Var.h);
        sb.append(",");
        sb.append(" ] ,\n");
    }

    private void serializeAttribute(StringBuilder sb, String str, float f, float f2) {
        if (f == f2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f);
        sb.append(",\n");
    }

    private void serializeCircle(StringBuilder sb, cu2 cu2Var, float f) {
        if (cu2Var.f == null) {
            return;
        }
        sb.append("circle : [ '");
        sb.append(cu2Var.f);
        sb.append("',");
        sb.append(cu2Var.g);
        sb.append(",");
        sb.append(f);
        sb.append(",");
        sb.append(" ] ,\n");
    }

    private void serializeDimensionRatio(StringBuilder sb, String str, float f, int i) {
        if (f == 0.0f) {
            return;
        }
        sb.append(str);
        sb.append(" :  [");
        sb.append(f);
        sb.append(",");
        sb.append(i);
        sb.append("");
        sb.append("],\n");
    }

    private void serializeSize(StringBuilder sb, String str, int i, int i2, int i3, int i4, int i5, int i6, float f, float f2) {
        sb.append(str);
        sb.append(" :  {\n");
        serializeAttribute(sb, MediaInformation.KEY_SIZE, i, Integer.MIN_VALUE);
        serializeAttribute(sb, "min", i2, 0);
        serializeAttribute(sb, "max", i3, Integer.MAX_VALUE);
        serializeAttribute(sb, "matchMin", i5, 0);
        serializeAttribute(sb, "matchDef", i6, 0);
        serializeAttribute(sb, "matchPercent", i6, 1);
        sb.append("},\n");
    }

    public boolean a() {
        return (this instanceof hkh) || (this instanceof a17);
    }

    public void addChildrenToSolverByDependency(ju2 ju2Var, yt8 yt8Var, HashSet<iu2> hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            wpb.a(ju2Var, yt8Var, this);
            hashSet.remove(this);
            addToSolver(yt8Var, ju2Var.optimizeFor(64));
        }
        if (i == 0) {
            HashSet<cu2> dependents = this.Q.getDependents();
            if (dependents != null) {
                Iterator<cu2> it = dependents.iterator();
                while (it.hasNext()) {
                    it.next().d.addChildrenToSolverByDependency(ju2Var, yt8Var, hashSet, i, true);
                }
            }
            HashSet<cu2> dependents2 = this.S.getDependents();
            if (dependents2 != null) {
                Iterator<cu2> it2 = dependents2.iterator();
                while (it2.hasNext()) {
                    it2.next().d.addChildrenToSolverByDependency(ju2Var, yt8Var, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet<cu2> dependents3 = this.R.getDependents();
        if (dependents3 != null) {
            Iterator<cu2> it3 = dependents3.iterator();
            while (it3.hasNext()) {
                it3.next().d.addChildrenToSolverByDependency(ju2Var, yt8Var, hashSet, i, true);
            }
        }
        HashSet<cu2> dependents4 = this.T.getDependents();
        if (dependents4 != null) {
            Iterator<cu2> it4 = dependents4.iterator();
            while (it4.hasNext()) {
                it4.next().d.addChildrenToSolverByDependency(ju2Var, yt8Var, hashSet, i, true);
            }
        }
        HashSet<cu2> dependents5 = this.U.getDependents();
        if (dependents5 != null) {
            Iterator<cu2> it5 = dependents5.iterator();
            while (it5.hasNext()) {
                it5.next().d.addChildrenToSolverByDependency(ju2Var, yt8Var, hashSet, i, true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:190:0x02db  */
    /* JADX WARN: Code duplicated, block: B:192:0x02e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:194:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:197:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:201:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:204:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:207:0x0305  */
    /* JADX WARN: Code duplicated, block: B:209:0x0308  */
    /* JADX WARN: Code duplicated, block: B:210:0x030b  */
    /* JADX WARN: Code duplicated, block: B:213:0x0324  */
    /* JADX WARN: Code duplicated, block: B:222:0x033a  */
    /* JADX WARN: Code duplicated, block: B:234:0x0392  */
    /* JADX WARN: Code duplicated, block: B:237:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:238:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:241:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:242:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:245:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:246:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:249:0x044b  */
    /* JADX WARN: Code duplicated, block: B:251:0x0451  */
    /* JADX WARN: Code duplicated, block: B:253:0x0457  */
    /* JADX WARN: Code duplicated, block: B:266:0x04af  */
    /* JADX WARN: Code duplicated, block: B:270:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:271:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:273:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:311:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:314:0x05af  */
    /* JADX WARN: Code duplicated, block: B:316:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:317:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:320:0x05dd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [iu2] */
    /* JADX WARN: Type inference failed for: r15v5, types: [iu2] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r53v0, types: [iu2] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v6 */
    public void addToSolver(yt8 yt8Var, boolean z) {
        boolean z2;
        boolean z3;
        iu2 iu2Var;
        iu2 iu2Var2;
        boolean z4;
        boolean z5;
        int i;
        boolean z6;
        int i2;
        boolean z7;
        b bVar;
        b bVar2;
        boolean z8;
        int i3;
        r8f r8fVar;
        r8f r8fVar2;
        int i4;
        int i5;
        int i6;
        ?? r15;
        int i7;
        ?? r16;
        int i8;
        ?? r27;
        mdh mdhVar;
        pz3 pz3Var;
        iu2 iu2Var3;
        r8f r8fVarCreateObjectVariable;
        iu2 iu2Var4;
        r8f r8fVarCreateObjectVariable2;
        b[] bVarArr;
        boolean z9;
        a97 a97Var;
        int i9;
        int i10;
        boolean zIsInHorizontalChain;
        boolean zIsInVerticalChain;
        a97 a97Var2;
        mdh mdhVar2;
        r8f r8fVarCreateObjectVariable3 = yt8Var.createObjectVariable(this.Q);
        r8f r8fVarCreateObjectVariable4 = yt8Var.createObjectVariable(this.S);
        r8f r8fVarCreateObjectVariable5 = yt8Var.createObjectVariable(this.R);
        r8f r8fVarCreateObjectVariable6 = yt8Var.createObjectVariable(this.T);
        r8f r8fVarCreateObjectVariable7 = yt8Var.createObjectVariable(this.U);
        iu2 iu2Var5 = this.c0;
        if (iu2Var5 == null) {
            z2 = false;
            z3 = false;
        } else {
            boolean z10 = iu2Var5 != null && iu2Var5.b0[0] == b.WRAP_CONTENT;
            boolean z11 = iu2Var5 != null && iu2Var5.b0[1] == b.WRAP_CONTENT;
            int i11 = this.v;
            if (i11 == 1) {
                z2 = z10;
                z3 = false;
            } else if (i11 == 2) {
                z3 = z11;
                z2 = false;
            } else if (i11 != 3) {
                z3 = z11;
                z2 = z10;
            } else {
                z2 = false;
                z3 = false;
            }
        }
        if (this.u0 == 8 && !this.v0 && !hasDependencies()) {
            boolean[] zArr = this.a0;
            if (!zArr[0] && !zArr[1]) {
                return;
            }
        }
        boolean z12 = this.p;
        if (z12 || this.q) {
            if (z12) {
                yt8Var.addEquality(r8fVarCreateObjectVariable3, this.h0);
                yt8Var.addEquality(r8fVarCreateObjectVariable4, this.h0 + this.d0);
                if (z2 && (iu2Var2 = this.c0) != null) {
                    if (this.k) {
                        ju2 ju2Var = (ju2) iu2Var2;
                        ju2Var.addHorizontalWrapMinVariable(this.Q);
                        ju2Var.addHorizontalWrapMaxVariable(this.S);
                    } else {
                        yt8Var.addGreaterThan(yt8Var.createObjectVariable(iu2Var2.S), r8fVarCreateObjectVariable4, 0, 5);
                    }
                }
            }
            if (this.q) {
                yt8Var.addEquality(r8fVarCreateObjectVariable5, this.i0);
                yt8Var.addEquality(r8fVarCreateObjectVariable6, this.i0 + this.e0);
                if (this.U.hasDependents()) {
                    yt8Var.addEquality(r8fVarCreateObjectVariable7, this.i0 + this.n0);
                }
                if (z3 && (iu2Var = this.c0) != null) {
                    if (this.k) {
                        ju2 ju2Var2 = (ju2) iu2Var;
                        ju2Var2.i(this.R);
                        ju2Var2.h(this.T);
                    } else {
                        yt8Var.addGreaterThan(yt8Var.createObjectVariable(iu2Var.T), r8fVarCreateObjectVariable6, 0, 5);
                    }
                }
            }
            if (this.p && this.q) {
                this.p = false;
                this.q = false;
                return;
            }
        }
        zea zeaVar = yt8.C;
        if (zeaVar != null) {
            zeaVar.K++;
        }
        if (z && (a97Var2 = this.e) != null && (mdhVar2 = this.f) != null) {
            pz3 pz3Var2 = a97Var2.h;
            if (pz3Var2.j && a97Var2.i.j && mdhVar2.h.j && mdhVar2.i.j) {
                if (zeaVar != null) {
                    zeaVar.w++;
                }
                yt8Var.addEquality(r8fVarCreateObjectVariable3, pz3Var2.g);
                yt8Var.addEquality(r8fVarCreateObjectVariable4, this.e.i.g);
                yt8Var.addEquality(r8fVarCreateObjectVariable5, this.f.h.g);
                yt8Var.addEquality(r8fVarCreateObjectVariable6, this.f.i.g);
                yt8Var.addEquality(r8fVarCreateObjectVariable7, this.f.k.g);
                if (this.c0 != null) {
                    if (z2 && this.g[0] && !isInHorizontalChain()) {
                        yt8Var.addGreaterThan(yt8Var.createObjectVariable(this.c0.S), r8fVarCreateObjectVariable4, 0, 8);
                    }
                    if (z3 && this.g[1] && !isInVerticalChain()) {
                        yt8Var.addGreaterThan(yt8Var.createObjectVariable(this.c0.T), r8fVarCreateObjectVariable6, 0, 8);
                    }
                }
                this.p = false;
                this.q = false;
                return;
            }
        }
        if (zeaVar != null) {
            zeaVar.x++;
        }
        if (this.c0 != null) {
            if (isChainHead(0)) {
                ((ju2) this.c0).g(this, 0);
                zIsInHorizontalChain = true;
            } else {
                zIsInHorizontalChain = isInHorizontalChain();
            }
            if (isChainHead(1)) {
                ((ju2) this.c0).g(this, 1);
                zIsInVerticalChain = true;
            } else {
                zIsInVerticalChain = isInVerticalChain();
            }
            if (!zIsInHorizontalChain && z2 && this.u0 != 8 && this.Q.f == null && this.S.f == null) {
                yt8Var.addGreaterThan(yt8Var.createObjectVariable(this.c0.S), r8fVarCreateObjectVariable4, 0, 1);
            }
            if (!zIsInVerticalChain && z3 && this.u0 != 8 && this.R.f == null && this.T.f == null && this.U == null) {
                yt8Var.addGreaterThan(yt8Var.createObjectVariable(this.c0.T), r8fVarCreateObjectVariable6, 0, 1);
            }
            z5 = zIsInHorizontalChain;
            z4 = zIsInVerticalChain;
        } else {
            z4 = false;
            z5 = false;
        }
        int i12 = this.d0;
        int i13 = this.o0;
        if (i12 >= i13) {
            i13 = i12;
        }
        int i14 = this.e0;
        int i15 = this.p0;
        if (i14 >= i15) {
            i15 = i14;
        }
        b[] bVarArr2 = this.b0;
        b bVar3 = bVarArr2[0];
        b bVar4 = b.MATCH_CONSTRAINT;
        int i16 = i13;
        boolean z13 = bVar3 != bVar4;
        b bVar5 = bVarArr2[1];
        int i17 = i15;
        r8f r8fVar3 = r8fVarCreateObjectVariable7;
        boolean z14 = bVar5 != bVar4;
        int i18 = this.g0;
        this.H = i18;
        r8f r8fVar4 = r8fVarCreateObjectVariable6;
        float f = this.f0;
        this.I = f;
        r8f r8fVar5 = r8fVarCreateObjectVariable5;
        int i19 = this.w;
        int i20 = this.x;
        if (f > 0.0f && this.u0 != 8) {
            if (bVar3 == bVar4 && i19 == 0) {
                i19 = 3;
            }
            if (bVar5 == bVar4 && i20 == 0) {
                i20 = 3;
            }
            if (bVar3 == bVar4 && bVar5 == bVar4) {
                i10 = 3;
                if (i19 == 3 && i20 == 3) {
                    setupDimensionRatio(z2, z3, z13, z14);
                }
                i16 = i16;
                i = i17;
                z6 = true;
                int[] iArr = this.y;
                iArr[0] = i19;
                iArr[1] = i20;
                this.h = z6;
                if (z6) {
                    int i21 = this.H;
                    i2 = -1;
                    boolean z15 = i21 != 0 || i21 == -1;
                    if (z6 || !((i9 = this.H) == 1 || i9 == i2)) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    bVar = this.b0[0];
                    bVar2 = b.WRAP_CONTENT;
                    if (bVar == bVar2 || !(this instanceof ju2)) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    if (z8) {
                        i3 = 0;
                    } else {
                        i3 = i16;
                    }
                    boolean z16 = !this.X.isConnected();
                    boolean[] zArr2 = this.a0;
                    boolean z17 = zArr2[0];
                    boolean z18 = zArr2[1];
                    if (this.t != 2 || this.p) {
                        r8fVar = r8fVarCreateObjectVariable4;
                        r8fVar2 = r8fVarCreateObjectVariable3;
                    } else if (!z || (a97Var = this.e) == null) {
                        iu2Var3 = this.c0;
                        if (iu2Var3 != null) {
                            r8fVarCreateObjectVariable = yt8Var.createObjectVariable(iu2Var3.S);
                        } else {
                            r8fVarCreateObjectVariable = null;
                        }
                        iu2Var4 = this.c0;
                        if (iu2Var4 != null) {
                            r8fVarCreateObjectVariable2 = yt8Var.createObjectVariable(iu2Var4.Q);
                        } else {
                            r8fVarCreateObjectVariable2 = null;
                        }
                        boolean z19 = this.g[0];
                        bVarArr = this.b0;
                        b bVar6 = bVarArr[0];
                        cu2 cu2Var = this.Q;
                        cu2 cu2Var2 = this.S;
                        int i22 = this.h0;
                        int i23 = this.o0;
                        int i24 = this.J[0];
                        float f2 = this.q0;
                        if (bVarArr[1] == bVar4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        r8fVar = r8fVarCreateObjectVariable4;
                        r8fVar2 = r8fVarCreateObjectVariable3;
                        applyConstraints(yt8Var, true, z2, z3, z19, r8fVarCreateObjectVariable2, r8fVarCreateObjectVariable, bVar6, z8, cu2Var, cu2Var2, i22, i3, i23, i24, f2, z15, z9, z5, z4, z17, i19, i20, this.z, this.A, this.B, z16);
                    } else {
                        pz3 pz3Var3 = a97Var.h;
                        if (!pz3Var3.j || !a97Var.i.j) {
                            iu2Var3 = this.c0;
                            if (iu2Var3 != null) {
                                r8fVarCreateObjectVariable = yt8Var.createObjectVariable(iu2Var3.S);
                            } else {
                                r8fVarCreateObjectVariable = null;
                            }
                            iu2Var4 = this.c0;
                            if (iu2Var4 != null) {
                                r8fVarCreateObjectVariable2 = yt8Var.createObjectVariable(iu2Var4.Q);
                            } else {
                                r8fVarCreateObjectVariable2 = null;
                            }
                            boolean z110 = this.g[0];
                            bVarArr = this.b0;
                            b bVar7 = bVarArr[0];
                            cu2 cu2Var3 = this.Q;
                            cu2 cu2Var4 = this.S;
                            int i25 = this.h0;
                            int i26 = this.o0;
                            int i27 = this.J[0];
                            float f3 = this.q0;
                            if (bVarArr[1] == bVar4) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            r8fVar = r8fVarCreateObjectVariable4;
                            r8fVar2 = r8fVarCreateObjectVariable3;
                            applyConstraints(yt8Var, true, z2, z3, z110, r8fVarCreateObjectVariable2, r8fVarCreateObjectVariable, bVar7, z8, cu2Var3, cu2Var4, i25, i3, i26, i27, f3, z15, z9, z5, z4, z17, i19, i20, this.z, this.A, this.B, z16);
                        } else if (z) {
                            yt8Var.addEquality(r8fVarCreateObjectVariable3, pz3Var3.g);
                            yt8Var.addEquality(r8fVarCreateObjectVariable4, this.e.i.g);
                            if (this.c0 != null && z2 && this.g[0] && !isInHorizontalChain()) {
                                yt8Var.addGreaterThan(yt8Var.createObjectVariable(this.c0.S), r8fVarCreateObjectVariable4, 0, 8);
                            }
                            r8fVar = r8fVarCreateObjectVariable4;
                            r8fVar2 = r8fVarCreateObjectVariable3;
                        } else {
                            r8fVar = r8fVarCreateObjectVariable4;
                            r8fVar2 = r8fVarCreateObjectVariable3;
                        }
                    }
                    if (z) {
                        ?? r17 = this;
                        mdhVar = r17.f;
                        if (mdhVar != null) {
                            pz3Var = mdhVar.h;
                            if (!pz3Var.j && mdhVar.i.j) {
                                yt8Var = yt8Var;
                                r8fVar5 = r8fVar5;
                                yt8Var.addEquality(r8fVar5, pz3Var.g);
                                r8fVar4 = r8fVar4;
                                yt8Var.addEquality(r8fVar4, r17.f.i.g);
                                r8fVar3 = r8fVar3;
                                yt8Var.addEquality(r8fVar3, r17.f.k.g);
                                iu2 iu2Var6 = r17.c0;
                                if (iu2Var6 == null || z4 || !z3) {
                                    i4 = 8;
                                    i5 = 0;
                                    i6 = 1;
                                } else {
                                    i6 = 1;
                                    if (r17.g[1]) {
                                        i4 = 8;
                                        i5 = 0;
                                        yt8Var.addGreaterThan(yt8Var.createObjectVariable(iu2Var6.T), r8fVar4, 0, 8);
                                    } else {
                                        i4 = 8;
                                        i5 = 0;
                                    }
                                }
                                i7 = i5;
                                r16 = r17;
                            }
                            if (r16.u == 2) {
                                i8 = i5;
                            } else {
                                i8 = i7;
                            }
                            if (i8 == 0 && !r16.q) {
                                ?? r9 = (r16.b0[i6] == bVar2 && (r16 instanceof ju2)) ? i6 : i5;
                                if (r9 != 0) {
                                    i = i5;
                                }
                                iu2 iu2Var7 = r16.c0;
                                r8f r8fVarCreateObjectVariable8 = iu2Var7 != null ? yt8Var.createObjectVariable(iu2Var7.T) : null;
                                iu2 iu2Var8 = r16.c0;
                                r8f r8fVarCreateObjectVariable9 = iu2Var8 != null ? yt8Var.createObjectVariable(iu2Var8.R) : null;
                                if (r16.n0 > 0 || r16.u0 == i4) {
                                    cu2 cu2Var5 = r16.U;
                                    if (cu2Var5.f != null) {
                                        yt8Var.addEquality(r8fVar3, r8fVar5, getBaselineDistance(), i4);
                                        yt8Var.addEquality(r8fVar3, yt8Var.createObjectVariable(r16.U.f), r16.U.getMargin(), i4);
                                        if (z3 != 0) {
                                            yt8Var.addGreaterThan(r8fVarCreateObjectVariable8, yt8Var.createObjectVariable(r16.T), i5, 5);
                                        }
                                        r27 = i5;
                                    } else {
                                        if (r16.u0 == i4) {
                                            yt8Var.addEquality(r8fVar3, r8fVar5, cu2Var5.getMargin(), i4);
                                        } else {
                                            yt8Var.addEquality(r8fVar3, r8fVar5, getBaselineDistance(), i4);
                                        }
                                        r27 = z16;
                                    }
                                } else {
                                    r27 = z16;
                                }
                                boolean z20 = r16.g[i6];
                                b[] bVarArr3 = r16.b0;
                                applyConstraints(yt8Var, false, z3, z2, z20, r8fVarCreateObjectVariable9, r8fVarCreateObjectVariable8, bVarArr3[i6], r9, r16.R, r16.T, r16.i0, i, r16.p0, r16.J[i6], r16.r0, z7, bVarArr3[0] == bVar4, z4, z5, z18, i20, i19, r16.C, r16.D, r16.E, r27);
                            }
                            if (z6) {
                                if (this.H == 1) {
                                    yt8Var.addRatio(r8fVar4, r8fVar5, r8fVar, r8fVar2, this.I, 8);
                                } else {
                                    yt8Var.addRatio(r8fVar, r8fVar2, r8fVar4, r8fVar5, this.I, 8);
                                }
                            }
                            if (this.X.isConnected()) {
                                yt8Var.addCenterPoint(this, this.X.getTarget().getOwner(), (float) Math.toRadians(this.K + 90.0f), this.X.getMargin());
                            }
                            this.p = false;
                            this.q = false;
                        }
                        i4 = 8;
                        i5 = 0;
                        i6 = 1;
                        r15 = r17;
                    } else {
                        i4 = 8;
                        i5 = 0;
                        i6 = 1;
                        r15 = this;
                    }
                    i7 = i6;
                    r16 = r15;
                    if (r16.u == 2) {
                        i8 = i5;
                    } else {
                        i8 = i7;
                    }
                    if (i8 == 0) {
                    }
                    if (z6) {
                        if (this.H == 1) {
                            yt8Var.addRatio(r8fVar4, r8fVar5, r8fVar, r8fVar2, this.I, 8);
                        } else {
                            yt8Var.addRatio(r8fVar, r8fVar2, r8fVar4, r8fVar5, this.I, 8);
                        }
                    }
                    if (this.X.isConnected()) {
                        yt8Var.addCenterPoint(this, this.X.getTarget().getOwner(), (float) Math.toRadians(this.K + 90.0f), this.X.getMargin());
                    }
                    this.p = false;
                    this.q = false;
                }
                i2 = -1;
                if (z6) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                bVar = this.b0[0];
                bVar2 = b.WRAP_CONTENT;
                if (bVar == bVar2) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (z8) {
                    i3 = 0;
                } else {
                    i3 = i16;
                }
                boolean z111 = !this.X.isConnected();
                boolean[] zArr3 = this.a0;
                boolean z112 = zArr3[0];
                boolean z113 = zArr3[1];
                if (this.t != 2) {
                    r8fVar = r8fVarCreateObjectVariable4;
                    r8fVar2 = r8fVarCreateObjectVariable3;
                } else {
                    r8fVar = r8fVarCreateObjectVariable4;
                    r8fVar2 = r8fVarCreateObjectVariable3;
                }
                if (z) {
                    ?? r18 = this;
                    mdhVar = r18.f;
                    if (mdhVar != null) {
                        pz3Var = mdhVar.h;
                        if (!pz3Var.j) {
                        }
                    }
                    i4 = 8;
                    i5 = 0;
                    i6 = 1;
                    r15 = r18;
                } else {
                    i4 = 8;
                    i5 = 0;
                    i6 = 1;
                    r15 = this;
                }
                i7 = i6;
                r16 = r15;
                if (r16.u == 2) {
                    i8 = i5;
                } else {
                    i8 = i7;
                }
                if (i8 == 0) {
                }
                if (z6) {
                    if (this.H == 1) {
                        yt8Var.addRatio(r8fVar4, r8fVar5, r8fVar, r8fVar2, this.I, 8);
                    } else {
                        yt8Var.addRatio(r8fVar, r8fVar2, r8fVar4, r8fVar5, this.I, 8);
                    }
                }
                if (this.X.isConnected()) {
                    yt8Var.addCenterPoint(this, this.X.getTarget().getOwner(), (float) Math.toRadians(this.K + 90.0f), this.X.getMargin());
                }
                this.p = false;
                this.q = false;
            }
            i10 = 3;
            if (bVar3 == bVar4 && i19 == i10) {
                this.H = 0;
                int i28 = (int) (f * i14);
                if (bVar5 != bVar4) {
                    i19 = 4;
                    i20 = i20;
                    i = i17;
                    z6 = false;
                    i16 = i28;
                } else {
                    i16 = i28;
                    i = i17;
                    z6 = true;
                }
            } else {
                if (bVar5 == bVar4 && i20 == i10) {
                    this.H = 1;
                    if (i18 == -1) {
                        this.I = 1.0f / f;
                    }
                    int i29 = (int) (this.I * i12);
                    if (bVar3 != bVar4) {
                        i20 = 4;
                        i = i29;
                        i19 = i19;
                    } else {
                        i = i29;
                        i19 = i19;
                        i20 = i20;
                        i16 = i16;
                    }
                } else {
                    i16 = i16;
                    i = i17;
                }
                z6 = true;
            }
            int[] iArr2 = this.y;
            iArr2[0] = i19;
            iArr2[1] = i20;
            this.h = z6;
            if (z6) {
                int i210 = this.H;
                i2 = -1;
                if (i210 != 0) {
                }
                if (z6) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                bVar = this.b0[0];
                bVar2 = b.WRAP_CONTENT;
                if (bVar == bVar2) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (z8) {
                    i3 = 0;
                } else {
                    i3 = i16;
                }
                boolean z114 = !this.X.isConnected();
                boolean[] zArr4 = this.a0;
                boolean z115 = zArr4[0];
                boolean z116 = zArr4[1];
                if (this.t != 2) {
                    r8fVar = r8fVarCreateObjectVariable4;
                    r8fVar2 = r8fVarCreateObjectVariable3;
                } else {
                    r8fVar = r8fVarCreateObjectVariable4;
                    r8fVar2 = r8fVarCreateObjectVariable3;
                }
                if (z) {
                    ?? r19 = this;
                    mdhVar = r19.f;
                    if (mdhVar != null) {
                        pz3Var = mdhVar.h;
                        if (!pz3Var.j) {
                        }
                    }
                    i4 = 8;
                    i5 = 0;
                    i6 = 1;
                    r15 = r19;
                } else {
                    i4 = 8;
                    i5 = 0;
                    i6 = 1;
                    r15 = this;
                }
                i7 = i6;
                r16 = r15;
                if (r16.u == 2) {
                    i8 = i5;
                } else {
                    i8 = i7;
                }
                if (i8 == 0) {
                }
                if (z6) {
                    if (this.H == 1) {
                        yt8Var.addRatio(r8fVar4, r8fVar5, r8fVar, r8fVar2, this.I, 8);
                    } else {
                        yt8Var.addRatio(r8fVar, r8fVar2, r8fVar4, r8fVar5, this.I, 8);
                    }
                }
                if (this.X.isConnected()) {
                    yt8Var.addCenterPoint(this, this.X.getTarget().getOwner(), (float) Math.toRadians(this.K + 90.0f), this.X.getMargin());
                }
                this.p = false;
                this.q = false;
            }
            i2 = -1;
            if (z6) {
                z7 = false;
            } else {
                z7 = false;
            }
            bVar = this.b0[0];
            bVar2 = b.WRAP_CONTENT;
            if (bVar == bVar2) {
                z8 = false;
            } else {
                z8 = false;
            }
            if (z8) {
                i3 = 0;
            } else {
                i3 = i16;
            }
            boolean z117 = !this.X.isConnected();
            boolean[] zArr5 = this.a0;
            boolean z118 = zArr5[0];
            boolean z119 = zArr5[1];
            if (this.t != 2) {
                r8fVar = r8fVarCreateObjectVariable4;
                r8fVar2 = r8fVarCreateObjectVariable3;
            } else {
                r8fVar = r8fVarCreateObjectVariable4;
                r8fVar2 = r8fVarCreateObjectVariable3;
            }
            if (z) {
                ?? r110 = this;
                mdhVar = r110.f;
                if (mdhVar != null) {
                    pz3Var = mdhVar.h;
                    if (!pz3Var.j) {
                    }
                }
                i4 = 8;
                i5 = 0;
                i6 = 1;
                r15 = r110;
            } else {
                i4 = 8;
                i5 = 0;
                i6 = 1;
                r15 = this;
            }
            i7 = i6;
            r16 = r15;
            if (r16.u == 2) {
                i8 = i5;
            } else {
                i8 = i7;
            }
            if (i8 == 0) {
            }
            if (z6) {
                if (this.H == 1) {
                    yt8Var.addRatio(r8fVar4, r8fVar5, r8fVar, r8fVar2, this.I, 8);
                } else {
                    yt8Var.addRatio(r8fVar, r8fVar2, r8fVar4, r8fVar5, this.I, 8);
                }
            }
            if (this.X.isConnected()) {
                yt8Var.addCenterPoint(this, this.X.getTarget().getOwner(), (float) Math.toRadians(this.K + 90.0f), this.X.getMargin());
            }
            this.p = false;
            this.q = false;
        }
        i19 = i19;
        i20 = i20;
        i = i17;
        z6 = false;
        int[] iArr3 = this.y;
        iArr3[0] = i19;
        iArr3[1] = i20;
        this.h = z6;
        if (z6) {
            int i211 = this.H;
            i2 = -1;
            if (i211 != 0) {
            }
            if (z6) {
                z7 = false;
            } else {
                z7 = false;
            }
            bVar = this.b0[0];
            bVar2 = b.WRAP_CONTENT;
            if (bVar == bVar2) {
                z8 = false;
            } else {
                z8 = false;
            }
            if (z8) {
                i3 = 0;
            } else {
                i3 = i16;
            }
            boolean z1110 = !this.X.isConnected();
            boolean[] zArr6 = this.a0;
            boolean z1111 = zArr6[0];
            boolean z1112 = zArr6[1];
            if (this.t != 2) {
                r8fVar = r8fVarCreateObjectVariable4;
                r8fVar2 = r8fVarCreateObjectVariable3;
            } else {
                r8fVar = r8fVarCreateObjectVariable4;
                r8fVar2 = r8fVarCreateObjectVariable3;
            }
            if (z) {
                ?? r111 = this;
                mdhVar = r111.f;
                if (mdhVar != null) {
                    pz3Var = mdhVar.h;
                    if (!pz3Var.j) {
                    }
                }
                i4 = 8;
                i5 = 0;
                i6 = 1;
                r15 = r111;
            } else {
                i4 = 8;
                i5 = 0;
                i6 = 1;
                r15 = this;
            }
            i7 = i6;
            r16 = r15;
            if (r16.u == 2) {
                i8 = i5;
            } else {
                i8 = i7;
            }
            if (i8 == 0) {
            }
            if (z6) {
                if (this.H == 1) {
                    yt8Var.addRatio(r8fVar4, r8fVar5, r8fVar, r8fVar2, this.I, 8);
                } else {
                    yt8Var.addRatio(r8fVar, r8fVar2, r8fVar4, r8fVar5, this.I, 8);
                }
            }
            if (this.X.isConnected()) {
                yt8Var.addCenterPoint(this, this.X.getTarget().getOwner(), (float) Math.toRadians(this.K + 90.0f), this.X.getMargin());
            }
            this.p = false;
            this.q = false;
        }
        i2 = -1;
        if (z6) {
            z7 = false;
        } else {
            z7 = false;
        }
        bVar = this.b0[0];
        bVar2 = b.WRAP_CONTENT;
        if (bVar == bVar2) {
            z8 = false;
        } else {
            z8 = false;
        }
        if (z8) {
            i3 = 0;
        } else {
            i3 = i16;
        }
        boolean z1113 = !this.X.isConnected();
        boolean[] zArr7 = this.a0;
        boolean z1114 = zArr7[0];
        boolean z1115 = zArr7[1];
        if (this.t != 2) {
            r8fVar = r8fVarCreateObjectVariable4;
            r8fVar2 = r8fVarCreateObjectVariable3;
        } else {
            r8fVar = r8fVarCreateObjectVariable4;
            r8fVar2 = r8fVarCreateObjectVariable3;
        }
        if (z) {
            ?? r112 = this;
            mdhVar = r112.f;
            if (mdhVar != null) {
                pz3Var = mdhVar.h;
                if (!pz3Var.j) {
                }
            }
            i4 = 8;
            i5 = 0;
            i6 = 1;
            r15 = r112;
        } else {
            i4 = 8;
            i5 = 0;
            i6 = 1;
            r15 = this;
        }
        i7 = i6;
        r16 = r15;
        if (r16.u == 2) {
            i8 = i5;
        } else {
            i8 = i7;
        }
        if (i8 == 0) {
        }
        if (z6) {
            if (this.H == 1) {
                yt8Var.addRatio(r8fVar4, r8fVar5, r8fVar, r8fVar2, this.I, 8);
            } else {
                yt8Var.addRatio(r8fVar, r8fVar2, r8fVar4, r8fVar5, this.I, 8);
            }
        }
        if (this.X.isConnected()) {
            yt8Var.addCenterPoint(this, this.X.getTarget().getOwner(), (float) Math.toRadians(this.K + 90.0f), this.X.getMargin());
        }
        this.p = false;
        this.q = false;
    }

    public boolean allowedInBarrier() {
        return this.u0 != 8;
    }

    public int b(int i) {
        if (i == 0) {
            return this.j0;
        }
        if (i == 1) {
            return this.k0;
        }
        return 0;
    }

    public int c() {
        return this.h0 + this.l0;
    }

    public void connect(cu2 cu2Var, cu2 cu2Var2, int i) {
        if (cu2Var.getOwner() == this) {
            connect(cu2Var.getType(), cu2Var2.getOwner(), cu2Var2.getType(), i);
        }
    }

    public void connectCircularConstraint(iu2 iu2Var, float f, int i) {
        cu2.b bVar = cu2.b.CENTER;
        immediateConnect(bVar, iu2Var, bVar, i, 0);
        this.K = f;
    }

    public void copy(iu2 iu2Var, HashMap<iu2, iu2> map) {
        this.t = iu2Var.t;
        this.u = iu2Var.u;
        this.w = iu2Var.w;
        this.x = iu2Var.x;
        int[] iArr = this.y;
        int[] iArr2 = iu2Var.y;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.z = iu2Var.z;
        this.A = iu2Var.A;
        this.C = iu2Var.C;
        this.D = iu2Var.D;
        this.E = iu2Var.E;
        this.F = iu2Var.F;
        this.G = iu2Var.G;
        this.H = iu2Var.H;
        this.I = iu2Var.I;
        int[] iArr3 = iu2Var.J;
        this.J = Arrays.copyOf(iArr3, iArr3.length);
        this.K = iu2Var.K;
        this.L = iu2Var.L;
        this.M = iu2Var.M;
        this.Q.reset();
        this.R.reset();
        this.S.reset();
        this.T.reset();
        this.U.reset();
        this.V.reset();
        this.W.reset();
        this.X.reset();
        this.b0 = (b[]) Arrays.copyOf(this.b0, 2);
        this.c0 = this.c0 == null ? null : map.get(iu2Var.c0);
        this.d0 = iu2Var.d0;
        this.e0 = iu2Var.e0;
        this.f0 = iu2Var.f0;
        this.g0 = iu2Var.g0;
        this.h0 = iu2Var.h0;
        this.i0 = iu2Var.i0;
        this.j0 = iu2Var.j0;
        this.k0 = iu2Var.k0;
        this.l0 = iu2Var.l0;
        this.m0 = iu2Var.m0;
        this.n0 = iu2Var.n0;
        this.o0 = iu2Var.o0;
        this.p0 = iu2Var.p0;
        this.q0 = iu2Var.q0;
        this.r0 = iu2Var.r0;
        this.s0 = iu2Var.s0;
        this.t0 = iu2Var.t0;
        this.u0 = iu2Var.u0;
        this.v0 = iu2Var.v0;
        this.w0 = iu2Var.w0;
        this.x0 = iu2Var.x0;
        this.y0 = iu2Var.y0;
        this.z0 = iu2Var.z0;
        this.A0 = iu2Var.A0;
        this.B0 = iu2Var.B0;
        this.C0 = iu2Var.C0;
        this.D0 = iu2Var.D0;
        this.E0 = iu2Var.E0;
        this.F0 = iu2Var.F0;
        this.G0 = iu2Var.G0;
        this.H0 = iu2Var.H0;
        this.J0 = iu2Var.J0;
        this.K0 = iu2Var.K0;
        this.L0 = iu2Var.L0;
        this.M0 = iu2Var.M0;
        float[] fArr = this.N0;
        float[] fArr2 = iu2Var.N0;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        iu2[] iu2VarArr = this.O0;
        iu2[] iu2VarArr2 = iu2Var.O0;
        iu2VarArr[0] = iu2VarArr2[0];
        iu2VarArr[1] = iu2VarArr2[1];
        iu2[] iu2VarArr3 = this.P0;
        iu2[] iu2VarArr4 = iu2Var.P0;
        iu2VarArr3[0] = iu2VarArr4[0];
        iu2VarArr3[1] = iu2VarArr4[1];
        iu2 iu2Var2 = iu2Var.Q0;
        this.Q0 = iu2Var2 == null ? null : map.get(iu2Var2);
        iu2 iu2Var3 = iu2Var.R0;
        this.R0 = iu2Var3 != null ? map.get(iu2Var3) : null;
    }

    public void createObjectVariables(yt8 yt8Var) {
        yt8Var.createObjectVariable(this.Q);
        yt8Var.createObjectVariable(this.R);
        yt8Var.createObjectVariable(this.S);
        yt8Var.createObjectVariable(this.T);
        if (this.n0 > 0) {
            yt8Var.createObjectVariable(this.U);
        }
    }

    public int d() {
        return this.i0 + this.m0;
    }

    public void e(int i, boolean z) {
        this.a0[i] = z;
    }

    public void ensureMeasureRequested() {
        this.i = true;
    }

    public void ensureWidgetRuns() {
        if (this.e == null) {
            this.e = new a97(this);
        }
        if (this.f == null) {
            this.f = new mdh(this);
        }
    }

    public void f(int i, int i2) {
        if (i2 == 0) {
            this.j0 = i;
        } else if (i2 == 1) {
            this.k0 = i;
        }
    }

    public cu2 getAnchor(cu2.b bVar) {
        switch (a.a[bVar.ordinal()]) {
            case 1:
                return this.Q;
            case 2:
                return this.R;
            case 3:
                return this.S;
            case 4:
                return this.T;
            case 5:
                return this.U;
            case 6:
                return this.X;
            case 7:
                return this.V;
            case 8:
                return this.W;
            case 9:
                return null;
            default:
                throw new AssertionError(bVar.name());
        }
    }

    public ArrayList<cu2> getAnchors() {
        return this.Z;
    }

    public int getBaselineDistance() {
        return this.n0;
    }

    public float getBiasPercent(int i) {
        if (i == 0) {
            return this.q0;
        }
        if (i == 1) {
            return this.r0;
        }
        return -1.0f;
    }

    public int getBottom() {
        return getY() + this.e0;
    }

    public Object getCompanionWidget() {
        return this.s0;
    }

    public int getContainerItemSkip() {
        return this.t0;
    }

    public String getDebugName() {
        return this.w0;
    }

    public b getDimensionBehaviour(int i) {
        if (i == 0) {
            return getHorizontalDimensionBehaviour();
        }
        if (i == 1) {
            return getVerticalDimensionBehaviour();
        }
        return null;
    }

    public float getDimensionRatio() {
        return this.f0;
    }

    public int getDimensionRatioSide() {
        return this.g0;
    }

    public boolean getHasBaseline() {
        return this.L;
    }

    public int getHeight() {
        if (this.u0 == 8) {
            return 0;
        }
        return this.e0;
    }

    public float getHorizontalBiasPercent() {
        return this.q0;
    }

    public iu2 getHorizontalChainControlWidget() {
        if (!isInHorizontalChain()) {
            return null;
        }
        iu2 iu2Var = this;
        iu2 iu2Var2 = null;
        while (iu2Var2 == null && iu2Var != null) {
            cu2 anchor = iu2Var.getAnchor(cu2.b.LEFT);
            cu2 target = anchor == null ? null : anchor.getTarget();
            iu2 owner = target == null ? null : target.getOwner();
            if (owner == getParent()) {
                return iu2Var;
            }
            cu2 target2 = owner == null ? null : owner.getAnchor(cu2.b.RIGHT).getTarget();
            if (target2 == null || target2.getOwner() == iu2Var) {
                iu2Var = owner;
            } else {
                iu2Var2 = iu2Var;
            }
        }
        return iu2Var2;
    }

    public int getHorizontalChainStyle() {
        return this.J0;
    }

    public b getHorizontalDimensionBehaviour() {
        return this.b0[0];
    }

    public int getHorizontalMargin() {
        cu2 cu2Var = this.Q;
        int i = cu2Var != null ? cu2Var.g : 0;
        cu2 cu2Var2 = this.S;
        return cu2Var2 != null ? i + cu2Var2.g : i;
    }

    public int getLastHorizontalMeasureSpec() {
        return this.O;
    }

    public int getLastVerticalMeasureSpec() {
        return this.P;
    }

    public int getLeft() {
        return getX();
    }

    public int getLength(int i) {
        if (i == 0) {
            return getWidth();
        }
        if (i == 1) {
            return getHeight();
        }
        return 0;
    }

    public int getMaxHeight() {
        return this.J[1];
    }

    public int getMaxWidth() {
        return this.J[0];
    }

    public int getMinHeight() {
        return this.p0;
    }

    public int getMinWidth() {
        return this.o0;
    }

    public iu2 getNextChainMember(int i) {
        cu2 cu2Var;
        cu2 cu2Var2;
        if (i != 0) {
            if (i == 1 && (cu2Var2 = (cu2Var = this.T).f) != null && cu2Var2.f == cu2Var) {
                return cu2Var2.d;
            }
            return null;
        }
        cu2 cu2Var3 = this.S;
        cu2 cu2Var4 = cu2Var3.f;
        if (cu2Var4 == null || cu2Var4.f != cu2Var3) {
            return null;
        }
        return cu2Var4.d;
    }

    public int getOptimizerWrapHeight() {
        int iMax;
        int i = this.e0;
        if (this.b0[1] != b.MATCH_CONSTRAINT) {
            return i;
        }
        if (this.x == 1) {
            iMax = Math.max(this.C, i);
        } else {
            iMax = this.C;
            if (iMax > 0) {
                this.e0 = iMax;
            } else {
                iMax = 0;
            }
        }
        int i2 = this.D;
        return (i2 <= 0 || i2 >= iMax) ? iMax : i2;
    }

    public int getOptimizerWrapWidth() {
        int iMax;
        int i = this.d0;
        if (this.b0[0] != b.MATCH_CONSTRAINT) {
            return i;
        }
        if (this.w == 1) {
            iMax = Math.max(this.z, i);
        } else {
            iMax = this.z;
            if (iMax > 0) {
                this.d0 = iMax;
            } else {
                iMax = 0;
            }
        }
        int i2 = this.A;
        return (i2 <= 0 || i2 >= iMax) ? iMax : i2;
    }

    public iu2 getParent() {
        return this.c0;
    }

    public iu2 getPreviousChainMember(int i) {
        cu2 cu2Var;
        cu2 cu2Var2;
        if (i != 0) {
            if (i == 1 && (cu2Var2 = (cu2Var = this.R).f) != null && cu2Var2.f == cu2Var) {
                return cu2Var2.d;
            }
            return null;
        }
        cu2 cu2Var3 = this.Q;
        cu2 cu2Var4 = cu2Var3.f;
        if (cu2Var4 == null || cu2Var4.f != cu2Var3) {
            return null;
        }
        return cu2Var4.d;
    }

    public int getRight() {
        return getX() + this.d0;
    }

    public nrh getRun(int i) {
        if (i == 0) {
            return this.e;
        }
        if (i == 1) {
            return this.f;
        }
        return null;
    }

    public void getSceneString(StringBuilder sb) {
        sb.append(ou6.a.d + this.o + ":{\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("    actualWidth:");
        sb2.append(this.d0);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.e0);
        sb.append("\n");
        sb.append("    actualLeft:" + this.h0);
        sb.append("\n");
        sb.append("    actualTop:" + this.i0);
        sb.append("\n");
        getSceneString(sb, itg.m0, this.Q);
        getSceneString(sb, "top", this.R);
        getSceneString(sb, itg.o0, this.S);
        getSceneString(sb, "bottom", this.T);
        getSceneString(sb, "baseline", this.U);
        getSceneString(sb, "centerX", this.V);
        getSceneString(sb, "centerY", this.W);
        getSceneString(sb, "    width", this.d0, this.o0, this.J[0], this.l, this.z, this.w, this.B, this.N0[0]);
        getSceneString(sb, "    height", this.e0, this.p0, this.J[1], this.m, this.C, this.x, this.E, this.N0[1]);
        serializeDimensionRatio(sb, "    dimensionRatio", this.f0, this.g0);
        serializeAttribute(sb, "    horizontalBias", this.q0, z1);
        serializeAttribute(sb, "    verticalBias", this.r0, z1);
        serializeAttribute(sb, "    horizontalChainStyle", this.J0, 0);
        serializeAttribute(sb, "    verticalChainStyle", this.K0, 0);
        sb.append("  }");
    }

    public int getTop() {
        return getY();
    }

    public String getType() {
        return this.x0;
    }

    public float getVerticalBiasPercent() {
        return this.r0;
    }

    public iu2 getVerticalChainControlWidget() {
        if (!isInVerticalChain()) {
            return null;
        }
        iu2 iu2Var = this;
        iu2 iu2Var2 = null;
        while (iu2Var2 == null && iu2Var != null) {
            cu2 anchor = iu2Var.getAnchor(cu2.b.TOP);
            cu2 target = anchor == null ? null : anchor.getTarget();
            iu2 owner = target == null ? null : target.getOwner();
            if (owner == getParent()) {
                return iu2Var;
            }
            cu2 target2 = owner == null ? null : owner.getAnchor(cu2.b.BOTTOM).getTarget();
            if (target2 == null || target2.getOwner() == iu2Var) {
                iu2Var = owner;
            } else {
                iu2Var2 = iu2Var;
            }
        }
        return iu2Var2;
    }

    public int getVerticalChainStyle() {
        return this.K0;
    }

    public b getVerticalDimensionBehaviour() {
        return this.b0[1];
    }

    public int getVerticalMargin() {
        int i = this.Q != null ? this.R.g : 0;
        return this.S != null ? i + this.T.g : i;
    }

    public int getVisibility() {
        return this.u0;
    }

    public int getWidth() {
        if (this.u0 == 8) {
            return 0;
        }
        return this.d0;
    }

    public int getWrapBehaviorInParent() {
        return this.v;
    }

    public int getX() {
        iu2 iu2Var = this.c0;
        return (iu2Var == null || !(iu2Var instanceof ju2)) ? this.h0 : ((ju2) iu2Var).I1 + this.h0;
    }

    public int getY() {
        iu2 iu2Var = this.c0;
        return (iu2Var == null || !(iu2Var instanceof ju2)) ? this.i0 : ((ju2) iu2Var).J1 + this.i0;
    }

    public boolean hasBaseline() {
        return this.L;
    }

    public boolean hasDanglingDimension(int i) {
        if (i == 0) {
            return (this.Q.f != null ? 1 : 0) + (this.S.f != null ? 1 : 0) < 2;
        }
        return ((this.R.f != null ? 1 : 0) + (this.T.f != null ? 1 : 0)) + (this.U.f != null ? 1 : 0) < 2;
    }

    public boolean hasDependencies() {
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            if (this.Z.get(i).hasDependents()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasDimensionOverride() {
        return (this.l == -1 && this.m == -1) ? false : true;
    }

    public boolean hasResolvedTargets(int i, int i2) {
        cu2 cu2Var;
        cu2 cu2Var2;
        if (i == 0) {
            cu2 cu2Var3 = this.Q.f;
            return cu2Var3 != null && cu2Var3.hasFinalValue() && (cu2Var2 = this.S.f) != null && cu2Var2.hasFinalValue() && (this.S.f.getFinalValue() - this.S.getMargin()) - (this.Q.f.getFinalValue() + this.Q.getMargin()) >= i2;
        }
        cu2 cu2Var4 = this.R.f;
        return cu2Var4 != null && cu2Var4.hasFinalValue() && (cu2Var = this.T.f) != null && cu2Var.hasFinalValue() && (this.T.f.getFinalValue() - this.T.getMargin()) - (this.R.f.getFinalValue() + this.R.getMargin()) >= i2;
        return false;
    }

    public void immediateConnect(cu2.b bVar, iu2 iu2Var, cu2.b bVar2, int i, int i2) {
        getAnchor(bVar).connect(iu2Var.getAnchor(bVar2), i, i2, true);
    }

    public boolean isAnimated() {
        return this.v0;
    }

    public boolean isHeightWrapContent() {
        return this.G;
    }

    public boolean isHorizontalSolvingPassDone() {
        return this.r;
    }

    public boolean isInBarrier(int i) {
        return this.a0[i];
    }

    public boolean isInHorizontalChain() {
        cu2 cu2Var = this.Q;
        cu2 cu2Var2 = cu2Var.f;
        if (cu2Var2 != null && cu2Var2.f == cu2Var) {
            return true;
        }
        cu2 cu2Var3 = this.S;
        cu2 cu2Var4 = cu2Var3.f;
        return cu2Var4 != null && cu2Var4.f == cu2Var3;
    }

    public boolean isInPlaceholder() {
        return this.M;
    }

    public boolean isInVerticalChain() {
        cu2 cu2Var = this.R;
        cu2 cu2Var2 = cu2Var.f;
        if (cu2Var2 != null && cu2Var2.f == cu2Var) {
            return true;
        }
        cu2 cu2Var3 = this.T;
        cu2 cu2Var4 = cu2Var3.f;
        return cu2Var4 != null && cu2Var4.f == cu2Var3;
    }

    public boolean isInVirtualLayout() {
        return this.N;
    }

    public boolean isMeasureRequested() {
        return this.i && this.u0 != 8;
    }

    public boolean isResolvedHorizontally() {
        return this.p || (this.Q.hasFinalValue() && this.S.hasFinalValue());
    }

    public boolean isResolvedVertically() {
        return this.q || (this.R.hasFinalValue() && this.T.hasFinalValue());
    }

    public boolean isRoot() {
        return this.c0 == null;
    }

    public boolean isSpreadHeight() {
        return this.x == 0 && this.f0 == 0.0f && this.C == 0 && this.D == 0 && this.b0[1] == b.MATCH_CONSTRAINT;
    }

    public boolean isSpreadWidth() {
        return this.w == 0 && this.f0 == 0.0f && this.z == 0 && this.A == 0 && this.b0[0] == b.MATCH_CONSTRAINT;
    }

    public boolean isVerticalSolvingPassDone() {
        return this.s;
    }

    public boolean isWidthWrapContent() {
        return this.F;
    }

    public void markHorizontalSolvingPassDone() {
        this.r = true;
    }

    public void markVerticalSolvingPassDone() {
        this.s = true;
    }

    public boolean oppositeDimensionDependsOn(int i) {
        char c = i == 0 ? (char) 1 : (char) 0;
        b[] bVarArr = this.b0;
        b bVar = bVarArr[i];
        b bVar2 = bVarArr[c];
        b bVar3 = b.MATCH_CONSTRAINT;
        return bVar == bVar3 && bVar2 == bVar3;
    }

    public boolean oppositeDimensionsTied() {
        b[] bVarArr = this.b0;
        b bVar = bVarArr[0];
        b bVar2 = b.MATCH_CONSTRAINT;
        return bVar == bVar2 && bVarArr[1] == bVar2;
    }

    public void reset() {
        this.Q.reset();
        this.R.reset();
        this.S.reset();
        this.T.reset();
        this.U.reset();
        this.V.reset();
        this.W.reset();
        this.X.reset();
        this.c0 = null;
        this.K = 0.0f;
        this.d0 = 0;
        this.e0 = 0;
        this.f0 = 0.0f;
        this.g0 = -1;
        this.h0 = 0;
        this.i0 = 0;
        this.l0 = 0;
        this.m0 = 0;
        this.n0 = 0;
        this.o0 = 0;
        this.p0 = 0;
        float f = z1;
        this.q0 = f;
        this.r0 = f;
        b[] bVarArr = this.b0;
        b bVar = b.FIXED;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        this.s0 = null;
        this.t0 = 0;
        this.u0 = 0;
        this.x0 = null;
        this.G0 = false;
        this.H0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.L0 = false;
        this.M0 = false;
        float[] fArr = this.N0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.t = -1;
        this.u = -1;
        int[] iArr = this.J;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.w = 0;
        this.x = 0;
        this.B = 1.0f;
        this.E = 1.0f;
        this.A = Integer.MAX_VALUE;
        this.D = Integer.MAX_VALUE;
        this.z = 0;
        this.C = 0;
        this.h = false;
        this.H = -1;
        this.I = 1.0f;
        this.I0 = false;
        boolean[] zArr = this.g;
        zArr[0] = true;
        zArr[1] = true;
        this.N = false;
        boolean[] zArr2 = this.a0;
        zArr2[0] = false;
        zArr2[1] = false;
        this.i = true;
        int[] iArr2 = this.y;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.l = -1;
        this.m = -1;
    }

    public void resetAllConstraints() {
        resetAnchors();
        setVerticalBiasPercent(z1);
        setHorizontalBiasPercent(z1);
    }

    public void resetAnchor(cu2 cu2Var) {
        if (getParent() != null && (getParent() instanceof ju2) && ((ju2) getParent()).handlesInternalConstraints()) {
            return;
        }
        cu2 anchor = getAnchor(cu2.b.LEFT);
        cu2 anchor2 = getAnchor(cu2.b.RIGHT);
        cu2 anchor3 = getAnchor(cu2.b.TOP);
        cu2 anchor4 = getAnchor(cu2.b.BOTTOM);
        cu2 anchor5 = getAnchor(cu2.b.CENTER);
        cu2 anchor6 = getAnchor(cu2.b.CENTER_X);
        cu2 anchor7 = getAnchor(cu2.b.CENTER_Y);
        if (cu2Var == anchor5) {
            if (anchor.isConnected() && anchor2.isConnected() && anchor.getTarget() == anchor2.getTarget()) {
                anchor.reset();
                anchor2.reset();
            }
            if (anchor3.isConnected() && anchor4.isConnected() && anchor3.getTarget() == anchor4.getTarget()) {
                anchor3.reset();
                anchor4.reset();
            }
            this.q0 = 0.5f;
            this.r0 = 0.5f;
        } else if (cu2Var == anchor6) {
            if (anchor.isConnected() && anchor2.isConnected() && anchor.getTarget().getOwner() == anchor2.getTarget().getOwner()) {
                anchor.reset();
                anchor2.reset();
            }
            this.q0 = 0.5f;
        } else if (cu2Var == anchor7) {
            if (anchor3.isConnected() && anchor4.isConnected() && anchor3.getTarget().getOwner() == anchor4.getTarget().getOwner()) {
                anchor3.reset();
                anchor4.reset();
            }
            this.r0 = 0.5f;
        } else if (cu2Var == anchor || cu2Var == anchor2) {
            if (anchor.isConnected() && anchor.getTarget() == anchor2.getTarget()) {
                anchor5.reset();
            }
        } else if ((cu2Var == anchor3 || cu2Var == anchor4) && anchor3.isConnected() && anchor3.getTarget() == anchor4.getTarget()) {
            anchor5.reset();
        }
        cu2Var.reset();
    }

    public void resetAnchors() {
        iu2 parent = getParent();
        if (parent != null && (parent instanceof ju2) && ((ju2) getParent()).handlesInternalConstraints()) {
            return;
        }
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            this.Z.get(i).reset();
        }
    }

    public void resetFinalResolution() {
        this.p = false;
        this.q = false;
        this.r = false;
        this.s = false;
        int size = this.Z.size();
        for (int i = 0; i < size; i++) {
            this.Z.get(i).resetFinalResolution();
        }
    }

    public void resetSolverVariables(bk1 bk1Var) {
        this.Q.resetSolverVariable(bk1Var);
        this.R.resetSolverVariable(bk1Var);
        this.S.resetSolverVariable(bk1Var);
        this.T.resetSolverVariable(bk1Var);
        this.U.resetSolverVariable(bk1Var);
        this.X.resetSolverVariable(bk1Var);
        this.V.resetSolverVariable(bk1Var);
        this.W.resetSolverVariable(bk1Var);
    }

    public void resetSolvingPassFlag() {
        this.r = false;
        this.s = false;
    }

    public StringBuilder serialize(StringBuilder sb) {
        sb.append("{\n");
        serializeAnchor(sb, itg.m0, this.Q);
        serializeAnchor(sb, "top", this.R);
        serializeAnchor(sb, itg.o0, this.S);
        serializeAnchor(sb, "bottom", this.T);
        serializeAnchor(sb, "baseline", this.U);
        serializeAnchor(sb, "centerX", this.V);
        serializeAnchor(sb, "centerY", this.W);
        serializeCircle(sb, this.X, this.K);
        serializeSize(sb, StreamInformation.KEY_WIDTH, this.d0, this.o0, this.J[0], this.l, this.z, this.w, this.B, this.N0[0]);
        serializeSize(sb, StreamInformation.KEY_HEIGHT, this.e0, this.p0, this.J[1], this.m, this.C, this.x, this.E, this.N0[1]);
        serializeDimensionRatio(sb, "dimensionRatio", this.f0, this.g0);
        serializeAttribute(sb, "horizontalBias", this.q0, z1);
        serializeAttribute(sb, "verticalBias", this.r0, z1);
        sb.append("}\n");
        return sb;
    }

    public void setAnimated(boolean z) {
        this.v0 = z;
    }

    public void setBaselineDistance(int i) {
        this.n0 = i;
        this.L = i > 0;
    }

    public void setCompanionWidget(Object obj) {
        this.s0 = obj;
    }

    public void setContainerItemSkip(int i) {
        if (i >= 0) {
            this.t0 = i;
        } else {
            this.t0 = 0;
        }
    }

    public void setDebugName(String str) {
        this.w0 = str;
    }

    public void setDebugSolverName(yt8 yt8Var, String str) {
        this.w0 = str;
        r8f r8fVarCreateObjectVariable = yt8Var.createObjectVariable(this.Q);
        r8f r8fVarCreateObjectVariable2 = yt8Var.createObjectVariable(this.R);
        r8f r8fVarCreateObjectVariable3 = yt8Var.createObjectVariable(this.S);
        r8f r8fVarCreateObjectVariable4 = yt8Var.createObjectVariable(this.T);
        r8fVarCreateObjectVariable.setName(str + ".left");
        r8fVarCreateObjectVariable2.setName(str + ".top");
        r8fVarCreateObjectVariable3.setName(str + ".right");
        r8fVarCreateObjectVariable4.setName(str + ".bottom");
        yt8Var.createObjectVariable(this.U).setName(str + ".baseline");
    }

    public void setDimension(int i, int i2) {
        this.d0 = i;
        int i3 = this.o0;
        if (i < i3) {
            this.d0 = i3;
        }
        this.e0 = i2;
        int i4 = this.p0;
        if (i2 < i4) {
            this.e0 = i4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[PHI: r0
      0x0086: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:46:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please report as a decompilation issue!!! */
    public void setDimensionRatio(String str) {
        float fAbs;
        int i = 0;
        if (str == null || str.length() == 0) {
            this.f0 = 0.0f;
            return;
        }
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i2 = 0;
        int i3 = -1;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (!strSubstring.equalsIgnoreCase(b15.T4)) {
                i2 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
            }
            i3 = i2;
            i2 = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        try {
            if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                String strSubstring2 = str.substring(i2);
                if (strSubstring2.length() > 0) {
                    fAbs = Float.parseFloat(strSubstring2);
                } else {
                    fAbs = i;
                }
            } else {
                String strSubstring3 = str.substring(i2, iIndexOf2);
                String strSubstring4 = str.substring(iIndexOf2 + 1);
                if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                    fAbs = i;
                } else {
                    float f = Float.parseFloat(strSubstring3);
                    float f2 = Float.parseFloat(strSubstring4);
                    if (f <= 0.0f || f2 <= 0.0f) {
                        fAbs = i;
                    } else {
                        fAbs = i3 == 1 ? Math.abs(f2 / f) : Math.abs(f / f2);
                    }
                }
            }
        } catch (NumberFormatException unused) {
        }
        i = (fAbs > i ? 1 : (fAbs == i ? 0 : -1));
        if (i > 0) {
            this.f0 = fAbs;
            this.g0 = i3;
        }
    }

    public void setFinalBaseline(int i) {
        if (this.L) {
            int i2 = i - this.n0;
            int i3 = this.e0 + i2;
            this.i0 = i2;
            this.R.setFinalValue(i2);
            this.T.setFinalValue(i3);
            this.U.setFinalValue(i);
            this.q = true;
        }
    }

    public void setFinalFrame(int i, int i2, int i3, int i4, int i5, int i6) {
        setFrame(i, i2, i3, i4);
        setBaselineDistance(i5);
        if (i6 == 0) {
            this.p = true;
            this.q = false;
        } else if (i6 == 1) {
            this.p = false;
            this.q = true;
        } else if (i6 == 2) {
            this.p = true;
            this.q = true;
        } else {
            this.p = false;
            this.q = false;
        }
    }

    public void setFinalHorizontal(int i, int i2) {
        if (this.p) {
            return;
        }
        this.Q.setFinalValue(i);
        this.S.setFinalValue(i2);
        this.h0 = i;
        this.d0 = i2 - i;
        this.p = true;
    }

    public void setFinalLeft(int i) {
        this.Q.setFinalValue(i);
        this.h0 = i;
    }

    public void setFinalTop(int i) {
        this.R.setFinalValue(i);
        this.i0 = i;
    }

    public void setFinalVertical(int i, int i2) {
        if (this.q) {
            return;
        }
        this.R.setFinalValue(i);
        this.T.setFinalValue(i2);
        this.i0 = i;
        this.e0 = i2 - i;
        if (this.L) {
            this.U.setFinalValue(i + this.n0);
        }
        this.q = true;
    }

    public void setFrame(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        this.h0 = i;
        this.i0 = i2;
        if (this.u0 == 8) {
            this.d0 = 0;
            this.e0 = 0;
            return;
        }
        b[] bVarArr = this.b0;
        b bVar = bVarArr[0];
        b bVar2 = b.FIXED;
        if (bVar == bVar2 && i7 < (i6 = this.d0)) {
            i7 = i6;
        }
        if (bVarArr[1] == bVar2 && i8 < (i5 = this.e0)) {
            i8 = i5;
        }
        this.d0 = i7;
        this.e0 = i8;
        int i9 = this.p0;
        if (i8 < i9) {
            this.e0 = i9;
        }
        int i10 = this.o0;
        if (i7 < i10) {
            this.d0 = i10;
        }
        int i11 = this.A;
        if (i11 > 0 && bVar == b.MATCH_CONSTRAINT) {
            this.d0 = Math.min(this.d0, i11);
        }
        int i12 = this.D;
        if (i12 > 0 && this.b0[1] == b.MATCH_CONSTRAINT) {
            this.e0 = Math.min(this.e0, i12);
        }
        int i13 = this.d0;
        if (i7 != i13) {
            this.l = i13;
        }
        int i14 = this.e0;
        if (i8 != i14) {
            this.m = i14;
        }
    }

    public void setGoneMargin(cu2.b bVar, int i) {
        int i2 = a.a[bVar.ordinal()];
        if (i2 == 1) {
            this.Q.h = i;
            return;
        }
        if (i2 == 2) {
            this.R.h = i;
            return;
        }
        if (i2 == 3) {
            this.S.h = i;
        } else if (i2 == 4) {
            this.T.h = i;
        } else {
            if (i2 != 5) {
                return;
            }
            this.U.h = i;
        }
    }

    public void setHasBaseline(boolean z) {
        this.L = z;
    }

    public void setHeight(int i) {
        this.e0 = i;
        int i2 = this.p0;
        if (i < i2) {
            this.e0 = i2;
        }
    }

    public void setHeightWrapContent(boolean z) {
        this.G = z;
    }

    public void setHorizontalBiasPercent(float f) {
        this.q0 = f;
    }

    public void setHorizontalChainStyle(int i) {
        this.J0 = i;
    }

    public void setHorizontalDimension(int i, int i2) {
        this.h0 = i;
        int i3 = i2 - i;
        this.d0 = i3;
        int i4 = this.o0;
        if (i3 < i4) {
            this.d0 = i4;
        }
    }

    public void setHorizontalDimensionBehaviour(b bVar) {
        this.b0[0] = bVar;
    }

    public void setHorizontalMatchStyle(int i, int i2, int i3, float f) {
        this.w = i;
        this.z = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.A = i3;
        this.B = f;
        if (f <= 0.0f || f >= 1.0f || i != 0) {
            return;
        }
        this.w = 2;
    }

    public void setHorizontalWeight(float f) {
        this.N0[0] = f;
    }

    public void setInPlaceholder(boolean z) {
        this.M = z;
    }

    public void setInVirtualLayout(boolean z) {
        this.N = z;
    }

    public void setLastMeasureSpec(int i, int i2) {
        this.O = i;
        this.P = i2;
        setMeasureRequested(false);
    }

    public void setLength(int i, int i2) {
        if (i2 == 0) {
            setWidth(i);
        } else if (i2 == 1) {
            setHeight(i);
        }
    }

    public void setMaxHeight(int i) {
        this.J[1] = i;
    }

    public void setMaxWidth(int i) {
        this.J[0] = i;
    }

    public void setMeasureRequested(boolean z) {
        this.i = z;
    }

    public void setMinHeight(int i) {
        if (i < 0) {
            this.p0 = 0;
        } else {
            this.p0 = i;
        }
    }

    public void setMinWidth(int i) {
        if (i < 0) {
            this.o0 = 0;
        } else {
            this.o0 = i;
        }
    }

    public void setOffset(int i, int i2) {
        this.l0 = i;
        this.m0 = i2;
    }

    public void setOrigin(int i, int i2) {
        this.h0 = i;
        this.i0 = i2;
    }

    public void setParent(iu2 iu2Var) {
        this.c0 = iu2Var;
    }

    public void setType(String str) {
        this.x0 = str;
    }

    public void setVerticalBiasPercent(float f) {
        this.r0 = f;
    }

    public void setVerticalChainStyle(int i) {
        this.K0 = i;
    }

    public void setVerticalDimension(int i, int i2) {
        this.i0 = i;
        int i3 = i2 - i;
        this.e0 = i3;
        int i4 = this.p0;
        if (i3 < i4) {
            this.e0 = i4;
        }
    }

    public void setVerticalDimensionBehaviour(b bVar) {
        this.b0[1] = bVar;
    }

    public void setVerticalMatchStyle(int i, int i2, int i3, float f) {
        this.x = i;
        this.C = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.D = i3;
        this.E = f;
        if (f <= 0.0f || f >= 1.0f || i != 0) {
            return;
        }
        this.x = 2;
    }

    public void setVerticalWeight(float f) {
        this.N0[1] = f;
    }

    public void setVisibility(int i) {
        this.u0 = i;
    }

    public void setWidth(int i) {
        this.d0 = i;
        int i2 = this.o0;
        if (i < i2) {
            this.d0 = i2;
        }
    }

    public void setWidthWrapContent(boolean z) {
        this.F = z;
    }

    public void setWrapBehaviorInParent(int i) {
        if (i < 0 || i > 3) {
            return;
        }
        this.v = i;
    }

    public void setX(int i) {
        this.h0 = i;
    }

    public void setY(int i) {
        this.i0 = i;
    }

    public void setupDimensionRatio(boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.H == -1) {
            if (z3 && !z4) {
                this.H = 0;
            } else if (!z3 && z4) {
                this.H = 1;
                if (this.g0 == -1) {
                    this.I = 1.0f / this.I;
                }
            }
        }
        if (this.H == 0 && (!this.R.isConnected() || !this.T.isConnected())) {
            this.H = 1;
        } else if (this.H == 1 && (!this.Q.isConnected() || !this.S.isConnected())) {
            this.H = 0;
        }
        if (this.H == -1 && (!this.R.isConnected() || !this.T.isConnected() || !this.Q.isConnected() || !this.S.isConnected())) {
            if (this.R.isConnected() && this.T.isConnected()) {
                this.H = 0;
            } else if (this.Q.isConnected() && this.S.isConnected()) {
                this.I = 1.0f / this.I;
                this.H = 1;
            }
        }
        if (this.H == -1) {
            int i = this.z;
            if (i > 0 && this.C == 0) {
                this.H = 0;
            } else {
                if (i != 0 || this.C <= 0) {
                    return;
                }
                this.I = 1.0f / this.I;
                this.H = 1;
            }
        }
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.x0 != null) {
            str = "type: " + this.x0 + f.z;
        } else {
            str = "";
        }
        sb.append(str);
        if (this.w0 != null) {
            str2 = "id: " + this.w0 + f.z;
        }
        sb.append(str2);
        sb.append(wja.c);
        sb.append(this.h0);
        sb.append(", ");
        sb.append(this.i0);
        sb.append(") - (");
        sb.append(this.d0);
        sb.append(" x ");
        sb.append(this.e0);
        sb.append(wja.d);
        return sb.toString();
    }

    public void updateFromRuns(boolean z, boolean z2) {
        int i;
        int i2;
        boolean zIsResolved = z & this.e.isResolved();
        boolean zIsResolved2 = z2 & this.f.isResolved();
        a97 a97Var = this.e;
        int i3 = a97Var.h.g;
        mdh mdhVar = this.f;
        int i4 = mdhVar.h.g;
        int i5 = a97Var.i.g;
        int i6 = mdhVar.i.g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i3 = 0;
            i6 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (zIsResolved) {
            this.h0 = i3;
        }
        if (zIsResolved2) {
            this.i0 = i4;
        }
        if (this.u0 == 8) {
            this.d0 = 0;
            this.e0 = 0;
            return;
        }
        if (zIsResolved) {
            if (this.b0[0] == b.FIXED && i8 < (i2 = this.d0)) {
                i8 = i2;
            }
            this.d0 = i8;
            int i10 = this.o0;
            if (i8 < i10) {
                this.d0 = i10;
            }
        }
        if (zIsResolved2) {
            if (this.b0[1] == b.FIXED && i9 < (i = this.e0)) {
                i9 = i;
            }
            this.e0 = i9;
            int i11 = this.p0;
            if (i9 < i11) {
                this.e0 = i11;
            }
        }
    }

    public void updateFromSolver(yt8 yt8Var, boolean z) {
        mdh mdhVar;
        a97 a97Var;
        int objectVariableValue = yt8Var.getObjectVariableValue(this.Q);
        int objectVariableValue2 = yt8Var.getObjectVariableValue(this.R);
        int objectVariableValue3 = yt8Var.getObjectVariableValue(this.S);
        int objectVariableValue4 = yt8Var.getObjectVariableValue(this.T);
        if (z && (a97Var = this.e) != null) {
            pz3 pz3Var = a97Var.h;
            if (pz3Var.j) {
                pz3 pz3Var2 = a97Var.i;
                if (pz3Var2.j) {
                    objectVariableValue = pz3Var.g;
                    objectVariableValue3 = pz3Var2.g;
                }
            }
        }
        if (z && (mdhVar = this.f) != null) {
            pz3 pz3Var3 = mdhVar.h;
            if (pz3Var3.j) {
                pz3 pz3Var4 = mdhVar.i;
                if (pz3Var4.j) {
                    objectVariableValue2 = pz3Var3.g;
                    objectVariableValue4 = pz3Var4.g;
                }
            }
        }
        int i = objectVariableValue4 - objectVariableValue2;
        if (objectVariableValue3 - objectVariableValue < 0 || i < 0 || objectVariableValue == Integer.MIN_VALUE || objectVariableValue == Integer.MAX_VALUE || objectVariableValue2 == Integer.MIN_VALUE || objectVariableValue2 == Integer.MAX_VALUE || objectVariableValue3 == Integer.MIN_VALUE || objectVariableValue3 == Integer.MAX_VALUE || objectVariableValue4 == Integer.MIN_VALUE || objectVariableValue4 == Integer.MAX_VALUE) {
            objectVariableValue = 0;
            objectVariableValue4 = 0;
            objectVariableValue2 = 0;
            objectVariableValue3 = 0;
        }
        setFrame(objectVariableValue, objectVariableValue2, objectVariableValue3, objectVariableValue4);
    }

    public void connect(cu2.b bVar, iu2 iu2Var, cu2.b bVar2) {
        connect(bVar, iu2Var, bVar2, 0);
    }

    public void connect(cu2.b bVar, iu2 iu2Var, cu2.b bVar2, int i) {
        cu2.b bVar3;
        cu2.b bVar4;
        boolean z;
        cu2.b bVar5 = cu2.b.CENTER;
        if (bVar == bVar5) {
            if (bVar2 == bVar5) {
                cu2.b bVar6 = cu2.b.LEFT;
                cu2 anchor = getAnchor(bVar6);
                cu2.b bVar7 = cu2.b.RIGHT;
                cu2 anchor2 = getAnchor(bVar7);
                cu2.b bVar8 = cu2.b.TOP;
                cu2 anchor3 = getAnchor(bVar8);
                cu2.b bVar9 = cu2.b.BOTTOM;
                cu2 anchor4 = getAnchor(bVar9);
                boolean z2 = true;
                if ((anchor == null || !anchor.isConnected()) && (anchor2 == null || !anchor2.isConnected())) {
                    connect(bVar6, iu2Var, bVar6, 0);
                    connect(bVar7, iu2Var, bVar7, 0);
                    z = true;
                } else {
                    z = false;
                }
                if ((anchor3 == null || !anchor3.isConnected()) && (anchor4 == null || !anchor4.isConnected())) {
                    connect(bVar8, iu2Var, bVar8, 0);
                    connect(bVar9, iu2Var, bVar9, 0);
                } else {
                    z2 = false;
                }
                if (z && z2) {
                    getAnchor(bVar5).connect(iu2Var.getAnchor(bVar5), 0);
                    return;
                }
                if (z) {
                    cu2.b bVar10 = cu2.b.CENTER_X;
                    getAnchor(bVar10).connect(iu2Var.getAnchor(bVar10), 0);
                    return;
                } else {
                    if (z2) {
                        cu2.b bVar11 = cu2.b.CENTER_Y;
                        getAnchor(bVar11).connect(iu2Var.getAnchor(bVar11), 0);
                        return;
                    }
                    return;
                }
            }
            cu2.b bVar12 = cu2.b.LEFT;
            if (bVar2 != bVar12 && bVar2 != cu2.b.RIGHT) {
                cu2.b bVar13 = cu2.b.TOP;
                if (bVar2 == bVar13 || bVar2 == cu2.b.BOTTOM) {
                    connect(bVar13, iu2Var, bVar2, 0);
                    connect(cu2.b.BOTTOM, iu2Var, bVar2, 0);
                    getAnchor(bVar5).connect(iu2Var.getAnchor(bVar2), 0);
                    return;
                }
                return;
            }
            connect(bVar12, iu2Var, bVar2, 0);
            connect(cu2.b.RIGHT, iu2Var, bVar2, 0);
            getAnchor(bVar5).connect(iu2Var.getAnchor(bVar2), 0);
            return;
        }
        cu2.b bVar14 = cu2.b.CENTER_X;
        if (bVar == bVar14 && (bVar2 == (bVar4 = cu2.b.LEFT) || bVar2 == cu2.b.RIGHT)) {
            cu2 anchor5 = getAnchor(bVar4);
            cu2 anchor6 = iu2Var.getAnchor(bVar2);
            cu2 anchor7 = getAnchor(cu2.b.RIGHT);
            anchor5.connect(anchor6, 0);
            anchor7.connect(anchor6, 0);
            getAnchor(bVar14).connect(anchor6, 0);
            return;
        }
        cu2.b bVar15 = cu2.b.CENTER_Y;
        if (bVar == bVar15 && (bVar2 == (bVar3 = cu2.b.TOP) || bVar2 == cu2.b.BOTTOM)) {
            cu2 anchor8 = iu2Var.getAnchor(bVar2);
            getAnchor(bVar3).connect(anchor8, 0);
            getAnchor(cu2.b.BOTTOM).connect(anchor8, 0);
            getAnchor(bVar15).connect(anchor8, 0);
            return;
        }
        if (bVar == bVar14 && bVar2 == bVar14) {
            cu2.b bVar16 = cu2.b.LEFT;
            getAnchor(bVar16).connect(iu2Var.getAnchor(bVar16), 0);
            cu2.b bVar17 = cu2.b.RIGHT;
            getAnchor(bVar17).connect(iu2Var.getAnchor(bVar17), 0);
            getAnchor(bVar14).connect(iu2Var.getAnchor(bVar2), 0);
            return;
        }
        if (bVar == bVar15 && bVar2 == bVar15) {
            cu2.b bVar18 = cu2.b.TOP;
            getAnchor(bVar18).connect(iu2Var.getAnchor(bVar18), 0);
            cu2.b bVar19 = cu2.b.BOTTOM;
            getAnchor(bVar19).connect(iu2Var.getAnchor(bVar19), 0);
            getAnchor(bVar15).connect(iu2Var.getAnchor(bVar2), 0);
            return;
        }
        cu2 anchor9 = getAnchor(bVar);
        cu2 anchor10 = iu2Var.getAnchor(bVar2);
        if (anchor9.isValidConnection(anchor10)) {
            cu2.b bVar20 = cu2.b.BASELINE;
            if (bVar == bVar20) {
                cu2 anchor11 = getAnchor(cu2.b.TOP);
                cu2 anchor12 = getAnchor(cu2.b.BOTTOM);
                if (anchor11 != null) {
                    anchor11.reset();
                }
                if (anchor12 != null) {
                    anchor12.reset();
                }
            } else if (bVar != cu2.b.TOP && bVar != cu2.b.BOTTOM) {
                if (bVar == cu2.b.LEFT || bVar == cu2.b.RIGHT) {
                    cu2 anchor13 = getAnchor(bVar5);
                    if (anchor13.getTarget() != anchor10) {
                        anchor13.reset();
                    }
                    cu2 opposite = getAnchor(bVar).getOpposite();
                    cu2 anchor14 = getAnchor(bVar14);
                    if (anchor14.isConnected()) {
                        opposite.reset();
                        anchor14.reset();
                    }
                }
            } else {
                cu2 anchor15 = getAnchor(bVar20);
                if (anchor15 != null) {
                    anchor15.reset();
                }
                cu2 anchor16 = getAnchor(bVar5);
                if (anchor16.getTarget() != anchor10) {
                    anchor16.reset();
                }
                cu2 opposite2 = getAnchor(bVar).getOpposite();
                cu2 anchor17 = getAnchor(bVar15);
                if (anchor17.isConnected()) {
                    opposite2.reset();
                    anchor17.reset();
                }
            }
            anchor9.connect(anchor10, i);
        }
    }

    private void serializeAttribute(StringBuilder sb, String str, int i, int i2) {
        if (i == i2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i);
        sb.append(",\n");
    }

    public void setDimensionRatio(float f, int i) {
        this.f0 = f;
        this.g0 = i;
    }

    public void setFrame(int i, int i2, int i3) {
        if (i3 == 0) {
            setHorizontalDimension(i, i2);
        } else if (i3 == 1) {
            setVerticalDimension(i, i2);
        }
    }

    private void getSceneString(StringBuilder sb, String str, int i, int i2, int i3, int i4, int i5, int i6, float f, float f2) {
        sb.append(str);
        sb.append(" :  {\n");
        serializeAttribute(sb, "      size", i, 0);
        serializeAttribute(sb, "      min", i2, 0);
        serializeAttribute(sb, "      max", i3, Integer.MAX_VALUE);
        serializeAttribute(sb, "      matchMin", i5, 0);
        serializeAttribute(sb, "      matchDef", i6, 0);
        serializeAttribute(sb, "      matchPercent", f, 1.0f);
        sb.append("    },\n");
    }

    private void getSceneString(StringBuilder sb, String str, cu2 cu2Var) {
        if (cu2Var.f == null) {
            return;
        }
        sb.append(x88.a);
        sb.append(str);
        sb.append(" : [ '");
        sb.append(cu2Var.f);
        sb.append("'");
        if (cu2Var.h != Integer.MIN_VALUE || cu2Var.g != 0) {
            sb.append(",");
            sb.append(cu2Var.g);
            if (cu2Var.h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(cu2Var.h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    public iu2(String str) {
        this.a = false;
        this.b = new nrh[2];
        this.e = null;
        this.f = null;
        this.g = new boolean[]{true, true};
        this.h = false;
        this.i = true;
        this.j = false;
        this.k = true;
        this.l = -1;
        this.m = -1;
        this.n = new lrh(this);
        this.p = false;
        this.q = false;
        this.r = false;
        this.s = false;
        this.t = -1;
        this.u = -1;
        this.v = 0;
        this.w = 0;
        this.x = 0;
        this.y = new int[2];
        this.z = 0;
        this.A = 0;
        this.B = 1.0f;
        this.C = 0;
        this.D = 0;
        this.E = 1.0f;
        this.H = -1;
        this.I = 1.0f;
        this.J = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.K = 0.0f;
        this.L = false;
        this.N = false;
        this.O = 0;
        this.P = 0;
        this.Q = new cu2(this, cu2.b.LEFT);
        this.R = new cu2(this, cu2.b.TOP);
        this.S = new cu2(this, cu2.b.RIGHT);
        this.T = new cu2(this, cu2.b.BOTTOM);
        this.U = new cu2(this, cu2.b.BASELINE);
        this.V = new cu2(this, cu2.b.CENTER_X);
        this.W = new cu2(this, cu2.b.CENTER_Y);
        cu2 cu2Var = new cu2(this, cu2.b.CENTER);
        this.X = cu2Var;
        this.Y = new cu2[]{this.Q, this.S, this.R, this.T, this.U, cu2Var};
        this.Z = new ArrayList<>();
        this.a0 = new boolean[2];
        b bVar = b.FIXED;
        this.b0 = new b[]{bVar, bVar};
        this.c0 = null;
        this.d0 = 0;
        this.e0 = 0;
        this.f0 = 0.0f;
        this.g0 = -1;
        this.h0 = 0;
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = 0;
        this.l0 = 0;
        this.m0 = 0;
        this.n0 = 0;
        float f = z1;
        this.q0 = f;
        this.r0 = f;
        this.t0 = 0;
        this.u0 = 0;
        this.v0 = false;
        this.w0 = null;
        this.x0 = null;
        this.I0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.N0 = new float[]{-1.0f, -1.0f};
        this.O0 = new iu2[]{null, null};
        this.P0 = new iu2[]{null, null};
        this.Q0 = null;
        this.R0 = null;
        this.S0 = -1;
        this.T0 = -1;
        addAnchors();
        setDebugName(str);
    }

    public iu2(int i, int i2, int i3, int i4) {
        this.a = false;
        this.b = new nrh[2];
        this.e = null;
        this.f = null;
        this.g = new boolean[]{true, true};
        this.h = false;
        this.i = true;
        this.j = false;
        this.k = true;
        this.l = -1;
        this.m = -1;
        this.n = new lrh(this);
        this.p = false;
        this.q = false;
        this.r = false;
        this.s = false;
        this.t = -1;
        this.u = -1;
        this.v = 0;
        this.w = 0;
        this.x = 0;
        this.y = new int[2];
        this.z = 0;
        this.A = 0;
        this.B = 1.0f;
        this.C = 0;
        this.D = 0;
        this.E = 1.0f;
        this.H = -1;
        this.I = 1.0f;
        this.J = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.K = 0.0f;
        this.L = false;
        this.N = false;
        this.O = 0;
        this.P = 0;
        this.Q = new cu2(this, cu2.b.LEFT);
        this.R = new cu2(this, cu2.b.TOP);
        this.S = new cu2(this, cu2.b.RIGHT);
        this.T = new cu2(this, cu2.b.BOTTOM);
        this.U = new cu2(this, cu2.b.BASELINE);
        this.V = new cu2(this, cu2.b.CENTER_X);
        this.W = new cu2(this, cu2.b.CENTER_Y);
        cu2 cu2Var = new cu2(this, cu2.b.CENTER);
        this.X = cu2Var;
        this.Y = new cu2[]{this.Q, this.S, this.R, this.T, this.U, cu2Var};
        this.Z = new ArrayList<>();
        this.a0 = new boolean[2];
        b bVar = b.FIXED;
        this.b0 = new b[]{bVar, bVar};
        this.c0 = null;
        this.f0 = 0.0f;
        this.g0 = -1;
        this.j0 = 0;
        this.k0 = 0;
        this.l0 = 0;
        this.m0 = 0;
        this.n0 = 0;
        float f = z1;
        this.q0 = f;
        this.r0 = f;
        this.t0 = 0;
        this.u0 = 0;
        this.v0 = false;
        this.w0 = null;
        this.x0 = null;
        this.I0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.N0 = new float[]{-1.0f, -1.0f};
        this.O0 = new iu2[]{null, null};
        this.P0 = new iu2[]{null, null};
        this.Q0 = null;
        this.R0 = null;
        this.S0 = -1;
        this.T0 = -1;
        this.h0 = i;
        this.i0 = i2;
        this.d0 = i3;
        this.e0 = i4;
        addAnchors();
    }

    public iu2(String str, int i, int i2, int i3, int i4) {
        this(i, i2, i3, i4);
        setDebugName(str);
    }

    public iu2(int i, int i2) {
        this(0, 0, i, i2);
    }

    public iu2(String str, int i, int i2) {
        this(i, i2);
        setDebugName(str);
    }
}
