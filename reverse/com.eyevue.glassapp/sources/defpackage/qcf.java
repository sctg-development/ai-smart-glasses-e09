package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class qcf implements qhf {
    public static final double l = Double.MAX_VALUE;
    public double c;
    public double d;
    public double e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public double a = 0.5d;
    public boolean b = false;
    public int k = 0;

    private void compute(double d) {
        double d2 = this.c;
        double d3 = this.a;
        int iSqrt = (int) ((9.0d / ((Math.sqrt(d2 / ((double) this.i)) * d) * 4.0d)) + 1.0d);
        double d4 = d / ((double) iSqrt);
        int i = 0;
        while (i < iSqrt) {
            float f = this.g;
            double d5 = this.d;
            float f2 = this.h;
            double d6 = d2;
            double d7 = ((-d2) * (((double) f) - d5)) - (((double) f2) * d3);
            float f3 = this.i;
            double d8 = d3;
            double d9 = ((double) f2) + (((d7 / ((double) f3)) * d4) / 2.0d);
            double d10 = ((((-((((double) f) + ((d4 * d9) / 2.0d)) - d5)) * d6) - (d9 * d8)) / ((double) f3)) * d4;
            float f4 = (float) (((double) f2) + d10);
            this.h = f4;
            float f5 = (float) (((double) f) + ((((double) f2) + (d10 / 2.0d)) * d4));
            this.g = f5;
            int i2 = this.k;
            if (i2 > 0) {
                if (f5 < 0.0f && (i2 & 1) == 1) {
                    this.g = -f5;
                    this.h = -f4;
                }
                float f6 = this.g;
                if (f6 > 1.0f && (i2 & 2) == 2) {
                    this.g = 2.0f - f6;
                    this.h = -this.h;
                }
            }
            i++;
            d2 = d6;
            d3 = d8;
        }
    }

    public void a(String str) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str2 = ".(" + stackTraceElement.getFileName() + j9h.c + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + "() ";
        System.out.println(str2 + str);
    }

    @Override // defpackage.qhf
    public String debug(String str, float f) {
        return null;
    }

    public float getAcceleration() {
        double d = this.c;
        return ((float) (((-d) * (((double) this.g) - this.d)) - (this.a * ((double) this.h)))) / this.i;
    }

    @Override // defpackage.qhf
    public float getInterpolation(float f) {
        compute(f - this.f);
        this.f = f;
        return this.g;
    }

    @Override // defpackage.qhf
    public float getVelocity(float f) {
        return this.h;
    }

    @Override // defpackage.qhf
    public boolean isStopped() {
        double d = ((double) this.g) - this.d;
        double d2 = this.c;
        double d3 = this.h;
        return Math.sqrt((((d3 * d3) * ((double) this.i)) + ((d2 * d) * d)) / d2) <= ((double) this.j);
    }

    public void springConfig(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i) {
        this.d = f2;
        this.a = f6;
        this.b = false;
        this.g = f;
        this.e = f3;
        this.c = f5;
        this.i = f4;
        this.j = f7;
        this.k = i;
        this.f = 0.0f;
    }

    @Override // defpackage.qhf
    public float getVelocity() {
        return 0.0f;
    }
}
