package defpackage;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.LocaleList;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;

/* JADX INFO: loaded from: classes3.dex */
public class r7 {
    public static final int b = -1;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 6;
    public final Object a;

    @smd(21)
    public static class a {
        private a() {
        }

        @la4
        public static void a(AccessibilityWindowInfo accessibilityWindowInfo, Rect rect) {
            accessibilityWindowInfo.getBoundsInScreen(rect);
        }

        @la4
        public static AccessibilityWindowInfo b(AccessibilityWindowInfo accessibilityWindowInfo, int i) {
            return accessibilityWindowInfo.getChild(i);
        }

        @la4
        public static int c(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getChildCount();
        }

        @la4
        public static int d(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getId();
        }

        @la4
        public static int e(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getLayer();
        }

        @la4
        public static AccessibilityWindowInfo f(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getParent();
        }

        @la4
        public static AccessibilityNodeInfo g(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getRoot();
        }

        @la4
        public static int h(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getType();
        }

        @la4
        public static boolean i(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isAccessibilityFocused();
        }

        @la4
        public static boolean j(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isActive();
        }

        @la4
        public static boolean k(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isFocused();
        }

        @la4
        public static AccessibilityWindowInfo l() {
            return AccessibilityWindowInfo.obtain();
        }

        @la4
        public static AccessibilityWindowInfo m(AccessibilityWindowInfo accessibilityWindowInfo) {
            return AccessibilityWindowInfo.obtain(accessibilityWindowInfo);
        }
    }

    @smd(24)
    public static class b {
        private b() {
        }

        @la4
        public static AccessibilityNodeInfo a(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getAnchor();
        }

        @la4
        public static CharSequence b(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getTitle();
        }
    }

    @smd(26)
    public static class c {
        private c() {
        }

        @la4
        public static boolean a(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isInPictureInPictureMode();
        }
    }

    @smd(30)
    public static class d {
        private d() {
        }

        @la4
        public static AccessibilityWindowInfo a() {
            return new AccessibilityWindowInfo();
        }
    }

    @smd(33)
    public static class e {
        private e() {
        }

        @la4
        public static int a(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getDisplayId();
        }

        @la4
        public static void b(AccessibilityWindowInfo accessibilityWindowInfo, Region region) {
            accessibilityWindowInfo.getRegionInScreen(region);
        }

        @la4
        public static i7 getRoot(Object obj, int i) {
            return i7.b(((AccessibilityWindowInfo) obj).getRoot(i));
        }
    }

    @smd(34)
    public static class f {
        private f() {
        }

        @la4
        public static LocaleList a(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getLocales();
        }

        @la4
        public static long getTransitionTimeMillis(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getTransitionTimeMillis();
        }
    }

    public r7() {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = d.a();
        } else {
            this.a = null;
        }
    }

    public static r7 a(Object obj) {
        if (obj != null) {
            return new r7(obj);
        }
        return null;
    }

    @l1b
    public static r7 obtain() {
        return a(a.l());
    }

    private static String typeToString(int i) {
        if (i == 1) {
            return "TYPE_APPLICATION";
        }
        if (i == 2) {
            return "TYPE_INPUT_METHOD";
        }
        if (i != 3) {
            return i != 4 ? "<UNKNOWN>" : "TYPE_ACCESSIBILITY_OVERLAY";
        }
        return "TYPE_SYSTEM";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof r7)) {
            return false;
        }
        r7 r7Var = (r7) obj;
        Object obj2 = this.a;
        if (obj2 == null) {
            return r7Var.a == null;
        }
        return obj2.equals(r7Var.a);
    }

    @l1b
    public i7 getAnchor() {
        return i7.b(b.a((AccessibilityWindowInfo) this.a));
    }

    public void getBoundsInScreen(@kya Rect rect) {
        a.a((AccessibilityWindowInfo) this.a, rect);
    }

    @l1b
    public r7 getChild(int i) {
        return a(a.b((AccessibilityWindowInfo) this.a, i));
    }

    public int getChildCount() {
        return a.c((AccessibilityWindowInfo) this.a);
    }

    public int getDisplayId() {
        if (Build.VERSION.SDK_INT >= 33) {
            return e.a((AccessibilityWindowInfo) this.a);
        }
        return 0;
    }

    public int getId() {
        return a.d((AccessibilityWindowInfo) this.a);
    }

    public int getLayer() {
        return a.e((AccessibilityWindowInfo) this.a);
    }

    @kya
    public t19 getLocales() {
        return Build.VERSION.SDK_INT >= 34 ? t19.wrap(f.a((AccessibilityWindowInfo) this.a)) : t19.getEmptyLocaleList();
    }

    @l1b
    public r7 getParent() {
        return a(a.f((AccessibilityWindowInfo) this.a));
    }

    public void getRegionInScreen(@kya Region region) {
        if (Build.VERSION.SDK_INT >= 33) {
            e.b((AccessibilityWindowInfo) this.a, region);
            return;
        }
        Rect rect = new Rect();
        a.a((AccessibilityWindowInfo) this.a, rect);
        region.set(rect);
    }

    @l1b
    public i7 getRoot() {
        return i7.b(a.g((AccessibilityWindowInfo) this.a));
    }

    @l1b
    public CharSequence getTitle() {
        return b.b((AccessibilityWindowInfo) this.a);
    }

    public long getTransitionTimeMillis() {
        if (Build.VERSION.SDK_INT >= 34) {
            return f.getTransitionTimeMillis((AccessibilityWindowInfo) this.a);
        }
        return 0L;
    }

    public int getType() {
        return a.h((AccessibilityWindowInfo) this.a);
    }

    public int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public boolean isAccessibilityFocused() {
        return a.i((AccessibilityWindowInfo) this.a);
    }

    public boolean isActive() {
        return a.j((AccessibilityWindowInfo) this.a);
    }

    public boolean isFocused() {
        return a.k((AccessibilityWindowInfo) this.a);
    }

    public boolean isInPictureInPictureMode() {
        return c.a((AccessibilityWindowInfo) this.a);
    }

    @Deprecated
    public void recycle() {
    }

    @kya
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Rect rect = new Rect();
        getBoundsInScreen(rect);
        sb.append("AccessibilityWindowInfo[");
        sb.append("id=");
        sb.append(getId());
        sb.append(", type=");
        sb.append(typeToString(getType()));
        sb.append(", layer=");
        sb.append(getLayer());
        sb.append(", bounds=");
        sb.append(rect);
        sb.append(", focused=");
        sb.append(isFocused());
        sb.append(", active=");
        sb.append(isActive());
        sb.append(", hasParent=");
        sb.append(getParent() != null);
        sb.append(", hasChildren=");
        sb.append(getChildCount() > 0);
        sb.append(", transitionTime=");
        sb.append(getTransitionTimeMillis());
        sb.append(", locales=");
        sb.append(getLocales());
        sb.append(g2.l);
        return sb.toString();
    }

    @l1b
    public AccessibilityWindowInfo unwrap() {
        return (AccessibilityWindowInfo) this.a;
    }

    @l1b
    public static r7 obtain(@l1b r7 r7Var) {
        if (r7Var == null) {
            return null;
        }
        return a(a.m((AccessibilityWindowInfo) r7Var.a));
    }

    @l1b
    public i7 getRoot(int i) {
        if (Build.VERSION.SDK_INT >= 33) {
            return e.getRoot(this.a, i);
        }
        return getRoot();
    }

    private r7(Object obj) {
        this.a = obj;
    }
}
