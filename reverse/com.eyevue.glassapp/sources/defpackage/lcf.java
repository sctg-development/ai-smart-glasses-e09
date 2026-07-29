package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSpringEstimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpringEstimation.kt\nandroidx/compose/animation/core/SpringEstimationKt\n+ 2 ComplexDouble.kt\nandroidx/compose/animation/core/ComplexDoubleKt\n+ 3 ComplexDouble.kt\nandroidx/compose/animation/core/ComplexDouble\n*L\n1#1,344:1\n343#1:377\n343#1:378\n339#1:379\n343#1:380\n343#1:381\n339#1:382\n103#2:345\n107#2:351\n103#2:355\n103#2:361\n107#2:367\n103#2:371\n35#3,2:346\n54#3,3:348\n66#3,3:352\n35#3,2:356\n54#3,3:358\n35#3,2:362\n54#3,3:364\n66#3,3:368\n35#3,2:372\n54#3,3:374\n*S KotlinDebug\n*F\n+ 1 SpringEstimation.kt\nandroidx/compose/animation/core/SpringEstimationKt\n*L\n164#1:377\n165#1:378\n203#1:379\n236#1:380\n237#1:381\n281#1:382\n74#1:345\n75#1:351\n75#1:355\n105#1:361\n106#1:367\n106#1:371\n74#1:346,2\n74#1:348,3\n75#1:352,3\n75#1:356,2\n75#1:358,3\n105#1:362,2\n105#1:364,3\n106#1:368,3\n106#1:372,2\n106#1:374,3\n*E\n"})
public final class lcf {
    public static final long a = 9223372036854L;

    @fpd({fpd.a.LIBRARY})
    public static final long estimateAnimationDurationMillis(float f, float f2, float f3, float f4, float f5) {
        if (f2 == 0.0f) {
            return 9223372036854L;
        }
        return estimateAnimationDurationMillis(f, f2, f3, f4, f5);
    }

    private static final double estimateCriticallyDamped(ej2 ej2Var, double d, double d2, double d3) {
        double d4 = d3;
        double real = ej2Var.getReal();
        double d5 = real * d;
        double d6 = d2 - d5;
        double dLog = Math.log(Math.abs(d4 / d)) / real;
        double dLog2 = Math.log(Math.abs(d4 / d6));
        double dLog3 = dLog2;
        for (int i = 0; i < 6; i++) {
            dLog3 = dLog2 - Math.log(Math.abs(dLog3 / real));
        }
        double d7 = dLog3 / real;
        if (!((Double.isInfinite(dLog) || Double.isNaN(dLog)) ? false : true)) {
            dLog = d7;
        } else if ((Double.isInfinite(d7) || Double.isNaN(d7)) ? false : true) {
            dLog = Math.max(dLog, d7);
        }
        double d8 = (-(d5 + d6)) / (real * d6);
        double d9 = real * d8;
        double dExp = (Math.exp(d9) * d) + (d6 * d8 * Math.exp(d9));
        if (Double.isNaN(d8) || d8 <= 0.0d) {
            d4 = -d4;
        } else if (d8 <= 0.0d || (-dExp) >= d4) {
            dLog = (-(2.0d / real)) - (d / d6);
        } else {
            if (d6 < 0.0d && d > 0.0d) {
                dLog = 0.0d;
            }
            d4 = -d4;
        }
        double dAbs = Double.MAX_VALUE;
        int i2 = 0;
        while (dAbs > 0.001d && i2 < 100) {
            i2++;
            double d10 = real * dLog;
            double d11 = d4;
            double dExp2 = dLog - ((((d + (d6 * dLog)) * Math.exp(d10)) + d4) / ((((((double) 1) + d10) * d6) + d5) * Math.exp(d10)));
            dAbs = Math.abs(dLog - dExp2);
            dLog = dExp2;
            d4 = d11;
        }
        return dLog;
    }

    private static final long estimateDurationInternal(ej2 ej2Var, ej2 ej2Var2, double d, double d2, double d3, double d4) {
        double dEstimateUnderDamped;
        double d5 = d2;
        if (d3 == 0.0d && d5 == 0.0d) {
            return 0L;
        }
        if (d3 < 0.0d) {
            d5 = -d5;
        }
        double dAbs = Math.abs(d3);
        if (d > 1.0d) {
            dEstimateUnderDamped = estimateOverDamped(ej2Var, ej2Var2, dAbs, d5, d4);
        } else {
            dEstimateUnderDamped = d < 1.0d ? estimateUnderDamped(ej2Var, dAbs, d5, d4) : estimateCriticallyDamped(ej2Var, dAbs, d5, d4);
        }
        return (long) (dEstimateUnderDamped * 1000.0d);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d7  */
    private static final double estimateOverDamped(ej2 ej2Var, ej2 ej2Var2, double d, double d2, double d3) {
        double dLog;
        double d4;
        double d5;
        double d6;
        int i;
        double d7 = d3;
        double real = ej2Var.getReal();
        double real2 = ej2Var2.getReal();
        double d8 = real - real2;
        double d9 = ((real * d) - d2) / d8;
        double d10 = d - d9;
        double dLog2 = Math.log(Math.abs(d7 / d10)) / real;
        double dLog3 = Math.log(Math.abs(d7 / d9)) / real2;
        if ((Double.isInfinite(dLog2) || Double.isNaN(dLog2)) ? false : true) {
            if ((Double.isInfinite(dLog3) || Double.isNaN(dLog3)) ? false : true) {
                dLog2 = Math.max(dLog2, dLog3);
            }
            dLog = dLog2;
        } else {
            dLog = dLog3;
        }
        double d11 = d10 * real;
        double dLog4 = Math.log(d11 / ((-d9) * real2)) / (real2 - real);
        if (!Double.isNaN(dLog4) && dLog4 > 0.0d) {
            if (dLog4 > 0.0d) {
                d4 = d9;
                if ((-estimateOverDamped$xInflection(d10, real, dLog4, d9, real2)) < d7) {
                    if (d4 > 0.0d && d10 < 0.0d) {
                        dLog = 0.0d;
                    }
                }
                d5 = d4 * real2;
                if (Math.abs((Math.exp(real * dLog) * d11) + (Math.exp(real2 * dLog) * d5)) < 1.0E-4d) {
                    return dLog;
                }
                d6 = Double.MAX_VALUE;
                i = 0;
                while (d6 > 0.001d && i < 100) {
                    i++;
                    double d12 = real * dLog;
                    double d13 = real2 * dLog;
                    double dExp = dLog - ((((Math.exp(d12) * d10) + (Math.exp(d13) * d4)) + d7) / ((Math.exp(d12) * d11) + (Math.exp(d13) * d5)));
                    double dAbs = Math.abs(dLog - dExp);
                    dLog = dExp;
                    d6 = dAbs;
                }
                return dLog;
            }
            d4 = d9;
            dLog = Math.log((-((d4 * real2) * real2)) / (d11 * real)) / d8;
            d5 = d4 * real2;
            if (Math.abs((Math.exp(real * dLog) * d11) + (Math.exp(real2 * dLog) * d5)) < 1.0E-4d) {
                return dLog;
            }
            d6 = Double.MAX_VALUE;
            i = 0;
            while (d6 > 0.001d) {
                i++;
                double d14 = real * dLog;
                double d15 = real2 * dLog;
                double dExp2 = dLog - ((((Math.exp(d14) * d10) + (Math.exp(d15) * d4)) + d7) / ((Math.exp(d14) * d11) + (Math.exp(d15) * d5)));
                double dAbs2 = Math.abs(dLog - dExp2);
                dLog = dExp2;
                d6 = dAbs2;
            }
            return dLog;
        }
        d4 = d9;
        d7 = -d7;
        d5 = d4 * real2;
        if (Math.abs((Math.exp(real * dLog) * d11) + (Math.exp(real2 * dLog) * d5)) < 1.0E-4d) {
            return dLog;
        }
        d6 = Double.MAX_VALUE;
        i = 0;
        while (d6 > 0.001d) {
            i++;
            double d16 = real * dLog;
            double d17 = real2 * dLog;
            double dExp3 = dLog - ((((Math.exp(d16) * d10) + (Math.exp(d17) * d4)) + d7) / ((Math.exp(d16) * d11) + (Math.exp(d17) * d5)));
            double dAbs3 = Math.abs(dLog - dExp3);
            dLog = dExp3;
            d6 = dAbs3;
        }
        return dLog;
    }

    private static final double estimateOverDamped$xInflection(double d, double d2, double d3, double d4, double d5) {
        return (d * Math.exp(d2 * d3)) + (d4 * Math.exp(d5 * d3));
    }

    private static final double estimateUnderDamped(ej2 ej2Var, double d, double d2, double d3) {
        double real = ej2Var.getReal();
        double imaginary = (d2 - (real * d)) / ej2Var.getImaginary();
        return Math.log(d3 / Math.sqrt((d * d) + (imaginary * imaginary))) / real;
    }

    private static final boolean isNotFinite(double d) {
        return !((Double.isInfinite(d) || Double.isNaN(d)) ? false : true);
    }

    private static final double iterateNewtonsMethod(double d, gm6<? super Double, Double> gm6Var, gm6<? super Double, Double> gm6Var2) {
        return d - (gm6Var.invoke(Double.valueOf(d)).doubleValue() / gm6Var2.invoke(Double.valueOf(d)).doubleValue());
    }

    @fpd({fpd.a.LIBRARY})
    public static final long estimateAnimationDurationMillis(double d, double d2, double d3, double d4, double d5) {
        double dSqrt = 2.0d * d2 * Math.sqrt(d);
        double d6 = (dSqrt * dSqrt) - (4.0d * d);
        double d7 = -dSqrt;
        ej2 ej2VarComplexSqrt = fj2.complexSqrt(d6);
        ej2VarComplexSqrt.a += d7;
        ej2VarComplexSqrt.a *= 0.5d;
        ej2VarComplexSqrt.b *= 0.5d;
        ej2 ej2VarComplexSqrt2 = fj2.complexSqrt(d6);
        double d8 = -1;
        ej2VarComplexSqrt2.a *= d8;
        ej2VarComplexSqrt2.b *= d8;
        ej2VarComplexSqrt2.a += d7;
        ej2VarComplexSqrt2.a *= 0.5d;
        ej2VarComplexSqrt2.b *= 0.5d;
        return estimateDurationInternal(ej2VarComplexSqrt, ej2VarComplexSqrt2, d2, d3, d4, d5);
    }

    @fpd({fpd.a.LIBRARY})
    public static final long estimateAnimationDurationMillis(double d, double d2, double d3, double d4, double d5, double d6) {
        double dSqrt = d2 / (Math.sqrt(d * d3) * 2.0d);
        double d7 = (d2 * d2) - ((4.0d * d3) * d);
        double d8 = 1.0d / (2.0d * d3);
        double d9 = -d2;
        ej2 ej2VarComplexSqrt = fj2.complexSqrt(d7);
        ej2VarComplexSqrt.a += d9;
        ej2VarComplexSqrt.a *= d8;
        ej2VarComplexSqrt.b *= d8;
        ej2 ej2VarComplexSqrt2 = fj2.complexSqrt(d7);
        double d10 = -1;
        ej2VarComplexSqrt2.a *= d10;
        ej2VarComplexSqrt2.b *= d10;
        ej2VarComplexSqrt2.a += d9;
        ej2VarComplexSqrt2.a *= d8;
        ej2VarComplexSqrt2.b *= d8;
        return estimateDurationInternal(ej2VarComplexSqrt, ej2VarComplexSqrt2, dSqrt, d4, d5, d6);
    }
}
