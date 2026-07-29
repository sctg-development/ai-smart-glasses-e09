package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
public class ej9 {
    public static final float a = 1.0f;
    public static final float b = 0.54f;
    public static final float c = 0.38f;
    public static final float d = 0.32f;
    public static final float e = 0.12f;
    public static final int f = 40;
    public static final int g = 100;
    public static final int h = 90;
    public static final int i = 10;
    public static final int j = 80;
    public static final int k = 20;
    public static final int l = 30;
    public static final int m = 90;

    private ej9() {
    }

    @m92
    public static int compositeARGBWithAlpha(@m92 int i2, @nu7(from = 0, to = n5e.d) int i3) {
        return za2.setAlphaComponent(i2, (Color.alpha(i2) * i3) / 255);
    }

    @m92
    public static int getColor(@kya View view, @qb0 int i2) {
        return resolveColor(view.getContext(), xi9.resolveTypedValueOrThrow(view, i2));
    }

    @m92
    private static int getColorRole(@m92 int i2, @nu7(from = 0, to = 100) int i3) {
        t57 t57VarFromInt = t57.fromInt(i2);
        t57VarFromInt.setTone(i3);
        return t57VarFromInt.toInt();
    }

    @kya
    public static ma2 getColorRoles(@kya Context context, @m92 int i2) {
        return getColorRoles(i2, xi9.resolveBoolean(context, R.attr.isLightTheme, true));
    }

    @kya
    public static ColorStateList getColorStateList(@kya Context context, @qb0 int i2, @kya ColorStateList colorStateList) {
        TypedValue typedValueResolve = xi9.resolve(context, i2);
        ColorStateList colorStateListResolveColorStateList = typedValueResolve != null ? resolveColorStateList(context, typedValueResolve) : null;
        return colorStateListResolveColorStateList == null ? colorStateList : colorStateListResolveColorStateList;
    }

    @l1b
    public static ColorStateList getColorStateListOrNull(@kya Context context, @qb0 int i2) {
        TypedValue typedValueResolve = xi9.resolve(context, i2);
        if (typedValueResolve == null) {
            return null;
        }
        int i3 = typedValueResolve.resourceId;
        if (i3 != 0) {
            return gx2.getColorStateList(context, i3);
        }
        int i4 = typedValueResolve.data;
        if (i4 != 0) {
            return ColorStateList.valueOf(i4);
        }
        return null;
    }

    @m92
    public static int harmonize(@m92 int i2, @m92 int i3) {
        return t31.harmonize(i2, i3);
    }

    @m92
    public static int harmonizeWithPrimary(@kya Context context, @m92 int i2) {
        return harmonize(i2, getColor(context, R.attr.colorPrimary, ej9.class.getCanonicalName()));
    }

    public static boolean isColorLight(@m92 int i2) {
        return i2 != 0 && za2.calculateLuminance(i2) > 0.5d;
    }

    @m92
    public static int layer(@kya View view, @qb0 int i2, @qb0 int i3) {
        return layer(view, i2, i3, 1.0f);
    }

    private static int resolveColor(@kya Context context, @kya TypedValue typedValue) {
        int i2 = typedValue.resourceId;
        return i2 != 0 ? gx2.getColor(context, i2) : typedValue.data;
    }

    private static ColorStateList resolveColorStateList(@kya Context context, @kya TypedValue typedValue) {
        int i2 = typedValue.resourceId;
        return i2 != 0 ? gx2.getColorStateList(context, i2) : ColorStateList.valueOf(typedValue.data);
    }

    @m92
    public static int layer(@kya View view, @qb0 int i2, @qb0 int i3, @it5(from = 0.0d, to = 1.0d) float f2) {
        return layer(getColor(view, i2), getColor(view, i3), f2);
    }

    @m92
    public static int getColor(Context context, @qb0 int i2, String str) {
        return resolveColor(context, xi9.resolveTypedValueOrThrow(context, i2, str));
    }

    @kya
    public static ma2 getColorRoles(@m92 int i2, boolean z) {
        if (z) {
            return new ma2(getColorRole(i2, 40), getColorRole(i2, 100), getColorRole(i2, 90), getColorRole(i2, 10));
        }
        return new ma2(getColorRole(i2, 80), getColorRole(i2, 20), getColorRole(i2, 30), getColorRole(i2, 90));
    }

    @m92
    public static int layer(@m92 int i2, @m92 int i3, @it5(from = 0.0d, to = 1.0d) float f2) {
        return layer(i2, za2.setAlphaComponent(i3, Math.round(Color.alpha(i3) * f2)));
    }

    @m92
    public static int getColor(@kya View view, @qb0 int i2, @m92 int i3) {
        return getColor(view.getContext(), i2, i3);
    }

    @m92
    public static int getColor(@kya Context context, @qb0 int i2, @m92 int i3) {
        TypedValue typedValueResolve = xi9.resolve(context, i2);
        return typedValueResolve != null ? resolveColor(context, typedValueResolve) : i3;
    }

    @m92
    public static int layer(@m92 int i2, @m92 int i3) {
        return za2.compositeColors(i3, i2);
    }
}
