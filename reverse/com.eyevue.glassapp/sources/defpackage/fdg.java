package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class fdg {
    public final Context a;
    public final TypedArray b;
    public TypedValue c;

    @smd(21)
    public static class a {
        private a() {
        }

        @la4
        public static int a(TypedArray typedArray) {
            return typedArray.getChangingConfigurations();
        }

        @la4
        public static int b(TypedArray typedArray, int i) {
            return typedArray.getType(i);
        }
    }

    private fdg(Context context, TypedArray typedArray) {
        this.a = context;
        this.b = typedArray;
    }

    public static fdg obtainStyledAttributes(Context context, AttributeSet attributeSet, int[] iArr) {
        return new fdg(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public boolean getBoolean(int i, boolean z) {
        return this.b.getBoolean(i, z);
    }

    @smd(21)
    public int getChangingConfigurations() {
        return a.a(this.b);
    }

    public int getColor(int i, int i2) {
        return this.b.getColor(i, i2);
    }

    public ColorStateList getColorStateList(int i) {
        int resourceId;
        ColorStateList colorStateList;
        return (!this.b.hasValue(i) || (resourceId = this.b.getResourceId(i, 0)) == 0 || (colorStateList = r20.getColorStateList(this.a, resourceId)) == null) ? this.b.getColorStateList(i) : colorStateList;
    }

    public float getDimension(int i, float f) {
        return this.b.getDimension(i, f);
    }

    public int getDimensionPixelOffset(int i, int i2) {
        return this.b.getDimensionPixelOffset(i, i2);
    }

    public int getDimensionPixelSize(int i, int i2) {
        return this.b.getDimensionPixelSize(i, i2);
    }

    public Drawable getDrawable(int i) {
        int resourceId;
        return (!this.b.hasValue(i) || (resourceId = this.b.getResourceId(i, 0)) == 0) ? this.b.getDrawable(i) : r20.getDrawable(this.a, resourceId);
    }

    public Drawable getDrawableIfKnown(int i) {
        int resourceId;
        if (!this.b.hasValue(i) || (resourceId = this.b.getResourceId(i, 0)) == 0) {
            return null;
        }
        return j20.get().b(this.a, resourceId, true);
    }

    public float getFloat(int i, float f) {
        return this.b.getFloat(i, f);
    }

    @l1b
    public Typeface getFont(@rnf int i, int i2, @l1b vod.f fVar) {
        int resourceId = this.b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.c == null) {
            this.c = new TypedValue();
        }
        return vod.getFont(this.a, resourceId, this.c, i2, fVar);
    }

    public float getFraction(int i, int i2, int i3, float f) {
        return this.b.getFraction(i, i2, i3, f);
    }

    public int getIndex(int i) {
        return this.b.getIndex(i);
    }

    public int getIndexCount() {
        return this.b.getIndexCount();
    }

    public int getInt(int i, int i2) {
        return this.b.getInt(i, i2);
    }

    public int getInteger(int i, int i2) {
        return this.b.getInteger(i, i2);
    }

    public int getLayoutDimension(int i, String str) {
        return this.b.getLayoutDimension(i, str);
    }

    public String getNonResourceString(int i) {
        return this.b.getNonResourceString(i);
    }

    public String getPositionDescription() {
        return this.b.getPositionDescription();
    }

    public int getResourceId(int i, int i2) {
        return this.b.getResourceId(i, i2);
    }

    public Resources getResources() {
        return this.b.getResources();
    }

    public String getString(int i) {
        return this.b.getString(i);
    }

    public CharSequence getText(int i) {
        return this.b.getText(i);
    }

    public CharSequence[] getTextArray(int i) {
        return this.b.getTextArray(i);
    }

    public int getType(int i) {
        return a.b(this.b, i);
    }

    public boolean getValue(int i, TypedValue typedValue) {
        return this.b.getValue(i, typedValue);
    }

    public TypedArray getWrappedTypeArray() {
        return this.b;
    }

    public boolean hasValue(int i) {
        return this.b.hasValue(i);
    }

    public int length() {
        return this.b.length();
    }

    public TypedValue peekValue(int i) {
        return this.b.peekValue(i);
    }

    public void recycle() {
        this.b.recycle();
    }

    public static fdg obtainStyledAttributes(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new fdg(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public int getLayoutDimension(int i, int i2) {
        return this.b.getLayoutDimension(i, i2);
    }

    public static fdg obtainStyledAttributes(Context context, int i, int[] iArr) {
        return new fdg(context, context.obtainStyledAttributes(i, iArr));
    }
}
