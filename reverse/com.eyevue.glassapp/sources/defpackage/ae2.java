package defpackage;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY})
public final class ae2 {

    @smd(15)
    public static class a {
        private a() {
        }

        @la4
        public static void getValueForDensity(@kya Resources resources, int i, int i2, @kya TypedValue typedValue, boolean z) {
            resources.getValueForDensity(i, i2, typedValue, z);
        }
    }

    @smd(18)
    public static class b {
        private b() {
        }

        @la4
        public static void setAutoCancel(@kya ObjectAnimator objectAnimator, boolean z) {
            objectAnimator.setAutoCancel(z);
        }
    }

    @smd(21)
    public static class c {
        private c() {
        }

        @kya
        @la4
        public static Drawable createFromXmlInner(@kya Resources resources, @kya XmlPullParser xmlPullParser, @kya AttributeSet attributeSet, @l1b Resources.Theme theme) throws XmlPullParserException, IOException {
            return Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
        }

        @la4
        public static int getChangingConfigurations(@kya TypedArray typedArray) {
            return typedArray.getChangingConfigurations();
        }

        @la4
        public static void inflate(@kya Drawable drawable, @kya Resources resources, @kya XmlPullParser xmlPullParser, @kya AttributeSet attributeSet, @l1b Resources.Theme theme) throws XmlPullParserException, IOException {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        }
    }

    private ae2() {
    }
}
