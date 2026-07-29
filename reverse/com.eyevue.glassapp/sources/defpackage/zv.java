package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class zv {
    public static final int d = 8;

    @dza
    public final XmlPullParser a;
    public int b;

    @dza
    @cb8
    public final y2c c;

    public zv(@dza XmlPullParser xmlPullParser, int i) {
        this.a = xmlPullParser;
        this.b = i;
        this.c = new y2c();
    }

    public static /* synthetic */ zv copy$default(zv zvVar, XmlPullParser xmlPullParser, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            xmlPullParser = zvVar.a;
        }
        if ((i2 & 2) != 0) {
            i = zvVar.b;
        }
        return zvVar.copy(xmlPullParser, i);
    }

    private final void updateConfig(int i) {
        this.b = i | this.b;
    }

    @dza
    public final XmlPullParser component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    @dza
    public final zv copy(@dza XmlPullParser xmlPullParser, int i) {
        return new zv(xmlPullParser, i);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zv)) {
            return false;
        }
        zv zvVar = (zv) obj;
        return t08.areEqual(this.a, zvVar.a) && this.b == zvVar.b;
    }

    public final int getConfig() {
        return this.b;
    }

    public final float getDimension(@dza TypedArray typedArray, int i, float f) {
        float dimension = typedArray.getDimension(i, f);
        updateConfig(typedArray.getChangingConfigurations());
        return dimension;
    }

    public final float getFloat(@dza TypedArray typedArray, int i, float f) {
        float f2 = typedArray.getFloat(i, f);
        updateConfig(typedArray.getChangingConfigurations());
        return f2;
    }

    public final int getInt(@dza TypedArray typedArray, int i, int i2) {
        int i3 = typedArray.getInt(i, i2);
        updateConfig(typedArray.getChangingConfigurations());
        return i3;
    }

    public final boolean getNamedBoolean(@dza TypedArray typedArray, @dza String str, @rnf int i, boolean z) {
        boolean namedBoolean = pvg.getNamedBoolean(typedArray, this.a, str, i, z);
        updateConfig(typedArray.getChangingConfigurations());
        return namedBoolean;
    }

    @k1b
    public final ColorStateList getNamedColorStateList(@dza TypedArray typedArray, @k1b Resources.Theme theme, @dza String str, @rnf int i) {
        ColorStateList namedColorStateList = pvg.getNamedColorStateList(typedArray, this.a, theme, str, i);
        updateConfig(typedArray.getChangingConfigurations());
        return namedColorStateList;
    }

    @dza
    public final dj2 getNamedComplexColor(@dza TypedArray typedArray, @k1b Resources.Theme theme, @dza String str, @rnf int i, @m92 int i2) {
        dj2 namedComplexColor = pvg.getNamedComplexColor(typedArray, this.a, theme, str, i, i2);
        updateConfig(typedArray.getChangingConfigurations());
        return namedComplexColor;
    }

    public final float getNamedFloat(@dza TypedArray typedArray, @dza String str, @rnf int i, float f) {
        float namedFloat = pvg.getNamedFloat(typedArray, this.a, str, i, f);
        updateConfig(typedArray.getChangingConfigurations());
        return namedFloat;
    }

    public final int getNamedInt(@dza TypedArray typedArray, @dza String str, @rnf int i, int i2) {
        int namedInt = pvg.getNamedInt(typedArray, this.a, str, i, i2);
        updateConfig(typedArray.getChangingConfigurations());
        return namedInt;
    }

    @k1b
    public final String getString(@dza TypedArray typedArray, int i) {
        String string = typedArray.getString(i);
        updateConfig(typedArray.getChangingConfigurations());
        return string;
    }

    @dza
    public final XmlPullParser getXmlParser() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + Integer.hashCode(this.b);
    }

    @dza
    public final TypedArray obtainAttributes(@dza Resources resources, @k1b Resources.Theme theme, @dza AttributeSet attributeSet, @dza int[] iArr) {
        TypedArray typedArrayObtainAttributes = pvg.obtainAttributes(resources, theme, attributeSet, iArr);
        updateConfig(typedArrayObtainAttributes.getChangingConfigurations());
        return typedArrayObtainAttributes;
    }

    public final void setConfig(int i) {
        this.b = i;
    }

    @dza
    public String toString() {
        return "AndroidVectorParser(xmlParser=" + this.a + ", config=" + this.b + ')';
    }

    public /* synthetic */ zv(XmlPullParser xmlPullParser, int i, int i2, oo3 oo3Var) {
        this(xmlPullParser, (i2 & 2) != 0 ? 0 : i);
    }
}
