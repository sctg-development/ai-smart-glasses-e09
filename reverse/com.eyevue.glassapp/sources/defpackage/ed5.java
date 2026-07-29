package defpackage;

import java.io.PrintStream;

/* JADX INFO: loaded from: classes6.dex */
public class ed5 {
    public static final int a = 4096;

    public static cj2[] cconvolve(cj2[] cj2VarArr, cj2[] cj2VarArr2) {
        if (cj2VarArr.length != cj2VarArr2.length) {
            throw new IllegalArgumentException("Dimensions don't agree");
        }
        int length = cj2VarArr.length;
        cj2[] cj2VarArrFft = fft(cj2VarArr);
        cj2[] cj2VarArrFft2 = fft(cj2VarArr2);
        cj2[] cj2VarArr3 = new cj2[length];
        for (int i = 0; i < length; i++) {
            cj2VarArr3[i] = cj2VarArrFft[i].times(cj2VarArrFft2[i]);
        }
        return ifft(cj2VarArr3);
    }

    public static cj2[] convolve(cj2[] cj2VarArr, cj2[] cj2VarArr2) {
        cj2 cj2Var = new cj2(0.0d, 0.0d);
        cj2[] cj2VarArr3 = new cj2[cj2VarArr.length * 2];
        for (int i = 0; i < cj2VarArr.length; i++) {
            cj2VarArr3[i] = cj2VarArr[i];
        }
        for (int length = cj2VarArr.length; length < cj2VarArr.length * 2; length++) {
            cj2VarArr3[length] = cj2Var;
        }
        cj2[] cj2VarArr4 = new cj2[cj2VarArr2.length * 2];
        for (int i2 = 0; i2 < cj2VarArr2.length; i2++) {
            cj2VarArr4[i2] = cj2VarArr2[i2];
        }
        for (int length2 = cj2VarArr2.length; length2 < cj2VarArr2.length * 2; length2++) {
            cj2VarArr4[length2] = cj2Var;
        }
        return cconvolve(cj2VarArr3, cj2VarArr4);
    }

    public static cj2[] fft(cj2[] cj2VarArr) {
        int length = cj2VarArr.length;
        if (length == 1) {
            return new cj2[]{cj2VarArr[0]};
        }
        if (length % 2 != 0) {
            throw new IllegalArgumentException("n is not a power of 2");
        }
        int i = length / 2;
        cj2[] cj2VarArr2 = new cj2[i];
        for (int i2 = 0; i2 < i; i2++) {
            cj2VarArr2[i2] = cj2VarArr[i2 * 2];
        }
        cj2[] cj2VarArrFft = fft(cj2VarArr2);
        for (int i3 = 0; i3 < i; i3++) {
            cj2VarArr2[i3] = cj2VarArr[(i3 * 2) + 1];
        }
        cj2[] cj2VarArrFft2 = fft(cj2VarArr2);
        cj2[] cj2VarArr3 = new cj2[length];
        for (int i4 = 0; i4 < i; i4++) {
            double d = (((double) (i4 * (-2))) * 3.141592653589793d) / ((double) length);
            cj2 cj2Var = new cj2(Math.cos(d), Math.sin(d));
            cj2VarArr3[i4] = cj2VarArrFft[i4].plus(cj2Var.times(cj2VarArrFft2[i4]));
            cj2VarArr3[i4 + i] = cj2VarArrFft[i4].minus(cj2Var.times(cj2VarArrFft2[i4]));
        }
        return cj2VarArr3;
    }

    public static double fun(int i) {
        return Math.sin(i * 15.0f);
    }

    public static double getY(double[] dArr) {
        double d = 0.0d;
        int i = 0;
        for (int i2 = 0; i2 < dArr.length; i2++) {
            double d2 = dArr[i2];
            if (d2 > d) {
                i = i2;
                d = d2;
            }
        }
        int i3 = i + 1;
        log(String.format("x： %s ， y: %s", Integer.valueOf(i3), Double.valueOf(d)));
        log(String.format("频率： %sHz", Float.valueOf(i3 / 4096.0f)));
        log(String.format("频率2： %sHz", Float.valueOf((4096 - i3) / 4096.0f)));
        log(String.format("振幅： %s", Double.valueOf(d)));
        return d;
    }

    public static cj2[] ifft(cj2[] cj2VarArr) {
        int length = cj2VarArr.length;
        cj2[] cj2VarArr2 = new cj2[length];
        for (int i = 0; i < length; i++) {
            cj2VarArr2[i] = cj2VarArr[i].conjugate();
        }
        cj2[] cj2VarArrFft = fft(cj2VarArr2);
        for (int i2 = 0; i2 < length; i2++) {
            cj2VarArrFft[i2] = cj2VarArrFft[i2].conjugate();
        }
        for (int i3 = 0; i3 < length; i3++) {
            cj2VarArrFft[i3] = cj2VarArrFft[i3].scale(1.0d / ((double) length));
        }
        return cj2VarArrFft;
    }

    public static void log(String str) {
        System.out.println(str);
    }

    public static void show(cj2[] cj2VarArr, String str) {
        PrintStream printStream = System.out;
        printStream.println(str);
        printStream.println("-------------------");
        for (int i = 0; i < 4096; i++) {
            System.out.println(cj2VarArr[i]);
        }
        System.out.println();
    }

    public static double[] fft(double[] dArr, int i) {
        int length = dArr.length;
        if (length == 1) {
            return dArr;
        }
        cj2[] cj2VarArr = new cj2[length];
        int i2 = length / 2;
        double[] dArr2 = new double[i2];
        for (int i3 = 0; i3 < length; i3++) {
            cj2VarArr[i3] = new cj2(dArr[i3], 0.0d);
        }
        cj2[] cj2VarArrFft = fft(cj2VarArr);
        for (int i4 = 0; i4 < i2; i4++) {
            dArr2[i4] = Math.sqrt(Math.pow(cj2VarArrFft[i4].re(), 2.0d) + Math.pow(cj2VarArrFft[i4].im(), 2.0d)) / ((double) dArr.length);
        }
        return dArr2;
    }
}
