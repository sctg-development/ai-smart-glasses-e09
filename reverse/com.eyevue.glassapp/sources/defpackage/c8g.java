package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY})
public class c8g {
    public static final String a = "ThemeUtils";
    public static final ThreadLocal<TypedValue> b = new ThreadLocal<>();
    public static final int[] c = {-16842910};
    public static final int[] d = {R.attr.state_focused};
    public static final int[] e = {R.attr.state_activated};
    public static final int[] f = {16842919};
    public static final int[] g = {16842912};
    public static final int[] h = {R.attr.state_selected};
    public static final int[] i = {-16842919, -16842908};
    public static final int[] j = new int[0];
    public static final int[] k = new int[1];

    private c8g() {
    }

    public static int a(@kya Context context, int i2, float f2) {
        int themeAttrColor = getThemeAttrColor(context, i2);
        return za2.setAlphaComponent(themeAttrColor, Math.round(Color.alpha(themeAttrColor) * f2));
    }

    public static void checkAppCompatTheme(@kya View view, @kya Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(androidx.appcompat.R.styleable.AppCompatTheme);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(androidx.appcompat.R.styleable.AppCompatTheme_windowActionBar)) {
                Log.e(a, "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @kya
    public static ColorStateList createDisabledStateList(int i2, int i3) {
        return new ColorStateList(new int[][]{c, j}, new int[]{i3, i2});
    }

    public static int getDisabledThemeAttrColor(@kya Context context, int i2) {
        ColorStateList themeAttrColorStateList = getThemeAttrColorStateList(context, i2);
        if (themeAttrColorStateList != null && themeAttrColorStateList.isStateful()) {
            return themeAttrColorStateList.getColorForState(c, themeAttrColorStateList.getDefaultColor());
        }
        TypedValue typedValue = getTypedValue();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        return a(context, i2, typedValue.getFloat());
    }

    public static int getThemeAttrColor(@kya Context context, int i2) {
        int[] iArr = k;
        iArr[0] = i2;
        fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(context, (AttributeSet) null, iArr);
        try {
            return fdgVarObtainStyledAttributes.getColor(0, 0);
        } finally {
            fdgVarObtainStyledAttributes.recycle();
        }
    }

    @l1b
    public static ColorStateList getThemeAttrColorStateList(@kya Context context, int i2) {
        int[] iArr = k;
        iArr[0] = i2;
        fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(context, (AttributeSet) null, iArr);
        try {
            return fdgVarObtainStyledAttributes.getColorStateList(0);
        } finally {
            fdgVarObtainStyledAttributes.recycle();
        }
    }

    private static TypedValue getTypedValue() {
        ThreadLocal<TypedValue> threadLocal = b;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }
}
