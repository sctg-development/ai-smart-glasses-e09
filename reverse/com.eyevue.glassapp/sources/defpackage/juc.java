package defpackage;

import com.blankj.utilcode.util.f;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class juc extends a70 {
    public static final float o = 1.0E-4f;
    public static final boolean p = false;
    public static final int q = -1;
    public int i;
    public r8f[] j;
    public r8f[] k;
    public int l;
    public b m;
    public bk1 n;

    public class a implements Comparator<r8f> {
        public a() {
        }

        @Override // java.util.Comparator
        public int compare(r8f r8fVar, r8f r8fVar2) {
            return r8fVar.c - r8fVar2.c;
        }
    }

    public class b {
        public r8f a;
        public juc b;

        public b(juc jucVar) {
            this.b = jucVar;
        }

        public void add(r8f r8fVar) {
            for (int i = 0; i < 9; i++) {
                float[] fArr = this.a.F;
                float f = fArr[i] + r8fVar.F[i];
                fArr[i] = f;
                if (Math.abs(f) < 1.0E-4f) {
                    this.a.F[i] = 0.0f;
                }
            }
        }

        public boolean addToGoal(r8f r8fVar, float f) {
            boolean z = true;
            if (!this.a.a) {
                for (int i = 0; i < 9; i++) {
                    float f2 = r8fVar.F[i];
                    if (f2 != 0.0f) {
                        float f3 = f2 * f;
                        if (Math.abs(f3) < 1.0E-4f) {
                            f3 = 0.0f;
                        }
                        this.a.F[i] = f3;
                    } else {
                        this.a.F[i] = 0.0f;
                    }
                }
                return true;
            }
            for (int i2 = 0; i2 < 9; i2++) {
                float[] fArr = this.a.F;
                float f4 = fArr[i2] + (r8fVar.F[i2] * f);
                fArr[i2] = f4;
                if (Math.abs(f4) < 1.0E-4f) {
                    this.a.F[i2] = 0.0f;
                } else {
                    z = false;
                }
            }
            if (z) {
                juc.this.removeGoal(this.a);
            }
            return false;
        }

        public void init(r8f r8fVar) {
            this.a = r8fVar;
        }

        public final boolean isNegative() {
            for (int i = 8; i >= 0; i--) {
                float f = this.a.F[i];
                if (f > 0.0f) {
                    return false;
                }
                if (f < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean isNull() {
            for (int i = 0; i < 9; i++) {
                if (this.a.F[i] != 0.0f) {
                    return false;
                }
            }
            return true;
        }

        public final boolean isSmallerThan(r8f r8fVar) {
            for (int i = 8; i >= 0; i--) {
                float f = r8fVar.F[i];
                float f2 = this.a.F[i];
                if (f2 != f) {
                    if (f2 < f) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void reset() {
            Arrays.fill(this.a.F, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.a != null) {
                for (int i = 0; i < 9; i++) {
                    str = str + this.a.F[i] + f.z;
                }
            }
            return str + "] " + this.a;
        }
    }

    public juc(bk1 bk1Var) {
        super(bk1Var);
        this.i = 128;
        this.j = new r8f[128];
        this.k = new r8f[128];
        this.l = 0;
        this.m = new b(this);
        this.n = bk1Var;
    }

    private final void addToGoal(r8f r8fVar) {
        int i;
        int i2 = this.l + 1;
        r8f[] r8fVarArr = this.j;
        if (i2 > r8fVarArr.length) {
            r8f[] r8fVarArr2 = (r8f[]) Arrays.copyOf(r8fVarArr, r8fVarArr.length * 2);
            this.j = r8fVarArr2;
            this.k = (r8f[]) Arrays.copyOf(r8fVarArr2, r8fVarArr2.length * 2);
        }
        r8f[] r8fVarArr3 = this.j;
        int i3 = this.l;
        r8fVarArr3[i3] = r8fVar;
        int i4 = i3 + 1;
        this.l = i4;
        if (i4 > 1 && r8fVarArr3[i3].c > r8fVar.c) {
            int i5 = 0;
            while (true) {
                i = this.l;
                if (i5 >= i) {
                    break;
                }
                this.k[i5] = this.j[i5];
                i5++;
            }
            Arrays.sort(this.k, 0, i, new a());
            for (int i6 = 0; i6 < this.l; i6++) {
                this.j[i6] = this.k[i6];
            }
        }
        r8fVar.a = true;
        r8fVar.addToRow(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeGoal(r8f r8fVar) {
        int i = 0;
        while (i < this.l) {
            if (this.j[i] == r8fVar) {
                while (true) {
                    int i2 = this.l;
                    if (i >= i2 - 1) {
                        this.l = i2 - 1;
                        r8fVar.a = false;
                        return;
                    } else {
                        r8f[] r8fVarArr = this.j;
                        int i3 = i + 1;
                        r8fVarArr[i] = r8fVarArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.a70, yt8.a
    public void addError(r8f r8fVar) {
        this.m.init(r8fVar);
        this.m.reset();
        r8fVar.F[r8fVar.e] = 1.0f;
        addToGoal(r8fVar);
    }

    @Override // defpackage.a70, yt8.a
    public void clear() {
        this.l = 0;
        this.b = 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // defpackage.a70, yt8.a
    public r8f getPivotCandidate(yt8 yt8Var, boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.l; i2++) {
            r8f r8fVar = this.j[i2];
            if (!zArr[r8fVar.c]) {
                this.m.init(r8fVar);
                if (i == -1) {
                    if (this.m.isNegative()) {
                        i = i2;
                    }
                } else if (this.m.isSmallerThan(this.j[i])) {
                    i = i2;
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.j[i];
    }

    @Override // defpackage.a70, yt8.a
    public boolean isEmpty() {
        return this.l == 0;
    }

    @Override // defpackage.a70
    public String toString() {
        String str = " goal -> (" + this.b + ") : ";
        for (int i = 0; i < this.l; i++) {
            this.m.init(this.j[i]);
            str = str + this.m + f.z;
        }
        return str;
    }

    @Override // defpackage.a70, yt8.a
    public void updateFromRow(yt8 yt8Var, a70 a70Var, boolean z) {
        r8f r8fVar = a70Var.a;
        if (r8fVar == null) {
            return;
        }
        a70.a aVar = a70Var.e;
        int currentSize = aVar.getCurrentSize();
        for (int i = 0; i < currentSize; i++) {
            r8f variable = aVar.getVariable(i);
            float variableValue = aVar.getVariableValue(i);
            this.m.init(variable);
            if (this.m.addToGoal(r8fVar, variableValue)) {
                addToGoal(variable);
            }
            this.b += a70Var.b * variableValue;
        }
        removeGoal(r8fVar);
    }
}
