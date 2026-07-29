package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import defpackage.fpd;
import defpackage.j9h;
import defpackage.kya;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class m extends e implements SubMenu {
    public e Q;
    public h R;

    public m(Context context, e eVar, h hVar) {
        super(context);
        this.Q = eVar;
        this.R = hVar;
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean b(@kya e eVar, @kya MenuItem menuItem) {
        return super.b(eVar, menuItem) || this.Q.b(eVar, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean collapseItemActionView(h hVar) {
        return this.Q.collapseItemActionView(hVar);
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean expandItemActionView(h hVar) {
        return this.Q.expandItemActionView(hVar);
    }

    @Override // androidx.appcompat.view.menu.e
    public String getActionViewStatesKey() {
        h hVar = this.R;
        int itemId = hVar != null ? hVar.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.getActionViewStatesKey() + j9h.c + itemId;
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.R;
    }

    public Menu getParentMenu() {
        return this.Q;
    }

    @Override // androidx.appcompat.view.menu.e
    public e getRootMenu() {
        return this.Q.getRootMenu();
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean isGroupDividerEnabled() {
        return this.Q.isGroupDividerEnabled();
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean isQwertyMode() {
        return this.Q.isQwertyMode();
    }

    @Override // androidx.appcompat.view.menu.e
    public boolean isShortcutsVisible() {
        return this.Q.isShortcutsVisible();
    }

    @Override // androidx.appcompat.view.menu.e
    public void setCallback(e.a aVar) {
        this.Q.setCallback(aVar);
    }

    @Override // androidx.appcompat.view.menu.e, defpackage.xqf, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.Q.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.k(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.m(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.n(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.R.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.e, android.view.Menu
    public void setQwertyMode(boolean z) {
        this.Q.setQwertyMode(z);
    }

    @Override // androidx.appcompat.view.menu.e
    public void setShortcutsVisible(boolean z) {
        this.Q.setShortcutsVisible(z);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i) {
        return (SubMenu) super.j(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i) {
        return (SubMenu) super.l(i);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i) {
        this.R.setIcon(i);
        return this;
    }
}
