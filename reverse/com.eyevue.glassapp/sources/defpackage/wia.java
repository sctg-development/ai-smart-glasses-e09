package defpackage;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.d;
import com.arthenica.ffmpegkit.StreamInformation;
import com.eyevue.glassapp.view.photo.a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public class wia implements Comparable<wia> {
    public static final String s1 = "MotionPaths";
    public static final boolean t1 = false;
    public static final int u1 = 1;
    public static final int v1 = 2;
    public static String[] w1 = {a.r, "x", "y", StreamInformation.KEY_WIDTH, StreamInformation.KEY_HEIGHT, "pathRotate"};
    public dn4 Y;
    public int c;
    public float g1;
    public float h1;
    public float i1;
    public float j1;
    public float k1;
    public float a = 1.0f;
    public int b = 0;
    public boolean d = false;
    public float e = 0.0f;
    public float f = 0.0f;
    public float m = 0.0f;
    public float C = 0.0f;
    public float F = 1.0f;
    public float H = 1.0f;
    public float L = Float.NaN;
    public float M = Float.NaN;
    public float N = 0.0f;
    public float Q = 0.0f;
    public float X = 0.0f;
    public int Z = 0;
    public float l1 = Float.NaN;
    public float m1 = Float.NaN;
    public int n1 = -1;
    public LinkedHashMap<String, androidx.constraintlayout.widget.a> o1 = new LinkedHashMap<>();
    public int p1 = 0;
    public double[] q1 = new double[18];
    public double[] r1 = new double[18];

    private boolean diff(float a, float b) {
        if (Float.isNaN(a) || Float.isNaN(b)) {
            return Float.isNaN(a) != Float.isNaN(b);
        }
        return Math.abs(a - b) > 1.0E-6f;
    }

    public void a(wia points, HashSet<String> keySet) {
        if (diff(this.a, points.a)) {
            keySet.add("alpha");
        }
        if (diff(this.e, points.e)) {
            keySet.add("elevation");
        }
        int i = this.c;
        int i2 = points.c;
        if (i != i2 && this.b == 0 && (i == 0 || i2 == 0)) {
            keySet.add("alpha");
        }
        if (diff(this.f, points.f)) {
            keySet.add(ld8.i);
        }
        if (!Float.isNaN(this.l1) || !Float.isNaN(points.l1)) {
            keySet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.m1) || !Float.isNaN(points.m1)) {
            keySet.add("progress");
        }
        if (diff(this.m, points.m)) {
            keySet.add("rotationX");
        }
        if (diff(this.C, points.C)) {
            keySet.add("rotationY");
        }
        if (diff(this.L, points.L)) {
            keySet.add(ld8.l);
        }
        if (diff(this.M, points.M)) {
            keySet.add(ld8.m);
        }
        if (diff(this.F, points.F)) {
            keySet.add("scaleX");
        }
        if (diff(this.H, points.H)) {
            keySet.add("scaleY");
        }
        if (diff(this.N, points.N)) {
            keySet.add("translationX");
        }
        if (diff(this.Q, points.Q)) {
            keySet.add("translationY");
        }
        if (diff(this.X, points.X)) {
            keySet.add("translationZ");
        }
    }

    public void addValues(HashMap<String, tih> splines, int mFramePosition) {
        for (String str : splines.keySet()) {
            tih tihVar = splines.get(str);
            str.hashCode();
            switch (str) {
                case "rotationX":
                    tihVar.setPoint(mFramePosition, Float.isNaN(this.m) ? 0.0f : this.m);
                    break;
                case "rotationY":
                    tihVar.setPoint(mFramePosition, Float.isNaN(this.C) ? 0.0f : this.C);
                    break;
                case "translationX":
                    tihVar.setPoint(mFramePosition, Float.isNaN(this.N) ? 0.0f : this.N);
                    break;
                case "translationY":
                    tihVar.setPoint(mFramePosition, Float.isNaN(this.Q) ? 0.0f : this.Q);
                    break;
                case "translationZ":
                    tihVar.setPoint(mFramePosition, Float.isNaN(this.X) ? 0.0f : this.X);
                    break;
                case "progress":
                    tihVar.setPoint(mFramePosition, Float.isNaN(this.m1) ? 0.0f : this.m1);
                    break;
                case "scaleX":
                    tihVar.setPoint(mFramePosition, Float.isNaN(this.F) ? 1.0f : this.F);
                    break;
                case "scaleY":
                    tihVar.setPoint(mFramePosition, Float.isNaN(this.H) ? 1.0f : this.H);
                    break;
                case "transformPivotX":
                    tihVar.setPoint(mFramePosition, Float.isNaN(this.L) ? 0.0f : this.L);
                    break;
                case "transformPivotY":
                    tihVar.setPoint(mFramePosition, Float.isNaN(this.M) ? 0.0f : this.M);
                    break;
                case "rotation":
                    tihVar.setPoint(mFramePosition, Float.isNaN(this.f) ? 0.0f : this.f);
                    break;
                case "elevation":
                    tihVar.setPoint(mFramePosition, Float.isNaN(this.e) ? 0.0f : this.e);
                    break;
                case "transitionPathRotate":
                    tihVar.setPoint(mFramePosition, Float.isNaN(this.l1) ? 0.0f : this.l1);
                    break;
                case "alpha":
                    tihVar.setPoint(mFramePosition, Float.isNaN(this.a) ? 1.0f : this.a);
                    break;
                default:
                    if (!str.startsWith("CUSTOM")) {
                        Log.e("MotionPaths", "UNKNOWN spline " + str);
                        break;
                    } else {
                        String str2 = str.split(",")[1];
                        if (this.o1.containsKey(str2)) {
                            androidx.constraintlayout.widget.a aVar = this.o1.get(str2);
                            if (tihVar instanceof tih.b) {
                                ((tih.b) tihVar).setPoint(mFramePosition, aVar);
                            } else {
                                Log.e("MotionPaths", str + " ViewSpline not a CustomSet frame = " + mFramePosition + ", value" + aVar.getValueToInterpolate() + tihVar);
                            }
                        }
                        break;
                    }
                    break;
            }
        }
    }

    public void applyParameters(View view) {
        this.c = view.getVisibility();
        this.a = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.d = false;
        this.e = view.getElevation();
        this.f = view.getRotation();
        this.m = view.getRotationX();
        this.C = view.getRotationY();
        this.F = view.getScaleX();
        this.H = view.getScaleY();
        this.L = view.getPivotX();
        this.M = view.getPivotY();
        this.N = view.getTranslationX();
        this.Q = view.getTranslationY();
        this.X = view.getTranslationZ();
    }

    public void b(wia points, boolean[] mask, String[] custom) {
        mask[0] = mask[0] | diff(this.g1, points.g1);
        mask[1] = mask[1] | diff(this.h1, points.h1);
        mask[2] = mask[2] | diff(this.i1, points.i1);
        mask[3] = mask[3] | diff(this.j1, points.j1);
        mask[4] = diff(this.k1, points.k1) | mask[4];
    }

    public void c(double[] data, int[] toUse) {
        int i = 0;
        float[] fArr = {this.g1, this.h1, this.i1, this.j1, this.k1, this.a, this.e, this.f, this.m, this.C, this.F, this.H, this.L, this.M, this.N, this.Q, this.X, this.l1};
        for (int i2 : toUse) {
            if (i2 < 18) {
                data[i] = fArr[i2];
                i++;
            }
        }
    }

    public int d(String name, double[] value, int offset) {
        androidx.constraintlayout.widget.a aVar = this.o1.get(name);
        if (aVar.numberOfInterpolatedValues() == 1) {
            value[offset] = aVar.getValueToInterpolate();
            return 1;
        }
        int iNumberOfInterpolatedValues = aVar.numberOfInterpolatedValues();
        float[] fArr = new float[iNumberOfInterpolatedValues];
        aVar.getValuesToInterpolate(fArr);
        int i = 0;
        while (i < iNumberOfInterpolatedValues) {
            value[offset] = fArr[i];
            i++;
            offset++;
        }
        return iNumberOfInterpolatedValues;
    }

    public int e(String name) {
        return this.o1.get(name).numberOfInterpolatedValues();
    }

    public boolean f(String name) {
        return this.o1.containsKey(name);
    }

    public void g(float x, float y, float w, float h) {
        this.h1 = x;
        this.i1 = y;
        this.j1 = w;
        this.k1 = h;
    }

    public void setState(View view) {
        g(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        applyParameters(view);
    }

    @Override // java.lang.Comparable
    public int compareTo(wia o) {
        return Float.compare(this.g1, o.g1);
    }

    public void setState(Rect rect, View view, int rotation, float prevous) {
        g(rect.left, rect.top, rect.width(), rect.height());
        applyParameters(view);
        this.L = Float.NaN;
        this.M = Float.NaN;
        if (rotation == 1) {
            this.f = prevous - 90.0f;
        } else {
            if (rotation != 2) {
                return;
            }
            this.f = prevous + 90.0f;
        }
    }

    public void setState(Rect cw, d constraintSet, int rotation, int viewId) {
        g(cw.left, cw.top, cw.width(), cw.height());
        applyParameters(constraintSet.getParameters(viewId));
        if (rotation != 1) {
            if (rotation != 2) {
                if (rotation != 3) {
                    if (rotation != 4) {
                        return;
                    }
                }
            }
            float f = this.f + 90.0f;
            this.f = f;
            if (f > 180.0f) {
                this.f = f - 360.0f;
                return;
            }
            return;
        }
        this.f -= 90.0f;
    }

    public void applyParameters(d.a c) {
        d.C0123d c0123d = c.c;
        int i = c0123d.c;
        this.b = i;
        int i2 = c0123d.b;
        this.c = i2;
        this.a = (i2 == 0 || i != 0) ? c0123d.d : 0.0f;
        d.e eVar = c.f;
        this.d = eVar.m;
        this.e = eVar.n;
        this.f = eVar.b;
        this.m = eVar.c;
        this.C = eVar.d;
        this.F = eVar.e;
        this.H = eVar.f;
        this.L = eVar.g;
        this.M = eVar.h;
        this.N = eVar.j;
        this.Q = eVar.k;
        this.X = eVar.l;
        this.Y = dn4.getInterpolator(c.d.d);
        d.c cVar = c.d;
        this.l1 = cVar.i;
        this.Z = cVar.f;
        this.n1 = cVar.b;
        this.m1 = c.c.e;
        for (String str : c.g.keySet()) {
            androidx.constraintlayout.widget.a aVar = c.g.get(str);
            if (aVar.isContinuous()) {
                this.o1.put(str, aVar);
            }
        }
    }
}
