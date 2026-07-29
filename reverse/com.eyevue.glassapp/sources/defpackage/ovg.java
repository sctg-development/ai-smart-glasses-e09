package defpackage;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class ovg {
    private static final void checkAttribute(TypedArray typedArray, @rnf int i) {
        if (!typedArray.hasValue(i)) {
            throw new IllegalArgumentException("Attribute not defined in set.");
        }
    }

    public static final boolean getBooleanOrThrow(@dza TypedArray typedArray, @rnf int i) {
        checkAttribute(typedArray, i);
        return typedArray.getBoolean(i, false);
    }

    @m92
    public static final int getColorOrThrow(@dza TypedArray typedArray, @rnf int i) {
        checkAttribute(typedArray, i);
        return typedArray.getColor(i, 0);
    }

    @dza
    public static final ColorStateList getColorStateListOrThrow(@dza TypedArray typedArray, @rnf int i) {
        checkAttribute(typedArray, i);
        ColorStateList colorStateList = typedArray.getColorStateList(i);
        if (colorStateList != null) {
            return colorStateList;
        }
        throw new IllegalStateException("Attribute value was not a color or color state list.");
    }

    public static final float getDimensionOrThrow(@dza TypedArray typedArray, @rnf int i) {
        checkAttribute(typedArray, i);
        return typedArray.getDimension(i, 0.0f);
    }

    @a64
    public static final int getDimensionPixelOffsetOrThrow(@dza TypedArray typedArray, @rnf int i) {
        checkAttribute(typedArray, i);
        return typedArray.getDimensionPixelOffset(i, 0);
    }

    @a64
    public static final int getDimensionPixelSizeOrThrow(@dza TypedArray typedArray, @rnf int i) {
        checkAttribute(typedArray, i);
        return typedArray.getDimensionPixelSize(i, 0);
    }

    @dza
    public static final Drawable getDrawableOrThrow(@dza TypedArray typedArray, @rnf int i) {
        checkAttribute(typedArray, i);
        Drawable drawable = typedArray.getDrawable(i);
        t08.checkNotNull(drawable);
        return drawable;
    }

    public static final float getFloatOrThrow(@dza TypedArray typedArray, @rnf int i) {
        checkAttribute(typedArray, i);
        return typedArray.getFloat(i, 0.0f);
    }

    @smd(26)
    @dza
    public static final Typeface getFontOrThrow(@dza TypedArray typedArray, @rnf int i) {
        checkAttribute(typedArray, i);
        return nvg.getFont(typedArray, i);
    }

    public static final int getIntOrThrow(@dza TypedArray typedArray, @rnf int i) {
        checkAttribute(typedArray, i);
        return typedArray.getInt(i, 0);
    }

    public static final int getIntegerOrThrow(@dza TypedArray typedArray, @rnf int i) {
        checkAttribute(typedArray, i);
        return typedArray.getInteger(i, 0);
    }

    @b00
    public static final int getResourceIdOrThrow(@dza TypedArray typedArray, @rnf int i) {
        checkAttribute(typedArray, i);
        return typedArray.getResourceId(i, 0);
    }

    @dza
    public static final String getStringOrThrow(@dza TypedArray typedArray, @rnf int i) {
        checkAttribute(typedArray, i);
        String string = typedArray.getString(i);
        if (string != null) {
            return string;
        }
        throw new IllegalStateException("Attribute value could not be coerced to String.");
    }

    @dza
    public static final CharSequence[] getTextArrayOrThrow(@dza TypedArray typedArray, @rnf int i) {
        checkAttribute(typedArray, i);
        return typedArray.getTextArray(i);
    }

    @dza
    public static final CharSequence getTextOrThrow(@dza TypedArray typedArray, @rnf int i) {
        checkAttribute(typedArray, i);
        CharSequence text = typedArray.getText(i);
        if (text != null) {
            return text;
        }
        throw new IllegalStateException("Attribute value could not be coerced to CharSequence.");
    }

    public static final <R> R use(@dza TypedArray typedArray, @dza gm6<? super TypedArray, ? extends R> gm6Var) {
        R rInvoke = gm6Var.invoke(typedArray);
        typedArray.recycle();
        return rInvoke;
    }
}
