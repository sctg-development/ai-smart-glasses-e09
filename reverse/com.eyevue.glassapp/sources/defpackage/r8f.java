package defpackage;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class r8f implements Comparable<r8f> {
    public static final boolean g1 = false;
    public static final boolean h1 = false;
    public static final int i1 = 0;
    public static final int j1 = 1;
    public static final int k1 = 2;
    public static final int l1 = 3;
    public static final int m1 = 4;
    public static final int n1 = 5;
    public static final int o1 = 6;
    public static final int p1 = 7;
    public static final int q1 = 8;
    public static int r1 = 1;
    public static int s1 = 1;
    public static int t1 = 1;
    public static int u1 = 1;
    public static int v1 = 1;
    public static final int w1 = 9;
    public float[] C;
    public float[] F;
    public b H;
    public a70[] L;
    public int M;
    public int N;
    public boolean Q;
    public int X;
    public float Y;
    public HashSet<a70> Z;
    public boolean a;
    public String b;
    public int c;
    public int d;
    public int e;
    public float f;
    public boolean m;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.UNRESTRICTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.CONSTANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.SLACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum b {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public r8f(String str, b bVar) {
        this.c = -1;
        this.d = -1;
        this.e = 0;
        this.m = false;
        this.C = new float[9];
        this.F = new float[9];
        this.L = new a70[16];
        this.M = 0;
        this.N = 0;
        this.Q = false;
        this.X = -1;
        this.Y = 0.0f;
        this.Z = null;
        this.b = str;
        this.H = bVar;
    }

    public static void b() {
        s1++;
    }

    private static String getUniqueName(b bVar, String str) {
        if (str != null) {
            return str + s1;
        }
        int i = a.a[bVar.ordinal()];
        if (i == 1) {
            StringBuilder sb = new StringBuilder();
            sb.append("U");
            int i2 = t1 + 1;
            t1 = i2;
            sb.append(i2);
            return sb.toString();
        }
        if (i == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("C");
            int i3 = u1 + 1;
            u1 = i3;
            sb2.append(i3);
            return sb2.toString();
        }
        if (i == 3) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(b15.R4);
            int i4 = r1 + 1;
            r1 = i4;
            sb3.append(i4);
            return sb3.toString();
        }
        if (i == 4) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("e");
            int i5 = s1 + 1;
            s1 = i5;
            sb4.append(i5);
            return sb4.toString();
        }
        if (i != 5) {
            throw new AssertionError(bVar.name());
        }
        StringBuilder sb5 = new StringBuilder();
        sb5.append(b15.X4);
        int i6 = v1 + 1;
        v1 = i6;
        sb5.append(i6);
        return sb5.toString();
    }

    public void a() {
        for (int i = 0; i < 9; i++) {
            this.C[i] = 0.0f;
        }
    }

    public final void addToRow(a70 a70Var) {
        int i = 0;
        while (true) {
            int i2 = this.M;
            if (i >= i2) {
                a70[] a70VarArr = this.L;
                if (i2 >= a70VarArr.length) {
                    this.L = (a70[]) Arrays.copyOf(a70VarArr, a70VarArr.length * 2);
                }
                a70[] a70VarArr2 = this.L;
                int i3 = this.M;
                a70VarArr2[i3] = a70Var;
                this.M = i3 + 1;
                return;
            }
            if (this.L[i] == a70Var) {
                return;
            } else {
                i++;
            }
        }
    }

    public String c() {
        String str = this + "[";
        boolean z = false;
        boolean z2 = true;
        for (int i = 0; i < this.C.length; i++) {
            String str2 = str + this.C[i];
            float[] fArr = this.C;
            float f = fArr[i];
            if (f > 0.0f) {
                z = false;
            } else if (f < 0.0f) {
                z = true;
            }
            if (f != 0.0f) {
                z2 = false;
            }
            str = i < fArr.length - 1 ? str2 + ", " : str2 + "] ";
        }
        if (z) {
            str = str + " (-)";
        }
        if (!z2) {
            return str;
        }
        return str + " (*)";
    }

    public String getName() {
        return this.b;
    }

    public final void removeFromRow(a70 a70Var) {
        int i = this.M;
        int i2 = 0;
        while (i2 < i) {
            if (this.L[i2] == a70Var) {
                while (i2 < i - 1) {
                    a70[] a70VarArr = this.L;
                    int i3 = i2 + 1;
                    a70VarArr[i2] = a70VarArr[i3];
                    i2 = i3;
                }
                this.M--;
                return;
            }
            i2++;
        }
    }

    public void reset() {
        this.b = null;
        this.H = b.UNKNOWN;
        this.e = 0;
        this.c = -1;
        this.d = -1;
        this.f = 0.0f;
        this.m = false;
        this.Q = false;
        this.X = -1;
        this.Y = 0.0f;
        int i = this.M;
        for (int i2 = 0; i2 < i; i2++) {
            this.L[i2] = null;
        }
        this.M = 0;
        this.N = 0;
        this.a = false;
        Arrays.fill(this.F, 0.0f);
    }

    public void setFinalValue(yt8 yt8Var, float f) {
        this.f = f;
        this.m = true;
        this.Q = false;
        this.X = -1;
        this.Y = 0.0f;
        int i = this.M;
        this.d = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.L[i2].updateFromFinalVariable(yt8Var, this, false);
        }
        this.M = 0;
    }

    public void setName(String str) {
        this.b = str;
    }

    public void setSynonym(yt8 yt8Var, r8f r8fVar, float f) {
        this.Q = true;
        this.X = r8fVar.c;
        this.Y = f;
        int i = this.M;
        this.d = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.L[i2].updateFromSynonymVariable(yt8Var, this, false);
        }
        this.M = 0;
        yt8Var.displayReadableRows();
    }

    public void setType(b bVar, String str) {
        this.H = bVar;
    }

    public String toString() {
        if (this.b != null) {
            return "" + this.b;
        }
        return "" + this.c;
    }

    public final void updateReferencesWithNewDefinition(yt8 yt8Var, a70 a70Var) {
        int i = this.M;
        for (int i2 = 0; i2 < i; i2++) {
            this.L[i2].updateFromRow(yt8Var, a70Var, false);
        }
        this.M = 0;
    }

    @Override // java.lang.Comparable
    public int compareTo(r8f r8fVar) {
        return this.c - r8fVar.c;
    }

    public r8f(b bVar, String str) {
        this.c = -1;
        this.d = -1;
        this.e = 0;
        this.m = false;
        this.C = new float[9];
        this.F = new float[9];
        this.L = new a70[16];
        this.M = 0;
        this.N = 0;
        this.Q = false;
        this.X = -1;
        this.Y = 0.0f;
        this.Z = null;
        this.H = bVar;
    }
}
