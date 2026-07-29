package defpackage;

import androidx.compose.ui.R;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.ComposeView;

/* JADX INFO: loaded from: classes.dex */
public final class zvh {
    @dza
    public static final qah ValueInsets(@dza yr7 yr7Var, @dza String str) {
        return new qah(toInsetsValues(yr7Var), str);
    }

    @fb8(name = "getAreNavigationBarsVisible")
    @b65
    @rk2
    public static final boolean getAreNavigationBarsVisible(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(710310464, i, -1, "androidx.compose.foundation.layout.<get-areNavigationBarsVisible> (WindowInsets.android.kt:366)");
        }
        boolean zIsVisible = ivh.x.current(jm2Var, 6).getNavigationBars().isVisible();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return zIsVisible;
    }

    @b65
    public static /* synthetic */ void getAreNavigationBarsVisible$annotations(ysh.a aVar) {
    }

    @fb8(name = "getAreStatusBarsVisible")
    @b65
    @rk2
    public static final boolean getAreStatusBarsVisible(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1613283456, i, -1, "androidx.compose.foundation.layout.<get-areStatusBarsVisible> (WindowInsets.android.kt:354)");
        }
        boolean zIsVisible = ivh.x.current(jm2Var, 6).getStatusBars().isVisible();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return zIsVisible;
    }

    @b65
    public static /* synthetic */ void getAreStatusBarsVisible$annotations(ysh.a aVar) {
    }

    @fb8(name = "getAreSystemBarsVisible")
    @b65
    @rk2
    public static final boolean getAreSystemBarsVisible(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1985490720, i, -1, "androidx.compose.foundation.layout.<get-areSystemBarsVisible> (WindowInsets.android.kt:378)");
        }
        boolean zIsVisible = ivh.x.current(jm2Var, 6).getSystemBars().isVisible();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return zIsVisible;
    }

    @b65
    public static /* synthetic */ void getAreSystemBarsVisible$annotations(ysh.a aVar) {
    }

    @fb8(name = "getCaptionBar")
    @dza
    @rk2
    public static final ysh getCaptionBar(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1832025528, i, -1, "androidx.compose.foundation.layout.<get-captionBar> (WindowInsets.android.kt:142)");
        }
        lw captionBar = ivh.x.current(jm2Var, 6).getCaptionBar();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return captionBar;
    }

    @b65
    @dza
    @rk2
    @fb8(name = "getCaptionBarIgnoringVisibility")
    public static final ysh getCaptionBarIgnoringVisibility(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1731251574, i, -1, "androidx.compose.foundation.layout.<get-captionBarIgnoringVisibility> (WindowInsets.android.kt:266)");
        }
        qah captionBarIgnoringVisibility = ivh.x.current(jm2Var, 6).getCaptionBarIgnoringVisibility();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return captionBarIgnoringVisibility;
    }

    @b65
    public static /* synthetic */ void getCaptionBarIgnoringVisibility$annotations(ysh.a aVar) {
    }

    public static final boolean getConsumeWindowInsets(@dza AbstractComposeView abstractComposeView) {
        Object tag = abstractComposeView.getTag(R.id.consume_window_insets_tag);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @qz3(level = uz3.HIDDEN, message = "Please use AbstractComposeView.consumeWindowInsets")
    public static /* synthetic */ void getConsumeWindowInsets$annotations(ComposeView composeView) {
    }

    @fb8(name = "getDisplayCutout")
    @dza
    @rk2
    public static final ysh getDisplayCutout(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1324817724, i, -1, "androidx.compose.foundation.layout.<get-displayCutout> (WindowInsets.android.kt:151)");
        }
        lw displayCutout = ivh.x.current(jm2Var, 6).getDisplayCutout();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return displayCutout;
    }

    @fb8(name = "getIme")
    @dza
    @rk2
    public static final ysh getIme(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1466917860, i, -1, "androidx.compose.foundation.layout.<get-ime> (WindowInsets.android.kt:165)");
        }
        lw ime = ivh.x.current(jm2Var, 6).getIme();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return ime;
    }

    @b65
    @dza
    @rk2
    @fb8(name = "getImeAnimationSource")
    public static final ysh getImeAnimationSource(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1126064918, i, -1, "androidx.compose.foundation.layout.<get-imeAnimationSource> (WindowInsets.android.kt:404)");
        }
        qah imeAnimationSource = ivh.x.current(jm2Var, 6).getImeAnimationSource();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return imeAnimationSource;
    }

    @b65
    public static /* synthetic */ void getImeAnimationSource$annotations(ysh.a aVar) {
    }

    @b65
    @dza
    @rk2
    @fb8(name = "getImeAnimationTarget")
    public static final ysh getImeAnimationTarget(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-466319786, i, -1, "androidx.compose.foundation.layout.<get-imeAnimationTarget> (WindowInsets.android.kt:419)");
        }
        qah imeAnimationTarget = ivh.x.current(jm2Var, 6).getImeAnimationTarget();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return imeAnimationTarget;
    }

    @b65
    public static /* synthetic */ void getImeAnimationTarget$annotations(ysh.a aVar) {
    }

    @fb8(name = "getMandatorySystemGestures")
    @dza
    @rk2
    public static final ysh getMandatorySystemGestures(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1369492988, i, -1, "androidx.compose.foundation.layout.<get-mandatorySystemGestures> (WindowInsets.android.kt:174)");
        }
        lw mandatorySystemGestures = ivh.x.current(jm2Var, 6).getMandatorySystemGestures();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return mandatorySystemGestures;
    }

    @fb8(name = "getNavigationBars")
    @dza
    @rk2
    public static final ysh getNavigationBars(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1596175702, i, -1, "androidx.compose.foundation.layout.<get-navigationBars> (WindowInsets.android.kt:184)");
        }
        lw navigationBars = ivh.x.current(jm2Var, 6).getNavigationBars();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return navigationBars;
    }

    @b65
    @dza
    @rk2
    @fb8(name = "getNavigationBarsIgnoringVisibility")
    public static final ysh getNavigationBarsIgnoringVisibility(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1990981160, i, -1, "androidx.compose.foundation.layout.<get-navigationBarsIgnoringVisibility> (WindowInsets.android.kt:280)");
        }
        qah navigationBarsIgnoringVisibility = ivh.x.current(jm2Var, 6).getNavigationBarsIgnoringVisibility();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return navigationBarsIgnoringVisibility;
    }

    @b65
    public static /* synthetic */ void getNavigationBarsIgnoringVisibility$annotations(ysh.a aVar) {
    }

    @fb8(name = "getSafeContent")
    @dza
    @rk2
    public static final ysh getSafeContent(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-2026663876, i, -1, "androidx.compose.foundation.layout.<get-safeContent> (WindowInsets.android.kt:254)");
        }
        ysh safeContent = ivh.x.current(jm2Var, 6).getSafeContent();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return safeContent;
    }

    @fb8(name = "getSafeDrawing")
    @dza
    @rk2
    public static final ysh getSafeDrawing(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-49441252, i, -1, "androidx.compose.foundation.layout.<get-safeDrawing> (WindowInsets.android.kt:234)");
        }
        ysh safeDrawing = ivh.x.current(jm2Var, 6).getSafeDrawing();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return safeDrawing;
    }

    @fb8(name = "getSafeGestures")
    @dza
    @rk2
    public static final ysh getSafeGestures(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1594247780, i, -1, "androidx.compose.foundation.layout.<get-safeGestures> (WindowInsets.android.kt:245)");
        }
        ysh safeGestures = ivh.x.current(jm2Var, 6).getSafeGestures();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return safeGestures;
    }

    @fb8(name = "getStatusBars")
    @dza
    @rk2
    public static final ysh getStatusBars(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-675090670, i, -1, "androidx.compose.foundation.layout.<get-statusBars> (WindowInsets.android.kt:192)");
        }
        lw statusBars = ivh.x.current(jm2Var, 6).getStatusBars();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return statusBars;
    }

    @b65
    @dza
    @rk2
    @fb8(name = "getStatusBarsIgnoringVisibility")
    public static final ysh getStatusBarsIgnoringVisibility(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(594020756, i, -1, "androidx.compose.foundation.layout.<get-statusBarsIgnoringVisibility> (WindowInsets.android.kt:292)");
        }
        qah statusBarsIgnoringVisibility = ivh.x.current(jm2Var, 6).getStatusBarsIgnoringVisibility();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return statusBarsIgnoringVisibility;
    }

    @b65
    public static /* synthetic */ void getStatusBarsIgnoringVisibility$annotations(ysh.a aVar) {
    }

    @fb8(name = "getSystemBars")
    @dza
    @rk2
    public static final ysh getSystemBars(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-282936756, i, -1, "androidx.compose.foundation.layout.<get-systemBars> (WindowInsets.android.kt:200)");
        }
        lw systemBars = ivh.x.current(jm2Var, 6).getSystemBars();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return systemBars;
    }

    @b65
    @dza
    @rk2
    @fb8(name = "getSystemBarsIgnoringVisibility")
    public static final ysh getSystemBarsIgnoringVisibility(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1564566798, i, -1, "androidx.compose.foundation.layout.<get-systemBarsIgnoringVisibility> (WindowInsets.android.kt:305)");
        }
        qah systemBarsIgnoringVisibility = ivh.x.current(jm2Var, 6).getSystemBarsIgnoringVisibility();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return systemBarsIgnoringVisibility;
    }

    @b65
    public static /* synthetic */ void getSystemBarsIgnoringVisibility$annotations(ysh.a aVar) {
    }

    @fb8(name = "getSystemGestures")
    @dza
    @rk2
    public static final ysh getSystemGestures(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(989216224, i, -1, "androidx.compose.foundation.layout.<get-systemGestures> (WindowInsets.android.kt:208)");
        }
        lw systemGestures = ivh.x.current(jm2Var, 6).getSystemGestures();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return systemGestures;
    }

    @fb8(name = "getTappableElement")
    @dza
    @rk2
    public static final ysh getTappableElement(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1994205284, i, -1, "androidx.compose.foundation.layout.<get-tappableElement> (WindowInsets.android.kt:216)");
        }
        lw tappableElement = ivh.x.current(jm2Var, 6).getTappableElement();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return tappableElement;
    }

    @b65
    @dza
    @rk2
    @fb8(name = "getTappableElementIgnoringVisibility")
    public static final ysh getTappableElementIgnoringVisibility(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1488788292, i, -1, "androidx.compose.foundation.layout.<get-tappableElementIgnoringVisibility> (WindowInsets.android.kt:318)");
        }
        qah tappableElementIgnoringVisibility = ivh.x.current(jm2Var, 6).getTappableElementIgnoringVisibility();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return tappableElementIgnoringVisibility;
    }

    @b65
    public static /* synthetic */ void getTappableElementIgnoringVisibility$annotations(ysh.a aVar) {
    }

    @fb8(name = "getWaterfall")
    @dza
    @rk2
    public static final ysh getWaterfall(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1943241020, i, -1, "androidx.compose.foundation.layout.<get-waterfall> (WindowInsets.android.kt:224)");
        }
        qah waterfall = ivh.x.current(jm2Var, 6).getWaterfall();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return waterfall;
    }

    @fb8(name = "isCaptionBarVisible")
    @b65
    @rk2
    public static final boolean isCaptionBarVisible(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-501076620, i, -1, "androidx.compose.foundation.layout.<get-isCaptionBarVisible> (WindowInsets.android.kt:330)");
        }
        boolean zIsVisible = ivh.x.current(jm2Var, 6).getCaptionBar().isVisible();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return zIsVisible;
    }

    @b65
    public static /* synthetic */ void isCaptionBarVisible$annotations(ysh.a aVar) {
    }

    @fb8(name = "isImeVisible")
    @b65
    @rk2
    public static final boolean isImeVisible(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1873571424, i, -1, "androidx.compose.foundation.layout.<get-isImeVisible> (WindowInsets.android.kt:342)");
        }
        boolean zIsVisible = ivh.x.current(jm2Var, 6).getIme().isVisible();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return zIsVisible;
    }

    @b65
    public static /* synthetic */ void isImeVisible$annotations(ysh.a aVar) {
    }

    @fb8(name = "isTappableElementVisible")
    @b65
    @rk2
    public static final boolean isTappableElementVisible(@dza ysh.a aVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1737201120, i, -1, "androidx.compose.foundation.layout.<get-isTappableElementVisible> (WindowInsets.android.kt:389)");
        }
        boolean zIsVisible = ivh.x.current(jm2Var, 6).getTappableElement().isVisible();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return zIsVisible;
    }

    @b65
    public static /* synthetic */ void isTappableElementVisible$annotations(ysh.a aVar) {
    }

    public static final void setConsumeWindowInsets(@dza AbstractComposeView abstractComposeView, boolean z) {
        abstractComposeView.setTag(R.id.consume_window_insets_tag, Boolean.valueOf(z));
    }

    @dza
    public static final es7 toInsetsValues(@dza yr7 yr7Var) {
        return new es7(yr7Var.a, yr7Var.b, yr7Var.c, yr7Var.d);
    }

    public static final /* synthetic */ boolean getConsumeWindowInsets(ComposeView composeView) {
        Object tag = composeView.getTag(R.id.consume_window_insets_tag);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }
}
