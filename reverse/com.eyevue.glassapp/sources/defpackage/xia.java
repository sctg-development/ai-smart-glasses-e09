package defpackage;

import com.arthenica.ffmpegkit.StreamInformation;
import com.eyevue.glassapp.view.photo.a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public class xia implements Comparable<xia> {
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
    public LinkedHashMap<String, qd3> o1 = new LinkedHashMap<>();
    public int p1 = 0;
    public double[] q1 = new double[18];
    public double[] r1 = new double[18];

    private boolean diff(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return Float.isNaN(f) != Float.isNaN(f2);
        }
        return Math.abs(f - f2) > 1.0E-6f;
    }

    public void a(xia xiaVar, HashSet<String> hashSet) {
        if (diff(this.a, xiaVar.a)) {
            hashSet.add("alpha");
        }
        if (diff(this.e, xiaVar.e)) {
            hashSet.add("translationZ");
        }
        int i = this.c;
        int i2 = xiaVar.c;
        if (i != i2 && this.b == 0 && (i == 4 || i2 == 4)) {
            hashSet.add("alpha");
        }
        if (diff(this.f, xiaVar.f)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.l1) || !Float.isNaN(xiaVar.l1)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.m1) || !Float.isNaN(xiaVar.m1)) {
            hashSet.add("progress");
        }
        if (diff(this.m, xiaVar.m)) {
            hashSet.add("rotationX");
        }
        if (diff(this.C, xiaVar.C)) {
            hashSet.add("rotationY");
        }
        if (diff(this.L, xiaVar.L)) {
            hashSet.add("pivotX");
        }
        if (diff(this.M, xiaVar.M)) {
            hashSet.add("pivotY");
        }
        if (diff(this.F, xiaVar.F)) {
            hashSet.add("scaleX");
        }
        if (diff(this.H, xiaVar.H)) {
            hashSet.add("scaleY");
        }
        if (diff(this.N, xiaVar.N)) {
            hashSet.add("translationX");
        }
        if (diff(this.Q, xiaVar.Q)) {
            hashSet.add("translationY");
        }
        if (diff(this.X, xiaVar.X)) {
            hashSet.add("translationZ");
        }
        if (diff(this.e, xiaVar.e)) {
            hashSet.add("elevation");
        }
    }

    public void addValues(HashMap<String, acf> map, int i) {
        for (String str : map.keySet()) {
            acf acfVar = map.get(str);
            str.hashCode();
            switch (str) {
                case "rotationX":
                    acfVar.setPoint(i, Float.isNaN(this.m) ? 0.0f : this.m);
                    break;
                case "rotationY":
                    acfVar.setPoint(i, Float.isNaN(this.C) ? 0.0f : this.C);
                    break;
                case "rotationZ":
                    acfVar.setPoint(i, Float.isNaN(this.f) ? 0.0f : this.f);
                    break;
                case "translationX":
                    acfVar.setPoint(i, Float.isNaN(this.N) ? 0.0f : this.N);
                    break;
                case "translationY":
                    acfVar.setPoint(i, Float.isNaN(this.Q) ? 0.0f : this.Q);
                    break;
                case "translationZ":
                    acfVar.setPoint(i, Float.isNaN(this.X) ? 0.0f : this.X);
                    break;
                case "progress":
                    acfVar.setPoint(i, Float.isNaN(this.m1) ? 0.0f : this.m1);
                    break;
                case "pivotX":
                    acfVar.setPoint(i, Float.isNaN(this.L) ? 0.0f : this.L);
                    break;
                case "pivotY":
                    acfVar.setPoint(i, Float.isNaN(this.M) ? 0.0f : this.M);
                    break;
                case "scaleX":
                    acfVar.setPoint(i, Float.isNaN(this.F) ? 1.0f : this.F);
                    break;
                case "scaleY":
                    acfVar.setPoint(i, Float.isNaN(this.H) ? 1.0f : this.H);
                    break;
                case "alpha":
                    acfVar.setPoint(i, Float.isNaN(this.a) ? 1.0f : this.a);
                    break;
                case "pathRotate":
                    acfVar.setPoint(i, Float.isNaN(this.l1) ? 0.0f : this.l1);
                    break;
                default:
                    if (!str.startsWith("CUSTOM")) {
                        g9h.loge("MotionPaths", "UNKNOWN spline " + str);
                        break;
                    } else {
                        String str2 = str.split(",")[1];
                        if (this.o1.containsKey(str2)) {
                            qd3 qd3Var = this.o1.get(str2);
                            if (acfVar instanceof acf.c) {
                                ((acf.c) acfVar).setPoint(i, qd3Var);
                            } else {
                                g9h.loge("MotionPaths", str + " ViewSpline not a CustomSet frame = " + i + ", value" + qd3Var.getValueToInterpolate() + acfVar);
                            }
                        }
                        break;
                    }
                    break;
            }
        }
    }

    public void applyParameters(xja xjaVar) {
        this.c = xjaVar.getVisibility();
        this.a = xjaVar.getVisibility() != 4 ? 0.0f : xjaVar.getAlpha();
        this.d = false;
        this.f = xjaVar.getRotationZ();
        this.m = xjaVar.getRotationX();
        this.C = xjaVar.getRotationY();
        this.F = xjaVar.getScaleX();
        this.H = xjaVar.getScaleY();
        this.L = xjaVar.getPivotX();
        this.M = xjaVar.getPivotY();
        this.N = xjaVar.getTranslationX();
        this.Q = xjaVar.getTranslationY();
        this.X = xjaVar.getTranslationZ();
        for (String str : xjaVar.getCustomAttributeNames()) {
            qd3 customAttribute = xjaVar.getCustomAttribute(str);
            if (customAttribute != null && customAttribute.isContinuous()) {
                this.o1.put(str, customAttribute);
            }
        }
    }

    public void b(xia xiaVar, boolean[] zArr, String[] strArr) {
        zArr[0] = zArr[0] | diff(this.g1, xiaVar.g1);
        zArr[1] = zArr[1] | diff(this.h1, xiaVar.h1);
        zArr[2] = zArr[2] | diff(this.i1, xiaVar.i1);
        zArr[3] = zArr[3] | diff(this.j1, xiaVar.j1);
        zArr[4] = diff(this.k1, xiaVar.k1) | zArr[4];
    }

    public void c(double[] dArr, int[] iArr) {
        int i = 0;
        float[] fArr = {this.g1, this.h1, this.i1, this.j1, this.k1, this.a, this.e, this.f, this.m, this.C, this.F, this.H, this.L, this.M, this.N, this.Q, this.X, this.l1};
        for (int i2 : iArr) {
            if (i2 < 18) {
                dArr[i] = fArr[i2];
                i++;
            }
        }
    }

    public int d(String str, double[] dArr, int i) {
        qd3 qd3Var = this.o1.get(str);
        if (qd3Var.numberOfInterpolatedValues() == 1) {
            dArr[i] = qd3Var.getValueToInterpolate();
            return 1;
        }
        int iNumberOfInterpolatedValues = qd3Var.numberOfInterpolatedValues();
        float[] fArr = new float[iNumberOfInterpolatedValues];
        qd3Var.getValuesToInterpolate(fArr);
        int i2 = 0;
        while (i2 < iNumberOfInterpolatedValues) {
            dArr[i] = fArr[i2];
            i2++;
            i++;
        }
        return iNumberOfInterpolatedValues;
    }

    public int e(String str) {
        return this.o1.get(str).numberOfInterpolatedValues();
    }

    public boolean f(String str) {
        return this.o1.containsKey(str);
    }

    public void g(float f, float f2, float f3, float f4) {
        this.h1 = f;
        this.i1 = f2;
        this.j1 = f3;
        this.k1 = f4;
    }

    public void setState(xja xjaVar) {
        g(xjaVar.getX(), xjaVar.getY(), xjaVar.getWidth(), xjaVar.getHeight());
        applyParameters(xjaVar);
    }

    @Override // java.lang.Comparable
    public int compareTo(xia xiaVar) {
        return Float.compare(this.g1, xiaVar.g1);
    }

    public void setState(pcd pcdVar, xja xjaVar, int i, float f) {
        g(pcdVar.b, pcdVar.d, pcdVar.width(), pcdVar.height());
        applyParameters(xjaVar);
        this.L = Float.NaN;
        this.M = Float.NaN;
        if (i == 1) {
            this.f = f - 90.0f;
        } else {
            if (i != 2) {
                return;
            }
            this.f = f + 90.0f;
        }
    }
}
