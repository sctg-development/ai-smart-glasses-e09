package defpackage;

import com.blankj.utilcode.util.f;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class a70 implements yt8.a {
    public static final boolean g = false;
    public static final boolean h = false;
    public a e;
    public r8f a = null;
    public float b = 0.0f;
    public boolean c = false;
    public ArrayList<r8f> d = new ArrayList<>();
    public boolean f = false;

    public interface a {
        void add(r8f r8fVar, float f, boolean z);

        void clear();

        boolean contains(r8f r8fVar);

        void display();

        void divideByAmount(float f);

        float get(r8f r8fVar);

        int getCurrentSize();

        r8f getVariable(int i);

        float getVariableValue(int i);

        int indexOf(r8f r8fVar);

        void invert();

        void put(r8f r8fVar, float f);

        float remove(r8f r8fVar, boolean z);

        int sizeInBytes();

        float use(a70 a70Var, boolean z);
    }

    public a70() {
    }

    private boolean isNew(r8f r8fVar, yt8 yt8Var) {
        return r8fVar.N <= 1;
    }

    private r8f pickPivotInVariables(boolean[] zArr, r8f r8fVar) {
        r8f.b bVar;
        int currentSize = this.e.getCurrentSize();
        r8f r8fVar2 = null;
        float f = 0.0f;
        for (int i = 0; i < currentSize; i++) {
            float variableValue = this.e.getVariableValue(i);
            if (variableValue < 0.0f) {
                r8f variable = this.e.getVariable(i);
                if ((zArr == null || !zArr[variable.c]) && variable != r8fVar && (((bVar = variable.H) == r8f.b.SLACK || bVar == r8f.b.ERROR) && variableValue < f)) {
                    f = variableValue;
                    r8fVar2 = variable;
                }
            }
        }
        return r8fVar2;
    }

    public a70 a(r8f r8fVar, int i) {
        this.e.put(r8fVar, i);
        return this;
    }

    public a70 addError(yt8 yt8Var, int i) {
        this.e.put(yt8Var.createErrorVariable(i, "ep"), 1.0f);
        this.e.put(yt8Var.createErrorVariable(i, bj7.b), -1.0f);
        return this;
    }

    public boolean b(yt8 yt8Var) {
        boolean z;
        r8f r8fVarC = c(yt8Var);
        if (r8fVarC == null) {
            z = true;
        } else {
            j(r8fVarC);
            z = false;
        }
        if (this.e.getCurrentSize() == 0) {
            this.f = true;
        }
        return z;
    }

    public r8f c(yt8 yt8Var) {
        int currentSize = this.e.getCurrentSize();
        r8f r8fVar = null;
        float f = 0.0f;
        float f2 = 0.0f;
        boolean z = false;
        boolean z2 = false;
        r8f r8fVar2 = null;
        for (int i = 0; i < currentSize; i++) {
            float variableValue = this.e.getVariableValue(i);
            r8f variable = this.e.getVariable(i);
            if (variable.H == r8f.b.UNRESTRICTED) {
                if (r8fVar == null || f > variableValue) {
                    boolean zIsNew = isNew(variable, yt8Var);
                    z = zIsNew;
                    f = variableValue;
                    r8fVar = variable;
                } else if (!z && isNew(variable, yt8Var)) {
                    f = variableValue;
                    r8fVar = variable;
                    z = true;
                }
            } else if (r8fVar == null && variableValue < 0.0f) {
                if (r8fVar2 == null || f2 > variableValue) {
                    boolean zIsNew2 = isNew(variable, yt8Var);
                    z2 = zIsNew2;
                    f2 = variableValue;
                    r8fVar2 = variable;
                } else if (!z2 && isNew(variable, yt8Var)) {
                    f2 = variableValue;
                    r8fVar2 = variable;
                    z2 = true;
                }
            }
        }
        return r8fVar != null ? r8fVar : r8fVar2;
    }

    @Override // yt8.a
    public void clear() {
        this.e.clear();
        this.a = null;
        this.b = 0.0f;
    }

    public a70 createRowDimensionRatio(r8f r8fVar, r8f r8fVar2, r8f r8fVar3, r8f r8fVar4, float f) {
        this.e.put(r8fVar, -1.0f);
        this.e.put(r8fVar2, 1.0f);
        this.e.put(r8fVar3, f);
        this.e.put(r8fVar4, -f);
        return this;
    }

    public a70 createRowEqualDimension(float f, float f2, float f3, r8f r8fVar, int i, r8f r8fVar2, int i2, r8f r8fVar3, int i3, r8f r8fVar4, int i4) {
        if (f2 == 0.0f || f == f3) {
            this.b = ((-i) - i2) + i3 + i4;
            this.e.put(r8fVar, 1.0f);
            this.e.put(r8fVar2, -1.0f);
            this.e.put(r8fVar4, 1.0f);
            this.e.put(r8fVar3, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.b = ((-i) - i2) + (i3 * f4) + (i4 * f4);
            this.e.put(r8fVar, 1.0f);
            this.e.put(r8fVar2, -1.0f);
            this.e.put(r8fVar4, f4);
            this.e.put(r8fVar3, -f4);
        }
        return this;
    }

    public a70 createRowEqualMatchDimensions(float f, float f2, float f3, r8f r8fVar, r8f r8fVar2, r8f r8fVar3, r8f r8fVar4) {
        this.b = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.e.put(r8fVar, 1.0f);
            this.e.put(r8fVar2, -1.0f);
            this.e.put(r8fVar4, 1.0f);
            this.e.put(r8fVar3, -1.0f);
        } else if (f == 0.0f) {
            this.e.put(r8fVar, 1.0f);
            this.e.put(r8fVar2, -1.0f);
        } else if (f3 == 0.0f) {
            this.e.put(r8fVar3, 1.0f);
            this.e.put(r8fVar4, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.e.put(r8fVar, 1.0f);
            this.e.put(r8fVar2, -1.0f);
            this.e.put(r8fVar4, f4);
            this.e.put(r8fVar3, -f4);
        }
        return this;
    }

    public a70 createRowEquals(r8f r8fVar, int i) {
        if (i < 0) {
            this.b = i * (-1);
            this.e.put(r8fVar, 1.0f);
        } else {
            this.b = i;
            this.e.put(r8fVar, -1.0f);
        }
        return this;
    }

    public a70 createRowGreaterThan(r8f r8fVar, r8f r8fVar2, r8f r8fVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.e.put(r8fVar, 1.0f);
            this.e.put(r8fVar2, -1.0f);
            this.e.put(r8fVar3, -1.0f);
        } else {
            this.e.put(r8fVar, -1.0f);
            this.e.put(r8fVar2, 1.0f);
            this.e.put(r8fVar3, 1.0f);
        }
        return this;
    }

    public a70 createRowLowerThan(r8f r8fVar, r8f r8fVar2, r8f r8fVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (z) {
            this.e.put(r8fVar, 1.0f);
            this.e.put(r8fVar2, -1.0f);
            this.e.put(r8fVar3, 1.0f);
        } else {
            this.e.put(r8fVar, -1.0f);
            this.e.put(r8fVar2, 1.0f);
            this.e.put(r8fVar3, -1.0f);
        }
        return this;
    }

    public a70 createRowWithAngle(r8f r8fVar, r8f r8fVar2, r8f r8fVar3, r8f r8fVar4, float f) {
        this.e.put(r8fVar3, 0.5f);
        this.e.put(r8fVar4, 0.5f);
        this.e.put(r8fVar, -0.5f);
        this.e.put(r8fVar2, -0.5f);
        this.b = -f;
        return this;
    }

    public a70 d(r8f r8fVar, r8f r8fVar2, int i, float f, r8f r8fVar3, r8f r8fVar4, int i2) {
        if (r8fVar2 == r8fVar3) {
            this.e.put(r8fVar, 1.0f);
            this.e.put(r8fVar4, 1.0f);
            this.e.put(r8fVar2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.e.put(r8fVar, 1.0f);
            this.e.put(r8fVar2, -1.0f);
            this.e.put(r8fVar3, -1.0f);
            this.e.put(r8fVar4, 1.0f);
            if (i > 0 || i2 > 0) {
                this.b = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            this.e.put(r8fVar, -1.0f);
            this.e.put(r8fVar2, 1.0f);
            this.b = i;
        } else if (f >= 1.0f) {
            this.e.put(r8fVar4, -1.0f);
            this.e.put(r8fVar3, 1.0f);
            this.b = -i2;
        } else {
            float f2 = 1.0f - f;
            this.e.put(r8fVar, f2 * 1.0f);
            this.e.put(r8fVar2, f2 * (-1.0f));
            this.e.put(r8fVar3, (-1.0f) * f);
            this.e.put(r8fVar4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                this.b = ((-i) * f2) + (i2 * f);
            }
        }
        return this;
    }

    public a70 e(r8f r8fVar, int i) {
        this.a = r8fVar;
        float f = i;
        r8fVar.f = f;
        this.b = f;
        this.f = true;
        return this;
    }

    public a70 f(r8f r8fVar, r8f r8fVar2, float f) {
        this.e.put(r8fVar, -1.0f);
        this.e.put(r8fVar2, f);
        return this;
    }

    public void g() {
        float f = this.b;
        if (f < 0.0f) {
            this.b = f * (-1.0f);
            this.e.invert();
        }
    }

    @Override // yt8.a
    public r8f getKey() {
        return this.a;
    }

    @Override // yt8.a
    public r8f getPivotCandidate(yt8 yt8Var, boolean[] zArr) {
        return pickPivotInVariables(zArr, null);
    }

    public boolean h() {
        r8f r8fVar = this.a;
        return r8fVar != null && (r8fVar.H == r8f.b.UNRESTRICTED || this.b >= 0.0f);
    }

    public boolean i(r8f r8fVar) {
        return this.e.contains(r8fVar);
    }

    @Override // yt8.a
    public void initFromRow(yt8.a aVar) {
        if (aVar instanceof a70) {
            a70 a70Var = (a70) aVar;
            this.a = null;
            this.e.clear();
            for (int i = 0; i < a70Var.e.getCurrentSize(); i++) {
                this.e.add(a70Var.e.getVariable(i), a70Var.e.getVariableValue(i), true);
            }
        }
    }

    @Override // yt8.a
    public boolean isEmpty() {
        return this.a == null && this.b == 0.0f && this.e.getCurrentSize() == 0;
    }

    public void j(r8f r8fVar) {
        r8f r8fVar2 = this.a;
        if (r8fVar2 != null) {
            this.e.put(r8fVar2, -1.0f);
            this.a.d = -1;
            this.a = null;
        }
        float fRemove = this.e.remove(r8fVar, true) * (-1.0f);
        this.a = r8fVar;
        if (fRemove == 1.0f) {
            return;
        }
        this.b /= fRemove;
        this.e.divideByAmount(fRemove);
    }

    public int k() {
        return (this.a != null ? 4 : 0) + 8 + this.e.sizeInBytes();
    }

    public String l() {
        boolean z;
        String str = (this.a == null ? "" + u33.l : "" + this.a) + " = ";
        if (this.b != 0.0f) {
            str = str + this.b;
            z = true;
        } else {
            z = false;
        }
        int currentSize = this.e.getCurrentSize();
        for (int i = 0; i < currentSize; i++) {
            r8f variable = this.e.getVariable(i);
            if (variable != null) {
                float variableValue = this.e.getVariableValue(i);
                if (variableValue != 0.0f) {
                    String string = variable.toString();
                    if (z) {
                        if (variableValue > 0.0f) {
                            str = str + " + ";
                        } else {
                            str = str + " - ";
                            variableValue *= -1.0f;
                        }
                    } else if (variableValue < 0.0f) {
                        str = str + "- ";
                        variableValue *= -1.0f;
                    }
                    str = variableValue == 1.0f ? str + string : str + variableValue + f.z + string;
                    z = true;
                }
            }
        }
        if (z) {
            return str;
        }
        return str + le7.h;
    }

    public r8f pickPivot(r8f r8fVar) {
        return pickPivotInVariables(null, r8fVar);
    }

    public void reset() {
        this.a = null;
        this.e.clear();
        this.b = 0.0f;
        this.f = false;
    }

    public String toString() {
        return l();
    }

    @Override // yt8.a
    public void updateFromFinalVariable(yt8 yt8Var, r8f r8fVar, boolean z) {
        if (r8fVar == null || !r8fVar.m) {
            return;
        }
        this.b += r8fVar.f * this.e.get(r8fVar);
        this.e.remove(r8fVar, z);
        if (z) {
            r8fVar.removeFromRow(this);
        }
        if (yt8.x && this.e.getCurrentSize() == 0) {
            this.f = true;
            yt8Var.a = true;
        }
    }

    @Override // yt8.a
    public void updateFromRow(yt8 yt8Var, a70 a70Var, boolean z) {
        this.b += a70Var.b * this.e.use(a70Var, z);
        if (z) {
            a70Var.a.removeFromRow(this);
        }
        if (yt8.x && this.a != null && this.e.getCurrentSize() == 0) {
            this.f = true;
            yt8Var.a = true;
        }
    }

    public void updateFromSynonymVariable(yt8 yt8Var, r8f r8fVar, boolean z) {
        if (r8fVar == null || !r8fVar.Q) {
            return;
        }
        float f = this.e.get(r8fVar);
        this.b += r8fVar.Y * f;
        this.e.remove(r8fVar, z);
        if (z) {
            r8fVar.removeFromRow(this);
        }
        this.e.add(yt8Var.n.d[r8fVar.X], f, z);
        if (yt8.x && this.e.getCurrentSize() == 0) {
            this.f = true;
            yt8Var.a = true;
        }
    }

    @Override // yt8.a
    public void updateFromSystem(yt8 yt8Var) {
        if (yt8Var.g.length == 0) {
            return;
        }
        boolean z = false;
        while (!z) {
            int currentSize = this.e.getCurrentSize();
            for (int i = 0; i < currentSize; i++) {
                r8f variable = this.e.getVariable(i);
                if (variable.d != -1 || variable.m || variable.Q) {
                    this.d.add(variable);
                }
            }
            int size = this.d.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    r8f r8fVar = this.d.get(i2);
                    if (r8fVar.m) {
                        updateFromFinalVariable(yt8Var, r8fVar, true);
                    } else if (r8fVar.Q) {
                        updateFromSynonymVariable(yt8Var, r8fVar, true);
                    } else {
                        updateFromRow(yt8Var, yt8Var.g[r8fVar.d], true);
                    }
                }
                this.d.clear();
            } else {
                z = true;
            }
        }
        if (yt8.x && this.a != null && this.e.getCurrentSize() == 0) {
            this.f = true;
            yt8Var.a = true;
        }
    }

    @Override // yt8.a
    public void addError(r8f r8fVar) {
        int i = r8fVar.e;
        float f = 1.0f;
        if (i != 1) {
            if (i == 2) {
                f = 1000.0f;
            } else if (i == 3) {
                f = 1000000.0f;
            } else if (i == 4) {
                f = 1.0E9f;
            } else if (i == 5) {
                f = 1.0E12f;
            }
        }
        this.e.put(r8fVar, f);
    }

    public a70 createRowEquals(r8f r8fVar, r8f r8fVar2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        if (!z) {
            this.e.put(r8fVar, -1.0f);
            this.e.put(r8fVar2, 1.0f);
        } else {
            this.e.put(r8fVar, 1.0f);
            this.e.put(r8fVar2, -1.0f);
        }
        return this;
    }

    public a70(bk1 bk1Var) {
        this.e = new l60(this, bk1Var);
    }

    public a70 createRowGreaterThan(r8f r8fVar, int i, r8f r8fVar2) {
        this.b = i;
        this.e.put(r8fVar, -1.0f);
        return this;
    }
}
