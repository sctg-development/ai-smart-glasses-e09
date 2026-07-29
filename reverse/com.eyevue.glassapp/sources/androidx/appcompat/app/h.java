package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.SpinnerAdapter;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.Toolbar;
import defpackage.fqc;
import defpackage.ik3;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nrf;
import defpackage.vfh;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class h extends androidx.appcompat.app.a {
    public final ik3 i;
    public final Window.Callback j;
    public final AppCompatDelegateImpl.i k;
    public boolean l;
    public boolean m;
    public boolean n;
    public ArrayList<androidx.appcompat.app.a.d> o = new ArrayList<>();
    public final Runnable p = new a();
    public final Toolbar.h q;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.b();
        }
    }

    public class b implements Toolbar.h {
        public b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.h
        public boolean onMenuItemClick(MenuItem menuItem) {
            return h.this.j.onMenuItemSelected(0, menuItem);
        }
    }

    public final class c implements j.a {
        public boolean a;

        public c() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void onCloseMenu(@kya androidx.appcompat.view.menu.e eVar, boolean z) {
            if (this.a) {
                return;
            }
            this.a = true;
            h.this.i.dismissPopupMenus();
            h.this.j.onPanelClosed(108, eVar);
            this.a = false;
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean onOpenSubMenu(@kya androidx.appcompat.view.menu.e eVar) {
            h.this.j.onMenuOpened(108, eVar);
            return true;
        }
    }

    public final class d implements androidx.appcompat.view.menu.e.a {
        public d() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean onMenuItemSelected(@kya androidx.appcompat.view.menu.e eVar, @kya MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void onMenuModeChange(@kya androidx.appcompat.view.menu.e eVar) {
            if (h.this.i.isOverflowMenuShowing()) {
                h.this.j.onPanelClosed(108, eVar);
            } else if (h.this.j.onPreparePanel(0, null, eVar)) {
                h.this.j.onMenuOpened(108, eVar);
            }
        }
    }

    public class e implements AppCompatDelegateImpl.i {
        public e() {
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.i
        public View onCreatePanelView(int i) {
            if (i == 0) {
                return new View(h.this.i.getContext());
            }
            return null;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.i
        public boolean onPreparePanel(int i) {
            if (i != 0) {
                return false;
            }
            h hVar = h.this;
            if (hVar.l) {
                return false;
            }
            hVar.i.setMenuPrepared();
            h.this.l = true;
            return false;
        }
    }

    public h(@kya Toolbar toolbar, @l1b CharSequence charSequence, @kya Window.Callback callback) {
        b bVar = new b();
        this.q = bVar;
        fqc.checkNotNull(toolbar);
        androidx.appcompat.widget.d dVar = new androidx.appcompat.widget.d(toolbar, false);
        this.i = dVar;
        this.j = (Window.Callback) fqc.checkNotNull(callback);
        dVar.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        dVar.setWindowTitle(charSequence);
        this.k = new e();
    }

    private Menu getMenu() {
        if (!this.m) {
            this.i.setMenuCallbacks(new c(), new d());
            this.m = true;
        }
        return this.i.getMenu();
    }

    @Override // androidx.appcompat.app.a
    public void a() {
        this.i.getViewGroup().removeCallbacks(this.p);
    }

    @Override // androidx.appcompat.app.a
    public void addOnMenuVisibilityListener(androidx.appcompat.app.a.d dVar) {
        this.o.add(dVar);
    }

    @Override // androidx.appcompat.app.a
    public void addTab(androidx.appcompat.app.a.f fVar) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public void b() {
        Menu menu = getMenu();
        androidx.appcompat.view.menu.e eVar = menu instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menu : null;
        if (eVar != null) {
            eVar.stopDispatchingItemsChanged();
        }
        try {
            menu.clear();
            if (!this.j.onCreatePanelMenu(0, menu) || !this.j.onPreparePanel(0, null, menu)) {
                menu.clear();
            }
        } finally {
            if (eVar != null) {
                eVar.startDispatchingItemsChanged();
            }
        }
    }

    @Override // androidx.appcompat.app.a
    public boolean closeOptionsMenu() {
        return this.i.hideOverflowMenu();
    }

    @Override // androidx.appcompat.app.a
    public boolean collapseActionView() {
        if (!this.i.hasExpandedActionView()) {
            return false;
        }
        this.i.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void dispatchMenuVisibilityChanged(boolean z) {
        if (z == this.n) {
            return;
        }
        this.n = z;
        int size = this.o.size();
        for (int i = 0; i < size; i++) {
            this.o.get(i).onMenuVisibilityChanged(z);
        }
    }

    @Override // androidx.appcompat.app.a
    public View getCustomView() {
        return this.i.getCustomView();
    }

    @Override // androidx.appcompat.app.a
    public int getDisplayOptions() {
        return this.i.getDisplayOptions();
    }

    @Override // androidx.appcompat.app.a
    public float getElevation() {
        return vfh.getElevation(this.i.getViewGroup());
    }

    @Override // androidx.appcompat.app.a
    public int getHeight() {
        return this.i.getHeight();
    }

    @Override // androidx.appcompat.app.a
    public int getNavigationItemCount() {
        return 0;
    }

    @Override // androidx.appcompat.app.a
    public int getNavigationMode() {
        return 0;
    }

    @Override // androidx.appcompat.app.a
    public int getSelectedNavigationIndex() {
        return -1;
    }

    @Override // androidx.appcompat.app.a
    public androidx.appcompat.app.a.f getSelectedTab() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.a
    public CharSequence getSubtitle() {
        return this.i.getSubtitle();
    }

    @Override // androidx.appcompat.app.a
    public androidx.appcompat.app.a.f getTabAt(int i) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.a
    public int getTabCount() {
        return 0;
    }

    @Override // androidx.appcompat.app.a
    public Context getThemedContext() {
        return this.i.getContext();
    }

    @Override // androidx.appcompat.app.a
    public CharSequence getTitle() {
        return this.i.getTitle();
    }

    @Override // androidx.appcompat.app.a
    public void hide() {
        this.i.setVisibility(8);
    }

    @Override // androidx.appcompat.app.a
    public boolean invalidateOptionsMenu() {
        this.i.getViewGroup().removeCallbacks(this.p);
        vfh.postOnAnimation(this.i.getViewGroup(), this.p);
        return true;
    }

    @Override // androidx.appcompat.app.a
    public boolean isShowing() {
        return this.i.getVisibility() == 0;
    }

    @Override // androidx.appcompat.app.a
    public boolean isTitleTruncated() {
        return super.isTitleTruncated();
    }

    @Override // androidx.appcompat.app.a
    public androidx.appcompat.app.a.f newTab() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.a
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // androidx.appcompat.app.a
    public boolean onKeyShortcut(int i, KeyEvent keyEvent) {
        Menu menu = getMenu();
        if (menu == null) {
            return false;
        }
        menu.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menu.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public boolean onMenuKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            openOptionsMenu();
        }
        return true;
    }

    @Override // androidx.appcompat.app.a
    public boolean openOptionsMenu() {
        return this.i.showOverflowMenu();
    }

    @Override // androidx.appcompat.app.a
    public void removeAllTabs() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.a
    public void removeOnMenuVisibilityListener(androidx.appcompat.app.a.d dVar) {
        this.o.remove(dVar);
    }

    @Override // androidx.appcompat.app.a
    public void removeTab(androidx.appcompat.app.a.f fVar) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.a
    public void removeTabAt(int i) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.a
    public boolean requestFocus() {
        ViewGroup viewGroup = this.i.getViewGroup();
        if (viewGroup == null || viewGroup.hasFocus()) {
            return false;
        }
        viewGroup.requestFocus();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void selectTab(androidx.appcompat.app.a.f fVar) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.a
    public void setBackgroundDrawable(@l1b Drawable drawable) {
        this.i.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void setCustomView(View view) {
        setCustomView(view, new androidx.appcompat.app.a.b(-2, -2));
    }

    @Override // androidx.appcompat.app.a
    public void setDefaultDisplayHomeAsUpEnabled(boolean z) {
    }

    @Override // androidx.appcompat.app.a
    public void setDisplayHomeAsUpEnabled(boolean z) {
        setDisplayOptions(z ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    @nrf({"WrongConstant"})
    public void setDisplayOptions(int i) {
        setDisplayOptions(i, -1);
    }

    @Override // androidx.appcompat.app.a
    public void setDisplayShowCustomEnabled(boolean z) {
        setDisplayOptions(z ? 16 : 0, 16);
    }

    @Override // androidx.appcompat.app.a
    public void setDisplayShowHomeEnabled(boolean z) {
        setDisplayOptions(z ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.a
    public void setDisplayShowTitleEnabled(boolean z) {
        setDisplayOptions(z ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.a
    public void setDisplayUseLogoEnabled(boolean z) {
        setDisplayOptions(z ? 1 : 0, 1);
    }

    @Override // androidx.appcompat.app.a
    public void setElevation(float f) {
        vfh.setElevation(this.i.getViewGroup(), f);
    }

    @Override // androidx.appcompat.app.a
    public void setHomeActionContentDescription(CharSequence charSequence) {
        this.i.setNavigationContentDescription(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void setHomeAsUpIndicator(Drawable drawable) {
        this.i.setNavigationIcon(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void setHomeButtonEnabled(boolean z) {
    }

    @Override // androidx.appcompat.app.a
    public void setIcon(int i) {
        this.i.setIcon(i);
    }

    @Override // androidx.appcompat.app.a
    public void setListNavigationCallbacks(SpinnerAdapter spinnerAdapter, androidx.appcompat.app.a.e eVar) {
        this.i.setDropdownParams(spinnerAdapter, new g(eVar));
    }

    @Override // androidx.appcompat.app.a
    public void setLogo(int i) {
        this.i.setLogo(i);
    }

    @Override // androidx.appcompat.app.a
    public void setNavigationMode(int i) {
        if (i == 2) {
            throw new IllegalArgumentException("Tabs not supported in this configuration");
        }
        this.i.setNavigationMode(i);
    }

    @Override // androidx.appcompat.app.a
    public void setSelectedNavigationItem(int i) {
        if (this.i.getNavigationMode() != 1) {
            throw new IllegalStateException("setSelectedNavigationIndex not valid for current navigation mode");
        }
        this.i.setDropdownSelectedPosition(i);
    }

    @Override // androidx.appcompat.app.a
    public void setShowHideAnimationEnabled(boolean z) {
    }

    @Override // androidx.appcompat.app.a
    public void setSplitBackgroundDrawable(Drawable drawable) {
    }

    @Override // androidx.appcompat.app.a
    public void setStackedBackgroundDrawable(Drawable drawable) {
    }

    @Override // androidx.appcompat.app.a
    public void setSubtitle(CharSequence charSequence) {
        this.i.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void setTitle(CharSequence charSequence) {
        this.i.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void setWindowTitle(CharSequence charSequence) {
        this.i.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void show() {
        this.i.setVisibility(0);
    }

    @Override // androidx.appcompat.app.a
    public void addTab(androidx.appcompat.app.a.f fVar, boolean z) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.a
    public void setCustomView(View view, androidx.appcompat.app.a.b bVar) {
        if (view != null) {
            view.setLayoutParams(bVar);
        }
        this.i.setCustomView(view);
    }

    @Override // androidx.appcompat.app.a
    public void setDisplayOptions(int i, int i2) {
        this.i.setDisplayOptions((i & i2) | ((~i2) & this.i.getDisplayOptions()));
    }

    @Override // androidx.appcompat.app.a
    public void setHomeActionContentDescription(int i) {
        this.i.setNavigationContentDescription(i);
    }

    @Override // androidx.appcompat.app.a
    public void setHomeAsUpIndicator(int i) {
        this.i.setNavigationIcon(i);
    }

    @Override // androidx.appcompat.app.a
    public void setIcon(Drawable drawable) {
        this.i.setIcon(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void setLogo(Drawable drawable) {
        this.i.setLogo(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void setSubtitle(int i) {
        ik3 ik3Var = this.i;
        ik3Var.setSubtitle(i != 0 ? ik3Var.getContext().getText(i) : null);
    }

    @Override // androidx.appcompat.app.a
    public void setTitle(int i) {
        ik3 ik3Var = this.i;
        ik3Var.setTitle(i != 0 ? ik3Var.getContext().getText(i) : null);
    }

    @Override // androidx.appcompat.app.a
    public void addTab(androidx.appcompat.app.a.f fVar, int i) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.a
    public void addTab(androidx.appcompat.app.a.f fVar, int i, boolean z) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // androidx.appcompat.app.a
    public void setCustomView(int i) {
        setCustomView(LayoutInflater.from(this.i.getContext()).inflate(i, this.i.getViewGroup(), false));
    }
}
