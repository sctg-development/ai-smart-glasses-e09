package defpackage;

import java.util.HashMap;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class pm4 {
    public final Function<xm4, Double> a;
    public final Function<xm4, Double> b;
    public final Function<xm4, Double> c;
    public final Function<xm4, Double> d;
    public final Function<xm4, pm4> e;
    public final Function<xm4, Double> f;
    public final Function<xm4, Double> g;
    public final Function<xm4, keg> h;
    public final HashMap<xm4, t57> i = new HashMap<>();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[leg.values().length];
            a = iArr;
            try {
                iArr[leg.DARKER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[leg.LIGHTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[leg.NO_PREFERENCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public pm4(Function<xm4, Double> function, Function<xm4, Double> function2, Function<xm4, Double> function3, Function<xm4, Double> function4, Function<xm4, pm4> function5, Function<xm4, Double> function6, Function<xm4, Double> function7, Function<xm4, keg> function8) {
        this.a = function;
        this.b = function2;
        this.c = function3;
        this.d = function4;
        this.e = function5;
        this.f = function6;
        this.g = function7;
        this.h = function8;
    }

    public static double calculateDynamicTone(xm4 xm4Var, Function<xm4, Double> function, Function<pm4, Double> function2, BiFunction<Double, Double, Double> biFunction, Function<xm4, pm4> function3, Function<xm4, keg> function4, Function<Double, Double> function5, Function<Double, Double> function6) {
        double dDoubleValue = function.apply(xm4Var).doubleValue();
        pm4 pm4VarApply = function3 == null ? null : function3.apply(xm4Var);
        if (pm4VarApply == null) {
            return dDoubleValue;
        }
        double dRatioOfTones = hz2.ratioOfTones(dDoubleValue, pm4VarApply.c.apply(xm4Var).doubleValue());
        Double dApply = function2.apply(pm4VarApply);
        double dDoubleValue2 = dApply.doubleValue();
        double dDoubleValue3 = biFunction.apply(Double.valueOf(dRatioOfTones), dApply).doubleValue();
        double dRatioOfTones2 = hz2.ratioOfTones(dDoubleValue2, dDoubleValue3);
        double dDoubleValue4 = 1.0d;
        if (function5 != null && function5.apply(Double.valueOf(dRatioOfTones)) != null) {
            dDoubleValue4 = function5.apply(Double.valueOf(dRatioOfTones)).doubleValue();
        }
        double dClampDouble = iq9.clampDouble(dDoubleValue4, (function6 == null || function6.apply(Double.valueOf(dRatioOfTones)) == null) ? 21.0d : function6.apply(Double.valueOf(dRatioOfTones)).doubleValue(), dRatioOfTones2);
        if (dClampDouble != dRatioOfTones2) {
            dDoubleValue3 = contrastingTone(dDoubleValue2, dClampDouble);
        }
        Function<xm4, pm4> function7 = pm4VarApply.e;
        return t((function7 == null || function7.apply(xm4Var) == null) ? enableLightForeground(dDoubleValue3) : dDoubleValue3, dDoubleValue, xm4Var, function4, function2);
    }

    public static double contrastingTone(double d, double d2) {
        double dLighterUnsafe = hz2.lighterUnsafe(d, d2);
        double dDarkerUnsafe = hz2.darkerUnsafe(d, d2);
        double dRatioOfTones = hz2.ratioOfTones(dLighterUnsafe, d);
        double dRatioOfTones2 = hz2.ratioOfTones(dDarkerUnsafe, d);
        if (tonePrefersLightForeground(d)) {
            return (dRatioOfTones >= d2 || dRatioOfTones >= dRatioOfTones2 || ((Math.abs(dRatioOfTones - dRatioOfTones2) > 0.1d ? 1 : (Math.abs(dRatioOfTones - dRatioOfTones2) == 0.1d ? 0 : -1)) < 0 && (dRatioOfTones > d2 ? 1 : (dRatioOfTones == d2 ? 0 : -1)) < 0 && (dRatioOfTones2 > d2 ? 1 : (dRatioOfTones2 == d2 ? 0 : -1)) < 0)) ? dLighterUnsafe : dDarkerUnsafe;
        }
        return (dRatioOfTones2 >= d2 || dRatioOfTones2 >= dRatioOfTones) ? dDarkerUnsafe : dLighterUnsafe;
    }

    public static double enableLightForeground(double d) {
        if (!tonePrefersLightForeground(d) || toneAllowsLightForeground(d)) {
            return d;
        }
        return 49.0d;
    }

    public static pm4 fromArgb(int i) {
        final t57 t57VarFromInt = t57.fromInt(i);
        final jeg jegVarFromInt = jeg.fromInt(i);
        return fromPalette(new Function() { // from class: zl4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return pm4.lambda$fromArgb$0(jegVarFromInt, (xm4) obj);
            }
        }, new Function() { // from class: am4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return pm4.lambda$fromArgb$1(t57VarFromInt, (xm4) obj);
            }
        });
    }

    public static pm4 fromPalette(Function<xm4, jeg> function, Function<xm4, Double> function2) {
        return fromPalette(function, function2, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ jeg lambda$fromArgb$0(jeg jegVar, xm4 xm4Var) {
        return jegVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$fromArgb$1(t57 t57Var, xm4 xm4Var) {
        return Double.valueOf(t57Var.getTone());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ jeg lambda$fromArgb$2(int i, xm4 xm4Var) {
        return jeg.fromInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ jeg lambda$fromArgb$3(int i, xm4 xm4Var) {
        return jeg.fromInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ jeg lambda$fromArgb$4(int i, xm4 xm4Var) {
        return jeg.fromInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$fromPalette$5(Function function, xm4 xm4Var) {
        return Double.valueOf(((jeg) function.apply(xm4Var)).getHue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$fromPalette$6(Function function, xm4 xm4Var) {
        return Double.valueOf(((jeg) function.apply(xm4Var)).getChroma());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$fromPalette$7(Function function, Function function2, Function function3, xm4 xm4Var) {
        return Double.valueOf(toneMinContrastDefault(function, function2, xm4Var, function3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$fromPalette$8(Function function, Function function2, Function function3, xm4 xm4Var) {
        return Double.valueOf(toneMaxContrastDefault(function, function2, xm4Var, function3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$getTone$10(double d, Double d2, Double d3) {
        return Double.valueOf(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ pm4 lambda$getTone$11(pm4 pm4Var, xm4 xm4Var) {
        return pm4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$getTone$12(double d, Double d2) {
        return Double.valueOf(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$getTone$13(double d, Double d2) {
        return Double.valueOf(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$getTone$9(xm4 xm4Var, pm4 pm4Var) {
        return Double.valueOf(pm4Var.getTone(xm4Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$toneMaxContrastDefault$17(xm4 xm4Var, pm4 pm4Var) {
        return pm4Var.g.apply(xm4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$toneMaxContrastDefault$18(Function function, xm4 xm4Var, Double d, Double d2) {
        return (function == null || function.apply(xm4Var) == null || ((pm4) function.apply(xm4Var)).e == null || ((pm4) function.apply(xm4Var)).e.apply(xm4Var) == null) ? Double.valueOf(contrastingTone(d2.doubleValue(), Math.max(7.0d, d.doubleValue()))) : Double.valueOf(contrastingTone(d2.doubleValue(), 7.0d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$toneMinContrastDefault$14(xm4 xm4Var, pm4 pm4Var) {
        return pm4Var.f.apply(xm4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$toneMinContrastDefault$15(Function function, xm4 xm4Var, Function function2, Double d, Double d2) {
        double dDoubleValue = ((Double) function.apply(xm4Var)).doubleValue();
        if (d.doubleValue() >= 7.0d) {
            dDoubleValue = contrastingTone(d2.doubleValue(), 4.5d);
        } else if (d.doubleValue() >= 3.0d) {
            dDoubleValue = contrastingTone(d2.doubleValue(), 3.0d);
        } else if (function2 != null && function2.apply(xm4Var) != null && ((pm4) function2.apply(xm4Var)).e != null && ((pm4) function2.apply(xm4Var)).e.apply(xm4Var) != null) {
            dDoubleValue = contrastingTone(d2.doubleValue(), d.doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$toneMinContrastDefault$16(Double d) {
        return d;
    }

    public static double t(double d, double d2, xm4 xm4Var, Function<xm4, keg> function, Function<pm4, Double> function2) {
        keg kegVarApply = function == null ? null : function.apply(xm4Var);
        if (kegVarApply == null) {
            return d;
        }
        double d3 = kegVarApply.a;
        double dDoubleValue = function2.apply(kegVarApply.b).doubleValue();
        double dAbs = Math.abs(d - dDoubleValue);
        if (dAbs >= d3) {
            return d;
        }
        int i = a.a[kegVarApply.c.ordinal()];
        if (i == 1) {
            return iq9.clampDouble(0.0d, 100.0d, dDoubleValue + d3);
        }
        if (i == 2) {
            return iq9.clampDouble(0.0d, 100.0d, dDoubleValue - d3);
        }
        if (i != 3) {
            return d;
        }
        boolean z = d2 > kegVarApply.b.c.apply(xm4Var).doubleValue();
        double dAbs2 = Math.abs(dAbs - d3);
        return (!z ? d < dAbs2 : d + dAbs2 <= 100.0d) ? d - dAbs2 : d + dAbs2;
    }

    public static boolean toneAllowsLightForeground(double d) {
        return Math.round(d) <= 49;
    }

    public static double toneMaxContrastDefault(Function<xm4, Double> function, final Function<xm4, pm4> function2, final xm4 xm4Var, Function<xm4, keg> function3) {
        return calculateDynamicTone(xm4Var, function, new Function() { // from class: bm4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return pm4.lambda$toneMaxContrastDefault$17(xm4Var, (pm4) obj);
            }
        }, new BiFunction() { // from class: cm4
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return pm4.lambda$toneMaxContrastDefault$18(function2, xm4Var, (Double) obj, (Double) obj2);
            }
        }, function2, function3, null, null);
    }

    public static double toneMinContrastDefault(final Function<xm4, Double> function, final Function<xm4, pm4> function2, final xm4 xm4Var, Function<xm4, keg> function3) {
        return calculateDynamicTone(xm4Var, function, new Function() { // from class: dm4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return pm4.lambda$toneMinContrastDefault$14(xm4Var, (pm4) obj);
            }
        }, new BiFunction() { // from class: em4
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return pm4.lambda$toneMinContrastDefault$15(function, xm4Var, function2, (Double) obj, (Double) obj2);
            }
        }, function2, function3, null, new Function() { // from class: fm4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return pm4.lambda$toneMinContrastDefault$16((Double) obj);
            }
        });
    }

    public static boolean tonePrefersLightForeground(double d) {
        return Math.round(d) <= 60;
    }

    public int getArgb(xm4 xm4Var) {
        int i = getHct(xm4Var).toInt();
        Function<xm4, Double> function = this.d;
        if (function == null) {
            return i;
        }
        return (iq9.clampInt(0, 255, (int) Math.round(function.apply(xm4Var).doubleValue() * 255.0d)) << 24) | (i & 16777215);
    }

    public t57 getHct(xm4 xm4Var) {
        t57 t57Var = this.i.get(xm4Var);
        if (t57Var != null) {
            return t57Var;
        }
        t57 t57VarFrom = t57.from(this.a.apply(xm4Var).doubleValue(), this.b.apply(xm4Var).doubleValue(), getTone(xm4Var));
        if (this.i.size() > 4) {
            this.i.clear();
        }
        this.i.put(xm4Var, t57VarFrom);
        return t57VarFrom;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c9 A[PHI: r11
      0x00c9: PHI (r11v1 double) = (r11v0 double), (r11v4 double) binds: [B:19:0x0055, B:33:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    public double getTone(final xm4 xm4Var) {
        final double dRatioOfTones;
        final double dDoubleValue = this.c.apply(xm4Var).doubleValue();
        double d = xm4Var.e;
        boolean z = false;
        boolean z2 = d < 0.0d;
        if (d != 0.0d) {
            double dDoubleValue2 = this.c.apply(xm4Var).doubleValue();
            dDoubleValue = dDoubleValue2 + (((z2 ? this.f : this.g).apply(xm4Var).doubleValue() - dDoubleValue2) * Math.abs(xm4Var.e));
        }
        Function<xm4, pm4> function = this.e;
        final pm4 pm4VarApply = function == null ? null : function.apply(xm4Var);
        final double dMin = 1.0d;
        if (pm4VarApply == null) {
            dRatioOfTones = 21.0d;
        } else {
            Function<xm4, pm4> function2 = pm4VarApply.e;
            if (function2 != null && function2.apply(xm4Var) != null) {
                z = true;
            }
            dRatioOfTones = hz2.ratioOfTones(this.c.apply(xm4Var).doubleValue(), pm4VarApply.c.apply(xm4Var).doubleValue());
            if (z2) {
                double dRatioOfTones2 = hz2.ratioOfTones(this.f.apply(xm4Var).doubleValue(), pm4VarApply.f.apply(xm4Var).doubleValue());
                if (z) {
                    dMin = dRatioOfTones2;
                }
            } else {
                double dRatioOfTones3 = hz2.ratioOfTones(this.g.apply(xm4Var).doubleValue(), pm4VarApply.g.apply(xm4Var).doubleValue());
                dMin = z ? Math.min(dRatioOfTones3, dRatioOfTones) : 1.0d;
                if (z) {
                    dRatioOfTones = Math.max(dRatioOfTones3, dRatioOfTones);
                } else {
                    dRatioOfTones = 21.0d;
                }
            }
        }
        return calculateDynamicTone(xm4Var, this.c, new Function() { // from class: hm4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return pm4.lambda$getTone$9(xm4Var, (pm4) obj);
            }
        }, new BiFunction() { // from class: im4
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return pm4.lambda$getTone$10(dDoubleValue, (Double) obj, (Double) obj2);
            }
        }, new Function() { // from class: jm4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return pm4.lambda$getTone$11(this.a, (xm4) obj);
            }
        }, this.h, new Function() { // from class: km4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return pm4.lambda$getTone$12(dMin, (Double) obj);
            }
        }, new Function() { // from class: lm4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return pm4.lambda$getTone$13(dRatioOfTones, (Double) obj);
            }
        });
    }

    public static pm4 fromPalette(Function<xm4, jeg> function, Function<xm4, Double> function2, Function<xm4, pm4> function3) {
        return fromPalette(function, function2, function3, null);
    }

    public static pm4 fromPalette(final Function<xm4, jeg> function, final Function<xm4, Double> function2, final Function<xm4, pm4> function3, final Function<xm4, keg> function4) {
        return new pm4(new Function() { // from class: nm4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return pm4.lambda$fromPalette$5(function, (xm4) obj);
            }
        }, new Function() { // from class: om4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return pm4.lambda$fromPalette$6(function, (xm4) obj);
            }
        }, function2, null, function3, new Function() { // from class: xl4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return pm4.lambda$fromPalette$7(function2, function3, function4, (xm4) obj);
            }
        }, new Function() { // from class: yl4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return pm4.lambda$fromPalette$8(function2, function3, function4, (xm4) obj);
            }
        }, function4);
    }

    public static pm4 fromArgb(final int i, Function<xm4, Double> function) {
        return fromPalette(new Function() { // from class: gm4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return pm4.lambda$fromArgb$2(i, (xm4) obj);
            }
        }, function);
    }

    public static pm4 fromArgb(final int i, Function<xm4, Double> function, Function<xm4, pm4> function2) {
        return fromPalette(new Function() { // from class: wl4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return pm4.lambda$fromArgb$3(i, (xm4) obj);
            }
        }, function, function2);
    }

    public static pm4 fromArgb(final int i, Function<xm4, Double> function, Function<xm4, pm4> function2, Function<xm4, keg> function3) {
        return fromPalette(new Function() { // from class: mm4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return pm4.lambda$fromArgb$4(i, (xm4) obj);
            }
        }, function, function2, function3);
    }
}
