package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class cba {
    public static final String a = "MenuItemCompat";

    @Deprecated
    public static final int b = 0;

    @Deprecated
    public static final int c = 1;

    @Deprecated
    public static final int d = 2;

    @Deprecated
    public static final int e = 4;

    @Deprecated
    public static final int f = 8;

    public class a implements MenuItem.OnActionExpandListener {
        public final /* synthetic */ c a;

        public a(c cVar) {
            this.a = cVar;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.a.onMenuItemActionCollapse(menuItem);
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.a.onMenuItemActionExpand(menuItem);
        }
    }

    @smd(26)
    public static class b {
        private b() {
        }

        @la4
        public static int a(MenuItem menuItem) {
            return menuItem.getAlphabeticModifiers();
        }

        @la4
        public static CharSequence b(MenuItem menuItem) {
            return menuItem.getContentDescription();
        }

        @la4
        public static ColorStateList c(MenuItem menuItem) {
            return menuItem.getIconTintList();
        }

        @la4
        public static PorterDuff.Mode d(MenuItem menuItem) {
            return menuItem.getIconTintMode();
        }

        @la4
        public static int e(MenuItem menuItem) {
            return menuItem.getNumericModifiers();
        }

        @la4
        public static CharSequence f(MenuItem menuItem) {
            return menuItem.getTooltipText();
        }

        @la4
        public static MenuItem g(MenuItem menuItem, char c, int i) {
            return menuItem.setAlphabeticShortcut(c, i);
        }

        @la4
        public static MenuItem h(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setContentDescription(charSequence);
        }

        @la4
        public static MenuItem i(MenuItem menuItem, ColorStateList colorStateList) {
            return menuItem.setIconTintList(colorStateList);
        }

        @la4
        public static MenuItem j(MenuItem menuItem, PorterDuff.Mode mode) {
            return menuItem.setIconTintMode(mode);
        }

        @la4
        public static MenuItem k(MenuItem menuItem, char c, int i) {
            return menuItem.setNumericShortcut(c, i);
        }

        @la4
        public static MenuItem l(MenuItem menuItem, char c, char c2, int i, int i2) {
            return menuItem.setShortcut(c, c2, i, i2);
        }

        @la4
        public static MenuItem m(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setTooltipText(charSequence);
        }
    }

    @Deprecated
    public interface c {
        boolean onMenuItemActionCollapse(MenuItem menuItem);

        boolean onMenuItemActionExpand(MenuItem menuItem);
    }

    private cba() {
    }

    @Deprecated
    public static boolean collapseActionView(MenuItem menuItem) {
        return menuItem.collapseActionView();
    }

    @Deprecated
    public static boolean expandActionView(MenuItem menuItem) {
        return menuItem.expandActionView();
    }

    @l1b
    public static y8 getActionProvider(@kya MenuItem menuItem) {
        if (menuItem instanceof zqf) {
            return ((zqf) menuItem).getSupportActionProvider();
        }
        Log.w(a, "getActionProvider: item does not implement SupportMenuItem; returning null");
        return null;
    }

    @Deprecated
    public static View getActionView(MenuItem menuItem) {
        return menuItem.getActionView();
    }

    public static int getAlphabeticModifiers(@kya MenuItem menuItem) {
        return menuItem instanceof zqf ? ((zqf) menuItem).getAlphabeticModifiers() : b.a(menuItem);
    }

    @l1b
    public static CharSequence getContentDescription(@kya MenuItem menuItem) {
        return menuItem instanceof zqf ? ((zqf) menuItem).getContentDescription() : b.b(menuItem);
    }

    @l1b
    public static ColorStateList getIconTintList(@kya MenuItem menuItem) {
        return menuItem instanceof zqf ? ((zqf) menuItem).getIconTintList() : b.c(menuItem);
    }

    @l1b
    public static PorterDuff.Mode getIconTintMode(@kya MenuItem menuItem) {
        return menuItem instanceof zqf ? ((zqf) menuItem).getIconTintMode() : b.d(menuItem);
    }

    public static int getNumericModifiers(@kya MenuItem menuItem) {
        return menuItem instanceof zqf ? ((zqf) menuItem).getNumericModifiers() : b.e(menuItem);
    }

    @l1b
    public static CharSequence getTooltipText(@kya MenuItem menuItem) {
        return menuItem instanceof zqf ? ((zqf) menuItem).getTooltipText() : b.f(menuItem);
    }

    @Deprecated
    public static boolean isActionViewExpanded(MenuItem menuItem) {
        return menuItem.isActionViewExpanded();
    }

    @l1b
    public static MenuItem setActionProvider(@kya MenuItem menuItem, @l1b y8 y8Var) {
        if (menuItem instanceof zqf) {
            return ((zqf) menuItem).setSupportActionProvider(y8Var);
        }
        Log.w(a, "setActionProvider: item does not implement SupportMenuItem; ignoring");
        return menuItem;
    }

    @Deprecated
    public static MenuItem setActionView(MenuItem menuItem, View view) {
        return menuItem.setActionView(view);
    }

    public static void setAlphabeticShortcut(@kya MenuItem menuItem, char c2, int i) {
        if (menuItem instanceof zqf) {
            ((zqf) menuItem).setAlphabeticShortcut(c2, i);
        } else {
            b.g(menuItem, c2, i);
        }
    }

    public static void setContentDescription(@kya MenuItem menuItem, @l1b CharSequence charSequence) {
        if (menuItem instanceof zqf) {
            ((zqf) menuItem).setContentDescription(charSequence);
        } else {
            b.h(menuItem, charSequence);
        }
    }

    public static void setIconTintList(@kya MenuItem menuItem, @l1b ColorStateList colorStateList) {
        if (menuItem instanceof zqf) {
            ((zqf) menuItem).setIconTintList(colorStateList);
        } else {
            b.i(menuItem, colorStateList);
        }
    }

    public static void setIconTintMode(@kya MenuItem menuItem, @l1b PorterDuff.Mode mode) {
        if (menuItem instanceof zqf) {
            ((zqf) menuItem).setIconTintMode(mode);
        } else {
            b.j(menuItem, mode);
        }
    }

    public static void setNumericShortcut(@kya MenuItem menuItem, char c2, int i) {
        if (menuItem instanceof zqf) {
            ((zqf) menuItem).setNumericShortcut(c2, i);
        } else {
            b.k(menuItem, c2, i);
        }
    }

    @Deprecated
    public static MenuItem setOnActionExpandListener(MenuItem menuItem, c cVar) {
        return menuItem.setOnActionExpandListener(new a(cVar));
    }

    public static void setShortcut(@kya MenuItem menuItem, char c2, char c3, int i, int i2) {
        if (menuItem instanceof zqf) {
            ((zqf) menuItem).setShortcut(c2, c3, i, i2);
        } else {
            b.l(menuItem, c2, c3, i, i2);
        }
    }

    @Deprecated
    public static void setShowAsAction(MenuItem menuItem, int i) {
        menuItem.setShowAsAction(i);
    }

    public static void setTooltipText(@kya MenuItem menuItem, @l1b CharSequence charSequence) {
        if (menuItem instanceof zqf) {
            ((zqf) menuItem).setTooltipText(charSequence);
        } else {
            b.m(menuItem, charSequence);
        }
    }

    @Deprecated
    public static MenuItem setActionView(MenuItem menuItem, int i) {
        return menuItem.setActionView(i);
    }
}
