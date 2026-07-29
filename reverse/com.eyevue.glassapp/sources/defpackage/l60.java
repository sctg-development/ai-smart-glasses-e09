package defpackage;

import com.blankj.utilcode.util.f;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class l60 implements a70.a {
    public static final boolean l = false;
    public static final int m = -1;
    public static final boolean n = false;
    public static float o = 0.001f;
    public final a70 b;
    public final bk1 c;
    public int a = 0;
    public int d = 8;
    public r8f e = null;
    public int[] f = new int[8];
    public int[] g = new int[8];
    public float[] h = new float[8];
    public int i = -1;
    public int j = -1;
    public boolean k = false;

    public l60(a70 a70Var, bk1 bk1Var) {
        this.b = a70Var;
        this.c = bk1Var;
    }

    public r8f a() {
        r8f r8fVar = this.e;
        if (r8fVar != null) {
            return r8fVar;
        }
        int i = this.i;
        r8f r8fVar2 = null;
        for (int i2 = 0; i != -1 && i2 < this.a; i2++) {
            if (this.h[i] < 0.0f) {
                r8f r8fVar3 = this.c.d[this.f[i]];
                if (r8fVar2 == null || r8fVar2.e < r8fVar3.e) {
                    r8fVar2 = r8fVar3;
                }
            }
            i = this.g[i];
        }
        return r8fVar2;
    }

    @Override // a70.a
    public void add(r8f r8fVar, float f, boolean z) {
        float f2 = o;
        if (f <= (-f2) || f >= f2) {
            int i = this.i;
            if (i == -1) {
                this.i = 0;
                this.h[0] = f;
                this.f[0] = r8fVar.c;
                this.g[0] = -1;
                r8fVar.N++;
                r8fVar.addToRow(this.b);
                this.a++;
                if (this.k) {
                    return;
                }
                int i2 = this.j + 1;
                this.j = i2;
                int[] iArr = this.f;
                if (i2 >= iArr.length) {
                    this.k = true;
                    this.j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i3 = -1;
            for (int i4 = 0; i != -1 && i4 < this.a; i4++) {
                int i5 = this.f[i];
                int i6 = r8fVar.c;
                if (i5 == i6) {
                    float[] fArr = this.h;
                    float f3 = fArr[i] + f;
                    float f4 = o;
                    if (f3 > (-f4) && f3 < f4) {
                        f3 = 0.0f;
                    }
                    fArr[i] = f3;
                    if (f3 == 0.0f) {
                        if (i == this.i) {
                            this.i = this.g[i];
                        } else {
                            int[] iArr2 = this.g;
                            iArr2[i3] = iArr2[i];
                        }
                        if (z) {
                            r8fVar.removeFromRow(this.b);
                        }
                        if (this.k) {
                            this.j = i;
                        }
                        r8fVar.N--;
                        this.a--;
                        return;
                    }
                    return;
                }
                if (i5 < i6) {
                    i3 = i;
                }
                i = this.g[i];
            }
            int length = this.j;
            int i7 = length + 1;
            if (this.k) {
                int[] iArr3 = this.f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i7;
            }
            int[] iArr4 = this.f;
            if (length >= iArr4.length && this.a < iArr4.length) {
                int i8 = 0;
                while (true) {
                    int[] iArr5 = this.f;
                    if (i8 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i8] == -1) {
                        length = i8;
                        break;
                    }
                    i8++;
                }
            }
            int[] iArr6 = this.f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i9 = this.d * 2;
                this.d = i9;
                this.k = false;
                this.j = length - 1;
                this.h = Arrays.copyOf(this.h, i9);
                this.f = Arrays.copyOf(this.f, this.d);
                this.g = Arrays.copyOf(this.g, this.d);
            }
            this.f[length] = r8fVar.c;
            this.h[length] = f;
            if (i3 != -1) {
                int[] iArr7 = this.g;
                iArr7[length] = iArr7[i3];
                iArr7[i3] = length;
            } else {
                this.g[length] = this.i;
                this.i = length;
            }
            r8fVar.N++;
            r8fVar.addToRow(this.b);
            this.a++;
            if (!this.k) {
                this.j++;
            }
            int i10 = this.j;
            int[] iArr8 = this.f;
            if (i10 >= iArr8.length) {
                this.k = true;
                this.j = iArr8.length - 1;
            }
        }
    }

    public boolean b() {
        int i = this.i;
        for (int i2 = 0; i != -1 && i2 < this.a; i2++) {
            if (this.h[i] > 0.0f) {
                return true;
            }
            i = this.g[i];
        }
        return false;
    }

    @Override // a70.a
    public final void clear() {
        int i = this.i;
        for (int i2 = 0; i != -1 && i2 < this.a; i2++) {
            r8f r8fVar = this.c.d[this.f[i]];
            if (r8fVar != null) {
                r8fVar.removeFromRow(this.b);
            }
            i = this.g[i];
        }
        this.i = -1;
        this.j = -1;
        this.k = false;
        this.a = 0;
    }

    @Override // a70.a
    public boolean contains(r8f r8fVar) {
        int i = this.i;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.a; i2++) {
            if (this.f[i] == r8fVar.c) {
                return true;
            }
            i = this.g[i];
        }
        return false;
    }

    @Override // a70.a
    public void display() {
        int i = this.a;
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
        int i = this.i;
        for (int i2 = 0; i != -1 && i2 < this.a; i2++) {
            float[] fArr = this.h;
            fArr[i] = fArr[i] / f;
            i = this.g[i];
        }
    }

    @Override // a70.a
    public final float get(r8f r8fVar) {
        int i = this.i;
        for (int i2 = 0; i != -1 && i2 < this.a; i2++) {
            if (this.f[i] == r8fVar.c) {
                return this.h[i];
            }
            i = this.g[i];
        }
        return 0.0f;
    }

    @Override // a70.a
    public int getCurrentSize() {
        return this.a;
    }

    public int getHead() {
        return this.i;
    }

    public final int getId(int i) {
        return this.f[i];
    }

    public final int getNextIndice(int i) {
        return this.g[i];
    }

    public final float getValue(int i) {
        return this.h[i];
    }

    @Override // a70.a
    public r8f getVariable(int i) {
        int i2 = this.i;
        for (int i3 = 0; i2 != -1 && i3 < this.a; i3++) {
            if (i3 == i) {
                return this.c.d[this.f[i2]];
            }
            i2 = this.g[i2];
        }
        return null;
    }

    @Override // a70.a
    public float getVariableValue(int i) {
        int i2 = this.i;
        for (int i3 = 0; i2 != -1 && i3 < this.a; i3++) {
            if (i3 == i) {
                return this.h[i2];
            }
            i2 = this.g[i2];
        }
        return 0.0f;
    }

    @Override // a70.a
    public int indexOf(r8f r8fVar) {
        int i = this.i;
        if (i == -1) {
            return -1;
        }
        for (int i2 = 0; i != -1 && i2 < this.a; i2++) {
            if (this.f[i] == r8fVar.c) {
                return i;
            }
            i = this.g[i];
        }
        return -1;
    }

    @Override // a70.a
    public void invert() {
        int i = this.i;
        for (int i2 = 0; i != -1 && i2 < this.a; i2++) {
            float[] fArr = this.h;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.g[i];
        }
    }

    @Override // a70.a
    public final void put(r8f r8fVar, float f) {
        if (f == 0.0f) {
            remove(r8fVar, true);
            return;
        }
        int i = this.i;
        if (i == -1) {
            this.i = 0;
            this.h[0] = f;
            this.f[0] = r8fVar.c;
            this.g[0] = -1;
            r8fVar.N++;
            r8fVar.addToRow(this.b);
            this.a++;
            if (this.k) {
                return;
            }
            int i2 = this.j + 1;
            this.j = i2;
            int[] iArr = this.f;
            if (i2 >= iArr.length) {
                this.k = true;
                this.j = iArr.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.a; i4++) {
            int i5 = this.f[i];
            int i6 = r8fVar.c;
            if (i5 == i6) {
                this.h[i] = f;
                return;
            }
            if (i5 < i6) {
                i3 = i;
            }
            i = this.g[i];
        }
        int length = this.j;
        int i7 = length + 1;
        if (this.k) {
            int[] iArr2 = this.f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i7;
        }
        int[] iArr3 = this.f;
        if (length >= iArr3.length && this.a < iArr3.length) {
            int i8 = 0;
            while (true) {
                int[] iArr4 = this.f;
                if (i8 >= iArr4.length) {
                    break;
                }
                if (iArr4[i8] == -1) {
                    length = i8;
                    break;
                }
                i8++;
            }
        }
        int[] iArr5 = this.f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i9 = this.d * 2;
            this.d = i9;
            this.k = false;
            this.j = length - 1;
            this.h = Arrays.copyOf(this.h, i9);
            this.f = Arrays.copyOf(this.f, this.d);
            this.g = Arrays.copyOf(this.g, this.d);
        }
        this.f[length] = r8fVar.c;
        this.h[length] = f;
        if (i3 != -1) {
            int[] iArr6 = this.g;
            iArr6[length] = iArr6[i3];
            iArr6[i3] = length;
        } else {
            this.g[length] = this.i;
            this.i = length;
        }
        r8fVar.N++;
        r8fVar.addToRow(this.b);
        int i10 = this.a + 1;
        this.a = i10;
        if (!this.k) {
            this.j++;
        }
        int[] iArr7 = this.f;
        if (i10 >= iArr7.length) {
            this.k = true;
        }
        if (this.j >= iArr7.length) {
            this.k = true;
            this.j = iArr7.length - 1;
        }
    }

    @Override // a70.a
    public final float remove(r8f r8fVar, boolean z) {
        if (this.e == r8fVar) {
            this.e = null;
        }
        int i = this.i;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.a) {
            if (this.f[i] == r8fVar.c) {
                if (i == this.i) {
                    this.i = this.g[i];
                } else {
                    int[] iArr = this.g;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    r8fVar.removeFromRow(this.b);
                }
                r8fVar.N--;
                this.a--;
                this.f[i] = -1;
                if (this.k) {
                    this.j = i;
                }
                return this.h[i];
            }
            i2++;
            i3 = i;
            i = this.g[i];
        }
        return 0.0f;
    }

    @Override // a70.a
    public int sizeInBytes() {
        return (this.f.length * 12) + 36;
    }

    public String toString() {
        int i = this.i;
        String str = "";
        for (int i2 = 0; i != -1 && i2 < this.a; i2++) {
            str = ((str + " -> ") + this.h[i] + " : ") + this.c.d[this.f[i]];
            i = this.g[i];
        }
        return str;
    }

    @Override // a70.a
    public float use(a70 a70Var, boolean z) {
        float f = get(a70Var.a);
        remove(a70Var.a, z);
        a70.a aVar = a70Var.e;
        int currentSize = aVar.getCurrentSize();
        for (int i = 0; i < currentSize; i++) {
            r8f variable = aVar.getVariable(i);
            add(variable, aVar.get(variable) * f, z);
        }
        return f;
    }
}
