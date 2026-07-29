package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class v8 implements zqf {
    public static final int F = 1;
    public static final int G = 2;
    public static final int H = 4;
    public static final int I = 8;
    public static final int J = 16;
    public final int l;
    public final int m;
    public final int n;
    public CharSequence o;
    public CharSequence p;
    public Intent q;
    public char r;
    public char t;
    public Drawable v;
    public Context w;
    public MenuItem.OnMenuItemClickListener x;
    public CharSequence y;
    public CharSequence z;
    public int s = 4096;
    public int u = 4096;
    public ColorStateList A = null;
    public PorterDuff.Mode B = null;
    public boolean C = false;
    public boolean D = false;
    public int E = 16;

    public v8(Context context, int i, int i2, int i3, int i4, CharSequence charSequence) {
        this.w = context;
        this.l = i2;
        this.m = i;
        this.n = i4;
        this.o = charSequence;
    }

    private void applyIconTint() {
        Drawable drawable = this.v;
        if (drawable != null) {
            if (this.C || this.D) {
                Drawable drawableWrap = mi4.wrap(drawable);
                this.v = drawableWrap;
                Drawable drawableMutate = drawableWrap.mutate();
                this.v = drawableMutate;
                if (this.C) {
                    mi4.setTintList(drawableMutate, this.A);
                }
                if (this.D) {
                    mi4.setTintMode(this.v, this.B);
                }
            }
        }
    }

    @Override // defpackage.zqf, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // defpackage.zqf, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.zqf, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // defpackage.zqf, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.u;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.t;
    }

    @Override // defpackage.zqf, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.y;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.m;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.v;
    }

    @Override // defpackage.zqf, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.A;
    }

    @Override // defpackage.zqf, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.B;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.q;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.l;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // defpackage.zqf, android.view.MenuItem
    public int getNumericModifiers() {
        return this.s;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.r;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.n;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // defpackage.zqf
    public y8 getSupportActionProvider() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.o;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.p;
        return charSequence != null ? charSequence : this.o;
    }

    @Override // defpackage.zqf, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.z;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    public boolean invoke() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.x;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        Intent intent = this.q;
        if (intent == null) {
            return false;
        }
        this.w.startActivity(intent);
        return true;
    }

    @Override // defpackage.zqf, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.E & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.E & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.E & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.E & 8) == 0;
    }

    @Override // defpackage.zqf
    public boolean requiresActionButton() {
        return true;
    }

    @Override // defpackage.zqf
    public boolean requiresOverflow() {
        return false;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.t = Character.toLowerCase(c);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.E = (z ? 1 : 0) | (this.E & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.E = (z ? 2 : 0) | (this.E & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.E = (z ? 16 : 0) | (this.E & (-17));
        return this;
    }

    public v8 setExclusiveCheckable(boolean z) {
        this.E = (z ? 4 : 0) | (this.E & (-5));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.v = drawable;
        applyIconTint();
        return this;
    }

    @Override // defpackage.zqf, android.view.MenuItem
    @kya
    public MenuItem setIconTintList(@l1b ColorStateList colorStateList) {
        this.A = colorStateList;
        this.C = true;
        applyIconTint();
        return this;
    }

    @Override // defpackage.zqf, android.view.MenuItem
    @kya
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.B = mode;
        this.D = true;
        applyIconTint();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.q = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.r = c;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.x = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c, char c2) {
        this.r = c;
        this.t = Character.toLowerCase(c2);
        return this;
    }

    @Override // defpackage.zqf, android.view.MenuItem
    public void setShowAsAction(int i) {
    }

    @Override // defpackage.zqf
    @kya
    public zqf setSupportActionProvider(y8 y8Var) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.p = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        this.E = (this.E & 8) | (z ? 0 : 8);
        return this;
    }

    @Override // defpackage.zqf, android.view.MenuItem
    @kya
    public MenuItem setAlphabeticShortcut(char c, int i) {
        this.t = Character.toLowerCase(c);
        this.u = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // defpackage.zqf, android.view.MenuItem
    @kya
    public zqf setContentDescription(CharSequence charSequence) {
        this.y = charSequence;
        return this;
    }

    @Override // defpackage.zqf, android.view.MenuItem
    @kya
    public MenuItem setNumericShortcut(char c, int i) {
        this.r = c;
        this.s = KeyEvent.normalizeMetaState(i);
        return this;
    }

    @Override // defpackage.zqf, android.view.MenuItem
    @kya
    public zqf setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i) {
        this.o = this.w.getResources().getString(i);
        return this;
    }

    @Override // defpackage.zqf, android.view.MenuItem
    @kya
    public zqf setTooltipText(CharSequence charSequence) {
        this.z = charSequence;
        return this;
    }

    @Override // defpackage.zqf, android.view.MenuItem
    @kya
    public zqf setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i) {
        this.v = gx2.getDrawable(this.w, i);
        applyIconTint();
        return this;
    }

    @Override // defpackage.zqf, android.view.MenuItem
    @kya
    public MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.r = c;
        this.s = KeyEvent.normalizeMetaState(i);
        this.t = Character.toLowerCase(c2);
        this.u = KeyEvent.normalizeMetaState(i2);
        return this;
    }

    @Override // defpackage.zqf, android.view.MenuItem
    @kya
    public zqf setActionView(int i) {
        throw new UnsupportedOperationException();
    }
}
