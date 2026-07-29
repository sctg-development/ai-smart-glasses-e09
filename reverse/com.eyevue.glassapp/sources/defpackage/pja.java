package defpackage;

import android.view.View;
import androidx.constraintlayout.widget.d;
import com.arthenica.ffmpegkit.StreamInformation;
import com.eyevue.glassapp.view.photo.a;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public class pja implements Comparable<pja> {
    public static final String i1 = "MotionPaths";
    public static final boolean j1 = false;
    public static final boolean k1 = false;
    public static final int l1 = 0;
    public static final int m1 = 1;
    public static final int n1 = 2;
    public static final int o1 = 3;
    public static final int p1 = 4;
    public static final int q1 = 5;
    public static final int r1 = 1;
    public static final int s1 = 0;
    public static final int t1 = 2;
    public static String[] u1 = {a.r, "x", "y", StreamInformation.KEY_WIDTH, StreamInformation.KEY_HEIGHT, "pathRotate"};
    public float C;
    public int L;
    public int M;
    public float N;
    public zia Q;
    public LinkedHashMap<String, androidx.constraintlayout.widget.a> X;
    public int Y;
    public int Z;
    public dn4 a;
    public float c;
    public float d;
    public float e;
    public float f;
    public double[] g1;
    public double[] h1;
    public float m;
    public int b = 0;
    public float F = Float.NaN;
    public float H = Float.NaN;

    public pja() {
        int i = ld8.f;
        this.L = i;
        this.M = i;
        this.N = Float.NaN;
        this.Q = null;
        this.X = new LinkedHashMap<>();
        this.Y = 0;
        this.g1 = new double[18];
        this.h1 = new double[18];
    }

    private boolean diff(float a, float b) {
        if (Float.isNaN(a) || Float.isNaN(b)) {
            return Float.isNaN(a) != Float.isNaN(b);
        }
        return Math.abs(a - b) > 1.0E-6f;
    }

    private static final float xRotate(float sin, float cos, float cx, float cy, float x, float y) {
        return (((x - cx) * cos) - ((y - cy) * sin)) + cx;
    }

    private static final float yRotate(float sin, float cos, float cx, float cy, float x, float y) {
        return ((x - cx) * sin) + ((y - cy) * cos) + cy;
    }

    public void a(pja points, boolean[] mask, String[] custom, boolean arcMode) {
        boolean zDiff = diff(this.e, points.e);
        boolean zDiff2 = diff(this.f, points.f);
        mask[0] = mask[0] | diff(this.d, points.d);
        boolean z = zDiff | zDiff2 | arcMode;
        mask[1] = mask[1] | z;
        mask[2] = z | mask[2];
        mask[3] = mask[3] | diff(this.m, points.m);
        mask[4] = diff(this.C, points.C) | mask[4];
    }

    public void applyParameters(d.a c) {
        this.a = dn4.getInterpolator(c.d.d);
        d.c cVar = c.d;
        this.L = cVar.e;
        this.M = cVar.b;
        this.F = cVar.i;
        this.b = cVar.f;
        this.Z = cVar.c;
        this.H = c.c.e;
        this.N = c.e.D;
        for (String str : c.g.keySet()) {
            androidx.constraintlayout.widget.a aVar = c.g.get(str);
            if (aVar != null && aVar.isContinuous()) {
                this.X.put(str, aVar);
            }
        }
    }

    public void b(double[] data, int[] toUse) {
        float[] fArr = {this.d, this.e, this.f, this.m, this.C, this.F};
        int i = 0;
        for (int i2 : toUse) {
            if (i2 < 6) {
                data[i] = fArr[i2];
                i++;
            }
        }
    }

    public void c(int[] toUse, double[] data, float[] point, int offset) {
        float f = this.m;
        float f2 = this.C;
        for (int i = 0; i < toUse.length; i++) {
            float f3 = (float) data[i];
            int i2 = toUse[i];
            if (i2 == 3) {
                f = f3;
            } else if (i2 == 4) {
                f2 = f3;
            }
        }
        point[offset] = f;
        point[offset + 1] = f2;
    }

    public void configureRelativeTo(zia toOrbit) {
        toOrbit.m(this.H);
    }

    public void d(double p, int[] toUse, double[] data, float[] point, int offset) {
        float fSin = this.e;
        float fCos = this.f;
        float f = this.m;
        float f2 = this.C;
        for (int i = 0; i < toUse.length; i++) {
            float f3 = (float) data[i];
            int i2 = toUse[i];
            if (i2 == 1) {
                fSin = f3;
            } else if (i2 == 2) {
                fCos = f3;
            } else if (i2 == 3) {
                f = f3;
            } else if (i2 == 4) {
                f2 = f3;
            }
        }
        zia ziaVar = this.Q;
        if (ziaVar != null) {
            float[] fArr = new float[2];
            ziaVar.getCenter(p, fArr, new float[2]);
            float f4 = fArr[0];
            float f5 = fArr[1];
            double d = f4;
            double d2 = fSin;
            double d3 = fCos;
            fSin = (float) ((d + (Math.sin(d3) * d2)) - ((double) (f / 2.0f)));
            fCos = (float) ((((double) f5) - (d2 * Math.cos(d3))) - ((double) (f2 / 2.0f)));
        }
        point[offset] = fSin + (f / 2.0f) + 0.0f;
        point[offset + 1] = fCos + (f2 / 2.0f) + 0.0f;
    }

    public void e(double p, int[] toUse, double[] data, float[] point, double[] vdata, float[] velocity) {
        float f = this.e;
        float f2 = this.f;
        float f3 = this.m;
        float f4 = this.C;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        for (int i = 0; i < toUse.length; i++) {
            float f9 = (float) data[i];
            float f10 = (float) vdata[i];
            int i2 = toUse[i];
            if (i2 == 1) {
                f = f9;
                f5 = f10;
            } else if (i2 == 2) {
                f2 = f9;
                f7 = f10;
            } else if (i2 == 3) {
                f3 = f9;
                f6 = f10;
            } else if (i2 == 4) {
                f4 = f9;
                f8 = f10;
            }
        }
        float f11 = 2.0f;
        float f12 = (f6 / 2.0f) + f5;
        float fCos = (f8 / 2.0f) + f7;
        zia ziaVar = this.Q;
        if (ziaVar != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            ziaVar.getCenter(p, fArr, fArr2);
            float f13 = fArr[0];
            float f14 = fArr[1];
            float f15 = fArr2[0];
            float f16 = fArr2[1];
            double d = f;
            double d2 = f2;
            float fSin = (float) ((((double) f13) + (Math.sin(d2) * d)) - ((double) (f3 / 2.0f)));
            float fCos2 = (float) ((((double) f14) - (d * Math.cos(d2))) - ((double) (f4 / 2.0f)));
            double d3 = f5;
            double d4 = f7;
            float fSin2 = (float) (((double) f15) + (Math.sin(d2) * d3) + (Math.cos(d2) * d4));
            fCos = (float) ((((double) f16) - (d3 * Math.cos(d2))) + (Math.sin(d2) * d4));
            f12 = fSin2;
            f = fSin;
            f2 = fCos2;
            f11 = 2.0f;
        }
        point[0] = f + (f3 / f11) + 0.0f;
        point[1] = f2 + (f4 / f11) + 0.0f;
        velocity[0] = f12;
        velocity[1] = fCos;
    }

    public void f(double p, int[] toUse, double[] data, float[] point, int offset) {
        float fSin = this.e;
        float fCos = this.f;
        float f = this.m;
        float f2 = this.C;
        for (int i = 0; i < toUse.length; i++) {
            float f3 = (float) data[i];
            int i2 = toUse[i];
            if (i2 == 1) {
                fSin = f3;
            } else if (i2 == 2) {
                fCos = f3;
            } else if (i2 == 3) {
                f = f3;
            } else if (i2 == 4) {
                f2 = f3;
            }
        }
        zia ziaVar = this.Q;
        if (ziaVar != null) {
            float[] fArr = new float[2];
            ziaVar.getCenter(p, fArr, new float[2]);
            float f4 = fArr[0];
            float f5 = fArr[1];
            double d = f4;
            double d2 = fSin;
            double d3 = fCos;
            fSin = (float) ((d + (Math.sin(d3) * d2)) - ((double) (f / 2.0f)));
            fCos = (float) ((((double) f5) - (d2 * Math.cos(d3))) - ((double) (f2 / 2.0f)));
        }
        point[offset] = fSin + (f / 2.0f) + 0.0f;
        point[offset + 1] = fCos + (f2 / 2.0f) + 0.0f;
    }

    public int g(String name, double[] value, int offset) {
        androidx.constraintlayout.widget.a aVar = this.X.get(name);
        int i = 0;
        if (aVar == null) {
            return 0;
        }
        if (aVar.numberOfInterpolatedValues() == 1) {
            value[offset] = aVar.getValueToInterpolate();
            return 1;
        }
        int iNumberOfInterpolatedValues = aVar.numberOfInterpolatedValues();
        float[] fArr = new float[iNumberOfInterpolatedValues];
        aVar.getValuesToInterpolate(fArr);
        while (i < iNumberOfInterpolatedValues) {
            value[offset] = fArr[i];
            i++;
            offset++;
        }
        return iNumberOfInterpolatedValues;
    }

    public int h(String name) {
        androidx.constraintlayout.widget.a aVar = this.X.get(name);
        if (aVar == null) {
            return 0;
        }
        return aVar.numberOfInterpolatedValues();
    }

    public void i(int[] toUse, double[] data, float[] path, int offset) {
        float f = this.e;
        float fCos = this.f;
        float f2 = this.m;
        float f3 = this.C;
        for (int i = 0; i < toUse.length; i++) {
            float f4 = (float) data[i];
            int i2 = toUse[i];
            if (i2 == 1) {
                f = f4;
            } else if (i2 == 2) {
                fCos = f4;
            } else if (i2 == 3) {
                f2 = f4;
            } else if (i2 == 4) {
                f3 = f4;
            }
        }
        zia ziaVar = this.Q;
        if (ziaVar != null) {
            float centerX = ziaVar.getCenterX();
            float centerY = this.Q.getCenterY();
            double d = f;
            double d2 = fCos;
            float fSin = (float) ((((double) centerX) + (Math.sin(d2) * d)) - ((double) (f2 / 2.0f)));
            fCos = (float) ((((double) centerY) - (d * Math.cos(d2))) - ((double) (f3 / 2.0f)));
            f = fSin;
        }
        float f5 = f2 + f;
        float f6 = f3 + fCos;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        path[offset] = f + 0.0f;
        path[offset + 1] = fCos + 0.0f;
        path[offset + 2] = f5 + 0.0f;
        path[offset + 3] = fCos + 0.0f;
        path[offset + 4] = f5 + 0.0f;
        path[offset + 5] = f6 + 0.0f;
        path[offset + 6] = f + 0.0f;
        path[offset + 7] = f6 + 0.0f;
    }

    public boolean j(String name) {
        return this.X.containsKey(name);
    }

    public void k(qe8 c, pja startTimePoint, pja endTimePoint) {
        float f = c.a / 100.0f;
        this.c = f;
        this.b = c.H;
        float f2 = Float.isNaN(c.I) ? f : c.I;
        float f3 = Float.isNaN(c.J) ? f : c.J;
        float f4 = endTimePoint.m;
        float f5 = startTimePoint.m;
        float f6 = endTimePoint.C;
        float f7 = startTimePoint.C;
        this.d = this.c;
        float f8 = startTimePoint.e;
        float f9 = startTimePoint.f;
        float f10 = (endTimePoint.e + (f4 / 2.0f)) - ((f5 / 2.0f) + f8);
        float f11 = (endTimePoint.f + (f6 / 2.0f)) - (f9 + (f7 / 2.0f));
        float f12 = (f4 - f5) * f2;
        float f13 = f12 / 2.0f;
        this.e = (int) ((f8 + (f10 * f)) - f13);
        float f14 = (f6 - f7) * f3;
        float f15 = f14 / 2.0f;
        this.f = (int) ((f9 + (f11 * f)) - f15);
        this.m = (int) (f5 + f12);
        this.C = (int) (f7 + f14);
        float f16 = Float.isNaN(c.K) ? f : c.K;
        float f17 = Float.isNaN(c.N) ? 0.0f : c.N;
        if (!Float.isNaN(c.L)) {
            f = c.L;
        }
        float f18 = Float.isNaN(c.M) ? 0.0f : c.M;
        this.Y = 0;
        this.e = (int) (((startTimePoint.e + (f16 * f10)) + (f18 * f11)) - f13);
        this.f = (int) (((startTimePoint.f + (f10 * f17)) + (f11 * f)) - f15);
        this.a = dn4.getInterpolator(c.F);
        this.L = c.G;
    }

    public void l(qe8 c, pja startTimePoint, pja endTimePoint) {
        float f = c.a / 100.0f;
        this.c = f;
        this.b = c.H;
        float f2 = Float.isNaN(c.I) ? f : c.I;
        float f3 = Float.isNaN(c.J) ? f : c.J;
        float f4 = endTimePoint.m - startTimePoint.m;
        float f5 = endTimePoint.C - startTimePoint.C;
        this.d = this.c;
        if (!Float.isNaN(c.K)) {
            f = c.K;
        }
        float f6 = startTimePoint.e;
        float f7 = startTimePoint.m;
        float f8 = startTimePoint.f;
        float f9 = startTimePoint.C;
        float f10 = (endTimePoint.e + (endTimePoint.m / 2.0f)) - ((f7 / 2.0f) + f6);
        float f11 = (endTimePoint.f + (endTimePoint.C / 2.0f)) - ((f9 / 2.0f) + f8);
        float f12 = f10 * f;
        float f13 = f4 * f2;
        float f14 = f13 / 2.0f;
        this.e = (int) ((f6 + f12) - f14);
        float f15 = f * f11;
        float f16 = f5 * f3;
        float f17 = f16 / 2.0f;
        this.f = (int) ((f8 + f15) - f17);
        this.m = (int) (f7 + f13);
        this.C = (int) (f9 + f16);
        float f18 = Float.isNaN(c.L) ? 0.0f : c.L;
        this.Y = 1;
        float f19 = (int) ((startTimePoint.e + f12) - f14);
        float f20 = (int) ((startTimePoint.f + f15) - f17);
        this.e = f19 + ((-f11) * f18);
        this.f = f20 + (f10 * f18);
        this.M = this.M;
        this.a = dn4.getInterpolator(c.F);
        this.L = c.G;
    }

    public void m(int parentWidth, int parentHeight, qe8 c, pja s, pja e) {
        float fMin;
        float f;
        float f2 = c.a / 100.0f;
        this.c = f2;
        this.b = c.H;
        this.Y = c.O;
        float f3 = Float.isNaN(c.I) ? f2 : c.I;
        float f4 = Float.isNaN(c.J) ? f2 : c.J;
        float f5 = e.m;
        float f6 = s.m;
        float f7 = e.C;
        float f8 = s.C;
        this.d = this.c;
        this.m = (int) (f6 + ((f5 - f6) * f3));
        this.C = (int) (f8 + ((f7 - f8) * f4));
        int i = c.O;
        if (i == 1) {
            float f9 = Float.isNaN(c.K) ? f2 : c.K;
            float f10 = e.e;
            float f11 = s.e;
            this.e = (f9 * (f10 - f11)) + f11;
            if (!Float.isNaN(c.L)) {
                f2 = c.L;
            }
            float f12 = e.f;
            float f13 = s.f;
            this.f = (f2 * (f12 - f13)) + f13;
        } else if (i != 2) {
            float f14 = Float.isNaN(c.K) ? f2 : c.K;
            float f15 = e.e;
            float f16 = s.e;
            this.e = (f14 * (f15 - f16)) + f16;
            if (!Float.isNaN(c.L)) {
                f2 = c.L;
            }
            float f17 = e.f;
            float f18 = s.f;
            this.f = (f2 * (f17 - f18)) + f18;
        } else {
            if (Float.isNaN(c.K)) {
                float f19 = e.e;
                float f20 = s.e;
                fMin = ((f19 - f20) * f2) + f20;
            } else {
                fMin = Math.min(f4, f3) * c.K;
            }
            this.e = fMin;
            if (Float.isNaN(c.L)) {
                float f21 = e.f;
                float f22 = s.f;
                f = (f2 * (f21 - f22)) + f22;
            } else {
                f = c.L;
            }
            this.f = f;
        }
        this.M = s.M;
        this.a = dn4.getInterpolator(c.F);
        this.L = c.G;
    }

    public void n(int parentWidth, int parentHeight, qe8 c, pja startTimePoint, pja endTimePoint) {
        float f = c.a / 100.0f;
        this.c = f;
        this.b = c.H;
        float f2 = Float.isNaN(c.I) ? f : c.I;
        float f3 = Float.isNaN(c.J) ? f : c.J;
        float f4 = endTimePoint.m;
        float f5 = startTimePoint.m;
        float f6 = endTimePoint.C;
        float f7 = startTimePoint.C;
        this.d = this.c;
        float f8 = startTimePoint.e;
        float f9 = startTimePoint.f;
        float f10 = endTimePoint.e + (f4 / 2.0f);
        float f11 = endTimePoint.f + (f6 / 2.0f);
        float f12 = (f4 - f5) * f2;
        this.e = (int) ((f8 + ((f10 - ((f5 / 2.0f) + f8)) * f)) - (f12 / 2.0f));
        float f13 = (f6 - f7) * f3;
        this.f = (int) ((f9 + ((f11 - (f9 + (f7 / 2.0f))) * f)) - (f13 / 2.0f));
        this.m = (int) (f5 + f12);
        this.C = (int) (f7 + f13);
        this.Y = 2;
        if (!Float.isNaN(c.K)) {
            this.e = (int) (c.K * ((int) (parentWidth - this.m)));
        }
        if (!Float.isNaN(c.L)) {
            this.f = (int) (c.L * ((int) (parentHeight - this.C)));
        }
        this.M = this.M;
        this.a = dn4.getInterpolator(c.F);
        this.L = c.G;
    }

    public void o(float x, float y, float w, float h) {
        this.e = x;
        this.f = y;
        this.m = w;
        this.C = h;
    }

    public void p(float locationX, float locationY, float[] mAnchorDpDt, int[] toUse, double[] deltaData, double[] data) {
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        for (int i = 0; i < toUse.length; i++) {
            float f5 = (float) deltaData[i];
            double d = data[i];
            int i2 = toUse[i];
            if (i2 == 1) {
                f = f5;
            } else if (i2 == 2) {
                f3 = f5;
            } else if (i2 == 3) {
                f2 = f5;
            } else if (i2 == 4) {
                f4 = f5;
            }
        }
        float f6 = f - ((0.0f * f2) / 2.0f);
        float f7 = f3 - ((0.0f * f4) / 2.0f);
        mAnchorDpDt[0] = (f6 * (1.0f - locationX)) + (((f2 * 1.0f) + f6) * locationX) + 0.0f;
        mAnchorDpDt[1] = (f7 * (1.0f - locationY)) + (((f4 * 1.0f) + f7) * locationY) + 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void q(float position, View view, int[] toUse, double[] data, double[] slope, double[] cycle, boolean mForceMeasure) {
        float f;
        float f2;
        float f3 = this.e;
        float f4 = this.f;
        float f5 = this.m;
        float f6 = this.C;
        if (toUse.length != 0 && this.g1.length <= toUse[toUse.length - 1]) {
            int i = toUse[toUse.length - 1] + 1;
            this.g1 = new double[i];
            this.h1 = new double[i];
        }
        Arrays.fill(this.g1, Double.NaN);
        for (int i2 = 0; i2 < toUse.length; i2++) {
            double[] dArr = this.g1;
            int i3 = toUse[i2];
            dArr[i3] = data[i2];
            this.h1[i3] = slope[i2];
        }
        float f7 = Float.NaN;
        int i4 = 0;
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        while (true) {
            double[] dArr2 = this.g1;
            if (i4 >= dArr2.length) {
                break;
            }
            if (Double.isNaN(dArr2[i4]) && (cycle == null || cycle[i4] == 0.0d)) {
                f2 = f7;
            } else {
                double d = cycle != null ? cycle[i4] : 0.0d;
                if (!Double.isNaN(this.g1[i4])) {
                    d = this.g1[i4] + d;
                }
                f2 = f7;
                float f12 = (float) d;
                float f13 = (float) this.h1[i4];
                if (i4 == 1) {
                    f7 = f2;
                    f8 = f13;
                    f3 = f12;
                } else if (i4 == 2) {
                    f7 = f2;
                    f9 = f13;
                    f4 = f12;
                } else if (i4 == 3) {
                    f7 = f2;
                    f10 = f13;
                    f5 = f12;
                } else if (i4 == 4) {
                    f7 = f2;
                    f11 = f13;
                    f6 = f12;
                } else if (i4 == 5) {
                    f7 = f12;
                }
                i4++;
            }
            f7 = f2;
            i4++;
        }
        float f14 = f7;
        zia ziaVar = this.Q;
        if (ziaVar != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            ziaVar.getCenter(position, fArr, fArr2);
            float f15 = fArr[0];
            float f16 = fArr[1];
            float f17 = fArr2[0];
            float f18 = fArr2[1];
            double d2 = f3;
            double d3 = f4;
            float fSin = (float) ((((double) f15) + (Math.sin(d3) * d2)) - ((double) (f5 / 2.0f)));
            f = f6;
            float fCos = (float) ((((double) f16) - (Math.cos(d3) * d2)) - ((double) (f6 / 2.0f)));
            double d4 = f8;
            double d5 = f9;
            float fSin2 = (float) (((double) f17) + (Math.sin(d3) * d4) + (Math.cos(d3) * d2 * d5));
            float fCos2 = (float) ((((double) f18) - (d4 * Math.cos(d3))) + (d2 * Math.sin(d3) * d5));
            if (slope.length >= 2) {
                slope[0] = fSin2;
                slope[1] = fCos2;
            }
            if (!Float.isNaN(f14)) {
                view.setRotation((float) (((double) f14) + Math.toDegrees(Math.atan2(fCos2, fSin2))));
            }
            f3 = fSin;
            f4 = fCos;
        } else {
            f = f6;
            if (!Float.isNaN(f14)) {
                view.setRotation((float) (((double) 0.0f) + ((double) f14) + Math.toDegrees(Math.atan2(f9 + (f11 / 2.0f), f8 + (f10 / 2.0f)))));
            }
        }
        if (view instanceof ys5) {
            ((ys5) view).layout(f3, f4, f5 + f3, f4 + f);
            return;
        }
        float f19 = f3 + 0.5f;
        int i5 = (int) f19;
        float f20 = f4 + 0.5f;
        int i6 = (int) f20;
        int i7 = (int) (f19 + f5);
        int i8 = (int) (f20 + f);
        int i9 = i7 - i5;
        int i10 = i8 - i6;
        if (i9 != view.getMeasuredWidth() || i10 != view.getMeasuredHeight() || mForceMeasure) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
        }
        view.layout(i5, i6, i7, i8);
    }

    public void setupRelative(zia mc, pja relative) {
        double d = ((this.e + (this.m / 2.0f)) - relative.e) - (relative.m / 2.0f);
        double d2 = ((this.f + (this.C / 2.0f)) - relative.f) - (relative.C / 2.0f);
        this.Q = mc;
        this.e = (float) Math.hypot(d2, d);
        if (Float.isNaN(this.N)) {
            this.f = (float) (Math.atan2(d2, d) + 1.5707963267948966d);
        } else {
            this.f = (float) Math.toRadians(this.N);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(@kya pja o) {
        return Float.compare(this.d, o.d);
    }

    public pja(int parentWidth, int parentHeight, qe8 c, pja startTimePoint, pja endTimePoint) {
        int i = ld8.f;
        this.L = i;
        this.M = i;
        this.N = Float.NaN;
        this.Q = null;
        this.X = new LinkedHashMap<>();
        this.Y = 0;
        this.g1 = new double[18];
        this.h1 = new double[18];
        if (startTimePoint.M != ld8.f) {
            m(parentWidth, parentHeight, c, startTimePoint, endTimePoint);
            return;
        }
        int i2 = c.O;
        if (i2 == 1) {
            l(c, startTimePoint, endTimePoint);
        } else if (i2 != 2) {
            k(c, startTimePoint, endTimePoint);
        } else {
            n(parentWidth, parentHeight, c, startTimePoint, endTimePoint);
        }
    }
}
