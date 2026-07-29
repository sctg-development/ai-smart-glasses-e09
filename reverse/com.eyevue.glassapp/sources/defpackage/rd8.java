package defpackage;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public abstract class rd8 {
    public static final String h = "KeyCycleOscillator";
    public oa3 a;
    public c b;
    public String c;
    public int d = 0;
    public String e = null;
    public int f = 0;
    public ArrayList<g> g = new ArrayList<>();

    public class a implements Comparator<g> {
        public a() {
        }

        @Override // java.util.Comparator
        public int compare(g gVar, g gVar2) {
            return Integer.compare(gVar.a, gVar2.a);
        }
    }

    public static class b extends rd8 {
        public String i;
        public int j;

        public b(String str) {
            this.i = str;
            this.j = svg.c.getId(str);
        }

        @Override // defpackage.rd8
        public void setProperty(xja xjaVar, float f) {
            xjaVar.setValue(this.j, get(f));
        }
    }

    public static class c {
        public static final int q = -1;
        public static final String r = "CycleOscillator";
        public final int a;
        public zqb b;
        public final int c;
        public final int d;
        public final int e;
        public float[] f;
        public double[] g;
        public float[] h;
        public float[] i;
        public float[] j;
        public float[] k;
        public int l;
        public oa3 m;
        public double[] n;
        public double[] o;
        public float p;

        public c(int i, String str, int i2, int i3) {
            zqb zqbVar = new zqb();
            this.b = zqbVar;
            this.c = 0;
            this.d = 1;
            this.e = 2;
            this.l = i;
            this.a = i2;
            zqbVar.setType(i, str);
            this.f = new float[i3];
            this.g = new double[i3];
            this.h = new float[i3];
            this.i = new float[i3];
            this.j = new float[i3];
            this.k = new float[i3];
        }

        public double getLastPhase() {
            return this.n[1];
        }

        public double getSlope(float f) {
            oa3 oa3Var = this.m;
            if (oa3Var != null) {
                double d = f;
                oa3Var.getSlope(d, this.o);
                this.m.getPos(d, this.n);
            } else {
                double[] dArr = this.o;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
                dArr[2] = 0.0d;
            }
            double d2 = f;
            double value = this.b.getValue(d2, this.n[1]);
            double slope = this.b.getSlope(d2, this.n[1], this.o[1]);
            double[] dArr2 = this.o;
            return dArr2[0] + (value * dArr2[2]) + (slope * this.n[2]);
        }

        public double getValues(float f) {
            oa3 oa3Var = this.m;
            if (oa3Var != null) {
                oa3Var.getPos(f, this.n);
            } else {
                double[] dArr = this.n;
                dArr[0] = this.i[0];
                dArr[1] = this.j[0];
                dArr[2] = this.f[0];
            }
            double[] dArr2 = this.n;
            return dArr2[0] + (this.b.getValue(f, dArr2[1]) * this.n[2]);
        }

        public void setPoint(int i, int i2, float f, float f2, float f3, float f4) {
            this.g[i] = ((double) i2) / 100.0d;
            this.h[i] = f;
            this.i[i] = f2;
            this.j[i] = f3;
            this.f[i] = f4;
        }

        public void setup(float f) {
            this.p = f;
            double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, this.g.length, 3);
            float[] fArr = this.f;
            this.n = new double[fArr.length + 2];
            this.o = new double[fArr.length + 2];
            if (this.g[0] > 0.0d) {
                this.b.addPoint(0.0d, this.h[0]);
            }
            double[] dArr2 = this.g;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.b.addPoint(1.0d, this.h[length]);
            }
            for (int i = 0; i < dArr.length; i++) {
                double[] dArr3 = dArr[i];
                dArr3[0] = this.i[i];
                dArr3[1] = this.j[i];
                dArr3[2] = this.f[i];
                this.b.addPoint(this.g[i], this.h[i]);
            }
            this.b.normalize();
            double[] dArr4 = this.g;
            if (dArr4.length > 1) {
                this.m = oa3.get(0, dArr4, dArr);
            } else {
                this.m = null;
            }
        }
    }

    public static class d {
        private d() {
        }

        public static void a(int[] iArr, float[] fArr, int i, int i2) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i2;
            iArr2[1] = i;
            int i3 = 2;
            while (i3 > 0) {
                int i4 = iArr2[i3 - 1];
                int i5 = i3 - 2;
                int i6 = iArr2[i5];
                if (i4 < i6) {
                    int iPartition = partition(iArr, fArr, i4, i6);
                    iArr2[i5] = iPartition - 1;
                    iArr2[i3 - 1] = i4;
                    int i7 = i3 + 1;
                    iArr2[i3] = i6;
                    i3 += 2;
                    iArr2[i7] = iPartition + 1;
                } else {
                    i3 = i5;
                }
            }
        }

        private static int partition(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i2];
            int i4 = i;
            while (i < i2) {
                if (iArr[i] <= i3) {
                    swap(iArr, fArr, i4, i);
                    i4++;
                }
                i++;
            }
            swap(iArr, fArr, i4, i2);
            return i4;
        }

        private static void swap(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            float f = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = f;
        }
    }

    public static class e {
        private e() {
        }

        public static void a(int[] iArr, float[] fArr, float[] fArr2, int i, int i2) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i2;
            iArr2[1] = i;
            int i3 = 2;
            while (i3 > 0) {
                int i4 = iArr2[i3 - 1];
                int i5 = i3 - 2;
                int i6 = iArr2[i5];
                if (i4 < i6) {
                    int iPartition = partition(iArr, fArr, fArr2, i4, i6);
                    iArr2[i5] = iPartition - 1;
                    iArr2[i3 - 1] = i4;
                    int i7 = i3 + 1;
                    iArr2[i3] = i6;
                    i3 += 2;
                    iArr2[i7] = iPartition + 1;
                } else {
                    i3 = i5;
                }
            }
        }

        private static int partition(int[] iArr, float[] fArr, float[] fArr2, int i, int i2) {
            int i3 = iArr[i2];
            int i4 = i;
            while (i < i2) {
                if (iArr[i] <= i3) {
                    swap(iArr, fArr, fArr2, i4, i);
                    i4++;
                }
                i++;
            }
            swap(iArr, fArr, fArr2, i4, i2);
            return i4;
        }

        private static void swap(int[] iArr, float[] fArr, float[] fArr2, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            float f = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = f;
            float f2 = fArr2[i];
            fArr2[i] = fArr2[i2];
            fArr2[i2] = f2;
        }
    }

    public static class f extends rd8 {
        public String i;
        public int j;

        public f(String str) {
            this.i = str;
            this.j = svg.c.getId(str);
        }

        public void setPathRotate(xja xjaVar, float f, double d, double d2) {
            xjaVar.setRotationZ(get(f) + ((float) Math.toDegrees(Math.atan2(d2, d))));
        }

        @Override // defpackage.rd8
        public void setProperty(xja xjaVar, float f) {
            xjaVar.setValue(this.j, get(f));
        }
    }

    public static class g {
        public int a;
        public float b;
        public float c;
        public float d;
        public float e;

        public g(int i, float f, float f2, float f3, float f4) {
            this.a = i;
            this.b = f4;
            this.c = f2;
            this.d = f;
            this.e = f3;
        }
    }

    public static rd8 makeWidgetCycle(String str) {
        return str.equals("pathRotate") ? new f(str) : new b(str);
    }

    public void a(Object obj) {
    }

    public float get(float f2) {
        return (float) this.b.getValues(f2);
    }

    public oa3 getCurveFit() {
        return this.a;
    }

    public float getSlope(float f2) {
        return (float) this.b.getSlope(f2);
    }

    public void setPoint(int i, int i2, String str, int i3, float f2, float f3, float f4, float f5, Object obj) {
        this.g.add(new g(i, f2, f3, f4, f5));
        if (i3 != -1) {
            this.f = i3;
        }
        this.d = i2;
        a(obj);
        this.e = str;
    }

    public void setProperty(xja xjaVar, float f2) {
    }

    public void setType(String str) {
        this.c = str;
    }

    public void setup(float f2) {
        int size = this.g.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.g, new a());
        double[] dArr = new double[size];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 3);
        this.b = new c(this.d, this.e, this.f, size);
        int i = 0;
        for (g gVar : this.g) {
            float f3 = gVar.d;
            dArr[i] = ((double) f3) * 0.01d;
            double[] dArr3 = dArr2[i];
            float f4 = gVar.b;
            dArr3[0] = f4;
            float f5 = gVar.c;
            dArr3[1] = f5;
            float f6 = gVar.e;
            dArr3[2] = f6;
            this.b.setPoint(i, gVar.a, f3, f5, f6, f4);
            i++;
            dArr2 = dArr2;
        }
        this.b.setup(f2);
        this.a = oa3.get(0, dArr, dArr2);
    }

    public String toString() {
        String str = this.c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (g gVar : this.g) {
            str = str + "[" + gVar.a + " , " + decimalFormat.format(gVar.b) + "] ";
        }
        return str;
    }

    public boolean variesByPath() {
        return this.f == 1;
    }

    public void setPoint(int i, int i2, String str, int i3, float f2, float f3, float f4, float f5) {
        this.g.add(new g(i, f2, f3, f4, f5));
        if (i3 != -1) {
            this.f = i3;
        }
        this.d = i2;
        this.e = str;
    }
}
