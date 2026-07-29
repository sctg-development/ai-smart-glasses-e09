package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class qp9 {
    public static final float a = 1.3f;
    public static final float b = 2.0f;

    private qp9() {
    }

    @rnf
    public static int a(@kya TypedArray typedArray, @rnf int i, @rnf int i2) {
        return typedArray.hasValue(i) ? i : i2;
    }

    @l1b
    public static ColorStateList getColorStateList(@kya Context context, @kya TypedArray typedArray, @rnf int i) {
        int resourceId;
        ColorStateList colorStateList;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateList = r20.getColorStateList(context, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateList;
    }

    private static int getComplexUnit(TypedValue typedValue) {
        return typedValue.getComplexUnit();
    }

    public static int getDimensionPixelSize(@kya Context context, @kya TypedArray typedArray, @rnf int i, int i2) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i, i2);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i2);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    @l1b
    public static Drawable getDrawable(@kya Context context, @kya TypedArray typedArray, @rnf int i) {
        int resourceId;
        Drawable drawable;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (drawable = r20.getDrawable(context, resourceId)) == null) ? typedArray.getDrawable(i) : drawable;
    }

    @l1b
    public static g1g getTextAppearance(@kya Context context, @kya TypedArray typedArray, @rnf int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return new g1g(context, resourceId);
    }

    public static int getUnscaledTextSize(@kya Context context, @qnf int i, int i2) {
        if (i == 0) {
            return i2;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, R.styleable.TextAppearance);
        TypedValue typedValue = new TypedValue();
        boolean value = typedArrayObtainStyledAttributes.getValue(R.styleable.TextAppearance_android_textSize, typedValue);
        typedArrayObtainStyledAttributes.recycle();
        if (value) {
            return getComplexUnit(typedValue) == 2 ? Math.round(TypedValue.complexToFloat(typedValue.data) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
        }
        return i2;
    }

    public static boolean isFontScaleAtLeast1_3(@kya Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static boolean isFontScaleAtLeast2_0(@kya Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }

    @l1b
    public static ColorStateList getColorStateList(@kya Context context, @kya fdg fdgVar, @rnf int i) {
        int resourceId;
        ColorStateList colorStateList;
        return (!fdgVar.hasValue(i) || (resourceId = fdgVar.getResourceId(i, 0)) == 0 || (colorStateList = r20.getColorStateList(context, resourceId)) == null) ? fdgVar.getColorStateList(i) : colorStateList;
    }
}
