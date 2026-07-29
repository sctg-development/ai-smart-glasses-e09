package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.arthenica.ffmpegkit.StreamInformation;
import defpackage.b15;
import defpackage.dn4;
import defpackage.fw8;
import defpackage.g77;
import defpackage.itg;
import defpackage.iu2;
import defpackage.j43;
import defpackage.j9h;
import defpackage.li3;
import defpackage.nrf;
import defpackage.rc4;
import defpackage.x88;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public static final int A = 1;
    public static final int A0 = 29;
    public static final int A1 = 81;
    public static final int B = 0;
    public static final int B0 = 30;
    public static final int B1 = 82;
    public static final int C = 1;
    public static final int C0 = 31;
    public static final int C1 = 83;
    public static final int D = 0;
    public static final int D0 = 32;
    public static final int D1 = 84;
    public static final int E = 4;
    public static final int E0 = 33;
    public static final int E1 = 85;
    public static final int F = 8;
    public static final int F0 = 34;
    public static final int F1 = 86;
    public static final int G = 1;
    public static final int G0 = 35;
    public static final int G1 = 87;
    public static final int H = 2;
    public static final int H0 = 36;
    public static final int H1 = 88;
    public static final int I = 3;
    public static final int I0 = 37;
    public static final int I1 = 89;
    public static final int J = 4;
    public static final int J0 = 38;
    public static final int J1 = 90;
    public static final int K = 5;
    public static final int K0 = 39;
    public static final int K1 = 91;
    public static final int L = 6;
    public static final int L0 = 40;
    public static final int L1 = 92;
    public static final int M = 7;
    public static final int M0 = 41;
    public static final int M1 = 93;
    public static final int N = 8;
    public static final int N0 = 42;
    public static final int N1 = 94;
    public static final int O = 0;
    public static final int O0 = 43;
    public static final int O1 = 95;
    public static final int P = 1;
    public static final int P0 = 44;
    public static final int P1 = 96;
    public static final int Q = 0;
    public static final int Q0 = 45;
    public static final int Q1 = 97;
    public static final int R = 1;
    public static final int R0 = 46;
    public static final int R1 = 98;
    public static final int S = 2;
    public static final int S0 = 47;
    public static final int S1 = 99;
    public static final boolean T = false;
    public static final int T0 = 48;
    public static final String T1 = "weight";
    public static final int U0 = 49;
    public static final String U1 = "ratio";
    public static final int V = 1;
    public static final int V0 = 50;
    public static final String V1 = "parent";
    public static final int W0 = 51;
    public static final int X0 = 52;
    public static final int Y = 1;
    public static final int Y0 = 53;
    public static final int Z = 2;
    public static final int Z0 = 54;
    public static final int a0 = 3;
    public static final int a1 = 55;
    public static final int b0 = 4;
    public static final int b1 = 56;
    public static final int c0 = 5;
    public static final int c1 = 57;
    public static final int d0 = 6;
    public static final int d1 = 58;
    public static final int e0 = 7;
    public static final int e1 = 59;
    public static final int f0 = 8;
    public static final int f1 = 60;
    public static final int g0 = 9;
    public static final int g1 = 61;
    public static final String h = "ConstraintSet";
    public static final int h0 = 10;
    public static final int h1 = 62;
    public static final String i = "XML parser error must be within a Constraint ";
    public static final int i0 = 11;
    public static final int i1 = 63;
    public static final int j = -1;
    public static final int j0 = 12;
    public static final int j1 = 64;
    public static final int k = -2;
    public static final int k0 = 13;
    public static final int k1 = 65;
    public static final int l = -3;
    public static final int l0 = 14;
    public static final int l1 = 66;
    public static final int m = -4;
    public static final int m0 = 15;
    public static final int m1 = 67;
    public static final int n = 0;
    public static final int n0 = 16;
    public static final int n1 = 68;
    public static final int o = 1;
    public static final int o0 = 17;
    public static final int o1 = 69;
    public static final int p = 2;
    public static final int p0 = 18;
    public static final int p1 = 70;
    public static final int q = 3;
    public static final int q0 = 19;
    public static final int q1 = 71;
    public static final int r = 4;
    public static final int r0 = 20;
    public static final int r1 = 72;
    public static final int s = -1;
    public static final int s0 = 21;
    public static final int s1 = 73;
    public static final int t = 0;
    public static final int t0 = 22;
    public static final int t1 = 74;
    public static final int u = -2;
    public static final int u0 = 23;
    public static final int u1 = 75;
    public static final int v = 1;
    public static final int v0 = 24;
    public static final int v1 = 76;
    public static final int w = 0;
    public static final int w0 = 25;
    public static final int w1 = 77;
    public static final int x = 2;
    public static final int x0 = 26;
    public static final int x1 = 78;
    public static final int y = 0;
    public static final int y0 = 27;
    public static final int y1 = 79;
    public static final int z = 0;
    public static final int z0 = 28;
    public static final int z1 = 80;
    public boolean a;
    public String b;
    public String c = "";
    public int d = 0;
    public HashMap<String, androidx.constraintlayout.widget.a> e = new HashMap<>();
    public boolean f = true;
    public HashMap<Integer, a> g = new HashMap<>();
    public static final int[] U = {0, 4, 8};
    public static SparseIntArray W = new SparseIntArray();
    public static SparseIntArray X = new SparseIntArray();

    public static class a {
        public int a;
        public String b;
        public final C0123d c = new C0123d();
        public final c d = new c();
        public final b e = new b();
        public final e f = new e();
        public HashMap<String, androidx.constraintlayout.widget.a> g = new HashMap<>();
        public C0122a h;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$a$a, reason: collision with other inner class name */
        public static class C0122a {
            public static final int m = 4;
            public static final int n = 10;
            public static final int o = 10;
            public static final int p = 5;
            public int[] a = new int[10];
            public int[] b = new int[10];
            public int c = 0;
            public int[] d = new int[10];
            public float[] e = new float[10];
            public int f = 0;
            public int[] g = new int[5];
            public String[] h = new String[5];
            public int i = 0;
            public int[] j = new int[4];
            public boolean[] k = new boolean[4];
            public int l = 0;

            public void a(int type, float value) {
                int i = this.f;
                int[] iArr = this.d;
                if (i >= iArr.length) {
                    this.d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.e;
                    this.e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.d;
                int i2 = this.f;
                iArr2[i2] = type;
                float[] fArr2 = this.e;
                this.f = i2 + 1;
                fArr2[i2] = value;
            }

            public void b(int type, int value) {
                int i = this.c;
                int[] iArr = this.a;
                if (i >= iArr.length) {
                    this.a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.b;
                    this.b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.a;
                int i2 = this.c;
                iArr3[i2] = type;
                int[] iArr4 = this.b;
                this.c = i2 + 1;
                iArr4[i2] = value;
            }

            public void c(int type, String value) {
                int i = this.i;
                int[] iArr = this.g;
                if (i >= iArr.length) {
                    this.g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.h;
                    this.h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.g;
                int i2 = this.i;
                iArr2[i2] = type;
                String[] strArr2 = this.h;
                this.i = i2 + 1;
                strArr2[i2] = value;
            }

            public void d(int type, boolean value) {
                int i = this.l;
                int[] iArr = this.j;
                if (i >= iArr.length) {
                    this.j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.k;
                    this.k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.j;
                int i2 = this.l;
                iArr2[i2] = type;
                boolean[] zArr2 = this.k;
                this.l = i2 + 1;
                zArr2[i2] = value;
            }

            public void e(a c) {
                for (int i = 0; i < this.c; i++) {
                    d.setDeltaValue(c, this.a[i], this.b[i]);
                }
                for (int i2 = 0; i2 < this.f; i2++) {
                    d.setDeltaValue(c, this.d[i2], this.e[i2]);
                }
                for (int i3 = 0; i3 < this.i; i3++) {
                    d.setDeltaValue(c, this.g[i3], this.h[i3]);
                }
                for (int i4 = 0; i4 < this.l; i4++) {
                    d.setDeltaValue(c, this.j[i4], this.k[i4]);
                }
            }

            @nrf({"LogConditional"})
            public void f(String tag) {
                for (int i = 0; i < this.c; i++) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.a[i]);
                    sb.append(" = ");
                    sb.append(this.b[i]);
                }
                for (int i2 = 0; i2 < this.f; i2++) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.d[i2]);
                    sb2.append(" = ");
                    sb2.append(this.e[i2]);
                }
                for (int i3 = 0; i3 < this.i; i3++) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(this.g[i3]);
                    sb3.append(" = ");
                    sb3.append(this.h[i3]);
                }
                for (int i4 = 0; i4 < this.l; i4++) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(this.j[i4]);
                    sb4.append(" = ");
                    sb4.append(this.k[i4]);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fillFrom(int viewId, ConstraintLayout.b param) {
            this.a = viewId;
            b bVar = this.e;
            bVar.j = param.e;
            bVar.k = param.f;
            bVar.l = param.g;
            bVar.m = param.h;
            bVar.n = param.i;
            bVar.o = param.j;
            bVar.p = param.k;
            bVar.q = param.l;
            bVar.r = param.m;
            bVar.s = param.n;
            bVar.t = param.o;
            bVar.u = param.s;
            bVar.v = param.t;
            bVar.w = param.u;
            bVar.x = param.v;
            bVar.y = param.G;
            bVar.z = param.H;
            bVar.A = param.I;
            bVar.B = param.p;
            bVar.C = param.q;
            bVar.D = param.r;
            bVar.E = param.X;
            bVar.F = param.Y;
            bVar.G = param.Z;
            bVar.h = param.c;
            bVar.f = param.a;
            bVar.g = param.b;
            bVar.d = ((ViewGroup.MarginLayoutParams) param).width;
            bVar.e = ((ViewGroup.MarginLayoutParams) param).height;
            bVar.H = ((ViewGroup.MarginLayoutParams) param).leftMargin;
            bVar.I = ((ViewGroup.MarginLayoutParams) param).rightMargin;
            bVar.J = ((ViewGroup.MarginLayoutParams) param).topMargin;
            bVar.K = ((ViewGroup.MarginLayoutParams) param).bottomMargin;
            bVar.N = param.D;
            bVar.V = param.M;
            bVar.W = param.L;
            bVar.Y = param.O;
            bVar.X = param.N;
            bVar.n0 = param.a0;
            bVar.o0 = param.b0;
            bVar.Z = param.P;
            bVar.a0 = param.Q;
            bVar.b0 = param.T;
            bVar.c0 = param.U;
            bVar.d0 = param.R;
            bVar.e0 = param.S;
            bVar.f0 = param.V;
            bVar.g0 = param.W;
            bVar.m0 = param.c0;
            bVar.P = param.x;
            bVar.R = param.z;
            bVar.O = param.w;
            bVar.Q = param.y;
            bVar.T = param.A;
            bVar.S = param.B;
            bVar.U = param.C;
            bVar.q0 = param.d0;
            bVar.L = param.getMarginEnd();
            this.e.M = param.getMarginStart();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fillFromConstraints(ConstraintHelper helper, int viewId, Constraints.a param) {
            fillFromConstraints(viewId, param);
            if (helper instanceof Barrier) {
                b bVar = this.e;
                bVar.j0 = 1;
                Barrier barrier = (Barrier) helper;
                bVar.h0 = barrier.getType();
                this.e.k0 = barrier.getReferencedIds();
                this.e.i0 = barrier.getMargin();
            }
        }

        private androidx.constraintlayout.widget.a get(String attributeName, androidx.constraintlayout.widget.a.b attributeType) {
            if (!this.g.containsKey(attributeName)) {
                androidx.constraintlayout.widget.a aVar = new androidx.constraintlayout.widget.a(attributeName, attributeType);
                this.g.put(attributeName, aVar);
                return aVar;
            }
            androidx.constraintlayout.widget.a aVar2 = this.g.get(attributeName);
            if (aVar2.getType() == attributeType) {
                return aVar2;
            }
            throw new IllegalArgumentException("ConstraintAttribute is already a " + aVar2.getType().name());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setColorValue(String attributeName, int value) {
            get(attributeName, androidx.constraintlayout.widget.a.b.COLOR_TYPE).setColorValue(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFloatValue(String attributeName, float value) {
            get(attributeName, androidx.constraintlayout.widget.a.b.FLOAT_TYPE).setFloatValue(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIntValue(String attributeName, int value) {
            get(attributeName, androidx.constraintlayout.widget.a.b.INT_TYPE).setIntValue(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStringValue(String attributeName, String value) {
            get(attributeName, androidx.constraintlayout.widget.a.b.STRING_TYPE).setStringValue(value);
        }

        public void applyDelta(a c) {
            C0122a c0122a = this.h;
            if (c0122a != null) {
                c0122a.e(c);
            }
        }

        public void applyTo(ConstraintLayout.b param) {
            b bVar = this.e;
            param.e = bVar.j;
            param.f = bVar.k;
            param.g = bVar.l;
            param.h = bVar.m;
            param.i = bVar.n;
            param.j = bVar.o;
            param.k = bVar.p;
            param.l = bVar.q;
            param.m = bVar.r;
            param.n = bVar.s;
            param.o = bVar.t;
            param.s = bVar.u;
            param.t = bVar.v;
            param.u = bVar.w;
            param.v = bVar.x;
            ((ViewGroup.MarginLayoutParams) param).leftMargin = bVar.H;
            ((ViewGroup.MarginLayoutParams) param).rightMargin = bVar.I;
            ((ViewGroup.MarginLayoutParams) param).topMargin = bVar.J;
            ((ViewGroup.MarginLayoutParams) param).bottomMargin = bVar.K;
            param.A = bVar.T;
            param.B = bVar.S;
            param.x = bVar.P;
            param.z = bVar.R;
            param.G = bVar.y;
            param.H = bVar.z;
            param.p = bVar.B;
            param.q = bVar.C;
            param.r = bVar.D;
            param.I = bVar.A;
            param.X = bVar.E;
            param.Y = bVar.F;
            param.M = bVar.V;
            param.L = bVar.W;
            param.O = bVar.Y;
            param.N = bVar.X;
            param.a0 = bVar.n0;
            param.b0 = bVar.o0;
            param.P = bVar.Z;
            param.Q = bVar.a0;
            param.T = bVar.b0;
            param.U = bVar.c0;
            param.R = bVar.d0;
            param.S = bVar.e0;
            param.V = bVar.f0;
            param.W = bVar.g0;
            param.Z = bVar.G;
            param.c = bVar.h;
            param.a = bVar.f;
            param.b = bVar.g;
            ((ViewGroup.MarginLayoutParams) param).width = bVar.d;
            ((ViewGroup.MarginLayoutParams) param).height = bVar.e;
            String str = bVar.m0;
            if (str != null) {
                param.c0 = str;
            }
            param.d0 = bVar.q0;
            param.setMarginStart(bVar.M);
            param.setMarginEnd(this.e.L);
            param.validate();
        }

        public void printDelta(String tag) {
            C0122a c0122a = this.h;
            if (c0122a != null) {
                c0122a.f(tag);
            }
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public a m730clone() {
            a aVar = new a();
            aVar.e.copyFrom(this.e);
            aVar.d.copyFrom(this.d);
            aVar.c.copyFrom(this.c);
            aVar.f.copyFrom(this.f);
            aVar.a = this.a;
            aVar.h = this.h;
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void fillFromConstraints(int viewId, Constraints.a param) {
            fillFrom(viewId, param);
            this.c.d = param.V0;
            e eVar = this.f;
            eVar.b = param.Y0;
            eVar.c = param.Z0;
            eVar.d = param.a1;
            eVar.e = param.b1;
            eVar.f = param.c1;
            eVar.g = param.d1;
            eVar.h = param.e1;
            eVar.j = param.f1;
            eVar.k = param.g1;
            eVar.l = param.h1;
            eVar.n = param.X0;
            eVar.m = param.W0;
        }
    }

    public static class b {
        public static final int A0 = 7;
        public static final int A1 = 82;
        public static final int B0 = 8;
        public static final int B1 = 83;
        public static final int C0 = 9;
        public static final int C1 = 84;
        public static final int D0 = 10;
        public static final int D1 = 85;
        public static final int E0 = 11;
        public static final int E1 = 86;
        public static final int F0 = 12;
        public static final int F1 = 87;
        public static final int G0 = 13;
        public static final int G1 = 88;
        public static final int H0 = 14;
        public static final int H1 = 89;
        public static final int I0 = 15;
        public static final int I1 = 90;
        public static final int J0 = 16;
        public static final int J1 = 91;
        public static final int K0 = 17;
        public static final int L0 = 18;
        public static final int M0 = 19;
        public static final int N0 = 20;
        public static final int O0 = 21;
        public static final int P0 = 22;
        public static final int Q0 = 23;
        public static final int R0 = 24;
        public static final int S0 = 25;
        public static final int T0 = 26;
        public static final int U0 = 27;
        public static final int V0 = 28;
        public static final int W0 = 29;
        public static final int X0 = 30;
        public static final int Y0 = 31;
        public static final int Z0 = 32;
        public static final int a1 = 33;
        public static final int b1 = 34;
        public static final int c1 = 35;
        public static final int d1 = 36;
        public static final int e1 = 37;
        public static final int f1 = 38;
        public static final int g1 = 39;
        public static final int h1 = 40;
        public static final int i1 = 41;
        public static final int j1 = 42;
        public static final int k1 = 61;
        public static final int l1 = 62;
        public static final int m1 = 63;
        public static final int n1 = 69;
        public static final int o1 = 70;
        public static final int p1 = 71;
        public static final int q1 = 72;
        public static final int r0 = -1;
        public static final int r1 = 73;
        public static final int s0 = Integer.MIN_VALUE;
        public static final int s1 = 74;
        public static SparseIntArray t0 = null;
        public static final int t1 = 75;
        public static final int u0 = 1;
        public static final int u1 = 76;
        public static final int v0 = 2;
        public static final int v1 = 77;
        public static final int w0 = 3;
        public static final int w1 = 78;
        public static final int x0 = 4;
        public static final int x1 = 79;
        public static final int y0 = 5;
        public static final int y1 = 80;
        public static final int z0 = 6;
        public static final int z1 = 81;
        public int d;
        public int e;
        public int[] k0;
        public String l0;
        public String m0;
        public boolean a = false;
        public boolean b = false;
        public boolean c = false;
        public int f = -1;
        public int g = -1;
        public float h = -1.0f;
        public boolean i = true;
        public int j = -1;
        public int k = -1;
        public int l = -1;
        public int m = -1;
        public int n = -1;
        public int o = -1;
        public int p = -1;
        public int q = -1;
        public int r = -1;
        public int s = -1;
        public int t = -1;
        public int u = -1;
        public int v = -1;
        public int w = -1;
        public int x = -1;
        public float y = 0.5f;
        public float z = 0.5f;
        public String A = null;
        public int B = -1;
        public int C = 0;
        public float D = 0.0f;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = 0;
        public int I = 0;
        public int J = 0;
        public int K = 0;
        public int L = 0;
        public int M = 0;
        public int N = 0;
        public int O = Integer.MIN_VALUE;
        public int P = Integer.MIN_VALUE;
        public int Q = Integer.MIN_VALUE;
        public int R = Integer.MIN_VALUE;
        public int S = Integer.MIN_VALUE;
        public int T = Integer.MIN_VALUE;
        public int U = Integer.MIN_VALUE;
        public float V = -1.0f;
        public float W = -1.0f;
        public int X = 0;
        public int Y = 0;
        public int Z = 0;
        public int a0 = 0;
        public int b0 = 0;
        public int c0 = 0;
        public int d0 = 0;
        public int e0 = 0;
        public float f0 = 1.0f;
        public float g0 = 1.0f;
        public int h0 = -1;
        public int i0 = 0;
        public int j0 = -1;
        public boolean n0 = false;
        public boolean o0 = false;
        public boolean p0 = true;
        public int q0 = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            t0 = sparseIntArray;
            sparseIntArray.append(R.styleable.Layout_layout_constraintLeft_toLeftOf, 24);
            t0.append(R.styleable.Layout_layout_constraintLeft_toRightOf, 25);
            t0.append(R.styleable.Layout_layout_constraintRight_toLeftOf, 28);
            t0.append(R.styleable.Layout_layout_constraintRight_toRightOf, 29);
            t0.append(R.styleable.Layout_layout_constraintTop_toTopOf, 35);
            t0.append(R.styleable.Layout_layout_constraintTop_toBottomOf, 34);
            t0.append(R.styleable.Layout_layout_constraintBottom_toTopOf, 4);
            t0.append(R.styleable.Layout_layout_constraintBottom_toBottomOf, 3);
            t0.append(R.styleable.Layout_layout_constraintBaseline_toBaselineOf, 1);
            t0.append(R.styleable.Layout_layout_editor_absoluteX, 6);
            t0.append(R.styleable.Layout_layout_editor_absoluteY, 7);
            t0.append(R.styleable.Layout_layout_constraintGuide_begin, 17);
            t0.append(R.styleable.Layout_layout_constraintGuide_end, 18);
            t0.append(R.styleable.Layout_layout_constraintGuide_percent, 19);
            t0.append(R.styleable.Layout_guidelineUseRtl, 90);
            t0.append(R.styleable.Layout_android_orientation, 26);
            t0.append(R.styleable.Layout_layout_constraintStart_toEndOf, 31);
            t0.append(R.styleable.Layout_layout_constraintStart_toStartOf, 32);
            t0.append(R.styleable.Layout_layout_constraintEnd_toStartOf, 10);
            t0.append(R.styleable.Layout_layout_constraintEnd_toEndOf, 9);
            t0.append(R.styleable.Layout_layout_goneMarginLeft, 13);
            t0.append(R.styleable.Layout_layout_goneMarginTop, 16);
            t0.append(R.styleable.Layout_layout_goneMarginRight, 14);
            t0.append(R.styleable.Layout_layout_goneMarginBottom, 11);
            t0.append(R.styleable.Layout_layout_goneMarginStart, 15);
            t0.append(R.styleable.Layout_layout_goneMarginEnd, 12);
            t0.append(R.styleable.Layout_layout_constraintVertical_weight, 38);
            t0.append(R.styleable.Layout_layout_constraintHorizontal_weight, 37);
            t0.append(R.styleable.Layout_layout_constraintHorizontal_chainStyle, 39);
            t0.append(R.styleable.Layout_layout_constraintVertical_chainStyle, 40);
            t0.append(R.styleable.Layout_layout_constraintHorizontal_bias, 20);
            t0.append(R.styleable.Layout_layout_constraintVertical_bias, 36);
            t0.append(R.styleable.Layout_layout_constraintDimensionRatio, 5);
            t0.append(R.styleable.Layout_layout_constraintLeft_creator, 91);
            t0.append(R.styleable.Layout_layout_constraintTop_creator, 91);
            t0.append(R.styleable.Layout_layout_constraintRight_creator, 91);
            t0.append(R.styleable.Layout_layout_constraintBottom_creator, 91);
            t0.append(R.styleable.Layout_layout_constraintBaseline_creator, 91);
            t0.append(R.styleable.Layout_android_layout_marginLeft, 23);
            t0.append(R.styleable.Layout_android_layout_marginRight, 27);
            t0.append(R.styleable.Layout_android_layout_marginStart, 30);
            t0.append(R.styleable.Layout_android_layout_marginEnd, 8);
            t0.append(R.styleable.Layout_android_layout_marginTop, 33);
            t0.append(R.styleable.Layout_android_layout_marginBottom, 2);
            t0.append(R.styleable.Layout_android_layout_width, 22);
            t0.append(R.styleable.Layout_android_layout_height, 21);
            t0.append(R.styleable.Layout_layout_constraintWidth, 41);
            t0.append(R.styleable.Layout_layout_constraintHeight, 42);
            t0.append(R.styleable.Layout_layout_constrainedWidth, 41);
            t0.append(R.styleable.Layout_layout_constrainedHeight, 42);
            t0.append(R.styleable.Layout_layout_wrapBehaviorInParent, 76);
            t0.append(R.styleable.Layout_layout_constraintCircle, 61);
            t0.append(R.styleable.Layout_layout_constraintCircleRadius, 62);
            t0.append(R.styleable.Layout_layout_constraintCircleAngle, 63);
            t0.append(R.styleable.Layout_layout_constraintWidth_percent, 69);
            t0.append(R.styleable.Layout_layout_constraintHeight_percent, 70);
            t0.append(R.styleable.Layout_chainUseRtl, 71);
            t0.append(R.styleable.Layout_barrierDirection, 72);
            t0.append(R.styleable.Layout_barrierMargin, 73);
            t0.append(R.styleable.Layout_constraint_referenced_ids, 74);
            t0.append(R.styleable.Layout_barrierAllowsGoneWidgets, 75);
        }

        public void a(Context context, AttributeSet attrs) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.Layout);
            this.b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                int i2 = t0.get(index);
                switch (i2) {
                    case 1:
                        this.r = d.lookupID(typedArrayObtainStyledAttributes, index, this.r);
                        break;
                    case 2:
                        this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        break;
                    case 3:
                        this.q = d.lookupID(typedArrayObtainStyledAttributes, index, this.q);
                        break;
                    case 4:
                        this.p = d.lookupID(typedArrayObtainStyledAttributes, index, this.p);
                        break;
                    case 5:
                        this.A = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.E);
                        break;
                    case 7:
                        this.F = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.F);
                        break;
                    case 8:
                        this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                        break;
                    case 9:
                        this.x = d.lookupID(typedArrayObtainStyledAttributes, index, this.x);
                        break;
                    case 10:
                        this.w = d.lookupID(typedArrayObtainStyledAttributes, index, this.w);
                        break;
                    case 11:
                        this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        break;
                    case 12:
                        this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.S);
                        break;
                    case 13:
                        this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                        break;
                    case 14:
                        this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                        break;
                    case 15:
                        this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.T);
                        break;
                    case 16:
                        this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.P);
                        break;
                    case 17:
                        this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f);
                        break;
                    case 18:
                        this.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.g);
                        break;
                    case 19:
                        this.h = typedArrayObtainStyledAttributes.getFloat(index, this.h);
                        break;
                    case 20:
                        this.y = typedArrayObtainStyledAttributes.getFloat(index, this.y);
                        break;
                    case 21:
                        this.e = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.e);
                        break;
                    case 22:
                        this.d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.d);
                        break;
                    case 23:
                        this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                        break;
                    case 24:
                        this.j = d.lookupID(typedArrayObtainStyledAttributes, index, this.j);
                        break;
                    case 25:
                        this.k = d.lookupID(typedArrayObtainStyledAttributes, index, this.k);
                        break;
                    case 26:
                        this.G = typedArrayObtainStyledAttributes.getInt(index, this.G);
                        break;
                    case 27:
                        this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                        break;
                    case 28:
                        this.l = d.lookupID(typedArrayObtainStyledAttributes, index, this.l);
                        break;
                    case 29:
                        this.m = d.lookupID(typedArrayObtainStyledAttributes, index, this.m);
                        break;
                    case 30:
                        this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        break;
                    case 31:
                        this.u = d.lookupID(typedArrayObtainStyledAttributes, index, this.u);
                        break;
                    case 32:
                        this.v = d.lookupID(typedArrayObtainStyledAttributes, index, this.v);
                        break;
                    case 33:
                        this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        break;
                    case 34:
                        this.o = d.lookupID(typedArrayObtainStyledAttributes, index, this.o);
                        break;
                    case 35:
                        this.n = d.lookupID(typedArrayObtainStyledAttributes, index, this.n);
                        break;
                    case 36:
                        this.z = typedArrayObtainStyledAttributes.getFloat(index, this.z);
                        break;
                    case 37:
                        this.W = typedArrayObtainStyledAttributes.getFloat(index, this.W);
                        break;
                    case 38:
                        this.V = typedArrayObtainStyledAttributes.getFloat(index, this.V);
                        break;
                    case 39:
                        this.X = typedArrayObtainStyledAttributes.getInt(index, this.X);
                        break;
                    case 40:
                        this.Y = typedArrayObtainStyledAttributes.getInt(index, this.Y);
                        break;
                    case 41:
                        d.k(this, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        d.k(this, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i2) {
                            case 61:
                                this.B = d.lookupID(typedArrayObtainStyledAttributes, index, this.B);
                                break;
                            case 62:
                                this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            case 63:
                                this.D = typedArrayObtainStyledAttributes.getFloat(index, this.D);
                                break;
                            default:
                                switch (i2) {
                                    case 69:
                                        this.f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.g0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        break;
                                    case 72:
                                        this.h0 = typedArrayObtainStyledAttributes.getInt(index, this.h0);
                                        break;
                                    case 73:
                                        this.i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.i0);
                                        break;
                                    case 74:
                                        this.l0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.p0 = typedArrayObtainStyledAttributes.getBoolean(index, this.p0);
                                        break;
                                    case 76:
                                        this.q0 = typedArrayObtainStyledAttributes.getInt(index, this.q0);
                                        break;
                                    case 77:
                                        this.s = d.lookupID(typedArrayObtainStyledAttributes, index, this.s);
                                        break;
                                    case 78:
                                        this.t = d.lookupID(typedArrayObtainStyledAttributes, index, this.t);
                                        break;
                                    case 79:
                                        this.U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.U);
                                        break;
                                    case 80:
                                        this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                                        break;
                                    case 81:
                                        this.Z = typedArrayObtainStyledAttributes.getInt(index, this.Z);
                                        break;
                                    case 82:
                                        this.a0 = typedArrayObtainStyledAttributes.getInt(index, this.a0);
                                        break;
                                    case 83:
                                        this.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.c0);
                                        break;
                                    case 84:
                                        this.b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.b0);
                                        break;
                                    case 85:
                                        this.e0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.e0);
                                        break;
                                    case 86:
                                        this.d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.d0);
                                        break;
                                    case 87:
                                        this.n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.n0);
                                        break;
                                    case 88:
                                        this.o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.o0);
                                        break;
                                    case 89:
                                        this.m0 = typedArrayObtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.i = typedArrayObtainStyledAttributes.getBoolean(index, this.i);
                                        break;
                                    case 91:
                                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + fw8.c + t0.get(index));
                                        break;
                                    default:
                                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + fw8.c + t0.get(index));
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public void copyFrom(b src) {
            this.a = src.a;
            this.d = src.d;
            this.b = src.b;
            this.e = src.e;
            this.f = src.f;
            this.g = src.g;
            this.h = src.h;
            this.i = src.i;
            this.j = src.j;
            this.k = src.k;
            this.l = src.l;
            this.m = src.m;
            this.n = src.n;
            this.o = src.o;
            this.p = src.p;
            this.q = src.q;
            this.r = src.r;
            this.s = src.s;
            this.t = src.t;
            this.u = src.u;
            this.v = src.v;
            this.w = src.w;
            this.x = src.x;
            this.y = src.y;
            this.z = src.z;
            this.A = src.A;
            this.B = src.B;
            this.C = src.C;
            this.D = src.D;
            this.E = src.E;
            this.F = src.F;
            this.G = src.G;
            this.H = src.H;
            this.I = src.I;
            this.J = src.J;
            this.K = src.K;
            this.L = src.L;
            this.M = src.M;
            this.N = src.N;
            this.O = src.O;
            this.P = src.P;
            this.Q = src.Q;
            this.R = src.R;
            this.S = src.S;
            this.T = src.T;
            this.U = src.U;
            this.V = src.V;
            this.W = src.W;
            this.X = src.X;
            this.Y = src.Y;
            this.Z = src.Z;
            this.a0 = src.a0;
            this.b0 = src.b0;
            this.c0 = src.c0;
            this.d0 = src.d0;
            this.e0 = src.e0;
            this.f0 = src.f0;
            this.g0 = src.g0;
            this.h0 = src.h0;
            this.i0 = src.i0;
            this.j0 = src.j0;
            this.m0 = src.m0;
            int[] iArr = src.k0;
            if (iArr == null || src.l0 != null) {
                this.k0 = null;
            } else {
                this.k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.l0 = src.l0;
            this.n0 = src.n0;
            this.o0 = src.o0;
            this.p0 = src.p0;
            this.q0 = src.q0;
        }

        public void dump(androidx.constraintlayout.motion.widget.b bVar, StringBuilder sb) {
            Field[] declaredFields = getClass().getDeclaredFields();
            sb.append("\n");
            for (Field field : declaredFields) {
                String name = field.getName();
                if (!Modifier.isStatic(field.getModifiers())) {
                    try {
                        Object obj = field.get(this);
                        Class<?> type = field.getType();
                        if (type == Integer.TYPE) {
                            Integer num = (Integer) obj;
                            if (num.intValue() != -1) {
                                Object objLookUpConstraintName = bVar.lookUpConstraintName(num.intValue());
                                sb.append(x88.a);
                                sb.append(name);
                                sb.append(" = \"");
                                sb.append(objLookUpConstraintName == null ? num : objLookUpConstraintName);
                                sb.append("\"\n");
                            }
                        } else if (type == Float.TYPE) {
                            Float f = (Float) obj;
                            if (f.floatValue() != -1.0f) {
                                sb.append(x88.a);
                                sb.append(name);
                                sb.append(" = \"");
                                sb.append(f);
                                sb.append("\"\n");
                            }
                        }
                    } catch (IllegalAccessException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    public static class c {
        public static final int A = 9;
        public static final int B = 10;
        public static final int o = -2;
        public static final int p = -1;
        public static final int q = -3;
        public static SparseIntArray r = null;
        public static final int s = 1;
        public static final int t = 2;
        public static final int u = 3;
        public static final int v = 4;
        public static final int w = 5;
        public static final int x = 6;
        public static final int y = 7;
        public static final int z = 8;
        public boolean a = false;
        public int b = -1;
        public int c = 0;
        public String d = null;
        public int e = -1;
        public int f = 0;
        public float g = Float.NaN;
        public int h = -1;
        public float i = Float.NaN;
        public float j = Float.NaN;
        public int k = -1;
        public String l = null;
        public int m = -3;
        public int n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            r = sparseIntArray;
            sparseIntArray.append(R.styleable.Motion_motionPathRotate, 1);
            r.append(R.styleable.Motion_pathMotionArc, 2);
            r.append(R.styleable.Motion_transitionEasing, 3);
            r.append(R.styleable.Motion_drawPath, 4);
            r.append(R.styleable.Motion_animateRelativeTo, 5);
            r.append(R.styleable.Motion_animateCircleAngleTo, 6);
            r.append(R.styleable.Motion_motionStagger, 7);
            r.append(R.styleable.Motion_quantizeMotionSteps, 8);
            r.append(R.styleable.Motion_quantizeMotionPhase, 9);
            r.append(R.styleable.Motion_quantizeMotionInterpolator, 10);
        }

        public void a(Context context, AttributeSet attrs) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.Motion);
            this.a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                switch (r.get(index)) {
                    case 1:
                        this.i = typedArrayObtainStyledAttributes.getFloat(index, this.i);
                        break;
                    case 2:
                        this.e = typedArrayObtainStyledAttributes.getInt(index, this.e);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.d = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.d = dn4.o[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.b = d.lookupID(typedArrayObtainStyledAttributes, index, this.b);
                        break;
                    case 6:
                        this.c = typedArrayObtainStyledAttributes.getInteger(index, this.c);
                        break;
                    case 7:
                        this.g = typedArrayObtainStyledAttributes.getFloat(index, this.g);
                        break;
                    case 8:
                        this.k = typedArrayObtainStyledAttributes.getInteger(index, this.k);
                        break;
                    case 9:
                        this.j = typedArrayObtainStyledAttributes.getFloat(index, this.j);
                        break;
                    case 10:
                        int i2 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i2 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.n = resourceId;
                            if (resourceId != -1) {
                                this.m = -2;
                            }
                        } else if (i2 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.l = string;
                            if (string.indexOf(rc4.b) > 0) {
                                this.n = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.m = -2;
                            } else {
                                this.m = -1;
                            }
                        } else {
                            this.m = typedArrayObtainStyledAttributes.getInteger(index, this.n);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public void copyFrom(c src) {
            this.a = src.a;
            this.b = src.b;
            this.d = src.d;
            this.e = src.e;
            this.f = src.f;
            this.i = src.i;
            this.g = src.g;
            this.h = src.h;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$d, reason: collision with other inner class name */
    public static class C0123d {
        public boolean a = false;
        public int b = 0;
        public int c = 0;
        public float d = 1.0f;
        public float e = Float.NaN;

        public void a(Context context, AttributeSet attrs) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.PropertySet);
            this.a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.PropertySet_android_alpha) {
                    this.d = typedArrayObtainStyledAttributes.getFloat(index, this.d);
                } else if (index == R.styleable.PropertySet_android_visibility) {
                    this.b = typedArrayObtainStyledAttributes.getInt(index, this.b);
                    this.b = d.U[this.b];
                } else if (index == R.styleable.PropertySet_visibilityMode) {
                    this.c = typedArrayObtainStyledAttributes.getInt(index, this.c);
                } else if (index == R.styleable.PropertySet_motionProgress) {
                    this.e = typedArrayObtainStyledAttributes.getFloat(index, this.e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public void copyFrom(C0123d src) {
            this.a = src.a;
            this.b = src.b;
            this.d = src.d;
            this.e = src.e;
            this.c = src.c;
        }
    }

    public static class e {
        public static final int A = 12;
        public static SparseIntArray o = null;
        public static final int p = 1;
        public static final int q = 2;
        public static final int r = 3;
        public static final int s = 4;
        public static final int t = 5;
        public static final int u = 6;
        public static final int v = 7;
        public static final int w = 8;
        public static final int x = 9;
        public static final int y = 10;
        public static final int z = 11;
        public boolean a = false;
        public float b = 0.0f;
        public float c = 0.0f;
        public float d = 0.0f;
        public float e = 1.0f;
        public float f = 1.0f;
        public float g = Float.NaN;
        public float h = Float.NaN;
        public int i = -1;
        public float j = 0.0f;
        public float k = 0.0f;
        public float l = 0.0f;
        public boolean m = false;
        public float n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            o = sparseIntArray;
            sparseIntArray.append(R.styleable.Transform_android_rotation, 1);
            o.append(R.styleable.Transform_android_rotationX, 2);
            o.append(R.styleable.Transform_android_rotationY, 3);
            o.append(R.styleable.Transform_android_scaleX, 4);
            o.append(R.styleable.Transform_android_scaleY, 5);
            o.append(R.styleable.Transform_android_transformPivotX, 6);
            o.append(R.styleable.Transform_android_transformPivotY, 7);
            o.append(R.styleable.Transform_android_translationX, 8);
            o.append(R.styleable.Transform_android_translationY, 9);
            o.append(R.styleable.Transform_android_translationZ, 10);
            o.append(R.styleable.Transform_android_elevation, 11);
            o.append(R.styleable.Transform_transformPivotTarget, 12);
        }

        public void a(Context context, AttributeSet attrs) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.Transform);
            this.a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                switch (o.get(index)) {
                    case 1:
                        this.b = typedArrayObtainStyledAttributes.getFloat(index, this.b);
                        break;
                    case 2:
                        this.c = typedArrayObtainStyledAttributes.getFloat(index, this.c);
                        break;
                    case 3:
                        this.d = typedArrayObtainStyledAttributes.getFloat(index, this.d);
                        break;
                    case 4:
                        this.e = typedArrayObtainStyledAttributes.getFloat(index, this.e);
                        break;
                    case 5:
                        this.f = typedArrayObtainStyledAttributes.getFloat(index, this.f);
                        break;
                    case 6:
                        this.g = typedArrayObtainStyledAttributes.getDimension(index, this.g);
                        break;
                    case 7:
                        this.h = typedArrayObtainStyledAttributes.getDimension(index, this.h);
                        break;
                    case 8:
                        this.j = typedArrayObtainStyledAttributes.getDimension(index, this.j);
                        break;
                    case 9:
                        this.k = typedArrayObtainStyledAttributes.getDimension(index, this.k);
                        break;
                    case 10:
                        this.l = typedArrayObtainStyledAttributes.getDimension(index, this.l);
                        break;
                    case 11:
                        this.m = true;
                        this.n = typedArrayObtainStyledAttributes.getDimension(index, this.n);
                        break;
                    case 12:
                        this.i = d.lookupID(typedArrayObtainStyledAttributes, index, this.i);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public void copyFrom(e src) {
            this.a = src.a;
            this.b = src.b;
            this.c = src.c;
            this.d = src.d;
            this.e = src.e;
            this.f = src.f;
            this.g = src.g;
            this.h = src.h;
            this.i = src.i;
            this.j = src.j;
            this.k = src.k;
            this.l = src.l;
            this.m = src.m;
            this.n = src.n;
        }
    }

    public class f {
        public static final String o = "       ";
        public Writer a;
        public ConstraintLayout b;
        public Context c;
        public int d;
        public int e = 0;
        public final String f = "'left'";
        public final String g = "'right'";
        public final String h = "'baseline'";
        public final String i = "'bottom'";
        public final String j = "'top'";
        public final String k = "'start'";
        public final String l = "'end'";
        public HashMap<Integer, String> m = new HashMap<>();

        public f(Writer writer, ConstraintLayout layout, int flags) throws IOException {
            this.a = writer;
            this.b = layout;
            this.c = layout.getContext();
            this.d = flags;
        }

        private void writeDimension(String dimString, int dim, int dimDefault, float dimPercent, int dimMin, int dimMax, boolean constrainedDim) throws IOException {
            if (dim != 0) {
                if (dim == -2) {
                    this.a.write(o + dimString + ": 'wrap'\n");
                    return;
                }
                if (dim == -1) {
                    this.a.write(o + dimString + ": 'parent'\n");
                    return;
                }
                this.a.write(o + dimString + ": " + dim + ",\n");
                return;
            }
            if (dimMax == -1 && dimMin == -1) {
                if (dimDefault == 1) {
                    this.a.write(o + dimString + ": '???????????',\n");
                    return;
                }
                if (dimDefault != 2) {
                    return;
                }
                this.a.write(o + dimString + ": '" + dimPercent + "%',\n");
                return;
            }
            if (dimDefault == 0) {
                this.a.write(o + dimString + ": {'spread' ," + dimMin + ", " + dimMax + "}\n");
                return;
            }
            if (dimDefault == 1) {
                this.a.write(o + dimString + ": {'wrap' ," + dimMin + ", " + dimMax + "}\n");
                return;
            }
            if (dimDefault != 2) {
                return;
            }
            this.a.write(o + dimString + ": {'" + dimPercent + "'% ," + dimMin + ", " + dimMax + "}\n");
        }

        private void writeGuideline(int orientation, int guideBegin, int guideEnd, float guidePercent) {
        }

        public String a(int id) {
            if (this.m.containsKey(Integer.valueOf(id))) {
                return "'" + this.m.get(Integer.valueOf(id)) + "'";
            }
            if (id == 0) {
                return "'parent'";
            }
            String strB = b(id);
            this.m.put(Integer.valueOf(id), strB);
            return "'" + strB + "'";
        }

        public String b(int id) {
            try {
                if (id != -1) {
                    return this.c.getResources().getResourceEntryName(id);
                }
                StringBuilder sb = new StringBuilder();
                sb.append("unknown");
                int i = this.e + 1;
                this.e = i;
                sb.append(i);
                return sb.toString();
            } catch (Exception unused) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("unknown");
                int i2 = this.e + 1;
                this.e = i2;
                sb2.append(i2);
                return sb2.toString();
            }
        }

        public void c(int circleConstraint, float circleAngle, int circleRadius) throws IOException {
            if (circleConstraint == -1) {
                return;
            }
            this.a.write("       circle");
            this.a.write(":[");
            this.a.write(a(circleConstraint));
            this.a.write(", " + circleAngle);
            this.a.write(circleRadius + "]");
        }

        public void d(String my, int leftToLeft, String other, int margin, int goneMargin) throws IOException {
            if (leftToLeft == -1) {
                return;
            }
            this.a.write(o + my);
            this.a.write(":[");
            this.a.write(a(leftToLeft));
            this.a.write(" , ");
            this.a.write(other);
            if (margin != 0) {
                this.a.write(" , " + margin);
            }
            this.a.write("],\n");
        }

        public void e() throws IOException {
            this.a.write("\n'ConstraintSet':{\n");
            for (Integer num : d.this.g.keySet()) {
                a aVar = (a) d.this.g.get(num);
                String strA = a(num.intValue());
                this.a.write(strA + ":{\n");
                b bVar = aVar.e;
                writeDimension(StreamInformation.KEY_HEIGHT, bVar.e, bVar.a0, bVar.g0, bVar.e0, bVar.c0, bVar.o0);
                writeDimension(StreamInformation.KEY_WIDTH, bVar.d, bVar.Z, bVar.f0, bVar.d0, bVar.b0, bVar.n0);
                d("'left'", bVar.j, "'left'", bVar.H, bVar.O);
                d("'left'", bVar.k, "'right'", bVar.H, bVar.O);
                d("'right'", bVar.l, "'left'", bVar.I, bVar.Q);
                d("'right'", bVar.m, "'right'", bVar.I, bVar.Q);
                d("'baseline'", bVar.r, "'baseline'", -1, bVar.U);
                d("'baseline'", bVar.s, "'top'", -1, bVar.U);
                d("'baseline'", bVar.t, "'bottom'", -1, bVar.U);
                d("'top'", bVar.o, "'bottom'", bVar.J, bVar.P);
                d("'top'", bVar.n, "'top'", bVar.J, bVar.P);
                d("'bottom'", bVar.q, "'bottom'", bVar.K, bVar.R);
                d("'bottom'", bVar.p, "'top'", bVar.K, bVar.R);
                d("'start'", bVar.v, "'start'", bVar.M, bVar.T);
                d("'start'", bVar.u, "'end'", bVar.M, bVar.T);
                d("'end'", bVar.w, "'start'", bVar.L, bVar.S);
                d("'end'", bVar.x, "'end'", bVar.L, bVar.S);
                g("'horizontalBias'", bVar.y, 0.5f);
                g("'verticalBias'", bVar.z, 0.5f);
                c(bVar.B, bVar.D, bVar.C);
                writeGuideline(bVar.G, bVar.f, bVar.g, bVar.h);
                i("'dimensionRatio'", bVar.A);
                h("'barrierMargin'", bVar.i0);
                h("'type'", bVar.j0);
                i("'ReferenceId'", bVar.l0);
                k("'mBarrierAllowsGoneWidgets'", bVar.p0, true);
                h("'WrapBehavior'", bVar.q0);
                f("'verticalWeight'", bVar.V);
                f("'horizontalWeight'", bVar.W);
                h("'horizontalChainStyle'", bVar.X);
                h("'verticalChainStyle'", bVar.Y);
                h("'barrierDirection'", bVar.h0);
                int[] iArr = bVar.k0;
                if (iArr != null) {
                    l("'ReferenceIds'", iArr);
                }
                this.a.write("}\n");
            }
            this.a.write("}\n");
        }

        public void f(String name, float value) throws IOException {
            if (value == -1.0f) {
                return;
            }
            this.a.write(o + name);
            this.a.write(": " + value);
            this.a.write(",\n");
        }

        public void g(String name, float value, float def) throws IOException {
            if (value == def) {
                return;
            }
            this.a.write(o + name);
            this.a.write(": " + value);
            this.a.write(",\n");
        }

        public void h(String name, int value) throws IOException {
            if (value == 0 || value == -1) {
                return;
            }
            this.a.write(o + name);
            this.a.write(j9h.c);
            this.a.write(", " + value);
            this.a.write("\n");
        }

        public void i(String name, String value) throws IOException {
            if (value == null) {
                return;
            }
            this.a.write(o + name);
            this.a.write(j9h.c);
            this.a.write(", " + value);
            this.a.write("\n");
        }

        public void j(String name, boolean value) throws IOException {
            if (value) {
                this.a.write(o + name);
                this.a.write(": " + value);
                this.a.write(",\n");
            }
        }

        public void k(String name, boolean value, boolean def) throws IOException {
            if (value == def) {
                return;
            }
            this.a.write(o + name);
            this.a.write(": " + value);
            this.a.write(",\n");
        }

        public void l(String name, int[] value) throws IOException {
            if (value == null) {
                return;
            }
            this.a.write(o + name);
            this.a.write(": ");
            int i = 0;
            while (i < value.length) {
                Writer writer = this.a;
                StringBuilder sb = new StringBuilder();
                sb.append(i == 0 ? "[" : ", ");
                sb.append(a(value[i]));
                writer.write(sb.toString());
                i++;
            }
            this.a.write("],\n");
        }
    }

    public class g {
        public static final String o = "\n       ";
        public Writer a;
        public ConstraintLayout b;
        public Context c;
        public int d;
        public int e = 0;
        public final String f = "'left'";
        public final String g = "'right'";
        public final String h = "'baseline'";
        public final String i = "'bottom'";
        public final String j = "'top'";
        public final String k = "'start'";
        public final String l = "'end'";
        public HashMap<Integer, String> m = new HashMap<>();

        public g(Writer writer, ConstraintLayout layout, int flags) throws IOException {
            this.a = writer;
            this.b = layout;
            this.c = layout.getContext();
            this.d = flags;
        }

        private void writeBaseDimension(String dimString, int dim, int def) throws IOException {
            if (dim != def) {
                if (dim == -2) {
                    this.a.write(o + dimString + "=\"wrap_content\"");
                    return;
                }
                if (dim == -1) {
                    this.a.write(o + dimString + "=\"match_parent\"");
                    return;
                }
                this.a.write(o + dimString + "=\"" + dim + "dp\"");
            }
        }

        private void writeBoolen(String dimString, boolean val, boolean def) throws IOException {
            if (val != def) {
                this.a.write(o + dimString + "=\"" + val + "dp\"");
            }
        }

        private void writeDimension(String dimString, int dim, int def) throws IOException {
            if (dim != def) {
                this.a.write(o + dimString + "=\"" + dim + "dp\"");
            }
        }

        private void writeEnum(String dimString, int val, String[] types, int def) throws IOException {
            if (val != def) {
                this.a.write(o + dimString + "=\"" + types[val] + "\"");
            }
        }

        public String a(int id) {
            if (this.m.containsKey(Integer.valueOf(id))) {
                return "@+id/" + this.m.get(Integer.valueOf(id)) + "";
            }
            if (id == 0) {
                return d.V1;
            }
            String strB = b(id);
            this.m.put(Integer.valueOf(id), strB);
            return "@+id/" + strB + "";
        }

        public String b(int id) {
            try {
                if (id != -1) {
                    return this.c.getResources().getResourceEntryName(id);
                }
                StringBuilder sb = new StringBuilder();
                sb.append("unknown");
                int i = this.e + 1;
                this.e = i;
                sb.append(i);
                return sb.toString();
            } catch (Exception unused) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("unknown");
                int i2 = this.e + 1;
                this.e = i2;
                sb2.append(i2);
                return sb2.toString();
            }
        }

        public void c(int circleConstraint, float circleAngle, int circleRadius) throws IOException {
            if (circleConstraint == -1) {
                return;
            }
            this.a.write(itg.A0);
            this.a.write(":[");
            this.a.write(a(circleConstraint));
            this.a.write(", " + circleAngle);
            this.a.write(circleRadius + "]");
        }

        public void d(String my, int leftToLeft, String other, int margin, int goneMargin) throws IOException {
            if (leftToLeft == -1) {
                return;
            }
            this.a.write(o + my);
            this.a.write(":[");
            this.a.write(a(leftToLeft));
            this.a.write(" , ");
            this.a.write(other);
            if (margin != 0) {
                this.a.write(" , " + margin);
            }
            this.a.write("],\n");
        }

        public void e() throws IOException {
            this.a.write("\n<ConstraintSet>\n");
            for (Integer num : d.this.g.keySet()) {
                a aVar = (a) d.this.g.get(num);
                String strA = a(num.intValue());
                this.a.write("  <Constraint");
                this.a.write("\n       android:id=\"" + strA + "\"");
                b bVar = aVar.e;
                writeBaseDimension("android:layout_width", bVar.d, -5);
                writeBaseDimension("android:layout_height", bVar.e, -5);
                f("app:layout_constraintGuide_begin", (float) bVar.f, -1.0f);
                f("app:layout_constraintGuide_end", bVar.g, -1.0f);
                f("app:layout_constraintGuide_percent", bVar.h, -1.0f);
                f("app:layout_constraintHorizontal_bias", bVar.y, 0.5f);
                f("app:layout_constraintVertical_bias", bVar.z, 0.5f);
                i("app:layout_constraintDimensionRatio", bVar.A, null);
                k("app:layout_constraintCircle", bVar.B);
                f("app:layout_constraintCircleRadius", bVar.C, 0.0f);
                f("app:layout_constraintCircleAngle", bVar.D, 0.0f);
                f("android:orientation", bVar.G, -1.0f);
                f("app:layout_constraintVertical_weight", bVar.V, -1.0f);
                f("app:layout_constraintHorizontal_weight", bVar.W, -1.0f);
                f("app:layout_constraintHorizontal_chainStyle", bVar.X, 0.0f);
                f("app:layout_constraintVertical_chainStyle", bVar.Y, 0.0f);
                f("app:barrierDirection", bVar.h0, -1.0f);
                f("app:barrierMargin", bVar.i0, 0.0f);
                writeDimension("app:layout_marginLeft", bVar.H, 0);
                writeDimension("app:layout_goneMarginLeft", bVar.O, Integer.MIN_VALUE);
                writeDimension("app:layout_marginRight", bVar.I, 0);
                writeDimension("app:layout_goneMarginRight", bVar.Q, Integer.MIN_VALUE);
                writeDimension("app:layout_marginStart", bVar.M, 0);
                writeDimension("app:layout_goneMarginStart", bVar.T, Integer.MIN_VALUE);
                writeDimension("app:layout_marginEnd", bVar.L, 0);
                writeDimension("app:layout_goneMarginEnd", bVar.S, Integer.MIN_VALUE);
                writeDimension("app:layout_marginTop", bVar.J, 0);
                writeDimension("app:layout_goneMarginTop", bVar.P, Integer.MIN_VALUE);
                writeDimension("app:layout_marginBottom", bVar.K, 0);
                writeDimension("app:layout_goneMarginBottom", bVar.R, Integer.MIN_VALUE);
                writeDimension("app:goneBaselineMargin", bVar.U, Integer.MIN_VALUE);
                writeDimension("app:baselineMargin", bVar.N, 0);
                writeBoolen("app:layout_constrainedWidth", bVar.n0, false);
                writeBoolen("app:layout_constrainedHeight", bVar.o0, false);
                writeBoolen("app:barrierAllowsGoneWidgets", bVar.p0, true);
                f("app:layout_wrapBehaviorInParent", bVar.q0, 0.0f);
                k("app:baselineToBaseline", bVar.r);
                k("app:baselineToBottom", bVar.t);
                k("app:baselineToTop", bVar.s);
                k("app:layout_constraintBottom_toBottomOf", bVar.q);
                k("app:layout_constraintBottom_toTopOf", bVar.p);
                k("app:layout_constraintEnd_toEndOf", bVar.x);
                k("app:layout_constraintEnd_toStartOf", bVar.w);
                k("app:layout_constraintLeft_toLeftOf", bVar.j);
                k("app:layout_constraintLeft_toRightOf", bVar.k);
                k("app:layout_constraintRight_toLeftOf", bVar.l);
                k("app:layout_constraintRight_toRightOf", bVar.m);
                k("app:layout_constraintStart_toEndOf", bVar.u);
                k("app:layout_constraintStart_toStartOf", bVar.v);
                k("app:layout_constraintTop_toBottomOf", bVar.o);
                k("app:layout_constraintTop_toTopOf", bVar.n);
                String[] strArr = {"spread", "wrap", "percent"};
                writeEnum("app:layout_constraintHeight_default", bVar.a0, strArr, 0);
                f("app:layout_constraintHeight_percent", bVar.g0, 1.0f);
                writeDimension("app:layout_constraintHeight_min", bVar.e0, 0);
                writeDimension("app:layout_constraintHeight_max", bVar.c0, 0);
                writeBoolen("android:layout_constrainedHeight", bVar.o0, false);
                writeEnum("app:layout_constraintWidth_default", bVar.Z, strArr, 0);
                f("app:layout_constraintWidth_percent", bVar.f0, 1.0f);
                writeDimension("app:layout_constraintWidth_min", bVar.d0, 0);
                writeDimension("app:layout_constraintWidth_max", bVar.b0, 0);
                writeBoolen("android:layout_constrainedWidth", bVar.n0, false);
                f("app:layout_constraintVertical_weight", bVar.V, -1.0f);
                f("app:layout_constraintHorizontal_weight", bVar.W, -1.0f);
                g("app:layout_constraintHorizontal_chainStyle", bVar.X);
                g("app:layout_constraintVertical_chainStyle", bVar.Y);
                writeEnum("app:barrierDirection", bVar.h0, new String[]{itg.m0, itg.o0, "top", "bottom", "start", "end"}, -1);
                i("app:layout_constraintTag", bVar.m0, null);
                int[] iArr = bVar.k0;
                if (iArr != null) {
                    j("'ReferenceIds'", iArr);
                }
                this.a.write(" />\n");
            }
            this.a.write("</ConstraintSet>\n");
        }

        public void f(String name, float value, float def) throws IOException {
            if (value == def) {
                return;
            }
            this.a.write(o + name);
            this.a.write("=\"" + value + "\"");
        }

        public void g(String name, int value) throws IOException {
            if (value == 0 || value == -1) {
                return;
            }
            this.a.write(o + name + "=\"" + value + "\"\n");
        }

        public void h(String name, String value) throws IOException {
            if (value == null) {
                return;
            }
            this.a.write(name);
            this.a.write(j9h.c);
            this.a.write(", " + value);
            this.a.write("\n");
        }

        public void i(String name, String value, String def) throws IOException {
            if (value == null || value.equals(def)) {
                return;
            }
            this.a.write(o + name);
            this.a.write("=\"" + value + "\"");
        }

        public void j(String name, int[] value) throws IOException {
            if (value == null) {
                return;
            }
            this.a.write(o + name);
            this.a.write(j9h.c);
            int i = 0;
            while (i < value.length) {
                Writer writer = this.a;
                StringBuilder sb = new StringBuilder();
                sb.append(i == 0 ? "[" : ", ");
                sb.append(a(value[i]));
                writer.write(sb.toString());
                i++;
            }
            this.a.write("],\n");
        }

        public void k(String str, int leftToLeft) throws IOException {
            if (leftToLeft == -1) {
                return;
            }
            this.a.write(o + str);
            this.a.write("=\"" + a(leftToLeft) + "\"");
        }
    }

    static {
        W.append(R.styleable.Constraint_layout_constraintLeft_toLeftOf, 25);
        W.append(R.styleable.Constraint_layout_constraintLeft_toRightOf, 26);
        W.append(R.styleable.Constraint_layout_constraintRight_toLeftOf, 29);
        W.append(R.styleable.Constraint_layout_constraintRight_toRightOf, 30);
        W.append(R.styleable.Constraint_layout_constraintTop_toTopOf, 36);
        W.append(R.styleable.Constraint_layout_constraintTop_toBottomOf, 35);
        W.append(R.styleable.Constraint_layout_constraintBottom_toTopOf, 4);
        W.append(R.styleable.Constraint_layout_constraintBottom_toBottomOf, 3);
        W.append(R.styleable.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        W.append(R.styleable.Constraint_layout_constraintBaseline_toTopOf, 91);
        W.append(R.styleable.Constraint_layout_constraintBaseline_toBottomOf, 92);
        W.append(R.styleable.Constraint_layout_editor_absoluteX, 6);
        W.append(R.styleable.Constraint_layout_editor_absoluteY, 7);
        W.append(R.styleable.Constraint_layout_constraintGuide_begin, 17);
        W.append(R.styleable.Constraint_layout_constraintGuide_end, 18);
        W.append(R.styleable.Constraint_layout_constraintGuide_percent, 19);
        W.append(R.styleable.Constraint_guidelineUseRtl, 99);
        W.append(R.styleable.Constraint_android_orientation, 27);
        W.append(R.styleable.Constraint_layout_constraintStart_toEndOf, 32);
        W.append(R.styleable.Constraint_layout_constraintStart_toStartOf, 33);
        W.append(R.styleable.Constraint_layout_constraintEnd_toStartOf, 10);
        W.append(R.styleable.Constraint_layout_constraintEnd_toEndOf, 9);
        W.append(R.styleable.Constraint_layout_goneMarginLeft, 13);
        W.append(R.styleable.Constraint_layout_goneMarginTop, 16);
        W.append(R.styleable.Constraint_layout_goneMarginRight, 14);
        W.append(R.styleable.Constraint_layout_goneMarginBottom, 11);
        W.append(R.styleable.Constraint_layout_goneMarginStart, 15);
        W.append(R.styleable.Constraint_layout_goneMarginEnd, 12);
        W.append(R.styleable.Constraint_layout_constraintVertical_weight, 40);
        W.append(R.styleable.Constraint_layout_constraintHorizontal_weight, 39);
        W.append(R.styleable.Constraint_layout_constraintHorizontal_chainStyle, 41);
        W.append(R.styleable.Constraint_layout_constraintVertical_chainStyle, 42);
        W.append(R.styleable.Constraint_layout_constraintHorizontal_bias, 20);
        W.append(R.styleable.Constraint_layout_constraintVertical_bias, 37);
        W.append(R.styleable.Constraint_layout_constraintDimensionRatio, 5);
        W.append(R.styleable.Constraint_layout_constraintLeft_creator, 87);
        W.append(R.styleable.Constraint_layout_constraintTop_creator, 87);
        W.append(R.styleable.Constraint_layout_constraintRight_creator, 87);
        W.append(R.styleable.Constraint_layout_constraintBottom_creator, 87);
        W.append(R.styleable.Constraint_layout_constraintBaseline_creator, 87);
        W.append(R.styleable.Constraint_android_layout_marginLeft, 24);
        W.append(R.styleable.Constraint_android_layout_marginRight, 28);
        W.append(R.styleable.Constraint_android_layout_marginStart, 31);
        W.append(R.styleable.Constraint_android_layout_marginEnd, 8);
        W.append(R.styleable.Constraint_android_layout_marginTop, 34);
        W.append(R.styleable.Constraint_android_layout_marginBottom, 2);
        W.append(R.styleable.Constraint_android_layout_width, 23);
        W.append(R.styleable.Constraint_android_layout_height, 21);
        W.append(R.styleable.Constraint_layout_constraintWidth, 95);
        W.append(R.styleable.Constraint_layout_constraintHeight, 96);
        W.append(R.styleable.Constraint_android_visibility, 22);
        W.append(R.styleable.Constraint_android_alpha, 43);
        W.append(R.styleable.Constraint_android_elevation, 44);
        W.append(R.styleable.Constraint_android_rotationX, 45);
        W.append(R.styleable.Constraint_android_rotationY, 46);
        W.append(R.styleable.Constraint_android_rotation, 60);
        W.append(R.styleable.Constraint_android_scaleX, 47);
        W.append(R.styleable.Constraint_android_scaleY, 48);
        W.append(R.styleable.Constraint_android_transformPivotX, 49);
        W.append(R.styleable.Constraint_android_transformPivotY, 50);
        W.append(R.styleable.Constraint_android_translationX, 51);
        W.append(R.styleable.Constraint_android_translationY, 52);
        W.append(R.styleable.Constraint_android_translationZ, 53);
        W.append(R.styleable.Constraint_layout_constraintWidth_default, 54);
        W.append(R.styleable.Constraint_layout_constraintHeight_default, 55);
        W.append(R.styleable.Constraint_layout_constraintWidth_max, 56);
        W.append(R.styleable.Constraint_layout_constraintHeight_max, 57);
        W.append(R.styleable.Constraint_layout_constraintWidth_min, 58);
        W.append(R.styleable.Constraint_layout_constraintHeight_min, 59);
        W.append(R.styleable.Constraint_layout_constraintCircle, 61);
        W.append(R.styleable.Constraint_layout_constraintCircleRadius, 62);
        W.append(R.styleable.Constraint_layout_constraintCircleAngle, 63);
        W.append(R.styleable.Constraint_animateRelativeTo, 64);
        W.append(R.styleable.Constraint_transitionEasing, 65);
        W.append(R.styleable.Constraint_drawPath, 66);
        W.append(R.styleable.Constraint_transitionPathRotate, 67);
        W.append(R.styleable.Constraint_motionStagger, 79);
        W.append(R.styleable.Constraint_android_id, 38);
        W.append(R.styleable.Constraint_motionProgress, 68);
        W.append(R.styleable.Constraint_layout_constraintWidth_percent, 69);
        W.append(R.styleable.Constraint_layout_constraintHeight_percent, 70);
        W.append(R.styleable.Constraint_layout_wrapBehaviorInParent, 97);
        W.append(R.styleable.Constraint_chainUseRtl, 71);
        W.append(R.styleable.Constraint_barrierDirection, 72);
        W.append(R.styleable.Constraint_barrierMargin, 73);
        W.append(R.styleable.Constraint_constraint_referenced_ids, 74);
        W.append(R.styleable.Constraint_barrierAllowsGoneWidgets, 75);
        W.append(R.styleable.Constraint_pathMotionArc, 76);
        W.append(R.styleable.Constraint_layout_constraintTag, 77);
        W.append(R.styleable.Constraint_visibilityMode, 78);
        W.append(R.styleable.Constraint_layout_constrainedWidth, 80);
        W.append(R.styleable.Constraint_layout_constrainedHeight, 81);
        W.append(R.styleable.Constraint_polarRelativeTo, 82);
        W.append(R.styleable.Constraint_transformPivotTarget, 83);
        W.append(R.styleable.Constraint_quantizeMotionSteps, 84);
        W.append(R.styleable.Constraint_quantizeMotionPhase, 85);
        W.append(R.styleable.Constraint_quantizeMotionInterpolator, 86);
        X.append(R.styleable.ConstraintOverride_layout_editor_absoluteY, 6);
        X.append(R.styleable.ConstraintOverride_layout_editor_absoluteY, 7);
        X.append(R.styleable.ConstraintOverride_android_orientation, 27);
        X.append(R.styleable.ConstraintOverride_layout_goneMarginLeft, 13);
        X.append(R.styleable.ConstraintOverride_layout_goneMarginTop, 16);
        X.append(R.styleable.ConstraintOverride_layout_goneMarginRight, 14);
        X.append(R.styleable.ConstraintOverride_layout_goneMarginBottom, 11);
        X.append(R.styleable.ConstraintOverride_layout_goneMarginStart, 15);
        X.append(R.styleable.ConstraintOverride_layout_goneMarginEnd, 12);
        X.append(R.styleable.ConstraintOverride_layout_constraintVertical_weight, 40);
        X.append(R.styleable.ConstraintOverride_layout_constraintHorizontal_weight, 39);
        X.append(R.styleable.ConstraintOverride_layout_constraintHorizontal_chainStyle, 41);
        X.append(R.styleable.ConstraintOverride_layout_constraintVertical_chainStyle, 42);
        X.append(R.styleable.ConstraintOverride_layout_constraintHorizontal_bias, 20);
        X.append(R.styleable.ConstraintOverride_layout_constraintVertical_bias, 37);
        X.append(R.styleable.ConstraintOverride_layout_constraintDimensionRatio, 5);
        X.append(R.styleable.ConstraintOverride_layout_constraintLeft_creator, 87);
        X.append(R.styleable.ConstraintOverride_layout_constraintTop_creator, 87);
        X.append(R.styleable.ConstraintOverride_layout_constraintRight_creator, 87);
        X.append(R.styleable.ConstraintOverride_layout_constraintBottom_creator, 87);
        X.append(R.styleable.ConstraintOverride_layout_constraintBaseline_creator, 87);
        X.append(R.styleable.ConstraintOverride_android_layout_marginLeft, 24);
        X.append(R.styleable.ConstraintOverride_android_layout_marginRight, 28);
        X.append(R.styleable.ConstraintOverride_android_layout_marginStart, 31);
        X.append(R.styleable.ConstraintOverride_android_layout_marginEnd, 8);
        X.append(R.styleable.ConstraintOverride_android_layout_marginTop, 34);
        X.append(R.styleable.ConstraintOverride_android_layout_marginBottom, 2);
        X.append(R.styleable.ConstraintOverride_android_layout_width, 23);
        X.append(R.styleable.ConstraintOverride_android_layout_height, 21);
        X.append(R.styleable.ConstraintOverride_layout_constraintWidth, 95);
        X.append(R.styleable.ConstraintOverride_layout_constraintHeight, 96);
        X.append(R.styleable.ConstraintOverride_android_visibility, 22);
        X.append(R.styleable.ConstraintOverride_android_alpha, 43);
        X.append(R.styleable.ConstraintOverride_android_elevation, 44);
        X.append(R.styleable.ConstraintOverride_android_rotationX, 45);
        X.append(R.styleable.ConstraintOverride_android_rotationY, 46);
        X.append(R.styleable.ConstraintOverride_android_rotation, 60);
        X.append(R.styleable.ConstraintOverride_android_scaleX, 47);
        X.append(R.styleable.ConstraintOverride_android_scaleY, 48);
        X.append(R.styleable.ConstraintOverride_android_transformPivotX, 49);
        X.append(R.styleable.ConstraintOverride_android_transformPivotY, 50);
        X.append(R.styleable.ConstraintOverride_android_translationX, 51);
        X.append(R.styleable.ConstraintOverride_android_translationY, 52);
        X.append(R.styleable.ConstraintOverride_android_translationZ, 53);
        X.append(R.styleable.ConstraintOverride_layout_constraintWidth_default, 54);
        X.append(R.styleable.ConstraintOverride_layout_constraintHeight_default, 55);
        X.append(R.styleable.ConstraintOverride_layout_constraintWidth_max, 56);
        X.append(R.styleable.ConstraintOverride_layout_constraintHeight_max, 57);
        X.append(R.styleable.ConstraintOverride_layout_constraintWidth_min, 58);
        X.append(R.styleable.ConstraintOverride_layout_constraintHeight_min, 59);
        X.append(R.styleable.ConstraintOverride_layout_constraintCircleRadius, 62);
        X.append(R.styleable.ConstraintOverride_layout_constraintCircleAngle, 63);
        X.append(R.styleable.ConstraintOverride_animateRelativeTo, 64);
        X.append(R.styleable.ConstraintOverride_transitionEasing, 65);
        X.append(R.styleable.ConstraintOverride_drawPath, 66);
        X.append(R.styleable.ConstraintOverride_transitionPathRotate, 67);
        X.append(R.styleable.ConstraintOverride_motionStagger, 79);
        X.append(R.styleable.ConstraintOverride_android_id, 38);
        X.append(R.styleable.ConstraintOverride_motionTarget, 98);
        X.append(R.styleable.ConstraintOverride_motionProgress, 68);
        X.append(R.styleable.ConstraintOverride_layout_constraintWidth_percent, 69);
        X.append(R.styleable.ConstraintOverride_layout_constraintHeight_percent, 70);
        X.append(R.styleable.ConstraintOverride_chainUseRtl, 71);
        X.append(R.styleable.ConstraintOverride_barrierDirection, 72);
        X.append(R.styleable.ConstraintOverride_barrierMargin, 73);
        X.append(R.styleable.ConstraintOverride_constraint_referenced_ids, 74);
        X.append(R.styleable.ConstraintOverride_barrierAllowsGoneWidgets, 75);
        X.append(R.styleable.ConstraintOverride_pathMotionArc, 76);
        X.append(R.styleable.ConstraintOverride_layout_constraintTag, 77);
        X.append(R.styleable.ConstraintOverride_visibilityMode, 78);
        X.append(R.styleable.ConstraintOverride_layout_constrainedWidth, 80);
        X.append(R.styleable.ConstraintOverride_layout_constrainedHeight, 81);
        X.append(R.styleable.ConstraintOverride_polarRelativeTo, 82);
        X.append(R.styleable.ConstraintOverride_transformPivotTarget, 83);
        X.append(R.styleable.ConstraintOverride_quantizeMotionSteps, 84);
        X.append(R.styleable.ConstraintOverride_quantizeMotionPhase, 85);
        X.append(R.styleable.ConstraintOverride_quantizeMotionInterpolator, 86);
        X.append(R.styleable.ConstraintOverride_layout_wrapBehaviorInParent, 97);
    }

    private void addAttributes(androidx.constraintlayout.widget.a.b attributeType, String... attributeName) {
        for (int i2 = 0; i2 < attributeName.length; i2++) {
            if (this.e.containsKey(attributeName[i2])) {
                androidx.constraintlayout.widget.a aVar = this.e.get(attributeName[i2]);
                if (aVar != null && aVar.getType() != attributeType) {
                    throw new IllegalArgumentException("ConstraintAttribute is already a " + aVar.getType().name());
                }
            } else {
                this.e.put(attributeName[i2], new androidx.constraintlayout.widget.a(attributeName[i2], attributeType));
            }
        }
    }

    public static a buildDelta(Context context, XmlPullParser parser) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(parser);
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, R.styleable.ConstraintOverride);
        populateOverride(context, aVar, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    private int[] convertReferenceString(View view, String referenceIdString) {
        int iIntValue;
        Object designInformation;
        String[] strArrSplit = referenceIdString.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i2 = 0;
        int i3 = 0;
        while (i2 < strArrSplit.length) {
            String strTrim = strArrSplit[i2].trim();
            try {
                iIntValue = R.id.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) view.getParent()).getDesignInformation(0, strTrim)) != null && (designInformation instanceof Integer)) {
                iIntValue = ((Integer) designInformation).intValue();
            }
            iArr[i3] = iIntValue;
            i2++;
            i3++;
        }
        return i3 != strArrSplit.length ? Arrays.copyOf(iArr, i3) : iArr;
    }

    private a fillFromAttributeList(Context context, AttributeSet attrs, boolean override) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, override ? R.styleable.ConstraintOverride : R.styleable.Constraint);
        populateConstraint(context, aVar, typedArrayObtainStyledAttributes, override);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    private a get(int id) {
        if (!this.g.containsKey(Integer.valueOf(id))) {
            this.g.put(Integer.valueOf(id), new a());
        }
        return this.g.get(Integer.valueOf(id));
    }

    public static String i(int v2) {
        for (Field field : d.class.getDeclaredFields()) {
            if (field.getName().contains(j43.m) && field.getType() == Integer.TYPE && Modifier.isStatic(field.getModifiers()) && Modifier.isFinal(field.getModifiers())) {
                try {
                    if (field.getInt(null) == v2) {
                        return field.getName();
                    }
                    continue;
                } catch (IllegalAccessException e2) {
                    e2.printStackTrace();
                }
            }
        }
        return "UNKNOWN";
    }

    public static String j(Context context, int resourceId, XmlPullParser pullParser) {
        return ".(" + li3.getName(context, resourceId) + ".xml:" + pullParser.getLineNumber() + ") \"" + pullParser.getName() + "\"";
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0033  */
    /* JADX WARN: Code duplicated, block: B:23:0x0037  */
    /* JADX WARN: Code duplicated, block: B:24:0x003c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x0045  */
    /* JADX WARN: Code duplicated, block: B:29:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public static void k(Object data, TypedArray a2, int attr, int orientation) {
        int dimensionPixelSize;
        boolean z2;
        a.C0122a c0122a;
        b bVar;
        ConstraintLayout.b bVar2;
        if (data == null) {
            return;
        }
        int i2 = a2.peekValue(attr).type;
        if (i2 == 3) {
            l(data, a2.getString(attr), orientation);
            return;
        }
        int i3 = 0;
        if (i2 != 5) {
            dimensionPixelSize = a2.getInt(attr, 0);
            if (dimensionPixelSize == -4) {
                z2 = true;
                i3 = -2;
            } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                z2 = false;
            }
            if (data instanceof ConstraintLayout.b) {
                bVar2 = (ConstraintLayout.b) data;
                if (orientation == 0) {
                    ((ViewGroup.MarginLayoutParams) bVar2).width = i3;
                    bVar2.a0 = z2;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) bVar2).height = i3;
                    bVar2.b0 = z2;
                    return;
                }
            }
            if (data instanceof b) {
                bVar = (b) data;
                if (orientation == 0) {
                    bVar.d = i3;
                    bVar.n0 = z2;
                    return;
                } else {
                    bVar.e = i3;
                    bVar.o0 = z2;
                    return;
                }
            }
            if (data instanceof a.C0122a) {
                c0122a = (a.C0122a) data;
                if (orientation == 0) {
                    c0122a.b(23, i3);
                    c0122a.d(80, z2);
                } else {
                    c0122a.b(21, i3);
                    c0122a.d(81, z2);
                }
            }
        }
        dimensionPixelSize = a2.getDimensionPixelSize(attr, 0);
        i3 = dimensionPixelSize;
        z2 = false;
        if (data instanceof ConstraintLayout.b) {
            bVar2 = (ConstraintLayout.b) data;
            if (orientation == 0) {
                ((ViewGroup.MarginLayoutParams) bVar2).width = i3;
                bVar2.a0 = z2;
                return;
            } else {
                ((ViewGroup.MarginLayoutParams) bVar2).height = i3;
                bVar2.b0 = z2;
                return;
            }
        }
        if (data instanceof b) {
            bVar = (b) data;
            if (orientation == 0) {
                bVar.d = i3;
                bVar.n0 = z2;
                return;
            } else {
                bVar.e = i3;
                bVar.o0 = z2;
                return;
            }
        }
        if (data instanceof a.C0122a) {
            c0122a = (a.C0122a) data;
            if (orientation == 0) {
                c0122a.b(23, i3);
                c0122a.d(80, z2);
            } else {
                c0122a.b(21, i3);
                c0122a.d(81, z2);
            }
        }
    }

    public static void l(Object data, String value, int orientation) {
        if (value == null) {
            return;
        }
        int iIndexOf = value.indexOf(61);
        int length = value.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = value.substring(0, iIndexOf);
        String strSubstring2 = value.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if (U1.equalsIgnoreCase(strTrim)) {
                if (data instanceof ConstraintLayout.b) {
                    ConstraintLayout.b bVar = (ConstraintLayout.b) data;
                    if (orientation == 0) {
                        ((ViewGroup.MarginLayoutParams) bVar).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) bVar).height = 0;
                    }
                    m(bVar, strTrim2);
                    return;
                }
                if (data instanceof b) {
                    ((b) data).A = strTrim2;
                    return;
                } else {
                    if (data instanceof a.C0122a) {
                        ((a.C0122a) data).c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f2 = Float.parseFloat(strTrim2);
                    if (data instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) data;
                        if (orientation == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar2).width = 0;
                            bVar2.L = f2;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar2).height = 0;
                            bVar2.M = f2;
                        }
                    } else if (data instanceof b) {
                        b bVar3 = (b) data;
                        if (orientation == 0) {
                            bVar3.d = 0;
                            bVar3.W = f2;
                        } else {
                            bVar3.e = 0;
                            bVar3.V = f2;
                        }
                    } else if (data instanceof a.C0122a) {
                        a.C0122a c0122a = (a.C0122a) data;
                        if (orientation == 0) {
                            c0122a.b(23, 0);
                            c0122a.a(39, f2);
                        } else {
                            c0122a.b(21, 0);
                            c0122a.a(40, f2);
                        }
                    }
                } else {
                    if (!V1.equalsIgnoreCase(strTrim)) {
                        return;
                    }
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (data instanceof ConstraintLayout.b) {
                        ConstraintLayout.b bVar4 = (ConstraintLayout.b) data;
                        if (orientation == 0) {
                            ((ViewGroup.MarginLayoutParams) bVar4).width = 0;
                            bVar4.V = fMax;
                            bVar4.P = 2;
                        } else {
                            ((ViewGroup.MarginLayoutParams) bVar4).height = 0;
                            bVar4.W = fMax;
                            bVar4.Q = 2;
                        }
                    } else if (data instanceof b) {
                        b bVar5 = (b) data;
                        if (orientation == 0) {
                            bVar5.d = 0;
                            bVar5.f0 = fMax;
                            bVar5.Z = 2;
                        } else {
                            bVar5.e = 0;
                            bVar5.g0 = fMax;
                            bVar5.a0 = 2;
                        }
                    } else if (data instanceof a.C0122a) {
                        a.C0122a c0122a2 = (a.C0122a) data;
                        if (orientation == 0) {
                            c0122a2.b(23, 0);
                            c0122a2.b(54, 2);
                        } else {
                            c0122a2.b(21, 0);
                            c0122a2.b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int lookupID(TypedArray a2, int index, int def) {
        int resourceId = a2.getResourceId(index, def);
        return resourceId == -1 ? a2.getInt(index, -1) : resourceId;
    }

    public static void m(ConstraintLayout.b params, String value) {
        float fAbs = Float.NaN;
        int i2 = -1;
        if (value != null) {
            int length = value.length();
            int iIndexOf = value.indexOf(44);
            int i3 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = value.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase(b15.T4)) {
                    i2 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i2 = 1;
                }
                i3 = iIndexOf + 1;
            }
            int iIndexOf2 = value.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = value.substring(i3);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = value.substring(i3, iIndexOf2);
                    String strSubstring4 = value.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f2 = Float.parseFloat(strSubstring3);
                        float f3 = Float.parseFloat(strSubstring4);
                        if (f2 > 0.0f && f3 > 0.0f) {
                            fAbs = i2 == 1 ? Math.abs(f3 / f2) : Math.abs(f2 / f3);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        params.I = value;
        params.J = fAbs;
        params.K = i2;
    }

    private void populateConstraint(Context ctx, a c2, TypedArray a2, boolean override) {
        if (override) {
            populateOverride(ctx, c2, a2);
            return;
        }
        int indexCount = a2.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = a2.getIndex(i2);
            if (index != R.styleable.Constraint_android_id && R.styleable.Constraint_android_layout_marginStart != index && R.styleable.Constraint_android_layout_marginEnd != index) {
                c2.d.a = true;
                c2.e.b = true;
                c2.c.a = true;
                c2.f.a = true;
            }
            switch (W.get(index)) {
                case 1:
                    b bVar = c2.e;
                    bVar.r = lookupID(a2, index, bVar.r);
                    break;
                case 2:
                    b bVar2 = c2.e;
                    bVar2.K = a2.getDimensionPixelSize(index, bVar2.K);
                    break;
                case 3:
                    b bVar3 = c2.e;
                    bVar3.q = lookupID(a2, index, bVar3.q);
                    break;
                case 4:
                    b bVar4 = c2.e;
                    bVar4.p = lookupID(a2, index, bVar4.p);
                    break;
                case 5:
                    c2.e.A = a2.getString(index);
                    break;
                case 6:
                    b bVar5 = c2.e;
                    bVar5.E = a2.getDimensionPixelOffset(index, bVar5.E);
                    break;
                case 7:
                    b bVar6 = c2.e;
                    bVar6.F = a2.getDimensionPixelOffset(index, bVar6.F);
                    break;
                case 8:
                    b bVar7 = c2.e;
                    bVar7.L = a2.getDimensionPixelSize(index, bVar7.L);
                    break;
                case 9:
                    b bVar8 = c2.e;
                    bVar8.x = lookupID(a2, index, bVar8.x);
                    break;
                case 10:
                    b bVar9 = c2.e;
                    bVar9.w = lookupID(a2, index, bVar9.w);
                    break;
                case 11:
                    b bVar10 = c2.e;
                    bVar10.R = a2.getDimensionPixelSize(index, bVar10.R);
                    break;
                case 12:
                    b bVar11 = c2.e;
                    bVar11.S = a2.getDimensionPixelSize(index, bVar11.S);
                    break;
                case 13:
                    b bVar12 = c2.e;
                    bVar12.O = a2.getDimensionPixelSize(index, bVar12.O);
                    break;
                case 14:
                    b bVar13 = c2.e;
                    bVar13.Q = a2.getDimensionPixelSize(index, bVar13.Q);
                    break;
                case 15:
                    b bVar14 = c2.e;
                    bVar14.T = a2.getDimensionPixelSize(index, bVar14.T);
                    break;
                case 16:
                    b bVar15 = c2.e;
                    bVar15.P = a2.getDimensionPixelSize(index, bVar15.P);
                    break;
                case 17:
                    b bVar16 = c2.e;
                    bVar16.f = a2.getDimensionPixelOffset(index, bVar16.f);
                    break;
                case 18:
                    b bVar17 = c2.e;
                    bVar17.g = a2.getDimensionPixelOffset(index, bVar17.g);
                    break;
                case 19:
                    b bVar18 = c2.e;
                    bVar18.h = a2.getFloat(index, bVar18.h);
                    break;
                case 20:
                    b bVar19 = c2.e;
                    bVar19.y = a2.getFloat(index, bVar19.y);
                    break;
                case 21:
                    b bVar20 = c2.e;
                    bVar20.e = a2.getLayoutDimension(index, bVar20.e);
                    break;
                case 22:
                    C0123d c0123d = c2.c;
                    c0123d.b = a2.getInt(index, c0123d.b);
                    C0123d c0123d2 = c2.c;
                    c0123d2.b = U[c0123d2.b];
                    break;
                case 23:
                    b bVar21 = c2.e;
                    bVar21.d = a2.getLayoutDimension(index, bVar21.d);
                    break;
                case 24:
                    b bVar22 = c2.e;
                    bVar22.H = a2.getDimensionPixelSize(index, bVar22.H);
                    break;
                case 25:
                    b bVar23 = c2.e;
                    bVar23.j = lookupID(a2, index, bVar23.j);
                    break;
                case 26:
                    b bVar24 = c2.e;
                    bVar24.k = lookupID(a2, index, bVar24.k);
                    break;
                case 27:
                    b bVar25 = c2.e;
                    bVar25.G = a2.getInt(index, bVar25.G);
                    break;
                case 28:
                    b bVar26 = c2.e;
                    bVar26.I = a2.getDimensionPixelSize(index, bVar26.I);
                    break;
                case 29:
                    b bVar27 = c2.e;
                    bVar27.l = lookupID(a2, index, bVar27.l);
                    break;
                case 30:
                    b bVar28 = c2.e;
                    bVar28.m = lookupID(a2, index, bVar28.m);
                    break;
                case 31:
                    b bVar29 = c2.e;
                    bVar29.M = a2.getDimensionPixelSize(index, bVar29.M);
                    break;
                case 32:
                    b bVar30 = c2.e;
                    bVar30.u = lookupID(a2, index, bVar30.u);
                    break;
                case 33:
                    b bVar31 = c2.e;
                    bVar31.v = lookupID(a2, index, bVar31.v);
                    break;
                case 34:
                    b bVar32 = c2.e;
                    bVar32.J = a2.getDimensionPixelSize(index, bVar32.J);
                    break;
                case 35:
                    b bVar33 = c2.e;
                    bVar33.o = lookupID(a2, index, bVar33.o);
                    break;
                case 36:
                    b bVar34 = c2.e;
                    bVar34.n = lookupID(a2, index, bVar34.n);
                    break;
                case 37:
                    b bVar35 = c2.e;
                    bVar35.z = a2.getFloat(index, bVar35.z);
                    break;
                case 38:
                    c2.a = a2.getResourceId(index, c2.a);
                    break;
                case 39:
                    b bVar36 = c2.e;
                    bVar36.W = a2.getFloat(index, bVar36.W);
                    break;
                case 40:
                    b bVar37 = c2.e;
                    bVar37.V = a2.getFloat(index, bVar37.V);
                    break;
                case 41:
                    b bVar38 = c2.e;
                    bVar38.X = a2.getInt(index, bVar38.X);
                    break;
                case 42:
                    b bVar39 = c2.e;
                    bVar39.Y = a2.getInt(index, bVar39.Y);
                    break;
                case 43:
                    C0123d c0123d3 = c2.c;
                    c0123d3.d = a2.getFloat(index, c0123d3.d);
                    break;
                case 44:
                    e eVar = c2.f;
                    eVar.m = true;
                    eVar.n = a2.getDimension(index, eVar.n);
                    break;
                case 45:
                    e eVar2 = c2.f;
                    eVar2.c = a2.getFloat(index, eVar2.c);
                    break;
                case 46:
                    e eVar3 = c2.f;
                    eVar3.d = a2.getFloat(index, eVar3.d);
                    break;
                case 47:
                    e eVar4 = c2.f;
                    eVar4.e = a2.getFloat(index, eVar4.e);
                    break;
                case 48:
                    e eVar5 = c2.f;
                    eVar5.f = a2.getFloat(index, eVar5.f);
                    break;
                case 49:
                    e eVar6 = c2.f;
                    eVar6.g = a2.getDimension(index, eVar6.g);
                    break;
                case 50:
                    e eVar7 = c2.f;
                    eVar7.h = a2.getDimension(index, eVar7.h);
                    break;
                case 51:
                    e eVar8 = c2.f;
                    eVar8.j = a2.getDimension(index, eVar8.j);
                    break;
                case 52:
                    e eVar9 = c2.f;
                    eVar9.k = a2.getDimension(index, eVar9.k);
                    break;
                case 53:
                    e eVar10 = c2.f;
                    eVar10.l = a2.getDimension(index, eVar10.l);
                    break;
                case 54:
                    b bVar40 = c2.e;
                    bVar40.Z = a2.getInt(index, bVar40.Z);
                    break;
                case 55:
                    b bVar41 = c2.e;
                    bVar41.a0 = a2.getInt(index, bVar41.a0);
                    break;
                case 56:
                    b bVar42 = c2.e;
                    bVar42.b0 = a2.getDimensionPixelSize(index, bVar42.b0);
                    break;
                case 57:
                    b bVar43 = c2.e;
                    bVar43.c0 = a2.getDimensionPixelSize(index, bVar43.c0);
                    break;
                case 58:
                    b bVar44 = c2.e;
                    bVar44.d0 = a2.getDimensionPixelSize(index, bVar44.d0);
                    break;
                case 59:
                    b bVar45 = c2.e;
                    bVar45.e0 = a2.getDimensionPixelSize(index, bVar45.e0);
                    break;
                case 60:
                    e eVar11 = c2.f;
                    eVar11.b = a2.getFloat(index, eVar11.b);
                    break;
                case 61:
                    b bVar46 = c2.e;
                    bVar46.B = lookupID(a2, index, bVar46.B);
                    break;
                case 62:
                    b bVar47 = c2.e;
                    bVar47.C = a2.getDimensionPixelSize(index, bVar47.C);
                    break;
                case 63:
                    b bVar48 = c2.e;
                    bVar48.D = a2.getFloat(index, bVar48.D);
                    break;
                case 64:
                    c cVar = c2.d;
                    cVar.b = lookupID(a2, index, cVar.b);
                    break;
                case 65:
                    if (a2.peekValue(index).type == 3) {
                        c2.d.d = a2.getString(index);
                    } else {
                        c2.d.d = dn4.o[a2.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    c2.d.f = a2.getInt(index, 0);
                    break;
                case 67:
                    c cVar2 = c2.d;
                    cVar2.i = a2.getFloat(index, cVar2.i);
                    break;
                case 68:
                    C0123d c0123d4 = c2.c;
                    c0123d4.e = a2.getFloat(index, c0123d4.e);
                    break;
                case 69:
                    c2.e.f0 = a2.getFloat(index, 1.0f);
                    break;
                case 70:
                    c2.e.g0 = a2.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    b bVar49 = c2.e;
                    bVar49.h0 = a2.getInt(index, bVar49.h0);
                    break;
                case 73:
                    b bVar50 = c2.e;
                    bVar50.i0 = a2.getDimensionPixelSize(index, bVar50.i0);
                    break;
                case 74:
                    c2.e.l0 = a2.getString(index);
                    break;
                case 75:
                    b bVar51 = c2.e;
                    bVar51.p0 = a2.getBoolean(index, bVar51.p0);
                    break;
                case 76:
                    c cVar3 = c2.d;
                    cVar3.e = a2.getInt(index, cVar3.e);
                    break;
                case 77:
                    c2.e.m0 = a2.getString(index);
                    break;
                case 78:
                    C0123d c0123d5 = c2.c;
                    c0123d5.c = a2.getInt(index, c0123d5.c);
                    break;
                case 79:
                    c cVar4 = c2.d;
                    cVar4.g = a2.getFloat(index, cVar4.g);
                    break;
                case 80:
                    b bVar52 = c2.e;
                    bVar52.n0 = a2.getBoolean(index, bVar52.n0);
                    break;
                case 81:
                    b bVar53 = c2.e;
                    bVar53.o0 = a2.getBoolean(index, bVar53.o0);
                    break;
                case 82:
                    c cVar5 = c2.d;
                    cVar5.c = a2.getInteger(index, cVar5.c);
                    break;
                case 83:
                    e eVar12 = c2.f;
                    eVar12.i = lookupID(a2, index, eVar12.i);
                    break;
                case 84:
                    c cVar6 = c2.d;
                    cVar6.k = a2.getInteger(index, cVar6.k);
                    break;
                case 85:
                    c cVar7 = c2.d;
                    cVar7.j = a2.getFloat(index, cVar7.j);
                    break;
                case 86:
                    int i3 = a2.peekValue(index).type;
                    if (i3 == 1) {
                        c2.d.n = a2.getResourceId(index, -1);
                        c cVar8 = c2.d;
                        if (cVar8.n != -1) {
                            cVar8.m = -2;
                        }
                    } else if (i3 == 3) {
                        c2.d.l = a2.getString(index);
                        if (c2.d.l.indexOf(rc4.b) > 0) {
                            c2.d.n = a2.getResourceId(index, -1);
                            c2.d.m = -2;
                        } else {
                            c2.d.m = -1;
                        }
                    } else {
                        c cVar9 = c2.d;
                        cVar9.m = a2.getInteger(index, cVar9.n);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + fw8.c + W.get(index));
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + fw8.c + W.get(index));
                    break;
                case 91:
                    b bVar54 = c2.e;
                    bVar54.s = lookupID(a2, index, bVar54.s);
                    break;
                case 92:
                    b bVar55 = c2.e;
                    bVar55.t = lookupID(a2, index, bVar55.t);
                    break;
                case 93:
                    b bVar56 = c2.e;
                    bVar56.N = a2.getDimensionPixelSize(index, bVar56.N);
                    break;
                case 94:
                    b bVar57 = c2.e;
                    bVar57.U = a2.getDimensionPixelSize(index, bVar57.U);
                    break;
                case 95:
                    k(c2.e, a2, index, 0);
                    break;
                case 96:
                    k(c2.e, a2, index, 1);
                    break;
                case 97:
                    b bVar58 = c2.e;
                    bVar58.q0 = a2.getInt(index, bVar58.q0);
                    break;
            }
        }
        b bVar59 = c2.e;
        if (bVar59.l0 != null) {
            bVar59.k0 = null;
        }
    }

    private static void populateOverride(Context ctx, a c2, TypedArray a2) {
        int indexCount = a2.getIndexCount();
        a.C0122a c0122a = new a.C0122a();
        c2.h = c0122a;
        c2.d.a = false;
        c2.e.b = false;
        c2.c.a = false;
        c2.f.a = false;
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = a2.getIndex(i2);
            switch (X.get(index)) {
                case 2:
                    c0122a.b(2, a2.getDimensionPixelSize(index, c2.e.K));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + fw8.c + W.get(index));
                    break;
                case 5:
                    c0122a.c(5, a2.getString(index));
                    break;
                case 6:
                    c0122a.b(6, a2.getDimensionPixelOffset(index, c2.e.E));
                    break;
                case 7:
                    c0122a.b(7, a2.getDimensionPixelOffset(index, c2.e.F));
                    break;
                case 8:
                    c0122a.b(8, a2.getDimensionPixelSize(index, c2.e.L));
                    break;
                case 11:
                    c0122a.b(11, a2.getDimensionPixelSize(index, c2.e.R));
                    break;
                case 12:
                    c0122a.b(12, a2.getDimensionPixelSize(index, c2.e.S));
                    break;
                case 13:
                    c0122a.b(13, a2.getDimensionPixelSize(index, c2.e.O));
                    break;
                case 14:
                    c0122a.b(14, a2.getDimensionPixelSize(index, c2.e.Q));
                    break;
                case 15:
                    c0122a.b(15, a2.getDimensionPixelSize(index, c2.e.T));
                    break;
                case 16:
                    c0122a.b(16, a2.getDimensionPixelSize(index, c2.e.P));
                    break;
                case 17:
                    c0122a.b(17, a2.getDimensionPixelOffset(index, c2.e.f));
                    break;
                case 18:
                    c0122a.b(18, a2.getDimensionPixelOffset(index, c2.e.g));
                    break;
                case 19:
                    c0122a.a(19, a2.getFloat(index, c2.e.h));
                    break;
                case 20:
                    c0122a.a(20, a2.getFloat(index, c2.e.y));
                    break;
                case 21:
                    c0122a.b(21, a2.getLayoutDimension(index, c2.e.e));
                    break;
                case 22:
                    c0122a.b(22, U[a2.getInt(index, c2.c.b)]);
                    break;
                case 23:
                    c0122a.b(23, a2.getLayoutDimension(index, c2.e.d));
                    break;
                case 24:
                    c0122a.b(24, a2.getDimensionPixelSize(index, c2.e.H));
                    break;
                case 27:
                    c0122a.b(27, a2.getInt(index, c2.e.G));
                    break;
                case 28:
                    c0122a.b(28, a2.getDimensionPixelSize(index, c2.e.I));
                    break;
                case 31:
                    c0122a.b(31, a2.getDimensionPixelSize(index, c2.e.M));
                    break;
                case 34:
                    c0122a.b(34, a2.getDimensionPixelSize(index, c2.e.J));
                    break;
                case 37:
                    c0122a.a(37, a2.getFloat(index, c2.e.z));
                    break;
                case 38:
                    int resourceId = a2.getResourceId(index, c2.a);
                    c2.a = resourceId;
                    c0122a.b(38, resourceId);
                    break;
                case 39:
                    c0122a.a(39, a2.getFloat(index, c2.e.W));
                    break;
                case 40:
                    c0122a.a(40, a2.getFloat(index, c2.e.V));
                    break;
                case 41:
                    c0122a.b(41, a2.getInt(index, c2.e.X));
                    break;
                case 42:
                    c0122a.b(42, a2.getInt(index, c2.e.Y));
                    break;
                case 43:
                    c0122a.a(43, a2.getFloat(index, c2.c.d));
                    break;
                case 44:
                    c0122a.d(44, true);
                    c0122a.a(44, a2.getDimension(index, c2.f.n));
                    break;
                case 45:
                    c0122a.a(45, a2.getFloat(index, c2.f.c));
                    break;
                case 46:
                    c0122a.a(46, a2.getFloat(index, c2.f.d));
                    break;
                case 47:
                    c0122a.a(47, a2.getFloat(index, c2.f.e));
                    break;
                case 48:
                    c0122a.a(48, a2.getFloat(index, c2.f.f));
                    break;
                case 49:
                    c0122a.a(49, a2.getDimension(index, c2.f.g));
                    break;
                case 50:
                    c0122a.a(50, a2.getDimension(index, c2.f.h));
                    break;
                case 51:
                    c0122a.a(51, a2.getDimension(index, c2.f.j));
                    break;
                case 52:
                    c0122a.a(52, a2.getDimension(index, c2.f.k));
                    break;
                case 53:
                    c0122a.a(53, a2.getDimension(index, c2.f.l));
                    break;
                case 54:
                    c0122a.b(54, a2.getInt(index, c2.e.Z));
                    break;
                case 55:
                    c0122a.b(55, a2.getInt(index, c2.e.a0));
                    break;
                case 56:
                    c0122a.b(56, a2.getDimensionPixelSize(index, c2.e.b0));
                    break;
                case 57:
                    c0122a.b(57, a2.getDimensionPixelSize(index, c2.e.c0));
                    break;
                case 58:
                    c0122a.b(58, a2.getDimensionPixelSize(index, c2.e.d0));
                    break;
                case 59:
                    c0122a.b(59, a2.getDimensionPixelSize(index, c2.e.e0));
                    break;
                case 60:
                    c0122a.a(60, a2.getFloat(index, c2.f.b));
                    break;
                case 62:
                    c0122a.b(62, a2.getDimensionPixelSize(index, c2.e.C));
                    break;
                case 63:
                    c0122a.a(63, a2.getFloat(index, c2.e.D));
                    break;
                case 64:
                    c0122a.b(64, lookupID(a2, index, c2.d.b));
                    break;
                case 65:
                    if (a2.peekValue(index).type == 3) {
                        c0122a.c(65, a2.getString(index));
                    } else {
                        c0122a.c(65, dn4.o[a2.getInteger(index, 0)]);
                    }
                    break;
                case 66:
                    c0122a.b(66, a2.getInt(index, 0));
                    break;
                case 67:
                    c0122a.a(67, a2.getFloat(index, c2.d.i));
                    break;
                case 68:
                    c0122a.a(68, a2.getFloat(index, c2.c.e));
                    break;
                case 69:
                    c0122a.a(69, a2.getFloat(index, 1.0f));
                    break;
                case 70:
                    c0122a.a(70, a2.getFloat(index, 1.0f));
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    c0122a.b(72, a2.getInt(index, c2.e.h0));
                    break;
                case 73:
                    c0122a.b(73, a2.getDimensionPixelSize(index, c2.e.i0));
                    break;
                case 74:
                    c0122a.c(74, a2.getString(index));
                    break;
                case 75:
                    c0122a.d(75, a2.getBoolean(index, c2.e.p0));
                    break;
                case 76:
                    c0122a.b(76, a2.getInt(index, c2.d.e));
                    break;
                case 77:
                    c0122a.c(77, a2.getString(index));
                    break;
                case 78:
                    c0122a.b(78, a2.getInt(index, c2.c.c));
                    break;
                case 79:
                    c0122a.a(79, a2.getFloat(index, c2.d.g));
                    break;
                case 80:
                    c0122a.d(80, a2.getBoolean(index, c2.e.n0));
                    break;
                case 81:
                    c0122a.d(81, a2.getBoolean(index, c2.e.o0));
                    break;
                case 82:
                    c0122a.b(82, a2.getInteger(index, c2.d.c));
                    break;
                case 83:
                    c0122a.b(83, lookupID(a2, index, c2.f.i));
                    break;
                case 84:
                    c0122a.b(84, a2.getInteger(index, c2.d.k));
                    break;
                case 85:
                    c0122a.a(85, a2.getFloat(index, c2.d.j));
                    break;
                case 86:
                    int i3 = a2.peekValue(index).type;
                    if (i3 == 1) {
                        c2.d.n = a2.getResourceId(index, -1);
                        c0122a.b(89, c2.d.n);
                        c cVar = c2.d;
                        if (cVar.n != -1) {
                            cVar.m = -2;
                            c0122a.b(88, -2);
                        }
                    } else if (i3 == 3) {
                        c2.d.l = a2.getString(index);
                        c0122a.c(90, c2.d.l);
                        if (c2.d.l.indexOf(rc4.b) > 0) {
                            c2.d.n = a2.getResourceId(index, -1);
                            c0122a.b(89, c2.d.n);
                            c2.d.m = -2;
                            c0122a.b(88, -2);
                        } else {
                            c2.d.m = -1;
                            c0122a.b(88, -1);
                        }
                    } else {
                        c cVar2 = c2.d;
                        cVar2.m = a2.getInteger(index, cVar2.n);
                        c0122a.b(88, c2.d.m);
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + fw8.c + W.get(index));
                    break;
                case 93:
                    c0122a.b(93, a2.getDimensionPixelSize(index, c2.e.N));
                    break;
                case 94:
                    c0122a.b(94, a2.getDimensionPixelSize(index, c2.e.U));
                    break;
                case 95:
                    k(c0122a, a2, index, 0);
                    break;
                case 96:
                    k(c0122a, a2, index, 1);
                    break;
                case 97:
                    c0122a.b(97, a2.getInt(index, c2.e.q0));
                    break;
                case 98:
                    if (MotionLayout.l3) {
                        int resourceId2 = a2.getResourceId(index, c2.a);
                        c2.a = resourceId2;
                        if (resourceId2 == -1) {
                            c2.b = a2.getString(index);
                        }
                    } else if (a2.peekValue(index).type == 3) {
                        c2.b = a2.getString(index);
                    } else {
                        c2.a = a2.getResourceId(index, c2.a);
                    }
                    break;
                case 99:
                    c0122a.d(99, a2.getBoolean(index, c2.e.i));
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setDeltaValue(a c2, int type, float value) {
        if (type == 19) {
            c2.e.h = value;
        }
        if (type == 20) {
            c2.e.y = value;
            return;
        }
        if (type == 37) {
            c2.e.z = value;
            return;
        }
        if (type == 60) {
            c2.f.b = value;
            return;
        }
        if (type == 63) {
            c2.e.D = value;
            return;
        }
        if (type == 79) {
            c2.d.g = value;
            return;
        }
        if (type == 85) {
            c2.d.j = value;
            return;
        }
        if (type != 87) {
            if (type == 39) {
                c2.e.W = value;
                return;
            }
            if (type == 40) {
                c2.e.V = value;
                return;
            }
            switch (type) {
                case 43:
                    c2.c.d = value;
                    break;
                case 44:
                    e eVar = c2.f;
                    eVar.n = value;
                    eVar.m = true;
                    break;
                case 45:
                    c2.f.c = value;
                    break;
                case 46:
                    c2.f.d = value;
                    break;
                case 47:
                    c2.f.e = value;
                    break;
                case 48:
                    c2.f.f = value;
                    break;
                case 49:
                    c2.f.g = value;
                    break;
                case 50:
                    c2.f.h = value;
                    break;
                case 51:
                    c2.f.j = value;
                    break;
                case 52:
                    c2.f.k = value;
                    break;
                case 53:
                    c2.f.l = value;
                    break;
                default:
                    switch (type) {
                        case 67:
                            c2.d.i = value;
                            break;
                        case 68:
                            c2.c.e = value;
                            break;
                        case 69:
                            c2.e.f0 = value;
                            break;
                        case 70:
                            c2.e.g0 = value;
                            break;
                        default:
                            Log.w("ConstraintSet", "Unknown attribute 0x");
                            break;
                    }
                    break;
            }
        }
    }

    private String sideToString(int side) {
        switch (side) {
            case 1:
                return itg.m0;
            case 2:
                return itg.o0;
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    private static String[] splitString(String str) {
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        boolean z2 = false;
        for (int i3 = 0; i3 < charArray.length; i3++) {
            char c2 = charArray[i3];
            if (c2 == ',' && !z2) {
                arrayList.add(new String(charArray, i2, i3 - i2));
                i2 = i3 + 1;
            } else if (c2 == '\"') {
                z2 = !z2;
            }
        }
        arrayList.add(new String(charArray, i2, charArray.length - i2));
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public void addColorAttributes(String... attributeName) {
        addAttributes(androidx.constraintlayout.widget.a.b.COLOR_TYPE, attributeName);
    }

    public void addFloatAttributes(String... attributeName) {
        addAttributes(androidx.constraintlayout.widget.a.b.FLOAT_TYPE, attributeName);
    }

    public void addIntAttributes(String... attributeName) {
        addAttributes(androidx.constraintlayout.widget.a.b.INT_TYPE, attributeName);
    }

    public void addStringAttributes(String... attributeName) {
        addAttributes(androidx.constraintlayout.widget.a.b.STRING_TYPE, attributeName);
    }

    public void addToHorizontalChain(int viewId, int leftId, int rightId) {
        connect(viewId, 1, leftId, leftId == 0 ? 1 : 2, 0);
        connect(viewId, 2, rightId, rightId == 0 ? 2 : 1, 0);
        if (leftId != 0) {
            connect(leftId, 2, viewId, 1, 0);
        }
        if (rightId != 0) {
            connect(rightId, 1, viewId, 2, 0);
        }
    }

    public void addToHorizontalChainRTL(int viewId, int leftId, int rightId) {
        connect(viewId, 6, leftId, leftId == 0 ? 6 : 7, 0);
        connect(viewId, 7, rightId, rightId == 0 ? 7 : 6, 0);
        if (leftId != 0) {
            connect(leftId, 7, viewId, 6, 0);
        }
        if (rightId != 0) {
            connect(rightId, 6, viewId, 7, 0);
        }
    }

    public void addToVerticalChain(int viewId, int topId, int bottomId) {
        connect(viewId, 3, topId, topId == 0 ? 3 : 4, 0);
        connect(viewId, 4, bottomId, bottomId == 0 ? 4 : 3, 0);
        if (topId != 0) {
            connect(topId, 4, viewId, 3, 0);
        }
        if (bottomId != 0) {
            connect(bottomId, 3, viewId, 4, 0);
        }
    }

    public void applyCustomAttributes(ConstraintLayout constraintLayout) {
        a aVar;
        int childCount = constraintLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            if (!this.g.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + li3.getName(childAt));
            } else {
                if (this.f && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (this.g.containsKey(Integer.valueOf(id)) && (aVar = this.g.get(Integer.valueOf(id))) != null) {
                    androidx.constraintlayout.widget.a.setAttributes(childAt, aVar.g);
                }
            }
        }
    }

    public void applyDeltaFrom(d cs) {
        for (a aVar : cs.g.values()) {
            if (aVar.h != null) {
                if (aVar.b != null) {
                    Iterator<Integer> it = this.g.keySet().iterator();
                    while (it.hasNext()) {
                        a constraint = getConstraint(it.next().intValue());
                        String str = constraint.e.m0;
                        if (str != null && aVar.b.matches(str)) {
                            aVar.h.e(constraint);
                            constraint.g.putAll((HashMap) aVar.g.clone());
                        }
                    }
                } else {
                    aVar.h.e(getConstraint(aVar.a));
                }
            }
        }
    }

    public void applyTo(ConstraintLayout constraintLayout) {
        h(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public void applyToHelper(ConstraintHelper helper, iu2 child, ConstraintLayout.b layoutParams, SparseArray<iu2> mapIdToWidget) {
        a aVar;
        int id = helper.getId();
        if (this.g.containsKey(Integer.valueOf(id)) && (aVar = this.g.get(Integer.valueOf(id))) != null && (child instanceof g77)) {
            helper.loadParameters(aVar, (g77) child, layoutParams, mapIdToWidget);
        }
    }

    public void applyToLayoutParams(int id, ConstraintLayout.b layoutParams) {
        a aVar;
        if (!this.g.containsKey(Integer.valueOf(id)) || (aVar = this.g.get(Integer.valueOf(id))) == null) {
            return;
        }
        aVar.applyTo(layoutParams);
    }

    public void applyToWithoutCustom(ConstraintLayout constraintLayout) {
        h(constraintLayout, false);
        constraintLayout.setConstraintSet(null);
    }

    public void center(int centerID, int firstID, int firstSide, int firstMargin, int secondId, int secondSide, int secondMargin, float bias) {
        if (firstMargin < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        }
        if (secondMargin < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        }
        if (bias <= 0.0f || bias > 1.0f) {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
        }
        if (firstSide == 1 || firstSide == 2) {
            connect(centerID, 1, firstID, firstSide, firstMargin);
            connect(centerID, 2, secondId, secondSide, secondMargin);
            a aVar = this.g.get(Integer.valueOf(centerID));
            if (aVar != null) {
                aVar.e.y = bias;
                return;
            }
            return;
        }
        if (firstSide == 6 || firstSide == 7) {
            connect(centerID, 6, firstID, firstSide, firstMargin);
            connect(centerID, 7, secondId, secondSide, secondMargin);
            a aVar2 = this.g.get(Integer.valueOf(centerID));
            if (aVar2 != null) {
                aVar2.e.y = bias;
                return;
            }
            return;
        }
        connect(centerID, 3, firstID, firstSide, firstMargin);
        connect(centerID, 4, secondId, secondSide, secondMargin);
        a aVar3 = this.g.get(Integer.valueOf(centerID));
        if (aVar3 != null) {
            aVar3.e.z = bias;
        }
    }

    public void centerHorizontally(int centerID, int leftId, int leftSide, int leftMargin, int rightId, int rightSide, int rightMargin, float bias) {
        connect(centerID, 1, leftId, leftSide, leftMargin);
        connect(centerID, 2, rightId, rightSide, rightMargin);
        a aVar = this.g.get(Integer.valueOf(centerID));
        if (aVar != null) {
            aVar.e.y = bias;
        }
    }

    public void centerHorizontallyRtl(int centerID, int startId, int startSide, int startMargin, int endId, int endSide, int endMargin, float bias) {
        connect(centerID, 6, startId, startSide, startMargin);
        connect(centerID, 7, endId, endSide, endMargin);
        a aVar = this.g.get(Integer.valueOf(centerID));
        if (aVar != null) {
            aVar.e.y = bias;
        }
    }

    public void centerVertically(int centerID, int topId, int topSide, int topMargin, int bottomId, int bottomSide, int bottomMargin, float bias) {
        connect(centerID, 3, topId, topSide, topMargin);
        connect(centerID, 4, bottomId, bottomSide, bottomMargin);
        a aVar = this.g.get(Integer.valueOf(centerID));
        if (aVar != null) {
            aVar.e.z = bias;
        }
    }

    public void clear(int viewId) {
        this.g.remove(Integer.valueOf(viewId));
    }

    public void clone(Context context, int constraintLayoutId) {
        clone((ConstraintLayout) LayoutInflater.from(context).inflate(constraintLayoutId, (ViewGroup) null));
    }

    public void connect(int startID, int startSide, int endID, int endSide, int margin) {
        if (!this.g.containsKey(Integer.valueOf(startID))) {
            this.g.put(Integer.valueOf(startID), new a());
        }
        a aVar = this.g.get(Integer.valueOf(startID));
        if (aVar == null) {
            return;
        }
        switch (startSide) {
            case 1:
                if (endSide == 1) {
                    b bVar = aVar.e;
                    bVar.j = endID;
                    bVar.k = -1;
                } else {
                    if (endSide != 2) {
                        throw new IllegalArgumentException("Left to " + sideToString(endSide) + " undefined");
                    }
                    b bVar2 = aVar.e;
                    bVar2.k = endID;
                    bVar2.j = -1;
                }
                aVar.e.H = margin;
                return;
            case 2:
                if (endSide == 1) {
                    b bVar3 = aVar.e;
                    bVar3.l = endID;
                    bVar3.m = -1;
                } else {
                    if (endSide != 2) {
                        throw new IllegalArgumentException("right to " + sideToString(endSide) + " undefined");
                    }
                    b bVar4 = aVar.e;
                    bVar4.m = endID;
                    bVar4.l = -1;
                }
                aVar.e.I = margin;
                return;
            case 3:
                if (endSide == 3) {
                    b bVar5 = aVar.e;
                    bVar5.n = endID;
                    bVar5.o = -1;
                    bVar5.r = -1;
                    bVar5.s = -1;
                    bVar5.t = -1;
                } else {
                    if (endSide != 4) {
                        throw new IllegalArgumentException("right to " + sideToString(endSide) + " undefined");
                    }
                    b bVar6 = aVar.e;
                    bVar6.o = endID;
                    bVar6.n = -1;
                    bVar6.r = -1;
                    bVar6.s = -1;
                    bVar6.t = -1;
                }
                aVar.e.J = margin;
                return;
            case 4:
                if (endSide == 4) {
                    b bVar7 = aVar.e;
                    bVar7.q = endID;
                    bVar7.p = -1;
                    bVar7.r = -1;
                    bVar7.s = -1;
                    bVar7.t = -1;
                } else {
                    if (endSide != 3) {
                        throw new IllegalArgumentException("right to " + sideToString(endSide) + " undefined");
                    }
                    b bVar8 = aVar.e;
                    bVar8.p = endID;
                    bVar8.q = -1;
                    bVar8.r = -1;
                    bVar8.s = -1;
                    bVar8.t = -1;
                }
                aVar.e.K = margin;
                return;
            case 5:
                if (endSide == 5) {
                    b bVar9 = aVar.e;
                    bVar9.r = endID;
                    bVar9.q = -1;
                    bVar9.p = -1;
                    bVar9.n = -1;
                    bVar9.o = -1;
                    return;
                }
                if (endSide == 3) {
                    b bVar10 = aVar.e;
                    bVar10.s = endID;
                    bVar10.q = -1;
                    bVar10.p = -1;
                    bVar10.n = -1;
                    bVar10.o = -1;
                    return;
                }
                if (endSide != 4) {
                    throw new IllegalArgumentException("right to " + sideToString(endSide) + " undefined");
                }
                b bVar11 = aVar.e;
                bVar11.t = endID;
                bVar11.q = -1;
                bVar11.p = -1;
                bVar11.n = -1;
                bVar11.o = -1;
                return;
            case 6:
                if (endSide == 6) {
                    b bVar12 = aVar.e;
                    bVar12.v = endID;
                    bVar12.u = -1;
                } else {
                    if (endSide != 7) {
                        throw new IllegalArgumentException("right to " + sideToString(endSide) + " undefined");
                    }
                    b bVar13 = aVar.e;
                    bVar13.u = endID;
                    bVar13.v = -1;
                }
                aVar.e.M = margin;
                return;
            case 7:
                if (endSide == 7) {
                    b bVar14 = aVar.e;
                    bVar14.x = endID;
                    bVar14.w = -1;
                } else {
                    if (endSide != 6) {
                        throw new IllegalArgumentException("right to " + sideToString(endSide) + " undefined");
                    }
                    b bVar15 = aVar.e;
                    bVar15.w = endID;
                    bVar15.x = -1;
                }
                aVar.e.L = margin;
                return;
            default:
                throw new IllegalArgumentException(sideToString(startSide) + " to " + sideToString(endSide) + " unknown");
        }
    }

    public void constrainCircle(int viewId, int id, int radius, float angle) {
        b bVar = get(viewId).e;
        bVar.B = id;
        bVar.C = radius;
        bVar.D = angle;
    }

    public void constrainDefaultHeight(int viewId, int height) {
        get(viewId).e.a0 = height;
    }

    public void constrainDefaultWidth(int viewId, int width) {
        get(viewId).e.Z = width;
    }

    public void constrainHeight(int viewId, int height) {
        get(viewId).e.e = height;
    }

    public void constrainMaxHeight(int viewId, int height) {
        get(viewId).e.c0 = height;
    }

    public void constrainMaxWidth(int viewId, int width) {
        get(viewId).e.b0 = width;
    }

    public void constrainMinHeight(int viewId, int height) {
        get(viewId).e.e0 = height;
    }

    public void constrainMinWidth(int viewId, int width) {
        get(viewId).e.d0 = width;
    }

    public void constrainPercentHeight(int viewId, float percent) {
        get(viewId).e.g0 = percent;
    }

    public void constrainPercentWidth(int viewId, float percent) {
        get(viewId).e.f0 = percent;
    }

    public void constrainWidth(int viewId, int width) {
        get(viewId).e.d = width;
    }

    public void constrainedHeight(int viewId, boolean constrained) {
        get(viewId).e.o0 = constrained;
    }

    public void constrainedWidth(int viewId, boolean constrained) {
        get(viewId).e.n0 = constrained;
    }

    public void create(int guidelineID, int orientation) {
        b bVar = get(guidelineID).e;
        bVar.a = true;
        bVar.G = orientation;
    }

    public void createBarrier(int id, int direction, int margin, int... referenced) {
        b bVar = get(id).e;
        bVar.j0 = 1;
        bVar.h0 = direction;
        bVar.i0 = margin;
        bVar.a = false;
        bVar.k0 = referenced;
    }

    public void createHorizontalChain(int leftId, int leftSide, int rightId, int rightSide, int[] chainIds, float[] weights, int style) {
        createHorizontalChain(leftId, leftSide, rightId, rightSide, chainIds, weights, style, 1, 2);
    }

    public void createHorizontalChainRtl(int startId, int startSide, int endId, int endSide, int[] chainIds, float[] weights, int style) {
        createHorizontalChain(startId, startSide, endId, endSide, chainIds, weights, style, 6, 7);
    }

    public void createVerticalChain(int topId, int topSide, int bottomId, int bottomSide, int[] chainIds, float[] weights, int style) {
        if (chainIds.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (weights != null && weights.length != chainIds.length) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (weights != null) {
            get(chainIds[0]).e.V = weights[0];
        }
        get(chainIds[0]).e.Y = style;
        connect(chainIds[0], 3, topId, topSide, 0);
        for (int i2 = 1; i2 < chainIds.length; i2++) {
            int i3 = i2 - 1;
            connect(chainIds[i2], 3, chainIds[i3], 4, 0);
            connect(chainIds[i3], 4, chainIds[i2], 3, 0);
            if (weights != null) {
                get(chainIds[i2]).e.V = weights[i2];
            }
        }
        connect(chainIds[chainIds.length - 1], 4, bottomId, bottomSide, 0);
    }

    public void dump(androidx.constraintlayout.motion.widget.b scene, int... ids) {
        HashSet hashSet;
        Set<Integer> setKeySet = this.g.keySet();
        if (ids.length != 0) {
            hashSet = new HashSet();
            for (int i2 : ids) {
                hashSet.add(Integer.valueOf(i2));
            }
        } else {
            hashSet = new HashSet(setKeySet);
        }
        System.out.println(hashSet.size() + " constraints");
        StringBuilder sb = new StringBuilder();
        for (Integer num : (Integer[]) hashSet.toArray(new Integer[0])) {
            a aVar = this.g.get(num);
            if (aVar != null) {
                sb.append("<Constraint id=");
                sb.append(num);
                sb.append(" \n");
                aVar.e.dump(scene, sb);
                sb.append("/>\n");
            }
        }
        System.out.println(sb.toString());
    }

    public boolean getApplyElevation(int viewId) {
        return get(viewId).f.m;
    }

    public a getConstraint(int id) {
        if (this.g.containsKey(Integer.valueOf(id))) {
            return this.g.get(Integer.valueOf(id));
        }
        return null;
    }

    public HashMap<String, androidx.constraintlayout.widget.a> getCustomAttributeSet() {
        return this.e;
    }

    public int getHeight(int viewId) {
        return get(viewId).e.e;
    }

    public int[] getKnownIds() {
        Integer[] numArr = (Integer[]) this.g.keySet().toArray(new Integer[0]);
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = numArr[i2].intValue();
        }
        return iArr;
    }

    public a getParameters(int mId) {
        return get(mId);
    }

    public int[] getReferencedIds(int id) {
        int[] iArr = get(id).e.k0;
        return iArr == null ? new int[0] : Arrays.copyOf(iArr, iArr.length);
    }

    public int getVisibility(int viewId) {
        return get(viewId).c.b;
    }

    public int getVisibilityMode(int viewId) {
        return get(viewId).c.c;
    }

    public int getWidth(int viewId) {
        return get(viewId).e.d;
    }

    public void h(ConstraintLayout constraintLayout, boolean applyPostLayout) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.g.keySet());
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            if (!this.g.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + li3.getName(childAt));
            } else {
                if (this.f && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (this.g.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        a aVar = this.g.get(Integer.valueOf(id));
                        if (aVar != null) {
                            if (childAt instanceof Barrier) {
                                aVar.e.j0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id);
                                barrier.setType(aVar.e.h0);
                                barrier.setMargin(aVar.e.i0);
                                barrier.setAllowsGoneWidget(aVar.e.p0);
                                b bVar = aVar.e;
                                int[] iArr = bVar.k0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = bVar.l0;
                                    if (str != null) {
                                        bVar.k0 = convertReferenceString(barrier, str);
                                        barrier.setReferencedIds(aVar.e.k0);
                                    }
                                }
                            }
                            ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                            bVar2.validate();
                            aVar.applyTo(bVar2);
                            if (applyPostLayout) {
                                androidx.constraintlayout.widget.a.setAttributes(childAt, aVar.g);
                            }
                            childAt.setLayoutParams(bVar2);
                            C0123d c0123d = aVar.c;
                            if (c0123d.c == 0) {
                                childAt.setVisibility(c0123d.b);
                            }
                            childAt.setAlpha(aVar.c.d);
                            childAt.setRotation(aVar.f.b);
                            childAt.setRotationX(aVar.f.c);
                            childAt.setRotationY(aVar.f.d);
                            childAt.setScaleX(aVar.f.e);
                            childAt.setScaleY(aVar.f.f);
                            e eVar = aVar.f;
                            if (eVar.i != -1) {
                                View viewFindViewById = ((View) childAt.getParent()).findViewById(aVar.f.i);
                                if (viewFindViewById != null) {
                                    float top = (viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f;
                                    float left = (viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        float left2 = left - childAt.getLeft();
                                        float top2 = top - childAt.getTop();
                                        childAt.setPivotX(left2);
                                        childAt.setPivotY(top2);
                                    }
                                }
                            } else {
                                if (!Float.isNaN(eVar.g)) {
                                    childAt.setPivotX(aVar.f.g);
                                }
                                if (!Float.isNaN(aVar.f.h)) {
                                    childAt.setPivotY(aVar.f.h);
                                }
                            }
                            childAt.setTranslationX(aVar.f.j);
                            childAt.setTranslationY(aVar.f.k);
                            childAt.setTranslationZ(aVar.f.l);
                            e eVar2 = aVar.f;
                            if (eVar2.m) {
                                childAt.setElevation(eVar2.n);
                            }
                        }
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("WARNING NO CONSTRAINTS for view ");
                        sb.append(id);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = this.g.get(num);
            if (aVar2 != null) {
                if (aVar2.e.j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    b bVar3 = aVar2.e;
                    int[] iArr2 = bVar3.k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar3.l0;
                        if (str2 != null) {
                            bVar3.k0 = convertReferenceString(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.e.k0);
                        }
                    }
                    barrier2.setType(aVar2.e.h0);
                    barrier2.setMargin(aVar2.e.i0);
                    ConstraintLayout.b bVarGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.validateParams();
                    aVar2.applyTo(bVarGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, bVarGenerateDefaultLayoutParams);
                }
                if (aVar2.e.a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.b bVarGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.applyTo(bVarGenerateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, bVarGenerateDefaultLayoutParams2);
                }
            }
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = constraintLayout.getChildAt(i3);
            if (childAt2 instanceof ConstraintHelper) {
                ((ConstraintHelper) childAt2).c(constraintLayout);
            }
        }
    }

    public boolean isForceId() {
        return this.f;
    }

    public void load(Context context, int resourceId) {
        XmlResourceParser xml = context.getResources().getXml(resourceId);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarFillFromAttributeList = fillFromAttributeList(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarFillFromAttributeList.e.a = true;
                    }
                    this.g.put(Integer.valueOf(aVarFillFromAttributeList.a), aVarFillFromAttributeList);
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (XmlPullParserException e3) {
            e3.printStackTrace();
        }
    }

    public void parseColorAttributes(a set, String attributes) {
        String[] strArrSplit = attributes.split(",");
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            String[] strArrSplit2 = strArrSplit[i2].split("=");
            if (strArrSplit2.length != 2) {
                Log.w("ConstraintSet", " Unable to parse " + strArrSplit[i2]);
            } else {
                set.setColorValue(strArrSplit2[0], Color.parseColor(strArrSplit2[1]));
            }
        }
    }

    public void parseFloatAttributes(a set, String attributes) {
        String[] strArrSplit = attributes.split(",");
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            String[] strArrSplit2 = strArrSplit[i2].split("=");
            if (strArrSplit2.length != 2) {
                Log.w("ConstraintSet", " Unable to parse " + strArrSplit[i2]);
            } else {
                set.setFloatValue(strArrSplit2[0], Float.parseFloat(strArrSplit2[1]));
            }
        }
    }

    public void parseIntAttributes(a set, String attributes) {
        String[] strArrSplit = attributes.split(",");
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            String[] strArrSplit2 = strArrSplit[i2].split("=");
            if (strArrSplit2.length != 2) {
                Log.w("ConstraintSet", " Unable to parse " + strArrSplit[i2]);
            } else {
                set.setFloatValue(strArrSplit2[0], Integer.decode(strArrSplit2[1]).intValue());
            }
        }
    }

    public void parseStringAttributes(a set, String attributes) {
        String[] strArrSplitString = splitString(attributes);
        for (int i2 = 0; i2 < strArrSplitString.length; i2++) {
            String[] strArrSplit = strArrSplitString[i2].split("=");
            Log.w("ConstraintSet", " Unable to parse " + strArrSplitString[i2]);
            set.setStringValue(strArrSplit[0], strArrSplit[1]);
        }
    }

    public void readFallback(d set) {
        for (Integer num : set.g.keySet()) {
            num.intValue();
            a aVar = set.g.get(num);
            if (!this.g.containsKey(num)) {
                this.g.put(num, new a());
            }
            a aVar2 = this.g.get(num);
            if (aVar2 != null) {
                b bVar = aVar2.e;
                if (!bVar.b) {
                    bVar.copyFrom(aVar.e);
                }
                C0123d c0123d = aVar2.c;
                if (!c0123d.a) {
                    c0123d.copyFrom(aVar.c);
                }
                e eVar = aVar2.f;
                if (!eVar.a) {
                    eVar.copyFrom(aVar.f);
                }
                c cVar = aVar2.d;
                if (!cVar.a) {
                    cVar.copyFrom(aVar.d);
                }
                for (String str : aVar.g.keySet()) {
                    if (!aVar2.g.containsKey(str)) {
                        aVar2.g.put(str, aVar.g.get(str));
                    }
                }
            }
        }
    }

    public void removeAttribute(String attributeName) {
        this.e.remove(attributeName);
    }

    public void removeFromHorizontalChain(int viewId) {
        a aVar;
        if (!this.g.containsKey(Integer.valueOf(viewId)) || (aVar = this.g.get(Integer.valueOf(viewId))) == null) {
            return;
        }
        b bVar = aVar.e;
        int i2 = bVar.k;
        int i3 = bVar.l;
        if (i2 != -1 || i3 != -1) {
            if (i2 == -1 || i3 == -1) {
                int i4 = bVar.m;
                if (i4 != -1) {
                    connect(i2, 2, i4, 2, 0);
                } else {
                    int i5 = bVar.j;
                    if (i5 != -1) {
                        connect(i3, 1, i5, 1, 0);
                    }
                }
            } else {
                connect(i2, 2, i3, 1, 0);
                connect(i3, 1, i2, 2, 0);
            }
            clear(viewId, 1);
            clear(viewId, 2);
            return;
        }
        int i6 = bVar.u;
        int i7 = bVar.w;
        if (i6 != -1 || i7 != -1) {
            if (i6 != -1 && i7 != -1) {
                connect(i6, 7, i7, 6, 0);
                connect(i7, 6, i2, 7, 0);
            } else if (i7 != -1) {
                int i8 = bVar.m;
                if (i8 != -1) {
                    connect(i2, 7, i8, 7, 0);
                } else {
                    int i9 = bVar.j;
                    if (i9 != -1) {
                        connect(i7, 6, i9, 6, 0);
                    }
                }
            }
        }
        clear(viewId, 6);
        clear(viewId, 7);
    }

    public void removeFromVerticalChain(int viewId) {
        if (this.g.containsKey(Integer.valueOf(viewId))) {
            a aVar = this.g.get(Integer.valueOf(viewId));
            if (aVar == null) {
                return;
            }
            b bVar = aVar.e;
            int i2 = bVar.o;
            int i3 = bVar.p;
            if (i2 != -1 || i3 != -1) {
                if (i2 == -1 || i3 == -1) {
                    int i4 = bVar.q;
                    if (i4 != -1) {
                        connect(i2, 4, i4, 4, 0);
                    } else {
                        int i5 = bVar.n;
                        if (i5 != -1) {
                            connect(i3, 3, i5, 3, 0);
                        }
                    }
                } else {
                    connect(i2, 4, i3, 3, 0);
                    connect(i3, 3, i2, 4, 0);
                }
            }
        }
        clear(viewId, 3);
        clear(viewId, 4);
    }

    public void setAlpha(int viewId, float alpha) {
        get(viewId).c.d = alpha;
    }

    public void setApplyElevation(int viewId, boolean apply) {
        get(viewId).f.m = apply;
    }

    public void setBarrierType(int id, int type) {
        get(id).e.j0 = type;
    }

    public void setColorValue(int viewId, String attributeName, int value) {
        get(viewId).setColorValue(attributeName, value);
    }

    public void setDimensionRatio(int viewId, String ratio) {
        get(viewId).e.A = ratio;
    }

    public void setEditorAbsoluteX(int viewId, int position) {
        get(viewId).e.E = position;
    }

    public void setEditorAbsoluteY(int viewId, int position) {
        get(viewId).e.F = position;
    }

    public void setElevation(int viewId, float elevation) {
        get(viewId).f.n = elevation;
        get(viewId).f.m = true;
    }

    public void setFloatValue(int viewId, String attributeName, float value) {
        get(viewId).setFloatValue(attributeName, value);
    }

    public void setForceId(boolean forceId) {
        this.f = forceId;
    }

    public void setGoneMargin(int viewId, int anchor, int value) {
        a aVar = get(viewId);
        switch (anchor) {
            case 1:
                aVar.e.O = value;
                return;
            case 2:
                aVar.e.Q = value;
                return;
            case 3:
                aVar.e.P = value;
                return;
            case 4:
                aVar.e.R = value;
                return;
            case 5:
                aVar.e.U = value;
                return;
            case 6:
                aVar.e.T = value;
                return;
            case 7:
                aVar.e.S = value;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void setGuidelineBegin(int guidelineID, int margin) {
        get(guidelineID).e.f = margin;
        get(guidelineID).e.g = -1;
        get(guidelineID).e.h = -1.0f;
    }

    public void setGuidelineEnd(int guidelineID, int margin) {
        get(guidelineID).e.g = margin;
        get(guidelineID).e.f = -1;
        get(guidelineID).e.h = -1.0f;
    }

    public void setGuidelinePercent(int guidelineID, float ratio) {
        get(guidelineID).e.h = ratio;
        get(guidelineID).e.g = -1;
        get(guidelineID).e.f = -1;
    }

    public void setHorizontalBias(int viewId, float bias) {
        get(viewId).e.y = bias;
    }

    public void setHorizontalChainStyle(int viewId, int chainStyle) {
        get(viewId).e.X = chainStyle;
    }

    public void setHorizontalWeight(int viewId, float weight) {
        get(viewId).e.W = weight;
    }

    public void setIntValue(int viewId, String attributeName, int value) {
        get(viewId).setIntValue(attributeName, value);
    }

    public void setLayoutWrapBehavior(int viewId, int behavior) {
        if (behavior < 0 || behavior > 3) {
            return;
        }
        get(viewId).e.q0 = behavior;
    }

    public void setMargin(int viewId, int anchor, int value) {
        a aVar = get(viewId);
        switch (anchor) {
            case 1:
                aVar.e.H = value;
                return;
            case 2:
                aVar.e.I = value;
                return;
            case 3:
                aVar.e.J = value;
                return;
            case 4:
                aVar.e.K = value;
                return;
            case 5:
                aVar.e.N = value;
                return;
            case 6:
                aVar.e.M = value;
                return;
            case 7:
                aVar.e.L = value;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void setReferencedIds(int id, int... referenced) {
        get(id).e.k0 = referenced;
    }

    public void setRotation(int viewId, float rotation) {
        get(viewId).f.b = rotation;
    }

    public void setRotationX(int viewId, float rotationX) {
        get(viewId).f.c = rotationX;
    }

    public void setRotationY(int viewId, float rotationY) {
        get(viewId).f.d = rotationY;
    }

    public void setScaleX(int viewId, float scaleX) {
        get(viewId).f.e = scaleX;
    }

    public void setScaleY(int viewId, float scaleY) {
        get(viewId).f.f = scaleY;
    }

    public void setStringValue(int viewId, String attributeName, String value) {
        get(viewId).setStringValue(attributeName, value);
    }

    public void setTransformPivot(int viewId, float transformPivotX, float transformPivotY) {
        e eVar = get(viewId).f;
        eVar.h = transformPivotY;
        eVar.g = transformPivotX;
    }

    public void setTransformPivotX(int viewId, float transformPivotX) {
        get(viewId).f.g = transformPivotX;
    }

    public void setTransformPivotY(int viewId, float transformPivotY) {
        get(viewId).f.h = transformPivotY;
    }

    public void setTranslation(int viewId, float translationX, float translationY) {
        e eVar = get(viewId).f;
        eVar.j = translationX;
        eVar.k = translationY;
    }

    public void setTranslationX(int viewId, float translationX) {
        get(viewId).f.j = translationX;
    }

    public void setTranslationY(int viewId, float translationY) {
        get(viewId).f.k = translationY;
    }

    public void setTranslationZ(int viewId, float translationZ) {
        get(viewId).f.l = translationZ;
    }

    public void setValidateOnParse(boolean validate) {
        this.a = validate;
    }

    public void setVerticalBias(int viewId, float bias) {
        get(viewId).e.z = bias;
    }

    public void setVerticalChainStyle(int viewId, int chainStyle) {
        get(viewId).e.Y = chainStyle;
    }

    public void setVerticalWeight(int viewId, float weight) {
        get(viewId).e.V = weight;
    }

    public void setVisibility(int viewId, int visibility) {
        get(viewId).c.b = visibility;
    }

    public void setVisibilityMode(int viewId, int visibilityMode) {
        get(viewId).c.c = visibilityMode;
    }

    public void writeState(Writer writer, ConstraintLayout layout, int flags) throws IOException {
        writer.write("\n---------------------------------------------\n");
        if ((flags & 1) == 1) {
            new g(writer, layout, flags).e();
        } else {
            new f(writer, layout, flags).e();
        }
        writer.write("\n---------------------------------------------\n");
    }

    private void createHorizontalChain(int leftId, int leftSide, int rightId, int rightSide, int[] chainIds, float[] weights, int style, int left, int right) {
        if (chainIds.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (weights != null && weights.length != chainIds.length) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (weights != null) {
            get(chainIds[0]).e.W = weights[0];
        }
        get(chainIds[0]).e.X = style;
        connect(chainIds[0], left, leftId, leftSide, -1);
        for (int i2 = 1; i2 < chainIds.length; i2++) {
            int i3 = i2 - 1;
            connect(chainIds[i2], left, chainIds[i3], right, -1);
            connect(chainIds[i3], right, chainIds[i2], left, -1);
            if (weights != null) {
                get(chainIds[i2]).e.W = weights[i2];
            }
        }
        connect(chainIds[chainIds.length - 1], right, rightId, rightSide, -1);
    }

    public void clear(int viewId, int anchor) {
        a aVar;
        if (!this.g.containsKey(Integer.valueOf(viewId)) || (aVar = this.g.get(Integer.valueOf(viewId))) == null) {
            return;
        }
        switch (anchor) {
            case 1:
                b bVar = aVar.e;
                bVar.k = -1;
                bVar.j = -1;
                bVar.H = -1;
                bVar.O = Integer.MIN_VALUE;
                return;
            case 2:
                b bVar2 = aVar.e;
                bVar2.m = -1;
                bVar2.l = -1;
                bVar2.I = -1;
                bVar2.Q = Integer.MIN_VALUE;
                return;
            case 3:
                b bVar3 = aVar.e;
                bVar3.o = -1;
                bVar3.n = -1;
                bVar3.J = 0;
                bVar3.P = Integer.MIN_VALUE;
                return;
            case 4:
                b bVar4 = aVar.e;
                bVar4.p = -1;
                bVar4.q = -1;
                bVar4.K = 0;
                bVar4.R = Integer.MIN_VALUE;
                return;
            case 5:
                b bVar5 = aVar.e;
                bVar5.r = -1;
                bVar5.s = -1;
                bVar5.t = -1;
                bVar5.N = 0;
                bVar5.U = Integer.MIN_VALUE;
                return;
            case 6:
                b bVar6 = aVar.e;
                bVar6.u = -1;
                bVar6.v = -1;
                bVar6.M = 0;
                bVar6.T = Integer.MIN_VALUE;
                return;
            case 7:
                b bVar7 = aVar.e;
                bVar7.w = -1;
                bVar7.x = -1;
                bVar7.L = 0;
                bVar7.S = Integer.MIN_VALUE;
                return;
            case 8:
                b bVar8 = aVar.e;
                bVar8.D = -1.0f;
                bVar8.C = -1;
                bVar8.B = -1;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void clone(d set) {
        this.g.clear();
        for (Integer num : set.g.keySet()) {
            a aVar = set.g.get(num);
            if (aVar != null) {
                this.g.put(num, aVar.m730clone());
            }
        }
    }

    public void centerHorizontally(int viewId, int toView) {
        if (toView == 0) {
            center(viewId, 0, 1, 0, 0, 2, 0, 0.5f);
        } else {
            center(viewId, toView, 2, 0, toView, 1, 0, 0.5f);
        }
    }

    public void centerHorizontallyRtl(int viewId, int toView) {
        if (toView == 0) {
            center(viewId, 0, 6, 0, 0, 7, 0, 0.5f);
        } else {
            center(viewId, toView, 7, 0, toView, 6, 0, 0.5f);
        }
    }

    public void centerVertically(int viewId, int toView) {
        if (toView == 0) {
            center(viewId, 0, 3, 0, 0, 4, 0, 0.5f);
        } else {
            center(viewId, toView, 4, 0, toView, 3, 0, 0.5f);
        }
    }

    public void clone(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.g.clear();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.g.containsKey(Integer.valueOf(id))) {
                this.g.put(Integer.valueOf(id), new a());
            }
            a aVar = this.g.get(Integer.valueOf(id));
            if (aVar != null) {
                aVar.g = androidx.constraintlayout.widget.a.extractAttributes(this.e, childAt);
                aVar.fillFrom(id, bVar);
                aVar.c.b = childAt.getVisibility();
                aVar.c.d = childAt.getAlpha();
                aVar.f.b = childAt.getRotation();
                aVar.f.c = childAt.getRotationX();
                aVar.f.d = childAt.getRotationY();
                aVar.f.e = childAt.getScaleX();
                aVar.f.f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    e eVar = aVar.f;
                    eVar.g = pivotX;
                    eVar.h = pivotY;
                }
                aVar.f.j = childAt.getTranslationX();
                aVar.f.k = childAt.getTranslationY();
                aVar.f.l = childAt.getTranslationZ();
                e eVar2 = aVar.f;
                if (eVar2.m) {
                    eVar2.n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    aVar.e.p0 = barrier.getAllowsGoneWidget();
                    aVar.e.k0 = barrier.getReferencedIds();
                    aVar.e.h0 = barrier.getType();
                    aVar.e.i0 = barrier.getMargin();
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void load(Context context, XmlPullParser parser) {
        try {
            int eventType = parser.getEventType();
            a aVarFillFromAttributeList = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    parser.getName();
                } else if (eventType == 2) {
                    switch (parser.getName()) {
                        case "Constraint":
                            aVarFillFromAttributeList = fillFromAttributeList(context, Xml.asAttributeSet(parser), false);
                            break;
                        case "ConstraintOverride":
                            aVarFillFromAttributeList = fillFromAttributeList(context, Xml.asAttributeSet(parser), true);
                            break;
                        case "Guideline":
                            aVarFillFromAttributeList = fillFromAttributeList(context, Xml.asAttributeSet(parser), false);
                            b bVar = aVarFillFromAttributeList.e;
                            bVar.a = true;
                            bVar.b = true;
                            break;
                        case "Barrier":
                            aVarFillFromAttributeList = fillFromAttributeList(context, Xml.asAttributeSet(parser), false);
                            aVarFillFromAttributeList.e.j0 = 1;
                            break;
                        case "PropertySet":
                            if (aVarFillFromAttributeList != null) {
                                aVarFillFromAttributeList.c.a(context, Xml.asAttributeSet(parser));
                                break;
                            } else {
                                throw new RuntimeException("XML parser error must be within a Constraint " + parser.getLineNumber());
                            }
                            break;
                        case "Transform":
                            if (aVarFillFromAttributeList != null) {
                                aVarFillFromAttributeList.f.a(context, Xml.asAttributeSet(parser));
                                break;
                            } else {
                                throw new RuntimeException("XML parser error must be within a Constraint " + parser.getLineNumber());
                            }
                            break;
                        case "Layout":
                            if (aVarFillFromAttributeList != null) {
                                aVarFillFromAttributeList.e.a(context, Xml.asAttributeSet(parser));
                                break;
                            } else {
                                throw new RuntimeException("XML parser error must be within a Constraint " + parser.getLineNumber());
                            }
                            break;
                        case "Motion":
                            if (aVarFillFromAttributeList != null) {
                                aVarFillFromAttributeList.d.a(context, Xml.asAttributeSet(parser));
                                break;
                            } else {
                                throw new RuntimeException("XML parser error must be within a Constraint " + parser.getLineNumber());
                            }
                            break;
                        case "CustomAttribute":
                        case "CustomMethod":
                            if (aVarFillFromAttributeList != null) {
                                androidx.constraintlayout.widget.a.parse(context, parser, aVarFillFromAttributeList.g);
                                break;
                            } else {
                                throw new RuntimeException("XML parser error must be within a Constraint " + parser.getLineNumber());
                            }
                            break;
                    }
                } else if (eventType == 3) {
                    String lowerCase = parser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (lowerCase.equals("guideline")) {
                            }
                            break;
                        case -190376483:
                            if (lowerCase.equals("constraint")) {
                            }
                            break;
                        case 426575017:
                            if (lowerCase.equals("constraintoverride")) {
                            }
                            break;
                        case 2146106725:
                            if (lowerCase.equals("constraintset")) {
                            }
                            break;
                    }
                    if (r4 == 0) {
                        return;
                    }
                    if (r4 == 1 || r4 == 2 || r4 == 3) {
                        this.g.put(Integer.valueOf(aVarFillFromAttributeList.a), aVarFillFromAttributeList);
                        aVarFillFromAttributeList = null;
                    }
                }
                eventType = parser.next();
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (XmlPullParserException e3) {
            e3.printStackTrace();
        }
    }

    public void readFallback(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.g.containsKey(Integer.valueOf(id))) {
                this.g.put(Integer.valueOf(id), new a());
            }
            a aVar = this.g.get(Integer.valueOf(id));
            if (aVar != null) {
                if (!aVar.e.b) {
                    aVar.fillFrom(id, bVar);
                    if (childAt instanceof ConstraintHelper) {
                        aVar.e.k0 = ((ConstraintHelper) childAt).getReferencedIds();
                        if (childAt instanceof Barrier) {
                            Barrier barrier = (Barrier) childAt;
                            aVar.e.p0 = barrier.getAllowsGoneWidget();
                            aVar.e.h0 = barrier.getType();
                            aVar.e.i0 = barrier.getMargin();
                        }
                    }
                    aVar.e.b = true;
                }
                C0123d c0123d = aVar.c;
                if (!c0123d.a) {
                    c0123d.b = childAt.getVisibility();
                    aVar.c.d = childAt.getAlpha();
                    aVar.c.a = true;
                }
                e eVar = aVar.f;
                if (!eVar.a) {
                    eVar.a = true;
                    eVar.b = childAt.getRotation();
                    aVar.f.c = childAt.getRotationX();
                    aVar.f.d = childAt.getRotationY();
                    aVar.f.e = childAt.getScaleX();
                    aVar.f.f = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != 0.0d || pivotY != 0.0d) {
                        e eVar2 = aVar.f;
                        eVar2.g = pivotX;
                        eVar2.h = pivotY;
                    }
                    aVar.f.j = childAt.getTranslationX();
                    aVar.f.k = childAt.getTranslationY();
                    aVar.f.l = childAt.getTranslationZ();
                    e eVar3 = aVar.f;
                    if (eVar3.m) {
                        eVar3.n = childAt.getElevation();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setDeltaValue(a c2, int type, int value) {
        if (type == 6) {
            c2.e.E = value;
            return;
        }
        if (type == 7) {
            c2.e.F = value;
            return;
        }
        if (type == 8) {
            c2.e.L = value;
            return;
        }
        if (type == 27) {
            c2.e.G = value;
            return;
        }
        if (type == 28) {
            c2.e.I = value;
            return;
        }
        if (type == 41) {
            c2.e.X = value;
            return;
        }
        if (type == 42) {
            c2.e.Y = value;
            return;
        }
        if (type == 61) {
            c2.e.B = value;
            return;
        }
        if (type == 62) {
            c2.e.C = value;
            return;
        }
        if (type == 72) {
            c2.e.h0 = value;
            return;
        }
        if (type != 73) {
            switch (type) {
                case 2:
                    c2.e.K = value;
                    break;
                case 11:
                    c2.e.R = value;
                    break;
                case 12:
                    c2.e.S = value;
                    break;
                case 13:
                    c2.e.O = value;
                    break;
                case 14:
                    c2.e.Q = value;
                    break;
                case 15:
                    c2.e.T = value;
                    break;
                case 16:
                    c2.e.P = value;
                    break;
                case 17:
                    c2.e.f = value;
                    break;
                case 18:
                    c2.e.g = value;
                    break;
                case 31:
                    c2.e.M = value;
                    break;
                case 34:
                    c2.e.J = value;
                    break;
                case 38:
                    c2.a = value;
                    break;
                case 64:
                    c2.d.b = value;
                    break;
                case 66:
                    c2.d.f = value;
                    break;
                case 76:
                    c2.d.e = value;
                    break;
                case 78:
                    c2.c.c = value;
                    break;
                case 93:
                    c2.e.N = value;
                    break;
                case 94:
                    c2.e.U = value;
                    break;
                case 97:
                    c2.e.q0 = value;
                    break;
                default:
                    switch (type) {
                        case 21:
                            c2.e.e = value;
                            break;
                        case 22:
                            c2.c.b = value;
                            break;
                        case 23:
                            c2.e.d = value;
                            break;
                        case 24:
                            c2.e.H = value;
                            break;
                        default:
                            switch (type) {
                                case 54:
                                    c2.e.Z = value;
                                    break;
                                case 55:
                                    c2.e.a0 = value;
                                    break;
                                case 56:
                                    c2.e.b0 = value;
                                    break;
                                case 57:
                                    c2.e.c0 = value;
                                    break;
                                case 58:
                                    c2.e.d0 = value;
                                    break;
                                case 59:
                                    c2.e.e0 = value;
                                    break;
                                default:
                                    switch (type) {
                                        case 82:
                                            c2.d.c = value;
                                            break;
                                        case 83:
                                            c2.f.i = value;
                                            break;
                                        case 84:
                                            c2.d.k = value;
                                            break;
                                        default:
                                            switch (type) {
                                                case 87:
                                                    break;
                                                case 88:
                                                    c2.d.m = value;
                                                    break;
                                                case 89:
                                                    c2.d.n = value;
                                                    break;
                                                default:
                                                    Log.w("ConstraintSet", "Unknown attribute 0x");
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        c2.e.i0 = value;
    }

    public void clone(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.g.clear();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraints.getChildAt(i2);
            Constraints.a aVar = (Constraints.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.g.containsKey(Integer.valueOf(id))) {
                this.g.put(Integer.valueOf(id), new a());
            }
            a aVar2 = this.g.get(Integer.valueOf(id));
            if (aVar2 != null) {
                if (childAt instanceof ConstraintHelper) {
                    aVar2.fillFromConstraints((ConstraintHelper) childAt, id, aVar);
                }
                aVar2.fillFromConstraints(id, aVar);
            }
        }
    }

    public void connect(int startID, int startSide, int endID, int endSide) {
        if (!this.g.containsKey(Integer.valueOf(startID))) {
            this.g.put(Integer.valueOf(startID), new a());
        }
        a aVar = this.g.get(Integer.valueOf(startID));
        if (aVar == null) {
            return;
        }
        switch (startSide) {
            case 1:
                if (endSide == 1) {
                    b bVar = aVar.e;
                    bVar.j = endID;
                    bVar.k = -1;
                    return;
                } else if (endSide == 2) {
                    b bVar2 = aVar.e;
                    bVar2.k = endID;
                    bVar2.j = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + sideToString(endSide) + " undefined");
                }
            case 2:
                if (endSide == 1) {
                    b bVar3 = aVar.e;
                    bVar3.l = endID;
                    bVar3.m = -1;
                    return;
                } else {
                    if (endSide != 2) {
                        throw new IllegalArgumentException("right to " + sideToString(endSide) + " undefined");
                    }
                    b bVar4 = aVar.e;
                    bVar4.m = endID;
                    bVar4.l = -1;
                    return;
                }
            case 3:
                if (endSide == 3) {
                    b bVar5 = aVar.e;
                    bVar5.n = endID;
                    bVar5.o = -1;
                    bVar5.r = -1;
                    bVar5.s = -1;
                    bVar5.t = -1;
                    return;
                }
                if (endSide != 4) {
                    throw new IllegalArgumentException("right to " + sideToString(endSide) + " undefined");
                }
                b bVar6 = aVar.e;
                bVar6.o = endID;
                bVar6.n = -1;
                bVar6.r = -1;
                bVar6.s = -1;
                bVar6.t = -1;
                return;
            case 4:
                if (endSide == 4) {
                    b bVar7 = aVar.e;
                    bVar7.q = endID;
                    bVar7.p = -1;
                    bVar7.r = -1;
                    bVar7.s = -1;
                    bVar7.t = -1;
                    return;
                }
                if (endSide != 3) {
                    throw new IllegalArgumentException("right to " + sideToString(endSide) + " undefined");
                }
                b bVar8 = aVar.e;
                bVar8.p = endID;
                bVar8.q = -1;
                bVar8.r = -1;
                bVar8.s = -1;
                bVar8.t = -1;
                return;
            case 5:
                if (endSide == 5) {
                    b bVar9 = aVar.e;
                    bVar9.r = endID;
                    bVar9.q = -1;
                    bVar9.p = -1;
                    bVar9.n = -1;
                    bVar9.o = -1;
                    return;
                }
                if (endSide == 3) {
                    b bVar10 = aVar.e;
                    bVar10.s = endID;
                    bVar10.q = -1;
                    bVar10.p = -1;
                    bVar10.n = -1;
                    bVar10.o = -1;
                    return;
                }
                if (endSide != 4) {
                    throw new IllegalArgumentException("right to " + sideToString(endSide) + " undefined");
                }
                b bVar11 = aVar.e;
                bVar11.t = endID;
                bVar11.q = -1;
                bVar11.p = -1;
                bVar11.n = -1;
                bVar11.o = -1;
                return;
            case 6:
                if (endSide == 6) {
                    b bVar12 = aVar.e;
                    bVar12.v = endID;
                    bVar12.u = -1;
                    return;
                } else {
                    if (endSide != 7) {
                        throw new IllegalArgumentException("right to " + sideToString(endSide) + " undefined");
                    }
                    b bVar13 = aVar.e;
                    bVar13.u = endID;
                    bVar13.v = -1;
                    return;
                }
            case 7:
                if (endSide == 7) {
                    b bVar14 = aVar.e;
                    bVar14.x = endID;
                    bVar14.w = -1;
                    return;
                } else {
                    if (endSide != 6) {
                        throw new IllegalArgumentException("right to " + sideToString(endSide) + " undefined");
                    }
                    b bVar15 = aVar.e;
                    bVar15.w = endID;
                    bVar15.x = -1;
                    return;
                }
            default:
                throw new IllegalArgumentException(sideToString(startSide) + " to " + sideToString(endSide) + " unknown");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setDeltaValue(a c2, int type, String value) {
        if (type == 5) {
            c2.e.A = value;
            return;
        }
        if (type == 65) {
            c2.d.d = value;
            return;
        }
        if (type == 74) {
            b bVar = c2.e;
            bVar.l0 = value;
            bVar.k0 = null;
        } else if (type == 77) {
            c2.e.m0 = value;
        } else if (type != 87) {
            if (type != 90) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                c2.d.l = value;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setDeltaValue(a c2, int type, boolean value) {
        if (type == 44) {
            c2.f.m = value;
            return;
        }
        if (type == 75) {
            c2.e.p0 = value;
            return;
        }
        if (type != 87) {
            if (type == 80) {
                c2.e.n0 = value;
            } else if (type != 81) {
                Log.w("ConstraintSet", "Unknown attribute 0x");
            } else {
                c2.e.o0 = value;
            }
        }
    }
}
