package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Log;
import android.util.StateSet;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class zrd {

    @ow1(api = 21)
    public static final boolean a = true;
    public static final int[] b = {16842919};
    public static final int[] c = {R.attr.state_hovered, R.attr.state_focused};
    public static final int[] d = {R.attr.state_focused};
    public static final int[] e = {R.attr.state_hovered};
    public static final int[] f = {R.attr.state_selected, 16842919};
    public static final int[] g = {R.attr.state_selected, R.attr.state_hovered, R.attr.state_focused};
    public static final int[] h = {R.attr.state_selected, R.attr.state_focused};
    public static final int[] i = {R.attr.state_selected, R.attr.state_hovered};
    public static final int[] j = {R.attr.state_selected};
    public static final int[] k = {16842910, 16842919};

    @mkh
    public static final String l = zrd.class.getSimpleName();

    @mkh
    public static final String m = "Use a non-transparent color for the default color as it will be used to finish ripple animations.";

    @smd(21)
    public static class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @la4
        public static Drawable createOvalRipple(@kya Context context, @v1d int i) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setShape(1);
            return new RippleDrawable(ej9.getColorStateList(context, com.google.android.material.R.attr.colorControlHighlight, ColorStateList.valueOf(0)), null, new InsetDrawable((Drawable) gradientDrawable, i, i, i, i));
        }
    }

    private zrd() {
    }

    @kya
    public static ColorStateList convertToRippleDrawableColor(@l1b ColorStateList colorStateList) {
        if (a) {
            int[] iArr = d;
            return new ColorStateList(new int[][]{j, iArr, StateSet.NOTHING}, new int[]{getColorForState(colorStateList, f), getColorForState(colorStateList, iArr), getColorForState(colorStateList, b)});
        }
        int[] iArr2 = f;
        int[] iArr3 = g;
        int[] iArr4 = h;
        int[] iArr5 = i;
        int[] iArr6 = b;
        int[] iArr7 = c;
        int[] iArr8 = d;
        int[] iArr9 = e;
        return new ColorStateList(new int[][]{iArr2, iArr3, iArr4, iArr5, j, iArr6, iArr7, iArr8, iArr9, StateSet.NOTHING}, new int[]{getColorForState(colorStateList, iArr2), getColorForState(colorStateList, iArr3), getColorForState(colorStateList, iArr4), getColorForState(colorStateList, iArr5), 0, getColorForState(colorStateList, iArr6), getColorForState(colorStateList, iArr7), getColorForState(colorStateList, iArr8), getColorForState(colorStateList, iArr9), 0});
    }

    @kya
    @smd(21)
    public static Drawable createOvalRippleLollipop(@kya Context context, @v1d int i2) {
        return a.createOvalRipple(context, i2);
    }

    @m92
    @pxf(21)
    private static int doubleAlpha(@m92 int i2) {
        return za2.setAlphaComponent(i2, Math.min(Color.alpha(i2) * 2, 255));
    }

    @m92
    private static int getColorForState(@l1b ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return a ? doubleAlpha(colorForState) : colorForState;
    }

    @kya
    public static ColorStateList sanitizeRippleDrawableColor(@l1b ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        if (Build.VERSION.SDK_INT <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(k, 0)) != 0) {
            Log.w(l, m);
        }
        return colorStateList;
    }

    public static boolean shouldDrawRippleCompat(@kya int[] iArr) {
        boolean z = false;
        boolean z2 = false;
        for (int i2 : iArr) {
            if (i2 == 16842910) {
                z = true;
            } else if (i2 == 16842908 || i2 == 16842919 || i2 == 16843623) {
                z2 = true;
            }
        }
        return z && z2;
    }
}
