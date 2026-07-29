package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class mi4 {
    public static final String a = "DrawableCompat";
    public static Method b;
    public static boolean c;
    public static Method d;
    public static boolean e;

    @smd(21)
    public static class a {
        private a() {
        }

        @la4
        public static void a(Drawable drawable, Resources.Theme theme) {
            drawable.applyTheme(theme);
        }

        @la4
        public static boolean b(Drawable drawable) {
            return drawable.canApplyTheme();
        }

        @la4
        public static ColorFilter c(Drawable drawable) {
            return drawable.getColorFilter();
        }

        @la4
        public static void d(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        }

        @la4
        public static void e(Drawable drawable, float f, float f2) {
            drawable.setHotspot(f, f2);
        }

        @la4
        public static void f(Drawable drawable, int i, int i2, int i3, int i4) {
            drawable.setHotspotBounds(i, i2, i3, i4);
        }

        @la4
        public static void g(Drawable drawable, int i) {
            drawable.setTint(i);
        }

        @la4
        public static void h(Drawable drawable, ColorStateList colorStateList) {
            drawable.setTintList(colorStateList);
        }

        @la4
        public static void i(Drawable drawable, PorterDuff.Mode mode) {
            drawable.setTintMode(mode);
        }
    }

    @smd(23)
    public static class b {
        private b() {
        }

        @la4
        public static int a(Drawable drawable) {
            return drawable.getLayoutDirection();
        }

        @la4
        public static boolean b(Drawable drawable, int i) {
            return drawable.setLayoutDirection(i);
        }
    }

    private mi4() {
    }

    public static void applyTheme(@kya Drawable drawable, @kya Resources.Theme theme) {
        a.a(drawable, theme);
    }

    public static boolean canApplyTheme(@kya Drawable drawable) {
        return a.b(drawable);
    }

    public static void clearColorFilter(@kya Drawable drawable) {
        drawable.clearColorFilter();
    }

    public static int getAlpha(@kya Drawable drawable) {
        return drawable.getAlpha();
    }

    @l1b
    public static ColorFilter getColorFilter(@kya Drawable drawable) {
        return a.c(drawable);
    }

    public static int getLayoutDirection(@kya Drawable drawable) {
        return b.a(drawable);
    }

    public static void inflate(@kya Drawable drawable, @kya Resources resources, @kya XmlPullParser xmlPullParser, @kya AttributeSet attributeSet, @l1b Resources.Theme theme) throws XmlPullParserException, IOException {
        a.d(drawable, resources, xmlPullParser, attributeSet, theme);
    }

    public static boolean isAutoMirrored(@kya Drawable drawable) {
        return drawable.isAutoMirrored();
    }

    @Deprecated
    public static void jumpToCurrentState(@kya Drawable drawable) {
        drawable.jumpToCurrentState();
    }

    public static void setAutoMirrored(@kya Drawable drawable, boolean z) {
        drawable.setAutoMirrored(z);
    }

    public static void setHotspot(@kya Drawable drawable, float f, float f2) {
        a.e(drawable, f, f2);
    }

    public static void setHotspotBounds(@kya Drawable drawable, int i, int i2, int i3, int i4) {
        a.f(drawable, i, i2, i3, i4);
    }

    public static boolean setLayoutDirection(@kya Drawable drawable, int i) {
        return b.b(drawable, i);
    }

    public static void setTint(@kya Drawable drawable, @m92 int i) {
        a.g(drawable, i);
    }

    public static void setTintList(@kya Drawable drawable, @l1b ColorStateList colorStateList) {
        a.h(drawable, colorStateList);
    }

    public static void setTintMode(@kya Drawable drawable, @l1b PorterDuff.Mode mode) {
        a.i(drawable, mode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T extends Drawable> T unwrap(@kya Drawable drawable) {
        return drawable instanceof fyh ? (T) ((fyh) drawable).getWrappedDrawable() : drawable;
    }

    @kya
    public static Drawable wrap(@kya Drawable drawable) {
        return drawable;
    }
}
