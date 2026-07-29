package defpackage;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class uia implements svg {
    public static final int T = 0;
    public static final int U = 1;
    public static final int V = 2;
    public static final int W = 3;
    public static final int X = 4;
    public static final int Y = 5;
    public static final int Z = 0;
    public static final int a0 = 1;
    public static final int b0 = 2;
    public static final int c0 = 3;
    public static final int d0 = 4;
    public static final int e0 = 5;
    public static final int f0 = 6;
    public static final int g0 = 1;
    public static final int h0 = 2;
    public static final String i0 = "MotionController";
    public static final boolean j0 = false;
    public static final boolean k0 = false;
    public static final int l0 = 0;
    public static final int m0 = 1;
    public static final int n0 = 2;
    public static final int o0 = 3;
    public static final int p0 = 4;
    public static final int q0 = 5;
    public static final int r0 = -1;
    public static final int s0 = -2;
    public static final int t0 = -3;
    public String[] A;
    public int[] B;
    public HashMap<String, sag> H;
    public HashMap<String, acf> I;
    public HashMap<String, rd8> J;
    public oja[] K;
    public String[] S;
    public xja i;
    public int j;
    public String k;
    public oa3[] q;
    public oa3 r;
    public float v;
    public float w;
    public int[] x;
    public double[] y;
    public double[] z;
    public pcd h = new pcd();
    public int l = -1;
    public qja m = new qja();
    public qja n = new qja();
    public xia o = new xia();
    public xia p = new xia();
    public float s = Float.NaN;
    public float t = 0.0f;
    public float u = 1.0f;
    public int C = 4;
    public float[] D = new float[4];
    public ArrayList<qja> E = new ArrayList<>();
    public float[] F = new float[1];
    public ArrayList<jja> G = new ArrayList<>();
    public int L = -1;
    public int M = -1;
    public xja N = null;
    public int O = -1;
    public float P = Float.NaN;
    public u54 Q = null;
    public boolean R = false;

    public static class a implements u54 {
        public float a;
        public final /* synthetic */ dn4 b;

        public a(dn4 dn4Var) {
            this.b = dn4Var;
        }

        @Override // defpackage.u54
        public float getInterpolation(float f) {
            this.a = f;
            return (float) this.b.get(f);
        }

        @Override // defpackage.u54
        public float getVelocity() {
            return (float) this.b.getDiff(this.a);
        }
    }

    public uia(xja xjaVar) {
        setView(xjaVar);
    }

    private float getAdjustedPosition(float f, float[] fArr) {
        float f2 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f3 = this.u;
            if (f3 != 1.0d) {
                float f4 = this.t;
                if (f < f4) {
                    f = 0.0f;
                }
                if (f > f4 && f < 1.0d) {
                    f = Math.min((f - f4) * f3, 1.0f);
                }
            }
        }
        dn4 dn4Var = this.m.a;
        float f5 = Float.NaN;
        for (qja qjaVar : this.E) {
            dn4 dn4Var2 = qjaVar.a;
            if (dn4Var2 != null) {
                float f6 = qjaVar.c;
                if (f6 < f) {
                    dn4Var = dn4Var2;
                    f2 = f6;
                } else if (Float.isNaN(f5)) {
                    f5 = qjaVar.c;
                }
            }
        }
        if (dn4Var != null) {
            float f7 = (Float.isNaN(f5) ? 1.0f : f5) - f2;
            double d = (f - f2) / f7;
            f = (((float) dn4Var.get(d)) * f7) + f2;
            if (fArr != null) {
                fArr[0] = (float) dn4Var.getDiff(d);
            }
        }
        return f;
    }

    private static u54 getInterpolator(int i, String str, int i2) {
        if (i != -1) {
            return null;
        }
        return new a(dn4.getInterpolator(str));
    }

    private float getPreCycleDistance() {
        char c;
        float fHypot;
        float[] fArr = new float[2];
        float f = 1.0f / 99;
        double d = 0.0d;
        double d2 = 0.0d;
        float f2 = 0.0f;
        int i = 0;
        while (i < 100) {
            float f3 = i * f;
            double d3 = f3;
            dn4 dn4Var = this.m.a;
            float f4 = Float.NaN;
            float f5 = 0.0f;
            for (qja qjaVar : this.E) {
                dn4 dn4Var2 = qjaVar.a;
                if (dn4Var2 != null) {
                    float f6 = qjaVar.c;
                    if (f6 < f3) {
                        dn4Var = dn4Var2;
                        f5 = f6;
                    } else if (Float.isNaN(f4)) {
                        f4 = qjaVar.c;
                    }
                }
            }
            if (dn4Var != null) {
                if (Float.isNaN(f4)) {
                    f4 = 1.0f;
                }
                float f7 = f4 - f5;
                d3 = (((float) dn4Var.get((f3 - f5) / f7)) * f7) + f5;
            }
            this.q[0].getPos(d3, this.y);
            float f8 = f2;
            int i2 = i;
            this.m.d(d3, this.x, this.y, fArr, 0);
            if (i2 > 0) {
                c = 0;
                fHypot = (float) (((double) f8) + Math.hypot(d2 - ((double) fArr[1]), d - ((double) fArr[0])));
            } else {
                c = 0;
                fHypot = f8;
            }
            d = fArr[c];
            i = i2 + 1;
            f2 = fHypot;
            d2 = fArr[1];
        }
        return f2;
    }

    private void insertKey(qja qjaVar) {
        qja qjaVar2 = null;
        for (qja qjaVar3 : this.E) {
            if (qjaVar.d == qjaVar3.d) {
                qjaVar2 = qjaVar3;
            }
        }
        if (qjaVar2 != null) {
            this.E.remove(qjaVar2);
        }
        int iBinarySearch = Collections.binarySearch(this.E, qjaVar);
        if (iBinarySearch == 0) {
            g9h.loge("MotionController", " KeyPath position \"" + qjaVar.d + "\" outside of range");
        }
        this.E.add((-iBinarySearch) - 1, qjaVar);
    }

    private void readView(qja qjaVar) {
        qjaVar.o(this.i.getX(), this.i.getY(), this.i.getWidth(), this.i.getHeight());
    }

    public void a(ArrayList<jja> arrayList) {
        this.G.addAll(arrayList);
    }

    public void addKey(jja jjaVar) {
        this.G.add(jjaVar);
    }

    public void b(float[] fArr, int i) {
        float f = 1.0f / (i - 1);
        HashMap<String, acf> map = this.I;
        if (map != null) {
            map.get("translationX");
        }
        HashMap<String, acf> map2 = this.I;
        if (map2 != null) {
            map2.get("translationY");
        }
        HashMap<String, rd8> map3 = this.J;
        if (map3 != null) {
            map3.get("translationX");
        }
        HashMap<String, rd8> map4 = this.J;
        if (map4 != null) {
            map4.get("translationY");
        }
        for (int i2 = 0; i2 < i; i2++) {
            float fMin = i2 * f;
            float f2 = this.u;
            float f3 = 0.0f;
            if (f2 != 1.0f) {
                float f4 = this.t;
                if (fMin < f4) {
                    fMin = 0.0f;
                }
                if (fMin > f4 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f4) * f2, 1.0f);
                }
            }
            double d = fMin;
            dn4 dn4Var = this.m.a;
            float f5 = Float.NaN;
            for (qja qjaVar : this.E) {
                dn4 dn4Var2 = qjaVar.a;
                if (dn4Var2 != null) {
                    float f6 = qjaVar.c;
                    if (f6 < fMin) {
                        dn4Var = dn4Var2;
                        f3 = f6;
                    } else if (Float.isNaN(f5)) {
                        f5 = qjaVar.c;
                    }
                }
            }
            if (dn4Var != null) {
                if (Float.isNaN(f5)) {
                    f5 = 1.0f;
                }
                float f7 = f5 - f3;
                d = (((float) dn4Var.get((fMin - f3) / f7)) * f7) + f3;
            }
            this.q[0].getPos(d, this.y);
            oa3 oa3Var = this.r;
            if (oa3Var != null) {
                double[] dArr = this.y;
                if (dArr.length > 0) {
                    oa3Var.getPos(d, dArr);
                }
            }
            this.m.c(this.x, this.y, fArr, i2 * 2);
        }
    }

    public int buildKeyFrames(float[] fArr, int[] iArr, int[] iArr2) {
        if (fArr == null) {
            return 0;
        }
        double[] timePoints = this.q[0].getTimePoints();
        if (iArr != null) {
            Iterator<qja> it = this.E.iterator();
            int i = 0;
            while (it.hasNext()) {
                iArr[i] = it.next().Y;
                i++;
            }
        }
        if (iArr2 != null) {
            Iterator<qja> it2 = this.E.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                iArr2[i2] = (int) (it2.next().d * 100.0f);
                i2++;
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < timePoints.length; i4++) {
            this.q[0].getPos(timePoints[i4], this.y);
            this.m.d(timePoints[i4], this.x, this.y, fArr, i3);
            i3 += 2;
        }
        return i3 / 2;
    }

    public void buildPath(float[] fArr, int i) {
        double d;
        float f = 1.0f;
        float f2 = 1.0f / (i - 1);
        HashMap<String, acf> map = this.I;
        acf acfVar = map == null ? null : map.get("translationX");
        HashMap<String, acf> map2 = this.I;
        acf acfVar2 = map2 == null ? null : map2.get("translationY");
        HashMap<String, rd8> map3 = this.J;
        rd8 rd8Var = map3 == null ? null : map3.get("translationX");
        HashMap<String, rd8> map4 = this.J;
        rd8 rd8Var2 = map4 != null ? map4.get("translationY") : null;
        int i2 = 0;
        while (i2 < i) {
            float fMin = i2 * f2;
            float f3 = this.u;
            float f4 = 0.0f;
            if (f3 != f) {
                float f5 = this.t;
                if (fMin < f5) {
                    fMin = 0.0f;
                }
                if (fMin > f5 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f5) * f3, f);
                }
            }
            float f6 = fMin;
            double d2 = f6;
            dn4 dn4Var = this.m.a;
            float f7 = Float.NaN;
            for (qja qjaVar : this.E) {
                dn4 dn4Var2 = qjaVar.a;
                double d3 = d2;
                if (dn4Var2 != null) {
                    float f8 = qjaVar.c;
                    if (f8 < f6) {
                        f4 = f8;
                        dn4Var = dn4Var2;
                    } else if (Float.isNaN(f7)) {
                        f7 = qjaVar.c;
                    }
                }
                d2 = d3;
            }
            double d4 = d2;
            if (dn4Var != null) {
                if (Float.isNaN(f7)) {
                    f7 = 1.0f;
                }
                float f9 = f7 - f4;
                d = (((float) dn4Var.get((f6 - f4) / f9)) * f9) + f4;
            } else {
                d = d4;
            }
            this.q[0].getPos(d, this.y);
            oa3 oa3Var = this.r;
            if (oa3Var != null) {
                double[] dArr = this.y;
                if (dArr.length > 0) {
                    oa3Var.getPos(d, dArr);
                }
            }
            int i3 = i2 * 2;
            int i4 = i2;
            this.m.d(d, this.x, this.y, fArr, i3);
            if (rd8Var != null) {
                fArr[i3] = fArr[i3] + rd8Var.get(f6);
            } else if (acfVar != null) {
                fArr[i3] = fArr[i3] + acfVar.get(f6);
            }
            if (rd8Var2 != null) {
                int i5 = i3 + 1;
                fArr[i5] = fArr[i5] + rd8Var2.get(f6);
            } else if (acfVar2 != null) {
                int i6 = i3 + 1;
                fArr[i6] = fArr[i6] + acfVar2.get(f6);
            }
            i2 = i4 + 1;
            f = 1.0f;
        }
    }

    public void buildRect(float f, float[] fArr, int i) {
        this.q[0].getPos(getAdjustedPosition(f, null), this.y);
        this.m.i(this.x, this.y, fArr, i);
    }

    public int c(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] timePoints = this.q[0].getTimePoints();
        if (iArr != null) {
            Iterator<qja> it = this.E.iterator();
            int i = 0;
            while (it.hasNext()) {
                iArr[i] = it.next().Y;
                i++;
            }
        }
        int i2 = 0;
        for (double d : timePoints) {
            this.q[0].getPos(d, this.y);
            this.m.c(this.x, this.y, fArr, i2);
            i2 += 2;
        }
        return i2 / 2;
    }

    public void d(float[] fArr, int i) {
        float f = 1.0f / (i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            this.q[0].getPos(getAdjustedPosition(i2 * f, null), this.y);
            this.m.i(this.x, this.y, fArr, i2 * 8);
        }
    }

    public void e(boolean z) {
    }

    public int f(String str, float[] fArr, int i) {
        acf acfVar = this.I.get(str);
        if (acfVar == null) {
            return -1;
        }
        for (int i2 = 0; i2 < fArr.length; i2++) {
            fArr[i2] = acfVar.get(i2 / (fArr.length - 1));
        }
        return fArr.length;
    }

    public void g(float f, float f2, float f3, float[] fArr) {
        double[] dArr;
        float adjustedPosition = getAdjustedPosition(f, this.F);
        oa3[] oa3VarArr = this.q;
        int i = 0;
        if (oa3VarArr == null) {
            qja qjaVar = this.n;
            float f4 = qjaVar.e;
            qja qjaVar2 = this.m;
            float f5 = f4 - qjaVar2.e;
            float f6 = qjaVar.f - qjaVar2.f;
            float f7 = (qjaVar.m - qjaVar2.m) + f5;
            float f8 = (qjaVar.C - qjaVar2.C) + f6;
            fArr[0] = (f5 * (1.0f - f2)) + (f7 * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f8 * f3);
            return;
        }
        double d = adjustedPosition;
        oa3VarArr[0].getSlope(d, this.z);
        this.q[0].getPos(d, this.y);
        float f9 = this.F[0];
        while (true) {
            dArr = this.z;
            if (i >= dArr.length) {
                break;
            }
            dArr[i] = dArr[i] * ((double) f9);
            i++;
        }
        oa3 oa3Var = this.r;
        if (oa3Var == null) {
            this.m.p(f2, f3, fArr, this.x, dArr, this.y);
            return;
        }
        double[] dArr2 = this.y;
        if (dArr2.length > 0) {
            oa3Var.getPos(d, dArr2);
            this.r.getSlope(d, this.z);
            this.m.p(f2, f3, fArr, this.x, this.z, this.y);
        }
    }

    public int getAnimateRelativeTo() {
        return this.m.M;
    }

    public void getCenter(double d, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.q[0].getPos(d, dArr);
        this.q[0].getSlope(d, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.m.e(d, this.x, dArr, fArr, dArr2, fArr2);
    }

    public float getCenterX() {
        return this.v;
    }

    public float getCenterY() {
        return this.w;
    }

    public int getDrawPath() {
        int iMax = this.m.b;
        Iterator<qja> it = this.E.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().b);
        }
        return Math.max(iMax, this.n.b);
    }

    public float getFinalHeight() {
        return this.n.C;
    }

    public float getFinalWidth() {
        return this.n.m;
    }

    public float getFinalX() {
        return this.n.e;
    }

    public float getFinalY() {
        return this.n.f;
    }

    @Override // defpackage.svg
    public int getId(String str) {
        return 0;
    }

    public qja getKeyFrame(int i) {
        return this.E.get(i);
    }

    public int getKeyFrameInfo(int i, int[] iArr) {
        float[] fArr = new float[2];
        int i2 = 0;
        int i3 = 0;
        for (jja jjaVar : this.G) {
            int i4 = jjaVar.k;
            if (i4 == i || i != -1) {
                iArr[i3] = 0;
                iArr[i3 + 1] = i4;
                int i5 = jjaVar.h;
                iArr[i3 + 2] = i5;
                double d = i5 / 100.0f;
                this.q[0].getPos(d, this.y);
                this.m.d(d, this.x, this.y, fArr, 0);
                iArr[i3 + 3] = Float.floatToIntBits(fArr[0]);
                int i6 = i3 + 4;
                iArr[i6] = Float.floatToIntBits(fArr[1]);
                if (jjaVar instanceof mja) {
                    mja mjaVar = (mja) jjaVar;
                    iArr[i3 + 5] = mjaVar.I;
                    iArr[i3 + 6] = Float.floatToIntBits(mjaVar.E);
                    i6 = i3 + 7;
                    iArr[i6] = Float.floatToIntBits(mjaVar.F);
                }
                int i7 = i6 + 1;
                iArr[i3] = i7 - i3;
                i2++;
                i3 = i7;
            }
        }
        return i2;
    }

    public int getKeyFramePositions(int[] iArr, float[] fArr) {
        int i = 0;
        int i2 = 0;
        for (jja jjaVar : this.G) {
            int i3 = jjaVar.h;
            iArr[i] = (jjaVar.k * 1000) + i3;
            double d = i3 / 100.0f;
            this.q[0].getPos(d, this.y);
            this.m.d(d, this.x, this.y, fArr, i2);
            i2 += 2;
            i++;
        }
        return i;
    }

    public float getStartHeight() {
        return this.m.C;
    }

    public float getStartWidth() {
        return this.m.m;
    }

    public float getStartX() {
        return this.m.e;
    }

    public float getStartY() {
        return this.m.f;
    }

    public int getTransformPivotTarget() {
        return this.M;
    }

    public xja getView() {
        return this.i;
    }

    public float h(int i, float f, float f2) {
        qja qjaVar = this.n;
        float f3 = qjaVar.e;
        qja qjaVar2 = this.m;
        float f4 = qjaVar2.e;
        float f5 = f3 - f4;
        float f6 = qjaVar.f;
        float f7 = qjaVar2.f;
        float f8 = f6 - f7;
        float f9 = f4 + (qjaVar2.m / 2.0f);
        float f10 = f7 + (qjaVar2.C / 2.0f);
        float fHypot = (float) Math.hypot(f5, f8);
        if (fHypot < 1.0E-7d) {
            return Float.NaN;
        }
        float f11 = f - f9;
        float f12 = f2 - f10;
        if (((float) Math.hypot(f11, f12)) == 0.0f) {
            return 0.0f;
        }
        float f13 = (f11 * f5) + (f12 * f8);
        if (i == 0) {
            return f13 / fHypot;
        }
        if (i == 1) {
            return (float) Math.sqrt((fHypot * fHypot) - (f13 * f13));
        }
        if (i == 2) {
            return f11 / f5;
        }
        if (i == 3) {
            return f12 / f5;
        }
        if (i == 4) {
            return f11 / f8;
        }
        if (i != 5) {
            return 0.0f;
        }
        return f12 / f8;
    }

    public double[] i(double d) {
        this.q[0].getPos(d, this.y);
        oa3 oa3Var = this.r;
        if (oa3Var != null) {
            double[] dArr = this.y;
            if (dArr.length > 0) {
                oa3Var.getPos(d, dArr);
            }
        }
        return this.y;
    }

    public boolean interpolate(xja xjaVar, float f, long j, od8 od8Var) {
        float adjustedPosition = getAdjustedPosition(f, null);
        int i = this.O;
        if (i != -1) {
            float f2 = 1.0f / i;
            float fFloor = ((float) Math.floor(adjustedPosition / f2)) * f2;
            float f3 = (adjustedPosition % f2) / f2;
            if (!Float.isNaN(this.P)) {
                f3 = (f3 + this.P) % 1.0f;
            }
            u54 u54Var = this.Q;
            adjustedPosition = ((u54Var != null ? u54Var.getInterpolation(f3) : ((double) f3) > 0.5d ? 1.0f : 0.0f) * f2) + fFloor;
        }
        float f4 = adjustedPosition;
        HashMap<String, acf> map = this.I;
        if (map != null) {
            Iterator<acf> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().setProperty(xjaVar, f4);
            }
        }
        oa3[] oa3VarArr = this.q;
        if (oa3VarArr != null) {
            double d = f4;
            oa3VarArr[0].getPos(d, this.y);
            this.q[0].getSlope(d, this.z);
            oa3 oa3Var = this.r;
            if (oa3Var != null) {
                double[] dArr = this.y;
                if (dArr.length > 0) {
                    oa3Var.getPos(d, dArr);
                    this.r.getSlope(d, this.z);
                }
            }
            if (!this.R) {
                this.m.q(f4, xjaVar, this.x, this.y, this.z, null);
            }
            if (this.M != -1) {
                if (this.N == null) {
                    this.N = xjaVar.getParent().findViewById(this.M);
                }
                xja xjaVar2 = this.N;
                if (xjaVar2 != null) {
                    float top = (xjaVar2.getTop() + this.N.getBottom()) / 2.0f;
                    float left = (this.N.getLeft() + this.N.getRight()) / 2.0f;
                    if (xjaVar.getRight() - xjaVar.getLeft() > 0 && xjaVar.getBottom() - xjaVar.getTop() > 0) {
                        float left2 = left - xjaVar.getLeft();
                        float top2 = top - xjaVar.getTop();
                        xjaVar.setPivotX(left2);
                        xjaVar.setPivotY(top2);
                    }
                }
            }
            int i2 = 1;
            while (true) {
                oa3[] oa3VarArr2 = this.q;
                if (i2 >= oa3VarArr2.length) {
                    break;
                }
                oa3VarArr2[i2].getPos(d, this.D);
                this.m.X.get(this.A[i2 - 1]).setInterpolatedValue(xjaVar, this.D);
                i2++;
            }
            xia xiaVar = this.o;
            if (xiaVar.b == 0) {
                if (f4 <= 0.0f) {
                    xjaVar.setVisibility(xiaVar.c);
                } else if (f4 >= 1.0f) {
                    xjaVar.setVisibility(this.p.c);
                } else if (this.p.c != xiaVar.c) {
                    xjaVar.setVisibility(4);
                }
            }
            if (this.K != null) {
                int i3 = 0;
                while (true) {
                    oja[] ojaVarArr = this.K;
                    if (i3 >= ojaVarArr.length) {
                        break;
                    }
                    ojaVarArr[i3].conditionallyFire(f4, xjaVar);
                    i3++;
                }
            }
        } else {
            qja qjaVar = this.m;
            float f5 = qjaVar.e;
            qja qjaVar2 = this.n;
            float f6 = f5 + ((qjaVar2.e - f5) * f4);
            float f7 = qjaVar.f;
            float f8 = f7 + ((qjaVar2.f - f7) * f4);
            float f9 = qjaVar.m;
            float f10 = f9 + ((qjaVar2.m - f9) * f4);
            float f11 = qjaVar.C;
            float f12 = f6 + 0.5f;
            float f13 = f8 + 0.5f;
            xjaVar.layout((int) f12, (int) f13, (int) (f12 + f10), (int) (f13 + f11 + ((qjaVar2.C - f11) * f4)));
        }
        HashMap<String, rd8> map2 = this.J;
        if (map2 == null) {
            return false;
        }
        for (rd8 rd8Var : map2.values()) {
            if (rd8Var instanceof rd8.f) {
                double[] dArr2 = this.z;
                ((rd8.f) rd8Var).setPathRotate(xjaVar, f4, dArr2[0], dArr2[1]);
            } else {
                rd8Var.setProperty(xjaVar, f4);
            }
        }
        return false;
    }

    public mja j(int i, int i2, float f, float f2) {
        jt5 jt5Var = new jt5();
        qja qjaVar = this.m;
        float f3 = qjaVar.e;
        jt5Var.b = f3;
        float f4 = qjaVar.f;
        jt5Var.d = f4;
        jt5Var.c = f3 + qjaVar.m;
        jt5Var.a = f4 + qjaVar.C;
        jt5 jt5Var2 = new jt5();
        qja qjaVar2 = this.n;
        float f5 = qjaVar2.e;
        jt5Var2.b = f5;
        float f6 = qjaVar2.f;
        jt5Var2.d = f6;
        jt5Var2.c = f5 + qjaVar2.m;
        jt5Var2.a = f6 + qjaVar2.C;
        for (jja jjaVar : this.G) {
            if (jjaVar instanceof mja) {
                mja mjaVar = (mja) jjaVar;
                if (mjaVar.intersects(i, i2, jt5Var, jt5Var2, f, f2)) {
                    return mjaVar;
                }
            }
        }
        return null;
    }

    public void k(float f, int i, int i2, float f2, float f3, float[] fArr) {
        float adjustedPosition = getAdjustedPosition(f, this.F);
        HashMap<String, acf> map = this.I;
        acf acfVar = map == null ? null : map.get("translationX");
        HashMap<String, acf> map2 = this.I;
        acf acfVar2 = map2 == null ? null : map2.get("translationY");
        HashMap<String, acf> map3 = this.I;
        acf acfVar3 = map3 == null ? null : map3.get("rotationZ");
        HashMap<String, acf> map4 = this.I;
        acf acfVar4 = map4 == null ? null : map4.get("scaleX");
        HashMap<String, acf> map5 = this.I;
        acf acfVar5 = map5 == null ? null : map5.get("scaleY");
        HashMap<String, rd8> map6 = this.J;
        rd8 rd8Var = map6 == null ? null : map6.get("translationX");
        HashMap<String, rd8> map7 = this.J;
        rd8 rd8Var2 = map7 == null ? null : map7.get("translationY");
        HashMap<String, rd8> map8 = this.J;
        rd8 rd8Var3 = map8 == null ? null : map8.get("rotationZ");
        HashMap<String, rd8> map9 = this.J;
        rd8 rd8Var4 = map9 == null ? null : map9.get("scaleX");
        HashMap<String, rd8> map10 = this.J;
        rd8 rd8Var5 = map10 != null ? map10.get("scaleY") : null;
        mch mchVar = new mch();
        mchVar.clear();
        mchVar.setRotationVelocity(acfVar3, adjustedPosition);
        mchVar.setTranslationVelocity(acfVar, acfVar2, adjustedPosition);
        mchVar.setScaleVelocity(acfVar4, acfVar5, adjustedPosition);
        mchVar.setRotationVelocity(rd8Var3, adjustedPosition);
        mchVar.setTranslationVelocity(rd8Var, rd8Var2, adjustedPosition);
        mchVar.setScaleVelocity(rd8Var4, rd8Var5, adjustedPosition);
        oa3 oa3Var = this.r;
        if (oa3Var != null) {
            double[] dArr = this.y;
            if (dArr.length > 0) {
                double d = adjustedPosition;
                oa3Var.getPos(d, dArr);
                this.r.getSlope(d, this.z);
                this.m.p(f2, f3, fArr, this.x, this.z, this.y);
            }
            mchVar.applyTransform(f2, f3, i, i2, fArr);
            return;
        }
        int i3 = 0;
        if (this.q == null) {
            qja qjaVar = this.n;
            float f4 = qjaVar.e;
            qja qjaVar2 = this.m;
            float f5 = f4 - qjaVar2.e;
            rd8 rd8Var6 = rd8Var5;
            float f6 = qjaVar.f - qjaVar2.f;
            rd8 rd8Var7 = rd8Var4;
            float f7 = (qjaVar.m - qjaVar2.m) + f5;
            float f8 = (qjaVar.C - qjaVar2.C) + f6;
            fArr[0] = (f5 * (1.0f - f2)) + (f7 * f2);
            fArr[1] = (f6 * (1.0f - f3)) + (f8 * f3);
            mchVar.clear();
            mchVar.setRotationVelocity(acfVar3, adjustedPosition);
            mchVar.setTranslationVelocity(acfVar, acfVar2, adjustedPosition);
            mchVar.setScaleVelocity(acfVar4, acfVar5, adjustedPosition);
            mchVar.setRotationVelocity(rd8Var3, adjustedPosition);
            mchVar.setTranslationVelocity(rd8Var, rd8Var2, adjustedPosition);
            mchVar.setScaleVelocity(rd8Var7, rd8Var6, adjustedPosition);
            mchVar.applyTransform(f2, f3, i, i2, fArr);
            return;
        }
        double adjustedPosition2 = getAdjustedPosition(adjustedPosition, this.F);
        this.q[0].getSlope(adjustedPosition2, this.z);
        this.q[0].getPos(adjustedPosition2, this.y);
        float f9 = this.F[0];
        while (true) {
            double[] dArr2 = this.z;
            if (i3 >= dArr2.length) {
                this.m.p(f2, f3, fArr, this.x, dArr2, this.y);
                mchVar.applyTransform(f2, f3, i, i2, fArr);
                return;
            } else {
                dArr2[i3] = dArr2[i3] * ((double) f9);
                i3++;
            }
        }
    }

    public String l() {
        return this.i.getName();
    }

    public void m(xja xjaVar, mja mjaVar, float f, float f2, String[] strArr, float[] fArr) {
        jt5 jt5Var = new jt5();
        qja qjaVar = this.m;
        float f3 = qjaVar.e;
        jt5Var.b = f3;
        float f4 = qjaVar.f;
        jt5Var.d = f4;
        jt5Var.c = f3 + qjaVar.m;
        jt5Var.a = f4 + qjaVar.C;
        jt5 jt5Var2 = new jt5();
        qja qjaVar2 = this.n;
        float f5 = qjaVar2.e;
        jt5Var2.b = f5;
        float f6 = qjaVar2.f;
        jt5Var2.d = f6;
        jt5Var2.c = f5 + qjaVar2.m;
        jt5Var2.a = f6 + qjaVar2.C;
        mjaVar.positionAttributes(xjaVar, jt5Var, jt5Var2, f, f2, strArr, fArr);
    }

    public void n(pcd pcdVar, pcd pcdVar2, int i, int i2, int i3) {
        if (i == 1) {
            int i4 = pcdVar.b + pcdVar.c;
            pcdVar2.b = ((pcdVar.d + pcdVar.a) - pcdVar.width()) / 2;
            pcdVar2.d = i3 - ((i4 + pcdVar.height()) / 2);
            pcdVar2.c = pcdVar2.b + pcdVar.width();
            pcdVar2.a = pcdVar2.d + pcdVar.height();
            return;
        }
        if (i == 2) {
            int i5 = pcdVar.b + pcdVar.c;
            pcdVar2.b = i2 - (((pcdVar.d + pcdVar.a) + pcdVar.width()) / 2);
            pcdVar2.d = (i5 - pcdVar.height()) / 2;
            pcdVar2.c = pcdVar2.b + pcdVar.width();
            pcdVar2.a = pcdVar2.d + pcdVar.height();
            return;
        }
        if (i == 3) {
            int i6 = pcdVar.b + pcdVar.c;
            pcdVar2.b = ((pcdVar.height() / 2) + pcdVar.d) - (i6 / 2);
            pcdVar2.d = i3 - ((i6 + pcdVar.height()) / 2);
            pcdVar2.c = pcdVar2.b + pcdVar.width();
            pcdVar2.a = pcdVar2.d + pcdVar.height();
            return;
        }
        if (i != 4) {
            return;
        }
        int i7 = pcdVar.b + pcdVar.c;
        pcdVar2.b = i2 - (((pcdVar.a + pcdVar.d) + pcdVar.width()) / 2);
        pcdVar2.d = (i7 - pcdVar.height()) / 2;
        pcdVar2.c = pcdVar2.b + pcdVar.width();
        pcdVar2.a = pcdVar2.d + pcdVar.height();
    }

    public void o(xja xjaVar) {
        qja qjaVar = this.m;
        qjaVar.c = 0.0f;
        qjaVar.d = 0.0f;
        this.R = true;
        qjaVar.o(xjaVar.getX(), xjaVar.getY(), xjaVar.getWidth(), xjaVar.getHeight());
        this.n.o(xjaVar.getX(), xjaVar.getY(), xjaVar.getWidth(), xjaVar.getHeight());
        this.o.setState(xjaVar);
        this.p.setState(xjaVar);
    }

    public void setDrawPath(int i) {
        this.m.b = i;
    }

    public void setEnd(xja xjaVar) {
        qja qjaVar = this.n;
        qjaVar.c = 1.0f;
        qjaVar.d = 1.0f;
        readView(qjaVar);
        this.n.o(xjaVar.getLeft(), xjaVar.getTop(), xjaVar.getWidth(), xjaVar.getHeight());
        this.n.applyParameters(xjaVar);
        this.p.setState(xjaVar);
    }

    public void setPathMotionArc(int i) {
        this.L = i;
    }

    public void setStart(xja xjaVar) {
        qja qjaVar = this.m;
        qjaVar.c = 0.0f;
        qjaVar.d = 0.0f;
        qjaVar.o(xjaVar.getX(), xjaVar.getY(), xjaVar.getWidth(), xjaVar.getHeight());
        this.m.applyParameters(xjaVar);
        this.o.setState(xjaVar);
    }

    public void setStartState(vih vihVar, xja xjaVar, int i, int i2, int i3) {
        qja qjaVar = this.m;
        qjaVar.c = 0.0f;
        qjaVar.d = 0.0f;
        pcd pcdVar = new pcd();
        if (i == 1) {
            int i4 = vihVar.b + vihVar.d;
            pcdVar.b = ((vihVar.c + vihVar.e) - vihVar.width()) / 2;
            pcdVar.d = i2 - ((i4 + vihVar.height()) / 2);
            pcdVar.c = pcdVar.b + vihVar.width();
            pcdVar.a = pcdVar.d + vihVar.height();
        } else if (i == 2) {
            int i5 = vihVar.b + vihVar.d;
            pcdVar.b = i3 - (((vihVar.c + vihVar.e) + vihVar.width()) / 2);
            pcdVar.d = (i5 - vihVar.height()) / 2;
            pcdVar.c = pcdVar.b + vihVar.width();
            pcdVar.a = pcdVar.d + vihVar.height();
        }
        this.m.o(pcdVar.b, pcdVar.d, pcdVar.width(), pcdVar.height());
        this.o.setState(pcdVar, xjaVar, i, vihVar.a);
    }

    public void setTransformPivotTarget(int i) {
        this.M = i;
        this.N = null;
    }

    @Override // defpackage.svg
    public boolean setValue(int i, int i2) {
        if (i != 509) {
            return i == 704;
        }
        setPathMotionArc(i2);
        return true;
    }

    public void setView(xja xjaVar) {
        this.i = xjaVar;
    }

    public void setup(int i, int i2, float f, long j) {
        ArrayList arrayList;
        String[] strArr;
        int i3;
        qd3 qd3Var;
        acf acfVarMakeSpline;
        qd3 qd3Var2;
        Integer num;
        acf acfVarMakeSpline2;
        qd3 qd3Var3;
        new HashSet();
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet2 = new HashSet<>();
        HashSet<String> hashSet3 = new HashSet<>();
        HashMap<String, Integer> map = new HashMap<>();
        int i4 = this.L;
        if (i4 != -1) {
            this.m.L = i4;
        }
        this.o.a(this.p, hashSet2);
        ArrayList<jja> arrayList2 = this.G;
        if (arrayList2 != null) {
            arrayList = null;
            for (jja jjaVar : arrayList2) {
                if (jjaVar instanceof mja) {
                    mja mjaVar = (mja) jjaVar;
                    insertKey(new qja(i, i2, mjaVar, this.m, this.n));
                    int i5 = mjaVar.y;
                    if (i5 != -1) {
                        this.l = i5;
                    }
                } else if (jjaVar instanceof lja) {
                    jjaVar.getAttributeNames(hashSet3);
                } else if (jjaVar instanceof nja) {
                    jjaVar.getAttributeNames(hashSet);
                } else if (jjaVar instanceof oja) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((oja) jjaVar);
                } else {
                    jjaVar.setInterpolation(map);
                    jjaVar.getAttributeNames(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.K = (oja[]) arrayList.toArray(new oja[0]);
        }
        char c = 1;
        if (!hashSet2.isEmpty()) {
            this.I = new HashMap<>();
            for (String str : hashSet2) {
                if (str.startsWith("CUSTOM,")) {
                    ce8.b bVar = new ce8.b();
                    String str2 = str.split(",")[c];
                    for (jja jjaVar2 : this.G) {
                        HashMap<String, qd3> map2 = jjaVar2.l;
                        if (map2 != null && (qd3Var3 = map2.get(str2)) != null) {
                            bVar.append(jjaVar2.h, qd3Var3);
                        }
                    }
                    acfVarMakeSpline2 = acf.makeCustomSplineSet(str, bVar);
                } else {
                    acfVarMakeSpline2 = acf.makeSpline(str, j);
                }
                if (acfVarMakeSpline2 != null) {
                    acfVarMakeSpline2.setType(str);
                    this.I.put(str, acfVarMakeSpline2);
                }
                c = 1;
            }
            ArrayList<jja> arrayList3 = this.G;
            if (arrayList3 != null) {
                for (jja jjaVar3 : arrayList3) {
                    if (jjaVar3 instanceof kja) {
                        jjaVar3.addValues(this.I);
                    }
                }
            }
            this.o.addValues(this.I, 0);
            this.p.addValues(this.I, 100);
            for (String str3 : this.I.keySet()) {
                int iIntValue = (!map.containsKey(str3) || (num = map.get(str3)) == null) ? 0 : num.intValue();
                acf acfVar = this.I.get(str3);
                if (acfVar != null) {
                    acfVar.setup(iIntValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.H == null) {
                this.H = new HashMap<>();
            }
            for (String str4 : hashSet) {
                if (!this.H.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        ce8.b bVar2 = new ce8.b();
                        String str5 = str4.split(",")[1];
                        for (jja jjaVar4 : this.G) {
                            HashMap<String, qd3> map3 = jjaVar4.l;
                            if (map3 != null && (qd3Var2 = map3.get(str5)) != null) {
                                bVar2.append(jjaVar4.h, qd3Var2);
                            }
                        }
                        acfVarMakeSpline = acf.makeCustomSplineSet(str4, bVar2);
                    } else {
                        acfVarMakeSpline = acf.makeSpline(str4, j);
                    }
                    if (acfVarMakeSpline != null) {
                        acfVarMakeSpline.setType(str4);
                    }
                }
            }
            ArrayList<jja> arrayList4 = this.G;
            if (arrayList4 != null) {
                for (jja jjaVar5 : arrayList4) {
                    if (jjaVar5 instanceof nja) {
                        ((nja) jjaVar5).addTimeValues(this.H);
                    }
                }
            }
            for (String str6 : this.H.keySet()) {
                this.H.get(str6).setup(map.containsKey(str6) ? map.get(str6).intValue() : 0);
            }
        }
        int size = this.E.size();
        int i6 = size + 2;
        qja[] qjaVarArr = new qja[i6];
        qjaVarArr[0] = this.m;
        qjaVarArr[size + 1] = this.n;
        if (this.E.size() > 0 && this.l == jja.m) {
            this.l = 0;
        }
        Iterator<qja> it = this.E.iterator();
        int i7 = 1;
        while (it.hasNext()) {
            qjaVarArr[i7] = it.next();
            i7++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.n.X.keySet()) {
            if (this.m.X.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.A = strArr2;
        this.B = new int[strArr2.length];
        int i8 = 0;
        while (true) {
            strArr = this.A;
            if (i8 >= strArr.length) {
                break;
            }
            String str8 = strArr[i8];
            this.B[i8] = 0;
            for (int i9 = 0; i9 < i6; i9++) {
                if (qjaVarArr[i9].X.containsKey(str8) && (qd3Var = qjaVarArr[i9].X.get(str8)) != null) {
                    int[] iArr = this.B;
                    iArr[i8] = iArr[i8] + qd3Var.numberOfInterpolatedValues();
                    break;
                }
            }
            i8++;
        }
        boolean z = qjaVarArr[0].L != -1;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i10 = 1; i10 < i6; i10++) {
            qjaVarArr[i10].a(qjaVarArr[i10 - 1], zArr, this.A, z);
        }
        int i11 = 0;
        for (int i12 = 1; i12 < length; i12++) {
            if (zArr[i12]) {
                i11++;
            }
        }
        this.x = new int[i11];
        int i13 = 2;
        int iMax = Math.max(2, i11);
        this.y = new double[iMax];
        this.z = new double[iMax];
        int i14 = 0;
        for (int i15 = 1; i15 < length; i15++) {
            if (zArr[i15]) {
                this.x[i14] = i15;
                i14++;
            }
        }
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i6, this.x.length);
        double[] dArr2 = new double[i6];
        for (int i16 = 0; i16 < i6; i16++) {
            qjaVarArr[i16].b(dArr[i16], this.x);
            dArr2[i16] = qjaVarArr[i16].c;
        }
        int i17 = 0;
        while (true) {
            int[] iArr2 = this.x;
            if (i17 >= iArr2.length) {
                break;
            }
            if (iArr2[i17] < qja.u1.length) {
                String str9 = qja.u1[this.x[i17]] + " [";
                for (int i18 = 0; i18 < i6; i18++) {
                    str9 = str9 + dArr[i18][i17];
                }
            }
            i17++;
        }
        this.q = new oa3[this.A.length + 1];
        int i19 = 0;
        while (true) {
            String[] strArr3 = this.A;
            if (i19 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i19];
            int i20 = 0;
            int i21 = 0;
            double[] dArr3 = null;
            double[][] dArr4 = null;
            while (i20 < i6) {
                if (qjaVarArr[i20].j(str10)) {
                    if (dArr4 == null) {
                        dArr3 = new double[i6];
                        int[] iArr3 = new int[i13];
                        iArr3[1] = qjaVarArr[i20].h(str10);
                        i3 = 0;
                        iArr3[0] = i6;
                        dArr4 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iArr3);
                    } else {
                        i3 = 0;
                    }
                    qja qjaVar = qjaVarArr[i20];
                    dArr3[i21] = qjaVar.c;
                    qjaVar.g(str10, dArr4[i21], i3);
                    i21++;
                }
                i20++;
                i6 = i6;
                i13 = 2;
            }
            i19++;
            this.q[i19] = oa3.get(this.l, Arrays.copyOf(dArr3, i21), (double[][]) Arrays.copyOf(dArr4, i21));
            i6 = i6;
            i13 = 2;
        }
        int i22 = i6;
        this.q[0] = oa3.get(this.l, dArr2, dArr);
        if (qjaVarArr[0].L != -1) {
            int[] iArr4 = new int[i22];
            double[] dArr5 = new double[i22];
            double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i22, 2);
            for (int i23 = 0; i23 < i22; i23++) {
                qja qjaVar2 = qjaVarArr[i23];
                iArr4[i23] = qjaVar2.L;
                dArr5[i23] = qjaVar2.c;
                double[] dArr7 = dArr6[i23];
                dArr7[0] = qjaVar2.e;
                dArr7[1] = qjaVar2.f;
            }
            this.r = oa3.getArc(iArr4, dArr5, dArr6);
        }
        this.J = new HashMap<>();
        if (this.G != null) {
            float preCycleDistance = Float.NaN;
            for (String str11 : hashSet3) {
                rd8 rd8VarMakeWidgetCycle = rd8.makeWidgetCycle(str11);
                if (rd8VarMakeWidgetCycle != null) {
                    if (rd8VarMakeWidgetCycle.variesByPath() && Float.isNaN(preCycleDistance)) {
                        preCycleDistance = getPreCycleDistance();
                    }
                    rd8VarMakeWidgetCycle.setType(str11);
                    this.J.put(str11, rd8VarMakeWidgetCycle);
                }
            }
            for (jja jjaVar6 : this.G) {
                if (jjaVar6 instanceof lja) {
                    ((lja) jjaVar6).addCycleValues(this.J);
                }
            }
            Iterator<rd8> it2 = this.J.values().iterator();
            while (it2.hasNext()) {
                it2.next().setup(preCycleDistance);
            }
        }
    }

    public void setupRelative(uia uiaVar) {
        this.m.setupRelative(uiaVar, uiaVar.m);
        this.n.setupRelative(uiaVar, uiaVar.n);
    }

    public String toString() {
        return " start: x: " + this.m.e + " y: " + this.m.f + " end: x: " + this.n.e + " y: " + this.n.f;
    }

    @Override // defpackage.svg
    public boolean setValue(int i, float f) {
        return false;
    }

    @Override // defpackage.svg
    public boolean setValue(int i, String str) {
        if (705 == i) {
            System.out.println("TYPE_INTERPOLATOR  " + str);
            this.Q = getInterpolator(-1, str, 0);
        }
        return false;
    }

    @Override // defpackage.svg
    public boolean setValue(int i, boolean z) {
        return false;
    }
}
