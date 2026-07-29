package defpackage;

import java.lang.reflect.Array;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes.dex */
public abstract class sag {
    public static final String k = "SplineSet";
    public static final int l = 0;
    public static final int m = 1;
    public static final int n = 2;
    public static float o = 6.2831855f;
    public oa3 a;
    public int e;
    public String f;
    public long i;
    public int b = 0;
    public int[] c = new int[10];
    public float[][] d = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);
    public float[] g = new float[3];
    public boolean h = false;
    public float j = Float.NaN;

    public static class a extends sag {
        public String p;
        public ce8.a q;
        public ce8.c r = new ce8.c();
        public float[] s;
        public float[] t;

        public a(String str, ce8.a aVar) {
            this.p = str.split(",")[1];
            this.q = aVar;
        }

        @Override // defpackage.sag
        public void setPoint(int i, float f, float f2, int i2, float f3) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        public boolean setProperty(xja xjaVar, float f, long j, od8 od8Var) {
            this.a.getPos(f, this.s);
            float[] fArr = this.s;
            float f2 = fArr[fArr.length - 2];
            float f3 = fArr[fArr.length - 1];
            long j2 = j - this.i;
            if (Float.isNaN(this.j)) {
                float floatValue = od8Var.getFloatValue(xjaVar, this.p, 0);
                this.j = floatValue;
                if (Float.isNaN(floatValue)) {
                    this.j = 0.0f;
                }
            }
            float f4 = (float) ((((double) this.j) + ((j2 * 1.0E-9d) * ((double) f2))) % 1.0d);
            this.j = f4;
            this.i = j;
            float fA = a(f4);
            this.h = false;
            int i = 0;
            while (true) {
                float[] fArr2 = this.t;
                if (i >= fArr2.length) {
                    break;
                }
                boolean z = this.h;
                float f5 = this.s[i];
                this.h = z | (((double) f5) != 0.0d);
                fArr2[i] = (f5 * fA) + f3;
                i++;
            }
            xjaVar.setInterpolatedValue(this.q.valueAt(0), this.t);
            if (f2 != 0.0f) {
                this.h = true;
            }
            return this.h;
        }

        @Override // defpackage.sag
        public void setup(int i) {
            int size = this.q.size();
            int iNumberOfInterpolatedValues = this.q.valueAt(0).numberOfInterpolatedValues();
            double[] dArr = new double[size];
            int i2 = iNumberOfInterpolatedValues + 2;
            this.s = new float[i2];
            this.t = new float[iNumberOfInterpolatedValues];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i2);
            for (int i3 = 0; i3 < size; i3++) {
                int iKeyAt = this.q.keyAt(i3);
                qa3 qa3VarValueAt = this.q.valueAt(i3);
                float[] fArrValueAt = this.r.valueAt(i3);
                dArr[i3] = ((double) iKeyAt) * 0.01d;
                qa3VarValueAt.getValuesToInterpolate(this.s);
                int i4 = 0;
                while (true) {
                    float[] fArr = this.s;
                    if (i4 < fArr.length) {
                        dArr2[i3][i4] = fArr[i4];
                        i4++;
                    }
                }
                double[] dArr3 = dArr2[i3];
                dArr3[iNumberOfInterpolatedValues] = fArrValueAt[0];
                dArr3[iNumberOfInterpolatedValues + 1] = fArrValueAt[1];
            }
            this.a = oa3.get(i, dArr, dArr2);
        }

        public void setPoint(int i, qa3 qa3Var, float f, int i2, float f2) {
            this.q.append(i, qa3Var);
            this.r.append(i, new float[]{f, f2});
            this.b = Math.max(this.b, i2);
        }
    }

    public static class b extends sag {
        public String p;
        public ce8.b q;
        public ce8.c r = new ce8.c();
        public float[] s;
        public float[] t;

        public b(String str, ce8.b bVar) {
            this.p = str.split(",")[1];
            this.q = bVar;
        }

        @Override // defpackage.sag
        public void setPoint(int i, float f, float f2, int i2, float f3) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        public boolean setProperty(xja xjaVar, float f, long j, od8 od8Var) {
            this.a.getPos(f, this.s);
            float[] fArr = this.s;
            float f2 = fArr[fArr.length - 2];
            float f3 = fArr[fArr.length - 1];
            long j2 = j - this.i;
            if (Float.isNaN(this.j)) {
                float floatValue = od8Var.getFloatValue(xjaVar, this.p, 0);
                this.j = floatValue;
                if (Float.isNaN(floatValue)) {
                    this.j = 0.0f;
                }
            }
            float f4 = (float) ((((double) this.j) + ((j2 * 1.0E-9d) * ((double) f2))) % 1.0d);
            this.j = f4;
            this.i = j;
            float fA = a(f4);
            this.h = false;
            int i = 0;
            while (true) {
                float[] fArr2 = this.t;
                if (i >= fArr2.length) {
                    break;
                }
                boolean z = this.h;
                float f5 = this.s[i];
                this.h = z | (((double) f5) != 0.0d);
                fArr2[i] = (f5 * fA) + f3;
                i++;
            }
            this.q.valueAt(0).setInterpolatedValue(xjaVar, this.t);
            if (f2 != 0.0f) {
                this.h = true;
            }
            return this.h;
        }

        @Override // defpackage.sag
        public void setup(int i) {
            int size = this.q.size();
            int iNumberOfInterpolatedValues = this.q.valueAt(0).numberOfInterpolatedValues();
            double[] dArr = new double[size];
            int i2 = iNumberOfInterpolatedValues + 2;
            this.s = new float[i2];
            this.t = new float[iNumberOfInterpolatedValues];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i2);
            for (int i3 = 0; i3 < size; i3++) {
                int iKeyAt = this.q.keyAt(i3);
                qd3 qd3VarValueAt = this.q.valueAt(i3);
                float[] fArrValueAt = this.r.valueAt(i3);
                dArr[i3] = ((double) iKeyAt) * 0.01d;
                qd3VarValueAt.getValuesToInterpolate(this.s);
                int i4 = 0;
                while (true) {
                    float[] fArr = this.s;
                    if (i4 < fArr.length) {
                        dArr2[i3][i4] = fArr[i4];
                        i4++;
                    }
                }
                double[] dArr3 = dArr2[i3];
                dArr3[iNumberOfInterpolatedValues] = fArrValueAt[0];
                dArr3[iNumberOfInterpolatedValues + 1] = fArrValueAt[1];
            }
            this.a = oa3.get(i, dArr, dArr2);
        }

        public void setPoint(int i, qd3 qd3Var, float f, int i2, float f2) {
            this.q.append(i, qd3Var);
            this.r.append(i, new float[]{f, f2});
            this.b = Math.max(this.b, i2);
        }
    }

    public static class c {
        public static void a(int[] iArr, float[][] fArr, int i, int i2) {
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

        private static int partition(int[] iArr, float[][] fArr, int i, int i2) {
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

        private static void swap(int[] iArr, float[][] fArr, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            float[] fArr2 = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = fArr2;
        }
    }

    public float a(float f) {
        float fAbs;
        switch (this.b) {
            case 1:
                return Math.signum(f * o);
            case 2:
                fAbs = Math.abs(f);
                break;
            case 3:
                return (((f * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                fAbs = ((f * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f * o);
            case 6:
                float fAbs2 = 1.0f - Math.abs(((f * 4.0f) % 4.0f) - 2.0f);
                fAbs = fAbs2 * fAbs2;
                break;
            default:
                return (float) Math.sin(f * o);
        }
        return 1.0f - fAbs;
    }

    public void b(long j) {
        this.i = j;
    }

    public oa3 getCurveFit() {
        return this.a;
    }

    public void setPoint(int i, float f, float f2, int i2, float f3) {
        int[] iArr = this.c;
        int i3 = this.e;
        iArr[i3] = i;
        float[] fArr = this.d[i3];
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        this.b = Math.max(this.b, i2);
        this.e++;
    }

    public void setType(String str) {
        this.f = str;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    public void setup(int i) {
        int i2 = this.e;
        if (i2 == 0) {
            System.err.println("Error no points added to " + this.f);
            return;
        }
        c.a(this.c, this.d, 0, i2 - 1);
        int i3 = 1;
        int i4 = 0;
        while (true) {
            int[] iArr = this.c;
            if (i3 >= iArr.length) {
                break;
            }
            if (iArr[i3] != iArr[i3 - 1]) {
                i4++;
            }
            i3++;
        }
        if (i4 == 0) {
            i4 = 1;
        }
        double[] dArr = new double[i4];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i4, 3);
        int i5 = 0;
        for (int i6 = 0; i6 < this.e; i6++) {
            if (i6 > 0) {
                int[] iArr2 = this.c;
                if (iArr2[i6] != iArr2[i6 - 1]) {
                    dArr[i5] = ((double) this.c[i6]) * 0.01d;
                    double[] dArr3 = dArr2[i5];
                    float[] fArr = this.d[i6];
                    dArr3[0] = fArr[0];
                    dArr3[1] = fArr[1];
                    dArr3[2] = fArr[2];
                    i5++;
                }
            } else {
                dArr[i5] = ((double) this.c[i6]) * 0.01d;
                double[] dArr4 = dArr2[i5];
                float[] fArr2 = this.d[i6];
                dArr4[0] = fArr2[0];
                dArr4[1] = fArr2[1];
                dArr4[2] = fArr2[2];
                i5++;
            }
        }
        this.a = oa3.get(i, dArr, dArr2);
    }

    public String toString() {
        String str = this.f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i = 0; i < this.e; i++) {
            str = str + "[" + this.c[i] + " , " + decimalFormat.format(this.d[i]) + "] ";
        }
        return str;
    }
}
