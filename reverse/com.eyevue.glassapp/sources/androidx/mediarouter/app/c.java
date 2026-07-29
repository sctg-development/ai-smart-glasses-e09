package androidx.mediarouter.app;

import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.ProgressBar;
import androidx.mediarouter.R;
import defpackage.gx2;
import defpackage.mi4;
import defpackage.za2;

/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public static final float a = 3.0f;
    public static final int b = -570425344;
    public static final int c = -1;
    public static final int d = R.color.mr_dynamic_dialog_icon_light;

    private c() {
    }

    public static Context a(Context context) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, getRouterThemeId(context));
        int iM = m(contextThemeWrapper, R.attr.mediaRouteTheme);
        return iM != 0 ? new ContextThemeWrapper(contextThemeWrapper, iM) : contextThemeWrapper;
    }

    public static Context b(Context context, int i, boolean z) {
        if (i == 0) {
            i = m(context, !z ? androidx.appcompat.R.attr.dialogTheme : androidx.appcompat.R.attr.alertDialogTheme);
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        return m(contextThemeWrapper, R.attr.mediaRouteTheme) != 0 ? new ContextThemeWrapper(contextThemeWrapper, getRouterThemeId(contextThemeWrapper)) : contextThemeWrapper;
    }

    public static int c(Context context) {
        int iM = m(context, R.attr.mediaRouteTheme);
        return iM == 0 ? getRouterThemeId(context) : iM;
    }

    public static int d(Context context) {
        int themeColor = getThemeColor(context, 0, androidx.appcompat.R.attr.colorPrimary);
        return za2.calculateContrast(themeColor, getThemeColor(context, 0, android.R.attr.colorBackground)) < 3.0d ? getThemeColor(context, 0, androidx.appcompat.R.attr.colorAccent) : themeColor;
    }

    public static Drawable e(Context context) {
        return getIconByDrawableId(context, R.drawable.mr_cast_checkbox);
    }

    public static int f(Context context, int i) {
        if (za2.calculateContrast(-1, getThemeColor(context, i, androidx.appcompat.R.attr.colorPrimary)) >= 3.0d) {
            return -1;
        }
        return b;
    }

    public static Drawable g(Context context) {
        return getIconByAttrId(context, R.attr.mediaRouteDefaultIconDrawable);
    }

    private static Drawable getIconByAttrId(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i});
        Drawable drawableWrap = mi4.wrap(typedArrayObtainStyledAttributes.getDrawable(0));
        if (isLightTheme(context)) {
            mi4.setTint(drawableWrap, gx2.getColor(context, d));
        }
        typedArrayObtainStyledAttributes.recycle();
        return drawableWrap;
    }

    private static Drawable getIconByDrawableId(Context context, int i) {
        Drawable drawableWrap = mi4.wrap(gx2.getDrawable(context, i));
        if (isLightTheme(context)) {
            mi4.setTint(drawableWrap, gx2.getColor(context, d));
        }
        return drawableWrap;
    }

    private static int getRouterThemeId(Context context) {
        if (isLightTheme(context)) {
            return f(context, 0) == -570425344 ? R.style.Theme_MediaRouter_Light : R.style.Theme_MediaRouter_Light_DarkControlPanel;
        }
        return f(context, 0) == -570425344 ? R.style.Theme_MediaRouter_LightControlPanel : R.style.Theme_MediaRouter;
    }

    private static int getThemeColor(Context context, int i, int i2) {
        if (i != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, new int[]{i2});
            int color = typedArrayObtainStyledAttributes.getColor(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            if (color != 0) {
                return color;
            }
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i2, typedValue, true);
        return typedValue.resourceId != 0 ? context.getResources().getColor(typedValue.resourceId) : typedValue.data;
    }

    public static float h(Context context) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(android.R.attr.disabledAlpha, typedValue, true)) {
            return typedValue.getFloat();
        }
        return 0.5f;
    }

    public static Drawable i(Context context) {
        return getIconByDrawableId(context, R.drawable.mr_cast_mute_button);
    }

    private static boolean isLightTheme(Context context) {
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(androidx.appcompat.R.attr.isLightTheme, typedValue, true) && typedValue.data != 0;
    }

    public static Drawable j(Context context) {
        return getIconByAttrId(context, R.attr.mediaRouteSpeakerIconDrawable);
    }

    public static Drawable k(Context context) {
        return getIconByAttrId(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
    }

    public static TypedArray l(Context context) {
        return context.obtainStyledAttributes(new int[]{R.attr.mediaRouteDefaultIconDrawable, R.attr.mediaRouteTvIconDrawable, R.attr.mediaRouteSpeakerIconDrawable, R.attr.mediaRouteSpeakerGroupIconDrawable});
    }

    public static int m(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue.resourceId;
        }
        return 0;
    }

    public static Drawable n(Context context) {
        return getIconByAttrId(context, R.attr.mediaRouteTvIconDrawable);
    }

    public static void o(Context context, Dialog dialog) {
        dialog.getWindow().getDecorView().setBackgroundColor(gx2.getColor(context, isLightTheme(context) ? R.color.mr_dynamic_dialog_background_light : R.color.mr_dynamic_dialog_background_dark));
    }

    public static void p(Context context, ProgressBar progressBar) {
        if (progressBar.isIndeterminate()) {
            progressBar.getIndeterminateDrawable().setColorFilter(gx2.getColor(context, isLightTheme(context) ? R.color.mr_cast_progressbar_progress_and_thumb_light : R.color.mr_cast_progressbar_progress_and_thumb_dark), PorterDuff.Mode.SRC_IN);
        }
    }

    public static void q(Context context, View view, View view2, boolean z) {
        int themeColor = getThemeColor(context, 0, androidx.appcompat.R.attr.colorPrimary);
        int themeColor2 = getThemeColor(context, 0, androidx.appcompat.R.attr.colorPrimaryDark);
        if (z && f(context, 0) == -570425344) {
            themeColor2 = themeColor;
            themeColor = -1;
        }
        view.setBackgroundColor(themeColor);
        view2.setBackgroundColor(themeColor2);
        view.setTag(Integer.valueOf(themeColor));
        view2.setTag(Integer.valueOf(themeColor2));
    }

    public static void r(Context context, MediaRouteVolumeSlider mediaRouteVolumeSlider) {
        int color;
        int color2;
        if (isLightTheme(context)) {
            color = gx2.getColor(context, R.color.mr_cast_progressbar_progress_and_thumb_light);
            color2 = gx2.getColor(context, R.color.mr_cast_progressbar_background_light);
        } else {
            color = gx2.getColor(context, R.color.mr_cast_progressbar_progress_and_thumb_dark);
            color2 = gx2.getColor(context, R.color.mr_cast_progressbar_background_dark);
        }
        mediaRouteVolumeSlider.setColor(color, color2);
    }

    public static void s(Context context, MediaRouteVolumeSlider mediaRouteVolumeSlider, View view) {
        int iF = f(context, 0);
        if (Color.alpha(iF) != 255) {
            iF = za2.compositeColors(iF, ((Integer) view.getTag()).intValue());
        }
        mediaRouteVolumeSlider.setColor(iF);
    }
}
