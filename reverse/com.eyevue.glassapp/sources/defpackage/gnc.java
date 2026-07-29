package defpackage;

import android.view.View;
import android.widget.PopupWindow;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public final class gnc {
    public static final String a = "PopupWindowCompatApi21";
    public static Method b;
    public static boolean c;
    public static Method d;
    public static boolean e;
    public static Field f;
    public static boolean g;

    @smd(23)
    public static class a {
        private a() {
        }

        @la4
        public static boolean a(PopupWindow popupWindow) {
            return popupWindow.getOverlapAnchor();
        }

        @la4
        public static int b(PopupWindow popupWindow) {
            return popupWindow.getWindowLayoutType();
        }

        @la4
        public static void c(PopupWindow popupWindow, boolean z) {
            popupWindow.setOverlapAnchor(z);
        }

        @la4
        public static void d(PopupWindow popupWindow, int i) {
            popupWindow.setWindowLayoutType(i);
        }
    }

    private gnc() {
    }

    public static boolean getOverlapAnchor(@kya PopupWindow popupWindow) {
        return a.a(popupWindow);
    }

    public static int getWindowLayoutType(@kya PopupWindow popupWindow) {
        return a.b(popupWindow);
    }

    public static void setOverlapAnchor(@kya PopupWindow popupWindow, boolean z) {
        a.c(popupWindow, z);
    }

    public static void setWindowLayoutType(@kya PopupWindow popupWindow, int i) {
        a.d(popupWindow, i);
    }

    public static void showAsDropDown(@kya PopupWindow popupWindow, @kya View view, int i, int i2, int i3) {
        popupWindow.showAsDropDown(view, i, i2, i3);
    }
}
