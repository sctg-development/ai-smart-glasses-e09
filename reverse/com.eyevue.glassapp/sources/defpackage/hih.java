package defpackage;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: loaded from: classes3.dex */
public final class hih {
    public static final String a = "ViewParentCompat";
    public static int[] b;

    @smd(21)
    public static class a {
        private a() {
        }

        @la4
        public static boolean a(ViewParent viewParent, View view, float f, float f2, boolean z) {
            return viewParent.onNestedFling(view, f, f2, z);
        }

        @la4
        public static boolean b(ViewParent viewParent, View view, float f, float f2) {
            return viewParent.onNestedPreFling(view, f, f2);
        }

        @la4
        public static void c(ViewParent viewParent, View view, int i, int i2, int[] iArr) {
            viewParent.onNestedPreScroll(view, i, i2, iArr);
        }

        @la4
        public static void d(ViewParent viewParent, View view, int i, int i2, int i3, int i4) {
            viewParent.onNestedScroll(view, i, i2, i3, i4);
        }

        @la4
        public static void e(ViewParent viewParent, View view, View view2, int i) {
            viewParent.onNestedScrollAccepted(view, view2, i);
        }

        @la4
        public static boolean f(ViewParent viewParent, View view, View view2, int i) {
            return viewParent.onStartNestedScroll(view, view2, i);
        }

        @la4
        public static void g(ViewParent viewParent, View view) {
            viewParent.onStopNestedScroll(view);
        }
    }

    private hih() {
    }

    private static int[] getTempNestedScrollConsumed() {
        int[] iArr = b;
        if (iArr == null) {
            b = new int[2];
        } else {
            iArr[0] = 0;
            iArr[1] = 0;
        }
        return b;
    }

    public static void notifySubtreeAccessibilityStateChanged(@kya ViewParent viewParent, @kya View view, @kya View view2, int i) {
        viewParent.notifySubtreeAccessibilityStateChanged(view, view2, i);
    }

    public static boolean onNestedFling(@kya ViewParent viewParent, @kya View view, float f, float f2, boolean z) {
        try {
            return a.a(viewParent, view, f, f2, z);
        } catch (AbstractMethodError e) {
            Log.e(a, "ViewParent " + viewParent + " does not implement interface method onNestedFling", e);
            return false;
        }
    }

    public static boolean onNestedPreFling(@kya ViewParent viewParent, @kya View view, float f, float f2) {
        try {
            return a.b(viewParent, view, f, f2);
        } catch (AbstractMethodError e) {
            Log.e(a, "ViewParent " + viewParent + " does not implement interface method onNestedPreFling", e);
            return false;
        }
    }

    public static void onNestedPreScroll(@kya ViewParent viewParent, @kya View view, int i, int i2, @kya int[] iArr) {
        onNestedPreScroll(viewParent, view, i, i2, iArr, 0);
    }

    public static void onNestedScroll(@kya ViewParent viewParent, @kya View view, int i, int i2, int i3, int i4) {
        onNestedScroll(viewParent, view, i, i2, i3, i4, 0, getTempNestedScrollConsumed());
    }

    public static void onNestedScrollAccepted(@kya ViewParent viewParent, @kya View view, @kya View view2, int i) {
        onNestedScrollAccepted(viewParent, view, view2, i, 0);
    }

    public static boolean onStartNestedScroll(@kya ViewParent viewParent, @kya View view, @kya View view2, int i) {
        return onStartNestedScroll(viewParent, view, view2, i, 0);
    }

    public static void onStopNestedScroll(@kya ViewParent viewParent, @kya View view) {
        onStopNestedScroll(viewParent, view, 0);
    }

    @Deprecated
    public static boolean requestSendAccessibilityEvent(ViewParent viewParent, View view, AccessibilityEvent accessibilityEvent) {
        return viewParent.requestSendAccessibilityEvent(view, accessibilityEvent);
    }

    public static void onNestedPreScroll(@kya ViewParent viewParent, @kya View view, int i, int i2, @kya int[] iArr, int i3) {
        if (viewParent instanceof aua) {
            ((aua) viewParent).onNestedPreScroll(view, i, i2, iArr, i3);
            return;
        }
        if (i3 == 0) {
            try {
                a.c(viewParent, view, i, i2, iArr);
            } catch (AbstractMethodError e) {
                Log.e(a, "ViewParent " + viewParent + " does not implement interface method onNestedPreScroll", e);
            }
        }
    }

    public static void onNestedScrollAccepted(@kya ViewParent viewParent, @kya View view, @kya View view2, int i, int i2) {
        if (viewParent instanceof aua) {
            ((aua) viewParent).onNestedScrollAccepted(view, view2, i, i2);
            return;
        }
        if (i2 == 0) {
            try {
                a.e(viewParent, view, view2, i);
            } catch (AbstractMethodError e) {
                Log.e(a, "ViewParent " + viewParent + " does not implement interface method onNestedScrollAccepted", e);
            }
        }
    }

    public static boolean onStartNestedScroll(@kya ViewParent viewParent, @kya View view, @kya View view2, int i, int i2) {
        if (viewParent instanceof aua) {
            return ((aua) viewParent).onStartNestedScroll(view, view2, i, i2);
        }
        if (i2 != 0) {
            return false;
        }
        try {
            return a.f(viewParent, view, view2, i);
        } catch (AbstractMethodError e) {
            Log.e(a, "ViewParent " + viewParent + " does not implement interface method onStartNestedScroll", e);
            return false;
        }
    }

    public static void onStopNestedScroll(@kya ViewParent viewParent, @kya View view, int i) {
        if (viewParent instanceof aua) {
            ((aua) viewParent).onStopNestedScroll(view, i);
            return;
        }
        if (i == 0) {
            try {
                a.g(viewParent, view);
            } catch (AbstractMethodError e) {
                Log.e(a, "ViewParent " + viewParent + " does not implement interface method onStopNestedScroll", e);
            }
        }
    }

    public static void onNestedScroll(@kya ViewParent viewParent, @kya View view, int i, int i2, int i3, int i4, int i5) {
        onNestedScroll(viewParent, view, i, i2, i3, i4, i5, getTempNestedScrollConsumed());
    }

    public static void onNestedScroll(@kya ViewParent viewParent, @kya View view, int i, int i2, int i3, int i4, int i5, @kya int[] iArr) {
        if (viewParent instanceof bua) {
            ((bua) viewParent).onNestedScroll(view, i, i2, i3, i4, i5, iArr);
            return;
        }
        iArr[0] = iArr[0] + i3;
        iArr[1] = iArr[1] + i4;
        if (viewParent instanceof aua) {
            ((aua) viewParent).onNestedScroll(view, i, i2, i3, i4, i5);
            return;
        }
        if (i5 == 0) {
            try {
                a.d(viewParent, view, i, i2, i3, i4);
            } catch (AbstractMethodError e) {
                Log.e(a, "ViewParent " + viewParent + " does not implement interface method onNestedScroll", e);
            }
        }
    }
}
