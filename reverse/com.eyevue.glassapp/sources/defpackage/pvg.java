package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class pvg {
    public static final String a = "http://schemas.android.com/apk/res/android";

    private pvg() {
    }

    public static int getAttr(@kya Context context, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId != 0 ? i : i2;
    }

    public static boolean getBoolean(@kya TypedArray typedArray, @rnf int i, @rnf int i2, boolean z) {
        return typedArray.getBoolean(i, typedArray.getBoolean(i2, z));
    }

    @l1b
    public static Drawable getDrawable(@kya TypedArray typedArray, @rnf int i, @rnf int i2) {
        Drawable drawable = typedArray.getDrawable(i);
        return drawable == null ? typedArray.getDrawable(i2) : drawable;
    }

    public static int getInt(@kya TypedArray typedArray, @rnf int i, @rnf int i2, int i3) {
        return typedArray.getInt(i, typedArray.getInt(i2, i3));
    }

    public static boolean getNamedBoolean(@kya TypedArray typedArray, @kya XmlPullParser xmlPullParser, @kya String str, @rnf int i, boolean z) {
        return !hasAttribute(xmlPullParser, str) ? z : typedArray.getBoolean(i, z);
    }

    @m92
    public static int getNamedColor(@kya TypedArray typedArray, @kya XmlPullParser xmlPullParser, @kya String str, @rnf int i, @m92 int i2) {
        return !hasAttribute(xmlPullParser, str) ? i2 : typedArray.getColor(i, i2);
    }

    @l1b
    public static ColorStateList getNamedColorStateList(@kya TypedArray typedArray, @kya XmlPullParser xmlPullParser, @l1b Resources.Theme theme, @kya String str, @rnf int i) {
        if (!hasAttribute(xmlPullParser, str)) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i, typedValue);
        int i2 = typedValue.type;
        if (i2 != 2) {
            return (i2 < 28 || i2 > 31) ? xa2.inflate(typedArray.getResources(), typedArray.getResourceId(i, 0), theme) : getNamedColorStateListFromInt(typedValue);
        }
        throw new UnsupportedOperationException("Failed to resolve attribute at index " + i + ": " + typedValue);
    }

    @kya
    private static ColorStateList getNamedColorStateListFromInt(@kya TypedValue typedValue) {
        return ColorStateList.valueOf(typedValue.data);
    }

    public static dj2 getNamedComplexColor(@kya TypedArray typedArray, @kya XmlPullParser xmlPullParser, @l1b Resources.Theme theme, @kya String str, @rnf int i, @m92 int i2) {
        if (hasAttribute(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i3 = typedValue.type;
            if (i3 >= 28 && i3 <= 31) {
                return dj2.a(typedValue.data);
            }
            dj2 dj2VarInflate = dj2.inflate(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
            if (dj2VarInflate != null) {
                return dj2VarInflate;
            }
        }
        return dj2.a(i2);
    }

    public static float getNamedFloat(@kya TypedArray typedArray, @kya XmlPullParser xmlPullParser, @kya String str, @rnf int i, float f) {
        return !hasAttribute(xmlPullParser, str) ? f : typedArray.getFloat(i, f);
    }

    public static int getNamedInt(@kya TypedArray typedArray, @kya XmlPullParser xmlPullParser, @kya String str, @rnf int i, int i2) {
        return !hasAttribute(xmlPullParser, str) ? i2 : typedArray.getInt(i, i2);
    }

    @b00
    public static int getNamedResourceId(@kya TypedArray typedArray, @kya XmlPullParser xmlPullParser, @kya String str, @rnf int i, @b00 int i2) {
        return !hasAttribute(xmlPullParser, str) ? i2 : typedArray.getResourceId(i, i2);
    }

    @l1b
    public static String getNamedString(@kya TypedArray typedArray, @kya XmlPullParser xmlPullParser, @kya String str, @rnf int i) {
        if (hasAttribute(xmlPullParser, str)) {
            return typedArray.getString(i);
        }
        return null;
    }

    @b00
    public static int getResourceId(@kya TypedArray typedArray, @rnf int i, @rnf int i2, @b00 int i3) {
        return typedArray.getResourceId(i, typedArray.getResourceId(i2, i3));
    }

    @l1b
    public static String getString(@kya TypedArray typedArray, @rnf int i, @rnf int i2) {
        String string = typedArray.getString(i);
        return string == null ? typedArray.getString(i2) : string;
    }

    @l1b
    public static CharSequence getText(@kya TypedArray typedArray, @rnf int i, @rnf int i2) {
        CharSequence text = typedArray.getText(i);
        return text == null ? typedArray.getText(i2) : text;
    }

    @l1b
    public static CharSequence[] getTextArray(@kya TypedArray typedArray, @rnf int i, @rnf int i2) {
        CharSequence[] textArray = typedArray.getTextArray(i);
        return textArray == null ? typedArray.getTextArray(i2) : textArray;
    }

    public static boolean hasAttribute(@kya XmlPullParser xmlPullParser, @kya String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    @kya
    public static TypedArray obtainAttributes(@kya Resources resources, @l1b Resources.Theme theme, @kya AttributeSet attributeSet, @kya int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    @l1b
    public static TypedValue peekNamedValue(@kya TypedArray typedArray, @kya XmlPullParser xmlPullParser, @kya String str, int i) {
        if (hasAttribute(xmlPullParser, str)) {
            return typedArray.peekValue(i);
        }
        return null;
    }
}
