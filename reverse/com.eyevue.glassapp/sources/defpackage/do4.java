package defpackage;

import android.R;
import android.content.Context;
import android.os.Build;
import android.view.Window;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class do4 {
    public static final int a = 128;

    private do4() {
    }

    public static void applyEdgeToEdge(@kya Window window, boolean z) {
        applyEdgeToEdge(window, z, null, null);
    }

    @pxf(21)
    private static int getNavigationBarColor(Context context, boolean z) {
        if (z && Build.VERSION.SDK_INT < 27) {
            return za2.setAlphaComponent(ej9.getColor(context, R.attr.navigationBarColor, -16777216), 128);
        }
        if (z) {
            return 0;
        }
        return ej9.getColor(context, R.attr.navigationBarColor, -16777216);
    }

    @pxf(21)
    private static int getStatusBarColor(Context context, boolean z) {
        if (z) {
            return 0;
        }
        return ej9.getColor(context, R.attr.statusBarColor, -16777216);
    }

    private static boolean isUsingLightSystemBar(int i, boolean z) {
        return ej9.isColorLight(i) || (i == 0 && z);
    }

    public static void setLightNavigationBar(@kya Window window, boolean z) {
        rsh.getInsetsController(window, window.getDecorView()).setAppearanceLightNavigationBars(z);
    }

    public static void setLightStatusBar(@kya Window window, boolean z) {
        rsh.getInsetsController(window, window.getDecorView()).setAppearanceLightStatusBars(z);
    }

    public static void applyEdgeToEdge(@kya Window window, boolean z, @m92 @l1b Integer num, @m92 @l1b Integer num2) {
        boolean z2 = num == null || num.intValue() == 0;
        boolean z3 = num2 == null || num2.intValue() == 0;
        if (z2 || z3) {
            int color = ej9.getColor(window.getContext(), R.attr.colorBackground, -16777216);
            if (z2) {
                num = Integer.valueOf(color);
            }
            if (z3) {
                num2 = Integer.valueOf(color);
            }
        }
        rsh.setDecorFitsSystemWindows(window, !z);
        int statusBarColor = getStatusBarColor(window.getContext(), z);
        int navigationBarColor = getNavigationBarColor(window.getContext(), z);
        window.setStatusBarColor(statusBarColor);
        window.setNavigationBarColor(navigationBarColor);
        setLightStatusBar(window, isUsingLightSystemBar(statusBarColor, ej9.isColorLight(num.intValue())));
        setLightNavigationBar(window, isUsingLightSystemBar(navigationBarColor, ej9.isColorLight(num2.intValue())));
    }
}
