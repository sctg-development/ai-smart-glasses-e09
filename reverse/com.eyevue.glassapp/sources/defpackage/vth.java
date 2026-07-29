package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class vth {
    public static final String b = "WindowInsetsCompat";

    @kya
    public static final vth c;
    public final l a;

    @smd(21)
    @nrf({"SoonBlockedPrivateApi"})
    public static class a {
        public static Field a;
        public static Field b;
        public static Field c;
        public static boolean d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                c = declaredField3;
                declaredField3.setAccessible(true);
                d = true;
            } catch (ReflectiveOperationException e) {
                Log.w(vth.b, "Failed to get visible insets from AttachInfo " + e.getMessage(), e);
            }
        }

        private a() {
        }

        @l1b
        public static vth getRootWindowInsets(@kya View view) {
            if (d && view.isAttachedToWindow()) {
                try {
                    Object obj = a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) b.get(obj);
                        Rect rect2 = (Rect) c.get(obj);
                        if (rect != null && rect2 != null) {
                            vth vthVarBuild = new b().setStableInsets(yr7.of(rect)).setSystemWindowInsets(yr7.of(rect2)).build();
                            vthVarBuild.e(vthVarBuild);
                            vthVarBuild.a(view.getRootView());
                            return vthVarBuild;
                        }
                    }
                } catch (IllegalAccessException e) {
                    Log.w(vth.b, "Failed to get insets from AttachInfo. " + e.getMessage(), e);
                }
            }
            return null;
        }
    }

    @smd(30)
    public static class e extends d {
        public e() {
        }

        @Override // vth.f
        public void d(int i, @kya yr7 yr7Var) {
            this.c.setInsets(n.a(i), yr7Var.toPlatformInsets());
        }

        @Override // vth.f
        public void e(int i, @kya yr7 yr7Var) {
            this.c.setInsetsIgnoringVisibility(n.a(i), yr7Var.toPlatformInsets());
        }

        @Override // vth.f
        public void k(int i, boolean z) {
            this.c.setVisible(n.a(i), z);
        }

        public e(@kya vth vthVar) {
            super(vthVar);
        }
    }

    public static class f {
        public final vth a;
        public yr7[] b;

        public f() {
            this(new vth((vth) null));
        }

        public final void a() {
            yr7[] yr7VarArr = this.b;
            if (yr7VarArr != null) {
                yr7 insets = yr7VarArr[m.b(1)];
                yr7 insets2 = this.b[m.b(2)];
                if (insets2 == null) {
                    insets2 = this.a.getInsets(2);
                }
                if (insets == null) {
                    insets = this.a.getInsets(1);
                }
                i(yr7.max(insets, insets2));
                yr7 yr7Var = this.b[m.b(16)];
                if (yr7Var != null) {
                    h(yr7Var);
                }
                yr7 yr7Var2 = this.b[m.b(32)];
                if (yr7Var2 != null) {
                    f(yr7Var2);
                }
                yr7 yr7Var3 = this.b[m.b(64)];
                if (yr7Var3 != null) {
                    j(yr7Var3);
                }
            }
        }

        @kya
        public vth b() {
            a();
            return this.a;
        }

        public void c(@l1b l84 l84Var) {
        }

        public void d(int i, @kya yr7 yr7Var) {
            if (this.b == null) {
                this.b = new yr7[9];
            }
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    this.b[m.b(i2)] = yr7Var;
                }
            }
        }

        public void e(int i, @kya yr7 yr7Var) {
            if (i == 8) {
                throw new IllegalArgumentException("Ignoring visibility inset not available for IME");
            }
        }

        public void f(@kya yr7 yr7Var) {
        }

        public void g(@kya yr7 yr7Var) {
        }

        public void h(@kya yr7 yr7Var) {
        }

        public void i(@kya yr7 yr7Var) {
        }

        public void j(@kya yr7 yr7Var) {
        }

        public void k(int i, boolean z) {
        }

        public f(@kya vth vthVar) {
            this.a = vthVar;
        }
    }

    @smd(20)
    public static class g extends l {
        public static boolean h = false;
        public static Method i;
        public static Class<?> j;
        public static Field k;
        public static Field l;

        @kya
        public final WindowInsets c;
        public yr7[] d;
        public yr7 e;
        public vth f;
        public yr7 g;

        public g(@kya vth vthVar, @kya WindowInsets windowInsets) {
            super(vthVar);
            this.e = null;
            this.c = windowInsets;
        }

        private yr7 getRootStableInsets() {
            vth vthVar = this.f;
            return vthVar != null ? vthVar.getStableInsets() : yr7.e;
        }

        @l1b
        private yr7 getVisibleInsets(@kya View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!h) {
                loadReflectionField();
            }
            Method method = i;
            if (method != null && j != null && k != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        Log.w(vth.b, "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) k.get(l.get(objInvoke));
                    if (rect != null) {
                        return yr7.of(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e) {
                    Log.e(vth.b, "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }

        @nrf({"PrivateApi"})
        private static void loadReflectionField() {
            try {
                i = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                j = cls;
                k = cls.getDeclaredField("mVisibleInsets");
                l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                k.setAccessible(true);
                l.setAccessible(true);
            } catch (ReflectiveOperationException e) {
                Log.e(vth.b, "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
            h = true;
        }

        @Override // vth.l
        public void d(@kya View view) {
            yr7 visibleInsets = getVisibleInsets(view);
            if (visibleInsets == null) {
                visibleInsets = yr7.e;
            }
            o(visibleInsets);
        }

        @Override // vth.l
        public void e(@kya vth vthVar) {
            vthVar.e(this.f);
            vthVar.d(this.g);
        }

        @Override // vth.l
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.g, ((g) obj).g);
            }
            return false;
        }

        @Override // vth.l
        @kya
        public yr7 getInsets(int i2) {
            return getInsets(i2, false);
        }

        @Override // vth.l
        @kya
        public yr7 getInsetsIgnoringVisibility(int i2) {
            return getInsets(i2, true);
        }

        @Override // vth.l
        @nrf({"WrongConstant"})
        public boolean isVisible(int i2) {
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i2 & i3) != 0 && !r(i3)) {
                    return false;
                }
            }
            return true;
        }

        @Override // vth.l
        @kya
        public final yr7 j() {
            if (this.e == null) {
                this.e = yr7.of(this.c.getSystemWindowInsetLeft(), this.c.getSystemWindowInsetTop(), this.c.getSystemWindowInsetRight(), this.c.getSystemWindowInsetBottom());
            }
            return this.e;
        }

        @Override // vth.l
        @kya
        public vth l(int i2, int i3, int i4, int i5) {
            b bVar = new b(vth.toWindowInsetsCompat(this.c));
            bVar.setSystemWindowInsets(vth.b(j(), i2, i3, i4, i5));
            bVar.setStableInsets(vth.b(h(), i2, i3, i4, i5));
            return bVar.build();
        }

        @Override // vth.l
        public boolean n() {
            return this.c.isRound();
        }

        @Override // vth.l
        public void o(@kya yr7 yr7Var) {
            this.g = yr7Var;
        }

        @Override // vth.l
        public void p(@l1b vth vthVar) {
            this.f = vthVar;
        }

        @kya
        public yr7 q(int i2, boolean z) {
            yr7 stableInsets;
            int i3;
            if (i2 == 1) {
                return z ? yr7.of(0, Math.max(getRootStableInsets().b, j().b), 0, 0) : yr7.of(0, j().b, 0, 0);
            }
            if (i2 == 2) {
                if (z) {
                    yr7 rootStableInsets = getRootStableInsets();
                    yr7 yr7VarH = h();
                    return yr7.of(Math.max(rootStableInsets.a, yr7VarH.a), 0, Math.max(rootStableInsets.c, yr7VarH.c), Math.max(rootStableInsets.d, yr7VarH.d));
                }
                yr7 yr7VarJ = j();
                vth vthVar = this.f;
                stableInsets = vthVar != null ? vthVar.getStableInsets() : null;
                int iMin = yr7VarJ.d;
                if (stableInsets != null) {
                    iMin = Math.min(iMin, stableInsets.d);
                }
                return yr7.of(yr7VarJ.a, 0, yr7VarJ.c, iMin);
            }
            if (i2 != 8) {
                if (i2 == 16) {
                    return i();
                }
                if (i2 == 32) {
                    return g();
                }
                if (i2 == 64) {
                    return k();
                }
                if (i2 != 128) {
                    return yr7.e;
                }
                vth vthVar2 = this.f;
                l84 displayCutout = vthVar2 != null ? vthVar2.getDisplayCutout() : f();
                return displayCutout != null ? yr7.of(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom()) : yr7.e;
            }
            yr7[] yr7VarArr = this.d;
            stableInsets = yr7VarArr != null ? yr7VarArr[m.b(8)] : null;
            if (stableInsets != null) {
                return stableInsets;
            }
            yr7 yr7VarJ2 = j();
            yr7 rootStableInsets2 = getRootStableInsets();
            int i4 = yr7VarJ2.d;
            if (i4 > rootStableInsets2.d) {
                return yr7.of(0, 0, 0, i4);
            }
            yr7 yr7Var = this.g;
            return (yr7Var == null || yr7Var.equals(yr7.e) || (i3 = this.g.d) <= rootStableInsets2.d) ? yr7.e : yr7.of(0, 0, 0, i3);
        }

        public boolean r(int i2) {
            if (i2 != 1 && i2 != 2) {
                if (i2 == 4) {
                    return false;
                }
                if (i2 != 8 && i2 != 128) {
                    return true;
                }
            }
            return !q(i2, false).equals(yr7.e);
        }

        @Override // vth.l
        public void setOverriddenInsets(yr7[] yr7VarArr) {
            this.d = yr7VarArr;
        }

        @kya
        @nrf({"WrongConstant"})
        private yr7 getInsets(int i2, boolean z) {
            yr7 yr7VarMax = yr7.e;
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i2 & i3) != 0) {
                    yr7VarMax = yr7.max(yr7VarMax, q(i3, z));
                }
            }
            return yr7VarMax;
        }

        public g(@kya vth vthVar, @kya g gVar) {
            this(vthVar, new WindowInsets(gVar.c));
        }
    }

    @smd(28)
    public static class i extends h {
        public i(@kya vth vthVar, @kya WindowInsets windowInsets) {
            super(vthVar, windowInsets);
        }

        @Override // vth.l
        @kya
        public vth a() {
            return vth.toWindowInsetsCompat(this.c.consumeDisplayCutout());
        }

        @Override // vth.g, vth.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.c, iVar.c) && Objects.equals(this.g, iVar.g);
        }

        @Override // vth.l
        @l1b
        public l84 f() {
            return l84.b(this.c.getDisplayCutout());
        }

        @Override // vth.l
        public int hashCode() {
            return this.c.hashCode();
        }

        public i(@kya vth vthVar, @kya i iVar) {
            super(vthVar, iVar);
        }
    }

    @smd(30)
    public static class k extends j {

        @kya
        public static final vth q = vth.toWindowInsetsCompat(WindowInsets.CONSUMED);

        public k(@kya vth vthVar, @kya WindowInsets windowInsets) {
            super(vthVar, windowInsets);
        }

        @Override // vth.g, vth.l
        public final void d(@kya View view) {
        }

        @Override // vth.g, vth.l
        @kya
        public yr7 getInsets(int i) {
            return yr7.toCompatInsets(this.c.getInsets(n.a(i)));
        }

        @Override // vth.g, vth.l
        @kya
        public yr7 getInsetsIgnoringVisibility(int i) {
            return yr7.toCompatInsets(this.c.getInsetsIgnoringVisibility(n.a(i)));
        }

        @Override // vth.g, vth.l
        public boolean isVisible(int i) {
            return this.c.isVisible(n.a(i));
        }

        public k(@kya vth vthVar, @kya k kVar) {
            super(vthVar, kVar);
        }
    }

    public static class l {

        @kya
        public static final vth b = new b().build().consumeDisplayCutout().consumeStableInsets().consumeSystemWindowInsets();
        public final vth a;

        public l(@kya vth vthVar) {
            this.a = vthVar;
        }

        @kya
        public vth a() {
            return this.a;
        }

        @kya
        public vth b() {
            return this.a;
        }

        @kya
        public vth c() {
            return this.a;
        }

        public void d(@kya View view) {
        }

        public void e(@kya vth vthVar) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return n() == lVar.n() && m() == lVar.m() && w3b.equals(j(), lVar.j()) && w3b.equals(h(), lVar.h()) && w3b.equals(f(), lVar.f());
        }

        @l1b
        public l84 f() {
            return null;
        }

        @kya
        public yr7 g() {
            return j();
        }

        @kya
        public yr7 getInsets(int i) {
            return yr7.e;
        }

        @kya
        public yr7 getInsetsIgnoringVisibility(int i) {
            if ((i & 8) == 0) {
                return yr7.e;
            }
            throw new IllegalArgumentException("Unable to query the maximum insets for IME");
        }

        @kya
        public yr7 h() {
            return yr7.e;
        }

        public int hashCode() {
            return w3b.hash(Boolean.valueOf(n()), Boolean.valueOf(m()), j(), h(), f());
        }

        @kya
        public yr7 i() {
            return j();
        }

        public boolean isVisible(int i) {
            return true;
        }

        @kya
        public yr7 j() {
            return yr7.e;
        }

        @kya
        public yr7 k() {
            return j();
        }

        @kya
        public vth l(int i, int i2, int i3, int i4) {
            return b;
        }

        public boolean m() {
            return false;
        }

        public boolean n() {
            return false;
        }

        public void o(@kya yr7 yr7Var) {
        }

        public void p(@l1b vth vthVar) {
        }

        public void setOverriddenInsets(yr7[] yr7VarArr) {
        }

        public void setStableInsets(yr7 yr7Var) {
        }
    }

    public static final class m {
        public static final int a = 1;
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 4;
        public static final int e = 8;
        public static final int f = 16;
        public static final int g = 32;
        public static final int h = 64;
        public static final int i = 128;
        public static final int j = 256;
        public static final int k = 9;
        public static final int l = 256;

        @fpd({fpd.a.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        private m() {
        }

        @fpd({fpd.a.LIBRARY_GROUP})
        @nrf({"WrongConstant"})
        public static int a() {
            return -1;
        }

        public static int b(int i2) {
            if (i2 == 1) {
                return 0;
            }
            if (i2 == 2) {
                return 1;
            }
            if (i2 == 4) {
                return 2;
            }
            if (i2 == 8) {
                return 3;
            }
            if (i2 == 16) {
                return 4;
            }
            if (i2 == 32) {
                return 5;
            }
            if (i2 == 64) {
                return 6;
            }
            if (i2 == 128) {
                return 7;
            }
            if (i2 == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i2);
        }

        public static int captionBar() {
            return 4;
        }

        public static int displayCutout() {
            return 128;
        }

        public static int ime() {
            return 8;
        }

        public static int mandatorySystemGestures() {
            return 32;
        }

        public static int navigationBars() {
            return 2;
        }

        public static int statusBars() {
            return 1;
        }

        public static int systemBars() {
            return 7;
        }

        public static int systemGestures() {
            return 16;
        }

        public static int tappableElement() {
            return 64;
        }
    }

    @smd(30)
    public static final class n {
        private n() {
        }

        public static int a(int i) {
            int iStatusBars;
            int i2 = 0;
            for (int i3 = 1; i3 <= 256; i3 <<= 1) {
                if ((i & i3) != 0) {
                    if (i3 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i3 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i3 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i3 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i3 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i3 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i3 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i3 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i2 |= iStatusBars;
                }
            }
            return i2;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            c = k.q;
        } else {
            c = l.b;
        }
    }

    @smd(20)
    private vth(@kya WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            this.a = new k(this, windowInsets);
            return;
        }
        if (i2 >= 29) {
            this.a = new j(this, windowInsets);
        } else if (i2 >= 28) {
            this.a = new i(this, windowInsets);
        } else {
            this.a = new h(this, windowInsets);
        }
    }

    public static yr7 b(@kya yr7 yr7Var, int i2, int i3, int i4, int i5) {
        int iMax = Math.max(0, yr7Var.a - i2);
        int iMax2 = Math.max(0, yr7Var.b - i3);
        int iMax3 = Math.max(0, yr7Var.c - i4);
        int iMax4 = Math.max(0, yr7Var.d - i5);
        return (iMax == i2 && iMax2 == i3 && iMax3 == i4 && iMax4 == i5) ? yr7Var : yr7.of(iMax, iMax2, iMax3, iMax4);
    }

    @kya
    @smd(20)
    public static vth toWindowInsetsCompat(@kya WindowInsets windowInsets) {
        return toWindowInsetsCompat(windowInsets, null);
    }

    public void a(@kya View view) {
        this.a.d(view);
    }

    public void c(yr7[] yr7VarArr) {
        this.a.setOverriddenInsets(yr7VarArr);
    }

    @kya
    @Deprecated
    public vth consumeDisplayCutout() {
        return this.a.a();
    }

    @kya
    @Deprecated
    public vth consumeStableInsets() {
        return this.a.b();
    }

    @kya
    @Deprecated
    public vth consumeSystemWindowInsets() {
        return this.a.c();
    }

    public void d(@kya yr7 yr7Var) {
        this.a.o(yr7Var);
    }

    public void e(@l1b vth vthVar) {
        this.a.p(vthVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vth) {
            return w3b.equals(this.a, ((vth) obj).a);
        }
        return false;
    }

    public void f(@l1b yr7 yr7Var) {
        this.a.setStableInsets(yr7Var);
    }

    @l1b
    public l84 getDisplayCutout() {
        return this.a.f();
    }

    @kya
    public yr7 getInsets(int i2) {
        return this.a.getInsets(i2);
    }

    @kya
    public yr7 getInsetsIgnoringVisibility(int i2) {
        return this.a.getInsetsIgnoringVisibility(i2);
    }

    @kya
    @Deprecated
    public yr7 getMandatorySystemGestureInsets() {
        return this.a.g();
    }

    @Deprecated
    public int getStableInsetBottom() {
        return this.a.h().d;
    }

    @Deprecated
    public int getStableInsetLeft() {
        return this.a.h().a;
    }

    @Deprecated
    public int getStableInsetRight() {
        return this.a.h().c;
    }

    @Deprecated
    public int getStableInsetTop() {
        return this.a.h().b;
    }

    @kya
    @Deprecated
    public yr7 getStableInsets() {
        return this.a.h();
    }

    @kya
    @Deprecated
    public yr7 getSystemGestureInsets() {
        return this.a.i();
    }

    @Deprecated
    public int getSystemWindowInsetBottom() {
        return this.a.j().d;
    }

    @Deprecated
    public int getSystemWindowInsetLeft() {
        return this.a.j().a;
    }

    @Deprecated
    public int getSystemWindowInsetRight() {
        return this.a.j().c;
    }

    @Deprecated
    public int getSystemWindowInsetTop() {
        return this.a.j().b;
    }

    @kya
    @Deprecated
    public yr7 getSystemWindowInsets() {
        return this.a.j();
    }

    @kya
    @Deprecated
    public yr7 getTappableElementInsets() {
        return this.a.k();
    }

    public boolean hasInsets() {
        yr7 insets = getInsets(m.a());
        yr7 yr7Var = yr7.e;
        return (insets.equals(yr7Var) && getInsetsIgnoringVisibility(m.a() ^ m.ime()).equals(yr7Var) && getDisplayCutout() == null) ? false : true;
    }

    @Deprecated
    public boolean hasStableInsets() {
        return !this.a.h().equals(yr7.e);
    }

    @Deprecated
    public boolean hasSystemWindowInsets() {
        return !this.a.j().equals(yr7.e);
    }

    public int hashCode() {
        l lVar = this.a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    @kya
    public vth inset(@kya yr7 yr7Var) {
        return inset(yr7Var.a, yr7Var.b, yr7Var.c, yr7Var.d);
    }

    public boolean isConsumed() {
        return this.a.m();
    }

    public boolean isRound() {
        return this.a.n();
    }

    public boolean isVisible(int i2) {
        return this.a.isVisible(i2);
    }

    @kya
    @Deprecated
    public vth replaceSystemWindowInsets(int i2, int i3, int i4, int i5) {
        return new b(this).setSystemWindowInsets(yr7.of(i2, i3, i4, i5)).build();
    }

    @smd(20)
    @l1b
    public WindowInsets toWindowInsets() {
        l lVar = this.a;
        if (lVar instanceof g) {
            return ((g) lVar).c;
        }
        return null;
    }

    @smd(api = 20)
    public static class c extends f {
        public static Field e = null;
        public static boolean f = false;
        public static Constructor<WindowInsets> g = null;
        public static boolean h = false;
        public WindowInsets c;
        public yr7 d;

        public c() {
            this.c = createWindowInsetsInstance();
        }

        @l1b
        private static WindowInsets createWindowInsetsInstance() {
            if (!f) {
                try {
                    e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e2) {
                    Log.i(vth.b, "Could not retrieve WindowInsets.CONSUMED field", e2);
                }
                f = true;
            }
            Field field = e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e3) {
                    Log.i(vth.b, "Could not get value from WindowInsets.CONSUMED field", e3);
                }
            }
            if (!h) {
                try {
                    g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e4) {
                    Log.i(vth.b, "Could not retrieve WindowInsets(Rect) constructor", e4);
                }
                h = true;
            }
            Constructor<WindowInsets> constructor = g;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e5) {
                    Log.i(vth.b, "Could not invoke WindowInsets(Rect) constructor", e5);
                }
            }
            return null;
        }

        @Override // vth.f
        @kya
        public vth b() {
            a();
            vth windowInsetsCompat = vth.toWindowInsetsCompat(this.c);
            windowInsetsCompat.c(this.b);
            windowInsetsCompat.f(this.d);
            return windowInsetsCompat;
        }

        @Override // vth.f
        public void g(@l1b yr7 yr7Var) {
            this.d = yr7Var;
        }

        @Override // vth.f
        public void i(@kya yr7 yr7Var) {
            WindowInsets windowInsets = this.c;
            if (windowInsets != null) {
                this.c = windowInsets.replaceSystemWindowInsets(yr7Var.a, yr7Var.b, yr7Var.c, yr7Var.d);
            }
        }

        public c(@kya vth vthVar) {
            super(vthVar);
            this.c = vthVar.toWindowInsets();
        }
    }

    @smd(api = 29)
    public static class d extends f {
        public final WindowInsets.Builder c;

        public d() {
            this.c = euh.a();
        }

        @Override // vth.f
        @kya
        public vth b() {
            a();
            vth windowInsetsCompat = vth.toWindowInsetsCompat(this.c.build());
            windowInsetsCompat.c(this.b);
            return windowInsetsCompat;
        }

        @Override // vth.f
        public void c(@l1b l84 l84Var) {
            this.c.setDisplayCutout(l84Var != null ? l84Var.a() : null);
        }

        @Override // vth.f
        public void f(@kya yr7 yr7Var) {
            this.c.setMandatorySystemGestureInsets(yr7Var.toPlatformInsets());
        }

        @Override // vth.f
        public void g(@kya yr7 yr7Var) {
            this.c.setStableInsets(yr7Var.toPlatformInsets());
        }

        @Override // vth.f
        public void h(@kya yr7 yr7Var) {
            this.c.setSystemGestureInsets(yr7Var.toPlatformInsets());
        }

        @Override // vth.f
        public void i(@kya yr7 yr7Var) {
            this.c.setSystemWindowInsets(yr7Var.toPlatformInsets());
        }

        @Override // vth.f
        public void j(@kya yr7 yr7Var) {
            this.c.setTappableElementInsets(yr7Var.toPlatformInsets());
        }

        public d(@kya vth vthVar) {
            WindowInsets.Builder builderA;
            super(vthVar);
            WindowInsets windowInsets = vthVar.toWindowInsets();
            if (windowInsets != null) {
                builderA = duh.a(windowInsets);
            } else {
                builderA = euh.a();
            }
            this.c = builderA;
        }
    }

    @smd(21)
    public static class h extends g {
        public yr7 m;

        public h(@kya vth vthVar, @kya WindowInsets windowInsets) {
            super(vthVar, windowInsets);
            this.m = null;
        }

        @Override // vth.l
        @kya
        public vth b() {
            return vth.toWindowInsetsCompat(this.c.consumeStableInsets());
        }

        @Override // vth.l
        @kya
        public vth c() {
            return vth.toWindowInsetsCompat(this.c.consumeSystemWindowInsets());
        }

        @Override // vth.l
        @kya
        public final yr7 h() {
            if (this.m == null) {
                this.m = yr7.of(this.c.getStableInsetLeft(), this.c.getStableInsetTop(), this.c.getStableInsetRight(), this.c.getStableInsetBottom());
            }
            return this.m;
        }

        @Override // vth.l
        public boolean m() {
            return this.c.isConsumed();
        }

        @Override // vth.l
        public void setStableInsets(@l1b yr7 yr7Var) {
            this.m = yr7Var;
        }

        public h(@kya vth vthVar, @kya h hVar) {
            super(vthVar, hVar);
            this.m = null;
            this.m = hVar.m;
        }
    }

    @kya
    @smd(20)
    public static vth toWindowInsetsCompat(@kya WindowInsets windowInsets, @l1b View view) {
        vth vthVar = new vth((WindowInsets) fqc.checkNotNull(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            vthVar.e(vfh.getRootWindowInsets(view));
            vthVar.a(view.getRootView());
        }
        return vthVar;
    }

    @kya
    public vth inset(@nu7(from = 0) int i2, @nu7(from = 0) int i3, @nu7(from = 0) int i4, @nu7(from = 0) int i5) {
        return this.a.l(i2, i3, i4, i5);
    }

    @smd(29)
    public static class j extends i {
        public yr7 n;
        public yr7 o;
        public yr7 p;

        public j(@kya vth vthVar, @kya WindowInsets windowInsets) {
            super(vthVar, windowInsets);
            this.n = null;
            this.o = null;
            this.p = null;
        }

        @Override // vth.l
        @kya
        public yr7 g() {
            if (this.o == null) {
                this.o = yr7.toCompatInsets(this.c.getMandatorySystemGestureInsets());
            }
            return this.o;
        }

        @Override // vth.l
        @kya
        public yr7 i() {
            if (this.n == null) {
                this.n = yr7.toCompatInsets(this.c.getSystemGestureInsets());
            }
            return this.n;
        }

        @Override // vth.l
        @kya
        public yr7 k() {
            if (this.p == null) {
                this.p = yr7.toCompatInsets(this.c.getTappableElementInsets());
            }
            return this.p;
        }

        @Override // vth.g, vth.l
        @kya
        public vth l(int i, int i2, int i3, int i4) {
            return vth.toWindowInsetsCompat(this.c.inset(i, i2, i3, i4));
        }

        @Override // vth.h, vth.l
        public void setStableInsets(@l1b yr7 yr7Var) {
        }

        public j(@kya vth vthVar, @kya j jVar) {
            super(vthVar, jVar);
            this.n = null;
            this.o = null;
            this.p = null;
        }
    }

    @kya
    @Deprecated
    public vth replaceSystemWindowInsets(@kya Rect rect) {
        return new b(this).setSystemWindowInsets(yr7.of(rect)).build();
    }

    public static final class b {
        public final f a;

        public b() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.a = new e();
            } else if (i >= 29) {
                this.a = new d();
            } else {
                this.a = new c();
            }
        }

        @kya
        public vth build() {
            return this.a.b();
        }

        @kya
        public b setDisplayCutout(@l1b l84 l84Var) {
            this.a.c(l84Var);
            return this;
        }

        @kya
        public b setInsets(int i, @kya yr7 yr7Var) {
            this.a.d(i, yr7Var);
            return this;
        }

        @kya
        public b setInsetsIgnoringVisibility(int i, @kya yr7 yr7Var) {
            this.a.e(i, yr7Var);
            return this;
        }

        @kya
        @Deprecated
        public b setMandatorySystemGestureInsets(@kya yr7 yr7Var) {
            this.a.f(yr7Var);
            return this;
        }

        @kya
        @Deprecated
        public b setStableInsets(@kya yr7 yr7Var) {
            this.a.g(yr7Var);
            return this;
        }

        @kya
        @Deprecated
        public b setSystemGestureInsets(@kya yr7 yr7Var) {
            this.a.h(yr7Var);
            return this;
        }

        @kya
        @Deprecated
        public b setSystemWindowInsets(@kya yr7 yr7Var) {
            this.a.i(yr7Var);
            return this;
        }

        @kya
        @Deprecated
        public b setTappableElementInsets(@kya yr7 yr7Var) {
            this.a.j(yr7Var);
            return this;
        }

        @kya
        public b setVisible(int i, boolean z) {
            this.a.k(i, z);
            return this;
        }

        public b(@kya vth vthVar) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                this.a = new e(vthVar);
            } else if (i >= 29) {
                this.a = new d(vthVar);
            } else {
                this.a = new c(vthVar);
            }
        }
    }

    public vth(@l1b vth vthVar) {
        if (vthVar != null) {
            l lVar = vthVar.a;
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30 && (lVar instanceof k)) {
                this.a = new k(this, (k) lVar);
            } else if (i2 >= 29 && (lVar instanceof j)) {
                this.a = new j(this, (j) lVar);
            } else if (i2 >= 28 && (lVar instanceof i)) {
                this.a = new i(this, (i) lVar);
            } else if (lVar instanceof h) {
                this.a = new h(this, (h) lVar);
            } else if (lVar instanceof g) {
                this.a = new g(this, (g) lVar);
            } else {
                this.a = new l(this);
            }
            lVar.e(this);
            return;
        }
        this.a = new l(this);
    }
}
