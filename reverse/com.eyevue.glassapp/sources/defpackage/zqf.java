package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public interface zqf extends MenuItem {
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public static final int j = 4;
    public static final int k = 8;

    @Override // android.view.MenuItem
    boolean collapseActionView();

    @Override // android.view.MenuItem
    boolean expandActionView();

    @Override // android.view.MenuItem
    @l1b
    View getActionView();

    @Override // android.view.MenuItem
    int getAlphabeticModifiers();

    @Override // android.view.MenuItem
    @l1b
    CharSequence getContentDescription();

    @Override // android.view.MenuItem
    @l1b
    ColorStateList getIconTintList();

    @Override // android.view.MenuItem
    @l1b
    PorterDuff.Mode getIconTintMode();

    @Override // android.view.MenuItem
    int getNumericModifiers();

    @l1b
    y8 getSupportActionProvider();

    @Override // android.view.MenuItem
    @l1b
    CharSequence getTooltipText();

    @Override // android.view.MenuItem
    boolean isActionViewExpanded();

    boolean requiresActionButton();

    boolean requiresOverflow();

    @Override // android.view.MenuItem
    @kya
    MenuItem setActionView(int i2);

    @Override // android.view.MenuItem
    @kya
    MenuItem setActionView(@l1b View view);

    @Override // android.view.MenuItem
    @kya
    MenuItem setAlphabeticShortcut(char c, int i2);

    @Override // android.view.MenuItem
    @kya
    zqf setContentDescription(@l1b CharSequence charSequence);

    @Override // android.view.MenuItem
    @kya
    MenuItem setIconTintList(@l1b ColorStateList colorStateList);

    @Override // android.view.MenuItem
    @kya
    MenuItem setIconTintMode(@l1b PorterDuff.Mode mode);

    @Override // android.view.MenuItem
    @kya
    MenuItem setNumericShortcut(char c, int i2);

    @Override // android.view.MenuItem
    @kya
    MenuItem setShortcut(char c, char c2, int i2, int i3);

    @Override // android.view.MenuItem
    void setShowAsAction(int i2);

    @Override // android.view.MenuItem
    @kya
    MenuItem setShowAsActionFlags(int i2);

    @kya
    zqf setSupportActionProvider(@l1b y8 y8Var);

    @Override // android.view.MenuItem
    @kya
    zqf setTooltipText(@l1b CharSequence charSequence);
}
