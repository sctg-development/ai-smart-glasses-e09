package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class qt8 extends oa3 {
    public static final String i = "LinearCurveFit";
    public double[] d;
    public double[][] e;
    public double f;
    public boolean g = true;
    public double[] h;

    public qt8(double[] dArr, double[][] dArr2) {
        this.f = Double.NaN;
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.h = new double[length2];
        this.d = dArr;
        this.e = dArr2;
        if (length2 <= 2) {
            return;
        }
        int i2 = 0;
        double d = 0.0d;
        while (true) {
            double d2 = d;
            if (i2 >= dArr.length) {
                this.f = 0.0d;
                return;
            }
            double d3 = dArr2[i2][0];
            if (i2 > 0) {
                Math.hypot(d3 - d, d3 - d2);
            }
            i2++;
            d = d3;
        }
    }

    private double getLength2D(double d) {
        if (Double.isNaN(this.f)) {
            return 0.0d;
        }
        double[] dArr = this.d;
        int length = dArr.length;
        if (d <= dArr[0]) {
            return 0.0d;
        }
        int i2 = length - 1;
        if (d >= dArr[i2]) {
            return this.f;
        }
        double dHypot = 0.0d;
        double d2 = 0.0d;
        double d3 = 0.0d;
        int i3 = 0;
        while (i3 < i2) {
            double[] dArr2 = this.e[i3];
            double d4 = dArr2[0];
            double d5 = dArr2[1];
            if (i3 > 0) {
                dHypot += Math.hypot(d4 - d2, d5 - d3);
            }
            double[] dArr3 = this.d;
            double d6 = dArr3[i3];
            if (d == d6) {
                return dHypot;
            }
            int i4 = i3 + 1;
            double d7 = dArr3[i4];
            if (d < d7) {
                double d8 = (d - d6) / (d7 - d6);
                double[][] dArr4 = this.e;
                double[] dArr5 = dArr4[i3];
                double d9 = dArr5[0];
                double[] dArr6 = dArr4[i4];
                double d10 = 1.0d - d8;
                return dHypot + Math.hypot(d5 - ((dArr5[1] * d10) + (dArr6[1] * d8)), d4 - ((d9 * d10) + (dArr6[0] * d8)));
            }
            i3 = i4;
            d2 = d4;
            d3 = d5;
        }
        return 0.0d;
    }

    @Override // defpackage.oa3
    public void getPos(double d, double[] dArr) {
        double[] dArr2 = this.d;
        int length = dArr2.length;
        int i2 = 0;
        int length2 = this.e[0].length;
        if (this.g) {
            double d2 = dArr2[0];
            if (d <= d2) {
                getSlope(d2, this.h);
                for (int i3 = 0; i3 < length2; i3++) {
                    dArr[i3] = this.e[0][i3] + ((d - this.d[0]) * this.h[i3]);
                }
                return;
            }
            int i4 = length - 1;
            double d3 = dArr2[i4];
            if (d >= d3) {
                getSlope(d3, this.h);
                while (i2 < length2) {
                    dArr[i2] = this.e[i4][i2] + ((d - this.d[i4]) * this.h[i2]);
                    i2++;
                }
                return;
            }
        } else {
            if (d <= dArr2[0]) {
                for (int i5 = 0; i5 < length2; i5++) {
                    dArr[i5] = this.e[0][i5];
                }
                return;
            }
            int i6 = length - 1;
            if (d >= dArr2[i6]) {
                while (i2 < length2) {
                    dArr[i2] = this.e[i6][i2];
                    i2++;
                }
                return;
            }
        }
        int i7 = 0;
        while (i7 < length - 1) {
            if (d == this.d[i7]) {
                for (int i8 = 0; i8 < length2; i8++) {
                    dArr[i8] = this.e[i7][i8];
                }
            }
            double[] dArr3 = this.d;
            int i9 = i7 + 1;
            double d4 = dArr3[i9];
            if (d < d4) {
                double d5 = dArr3[i7];
                double d6 = (d - d5) / (d4 - d5);
                while (i2 < length2) {
                    double[][] dArr4 = this.e;
                    dArr[i2] = (dArr4[i7][i2] * (1.0d - d6)) + (dArr4[i9][i2] * d6);
                    i2++;
                }
                return;
            }
            i7 = i9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f A[PHI: r4
      0x000f: PHI (r4v5 double) = (r4v0 double), (r4v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.oa3
    public void getSlope(double d, double[] dArr) {
        double[] dArr2 = this.d;
        int length = dArr2.length;
        int length2 = this.e[0].length;
        double d2 = dArr2[0];
        if (d <= d2) {
            d = d2;
        } else {
            d2 = dArr2[length - 1];
            if (d >= d2) {
                d = d2;
            }
        }
        int i2 = 0;
        while (i2 < length - 1) {
            double[] dArr3 = this.d;
            int i3 = i2 + 1;
            double d3 = dArr3[i3];
            if (d <= d3) {
                double d4 = d3 - dArr3[i2];
                for (int i4 = 0; i4 < length2; i4++) {
                    double[][] dArr4 = this.e;
                    dArr[i4] = (dArr4[i3][i4] - dArr4[i2][i4]) / d4;
                }
                return;
            }
            i2 = i3;
        }
    }

    @Override // defpackage.oa3
    public double[] getTimePoints() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a A[PHI: r3
      0x000a: PHI (r3v4 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.oa3
    public double getSlope(double d, int i2) {
        double[] dArr = this.d;
        int length = dArr.length;
        int i3 = 0;
        double d2 = dArr[0];
        if (d < d2) {
            d = d2;
        } else {
            d2 = dArr[length - 1];
            if (d >= d2) {
                d = d2;
            }
        }
        while (i3 < length - 1) {
            double[] dArr2 = this.d;
            int i4 = i3 + 1;
            double d3 = dArr2[i4];
            if (d <= d3) {
                double d4 = d3 - dArr2[i3];
                double[][] dArr3 = this.e;
                return (dArr3[i4][i2] - dArr3[i3][i2]) / d4;
            }
            i3 = i4;
        }
        return 0.0d;
    }

    @Override // defpackage.oa3
    public void getPos(double d, float[] fArr) {
        double[] dArr = this.d;
        int length = dArr.length;
        int i2 = 0;
        int length2 = this.e[0].length;
        if (this.g) {
            double d2 = dArr[0];
            if (d <= d2) {
                getSlope(d2, this.h);
                for (int i3 = 0; i3 < length2; i3++) {
                    fArr[i3] = (float) (this.e[0][i3] + ((d - this.d[0]) * this.h[i3]));
                }
                return;
            }
            int i4 = length - 1;
            double d3 = dArr[i4];
            if (d >= d3) {
                getSlope(d3, this.h);
                while (i2 < length2) {
                    fArr[i2] = (float) (this.e[i4][i2] + ((d - this.d[i4]) * this.h[i2]));
                    i2++;
                }
                return;
            }
        } else {
            if (d <= dArr[0]) {
                for (int i5 = 0; i5 < length2; i5++) {
                    fArr[i5] = (float) this.e[0][i5];
                }
                return;
            }
            int i6 = length - 1;
            if (d >= dArr[i6]) {
                while (i2 < length2) {
                    fArr[i2] = (float) this.e[i6][i2];
                    i2++;
                }
                return;
            }
        }
        int i7 = 0;
        while (i7 < length - 1) {
            if (d == this.d[i7]) {
                for (int i8 = 0; i8 < length2; i8++) {
                    fArr[i8] = (float) this.e[i7][i8];
                }
            }
            double[] dArr2 = this.d;
            int i9 = i7 + 1;
            double d4 = dArr2[i9];
            if (d < d4) {
                double d5 = dArr2[i7];
                double d6 = (d - d5) / (d4 - d5);
                while (i2 < length2) {
                    double[][] dArr3 = this.e;
                    fArr[i2] = (float) ((dArr3[i7][i2] * (1.0d - d6)) + (dArr3[i9][i2] * d6));
                    i2++;
                }
                return;
            }
            i7 = i9;
        }
    }

    @Override // defpackage.oa3
    public double getPos(double d, int i2) {
        double d2;
        double d3;
        double slope;
        double[] dArr = this.d;
        int length = dArr.length;
        int i3 = 0;
        if (this.g) {
            double d4 = dArr[0];
            if (d <= d4) {
                d2 = this.e[0][i2];
                d3 = d - d4;
                slope = getSlope(d4, i2);
            } else {
                int i4 = length - 1;
                double d5 = dArr[i4];
                if (d >= d5) {
                    d2 = this.e[i4][i2];
                    d3 = d - d5;
                    slope = getSlope(d5, i2);
                }
            }
            return d2 + (d3 * slope);
        }
        if (d <= dArr[0]) {
            return this.e[0][i2];
        }
        int i5 = length - 1;
        if (d >= dArr[i5]) {
            return this.e[i5][i2];
        }
        while (i3 < length - 1) {
            double[] dArr2 = this.d;
            double d6 = dArr2[i3];
            if (d == d6) {
                return this.e[i3][i2];
            }
            int i6 = i3 + 1;
            double d7 = dArr2[i6];
            if (d < d7) {
                double d8 = (d - d6) / (d7 - d6);
                double[][] dArr3 = this.e;
                return (dArr3[i3][i2] * (1.0d - d8)) + (dArr3[i6][i2] * d8);
            }
            i3 = i6;
        }
        return 0.0d;
    }
}
