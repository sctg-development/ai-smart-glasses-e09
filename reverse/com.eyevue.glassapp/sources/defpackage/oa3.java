package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class oa3 {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;

    public static class a extends oa3 {
        public double d;
        public double[] e;

        public a(double d, double[] dArr) {
            this.d = d;
            this.e = dArr;
        }

        @Override // defpackage.oa3
        public void getPos(double d, double[] dArr) {
            double[] dArr2 = this.e;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // defpackage.oa3
        public void getSlope(double d, double[] dArr) {
            for (int i = 0; i < this.e.length; i++) {
                dArr[i] = 0.0d;
            }
        }

        @Override // defpackage.oa3
        public double[] getTimePoints() {
            return new double[]{this.d};
        }

        @Override // defpackage.oa3
        public void getPos(double d, float[] fArr) {
            int i = 0;
            while (true) {
                double[] dArr = this.e;
                if (i >= dArr.length) {
                    return;
                }
                fArr[i] = (float) dArr[i];
                i++;
            }
        }

        @Override // defpackage.oa3
        public double getSlope(double d, int i) {
            return 0.0d;
        }

        @Override // defpackage.oa3
        public double getPos(double d, int i) {
            return this.e[i];
        }
    }

    public static oa3 get(int i, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i = 2;
        }
        if (i != 0) {
            return i != 2 ? new qt8(dArr, dArr2) : new a(dArr[0], dArr2[0]);
        }
        return new eia(dArr, dArr2);
    }

    public static oa3 getArc(int[] iArr, double[] dArr, double[][] dArr2) {
        return new r40(iArr, dArr, dArr2);
    }

    public abstract double getPos(double d, int i);

    public abstract void getPos(double d, double[] dArr);

    public abstract void getPos(double d, float[] fArr);

    public abstract double getSlope(double d, int i);

    public abstract void getSlope(double d, double[] dArr);

    public abstract double[] getTimePoints();
}
