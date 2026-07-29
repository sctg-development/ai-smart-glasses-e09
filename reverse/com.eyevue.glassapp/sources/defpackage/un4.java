package defpackage;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nEdgeToEdge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EdgeToEdge.kt\nandroidx/activity/EdgeToEdge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,301:1\n1#2:302\n*E\n"})
@fb8(name = "EdgeToEdge")
public final class un4 {
    public static final int a = Color.argb(rb2.l, 255, 255, 255);
    public static final int b = Color.argb(128, 27, 27, 27);

    @k1b
    public static co4 c;

    @fb8(name = "enable")
    @gb8
    public static final void enable(@dza ComponentActivity componentActivity) {
        t08.checkNotNullParameter(componentActivity, "<this>");
        enable$default(componentActivity, null, null, 3, null);
    }

    public static /* synthetic */ void enable$default(ComponentActivity componentActivity, auf aufVar, auf aufVar2, int i, Object obj) {
        if ((i & 1) != 0) {
            aufVar = auf.a.auto$default(auf.e, 0, 0, null, 4, null);
        }
        if ((i & 2) != 0) {
            aufVar2 = auf.a.auto$default(auf.e, a, b, null, 4, null);
        }
        enable(componentActivity, aufVar, aufVar2);
    }

    public static final int getDefaultDarkScrim() {
        return b;
    }

    @mkh
    public static /* synthetic */ void getDefaultDarkScrim$annotations() {
    }

    public static final int getDefaultLightScrim() {
        return a;
    }

    @mkh
    public static /* synthetic */ void getDefaultLightScrim$annotations() {
    }

    @fb8(name = "enable")
    @gb8
    public static final void enable(@dza ComponentActivity componentActivity, @dza auf aufVar) {
        t08.checkNotNullParameter(componentActivity, "<this>");
        t08.checkNotNullParameter(aufVar, "statusBarStyle");
        enable$default(componentActivity, aufVar, null, 2, null);
    }

    @fb8(name = "enable")
    @gb8
    public static final void enable(@dza ComponentActivity componentActivity, @dza auf aufVar, @dza auf aufVar2) {
        t08.checkNotNullParameter(componentActivity, "<this>");
        t08.checkNotNullParameter(aufVar, "statusBarStyle");
        t08.checkNotNullParameter(aufVar2, "navigationBarStyle");
        View decorView = componentActivity.getWindow().getDecorView();
        t08.checkNotNullExpressionValue(decorView, "window.decorView");
        gm6<Resources, Boolean> detectDarkMode$activity_release = aufVar.getDetectDarkMode$activity_release();
        Resources resources = decorView.getResources();
        t08.checkNotNullExpressionValue(resources, "view.resources");
        boolean zBooleanValue = detectDarkMode$activity_release.invoke(resources).booleanValue();
        gm6<Resources, Boolean> detectDarkMode$activity_release2 = aufVar2.getDetectDarkMode$activity_release();
        Resources resources2 = decorView.getResources();
        t08.checkNotNullExpressionValue(resources2, "view.resources");
        boolean zBooleanValue2 = detectDarkMode$activity_release2.invoke(resources2).booleanValue();
        co4 xn4Var = c;
        if (xn4Var == null) {
            if (Build.VERSION.SDK_INT >= 29) {
                xn4Var = new ao4();
            } else {
                xn4Var = new xn4();
            }
        }
        co4 co4Var = xn4Var;
        Window window = componentActivity.getWindow();
        t08.checkNotNullExpressionValue(window, "window");
        co4Var.setUp(aufVar, aufVar2, window, decorView, zBooleanValue, zBooleanValue2);
    }
}
