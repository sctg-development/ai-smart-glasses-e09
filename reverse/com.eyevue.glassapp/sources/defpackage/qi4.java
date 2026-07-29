package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
public final class qi4 {
    public static volatile boolean a = true;

    private qi4() {
    }

    public static Drawable getDrawable(Context context, Context context2, @ui4 int i) {
        return getDrawable(context, context2, i, null);
    }

    private static Drawable loadDrawableV4(Context context, @ui4 int i, @l1b Resources.Theme theme) {
        return vod.getDrawable(context.getResources(), i, theme);
    }

    private static Drawable loadDrawableV7(Context context, @ui4 int i, @l1b Resources.Theme theme) {
        if (theme != null) {
            context = new cy2(context, theme);
        }
        return r20.getDrawable(context, i);
    }

    public static Drawable getDrawable(Context context, @ui4 int i, @l1b Resources.Theme theme) {
        return getDrawable(context, context, i, theme);
    }

    private static Drawable getDrawable(Context context, Context context2, @ui4 int i, @l1b Resources.Theme theme) {
        try {
            if (a) {
                return loadDrawableV7(context2, i, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (!context.getPackageName().equals(context2.getPackageName())) {
                return gx2.getDrawable(context2, i);
            }
            throw e;
        } catch (NoClassDefFoundError unused2) {
            a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return loadDrawableV4(context2, i, theme);
    }
}
