package defpackage;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class l84 {
    public final DisplayCutout a;

    @smd(28)
    public static class a {
        private a() {
        }

        @la4
        public static DisplayCutout a(Rect rect, List<Rect> list) {
            return new DisplayCutout(rect, list);
        }

        @la4
        public static List<Rect> b(DisplayCutout displayCutout) {
            return displayCutout.getBoundingRects();
        }

        @la4
        public static int c(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetBottom();
        }

        @la4
        public static int d(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetLeft();
        }

        @la4
        public static int e(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetRight();
        }

        @la4
        public static int f(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetTop();
        }
    }

    @smd(29)
    public static class b {
        private b() {
        }

        @la4
        public static DisplayCutout a(Insets insets, Rect rect, Rect rect2, Rect rect3, Rect rect4) {
            return new DisplayCutout(insets, rect, rect2, rect3, rect4);
        }
    }

    @smd(30)
    public static class c {
        private c() {
        }

        @la4
        public static DisplayCutout a(Insets insets, Rect rect, Rect rect2, Rect rect3, Rect rect4, Insets insets2) {
            return new DisplayCutout(insets, rect, rect2, rect3, rect4, insets2);
        }

        @la4
        public static Insets b(DisplayCutout displayCutout) {
            return displayCutout.getWaterfallInsets();
        }
    }

    public l84(@l1b Rect rect, @l1b List<Rect> list) {
        this(Build.VERSION.SDK_INT >= 28 ? a.a(rect, list) : null);
    }

    public static l84 b(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new l84(displayCutout);
    }

    private static DisplayCutout constructDisplayCutout(@kya yr7 yr7Var, @l1b Rect rect, @l1b Rect rect2, @l1b Rect rect3, @l1b Rect rect4, @kya yr7 yr7Var2) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            return c.a(yr7Var.toPlatformInsets(), rect, rect2, rect3, rect4, yr7Var2.toPlatformInsets());
        }
        if (i >= 29) {
            return b.a(yr7Var.toPlatformInsets(), rect, rect2, rect3, rect4);
        }
        if (i < 28) {
            return null;
        }
        Rect rect5 = new Rect(yr7Var.a, yr7Var.b, yr7Var.c, yr7Var.d);
        ArrayList arrayList = new ArrayList();
        if (rect != null) {
            arrayList.add(rect);
        }
        if (rect2 != null) {
            arrayList.add(rect2);
        }
        if (rect3 != null) {
            arrayList.add(rect3);
        }
        if (rect4 != null) {
            arrayList.add(rect4);
        }
        return a.a(rect5, arrayList);
    }

    @smd(28)
    public DisplayCutout a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l84.class != obj.getClass()) {
            return false;
        }
        return w3b.equals(this.a, ((l84) obj).a);
    }

    @kya
    public List<Rect> getBoundingRects() {
        return Build.VERSION.SDK_INT >= 28 ? a.b(this.a) : Collections.emptyList();
    }

    public int getSafeInsetBottom() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.c(this.a);
        }
        return 0;
    }

    public int getSafeInsetLeft() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.d(this.a);
        }
        return 0;
    }

    public int getSafeInsetRight() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.e(this.a);
        }
        return 0;
    }

    public int getSafeInsetTop() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.f(this.a);
        }
        return 0;
    }

    @kya
    public yr7 getWaterfallInsets() {
        return Build.VERSION.SDK_INT >= 30 ? yr7.toCompatInsets(c.b(this.a)) : yr7.e;
    }

    public int hashCode() {
        DisplayCutout displayCutout = this.a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    @kya
    public String toString() {
        return "DisplayCutoutCompat{" + this.a + qqh.e;
    }

    public l84(@kya yr7 yr7Var, @l1b Rect rect, @l1b Rect rect2, @l1b Rect rect3, @l1b Rect rect4, @kya yr7 yr7Var2) {
        this(constructDisplayCutout(yr7Var, rect, rect2, rect3, rect4, yr7Var2));
    }

    private l84(DisplayCutout displayCutout) {
        this.a = displayCutout;
    }
}
