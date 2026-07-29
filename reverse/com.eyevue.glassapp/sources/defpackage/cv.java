package defpackage;

import android.graphics.BitmapShader;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidShader.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidShader.android.kt\nandroidx/compose/ui/graphics/AndroidShader_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,206:1\n69#2,6:207\n*S KotlinDebug\n*F\n+ 1 AndroidShader.android.kt\nandroidx/compose/ui/graphics/AndroidShader_androidKt\n*L\n141#1:207,6\n*E\n"})
public final class cv {
    @dza
    /* JADX INFO: renamed from: ActualImageShader-F49vj9s, reason: not valid java name */
    public static final Shader m1103ActualImageShaderF49vj9s(@dza uf7 uf7Var, int i, int i2) {
        return new BitmapShader(bt.asAndroidBitmap(uf7Var), pv.m3880toAndroidTileMode0vamqd0(i), pv.m3880toAndroidTileMode0vamqd0(i2));
    }

    @dza
    /* JADX INFO: renamed from: ActualLinearGradientShader-VjE6UOU, reason: not valid java name */
    public static final Shader m1104ActualLinearGradientShaderVjE6UOU(long j, long j2, @dza List<e92> list, @k1b List<Float> list2, int i) {
        validateColorStops(list, list2);
        int iCountTransparentColors = countTransparentColors(list);
        return new LinearGradient(kib.m2899getXimpl(j), kib.m2900getYimpl(j), kib.m2899getXimpl(j2), kib.m2900getYimpl(j2), makeTransparentColors(list, iCountTransparentColors), makeTransparentStops(list2, list, iCountTransparentColors), pv.m3880toAndroidTileMode0vamqd0(i));
    }

    @dza
    /* JADX INFO: renamed from: ActualRadialGradientShader-8uybcMk, reason: not valid java name */
    public static final Shader m1105ActualRadialGradientShader8uybcMk(long j, float f, @dza List<e92> list, @k1b List<Float> list2, int i) {
        validateColorStops(list, list2);
        int iCountTransparentColors = countTransparentColors(list);
        return new RadialGradient(kib.m2899getXimpl(j), kib.m2900getYimpl(j), f, makeTransparentColors(list, iCountTransparentColors), makeTransparentStops(list2, list, iCountTransparentColors), pv.m3880toAndroidTileMode0vamqd0(i));
    }

    @dza
    /* JADX INFO: renamed from: ActualSweepGradientShader-9KIMszo, reason: not valid java name */
    public static final Shader m1106ActualSweepGradientShader9KIMszo(long j, @dza List<e92> list, @k1b List<Float> list2) {
        validateColorStops(list, list2);
        int iCountTransparentColors = countTransparentColors(list);
        return new SweepGradient(kib.m2899getXimpl(j), kib.m2900getYimpl(j), makeTransparentColors(list, iCountTransparentColors), makeTransparentStops(list2, list, iCountTransparentColors));
    }

    @mkh
    public static final int countTransparentColors(@dza List<e92> list) {
        return 0;
    }

    @dza
    @mkh
    public static final int[] makeTransparentColors(@dza List<e92> list, int i) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = p92.m3839toArgb8_81llA(list.get(i2).m1594unboximpl());
        }
        return iArr;
    }

    @k1b
    @mkh
    public static final float[] makeTransparentStops(@k1b List<Float> list, @dza List<e92> list2, int i) {
        if (i == 0) {
            if (list != null) {
                return d92.toFloatArray(list);
            }
            return null;
        }
        float[] fArr = new float[list2.size() + i];
        fArr[0] = list != null ? list.get(0).floatValue() : 0.0f;
        int lastIndex = t82.getLastIndex(list2);
        int i2 = 1;
        for (int i3 = 1; i3 < lastIndex; i3++) {
            long jM1594unboximpl = list2.get(i3).m1594unboximpl();
            float fFloatValue = list != null ? list.get(i3).floatValue() : i3 / t82.getLastIndex(list2);
            int i4 = i2 + 1;
            fArr[i2] = fFloatValue;
            if (e92.m1586getAlphaimpl(jM1594unboximpl) == 0.0f) {
                i2 += 2;
                fArr[i4] = fFloatValue;
            } else {
                i2 = i4;
            }
        }
        fArr[i2] = list != null ? list.get(t82.getLastIndex(list2)).floatValue() : 1.0f;
        return fArr;
    }

    private static final void validateColorStops(List<e92> list, List<Float> list2) {
        if (list2 == null) {
            if (list.size() < 2) {
                throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else if (list.size() != list2.size()) {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
    }
}
