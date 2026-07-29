package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class zia {
    public static final int N = 0;
    public static final int O = 1;
    public static final int P = 2;
    public static final int Q = 3;
    public static final int R = 4;
    public static final int S = 5;
    public static final int T = 0;
    public static final int U = 1;
    public static final int V = 2;
    public static final int W = 3;
    public static final int X = 4;
    public static final int Y = 5;
    public static final int Z = 6;
    public static final int a0 = 1;
    public static final int b0 = 2;
    public static final String c0 = "MotionController";
    public static final boolean d0 = false;
    public static final boolean e0 = false;
    public static final int f0 = 0;
    public static final int g0 = 1;
    public static final int h0 = 2;
    public static final int i0 = 3;
    public static final int j0 = 4;
    public static final int k0 = 5;
    public static final int l0 = -1;
    public static final int m0 = -2;
    public static final int n0 = -3;
    public HashMap<String, bjh> B;
    public HashMap<String, tih> C;
    public HashMap<String, yhh> D;
    public ue8[] E;
    public int F;
    public int G;
    public View H;
    public int I;
    public float J;
    public Interpolator K;
    public boolean L;
    public String[] M;
    public View b;
    public int c;
    public String e;
    public oa3[] k;
    public oa3 l;
    public float p;
    public float q;
    public int[] r;
    public double[] s;
    public double[] t;
    public String[] u;
    public int[] v;
    public Rect a = new Rect();
    public boolean d = false;
    public int f = -1;
    public pja g = new pja();
    public pja h = new pja();
    public wia i = new wia();
    public wia j = new wia();
    public float m = Float.NaN;
    public float n = 0.0f;
    public float o = 1.0f;
    public int w = 4;
    public float[] x = new float[4];
    public ArrayList<pja> y = new ArrayList<>();
    public float[] z = new float[1];
    public ArrayList<ld8> A = new ArrayList<>();

    public class a implements Interpolator {
        public final /* synthetic */ dn4 a;

        public a(final dn4 val$easing) {
            this.a = val$easing;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float v) {
            return (float) this.a.get(v);
        }
    }

    public zia(View view) {
        int i = ld8.f;
        this.F = i;
        this.G = i;
        this.H = null;
        this.I = i;
        this.J = Float.NaN;
        this.K = null;
        this.L = false;
        setView(view);
    }

    private float getAdjustedPosition(float position, float[] velocity) {
        float f = 0.0f;
        if (velocity != null) {
            velocity[0] = 1.0f;
        } else {
            float f2 = this.o;
            if (f2 != 1.0d) {
                float f3 = this.n;
                if (position < f3) {
                    position = 0.0f;
                }
                if (position > f3 && position < 1.0d) {
                    position = Math.min((position - f3) * f2, 1.0f);
                }
            }
        }
        dn4 dn4Var = this.g.a;
        float f4 = Float.NaN;
        for (pja pjaVar : this.y) {
            dn4 dn4Var2 = pjaVar.a;
            if (dn4Var2 != null) {
                float f5 = pjaVar.c;
                if (f5 < position) {
                    dn4Var = dn4Var2;
                    f = f5;
                } else if (Float.isNaN(f4)) {
                    f4 = pjaVar.c;
                }
            }
        }
        if (dn4Var != null) {
            float f6 = (Float.isNaN(f4) ? 1.0f : f4) - f;
            double d = (position - f) / f6;
            position = (((float) dn4Var.get(d)) * f6) + f;
            if (velocity != null) {
                velocity[0] = (float) dn4Var.getDiff(d);
            }
        }
        return position;
    }

    private static Interpolator getInterpolator(Context context, int type, String interpolatorString, int id) {
        if (type == -2) {
            return AnimationUtils.loadInterpolator(context, id);
        }
        if (type == -1) {
            return new a(dn4.getInterpolator(interpolatorString));
        }
        if (type == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (type == 1) {
            return new AccelerateInterpolator();
        }
        if (type == 2) {
            return new DecelerateInterpolator();
        }
        if (type == 4) {
            return new BounceInterpolator();
        }
        if (type != 5) {
            return null;
        }
        return new OvershootInterpolator();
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
            dn4 dn4Var = this.g.a;
            float f4 = Float.NaN;
            float f5 = 0.0f;
            for (pja pjaVar : this.y) {
                dn4 dn4Var2 = pjaVar.a;
                if (dn4Var2 != null) {
                    float f6 = pjaVar.c;
                    if (f6 < f3) {
                        dn4Var = dn4Var2;
                        f5 = f6;
                    } else if (Float.isNaN(f4)) {
                        f4 = pjaVar.c;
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
            this.k[0].getPos(d3, this.s);
            float f8 = f2;
            int i2 = i;
            this.g.d(d3, this.r, this.s, fArr, 0);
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

    private void insertKey(pja point) {
        int iBinarySearch = Collections.binarySearch(this.y, point);
        if (iBinarySearch == 0) {
            Log.e("MotionController", " KeyPath position \"" + point.d + "\" outside of range");
        }
        this.y.add((-iBinarySearch) - 1, point);
    }

    private void readView(pja motionPaths) {
        motionPaths.o((int) this.b.getX(), (int) this.b.getY(), this.b.getWidth(), this.b.getHeight());
    }

    public void a(ArrayList<ld8> list) {
        this.A.addAll(list);
    }

    public void addKey(ld8 key) {
        this.A.add(key);
    }

    public void b(float[] bounds, int pointCount) {
        float f = 1.0f / (pointCount - 1);
        HashMap<String, tih> map = this.C;
        if (map != null) {
            map.get("translationX");
        }
        HashMap<String, tih> map2 = this.C;
        if (map2 != null) {
            map2.get("translationY");
        }
        HashMap<String, yhh> map3 = this.D;
        if (map3 != null) {
            map3.get("translationX");
        }
        HashMap<String, yhh> map4 = this.D;
        if (map4 != null) {
            map4.get("translationY");
        }
        for (int i = 0; i < pointCount; i++) {
            float fMin = i * f;
            float f2 = this.o;
            float f3 = 0.0f;
            if (f2 != 1.0f) {
                float f4 = this.n;
                if (fMin < f4) {
                    fMin = 0.0f;
                }
                if (fMin > f4 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f4) * f2, 1.0f);
                }
            }
            double d = fMin;
            dn4 dn4Var = this.g.a;
            float f5 = Float.NaN;
            for (pja pjaVar : this.y) {
                dn4 dn4Var2 = pjaVar.a;
                if (dn4Var2 != null) {
                    float f6 = pjaVar.c;
                    if (f6 < fMin) {
                        dn4Var = dn4Var2;
                        f3 = f6;
                    } else if (Float.isNaN(f5)) {
                        f5 = pjaVar.c;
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
            this.k[0].getPos(d, this.s);
            oa3 oa3Var = this.l;
            if (oa3Var != null) {
                double[] dArr = this.s;
                if (dArr.length > 0) {
                    oa3Var.getPos(d, dArr);
                }
            }
            this.g.c(this.r, this.s, bounds, i * 2);
        }
    }

    public int c(float[] keyBounds, int[] mode) {
        if (keyBounds == null) {
            return 0;
        }
        double[] timePoints = this.k[0].getTimePoints();
        if (mode != null) {
            Iterator<pja> it = this.y.iterator();
            int i = 0;
            while (it.hasNext()) {
                mode[i] = it.next().Y;
                i++;
            }
        }
        int i2 = 0;
        for (double d : timePoints) {
            this.k[0].getPos(d, this.s);
            this.g.c(this.r, this.s, keyBounds, i2);
            i2 += 2;
        }
        return i2 / 2;
    }

    public int d(float[] keyFrames, int[] mode) {
        if (keyFrames == null) {
            return 0;
        }
        double[] timePoints = this.k[0].getTimePoints();
        if (mode != null) {
            Iterator<pja> it = this.y.iterator();
            int i = 0;
            while (it.hasNext()) {
                mode[i] = it.next().Y;
                i++;
            }
        }
        int i2 = 0;
        for (int i3 = 0; i3 < timePoints.length; i3++) {
            this.k[0].getPos(timePoints[i3], this.s);
            this.g.d(timePoints[i3], this.r, this.s, keyFrames, i2);
            i2 += 2;
        }
        return i2 / 2;
    }

    public void e(float[] points, int pointCount) {
        double d;
        float f = 1.0f;
        float f2 = 1.0f / (pointCount - 1);
        HashMap<String, tih> map = this.C;
        tih tihVar = map == null ? null : map.get("translationX");
        HashMap<String, tih> map2 = this.C;
        tih tihVar2 = map2 == null ? null : map2.get("translationY");
        HashMap<String, yhh> map3 = this.D;
        yhh yhhVar = map3 == null ? null : map3.get("translationX");
        HashMap<String, yhh> map4 = this.D;
        yhh yhhVar2 = map4 != null ? map4.get("translationY") : null;
        int i = 0;
        while (i < pointCount) {
            float fMin = i * f2;
            float f3 = this.o;
            float f4 = 0.0f;
            if (f3 != f) {
                float f5 = this.n;
                if (fMin < f5) {
                    fMin = 0.0f;
                }
                if (fMin > f5 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f5) * f3, f);
                }
            }
            float f6 = fMin;
            double d2 = f6;
            dn4 dn4Var = this.g.a;
            float f7 = Float.NaN;
            for (pja pjaVar : this.y) {
                dn4 dn4Var2 = pjaVar.a;
                double d3 = d2;
                if (dn4Var2 != null) {
                    float f8 = pjaVar.c;
                    if (f8 < f6) {
                        f4 = f8;
                        dn4Var = dn4Var2;
                    } else if (Float.isNaN(f7)) {
                        f7 = pjaVar.c;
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
            this.k[0].getPos(d, this.s);
            oa3 oa3Var = this.l;
            if (oa3Var != null) {
                double[] dArr = this.s;
                if (dArr.length > 0) {
                    oa3Var.getPos(d, dArr);
                }
            }
            int i2 = i * 2;
            int i3 = i;
            this.g.d(d, this.r, this.s, points, i2);
            if (yhhVar != null) {
                points[i2] = points[i2] + yhhVar.get(f6);
            } else if (tihVar != null) {
                points[i2] = points[i2] + tihVar.get(f6);
            }
            if (yhhVar2 != null) {
                int i4 = i2 + 1;
                points[i4] = points[i4] + yhhVar2.get(f6);
            } else if (tihVar2 != null) {
                int i5 = i2 + 1;
                points[i5] = points[i5] + tihVar2.get(f6);
            }
            i = i3 + 1;
            f = 1.0f;
        }
    }

    public void f(float p, float[] path, int offset) {
        this.k[0].getPos(getAdjustedPosition(p, null), this.s);
        this.g.i(this.r, this.s, path, offset);
    }

    public void g(float[] path, int pointCount) {
        float f = 1.0f / (pointCount - 1);
        for (int i = 0; i < pointCount; i++) {
            this.k[0].getPos(getAdjustedPosition(i * f, null), this.s);
            this.g.i(this.r, this.s, path, i * 8);
        }
    }

    public int getAnimateRelativeTo() {
        return this.g.M;
    }

    public void getCenter(double p, float[] pos, float[] vel) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.k[0].getPos(p, dArr);
        this.k[0].getSlope(p, dArr2);
        Arrays.fill(vel, 0.0f);
        this.g.e(p, this.r, dArr, pos, dArr2, vel);
    }

    public float getCenterX() {
        return this.p;
    }

    public float getCenterY() {
        return this.q;
    }

    public int getDrawPath() {
        int iMax = this.g.b;
        Iterator<pja> it = this.y.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().b);
        }
        return Math.max(iMax, this.h.b);
    }

    public float getFinalHeight() {
        return this.h.C;
    }

    public float getFinalWidth() {
        return this.h.m;
    }

    public float getFinalX() {
        return this.h.e;
    }

    public float getFinalY() {
        return this.h.f;
    }

    public int getKeyFrameInfo(int type, int[] info) {
        float[] fArr = new float[2];
        int i = 0;
        int i2 = 0;
        for (ld8 ld8Var : this.A) {
            int i3 = ld8Var.d;
            if (i3 == type || type != -1) {
                info[i2] = 0;
                info[i2 + 1] = i3;
                int i4 = ld8Var.a;
                info[i2 + 2] = i4;
                double d = i4 / 100.0f;
                this.k[0].getPos(d, this.s);
                this.g.d(d, this.r, this.s, fArr, 0);
                info[i2 + 3] = Float.floatToIntBits(fArr[0]);
                int i5 = i2 + 4;
                info[i5] = Float.floatToIntBits(fArr[1]);
                if (ld8Var instanceof qe8) {
                    qe8 qe8Var = (qe8) ld8Var;
                    info[i2 + 5] = qe8Var.O;
                    info[i2 + 6] = Float.floatToIntBits(qe8Var.K);
                    i5 = i2 + 7;
                    info[i5] = Float.floatToIntBits(qe8Var.L);
                }
                int i6 = i5 + 1;
                info[i2] = i6 - i2;
                i++;
                i2 = i6;
            }
        }
        return i;
    }

    public int getKeyFramePositions(int[] type, float[] pos) {
        int i = 0;
        int i2 = 0;
        for (ld8 ld8Var : this.A) {
            int i3 = ld8Var.a;
            type[i] = (ld8Var.d * 1000) + i3;
            double d = i3 / 100.0f;
            this.k[0].getPos(d, this.s);
            this.g.d(d, this.r, this.s, pos, i2);
            i2 += 2;
            i++;
        }
        return i;
    }

    public float getStartHeight() {
        return this.g.C;
    }

    public float getStartWidth() {
        return this.g.m;
    }

    public float getStartX() {
        return this.g.e;
    }

    public float getStartY() {
        return this.g.f;
    }

    public int getTransformPivotTarget() {
        return this.G;
    }

    public View getView() {
        return this.b;
    }

    public void h(boolean start) {
        if (!"button".equals(li3.getName(this.b)) || this.E == null) {
            return;
        }
        int i = 0;
        while (true) {
            ue8[] ue8VarArr = this.E;
            if (i >= ue8VarArr.length) {
                return;
            }
            ue8VarArr[i].conditionallyFire(start ? -100.0f : 100.0f, this.b);
            i++;
        }
    }

    public int i(String attributeType, float[] points, int pointCount) {
        tih tihVar = this.C.get(attributeType);
        if (tihVar == null) {
            return -1;
        }
        for (int i = 0; i < points.length; i++) {
            points[i] = tihVar.get(i / (points.length - 1));
        }
        return points.length;
    }

    public void j(float position, float locationX, float locationY, float[] mAnchorDpDt) {
        double[] dArr;
        float adjustedPosition = getAdjustedPosition(position, this.z);
        oa3[] oa3VarArr = this.k;
        int i = 0;
        if (oa3VarArr == null) {
            pja pjaVar = this.h;
            float f = pjaVar.e;
            pja pjaVar2 = this.g;
            float f2 = f - pjaVar2.e;
            float f3 = pjaVar.f - pjaVar2.f;
            float f4 = (pjaVar.m - pjaVar2.m) + f2;
            float f5 = (pjaVar.C - pjaVar2.C) + f3;
            mAnchorDpDt[0] = (f2 * (1.0f - locationX)) + (f4 * locationX);
            mAnchorDpDt[1] = (f3 * (1.0f - locationY)) + (f5 * locationY);
            return;
        }
        double d = adjustedPosition;
        oa3VarArr[0].getSlope(d, this.t);
        this.k[0].getPos(d, this.s);
        float f6 = this.z[0];
        while (true) {
            dArr = this.t;
            if (i >= dArr.length) {
                break;
            }
            dArr[i] = dArr[i] * ((double) f6);
            i++;
        }
        oa3 oa3Var = this.l;
        if (oa3Var == null) {
            this.g.p(locationX, locationY, mAnchorDpDt, this.r, dArr, this.s);
            return;
        }
        double[] dArr2 = this.s;
        if (dArr2.length > 0) {
            oa3Var.getPos(d, dArr2);
            this.l.getSlope(d, this.t);
            this.g.p(locationX, locationY, mAnchorDpDt, this.r, this.t, this.s);
        }
    }

    public pja k(int i) {
        return this.y.get(i);
    }

    public float l(int type, float x, float y) {
        pja pjaVar = this.h;
        float f = pjaVar.e;
        pja pjaVar2 = this.g;
        float f2 = pjaVar2.e;
        float f3 = f - f2;
        float f4 = pjaVar.f;
        float f5 = pjaVar2.f;
        float f6 = f4 - f5;
        float f7 = f2 + (pjaVar2.m / 2.0f);
        float f8 = f5 + (pjaVar2.C / 2.0f);
        float fHypot = (float) Math.hypot(f3, f6);
        if (fHypot < 1.0E-7d) {
            return Float.NaN;
        }
        float f9 = x - f7;
        float f10 = y - f8;
        if (((float) Math.hypot(f9, f10)) == 0.0f) {
            return 0.0f;
        }
        float f11 = (f9 * f3) + (f10 * f6);
        if (type == 0) {
            return f11 / fHypot;
        }
        if (type == 1) {
            return (float) Math.sqrt((fHypot * fHypot) - (f11 * f11));
        }
        if (type == 2) {
            return f9 / f3;
        }
        if (type == 3) {
            return f10 / f3;
        }
        if (type == 4) {
            return f9 / f6;
        }
        if (type != 5) {
            return 0.0f;
        }
        return f10 / f6;
    }

    public double[] m(double position) {
        this.k[0].getPos(position, this.s);
        oa3 oa3Var = this.l;
        if (oa3Var != null) {
            double[] dArr = this.s;
            if (dArr.length > 0) {
                oa3Var.getPos(position, dArr);
            }
        }
        return this.s;
    }

    public re8 n(int layoutWidth, int layoutHeight, float x, float y) {
        RectF rectF = new RectF();
        pja pjaVar = this.g;
        float f = pjaVar.e;
        rectF.left = f;
        float f2 = pjaVar.f;
        rectF.top = f2;
        rectF.right = f + pjaVar.m;
        rectF.bottom = f2 + pjaVar.C;
        RectF rectF2 = new RectF();
        pja pjaVar2 = this.h;
        float f3 = pjaVar2.e;
        rectF2.left = f3;
        float f4 = pjaVar2.f;
        rectF2.top = f4;
        rectF2.right = f3 + pjaVar2.m;
        rectF2.bottom = f4 + pjaVar2.C;
        for (ld8 ld8Var : this.A) {
            if (ld8Var instanceof re8) {
                re8 re8Var = (re8) ld8Var;
                if (re8Var.intersects(layoutWidth, layoutHeight, rectF, rectF2, x, y)) {
                    return re8Var;
                }
            }
        }
        return null;
    }

    public void o(float position, int width, int height, float locationX, float locationY, float[] mAnchorDpDt) {
        float adjustedPosition = getAdjustedPosition(position, this.z);
        HashMap<String, tih> map = this.C;
        tih tihVar = map == null ? null : map.get("translationX");
        HashMap<String, tih> map2 = this.C;
        tih tihVar2 = map2 == null ? null : map2.get("translationY");
        HashMap<String, tih> map3 = this.C;
        tih tihVar3 = map3 == null ? null : map3.get(ld8.i);
        HashMap<String, tih> map4 = this.C;
        tih tihVar4 = map4 == null ? null : map4.get("scaleX");
        HashMap<String, tih> map5 = this.C;
        tih tihVar5 = map5 == null ? null : map5.get("scaleY");
        HashMap<String, yhh> map6 = this.D;
        yhh yhhVar = map6 == null ? null : map6.get("translationX");
        HashMap<String, yhh> map7 = this.D;
        yhh yhhVar2 = map7 == null ? null : map7.get("translationY");
        HashMap<String, yhh> map8 = this.D;
        yhh yhhVar3 = map8 == null ? null : map8.get(ld8.i);
        HashMap<String, yhh> map9 = this.D;
        yhh yhhVar4 = map9 == null ? null : map9.get("scaleX");
        HashMap<String, yhh> map10 = this.D;
        yhh yhhVar5 = map10 != null ? map10.get("scaleY") : null;
        mch mchVar = new mch();
        mchVar.clear();
        mchVar.setRotationVelocity(tihVar3, adjustedPosition);
        mchVar.setTranslationVelocity(tihVar, tihVar2, adjustedPosition);
        mchVar.setScaleVelocity(tihVar4, tihVar5, adjustedPosition);
        mchVar.setRotationVelocity(yhhVar3, adjustedPosition);
        mchVar.setTranslationVelocity(yhhVar, yhhVar2, adjustedPosition);
        mchVar.setScaleVelocity(yhhVar4, yhhVar5, adjustedPosition);
        oa3 oa3Var = this.l;
        if (oa3Var != null) {
            double[] dArr = this.s;
            if (dArr.length > 0) {
                double d = adjustedPosition;
                oa3Var.getPos(d, dArr);
                this.l.getSlope(d, this.t);
                this.g.p(locationX, locationY, mAnchorDpDt, this.r, this.t, this.s);
            }
            mchVar.applyTransform(locationX, locationY, width, height, mAnchorDpDt);
            return;
        }
        int i = 0;
        if (this.k == null) {
            pja pjaVar = this.h;
            float f = pjaVar.e;
            pja pjaVar2 = this.g;
            float f2 = f - pjaVar2.e;
            yhh yhhVar6 = yhhVar5;
            float f3 = pjaVar.f - pjaVar2.f;
            yhh yhhVar7 = yhhVar4;
            float f4 = (pjaVar.m - pjaVar2.m) + f2;
            float f5 = (pjaVar.C - pjaVar2.C) + f3;
            mAnchorDpDt[0] = (f2 * (1.0f - locationX)) + (f4 * locationX);
            mAnchorDpDt[1] = (f3 * (1.0f - locationY)) + (f5 * locationY);
            mchVar.clear();
            mchVar.setRotationVelocity(tihVar3, adjustedPosition);
            mchVar.setTranslationVelocity(tihVar, tihVar2, adjustedPosition);
            mchVar.setScaleVelocity(tihVar4, tihVar5, adjustedPosition);
            mchVar.setRotationVelocity(yhhVar3, adjustedPosition);
            mchVar.setTranslationVelocity(yhhVar, yhhVar2, adjustedPosition);
            mchVar.setScaleVelocity(yhhVar7, yhhVar6, adjustedPosition);
            mchVar.applyTransform(locationX, locationY, width, height, mAnchorDpDt);
            return;
        }
        double adjustedPosition2 = getAdjustedPosition(adjustedPosition, this.z);
        this.k[0].getSlope(adjustedPosition2, this.t);
        this.k[0].getPos(adjustedPosition2, this.s);
        float f6 = this.z[0];
        while (true) {
            double[] dArr2 = this.t;
            if (i >= dArr2.length) {
                this.g.p(locationX, locationY, mAnchorDpDt, this.r, dArr2, this.s);
                mchVar.applyTransform(locationX, locationY, width, height, mAnchorDpDt);
                return;
            } else {
                dArr2[i] = dArr2[i] * ((double) f6);
                i++;
            }
        }
    }

    public boolean p(View child, float global_position, long time, od8 keyCache) {
        bjh.d dVar;
        boolean pathRotate;
        float adjustedPosition = getAdjustedPosition(global_position, null);
        int i = this.I;
        if (i != ld8.f) {
            float f = 1.0f / i;
            float fFloor = ((float) Math.floor(adjustedPosition / f)) * f;
            float f2 = (adjustedPosition % f) / f;
            if (!Float.isNaN(this.J)) {
                f2 = (f2 + this.J) % 1.0f;
            }
            Interpolator interpolator = this.K;
            adjustedPosition = ((interpolator != null ? interpolator.getInterpolation(f2) : ((double) f2) > 0.5d ? 1.0f : 0.0f) * f) + fFloor;
        }
        float f3 = adjustedPosition;
        HashMap<String, tih> map = this.C;
        if (map != null) {
            Iterator<tih> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().setProperty(child, f3);
            }
        }
        HashMap<String, bjh> map2 = this.B;
        if (map2 != null) {
            bjh.d dVar2 = null;
            boolean property = false;
            for (bjh bjhVar : map2.values()) {
                if (bjhVar instanceof bjh.d) {
                    dVar2 = (bjh.d) bjhVar;
                } else {
                    property |= bjhVar.setProperty(child, f3, time, keyCache);
                }
            }
            pathRotate = property;
            dVar = dVar2;
        } else {
            dVar = null;
            pathRotate = false;
        }
        oa3[] oa3VarArr = this.k;
        int i2 = 1;
        if (oa3VarArr != null) {
            double d = f3;
            oa3VarArr[0].getPos(d, this.s);
            this.k[0].getSlope(d, this.t);
            oa3 oa3Var = this.l;
            if (oa3Var != null) {
                double[] dArr = this.s;
                if (dArr.length > 0) {
                    oa3Var.getPos(d, dArr);
                    this.l.getSlope(d, this.t);
                }
            }
            if (!this.L) {
                this.g.q(f3, child, this.r, this.s, this.t, null, this.d);
                this.d = false;
            }
            if (this.G != ld8.f) {
                if (this.H == null) {
                    this.H = ((View) child.getParent()).findViewById(this.G);
                }
                View view = this.H;
                if (view != null) {
                    float top = (view.getTop() + this.H.getBottom()) / 2.0f;
                    float left = (this.H.getLeft() + this.H.getRight()) / 2.0f;
                    if (child.getRight() - child.getLeft() > 0 && child.getBottom() - child.getTop() > 0) {
                        float left2 = left - child.getLeft();
                        float top2 = top - child.getTop();
                        child.setPivotX(left2);
                        child.setPivotY(top2);
                    }
                }
            }
            HashMap<String, tih> map3 = this.C;
            if (map3 != null) {
                for (tih tihVar : map3.values()) {
                    if (tihVar instanceof tih.d) {
                        double[] dArr2 = this.t;
                        if (dArr2.length > 1) {
                            ((tih.d) tihVar).setPathRotate(child, f3, dArr2[0], dArr2[1]);
                        }
                    }
                }
            }
            if (dVar != null) {
                double[] dArr3 = this.t;
                pathRotate |= dVar.setPathRotate(child, keyCache, f3, time, dArr3[0], dArr3[1]);
            }
            int i3 = i2;
            while (true) {
                oa3[] oa3VarArr2 = this.k;
                if (i3 >= oa3VarArr2.length) {
                    break;
                }
                oa3VarArr2[i3].getPos(d, this.x);
                wc3.setInterpolatedValue(this.g.X.get(this.u[i3 - 1]), child, this.x);
                i3++;
            }
            wia wiaVar = this.i;
            if (wiaVar.b == 0) {
                if (f3 <= 0.0f) {
                    child.setVisibility(wiaVar.c);
                } else if (f3 >= 1.0f) {
                    child.setVisibility(this.j.c);
                } else if (this.j.c != wiaVar.c) {
                    child.setVisibility(0);
                }
            }
            if (this.E != null) {
                int i4 = 0;
                while (true) {
                    ue8[] ue8VarArr = this.E;
                    if (i4 >= ue8VarArr.length) {
                        break;
                    }
                    ue8VarArr[i4].conditionallyFire(f3, child);
                    i4++;
                }
            }
        } else {
            i2 = 1;
            pja pjaVar = this.g;
            float f4 = pjaVar.e;
            pja pjaVar2 = this.h;
            float f5 = f4 + ((pjaVar2.e - f4) * f3);
            float f6 = pjaVar.f;
            float f7 = f6 + ((pjaVar2.f - f6) * f3);
            float f8 = pjaVar.m;
            float f9 = pjaVar2.m;
            float f10 = pjaVar.C;
            float f11 = pjaVar2.C;
            float f12 = f5 + 0.5f;
            int i5 = (int) f12;
            float f13 = f7 + 0.5f;
            int i6 = (int) f13;
            int i7 = (int) (f12 + ((f9 - f8) * f3) + f8);
            int i8 = (int) (f13 + ((f11 - f10) * f3) + f10);
            int i9 = i7 - i5;
            int i10 = i8 - i6;
            if (f9 != f8 || f11 != f10 || this.d) {
                child.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
                this.d = false;
            }
            child.layout(i5, i6, i7, i8);
        }
        HashMap<String, yhh> map4 = this.D;
        if (map4 != null) {
            for (yhh yhhVar : map4.values()) {
                if (yhhVar instanceof yhh.d) {
                    double[] dArr4 = this.t;
                    ((yhh.d) yhhVar).setPathRotate(child, f3, dArr4[0], dArr4[i2]);
                } else {
                    yhhVar.setProperty(child, f3);
                }
            }
        }
        return pathRotate;
    }

    public String q() {
        return this.b.getContext().getResources().getResourceEntryName(this.b.getId());
    }

    public void r(View view, re8 key, float x, float y, String[] attribute, float[] value) {
        RectF rectF = new RectF();
        pja pjaVar = this.g;
        float f = pjaVar.e;
        rectF.left = f;
        float f2 = pjaVar.f;
        rectF.top = f2;
        rectF.right = f + pjaVar.m;
        rectF.bottom = f2 + pjaVar.C;
        RectF rectF2 = new RectF();
        pja pjaVar2 = this.h;
        float f3 = pjaVar2.e;
        rectF2.left = f3;
        float f4 = pjaVar2.f;
        rectF2.top = f4;
        rectF2.right = f3 + pjaVar2.m;
        rectF2.bottom = f4 + pjaVar2.C;
        key.positionAttributes(view, rectF, rectF2, x, y, attribute, value);
    }

    public void remeasure() {
        this.d = true;
    }

    public void s(Rect rect, Rect out, int rotation, int preHeight, int preWidth) {
        if (rotation == 1) {
            int i = rect.left + rect.right;
            out.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            out.top = preWidth - ((i + rect.height()) / 2);
            out.right = out.left + rect.width();
            out.bottom = out.top + rect.height();
            return;
        }
        if (rotation == 2) {
            int i2 = rect.left + rect.right;
            out.left = preHeight - (((rect.top + rect.bottom) + rect.width()) / 2);
            out.top = (i2 - rect.height()) / 2;
            out.right = out.left + rect.width();
            out.bottom = out.top + rect.height();
            return;
        }
        if (rotation == 3) {
            int i3 = rect.left + rect.right;
            out.left = ((rect.height() / 2) + rect.top) - (i3 / 2);
            out.top = preWidth - ((i3 + rect.height()) / 2);
            out.right = out.left + rect.width();
            out.bottom = out.top + rect.height();
            return;
        }
        if (rotation != 4) {
            return;
        }
        int i4 = rect.left + rect.right;
        out.left = preHeight - (((rect.bottom + rect.top) + rect.width()) / 2);
        out.top = (i4 - rect.height()) / 2;
        out.right = out.left + rect.width();
        out.bottom = out.top + rect.height();
    }

    public void setDrawPath(int debugMode) {
        this.g.b = debugMode;
    }

    public void setPathMotionArc(int arc) {
        this.F = arc;
    }

    public void setStartState(uih rect, View v, int rotation, int preWidth, int preHeight) {
        pja pjaVar = this.g;
        pjaVar.c = 0.0f;
        pjaVar.d = 0.0f;
        Rect rect2 = new Rect();
        if (rotation == 1) {
            int i = rect.b + rect.d;
            rect2.left = ((rect.c + rect.e) - rect.width()) / 2;
            rect2.top = preWidth - ((i + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
        } else if (rotation == 2) {
            int i2 = rect.b + rect.d;
            rect2.left = preHeight - (((rect.c + rect.e) + rect.width()) / 2);
            rect2.top = (i2 - rect.height()) / 2;
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
        }
        this.g.o(rect2.left, rect2.top, rect2.width(), rect2.height());
        this.i.setState(rect2, v, rotation, rect.a);
    }

    public void setTransformPivotTarget(int transformPivotTarget) {
        this.G = transformPivotTarget;
        this.H = null;
    }

    public void setView(View view) {
        this.b = view;
        this.c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            this.e = ((ConstraintLayout.b) layoutParams).getConstraintTag();
        }
    }

    public void setup(int parentWidth, int parentHeight, float transitionDuration, long currentTime) {
        ArrayList arrayList;
        String[] strArr;
        androidx.constraintlayout.widget.a aVar;
        bjh bjhVarMakeSpline;
        androidx.constraintlayout.widget.a aVar2;
        Integer num;
        tih tihVarMakeSpline;
        androidx.constraintlayout.widget.a aVar3;
        new HashSet();
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet2 = new HashSet<>();
        HashSet<String> hashSet3 = new HashSet<>();
        HashMap<String, Integer> map = new HashMap<>();
        int i = this.F;
        if (i != ld8.f) {
            this.g.L = i;
        }
        this.i.a(this.j, hashSet2);
        ArrayList<ld8> arrayList2 = this.A;
        if (arrayList2 != null) {
            arrayList = null;
            for (ld8 ld8Var : arrayList2) {
                if (ld8Var instanceof qe8) {
                    qe8 qe8Var = (qe8) ld8Var;
                    insertKey(new pja(parentWidth, parentHeight, qe8Var, this.g, this.h));
                    int i2 = qe8Var.D;
                    if (i2 != ld8.f) {
                        this.f = i2;
                    }
                } else if (ld8Var instanceof qd8) {
                    ld8Var.getAttributeNames(hashSet3);
                } else if (ld8Var instanceof se8) {
                    ld8Var.getAttributeNames(hashSet);
                } else if (ld8Var instanceof ue8) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((ue8) ld8Var);
                } else {
                    ld8Var.setInterpolation(map);
                    ld8Var.getAttributeNames(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.E = (ue8[]) arrayList.toArray(new ue8[0]);
        }
        char c = 1;
        if (!hashSet2.isEmpty()) {
            this.C = new HashMap<>();
            for (String str : hashSet2) {
                if (str.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str2 = str.split(",")[1];
                    for (ld8 ld8Var2 : this.A) {
                        HashMap<String, androidx.constraintlayout.widget.a> map2 = ld8Var2.e;
                        if (map2 != null && (aVar3 = map2.get(str2)) != null) {
                            sparseArray.append(ld8Var2.a, aVar3);
                        }
                    }
                    tihVarMakeSpline = tih.makeCustomSpline(str, (SparseArray<androidx.constraintlayout.widget.a>) sparseArray);
                } else {
                    tihVarMakeSpline = tih.makeSpline(str);
                }
                if (tihVarMakeSpline != null) {
                    tihVarMakeSpline.setType(str);
                    this.C.put(str, tihVarMakeSpline);
                }
            }
            ArrayList<ld8> arrayList3 = this.A;
            if (arrayList3 != null) {
                for (ld8 ld8Var3 : arrayList3) {
                    if (ld8Var3 instanceof nd8) {
                        ld8Var3.addValues(this.C);
                    }
                }
            }
            this.i.addValues(this.C, 0);
            this.j.addValues(this.C, 100);
            for (String str3 : this.C.keySet()) {
                int iIntValue = (!map.containsKey(str3) || (num = map.get(str3)) == null) ? 0 : num.intValue();
                tih tihVar = this.C.get(str3);
                if (tihVar != null) {
                    tihVar.setup(iIntValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.B == null) {
                this.B = new HashMap<>();
            }
            for (String str4 : hashSet) {
                if (!this.B.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str5 = str4.split(",")[1];
                        for (ld8 ld8Var4 : this.A) {
                            HashMap<String, androidx.constraintlayout.widget.a> map3 = ld8Var4.e;
                            if (map3 != null && (aVar2 = map3.get(str5)) != null) {
                                sparseArray2.append(ld8Var4.a, aVar2);
                            }
                        }
                        bjhVarMakeSpline = bjh.makeCustomSpline(str4, sparseArray2);
                    } else {
                        bjhVarMakeSpline = bjh.makeSpline(str4, currentTime);
                    }
                    if (bjhVarMakeSpline != null) {
                        bjhVarMakeSpline.setType(str4);
                        this.B.put(str4, bjhVarMakeSpline);
                    }
                }
            }
            ArrayList<ld8> arrayList4 = this.A;
            if (arrayList4 != null) {
                for (ld8 ld8Var5 : arrayList4) {
                    if (ld8Var5 instanceof se8) {
                        ((se8) ld8Var5).addTimeValues(this.B);
                    }
                }
            }
            for (String str6 : this.B.keySet()) {
                this.B.get(str6).setup(map.containsKey(str6) ? map.get(str6).intValue() : 0);
            }
        }
        int size = this.y.size();
        int i3 = size + 2;
        pja[] pjaVarArr = new pja[i3];
        pjaVarArr[0] = this.g;
        pjaVarArr[size + 1] = this.h;
        if (this.y.size() > 0 && this.f == -1) {
            this.f = 0;
        }
        Iterator<pja> it = this.y.iterator();
        int i4 = 1;
        while (it.hasNext()) {
            pjaVarArr[i4] = it.next();
            i4++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.h.X.keySet()) {
            if (this.g.X.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.u = strArr2;
        this.v = new int[strArr2.length];
        int i5 = 0;
        while (true) {
            strArr = this.u;
            if (i5 >= strArr.length) {
                break;
            }
            String str8 = strArr[i5];
            this.v[i5] = 0;
            for (int i6 = 0; i6 < i3; i6++) {
                if (pjaVarArr[i6].X.containsKey(str8) && (aVar = pjaVarArr[i6].X.get(str8)) != null) {
                    int[] iArr = this.v;
                    iArr[i5] = iArr[i5] + aVar.numberOfInterpolatedValues();
                    break;
                }
            }
            i5++;
        }
        boolean z = pjaVarArr[0].L != ld8.f;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i7 = 1; i7 < i3; i7++) {
            pjaVarArr[i7].a(pjaVarArr[i7 - 1], zArr, this.u, z);
        }
        int i8 = 0;
        for (int i9 = 1; i9 < length; i9++) {
            if (zArr[i9]) {
                i8++;
            }
        }
        this.r = new int[i8];
        int i10 = 2;
        int iMax = Math.max(2, i8);
        this.s = new double[iMax];
        this.t = new double[iMax];
        int i11 = 0;
        for (int i12 = 1; i12 < length; i12++) {
            if (zArr[i12]) {
                this.r[i11] = i12;
                i11++;
            }
        }
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i3, this.r.length);
        double[] dArr2 = new double[i3];
        for (int i13 = 0; i13 < i3; i13++) {
            pjaVarArr[i13].b(dArr[i13], this.r);
            dArr2[i13] = pjaVarArr[i13].c;
        }
        int i14 = 0;
        while (true) {
            int[] iArr2 = this.r;
            if (i14 >= iArr2.length) {
                break;
            }
            if (iArr2[i14] < pja.u1.length) {
                String str9 = pja.u1[this.r[i14]] + " [";
                for (int i15 = 0; i15 < i3; i15++) {
                    str9 = str9 + dArr[i15][i14];
                }
            }
            i14++;
        }
        this.k = new oa3[this.u.length + 1];
        int i16 = 0;
        while (true) {
            String[] strArr3 = this.u;
            if (i16 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i16];
            int i17 = 0;
            int i18 = 0;
            double[] dArr3 = null;
            double[][] dArr4 = null;
            while (i17 < i3) {
                if (pjaVarArr[i17].j(str10)) {
                    if (dArr4 == null) {
                        dArr3 = new double[i3];
                        int[] iArr3 = new int[i10];
                        iArr3[c] = pjaVarArr[i17].h(str10);
                        iArr3[0] = i3;
                        dArr4 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iArr3);
                    }
                    pja pjaVar = pjaVarArr[i17];
                    dArr3[i18] = pjaVar.c;
                    pjaVar.g(str10, dArr4[i18], 0);
                    i18++;
                }
                i17++;
                dArr = dArr;
                i10 = 2;
                c = 1;
            }
            i16++;
            this.k[i16] = oa3.get(this.f, Arrays.copyOf(dArr3, i18), (double[][]) Arrays.copyOf(dArr4, i18));
            dArr = dArr;
            i10 = 2;
            c = 1;
        }
        this.k[0] = oa3.get(this.f, dArr2, dArr);
        if (pjaVarArr[0].L != ld8.f) {
            int[] iArr4 = new int[i3];
            double[] dArr5 = new double[i3];
            double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i3, 2);
            for (int i19 = 0; i19 < i3; i19++) {
                pja pjaVar2 = pjaVarArr[i19];
                iArr4[i19] = pjaVar2.L;
                dArr5[i19] = pjaVar2.c;
                double[] dArr7 = dArr6[i19];
                dArr7[0] = pjaVar2.e;
                dArr7[1] = pjaVar2.f;
            }
            this.l = oa3.getArc(iArr4, dArr5, dArr6);
        }
        this.D = new HashMap<>();
        if (this.A != null) {
            float preCycleDistance = Float.NaN;
            for (String str11 : hashSet3) {
                yhh yhhVarMakeSpline = yhh.makeSpline(str11);
                if (yhhVarMakeSpline != null) {
                    if (yhhVarMakeSpline.variesByPath() && Float.isNaN(preCycleDistance)) {
                        preCycleDistance = getPreCycleDistance();
                    }
                    yhhVarMakeSpline.setType(str11);
                    this.D.put(str11, yhhVarMakeSpline);
                }
            }
            for (ld8 ld8Var6 : this.A) {
                if (ld8Var6 instanceof qd8) {
                    ((qd8) ld8Var6).addCycleValues(this.D);
                }
            }
            Iterator<yhh> it2 = this.D.values().iterator();
            while (it2.hasNext()) {
                it2.next().setup(preCycleDistance);
            }
        }
    }

    public void setupRelative(zia motionController) {
        this.g.setupRelative(motionController, motionController.g);
        this.h.setupRelative(motionController, motionController.h);
    }

    public void t(View v) {
        pja pjaVar = this.g;
        pjaVar.c = 0.0f;
        pjaVar.d = 0.0f;
        this.L = true;
        pjaVar.o(v.getX(), v.getY(), v.getWidth(), v.getHeight());
        this.h.o(v.getX(), v.getY(), v.getWidth(), v.getHeight());
        this.i.setState(v);
        this.j.setState(v);
    }

    public String toString() {
        return " start: x: " + this.g.e + " y: " + this.g.f + " end: x: " + this.h.e + " y: " + this.h.f;
    }

    public void u(Rect cw, d constraintSet, int parentWidth, int parentHeight) {
        int i = constraintSet.d;
        if (i != 0) {
            s(cw, this.a, i, parentWidth, parentHeight);
            cw = this.a;
        }
        pja pjaVar = this.h;
        pjaVar.c = 1.0f;
        pjaVar.d = 1.0f;
        readView(pjaVar);
        this.h.o(cw.left, cw.top, cw.width(), cw.height());
        this.h.applyParameters(constraintSet.getParameters(this.c));
        this.j.setState(cw, constraintSet, i, this.c);
    }

    public void v(View v) {
        pja pjaVar = this.g;
        pjaVar.c = 0.0f;
        pjaVar.d = 0.0f;
        pjaVar.o(v.getX(), v.getY(), v.getWidth(), v.getHeight());
        this.i.setState(v);
    }

    public void w(Rect cw, d constraintSet, int parentWidth, int parentHeight) {
        int i = constraintSet.d;
        if (i != 0) {
            s(cw, this.a, i, parentWidth, parentHeight);
        }
        pja pjaVar = this.g;
        pjaVar.c = 0.0f;
        pjaVar.d = 0.0f;
        readView(pjaVar);
        this.g.o(cw.left, cw.top, cw.width(), cw.height());
        d.a parameters = constraintSet.getParameters(this.c);
        this.g.applyParameters(parameters);
        this.m = parameters.d.g;
        this.i.setState(cw, constraintSet, i, this.c);
        this.G = parameters.f.i;
        d.c cVar = parameters.d;
        this.I = cVar.k;
        this.J = cVar.j;
        Context context = this.b.getContext();
        d.c cVar2 = parameters.d;
        this.K = getInterpolator(context, cVar2.m, cVar2.l, cVar2.n);
    }
}
