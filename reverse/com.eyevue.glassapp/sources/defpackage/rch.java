package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nVelocityTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VelocityTracker.kt\nandroidx/compose/ui/input/pointer/util/VelocityTrackerKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,734:1\n696#1:747\n703#1,2:748\n699#1,6:750\n696#1:756\n696#1:757\n691#1:758\n677#1:760\n677#1:761\n33#2,6:735\n33#2,6:741\n78#3:759\n*S KotlinDebug\n*F\n+ 1 VelocityTracker.kt\nandroidx/compose/ui/input/pointer/util/VelocityTrackerKt\n*L\n498#1:747\n500#1:748,2\n502#1:750,6\n509#1:756\n511#1:757\n524#1:758\n661#1:760\n667#1:761\n396#1:735,6\n432#1:741,6\n524#1:759\n*E\n"})
public final class rch {
    public static final int a = 40;
    public static final int b = 20;
    public static final int c = 100;
    public static final float d = 1.0f;
    public static boolean e = true;
    public static boolean f;

    private static final float[][] Matrix(int i, int i2) {
        float[][] fArr = new float[i][];
        for (int i3 = 0; i3 < i; i3++) {
            fArr[i3] = new float[i2];
        }
        return fArr;
    }

    public static final void addPointerInputChange(@dza och ochVar, @dza okc okcVar) {
        if (e) {
            addPointerInputChangeWithFix(ochVar, okcVar);
        } else {
            addPointerInputChangeLegacy(ochVar, okcVar);
        }
    }

    private static final void addPointerInputChangeLegacy(och ochVar, okc okcVar) {
        if (bkc.changedToDownIgnoreConsumed(okcVar)) {
            ochVar.m3569setCurrentPointerPositionAccumulatork4lQ0M$ui_release(okcVar.m3606getPositionF1C5BW0());
            ochVar.resetTracking();
        }
        long jM3607getPreviousPositionF1C5BW0 = okcVar.m3607getPreviousPositionF1C5BW0();
        List<p77> historical = okcVar.getHistorical();
        int size = historical.size();
        int i = 0;
        while (i < size) {
            p77 p77Var = historical.get(i);
            long jM2903minusMKHz9U = kib.m2903minusMKHz9U(p77Var.m3826getPositionF1C5BW0(), jM3607getPreviousPositionF1C5BW0);
            long jM3826getPositionF1C5BW0 = p77Var.m3826getPositionF1C5BW0();
            ochVar.m3569setCurrentPointerPositionAccumulatork4lQ0M$ui_release(kib.m2904plusMKHz9U(ochVar.m3568getCurrentPointerPositionAccumulatorF1C5BW0$ui_release(), jM2903minusMKHz9U));
            ochVar.m3565addPositionUv8p0NA(p77Var.getUptimeMillis(), ochVar.m3568getCurrentPointerPositionAccumulatorF1C5BW0$ui_release());
            i++;
            jM3607getPreviousPositionF1C5BW0 = jM3826getPositionF1C5BW0;
        }
        ochVar.m3569setCurrentPointerPositionAccumulatork4lQ0M$ui_release(kib.m2904plusMKHz9U(ochVar.m3568getCurrentPointerPositionAccumulatorF1C5BW0$ui_release(), kib.m2903minusMKHz9U(okcVar.m3606getPositionF1C5BW0(), jM3607getPreviousPositionF1C5BW0)));
        ochVar.m3565addPositionUv8p0NA(okcVar.getUptimeMillis(), ochVar.m3568getCurrentPointerPositionAccumulatorF1C5BW0$ui_release());
    }

    private static final void addPointerInputChangeWithFix(och ochVar, okc okcVar) {
        if (bkc.changedToDownIgnoreConsumed(okcVar)) {
            ochVar.resetTracking();
        }
        if (!bkc.changedToUpIgnoreConsumed(okcVar)) {
            List<p77> historical = okcVar.getHistorical();
            int size = historical.size();
            for (int i = 0; i < size; i++) {
                p77 p77Var = historical.get(i);
                ochVar.m3565addPositionUv8p0NA(p77Var.getUptimeMillis(), p77Var.m3825getOriginalEventPositionF1C5BW0$ui_release());
            }
            ochVar.m3565addPositionUv8p0NA(okcVar.getUptimeMillis(), okcVar.m3605getOriginalEventPositionF1C5BW0$ui_release());
        }
        if (bkc.changedToUpIgnoreConsumed(okcVar) && okcVar.getUptimeMillis() - ochVar.getLastMoveEventTimeStamp$ui_release() > 40) {
            ochVar.resetTracking();
        }
        ochVar.setLastMoveEventTimeStamp$ui_release(okcVar.getUptimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float calculateImpulseVelocity(float[] fArr, float[] fArr2, int i, boolean z) {
        int i2 = i - 1;
        float f2 = fArr2[i2];
        float fSignum = 0.0f;
        int i3 = i2;
        while (i3 > 0) {
            int i4 = i3 - 1;
            float f3 = fArr2[i4];
            if (f2 != f3) {
                float f4 = (z ? -fArr[i4] : fArr[i3] - fArr[i4]) / (f2 - f3);
                fSignum += (f4 - (Math.signum(fSignum) * ((float) Math.sqrt(2 * Math.abs(fSignum))))) * Math.abs(f4);
                if (i3 == i2) {
                    fSignum *= 0.5f;
                }
            }
            i3--;
            f2 = f3;
        }
        return Math.signum(fSignum) * ((float) Math.sqrt(2 * Math.abs(fSignum)));
    }

    private static final float dot(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f2 = 0.0f;
        for (int i = 0; i < length; i++) {
            f2 += fArr[i] * fArr2[i];
        }
        return f2;
    }

    private static final float get(float[][] fArr, int i, int i2) {
        return fArr[i][i2];
    }

    @o55
    public static final boolean getVelocityTrackerAddPointsFix() {
        return e;
    }

    @o55
    public static /* synthetic */ void getVelocityTrackerAddPointsFix$annotations() {
    }

    @o55
    public static final boolean getVelocityTrackerStrategyUseImpulse() {
        return f;
    }

    @o55
    public static /* synthetic */ void getVelocityTrackerStrategyUseImpulse$annotations() {
    }

    private static final float kineticEnergyToVelocity(float f2) {
        return Math.signum(f2) * ((float) Math.sqrt(2 * Math.abs(f2)));
    }

    private static final float norm(float[] fArr) {
        return (float) Math.sqrt(dot(fArr, fArr));
    }

    @dza
    public static final float[] polyFitLeastSquares(@dza float[] fArr, @dza float[] fArr2, int i, int i2, @dza float[] fArr3) {
        int i3 = i2;
        if (i3 < 1) {
            op7.throwIllegalArgumentException("The degree must be at positive integer");
        }
        if (i == 0) {
            op7.throwIllegalArgumentException("At least one point must be provided");
        }
        if (i3 >= i) {
            i3 = i - 1;
        }
        int i4 = i3 + 1;
        float[][] fArr4 = new float[i4][];
        for (int i5 = 0; i5 < i4; i5++) {
            fArr4[i5] = new float[i];
        }
        for (int i6 = 0; i6 < i; i6++) {
            fArr4[0][i6] = 1.0f;
            for (int i7 = 1; i7 < i4; i7++) {
                fArr4[i7][i6] = fArr4[i7 - 1][i6] * fArr[i6];
            }
        }
        float[][] fArr5 = new float[i4][];
        for (int i8 = 0; i8 < i4; i8++) {
            fArr5[i8] = new float[i];
        }
        float[][] fArr6 = new float[i4][];
        for (int i9 = 0; i9 < i4; i9++) {
            fArr6[i9] = new float[i4];
        }
        int i10 = 0;
        while (i10 < i4) {
            float[] fArr7 = fArr5[i10];
            q70.copyInto(fArr4[i10], fArr7, 0, 0, i);
            for (int i11 = 0; i11 < i10; i11++) {
                float[] fArr8 = fArr5[i11];
                float fDot = dot(fArr7, fArr8);
                for (int i12 = 0; i12 < i; i12++) {
                    fArr7[i12] = fArr7[i12] - (fArr8[i12] * fDot);
                }
            }
            float fSqrt = (float) Math.sqrt(dot(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f2 = 1.0f / fSqrt;
            for (int i13 = 0; i13 < i; i13++) {
                fArr7[i13] = fArr7[i13] * f2;
            }
            float[] fArr9 = fArr6[i10];
            int i14 = 0;
            while (i14 < i4) {
                fArr9[i14] = i14 < i10 ? 0.0f : dot(fArr7, fArr4[i14]);
                i14++;
            }
            i10++;
        }
        for (int i15 = i3; -1 < i15; i15--) {
            float fDot2 = dot(fArr5[i15], fArr2);
            float[] fArr10 = fArr6[i15];
            int i16 = i15 + 1;
            if (i16 <= i3) {
                int i17 = i3;
                while (true) {
                    fDot2 -= fArr10[i17] * fArr3[i17];
                    if (i17 != i16) {
                        i17--;
                    }
                }
            }
            fArr3[i15] = fDot2 / fArr10[i15];
        }
        return fArr3;
    }

    public static /* synthetic */ float[] polyFitLeastSquares$default(float[] fArr, float[] fArr2, int i, int i2, float[] fArr3, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            fArr3 = new float[y6d.coerceAtLeast(i2 + 1, 0)];
        }
        return polyFitLeastSquares(fArr, fArr2, i, i2, fArr3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void set(cg3[] cg3VarArr, int i, long j, float f2) {
        cg3 cg3Var = cg3VarArr[i];
        if (cg3Var == null) {
            cg3VarArr[i] = new cg3(j, f2);
        } else {
            cg3Var.setTime(j);
            cg3Var.setDataPoint(f2);
        }
    }

    @o55
    public static final void setVelocityTrackerAddPointsFix(boolean z) {
        e = z;
    }

    @o55
    public static final void setVelocityTrackerStrategyUseImpulse(boolean z) {
        f = z;
    }

    private static final void set(float[][] fArr, int i, int i2, float f2) {
        fArr[i][i2] = f2;
    }
}
