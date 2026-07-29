package defpackage;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class acf {
    public static final String f = "SplineSet";
    public oa3 a;
    public int[] b = new int[10];
    public float[] c = new float[10];
    public int d;
    public String e;

    public static class a extends acf {
        public String g;
        public long h;

        public a(String str, long j) {
            this.g = str;
            this.h = j;
        }

        @Override // defpackage.acf
        public void setProperty(svg svgVar, float f) {
            svgVar.setValue(svgVar.getId(this.g), get(f));
        }
    }

    public static class b extends acf {
        public String g;
        public ce8.a h;
        public float[] i;

        public b(String str, ce8.a aVar) {
            this.g = str.split(",")[1];
            this.h = aVar;
        }

        @Override // defpackage.acf
        public void setPoint(int i, float f) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        public void setProperty(lrh lrhVar, float f) {
            this.a.getPos(f, this.i);
            lrhVar.setCustomValue(this.h.valueAt(0), this.i);
        }

        @Override // defpackage.acf
        public void setup(int i) {
            int size = this.h.size();
            int iNumberOfInterpolatedValues = this.h.valueAt(0).numberOfInterpolatedValues();
            double[] dArr = new double[size];
            this.i = new float[iNumberOfInterpolatedValues];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iNumberOfInterpolatedValues);
            for (int i2 = 0; i2 < size; i2++) {
                int iKeyAt = this.h.keyAt(i2);
                qa3 qa3VarValueAt = this.h.valueAt(i2);
                dArr[i2] = ((double) iKeyAt) * 0.01d;
                qa3VarValueAt.getValuesToInterpolate(this.i);
                int i3 = 0;
                while (true) {
                    float[] fArr = this.i;
                    if (i3 < fArr.length) {
                        dArr2[i2][i3] = fArr[i3];
                        i3++;
                    }
                }
            }
            this.a = oa3.get(i, dArr, dArr2);
        }

        public void setPoint(int i, qa3 qa3Var) {
            this.h.append(i, qa3Var);
        }
    }

    public static class c extends acf {
        public String g;
        public ce8.b h;
        public float[] i;

        public c(String str, ce8.b bVar) {
            this.g = str.split(",")[1];
            this.h = bVar;
        }

        @Override // defpackage.acf
        public void setPoint(int i, float f) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // defpackage.acf
        public void setProperty(svg svgVar, float f) {
            setProperty((xja) svgVar, f);
        }

        @Override // defpackage.acf
        public void setup(int i) {
            int size = this.h.size();
            int iNumberOfInterpolatedValues = this.h.valueAt(0).numberOfInterpolatedValues();
            double[] dArr = new double[size];
            this.i = new float[iNumberOfInterpolatedValues];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iNumberOfInterpolatedValues);
            for (int i2 = 0; i2 < size; i2++) {
                int iKeyAt = this.h.keyAt(i2);
                qd3 qd3VarValueAt = this.h.valueAt(i2);
                dArr[i2] = ((double) iKeyAt) * 0.01d;
                qd3VarValueAt.getValuesToInterpolate(this.i);
                int i3 = 0;
                while (true) {
                    float[] fArr = this.i;
                    if (i3 < fArr.length) {
                        dArr2[i2][i3] = fArr[i3];
                        i3++;
                    }
                }
            }
            this.a = oa3.get(i, dArr, dArr2);
        }

        public void setPoint(int i, qd3 qd3Var) {
            this.h.append(i, qd3Var);
        }

        public void setProperty(xja xjaVar, float f) {
            this.a.getPos(f, this.i);
            this.h.valueAt(0).setInterpolatedValue(xjaVar, this.i);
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

    public static acf makeCustomSpline(String str, ce8.a aVar) {
        return new b(str, aVar);
    }

    public static acf makeCustomSplineSet(String str, ce8.b bVar) {
        return new c(str, bVar);
    }

    public static acf makeSpline(String str, long j) {
        return new a(str, j);
    }

    public float get(float f2) {
        return (float) this.a.getPos(f2, 0);
    }

    public oa3 getCurveFit() {
        return this.a;
    }

    public float getSlope(float f2) {
        return (float) this.a.getSlope(f2, 0);
    }

    public void setPoint(int i, float f2) {
        int[] iArr = this.b;
        if (iArr.length < this.d + 1) {
            this.b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.c;
            this.c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.b;
        int i2 = this.d;
        iArr2[i2] = i;
        this.c[i2] = f2;
        this.d = i2 + 1;
    }

    public void setProperty(svg svgVar, float f2) {
        svgVar.setValue(svg.a.getId(this.e), get(f2));
    }

    public void setType(String str) {
        this.e = str;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    public void setup(int i) {
        int i2 = this.d;
        if (i2 == 0) {
            return;
        }
        d.a(this.b, this.c, 0, i2 - 1);
        int i3 = 1;
        for (int i4 = 1; i4 < this.d; i4++) {
            int[] iArr = this.b;
            if (iArr[i4 - 1] != iArr[i4]) {
                i3++;
            }
        }
        double[] dArr = new double[i3];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i3, 1);
        int i5 = 0;
        for (int i6 = 0; i6 < this.d; i6++) {
            if (i6 > 0) {
                int[] iArr2 = this.b;
                if (iArr2[i6] != iArr2[i6 - 1]) {
                    dArr[i5] = ((double) this.b[i6]) * 0.01d;
                    dArr2[i5][0] = this.c[i6];
                    i5++;
                }
            } else {
                dArr[i5] = ((double) this.b[i6]) * 0.01d;
                dArr2[i5][0] = this.c[i6];
                i5++;
            }
        }
        this.a = oa3.get(i, dArr, dArr2);
    }

    public String toString() {
        String str = this.e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i = 0; i < this.d; i++) {
            str = str + "[" + this.b[i] + " , " + decimalFormat.format(this.c[i]) + "] ";
        }
        return str;
    }
}
