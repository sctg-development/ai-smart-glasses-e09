package androidx.compose.ui.focus;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidComposeView;
import defpackage.dza;
import defpackage.k1b;
import defpackage.ocd;
import defpackage.p9f;
import defpackage.ti8;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nFocusInteropUtils.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusInteropUtils.android.kt\nandroidx/compose/ui/focus/FocusInteropUtils_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,101:1\n1#2:102\n*E\n"})
public final class f {
    @dza
    public static final ocd calculateBoundingRect(@dza View view) {
        int[] tempCoordinates = e.a.getTempCoordinates();
        view.getLocationInWindow(tempCoordinates);
        int i = tempCoordinates[0];
        return new ocd(i, tempCoordinates[1], i + view.getWidth(), tempCoordinates[1] + view.getHeight());
    }

    public static final boolean requestInteropFocus(@dza View view, @k1b Integer num, @k1b Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if ((!viewGroup.isFocusable() || view.hasFocus()) && !(view instanceof AndroidComposeView)) {
            if (rect != null) {
                View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
                return viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(num.intValue(), rect) : view.requestFocus(num.intValue(), rect);
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, view.hasFocus() ? view.findFocus() : null, num.intValue());
            return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
        }
        return view.requestFocus(num.intValue(), rect);
    }

    @k1b
    /* JADX INFO: renamed from: toAndroidFocusDirection-3ESFkO8, reason: not valid java name */
    public static final Integer m503toAndroidFocusDirection3ESFkO8(int i) {
        c.a aVar = c.b;
        if (c.m489equalsimpl0(i, aVar.m502getUpdhqQ8s())) {
            return 33;
        }
        if (c.m489equalsimpl0(i, aVar.m495getDowndhqQ8s())) {
            return 130;
        }
        if (c.m489equalsimpl0(i, aVar.m498getLeftdhqQ8s())) {
            return 17;
        }
        if (c.m489equalsimpl0(i, aVar.m501getRightdhqQ8s())) {
            return 66;
        }
        if (c.m489equalsimpl0(i, aVar.m499getNextdhqQ8s())) {
            return 2;
        }
        return c.m489equalsimpl0(i, aVar.m500getPreviousdhqQ8s()) ? 1 : null;
    }

    @k1b
    public static final c toFocusDirection(int i) {
        if (i == 1) {
            return c.m486boximpl(c.b.m500getPreviousdhqQ8s());
        }
        if (i == 2) {
            return c.m486boximpl(c.b.m499getNextdhqQ8s());
        }
        if (i == 17) {
            return c.m486boximpl(c.b.m498getLeftdhqQ8s());
        }
        if (i == 33) {
            return c.m486boximpl(c.b.m502getUpdhqQ8s());
        }
        if (i == 66) {
            return c.m486boximpl(c.b.m501getRightdhqQ8s());
        }
        if (i != 130) {
            return null;
        }
        return c.m486boximpl(c.b.m495getDowndhqQ8s());
    }

    @k1b
    public static final ti8 toLayoutDirection(int i) {
        if (i == 0) {
            return ti8.Ltr;
        }
        if (i != 1) {
            return null;
        }
        return ti8.Rtl;
    }
}
