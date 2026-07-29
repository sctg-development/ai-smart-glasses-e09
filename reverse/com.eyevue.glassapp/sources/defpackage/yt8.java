package defpackage;

import com.blankj.utilcode.util.f;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class yt8 {
    public static boolean A = false;
    public static int B = 1000;
    public static zea C = null;
    public static long D = 0;
    public static long E = 0;
    public static final boolean r = false;
    public static final boolean s = false;
    public static final boolean t = false;
    public static final boolean u = false;
    public static boolean v = false;
    public static boolean w = true;
    public static boolean x = true;
    public static boolean y = true;
    public static boolean z = true;
    public a d;
    public a70[] g;
    public final bk1 n;
    public a q;
    public boolean a = false;
    public int b = 0;
    public HashMap<String, r8f> c = null;
    public int e = 32;
    public int f = 32;
    public boolean h = false;
    public boolean i = false;
    public boolean[] j = new boolean[32];
    public int k = 1;
    public int l = 0;
    public int m = 32;
    public r8f[] o = new r8f[B];
    public int p = 0;

    public interface a {
        void addError(r8f r8fVar);

        void clear();

        r8f getKey();

        r8f getPivotCandidate(yt8 yt8Var, boolean[] zArr);

        void initFromRow(a aVar);

        boolean isEmpty();

        void updateFromFinalVariable(yt8 yt8Var, r8f r8fVar, boolean z);

        void updateFromRow(yt8 yt8Var, a70 a70Var, boolean z);

        void updateFromSystem(yt8 yt8Var);
    }

    public class b extends a70 {
        public b(bk1 bk1Var) {
            this.e = new s8f(this, bk1Var);
        }
    }

    public yt8() {
        this.g = null;
        this.g = new a70[32];
        releaseRows();
        bk1 bk1Var = new bk1();
        this.n = bk1Var;
        this.d = new juc(bk1Var);
        if (A) {
            this.q = new b(bk1Var);
        } else {
            this.q = new a70(bk1Var);
        }
    }

    private r8f acquireSolverVariable(r8f.b bVar, String str) {
        r8f r8fVarAcquire = this.n.c.acquire();
        if (r8fVarAcquire == null) {
            r8fVarAcquire = new r8f(bVar, str);
            r8fVarAcquire.setType(bVar, str);
        } else {
            r8fVarAcquire.reset();
            r8fVarAcquire.setType(bVar, str);
        }
        int i = this.p;
        int i2 = B;
        if (i >= i2) {
            int i3 = i2 * 2;
            B = i3;
            this.o = (r8f[]) Arrays.copyOf(this.o, i3);
        }
        r8f[] r8fVarArr = this.o;
        int i4 = this.p;
        this.p = i4 + 1;
        r8fVarArr[i4] = r8fVarAcquire;
        return r8fVarAcquire;
    }

    private void addError(a70 a70Var) {
        a70Var.addError(this, 0);
    }

    private final void addRow(a70 a70Var) {
        int i;
        if (x && a70Var.f) {
            a70Var.a.setFinalValue(this, a70Var.b);
        } else {
            a70[] a70VarArr = this.g;
            int i2 = this.l;
            a70VarArr[i2] = a70Var;
            r8f r8fVar = a70Var.a;
            r8fVar.d = i2;
            this.l = i2 + 1;
            r8fVar.updateReferencesWithNewDefinition(this, a70Var);
        }
        if (x && this.a) {
            int i3 = 0;
            while (i3 < this.l) {
                if (this.g[i3] == null) {
                    System.out.println("WTF");
                }
                a70 a70Var2 = this.g[i3];
                if (a70Var2 != null && a70Var2.f) {
                    a70Var2.a.setFinalValue(this, a70Var2.b);
                    if (A) {
                        this.n.a.release(a70Var2);
                    } else {
                        this.n.b.release(a70Var2);
                    }
                    this.g[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.l;
                        if (i4 >= i) {
                            break;
                        }
                        a70[] a70VarArr2 = this.g;
                        int i6 = i4 - 1;
                        a70 a70Var3 = a70VarArr2[i4];
                        a70VarArr2[i6] = a70Var3;
                        r8f r8fVar2 = a70Var3.a;
                        if (r8fVar2.d == i4) {
                            r8fVar2.d = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.g[i5] = null;
                    }
                    this.l = i - 1;
                    i3--;
                }
                i3++;
            }
            this.a = false;
        }
    }

    private void addSingleError(a70 a70Var, int i) {
        a(a70Var, i, 0);
    }

    private void computeValues() {
        for (int i = 0; i < this.l; i++) {
            a70 a70Var = this.g[i];
            a70Var.a.f = a70Var.b;
        }
    }

    public static a70 createRowDimensionPercent(yt8 yt8Var, r8f r8fVar, r8f r8fVar2, float f) {
        return yt8Var.createRow().f(r8fVar, r8fVar2, f);
    }

    private r8f createVariable(String str, r8f.b bVar) {
        zea zeaVar = C;
        if (zeaVar != null) {
            zeaVar.p++;
        }
        if (this.k + 1 >= this.f) {
            increaseTableSize();
        }
        r8f r8fVarAcquireSolverVariable = acquireSolverVariable(bVar, null);
        r8fVarAcquireSolverVariable.setName(str);
        int i = this.b + 1;
        this.b = i;
        this.k++;
        r8fVarAcquireSolverVariable.c = i;
        if (this.c == null) {
            this.c = new HashMap<>();
        }
        this.c.put(str, r8fVarAcquireSolverVariable);
        this.n.d[this.b] = r8fVarAcquireSolverVariable;
        return r8fVarAcquireSolverVariable;
    }

    private void displayRows() {
        displaySolverVariables();
        String str = "";
        for (int i = 0; i < this.l; i++) {
            str = (str + this.g[i]) + "\n";
        }
        System.out.println(str + this.d + "\n");
    }

    private void displaySolverVariables() {
        System.out.println("Display Rows (" + this.l + "x" + this.k + ")\n");
    }

    private int enforceBFS(a aVar) throws Exception {
        for (int i = 0; i < this.l; i++) {
            a70 a70Var = this.g[i];
            if (a70Var.a.H != r8f.b.UNRESTRICTED && a70Var.b < 0.0f) {
                boolean z2 = false;
                int i2 = 0;
                while (!z2) {
                    zea zeaVar = C;
                    if (zeaVar != null) {
                        zeaVar.o++;
                    }
                    i2++;
                    float f = Float.MAX_VALUE;
                    int i3 = 0;
                    int i4 = -1;
                    int i5 = -1;
                    int i6 = 0;
                    while (true) {
                        if (i3 >= this.l) {
                            break;
                        }
                        a70 a70Var2 = this.g[i3];
                        if (a70Var2.a.H != r8f.b.UNRESTRICTED && !a70Var2.f && a70Var2.b < 0.0f) {
                            int i7 = 9;
                            if (z) {
                                int currentSize = a70Var2.e.getCurrentSize();
                                int i8 = 0;
                                while (i8 < currentSize) {
                                    r8f variable = a70Var2.e.getVariable(i8);
                                    float f2 = a70Var2.e.get(variable);
                                    if (f2 > 0.0f) {
                                        int i9 = 0;
                                        while (i9 < i7) {
                                            float f3 = variable.C[i9] / f2;
                                            if ((f3 < f && i9 == i6) || i9 > i6) {
                                                i6 = i9;
                                                i5 = variable.c;
                                                i4 = i3;
                                                f = f3;
                                            }
                                            i9++;
                                            i7 = 9;
                                        }
                                    }
                                    i8++;
                                    i7 = 9;
                                }
                            } else {
                                for (int i10 = 1; i10 < this.k; i10++) {
                                    r8f r8fVar = this.n.d[i10];
                                    float f4 = a70Var2.e.get(r8fVar);
                                    if (f4 > 0.0f) {
                                        for (int i11 = 0; i11 < 9; i11++) {
                                            float f5 = r8fVar.C[i11] / f4;
                                            if ((f5 < f && i11 == i6) || i11 > i6) {
                                                i6 = i11;
                                                i4 = i3;
                                                i5 = i10;
                                                f = f5;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        i3++;
                    }
                    if (i4 != -1) {
                        a70 a70Var3 = this.g[i4];
                        a70Var3.a.d = -1;
                        zea zeaVar2 = C;
                        if (zeaVar2 != null) {
                            zeaVar2.n++;
                        }
                        a70Var3.j(this.n.d[i5]);
                        r8f r8fVar2 = a70Var3.a;
                        r8fVar2.d = i4;
                        r8fVar2.updateReferencesWithNewDefinition(this, a70Var3);
                    } else {
                        z2 = true;
                    }
                    if (i2 > this.k / 2) {
                        z2 = true;
                    }
                }
                return i2;
            }
        }
        return 0;
    }

    private String getDisplaySize(int i) {
        int i2 = i * 4;
        int i3 = i2 / 1024;
        int i4 = i3 / 1024;
        if (i4 > 0) {
            return "" + i4 + " Mb";
        }
        if (i3 > 0) {
            return "" + i3 + " Kb";
        }
        return "" + i2 + " bytes";
    }

    private String getDisplayStrength(int i) {
        if (i == 1) {
            return "LOW";
        }
        if (i == 2) {
            return "MEDIUM";
        }
        if (i == 3) {
            return "HIGH";
        }
        if (i == 4) {
            return "HIGHEST";
        }
        if (i == 5) {
            return "EQUALITY";
        }
        if (i == 8) {
            return "FIXED";
        }
        return i == 6 ? "BARRIER" : "NONE";
    }

    public static zea getMetrics() {
        return C;
    }

    private void increaseTableSize() {
        int i = this.e * 2;
        this.e = i;
        this.g = (a70[]) Arrays.copyOf(this.g, i);
        bk1 bk1Var = this.n;
        bk1Var.d = (r8f[]) Arrays.copyOf(bk1Var.d, this.e);
        int i2 = this.e;
        this.j = new boolean[i2];
        this.f = i2;
        this.m = i2;
        zea zeaVar = C;
        if (zeaVar != null) {
            zeaVar.h++;
            zeaVar.t = Math.max(zeaVar.t, i2);
            zea zeaVar2 = C;
            zeaVar2.J = zeaVar2.t;
        }
    }

    private final int optimize(a aVar, boolean z2) {
        zea zeaVar = C;
        if (zeaVar != null) {
            zeaVar.l++;
        }
        for (int i = 0; i < this.k; i++) {
            this.j[i] = false;
        }
        boolean z3 = false;
        int i2 = 0;
        while (!z3) {
            zea zeaVar2 = C;
            if (zeaVar2 != null) {
                zeaVar2.m++;
            }
            i2++;
            if (i2 >= this.k * 2) {
                return i2;
            }
            if (aVar.getKey() != null) {
                this.j[aVar.getKey().c] = true;
            }
            r8f pivotCandidate = aVar.getPivotCandidate(this, this.j);
            if (pivotCandidate != null) {
                boolean[] zArr = this.j;
                int i3 = pivotCandidate.c;
                if (zArr[i3]) {
                    return i2;
                }
                zArr[i3] = true;
            }
            if (pivotCandidate != null) {
                float f = Float.MAX_VALUE;
                int i4 = -1;
                for (int i5 = 0; i5 < this.l; i5++) {
                    a70 a70Var = this.g[i5];
                    if (a70Var.a.H != r8f.b.UNRESTRICTED && !a70Var.f && a70Var.i(pivotCandidate)) {
                        float f2 = a70Var.e.get(pivotCandidate);
                        if (f2 < 0.0f) {
                            float f3 = (-a70Var.b) / f2;
                            if (f3 < f) {
                                i4 = i5;
                                f = f3;
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    a70 a70Var2 = this.g[i4];
                    a70Var2.a.d = -1;
                    zea zeaVar3 = C;
                    if (zeaVar3 != null) {
                        zeaVar3.n++;
                    }
                    a70Var2.j(pivotCandidate);
                    r8f r8fVar = a70Var2.a;
                    r8fVar.d = i4;
                    r8fVar.updateReferencesWithNewDefinition(this, a70Var2);
                }
            } else {
                z3 = true;
            }
        }
        return i2;
    }

    private void releaseRows() {
        int i = 0;
        if (A) {
            while (i < this.l) {
                a70 a70Var = this.g[i];
                if (a70Var != null) {
                    this.n.a.release(a70Var);
                }
                this.g[i] = null;
                i++;
            }
            return;
        }
        while (i < this.l) {
            a70 a70Var2 = this.g[i];
            if (a70Var2 != null) {
                this.n.b.release(a70Var2);
            }
            this.g[i] = null;
            i++;
        }
    }

    public void a(a70 a70Var, int i, int i2) {
        a70Var.a(createErrorVariable(i2, null), i);
    }

    public void addCenterPoint(iu2 iu2Var, iu2 iu2Var2, float f, int i) {
        cu2.b bVar = cu2.b.LEFT;
        r8f r8fVarCreateObjectVariable = createObjectVariable(iu2Var.getAnchor(bVar));
        cu2.b bVar2 = cu2.b.TOP;
        r8f r8fVarCreateObjectVariable2 = createObjectVariable(iu2Var.getAnchor(bVar2));
        cu2.b bVar3 = cu2.b.RIGHT;
        r8f r8fVarCreateObjectVariable3 = createObjectVariable(iu2Var.getAnchor(bVar3));
        cu2.b bVar4 = cu2.b.BOTTOM;
        r8f r8fVarCreateObjectVariable4 = createObjectVariable(iu2Var.getAnchor(bVar4));
        r8f r8fVarCreateObjectVariable5 = createObjectVariable(iu2Var2.getAnchor(bVar));
        r8f r8fVarCreateObjectVariable6 = createObjectVariable(iu2Var2.getAnchor(bVar2));
        r8f r8fVarCreateObjectVariable7 = createObjectVariable(iu2Var2.getAnchor(bVar3));
        r8f r8fVarCreateObjectVariable8 = createObjectVariable(iu2Var2.getAnchor(bVar4));
        a70 a70VarCreateRow = createRow();
        double d = f;
        double d2 = i;
        a70VarCreateRow.createRowWithAngle(r8fVarCreateObjectVariable2, r8fVarCreateObjectVariable4, r8fVarCreateObjectVariable6, r8fVarCreateObjectVariable8, (float) (Math.sin(d) * d2));
        addConstraint(a70VarCreateRow);
        a70 a70VarCreateRow2 = createRow();
        a70VarCreateRow2.createRowWithAngle(r8fVarCreateObjectVariable, r8fVarCreateObjectVariable3, r8fVarCreateObjectVariable5, r8fVarCreateObjectVariable7, (float) (Math.cos(d) * d2));
        addConstraint(a70VarCreateRow2);
    }

    public void addCentering(r8f r8fVar, r8f r8fVar2, int i, float f, r8f r8fVar3, r8f r8fVar4, int i2, int i3) {
        a70 a70VarCreateRow = createRow();
        a70VarCreateRow.d(r8fVar, r8fVar2, i, f, r8fVar3, r8fVar4, i2);
        if (i3 != 8) {
            a70VarCreateRow.addError(this, i3);
        }
        addConstraint(a70VarCreateRow);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    public void addConstraint(a70 a70Var) {
        r8f r8fVarPickPivot;
        if (a70Var == null) {
            return;
        }
        zea zeaVar = C;
        if (zeaVar != null) {
            zeaVar.j++;
            if (a70Var.f) {
                zeaVar.k++;
            }
        }
        boolean z2 = true;
        if (this.l + 1 >= this.m || this.k + 1 >= this.f) {
            increaseTableSize();
        }
        boolean z3 = false;
        if (!a70Var.f) {
            a70Var.updateFromSystem(this);
            if (a70Var.isEmpty()) {
                return;
            }
            a70Var.g();
            if (a70Var.b(this)) {
                r8f r8fVarCreateExtraVariable = createExtraVariable();
                a70Var.a = r8fVarCreateExtraVariable;
                int i = this.l;
                addRow(a70Var);
                if (this.l == i + 1) {
                    this.q.initFromRow(a70Var);
                    optimize(this.q, true);
                    if (r8fVarCreateExtraVariable.d == -1) {
                        if (a70Var.a == r8fVarCreateExtraVariable && (r8fVarPickPivot = a70Var.pickPivot(r8fVarCreateExtraVariable)) != null) {
                            zea zeaVar2 = C;
                            if (zeaVar2 != null) {
                                zeaVar2.n++;
                            }
                            a70Var.j(r8fVarPickPivot);
                        }
                        if (!a70Var.f) {
                            a70Var.a.updateReferencesWithNewDefinition(this, a70Var);
                        }
                        if (A) {
                            this.n.a.release(a70Var);
                        } else {
                            this.n.b.release(a70Var);
                        }
                        this.l--;
                    }
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            if (!a70Var.h()) {
                return;
            } else {
                z3 = z2;
            }
        }
        if (z3) {
            return;
        }
        addRow(a70Var);
    }

    public a70 addEquality(r8f r8fVar, r8f r8fVar2, int i, int i2) {
        if (w && i2 == 8 && r8fVar2.m && r8fVar.d == -1) {
            r8fVar.setFinalValue(this, r8fVar2.f + i);
            return null;
        }
        a70 a70VarCreateRow = createRow();
        a70VarCreateRow.createRowEquals(r8fVar, r8fVar2, i);
        if (i2 != 8) {
            a70VarCreateRow.addError(this, i2);
        }
        addConstraint(a70VarCreateRow);
        return a70VarCreateRow;
    }

    public void addGreaterBarrier(r8f r8fVar, r8f r8fVar2, int i, boolean z2) {
        a70 a70VarCreateRow = createRow();
        r8f r8fVarCreateSlackVariable = createSlackVariable();
        r8fVarCreateSlackVariable.e = 0;
        a70VarCreateRow.createRowGreaterThan(r8fVar, r8fVar2, r8fVarCreateSlackVariable, i);
        addConstraint(a70VarCreateRow);
    }

    public void addGreaterThan(r8f r8fVar, r8f r8fVar2, int i, int i2) {
        a70 a70VarCreateRow = createRow();
        r8f r8fVarCreateSlackVariable = createSlackVariable();
        r8fVarCreateSlackVariable.e = 0;
        a70VarCreateRow.createRowGreaterThan(r8fVar, r8fVar2, r8fVarCreateSlackVariable, i);
        if (i2 != 8) {
            a(a70VarCreateRow, (int) (a70VarCreateRow.e.get(r8fVarCreateSlackVariable) * (-1.0f)), i2);
        }
        addConstraint(a70VarCreateRow);
    }

    public void addLowerBarrier(r8f r8fVar, r8f r8fVar2, int i, boolean z2) {
        a70 a70VarCreateRow = createRow();
        r8f r8fVarCreateSlackVariable = createSlackVariable();
        r8fVarCreateSlackVariable.e = 0;
        a70VarCreateRow.createRowLowerThan(r8fVar, r8fVar2, r8fVarCreateSlackVariable, i);
        addConstraint(a70VarCreateRow);
    }

    public void addLowerThan(r8f r8fVar, r8f r8fVar2, int i, int i2) {
        a70 a70VarCreateRow = createRow();
        r8f r8fVarCreateSlackVariable = createSlackVariable();
        r8fVarCreateSlackVariable.e = 0;
        a70VarCreateRow.createRowLowerThan(r8fVar, r8fVar2, r8fVarCreateSlackVariable, i);
        if (i2 != 8) {
            a(a70VarCreateRow, (int) (a70VarCreateRow.e.get(r8fVarCreateSlackVariable) * (-1.0f)), i2);
        }
        addConstraint(a70VarCreateRow);
    }

    public void addRatio(r8f r8fVar, r8f r8fVar2, r8f r8fVar3, r8f r8fVar4, float f, int i) {
        a70 a70VarCreateRow = createRow();
        a70VarCreateRow.createRowDimensionRatio(r8fVar, r8fVar2, r8fVar3, r8fVar4, f);
        if (i != 8) {
            a70VarCreateRow.addError(this, i);
        }
        addConstraint(a70VarCreateRow);
    }

    public void addSynonym(r8f r8fVar, r8f r8fVar2, int i) {
        if (r8fVar.d != -1 || i != 0) {
            addEquality(r8fVar, r8fVar2, i, 8);
            return;
        }
        if (r8fVar2.Q) {
            r8fVar2 = this.n.d[r8fVar2.X];
        }
        if (r8fVar.Q) {
            r8f r8fVar3 = this.n.d[r8fVar.X];
        } else {
            r8fVar.setSynonym(this, r8fVar2, 0.0f);
        }
    }

    public final void b() {
        int i;
        int i2 = 0;
        while (i2 < this.l) {
            a70 a70Var = this.g[i2];
            if (a70Var.e.getCurrentSize() == 0) {
                a70Var.f = true;
            }
            if (a70Var.f) {
                r8f r8fVar = a70Var.a;
                r8fVar.f = a70Var.b;
                r8fVar.removeFromRow(a70Var);
                int i3 = i2;
                while (true) {
                    i = this.l;
                    if (i3 >= i - 1) {
                        break;
                    }
                    a70[] a70VarArr = this.g;
                    int i4 = i3 + 1;
                    a70VarArr[i3] = a70VarArr[i4];
                    i3 = i4;
                }
                this.g[i - 1] = null;
                this.l = i - 1;
                i2--;
                if (A) {
                    this.n.a.release(a70Var);
                } else {
                    this.n.b.release(a70Var);
                }
            }
            i2++;
        }
    }

    public void c() {
        int iK = 0;
        for (int i = 0; i < this.e; i++) {
            a70 a70Var = this.g[i];
            if (a70Var != null) {
                iK += a70Var.k();
            }
        }
        int iK2 = 0;
        for (int i2 = 0; i2 < this.l; i2++) {
            a70 a70Var2 = this.g[i2];
            if (a70Var2 != null) {
                iK2 += a70Var2.k();
            }
        }
        PrintStream printStream = System.out;
        StringBuilder sb = new StringBuilder();
        sb.append("Linear System -> Table size: ");
        sb.append(this.e);
        sb.append(" (");
        int i3 = this.e;
        sb.append(getDisplaySize(i3 * i3));
        sb.append(") -- row sizes: ");
        sb.append(getDisplaySize(iK));
        sb.append(", actual size: ");
        sb.append(getDisplaySize(iK2));
        sb.append(" rows: ");
        sb.append(this.l);
        sb.append(rc4.b);
        sb.append(this.m);
        sb.append(" cols: ");
        sb.append(this.k);
        sb.append(rc4.b);
        sb.append(this.f);
        sb.append(f.z);
        sb.append(0);
        sb.append(" occupied cells, ");
        sb.append(getDisplaySize(0));
        printStream.println(sb.toString());
    }

    public r8f createErrorVariable(int i, String str) {
        zea zeaVar = C;
        if (zeaVar != null) {
            zeaVar.q++;
        }
        if (this.k + 1 >= this.f) {
            increaseTableSize();
        }
        r8f r8fVarAcquireSolverVariable = acquireSolverVariable(r8f.b.ERROR, str);
        int i2 = this.b + 1;
        this.b = i2;
        this.k++;
        r8fVarAcquireSolverVariable.c = i2;
        r8fVarAcquireSolverVariable.e = i;
        this.n.d[i2] = r8fVarAcquireSolverVariable;
        this.d.addError(r8fVarAcquireSolverVariable);
        return r8fVarAcquireSolverVariable;
    }

    public r8f createExtraVariable() {
        zea zeaVar = C;
        if (zeaVar != null) {
            zeaVar.s++;
        }
        if (this.k + 1 >= this.f) {
            increaseTableSize();
        }
        r8f r8fVarAcquireSolverVariable = acquireSolverVariable(r8f.b.SLACK, null);
        int i = this.b + 1;
        this.b = i;
        this.k++;
        r8fVarAcquireSolverVariable.c = i;
        this.n.d[i] = r8fVarAcquireSolverVariable;
        return r8fVarAcquireSolverVariable;
    }

    public r8f createObjectVariable(Object obj) {
        r8f solverVariable = null;
        if (obj == null) {
            return null;
        }
        if (this.k + 1 >= this.f) {
            increaseTableSize();
        }
        if (obj instanceof cu2) {
            cu2 cu2Var = (cu2) obj;
            solverVariable = cu2Var.getSolverVariable();
            if (solverVariable == null) {
                cu2Var.resetSolverVariable(this.n);
                solverVariable = cu2Var.getSolverVariable();
            }
            int i = solverVariable.c;
            if (i == -1 || i > this.b || this.n.d[i] == null) {
                if (i != -1) {
                    solverVariable.reset();
                }
                int i2 = this.b + 1;
                this.b = i2;
                this.k++;
                solverVariable.c = i2;
                solverVariable.H = r8f.b.UNRESTRICTED;
                this.n.d[i2] = solverVariable;
            }
        }
        return solverVariable;
    }

    public a70 createRow() {
        a70 a70VarAcquire;
        if (A) {
            a70VarAcquire = this.n.a.acquire();
            if (a70VarAcquire == null) {
                a70VarAcquire = new b(this.n);
                E++;
            } else {
                a70VarAcquire.reset();
            }
        } else {
            a70VarAcquire = this.n.b.acquire();
            if (a70VarAcquire == null) {
                a70VarAcquire = new a70(this.n);
                D++;
            } else {
                a70VarAcquire.reset();
            }
        }
        r8f.b();
        return a70VarAcquire;
    }

    public r8f createSlackVariable() {
        zea zeaVar = C;
        if (zeaVar != null) {
            zeaVar.r++;
        }
        if (this.k + 1 >= this.f) {
            increaseTableSize();
        }
        r8f r8fVarAcquireSolverVariable = acquireSolverVariable(r8f.b.SLACK, null);
        int i = this.b + 1;
        this.b = i;
        this.k++;
        r8fVarAcquireSolverVariable.c = i;
        this.n.d[i] = r8fVarAcquireSolverVariable;
        return r8fVarAcquireSolverVariable;
    }

    public a d() {
        return this.d;
    }

    public void displayReadableRows() {
        displaySolverVariables();
        String str = " num vars " + this.b + "\n";
        for (int i = 0; i < this.b + 1; i++) {
            r8f r8fVar = this.n.d[i];
            if (r8fVar != null && r8fVar.m) {
                str = str + " $[" + i + "] => " + r8fVar + " = " + r8fVar.f + "\n";
            }
        }
        String str2 = str + "\n";
        for (int i2 = 0; i2 < this.b + 1; i2++) {
            r8f[] r8fVarArr = this.n.d;
            r8f r8fVar2 = r8fVarArr[i2];
            if (r8fVar2 != null && r8fVar2.Q) {
                str2 = str2 + " ~[" + i2 + "] => " + r8fVar2 + " = " + r8fVarArr[r8fVar2.X] + " + " + r8fVar2.Y + "\n";
            }
        }
        String str3 = str2 + "\n\n #  ";
        for (int i3 = 0; i3 < this.l; i3++) {
            str3 = (str3 + this.g[i3].l()) + "\n #  ";
        }
        if (this.d != null) {
            str3 = str3 + "Goal: " + this.d + "\n";
        }
        System.out.println(str3);
    }

    public void displayVariablesReadableRows() {
        displaySolverVariables();
        String str = "";
        for (int i = 0; i < this.l; i++) {
            if (this.g[i].a.H == r8f.b.UNRESTRICTED) {
                str = (str + this.g[i].l()) + "\n";
            }
        }
        System.out.println(str + this.d + "\n");
    }

    public a70 e(int i) {
        return this.g[i];
    }

    public float f(String str) {
        r8f r8fVarG = g(str, r8f.b.UNRESTRICTED);
        if (r8fVarG == null) {
            return 0.0f;
        }
        return r8fVarG.f;
    }

    public void fillMetrics(zea zeaVar) {
        C = zeaVar;
    }

    public r8f g(String str, r8f.b bVar) {
        if (this.c == null) {
            this.c = new HashMap<>();
        }
        r8f r8fVar = this.c.get(str);
        return r8fVar == null ? createVariable(str, bVar) : r8fVar;
    }

    public bk1 getCache() {
        return this.n;
    }

    public int getMemoryUsed() {
        int iK = 0;
        for (int i = 0; i < this.l; i++) {
            a70 a70Var = this.g[i];
            if (a70Var != null) {
                iK += a70Var.k();
            }
        }
        return iK;
    }

    public int getNumEquations() {
        return this.l;
    }

    public int getNumVariables() {
        return this.b;
    }

    public int getObjectVariableValue(Object obj) {
        r8f solverVariable = ((cu2) obj).getSolverVariable();
        if (solverVariable != null) {
            return (int) (solverVariable.f + 0.5f);
        }
        return 0;
    }

    public void h(a aVar) throws Exception {
        zea zeaVar = C;
        if (zeaVar != null) {
            zeaVar.z++;
            zeaVar.A = Math.max(zeaVar.A, this.k);
            zea zeaVar2 = C;
            zeaVar2.B = Math.max(zeaVar2.B, this.l);
        }
        enforceBFS(aVar);
        optimize(aVar, false);
        computeValues();
    }

    public void minimize() throws Exception {
        zea zeaVar = C;
        if (zeaVar != null) {
            zeaVar.i++;
        }
        if (this.d.isEmpty()) {
            computeValues();
            return;
        }
        if (!this.h && !this.i) {
            h(this.d);
            return;
        }
        zea zeaVar2 = C;
        if (zeaVar2 != null) {
            zeaVar2.v++;
        }
        for (int i = 0; i < this.l; i++) {
            if (!this.g[i].f) {
                h(this.d);
                return;
            }
        }
        zea zeaVar3 = C;
        if (zeaVar3 != null) {
            zeaVar3.u++;
        }
        computeValues();
    }

    public void removeRow(a70 a70Var) {
        r8f r8fVar;
        int i;
        if (!a70Var.f || (r8fVar = a70Var.a) == null) {
            return;
        }
        int i2 = r8fVar.d;
        if (i2 != -1) {
            while (true) {
                i = this.l;
                if (i2 >= i - 1) {
                    break;
                }
                a70[] a70VarArr = this.g;
                int i3 = i2 + 1;
                a70 a70Var2 = a70VarArr[i3];
                r8f r8fVar2 = a70Var2.a;
                if (r8fVar2.d == i3) {
                    r8fVar2.d = i2;
                }
                a70VarArr[i2] = a70Var2;
                i2 = i3;
            }
            this.l = i - 1;
        }
        r8f r8fVar3 = a70Var.a;
        if (!r8fVar3.m) {
            r8fVar3.setFinalValue(this, a70Var.b);
        }
        if (A) {
            this.n.a.release(a70Var);
        } else {
            this.n.b.release(a70Var);
        }
    }

    public void reset() {
        bk1 bk1Var;
        int i = 0;
        while (true) {
            bk1Var = this.n;
            r8f[] r8fVarArr = bk1Var.d;
            if (i >= r8fVarArr.length) {
                break;
            }
            r8f r8fVar = r8fVarArr[i];
            if (r8fVar != null) {
                r8fVar.reset();
            }
            i++;
        }
        bk1Var.c.releaseAll(this.o, this.p);
        this.p = 0;
        Arrays.fill(this.n.d, (Object) null);
        HashMap<String, r8f> map = this.c;
        if (map != null) {
            map.clear();
        }
        this.b = 0;
        this.d.clear();
        this.k = 1;
        for (int i2 = 0; i2 < this.l; i2++) {
            a70 a70Var = this.g[i2];
            if (a70Var != null) {
                a70Var.c = false;
            }
        }
        releaseRows();
        this.l = 0;
        if (A) {
            this.q = new b(this.n);
        } else {
            this.q = new a70(this.n);
        }
    }

    public void addEquality(r8f r8fVar, int i) {
        if (w && r8fVar.d == -1) {
            float f = i;
            r8fVar.setFinalValue(this, f);
            for (int i2 = 0; i2 < this.b + 1; i2++) {
                r8f r8fVar2 = this.n.d[i2];
                if (r8fVar2 != null && r8fVar2.Q && r8fVar2.X == r8fVar.c) {
                    r8fVar2.setFinalValue(this, r8fVar2.Y + f);
                }
            }
            return;
        }
        int i3 = r8fVar.d;
        if (i3 != -1) {
            a70 a70Var = this.g[i3];
            if (a70Var.f) {
                a70Var.b = i;
                return;
            }
            if (a70Var.e.getCurrentSize() == 0) {
                a70Var.f = true;
                a70Var.b = i;
                return;
            } else {
                a70 a70VarCreateRow = createRow();
                a70VarCreateRow.createRowEquals(r8fVar, i);
                addConstraint(a70VarCreateRow);
                return;
            }
        }
        a70 a70VarCreateRow2 = createRow();
        a70VarCreateRow2.e(r8fVar, i);
        addConstraint(a70VarCreateRow2);
    }
}
