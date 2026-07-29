package defpackage;

import android.app.Activity;
import android.content.res.Resources;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes5.dex */
public final class ztf {
    public static final String d = "status_bar_height";
    public final int a;
    public final int b;
    public final int c;

    public ztf(Activity activity) {
        this.a = getInternalDimensionSize(activity.getResources(), d);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        this.b = displayMetrics.widthPixels;
        this.c = displayMetrics.heightPixels;
    }

    private int getInternalDimensionSize(Resources resources, String str) {
        int identifier = resources.getIdentifier(str, "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public int getScreenHeight() {
        return this.c;
    }

    public int[] getScreenSize() {
        return new int[]{this.b, this.c};
    }

    public int getScreenWidth() {
        return this.b;
    }

    public int getStatusBarHeight() {
        return this.a;
    }
}
