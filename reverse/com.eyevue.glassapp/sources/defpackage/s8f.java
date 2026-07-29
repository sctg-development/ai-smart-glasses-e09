package defpackage;

import com.blankj.utilcode.util.f;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class s8f implements a70.a {
    public static final boolean n = false;
    public static final boolean o = true;
    public static float p = 0.001f;
    public final int a = -1;
    public int b = 16;
    public int c = 16;
    public int[] d = new int[16];
    public int[] e = new int[16];
    public int[] f = new int[16];
    public float[] g = new float[16];
    public int[] h = new int[16];
    public int[] i = new int[16];
    public int j = 0;
    public int k = -1;
    public final a70 l;
    public final bk1 m;

    public s8f(a70 a70Var, bk1 bk1Var) {
        this.l = a70Var;
        this.m = bk1Var;
        clear();
    }

    private void addToHashMap(r8f r8fVar, int i) {
        int[] iArr;
        int i2 = r8fVar.c % this.c;
        int[] iArr2 = this.d;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            iArr2[i2] = i;
        } else {
            while (true) {
                iArr = this.e;
                int i4 = iArr[i3];
                if (i4 == -1) {
                    break;
                } else {
                    i3 = i4;
                }
            }
            iArr[i3] = i;
        }
        this.e[i] = -1;
    }

    private void addVariable(int i, r8f r8fVar, float f) {
        this.f[i] = r8fVar.c;
        this.g[i] = f;
        this.h[i] = -1;
        this.i[i] = -1;
        r8fVar.addToRow(this.l);
        r8fVar.N++;
        this.j++;
    }

    private void displayHash() {
        for (int i = 0; i < this.c; i++) {
            if (this.d[i] != -1) {
                String str = hashCode() + " hash [" + i + "] => ";
                int i2 = this.d[i];
                boolean z = false;
                while (!z) {
                    str = str + f.z + this.f[i2];
                    int i3 = this.e[i2];
                    if (i3 != -1) {
                        i2 = i3;
                    } else {
                        z = true;
                    }
                }
                System.out.println(str);
            }
        }
    }

    private int findEmptySlot() {
        for (int i = 0; i < this.b; i++) {
            if (this.f[i] == -1) {
                return i;
            }
        }
        return -1;
    }

    private void increaseSize() {
        int i = this.b * 2;
        this.f = Arrays.copyOf(this.f, i);
        this.g = Arrays.copyOf(this.g, i);
        this.h = Arrays.copyOf(this.h, i);
        this.i = Arrays.copyOf(this.i, i);
        this.e = Arrays.copyOf(this.e, i);
        for (int i2 = this.b; i2 < i; i2++) {
            this.f[i2] = -1;
            this.e[i2] = -1;
        }
        this.b = i;
    }

    private void insertVariable(int i, r8f r8fVar, float f) {
        int iFindEmptySlot = findEmptySlot();
        addVariable(iFindEmptySlot, r8fVar, f);
        if (i != -1) {
            this.h[iFindEmptySlot] = i;
            int[] iArr = this.i;
            iArr[iFindEmptySlot] = iArr[i];
            iArr[i] = iFindEmptySlot;
        } else {
            this.h[iFindEmptySlot] = -1;
            if (this.j > 0) {
                this.i[iFindEmptySlot] = this.k;
                this.k = iFindEmptySlot;
            } else {
                this.i[iFindEmptySlot] = -1;
            }
        }
        int i2 = this.i[iFindEmptySlot];
        if (i2 != -1) {
            this.h[i2] = iFindEmptySlot;
        }
        addToHashMap(r8fVar, iFindEmptySlot);
    }

    private void removeFromHashMap(r8f r8fVar) {
        int[] iArr;
        int i;
        int i2 = r8fVar.c;
        int i3 = i2 % this.c;
        int[] iArr2 = this.d;
        int i4 = iArr2[i3];
        if (i4 == -1) {
            return;
        }
        if (this.f[i4] == i2) {
            int[] iArr3 = this.e;
            iArr2[i3] = iArr3[i4];
            iArr3[i4] = -1;
            return;
        }
        while (true) {
            iArr = this.e;
            i = iArr[i4];
            if (i == -1 || this.f[i] == i2) {
                break;
            } else {
                i4 = i;
            }
        }
        if (i == -1 || this.f[i] != i2) {
            return;
        }
        iArr[i4] = iArr[i];
        iArr[i] = -1;
    }

    @Override // a70.a
    public void add(r8f r8fVar, float f, boolean z) {
        float f2 = p;
        if (f <= (-f2) || f >= f2) {
            int iIndexOf = indexOf(r8fVar);
            if (iIndexOf == -1) {
                put(r8fVar, f);
                return;
            }
            float[] fArr = this.g;
            float f3 = fArr[iIndexOf] + f;
            fArr[iIndexOf] = f3;
            float f4 = p;
            if (f3 <= (-f4) || f3 >= f4) {
                return;
            }
            fArr[iIndexOf] = 0.0f;
            remove(r8fVar, z);
        }
    }

    @Override // a70.a
    public void clear() {
        int i = this.j;
        for (int i2 = 0; i2 < i; i2++) {
            r8f variable = getVariable(i2);
            if (variable != null) {
                variable.removeFromRow(this.l);
            }
        }
        for (int i3 = 0; i3 < this.b; i3++) {
            this.f[i3] = -1;
            this.e[i3] = -1;
        }
        for (int i4 = 0; i4 < this.c; i4++) {
            this.d[i4] = -1;
        }
        this.j = 0;
        this.k = -1;
    }

    @Override // a70.a
    public boolean contains(r8f r8fVar) {
        return indexOf(r8fVar) != -1;
    }

    @Override // a70.a
    public void display() {
        int i = this.j;
        System.out.print("{ ");
        for (int i2 = 0; i2 < i; i2++) {
            r8f variable = getVariable(i2);
            if (variable != null) {
                System.out.print(variable + " = " + getVariableValue(i2) + f.z);
            }
        }
        System.out.println(" }");
    }

    @Override // a70.a
    public void divideByAmount(float f) {
        int i = this.j;
        int i2 = this.k;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.g;
            fArr[i2] = fArr[i2] / f;
            i2 = this.i[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // a70.a
    public float get(r8f r8fVar) {
        int iIndexOf = indexOf(r8fVar);
        if (iIndexOf != -1) {
            return this.g[iIndexOf];
        }
        return 0.0f;
    }

    @Override // a70.a
    public int getCurrentSize() {
        return this.j;
    }

    @Override // a70.a
    public r8f getVariable(int i) {
        int i2 = this.j;
        if (i2 == 0) {
            return null;
        }
        int i3 = this.k;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i && i3 != -1) {
                return this.m.d[this.f[i3]];
            }
            i3 = this.i[i3];
            if (i3 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // a70.a
    public float getVariableValue(int i) {
        int i2 = this.j;
        int i3 = this.k;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i) {
                return this.g[i3];
            }
            i3 = this.i[i3];
            if (i3 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // a70.a
    public int indexOf(r8f r8fVar) {
        if (this.j != 0 && r8fVar != null) {
            int i = r8fVar.c;
            int i2 = this.d[i % this.c];
            if (i2 == -1) {
                return -1;
            }
            if (this.f[i2] == i) {
                return i2;
            }
            do {
                i2 = this.e[i2];
                if (i2 == -1) {
                    break;
                }
            } while (this.f[i2] != i);
            if (i2 != -1 && this.f[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // a70.a
    public void invert() {
        int i = this.j;
        int i2 = this.k;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.g;
            fArr[i2] = fArr[i2] * (-1.0f);
            i2 = this.i[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // a70.a
    public void put(r8f r8fVar, float f) {
        float f2 = p;
        if (f > (-f2) && f < f2) {
            remove(r8fVar, true);
            return;
        }
        if (this.j == 0) {
            addVariable(0, r8fVar, f);
            addToHashMap(r8fVar, 0);
            this.k = 0;
            return;
        }
        int iIndexOf = indexOf(r8fVar);
        if (iIndexOf != -1) {
            this.g[iIndexOf] = f;
            return;
        }
        if (this.j + 1 >= this.b) {
            increaseSize();
        }
        int i = this.j;
        int i2 = this.k;
        int i3 = -1;
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = this.f[i2];
            int i6 = r8fVar.c;
            if (i5 == i6) {
                this.g[i2] = f;
                return;
            }
            if (i5 < i6) {
                i3 = i2;
            }
            i2 = this.i[i2];
            if (i2 == -1) {
                break;
            }
        }
        insertVariable(i3, r8fVar, f);
    }

    @Override // a70.a
    public float remove(r8f r8fVar, boolean z) {
        int iIndexOf = indexOf(r8fVar);
        if (iIndexOf == -1) {
            return 0.0f;
        }
        removeFromHashMap(r8fVar);
        float f = this.g[iIndexOf];
        if (this.k == iIndexOf) {
            this.k = this.i[iIndexOf];
        }
        this.f[iIndexOf] = -1;
        int[] iArr = this.h;
        int i = iArr[iIndexOf];
        if (i != -1) {
            int[] iArr2 = this.i;
            iArr2[i] = iArr2[iIndexOf];
        }
        int i2 = this.i[iIndexOf];
        if (i2 != -1) {
            iArr[i2] = iArr[iIndexOf];
        }
        this.j--;
        r8fVar.N--;
        if (z) {
            r8fVar.removeFromRow(this.l);
        }
        return f;
    }

    @Override // a70.a
    public int sizeInBytes() {
        return 0;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i = this.j;
        for (int i2 = 0; i2 < i; i2++) {
            r8f variable = getVariable(i2);
            if (variable != null) {
                String str2 = str + variable + " = " + getVariableValue(i2) + f.z;
                int iIndexOf = indexOf(variable);
                String str3 = str2 + "[p: ";
                String str4 = (this.h[iIndexOf] != -1 ? str3 + this.m.d[this.f[this.h[iIndexOf]]] : str3 + "none") + ", n: ";
                str = (this.i[iIndexOf] != -1 ? str4 + this.m.d[this.f[this.i[iIndexOf]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }

    @Override // a70.a
    public float use(a70 a70Var, boolean z) {
        float f = get(a70Var.a);
        remove(a70Var.a, z);
        s8f s8fVar = (s8f) a70Var.e;
        int currentSize = s8fVar.getCurrentSize();
        int i = 0;
        int i2 = 0;
        while (i < currentSize) {
            int i3 = s8fVar.f[i2];
            if (i3 != -1) {
                add(this.m.d[i3], s8fVar.g[i2] * f, z);
                i++;
            }
            i2++;
        }
        return f;
    }
}
